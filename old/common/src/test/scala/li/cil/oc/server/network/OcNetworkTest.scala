package li.cil.oc.server.network

import org.junit.Assert._
import org.junit.Test

class OcNetworkTest {
  @Test
  def nodesMergeIntoSingleNetwork(): Unit = {
    val a = new OcNode("a", li.cil.oc.api.network.Visibility.Network)
    val b = new OcNode("b", li.cil.oc.api.network.Visibility.Network)
    a.connect(b)
    assertEquals(a.network(), b.network())
  }
}
