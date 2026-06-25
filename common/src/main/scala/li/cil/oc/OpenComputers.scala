package li.cil.oc

import org.apache.logging.log4j.{LogManager, Logger}

object OpenComputers {
  final val ID = "opencomputers"
  final val Name = "OpenComputers"

  def log: Logger = LogManager.getLogger(Name)

  def init(): Unit =
    log.info(s"$Name skeleton loaded.")
}
