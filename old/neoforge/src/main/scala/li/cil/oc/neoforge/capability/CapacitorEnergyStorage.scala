package li.cil.oc.neoforge.capability

import li.cil.oc.common.blockentity.CapacitorBlockEntity
import net.neoforged.neoforge.energy.IEnergyStorage

final class CapacitorEnergyStorage(private val capacitor: CapacitorBlockEntity) extends IEnergyStorage {
  override def receiveEnergy(maxReceive: Int, simulate: Boolean): Int =
    capacitor.receiveEnergy(maxReceive.toDouble, simulate).toInt

  override def extractEnergy(maxExtract: Int, simulate: Boolean): Int =
    capacitor.extractEnergy(maxExtract.toDouble, simulate).toInt

  override def getEnergyStored: Int = capacitor.getEnergy.toInt

  override def getMaxEnergyStored: Int = capacitor.getCapacity.toInt

  override def canExtract: Boolean = true

  override def canReceive: Boolean = true
}
