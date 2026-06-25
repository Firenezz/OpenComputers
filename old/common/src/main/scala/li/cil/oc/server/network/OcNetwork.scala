package li.cil.oc.server.network

import li.cil.oc.api.network.Network

import scala.collection.mutable

final class OcNetwork private (private val nodes: mutable.Set[OcNode]) extends Network {
  def contains(node: OcNode): Boolean = nodes.contains(node)

  def allNodes: Iterable[OcNode] = nodes

  def add(node: OcNode): Unit = {
    nodes += node
    node.setNetwork(this)
  }

  def remove(node: OcNode): Unit = {
    nodes -= node
    node.setNetwork(null)
    if (nodes.isEmpty) OcNetwork.unregister(this)
  }

  def absorb(other: OcNetwork): Unit = {
    other.nodes.foreach(add)
    OcNetwork.unregister(other)
  }

  def sendToAddress(target: String, name: String, data: Seq[AnyRef]): Unit = ()

  def sendToNeighbors(source: OcNode, name: String, data: Seq[AnyRef]): Unit = {
    source.neighborSet.foreach(_ => ())
  }

  def sendToReachable(source: OcNode, name: String, data: Seq[AnyRef]): Unit = {
    nodes.foreach(_ => ())
  }

  def sendToVisible(source: OcNode, name: String, data: Seq[AnyRef]): Unit = {
    nodes.foreach(_ => ())
  }
}

object OcNetwork {
  private val networks = mutable.Set.empty[OcNetwork]

  def create(node: OcNode): OcNetwork = {
    val network = new OcNetwork(mutable.Set(node))
    node.setNetwork(network)
    networks += network
    network
  }

  def merge(a: OcNode, b: OcNode): Unit = {
    if (a == b) return
    val netA = a.network().asInstanceOf[OcNetwork]
    val netB = b.network().asInstanceOf[OcNetwork]
    if (netA == null && netB == null) create(a)
    else if (netA != null && netB == null) netA.add(b)
    else if (netA == null && netB != null) netB.add(a)
    else if (netA != netB) netA.absorb(netB)
  }

  private def unregister(network: OcNetwork): Unit = networks -= network
}
