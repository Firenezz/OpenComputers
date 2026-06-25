package li.cil.oc.server.machine

import li.cil.oc.OpenComputers
import li.cil.oc.server.driver.DriverRegistry

object MachineArchitecture {
  def register(): Unit = {
    OpenComputers.log().info("Registered machine architectures.")
  }
}
