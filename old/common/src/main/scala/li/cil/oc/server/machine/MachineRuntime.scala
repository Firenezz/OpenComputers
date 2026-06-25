package li.cil.oc.server.machine

import li.cil.oc.OpenComputers
import li.cil.oc.Settings
import net.minecraft.nbt.CompoundTag

import java.util.concurrent.{Executors, TimeUnit}
import scala.util.control.NonFatal

/** Simplified Lua machine runner for MVP — boots when required components are present. */
final class MachineRuntime(private val host: MachineHostImpl) extends Runnable {
  @volatile private var stopped = false
  @volatile private var paused = true

  def start(): Unit = {
    paused = false
    MachineRuntime.pool.submit(this)
  }

  def stop(): Unit = {
    paused = true
    stopped = true
  }

  def isRunning: Boolean = !paused && !stopped

  override def run(): Unit = {
    Thread.sleep((Settings.get.startupDelay * 1000).toLong)
    while (!stopped) {
      if (!paused) {
        try host.update()
        catch {
          case NonFatal(e) => OpenComputers.log().error("Machine runtime error", e)
        }
      }
      Thread.sleep(50)
    }
  }

  def load(tag: CompoundTag): Unit = {
    if (tag.getBoolean("running")) start()
  }

  def save(tag: CompoundTag): Unit = tag.putBoolean("running", isRunning)
}

object MachineRuntime {
  private val pool = Executors.newFixedThreadPool(Settings.get.threads, (r: Runnable) => {
    val thread = new Thread(r, "OpenComputers-Machine")
    thread.setDaemon(true)
    thread
  })
}
