# Changelog

All notable changes to this project will be documented in this file.

The format is based on [Keep a Changelog](https://keepachangelog.com/en/1.1.0/),
and this project adheres to [Semantic Versioning](https://semver.org/spec/v2.0.0.html).

## [2.9.0] - 2026-12-29

### Added

- Option to brew potions in the Mortar with Create's automatic brewing recipes. Off by default.

### Fixed

- Items floating in a Mortar no longer disappear behind the fluid.

## [2.8.3] - 2026-12-18

### Fixed

- Millstone runners and the shafts above them line up the same way on every block.

## [2.8.2] - 2026-12-10

### Added

- Engineer's Goggles show what a Millstone is milling.

## [2.8.1] - 2026-12-09

### Fixed

- Fixed animals getting caught on the corner of millstones.

## [2.8.0] - 2026-12-08

### Added

- Animals on a lead can be hitched to a Millstone to turn it slowly, at a speed that depends on the animal
  (`manual_labour:millstone_turners` entity data map).
- `manual_labour:hitch_millstone` advancement trigger.

## [2.7.0] - 2026-12-06

### Added

- Engineer's Goggles show what's inside a Mortar.
- Engineer's Goggles show Millstone info when looking at any part of it.

### Fixed

- Pestles and ladles can be put in or taken out of a mortar while holding something in the offhand.
- Items without a recipe can be taken out of a mortar with a pestle resting in it.
- A pestle taken out of a mortar with a full inventory is dropped instead of lost.
- Millstones no longer spin players standing next to them.
- Millstone sound stopping after reloading a world.
- Pestles grinding fast recipes on their own after letting go.
- Fluids made in a mortar not being usable by the next recipe until taken out and put back.
- Deployers leaving their tool on a Workstone instead of using it.
- Dispensers placing items with no recipe onto a Workstone.

## [2.6.3] - 2026-11-26

### Fixed

- An unfed Blaze Burner under a mortar no longer counts as heated.

## [2.6.2] - 2026-11-24

### Fixed

- The mortar plays its crushing animation again when other mods raise item stack sizes.

## [2.6.1] - 2026-11-21

### Fixed

- Millstone shafts line up with Create shafts placed above them.

## [2.6.0] - 2026-11-17

### Added

- With Modest Meals, Workstone hits and Mortar grinding use stamina.
    - Out of stamina, you can't work them until it recharges.
    - Both costs are configurable and can be disabled.

### Fixed

- Millstone runners now turn with the shaft, instead of looking rotated, after joining a server
  or reloading the area.

## [2.5.3] - 2026-11-16

### Fixed

- Millstones no longer connect to fences.
- Fixed incorrect shaft rotation angle on millstones.

## [2.5.2] - 2026-11-02

### Changed

- Workstone recipes can now have up to 6 outputs.

## [2.5.1] - 2026-10-20

### Fixed

- Fixed crash with latest No Man's Land update.

### Changed

- Taps now use No Man's Land's own fluid filling: blocks in `manual_labour:tap_receivers` are added to
  `nomansland:catches_drips` and tree taps pour into Mortars and Create Basins.

## [2.5.0] - 2026-10-19

### Added

- No Man's Land taps now fill Mortars and Create Basins placed below them with the tapped fluid, such as water from
  waterlogged blocks or honey from full beehives.
- Added the `manual_labour:tap_receivers` block tag for blocks that taps can fill.

## [2.4.0] - 2026-09-02

### Added

- Added a config option for the default processing time of recipes when not explicitly defined.
- Added support for custom `processing_time` definitions on individual manual mixing and grinding recipes.

### Fixed

- Millstones and Mortars now properly respect Create recipe fields like `processing_time`.

## [2.3.5] - 2026-08-31

### Fixed

- Fixed decorative ladles not dropping from mortars when broken.
- Small adjustments to the Manual Assembly JEI display.

## [2.3.4] - 2026-08-30

### Added

- Added Turkish translation.
- Mortars now support multiple fluids.

### Removed

- Removed old Mortar design.

## [2.3.3] - 2026-08-26

### Added

- Added a config option to revert the Mortar model.

### Changed

- Changed the default Mortar recipe.

## [2.3.2] - 2026-08-26

### Changed

- Remodeled and retextured the Mortar.
- Tweaked the JEI recipes.

## [2.3.1] - 2026-08-18

### Changed

- Reworked manual pressing JEI category (thanks, @raspmary!)

### Fixed

- Fixed missing step numbers in the JEI manual assembly category.

## [2.3.0] - 2026-08-15

### Added

- Added waxed variants for copper hammers.
- Added Hammer smelting recipes.

### Fixed

- Fixed Electrum hammer recipe.

## [2.2.4] - 2026-08-14

### Added

- Added an optional 2D Pestle and Ladle resource pack (@RareSauce).

### Fixed

- Removed debug recipe that was accidentally left in (whoops!).

## [2.2.3] - 2026-08-12

### Fixed

- Fixed recipe exclusions not properly hiding from JEI.

## [2.2.2] - 2026-08-12

### Fixed

- Fixed `tool_use` not working with Create installed.

## [2.2.1] - 2026-08-11

### Added

- Added support for `"tool_use": "consume"` and `"keep"` in Workstone recipes.
    - This allows for items to be consumed during Manual Assembly sequences without requiring Create.

### Changed

- Tweaked action bar feedback messages.

## [2.2.0] - 2026-08-10

### Added

- Added Caverns and Chasms Copper hammers and their oxidized variants (thanks, BurningSulphur!).

### Fixed

- Fixed server crash when stirring Mortar with Create installed.
- Fixed mod compatibility hammers missing tags.

## [2.1.2] - 2026-08-09

### Fixed

- Fixed duplicate recipe registration with EMI+TMRV.
- Fixed Create recipe exclusions not being hidden from JEI.

## [2.1.1] - 2026-08-08

### Added

- Added hammers for Caverns and Chasms ores (thanks, BurningSulphur!).
- Added hammers for Oreganized ores.

### Changed

- Replaced hardcoded ores in recipes with `c:ores` (thanks, Ivqry!).
- Changed mod logo (thanks, Bailey!).

### Fixed

- Items in liquids now float closer to the surface.

## [2.1.0] - 2026-08-08

### Added

- Mortars can now be heated from below when Create isn't loaded, unlocking heated mixing recipes.
    - Heat sources are defined by the `#manual_labour:heat_sources` block tag.
- Added a config option to fill and drain the Mortar's fluid instantly, like a vanilla Cauldron.
    - Defaults to true when Create isn't installed.
- Added a config option to disable Manual Labour Ponder scenes.
- Mortar grinding and mixing recipes can now produce fluids through an optional `fluid_results` array.
    - `results` is now optional on both, so it's possible for a recipe to output only fluid.
- Added the `manual_labour:manual_assembly` recipe type: a multistep Workstone process that needs the
  item hit a set number of times before it finishes. Works with or without Create.
- Mortar mixing recipes now take an optional `heat_requirement` of `none` or `heated`.
- Individual Create recipes can now be excluded from the Mortar and Workstone via a datapack file under
  `data/<namespace>/manual_labour/recipe_exclusions/`.
- Hammers, the Pestle, and the Ladle are now enchantable.
    - Hammers can take Unbreaking, Mending, and mining enchantments (Efficiency, Fortune/Silk Touch).
    - The Pestle and Ladle can take Unbreaking and Mending.
- Added Hammers, Pestles, and Ladles to `#c:tools`.
- Added Hammers to `#c:tools/hammer`.

### Changed

- Rewrote Millstone code.
- The Mortar now keeps separate input and output fluid tanks, like Create's Basin.
- The Manual Assembly JEI category no longer requires Create, and lists both Manual Labour assemblies
  and Create Sequenced Assemblies that can be finished by hand.
    - Its config toggle is no longer greyed out when Create is missing.
- Mortar Mixing in JEI now shows whether a recipe needs heat, along with the blocks that can supply it.
- JEI arrows and badges now have textures when Create isn't installed.
- Only pressing metal ingots into plates on the Workstone has a chance to fail (75%); every other Create
  Pressing recipe (e.g. dirt paths, cardboard) now always succeeds.

### Fixed

- Fluid results are no longer voided when the Mortar's tank was full or already held another fluid.
- A Blaze Burner set to Seething now counts as a heated source.
- Flint Hammers are now repaired with Flint instead of stone tool materials.
- Pestles can now be repaired with `#minecraft:stone_tool_materials`, and Ladles with
  `#minecraft:planks`.

### Removed

- Removed the `workstone_pressing_yield` config option (plate pressing is now a separate Workstone recipe).

## [2.0.0] - 2026-08-07

### Changed

- Create is now an optional dependency!
- Reworked the Workstone JEI category.
- Adjusted handheld pestle model.

### Fixed

- Fixed Workstone discarding excess manual sequenced assembly items.

## [1.1.0] - 2026-08-07

### Added

- Workstones now support dispensers.
- Hammers can now be displayed on Workstones (shift+right click).
- Added more action bar feedback for invalid Workstone recipes.
- Added hammering sounds for hammered blocks.

### Changed

- Workstone plate pressing now only succeeds 75% of the time (configurable).
    - Doesn't apply to sequenced assembly recipes.
- Workstone Comparator output scales based on the stored stack count ratio.

## [1.0.0] - 2026-08-06

- Initial release.