package li.cil.oc

import li.cil.oc.server.driver.DriverRegistry
import li.cil.oc.server.machine.MachineArchitecture

object OpenComputersBootstrap {
  def initialize(): Unit = {
    Settings.load()
    MachineArchitecture.register()
    DriverRegistry.initialize()
    OpenComputers.log().info(s"${OpenComputers.NAME} initialized.")
  }

  def setup(): Unit = {
    DriverRegistry.setup()
    OpenComputers.log().info(s"${OpenComputers.NAME} setup complete.")
  }
}
