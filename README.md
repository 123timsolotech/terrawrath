# TerraWrath

Blockbuster natural disasters for Minecraft **26.3**: tornadoes, volcanoes, tsunamis, earthquakes, meteor showers,
lightning superstorms, blizzards, sinkholes, and the signature **Event Horizon**, a black hole that
drinks the land, bends space and time around it, and ends in a supernova.

![Overview](gallery/update-2/00_overview.jpg)

One jar works on both **Fabric** and **Forge**, and it works with **shader packs** (Iris).

## Install

| Loader | Requirements |
| --- | --- |
| Fabric | Minecraft 26.3, Fabric Loader 0.19+, **Fabric API** (needed for the TerraWrath creative tab) |
| Forge  | Minecraft 26.3, Forge 66.x |

1. Download `terrawrath-1.1.3.jar` from the Releases page.
2. Put it in your instance's `mods` folder.
3. Optional: add **Sodium + Iris** and any shader pack. TerraWrath registers its effects with Iris automatically.
4. Recommended **render distance: 12+ chunks** so far-horizon disasters like Event Horizon and Volcano stay in full view.
   Below 12 (or below a simulation distance of 8) a short reminder appears above the hotbar when a disaster starts.

Java 25 is required, as for Minecraft 26.3 itself.

## How to play

- **Disaster Control Panel** (operators & singleplayer host): in the **TerraWrath** creative tab (on Fabric it is on the second page: use the arrows at the top right of the creative inventory), or enable `giveControlPanelOnFirstJoin` in config. Right-click it to open
  the panel: pick a disaster, set the intensity, choose *spawn in front of me* or *nearby*, use Random or
  Stop All, or start the **Cinematic Cam** (wide drone orbit; sneak to exit, optional letterbox).
- **Disaster Detector**: in the same tab, or craft it in survival (iron, copper, redstone, glass pane). While it's in your inventory a HUD readout shows the
  nearest disaster, its distance and direction, and the countdown. Right-click it for a report.
- **Commands** (operators, or singleplayer host):
  - `/disaster start <type> [intensity] [front|nearby]`
  - `/disaster random [intensity] [front|nearby]`
  - `/disaster stop`
  - `/disaster list`

  Types: `tornado volcano tsunami earthquake meteor storm blizzard sinkhole horizon`
- **Natural disasters**: in survival (Overworld), a random disaster strikes every 20–40 minutes, with a 30-second
  emergency-alert warning.

## Config

`config/terrawrath.json` (created on first launch):

| Key | What it does |
| --- | --- |
| `naturalDisasters` | random disasters over time |
| `minMinutesBetweenDisasters` / `maxMinutesBetweenDisasters` | timing of natural disasters |
| `naturalWarningSeconds`, `naturalIntensity` | warning length and strength of natural disasters |
| `terrainDestruction` | set to `false` to keep your builds and terrain safe (visuals, physics & damage still run) |
| `maxBlockChangesPerTick`, `maxDebrisEntities` | performance limits |
| `particleMultiplier`, `screenShakeMultiplier` | visual comfort and performance (`screenShakeMultiplier: 0` also stops the black hole's camera sway) |
| `giveControlPanelOnFirstJoin` | `false` by default (the panel lives in the creative tab) |

Sensitive to flashing? Minecraft's own **Hide Lightning Flashes** accessibility option also turns off TerraWrath's screen
flashes and lightning strobing. (The supernova at the end of Event Horizon still fades the screen to white once.)

## What's new in 1.1.3

- **Your builds are safer:** wind and gravity no longer rip item frames, paintings and leash knots off walls (also with `terrainDestruction: false`), and shulker boxes drop with their contents instead of being deleted.
- **Better terrain:** meteors that hit treetops or water no longer leave floating craters, the rising volcano lifts you out instead of burying you, and earthquake cracks keep their intended depth.
- **Comfort settings:** Minecraft's *Hide Lightning Flashes* option now turns off TerraWrath's flashes and lightning strobing, `screenShakeMultiplier: 0` also stops the black hole's camera sway, and the particle settings apply to every particle.
- **Low distance warning:** a short white line above the hotbar when your render distance is below 12 or your simulation distance is below 8.
- **Gameplay:** quitting mid-superstorm restores the weather, fall damage works again in storms and blizzards, sirens no longer stack in multiplayer, and `/tick freeze` freezes disasters.

## What's new in 1.1.2

- **HUD & Gravitational Lens layering fixed on both Fabric and Forge:** gravitational lensing renders behind the vanilla HUD while Emergency Alert banners, flashes, cinematic letterbox bars and the supernova white-out render cleanly on top.
- **Volcano & explosions now honor `terrainDestruction: false`:** volcanoes erupt visually at ground level without raising a mountain/crater, and meteor/lava-bomb explosions no longer ignite fires when terrain destruction is disabled.
- **Tsunami Stop All restores drained ocean reliably:** stopping a tsunami while the seabed refill queue is still draining immediately finishes refilling any dry trench.
- **Natural volcano safety:** natural survival volcanoes now keep the same base clearance as the Control Panel so they never grow directly on top of the player.
- **Event Horizon & Superstorm overlap fixes:** overlapping Event Horizons can no longer leave singleplayer permanently in slow motion (and Open-to-LAN worlds are no longer slowed for everyone); overlapping Superstorms restore weather cleanly only when the last storm ends.
- **Terrain & disaster polish:** fixed sinkhole stray pillars, earthquake branch-crack timing, blizzard spike player clearance/unstick and floating snow layers, tornadoes/tsunamis ripping lava as debris, spawner protection in `BlockQueue`, anchor respawn state recovery, unloaded-chunk guards, and in-flight meteors stopping on `/disaster stop`.
- **Client stability & visuals:** full `ClientFX` + `LensEffect` cleanup on world leave (including freeing the full-screen GPU texture), frame-rate-independent lens/iris smoothing, shader-cloud option preservation, particle fade-in pop fix, `F3+T` audio loop recovery, unclamped flash sky colors, and Iris supernova visibility.
- **Multiplayer Control Panel:** removed the survival crafting recipe and added a clear permission check so non-OP players on servers don't hit silent failures.

## The disasters

| Disaster | What happens |
| --- | --- |
| Tornado | 160-block funnel that rips up the land and flings it |
| Volcano | a mountain rises and erupts with lava fountains, bombs, an ash column and lava rivers |
| Tsunami | the sea pulls back, then a 40-block wave rolls in |
| Earthquake | glowing cracks, chasms, collapses and aftershocks |
| Meteor Shower | a green sky with northern lights, burning meteors and one colossal impact |
| Lightning Superstorm | a rotating black-purple supercell with nonstop branching lightning |
| Blizzard | a whiteout wall that freezes the land and anyone left outside |
| Sinkhole | the ground cracks in rings and collapses into a deep pit |
| Event Horizon | the sky goes dark, a black hole ignites, pulls in the terrain (and survival players), slows time near its core, bends light around itself, collapses, then everything goes white |

## Building from source

Requires JDK 25.

```
./gradlew build
```

The jar ends up in `build/libs/`. `tools/` contains the Python scripts that generate every texture and
sound procedurally (`gen_textures.py`, `gen_sounds.py`; numpy, Pillow and soundfile needed).

## License

MIT. See [LICENSE](LICENSE). All textures and sounds are generated by the scripts in `tools/`.
