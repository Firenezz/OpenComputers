package li.cil.oc.common.item

import net.minecraft.world.item.Item

final class ComponentItem(properties: Item.Properties, val kind: ComponentKind, val tier: Int) extends Item(properties)

final class FloppyItem(properties: Item.Properties) extends Item(properties)

final class AnalyzerItem(properties: Item.Properties) extends Item(properties)

final class WrenchItem(properties: Item.Properties) extends Item(properties)
