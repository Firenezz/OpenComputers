package li.cil.oc.neoforge.init

import li.cil.oc.OpenComputers
import li.cil.oc.common.ModContent
import li.cil.oc.common.block._
import li.cil.oc.common.blockentity.{ModBlockEntityTypes, _}
import li.cil.oc.common.item._
import li.cil.oc.common.menu.{CaseMenu, ModMenus}
import net.minecraft.core.registries.Registries
import net.minecraft.network.chat.Component
import net.minecraft.world.item.{BlockItem, CreativeModeTab, Item, ItemStack}
import net.minecraft.world.level.block.entity.BlockEntityType
import net.minecraft.world.level.block.state.BlockBehaviour
import net.minecraft.world.level.block.{Block, SoundType}
import net.neoforged.bus.api.IEventBus
import net.neoforged.neoforge.registries.{DeferredBlock, DeferredHolder, DeferredItem, DeferredRegister}

object NeoForgeRegistration {
  private val blocks = DeferredRegister.createBlocks(OpenComputers.ID)
  private val items = DeferredRegister.createItems(OpenComputers.ID)
  private val blockEntities = DeferredRegister.create(Registries.BLOCK_ENTITY_TYPE, OpenComputers.ID)
  private val menus = DeferredRegister.create(Registries.MENU, OpenComputers.ID)
  private val tabs = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, OpenComputers.ID)

  val CASE_BLOCK: DeferredBlock[CaseBlock] =
    blocks.register(ModContent.CaseTier1, () => new CaseBlock(0, BlockBehaviour.Properties.of().strength(2.0f).sound(SoundType.METAL).noOcclusion))

  val SCREEN_BLOCK: DeferredBlock[ScreenBlock] =
    blocks.register(ModContent.ScreenTier1, () => new ScreenBlock(0, BlockBehaviour.Properties.of().strength(1.5f).sound(SoundType.METAL).noOcclusion))

  val KEYBOARD_BLOCK: DeferredBlock[KeyboardBlock] =
    blocks.register(ModContent.Keyboard, () => new KeyboardBlock(BlockBehaviour.Properties.of().strength(1.0f).sound(SoundType.METAL).noOcclusion))

  val DISK_DRIVE_BLOCK: DeferredBlock[DiskDriveBlock] =
    blocks.register(ModContent.DiskDrive, () => new DiskDriveBlock(BlockBehaviour.Properties.of().strength(2.0f).sound(SoundType.METAL)))

  val CABLE_BLOCK: DeferredBlock[CableBlock] =
    blocks.register(ModContent.Cable, () => new CableBlock(BlockBehaviour.Properties.of().strength(0.5f).sound(SoundType.WOOL).noOcclusion))

  val CAPACITOR_BLOCK: DeferredBlock[CapacitorBlock] =
    blocks.register(ModContent.Capacitor, () => new CapacitorBlock(BlockBehaviour.Properties.of().strength(2.0f).sound(SoundType.METAL)))

  val CASE_ITEM: DeferredItem[BlockItem] = items.registerSimpleBlockItem(ModContent.CaseTier1, CASE_BLOCK)
  val SCREEN_ITEM: DeferredItem[BlockItem] = items.registerSimpleBlockItem(ModContent.ScreenTier1, SCREEN_BLOCK)
  val KEYBOARD_ITEM: DeferredItem[BlockItem] = items.registerSimpleBlockItem(ModContent.Keyboard, KEYBOARD_BLOCK)
  val DISK_DRIVE_ITEM: DeferredItem[BlockItem] = items.registerSimpleBlockItem(ModContent.DiskDrive, DISK_DRIVE_BLOCK)
  val CABLE_ITEM: DeferredItem[BlockItem] = items.registerSimpleBlockItem(ModContent.Cable, CABLE_BLOCK)
  val CAPACITOR_ITEM: DeferredItem[BlockItem] = items.registerSimpleBlockItem(ModContent.Capacitor, CAPACITOR_BLOCK)

  val CPU_ITEM: DeferredItem[ComponentItem] =
    items.register(ModContent.CpuTier1, () => new ComponentItem(new Item.Properties().stacksTo(1), ComponentKind.Cpu, 0))

  val RAM_ITEM: DeferredItem[ComponentItem] =
    items.register(ModContent.RamTier1, () => new ComponentItem(new Item.Properties().stacksTo(1), ComponentKind.Ram, 0))

  val HDD_ITEM: DeferredItem[ComponentItem] =
    items.register(ModContent.HddTier1, () => new ComponentItem(new Item.Properties().stacksTo(1), ComponentKind.Hdd, 0))

  val EEPROM_ITEM: DeferredItem[ComponentItem] =
    items.register(ModContent.Eeprom, () => new ComponentItem(new Item.Properties().stacksTo(1), ComponentKind.Eeprom, 0))

  val FLOPPY_ITEM: DeferredItem[FloppyItem] =
    items.register(ModContent.Floppy, () => new FloppyItem(new Item.Properties().stacksTo(1)))

  val ANALYZER_ITEM: DeferredItem[AnalyzerItem] =
    items.register(ModContent.Analyzer, () => new AnalyzerItem(new Item.Properties().stacksTo(1)))

  val WRENCH_ITEM: DeferredItem[WrenchItem] =
    items.register(ModContent.Wrench, () => new WrenchItem(new Item.Properties().stacksTo(1).durability(256)))

  val CASE_BLOCK_ENTITY: DeferredHolder[BlockEntityType[_], BlockEntityType[CaseBlockEntity]] =
    blockEntities.register(ModContent.CaseTier1, () => {
      val entityType = BlockEntityType.Builder.of(
        (pos, state) => new CaseBlockEntity(pos, state, 0),
        CASE_BLOCK.get()
      ).build(null)
      ModBlockEntityTypes.caseType = entityType
      entityType
    })

  val SCREEN_BLOCK_ENTITY: DeferredHolder[BlockEntityType[_], BlockEntityType[ScreenBlockEntity]] =
    blockEntities.register(ModContent.ScreenTier1, () => {
      val entityType = BlockEntityType.Builder.of(
        (pos, state) => new ScreenBlockEntity(pos, state, 0),
        SCREEN_BLOCK.get()
      ).build(null)
      ModBlockEntityTypes.screenType = entityType
      entityType
    })

  val KEYBOARD_BLOCK_ENTITY: DeferredHolder[BlockEntityType[_], BlockEntityType[KeyboardBlockEntity]] =
    blockEntities.register(ModContent.Keyboard, () => {
      val entityType = BlockEntityType.Builder.of(
        (pos, state) => new KeyboardBlockEntity(pos, state),
        KEYBOARD_BLOCK.get()
      ).build(null)
      ModBlockEntityTypes.keyboardType = entityType
      entityType
    })

  val DISK_DRIVE_BLOCK_ENTITY: DeferredHolder[BlockEntityType[_], BlockEntityType[DiskDriveBlockEntity]] =
    blockEntities.register(ModContent.DiskDrive, () => {
      val entityType = BlockEntityType.Builder.of(
        (pos, state) => new DiskDriveBlockEntity(pos, state),
        DISK_DRIVE_BLOCK.get()
      ).build(null)
      ModBlockEntityTypes.diskDriveType = entityType
      entityType
    })

  val CABLE_BLOCK_ENTITY: DeferredHolder[BlockEntityType[_], BlockEntityType[CableBlockEntity]] =
    blockEntities.register(ModContent.Cable, () => {
      val entityType = BlockEntityType.Builder.of(
        (pos, state) => new CableBlockEntity(pos, state),
        CABLE_BLOCK.get()
      ).build(null)
      ModBlockEntityTypes.cableType = entityType
      entityType
    })

  val CAPACITOR_BLOCK_ENTITY: DeferredHolder[BlockEntityType[_], BlockEntityType[CapacitorBlockEntity]] =
    blockEntities.register(ModContent.Capacitor, () => {
      val entityType = BlockEntityType.Builder.of(
        (pos, state) => new CapacitorBlockEntity(pos, state),
        CAPACITOR_BLOCK.get()
      ).build(null)
      ModBlockEntityTypes.capacitorType = entityType
      entityType
    })

  val CASE_MENU: DeferredHolder[_, _] =
    menus.register(ModMenus.Case, () => CaseMenu.register())

  val CREATIVE_TAB: DeferredHolder[CreativeModeTab, CreativeModeTab] =
    tabs.register("main", () =>
      CreativeModeTab.builder()
        .title(Component.translatable("itemGroup.opencomputers"))
        .icon(() => new ItemStack(CASE_ITEM.get()))
        .displayItems((_, output) => {
          output.accept(CASE_ITEM.get())
          output.accept(SCREEN_ITEM.get())
          output.accept(KEYBOARD_ITEM.get())
          output.accept(DISK_DRIVE_ITEM.get())
          output.accept(CABLE_ITEM.get())
          output.accept(CAPACITOR_ITEM.get())
          output.accept(CPU_ITEM.get())
          output.accept(RAM_ITEM.get())
          output.accept(HDD_ITEM.get())
          output.accept(EEPROM_ITEM.get())
          output.accept(FLOPPY_ITEM.get())
          output.accept(ANALYZER_ITEM.get())
          output.accept(WRENCH_ITEM.get())
        })
        .build()
    )

  def register(bus: IEventBus): Unit = {
    blocks.register(bus)
    items.register(bus)
    blockEntities.register(bus)
    menus.register(bus)
    tabs.register(bus)
  }
}
