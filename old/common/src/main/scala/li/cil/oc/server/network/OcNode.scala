package li.cil.oc.server.network

import li.cil.oc.api.network.{Network, Node, Visibility}

import java.lang.Iterable
import java.util.UUID
import scala.collection.mutable
import scala.jdk.CollectionConverters._

final class OcNode(val name: String, val reachability: Visibility) extends Node {
  private var _address: String = UUID.randomUUID().toString
  private var _network: OcNetwork = _
  private val neighborNodes = mutable.Set.empty[OcNode]

  OcNetwork.create(this)

  override def address(): String = _address

  override def network(): Network = _network

  override def isNeighborOf(other: Node): Boolean =
    other.isInstanceOf[OcNode] && neighborNodes.contains(other.asInstanceOf[OcNode])

  override def canBeReachedFrom(other: Node): Boolean =
    _network != null && other.isInstanceOf[OcNode] && _network.contains(other.asInstanceOf[OcNode])

  override def neighbors(): Iterable[Node] =
    neighborNodes.map(_.asInstanceOf[Node]).asJava

  override def reachableNodes(): Iterable[Node] =
    if (_network == null) java.util.Collections.emptyList()
    else _network.allNodes.map(_.asInstanceOf[Node]).asJava

  override def connect(other: Node): Unit = other match {
    case node: OcNode if node != this =>
      neighborNodes += node
      node.neighborNodes += this
      OcNetwork.merge(this, node)
    case _ =>
  }

  override def disconnect(other: Node): Unit = other match {
    case node: OcNode =>
      neighborNodes -= node
      node.neighborNodes -= this
    case _ =>
  }

  override def remove(): Unit = {
    neighborNodes.foreach(_.neighborNodes -= this)
    neighborNodes.clear()
    if (_network != null) _network.remove(this)
    _network = null
  }

  private[network] def setNetwork(network: OcNetwork): Unit = _network = network

  private[network] def neighborSet: mutable.Set[OcNode] = neighborNodes

  override def sendToAddress(target: String, name: String, data: AnyRef*): Unit =
    if (_network != null) _network.sendToAddress(target, name, data)

  override def sendToNeighbors(name: String, data: AnyRef*): Unit =
    if (_network != null) _network.sendToNeighbors(this, name, data)

  override def sendToReachable(name: String, data: AnyRef*): Unit =
    if (_network != null) _network.sendToReachable(this, name, data)

  override def sendToVisible(name: String, data: AnyRef*): Unit =
    if (_network != null) _network.sendToVisible(this, name, data)
}
