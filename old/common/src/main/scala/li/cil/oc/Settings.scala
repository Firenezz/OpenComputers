package li.cil.oc

import com.typesafe.config.{Config, ConfigFactory}

import java.io.{File, FileWriter}
import java.nio.file.Files
import scala.jdk.CollectionConverters._

object Settings {
  private var config: Config = ConfigFactory.empty()

  def load(): Unit = {
    val configDir = Platform.configDirectory
    Files.createDirectories(configDir)
    val file = configDir.resolve("settings.conf")
    if (!Files.exists(file)) {
      val defaults = getClass.getResourceAsStream("/application.conf")
      if (defaults != null) {
        Files.copy(defaults, file)
      } else {
        Files.writeString(file, "computer {\n  threads = 4\n  timeout = 10.0\n}\n")
      }
    }
    config = ConfigFactory.parseFile(file.toFile).withFallback(ConfigFactory.load("application.conf"))
  }

  def get: SettingsAccessor = new SettingsAccessor(config)
}

final class SettingsAccessor(private val config: Config) {
  val threads: Int = config.getInt("computer.threads").max(1)
  val timeout: Double = config.getDouble("computer.timeout").max(0)
  val startupDelay: Double = config.getDouble("computer.startupDelay").max(0.05)
  val bufferComputer: Double = config.getDouble("power.bufferComputer")
  val bufferCapacitor: Double = config.getDouble("power.bufferCapacitor")
  val tickFrequency: Int = config.getInt("tickFrequency").max(1)

  def caseRate(tier: Int): Double = {
    val rates = config.getDoubleList("power.caseRate").asScala.map(_.doubleValue()).toArray
    if (tier >= 0 && tier < rates.length) rates(tier) else rates.lastOption.getOrElse(50.0)
  }

  def capacitorCapacity(tier: Int): Double = {
    val caps = config.getDoubleList("power.capacitorCapacity").asScala.map(_.doubleValue()).toArray
    if (tier >= 0 && tier < caps.length) caps(tier) else caps.lastOption.getOrElse(50000.0)
  }

  val namespace: String = "opencomputers"
}
