package li.cil.oc.server.driver

import li.cil.oc.OpenComputers

object DriverRegistry {
  def initialize(): Unit = {
    OpenComputers.log().info("Initialized driver registry.")
  }

  def setup(): Unit = {
    OpenComputers.log().info("Driver registry setup complete.")
  }
}
