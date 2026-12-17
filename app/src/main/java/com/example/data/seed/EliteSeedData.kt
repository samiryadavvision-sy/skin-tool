package com.example.data.seed

import com.example.data.local.CharacterEntity
import com.example.data.local.EmoteEntity
import com.example.data.local.GuideEntity
import com.example.data.local.PetEntity
import com.example.data.local.VehicleEntity
import com.example.data.local.WeaponEntity

object EliteSeedData {

  val guides: List<GuideEntity> = listOf(
    GuideEntity(
      id = "beginner_guide",
      title = "Beginner Guide",
      category = "Fundamentals",
      difficulty = "Starter",
      readMinutes = 4,
      summary = "Master landing zones, core movement rhythm, inventory discipline, and early-game survival fundamentals.",
      tacticalSteps = listOf(
        "Drop at medium-density outskirts to secure Level 2 armor and an assault rifle before engaging.",
        "Always keep your primary weapon on single or short burst at mid-range until you calibrate recoil.",
        "Carry a balanced utility ratio: 3 medkits, 2 shield cells, and at least 2 smoke canisters.",
        "Monitor the first safe-zone timer at 45 seconds remaining so you rotate along ridge cover instead of open roads."
      ).joinToString("||"),
      proChecklist = listOf(
        "Auto-pickup enabled for armor & primary ammo",
        "Gyroscope tested in training arena",
        "Sound cues prioritized with directional headphones"
      ).joinToString("||"),
      recommendedLoadout = "Nebula AR-9 + Pulse Sidearm P7 • Volt Panther",
      accentColorKey = "purple",
      sortOrder = 1
    ),
    GuideEntity(
      id = "advanced_guide",
      title = "Advanced Guide",
      category = "Combat",
      difficulty = "Advanced",
      readMinutes = 6,
      summary = "Elevate mid-game third-party timing, peek discipline, utility chaining, and coordinated squad pinches.",
      tacticalSteps = listOf(
        "Time third-party pushes right after knock notifications appear in the feed while enemy shields are depleted.",
        "Use shoulder-peek baiting to force sniper shots before committing your squad across open terrain.",
        "Chain flash and frag utility with a 1.5-second stagger to deny revives behind compound walls.",
        "Assign clear squad roles: Entry Fragger, Mid Anchor, Recon Scout, and Utility Support."
      ).joinToString("||"),
      proChecklist = listOf(
        "Pre-aim head height on every doorway breach",
        "Call enemy shield cracks immediately on comms",
        "Keep a vehicle staged behind hard cover for fast exits"
      ).joinToString("||"),
      recommendedLoadout = "Nebula AR-9 + Viper SMG-X • Aether Fox",
      accentColorKey = "cyan",
      sortOrder = 2
    ),
    GuideEntity(
      id = "elite_strategy",
      title = "Elite Strategy",
      category = "Strategy",
      difficulty = "Master",
      readMinutes = 7,
      summary = "High-rank macro rotations, end-circle terrain control, and split-hold formations used in competitive lobbies.",
      tacticalSteps = listOf(
        "Claim the high-ground compound on Zone 3 early to force late rotators into crossfire lanes.",
        "Run a 2-2 split hold during mid-game to widen information sightlines without risking isolated wipes.",
        "Track remaining squads by zone quadrant to predict where final-circle pressure will erupt.",
        "Conserve smokes exclusively for final two zones when terrain cover thins out."
      ).joinToString("||"),
      proChecklist = listOf(
        "Map rotation path pinned 60 seconds ahead",
        "High-tier throwables saved for Zone 5+",
        "Anchor holds rear flank against edge-runners"
      ).joinToString("||"),
      recommendedLoadout = "Voidrail S-50 + Nebula AR-9 • Pyro Drake",
      accentColorKey = "magenta",
      sortOrder = 3
    ),
    GuideEntity(
      id = "battle_tips",
      title = "Battle Tips",
      category = "Combat",
      difficulty = "Intermediate",
      readMinutes = 5,
      summary = "Win more 1v1 duels with strafe unpredictability, crouch-shot timing, and smart cover resets.",
      tacticalSteps = listOf(
        "Never re-peek the exact same angle twice against a scoped opponent; rotate left or drop level.",
        "Trigger a quick crouch mid-spray after bullet 4 to throw off enemy crosshair tracking.",
        "Use deployable cover or vehicle chassis only from the wheel-protected flank side.",
        "Reload only behind solid hard cover; swap to your secondary SMG or shotgun to finish weak targets."
      ).joinToString("||"),
      proChecklist = listOf(
        "Crosshair placed at chest-to-head line while moving",
        "Hip-fire practiced under 10 meters",
        "Quick weapon swap bound for instant close-range finish"
      ).joinToString("||"),
      recommendedLoadout = "Viper SMG-X + Hellfire SG-12 • Kuro Ronin",
      accentColorKey = "blue",
      sortOrder = 4
    ),
    GuideEntity(
      id = "survival_tips",
      title = "Survival Tips",
      category = "Strategy",
      difficulty = "Intermediate",
      readMinutes = 5,
      summary = "Maximize placement consistency by reading zone edge pockets, healing efficiently, and avoiding ambush funnels.",
      tacticalSteps = listOf(
        "Heal in priority order: restore armor plates first when under immediate push threat, then top off HP.",
        "Avoid bridge bottlenecks and narrow canyon roads after Zone 2; take hillside flank trails.",
        "Always check window silhouettes and open doors before entering buildings late in the match.",
        "Keep energy boost active before rotating across open fields for bonus sprint speed."
      ).joinToString("||"),
      proChecklist = listOf(
        "Armor durability above 70% before rotating",
        "Vehicle fuel checked prior to long drives",
        "Audio footsteps clear with minimal background clutter"
      ).joinToString("||"),
      recommendedLoadout = "Nebula AR-9 + Arc-Cannon Nova • Cryo Owl",
      accentColorKey = "emerald",
      sortOrder = 5
    ),
    GuideEntity(
      id = "pro_player_tips",
      title = "Pro Player Tips",
      category = "Combat",
      difficulty = "Master",
      readMinutes = 6,
      summary = "Micro-habits from tournament rosters: crosshair discipline, jump-spot info, and split-second utility arcs.",
      tacticalSteps = listOf(
        "Practice 10 minutes of flick-to-tracking drills before ranked sessions to lock in muscle memory.",
        "Use jump-spotting behind low walls to gather visual intel without exposing your full hitbox.",
        "Cook frag grenades for 2 seconds when bouncing off interior walls to eliminate dodge windows.",
        "Review one lost engagement per session to spot positioning errors rather than blaming aim."
      ).joinToString("||"),
      proChecklist = listOf(
        "Consistent 4-finger claw or gyro ergonomics",
        "Zero wasted backpack slots on duplicate optics",
        "Team utility evenly distributed across squad"
      ).joinToString("||"),
      recommendedLoadout = "Voidrail S-50 + Viper SMG-X • Nebula Lynx",
      accentColorKey = "gold",
      sortOrder = 6
    ),
    GuideEntity(
      id = "best_settings",
      title = "Best Settings",
      category = "Setup",
      difficulty = "Essential",
      readMinutes = 4,
      summary = "Optimal sensitivity curves, HUD button spacing, frame-rate priorities, and audio clarity tuning.",
      tacticalSteps = listOf(
        "Set Graphics to Smooth/Balanced and Frame Rate to Maximum/Extreme for lowest input latency.",
        "Tune Red Dot ADS sensitivity around 45–55% and 4x Scope around 20–26% for micro-control.",
        "Separate jump and climb bindings so frantic gunfights never trigger accidental vault animations.",
        "Disable motion blur and bloom effects to keep distant silhouettes razor sharp."
      ).joinToString("||"),
      proChecklist = listOf(
        "Frame rate locked to highest stable tier",
        "Fire & Peek buttons comfortably reachable without thumb stretch",
        "Gyroscope set to Scope-On for smooth recoil pull"
      ).joinToString("||"),
      recommendedLoadout = "All Weapons • Custom 4-Finger HUD Layout",
      accentColorKey = "cyan",
      sortOrder = 7
    ),
    GuideEntity(
      id = "game_techniques",
      title = "Game Techniques",
      category = "Setup",
      difficulty = "Advanced",
      readMinutes = 5,
      summary = "Master slide-cancel momentum, quick-scope swaps, door-breach angles, and elevation drop peeks.",
      tacticalSteps = listOf(
        "Trigger a crouch-slide right out of sprint into cover to snap your hitbox below headshot height.",
        "Combine sniper shots with an instant swap to your AR to finish tagged targets at mid-range.",
        "Hold off-angles 2 meters deeper inside rooms rather than hugging door frames.",
        "Use elevated roof ledges for silent drop-flanks onto distracted attackers below."
      ).joinToString("||"),
      proChecklist = listOf(
        "Slide-cancel timing clean around corners",
        "Quick-scope reticle centered prior to ADS",
        "Off-angle positions memorized per compound type"
      ).joinToString("||"),
      recommendedLoadout = "Kuro Ronin + Hellfire SG-12 • Mecha Hound",
      accentColorKey = "purple",
      sortOrder = 8
    )
  )

  val characters: List<CharacterEntity> = listOf(
    CharacterEntity(
      id = "vortex_prime",
      name = "Vortex Prime",
      role = "Assault Vanguard",
      abilityName = "Overdrive Surge",
      abilityDescription = "Activates a kinetic armor pulse that boosts sprint speed by 18% and reduces reload delay for 8 seconds.",
      skillsInfo = "Active: Kinetic Dash + Fast Mag Reload • Passive: +10% shield recovery after eliminations.",
      bestCombinations = "Pair with Nebula AR-9, Volt Panther pet, and Nova Spark for relentless squad pushes.",
      power = 92,
      mobility = 86,
      defense = 84,
      precision = 80,
      utility = 76,
      description = "Frontline cyber-striker engineered for aggressive compound breaches and high-tempo mid-range duels.",
      accentColorKey = "purple",
      visualVariant = 0
    ),
    CharacterEntity(
      id = "nyx_shadow",
      name = "Nyx Shadow",
      role = "Stealth Recon",
      abilityName = "Phantom Veil",
      abilityDescription = "Dampens footstep audio signature by 65% and marks nearby hostile gadgets within 25 meters.",
      skillsInfo = "Active: Acoustic Cloak • Passive: Extended minimap pulse when firing suppressed weapons.",
      bestCombinations = "Pair with Voidrail S-50, Aether Fox pet, and Zephyr Pulse for silent flank sweeps.",
      power = 78,
      mobility = 94,
      defense = 68,
      precision = 95,
      utility = 88,
      description = "Night-ops specialist built for flanking, long-range overwatch, and dismantling enemy setups unseen.",
      accentColorKey = "cyan",
      visualVariant = 1
    ),
    CharacterEntity(
      id = "aegis_titan",
      name = "Aegis Titan",
      role = "Armored Guardian",
      abilityName = "Bastion Dome",
      abilityDescription = "Deploys a portable energy barrier that absorbs up to 450 incoming ballistic damage for 6 seconds.",
      skillsInfo = "Active: Holographic Shield Wall • Passive: 15% explosive damage mitigation for nearby allies.",
      bestCombinations = "Pair with Hellfire SG-12, Mecha Hound pet, and Vortex Prime to anchor final circles.",
      power = 82,
      mobility = 64,
      defense = 98,
      precision = 74,
      utility = 90,
      description = "Heavy defensive anchor capable of halting coordinated squad rushes and securing risky revives.",
      accentColorKey = "blue",
      visualVariant = 2
    ),
    CharacterEntity(
      id = "nova_spark",
      name = "Nova Spark",
      role = "Tactical Support",
      abilityName = "Nanite Aura",
      abilityDescription = "Projects a healing pulse restoring 35 HP and 25 armor energy to teammates within 10 meters.",
      skillsInfo = "Active: Field Nanite Burst • Passive: Revive speed increased by 25% with bonus shield.",
      bestCombinations = "Pair with Nebula AR-9, Cryo Owl pet, and Aegis Titan for unstoppable sustain.",
      power = 70,
      mobility = 79,
      defense = 82,
      precision = 78,
      utility = 98,
      description = "Combat medic and energy technician who keeps squads fight-ready across back-to-back third parties.",
      accentColorKey = "emerald",
      visualVariant = 3
    ),
    CharacterEntity(
      id = "kuro_ronin",
      name = "Kuro Ronin",
      role = "Close-Quarters Duelist",
      abilityName = "Blade Reflex",
      abilityDescription = "Grants instant slide-cooldown reset and 20% tighter hip-fire spread after scoring a knockdown.",
      skillsInfo = "Active: Reflex Surge • Passive: Faster weapon draw speed on SMGs and Shotguns.",
      bestCombinations = "Pair with Viper SMG-X, Nebula Lynx pet, and Nyx Shadow for rapid building clears.",
      power = 90,
      mobility = 95,
      defense = 72,
      precision = 84,
      utility = 74,
      description = "Hyper-agile close-combat duelist who thrives inside tight compounds and multi-story ambushes.",
      accentColorKey = "magenta",
      visualVariant = 4
    ),
    CharacterEntity(
      id = "zephyr_pulse",
      name = "Zephyr Pulse",
      role = "High-Mobility Flanker",
      abilityName = "Ion Thruster",
      abilityDescription = "Launches a directional horizontal boost that clears open gaps and reloads equipped SMG.",
      skillsInfo = "Active: Burst Thruster • Passive: Reduced fall recovery stun and +12% vault speed.",
      bestCombinations = "Pair with Arc-Cannon Nova, Pyro Drake pet, and Vortex Prime for fast zone rotations.",
      power = 84,
      mobility = 98,
      defense = 70,
      precision = 86,
      utility = 85,
      description = "Verticality expert who controls rooftops, breaks stalemates, and punishes out-of-position snipers.",
      accentColorKey = "gold",
      visualVariant = 5
    )
  )

  val vehicles: List<VehicleEntity> = listOf(
    VehicleEntity(
      id = "phantom_gtx",
      name = "Phantom GT-X",
      category = "Sports Cars",
      speed = 97,
      handling = 91,
      durability = 66,
      topSpeedLabel = "168 km/h",
      description = "Aerodynamic obsidian hypercar with twin neon plasma boosters. Dominates paved highways and rapid cross-map zone escapes.",
      accentColorKey = "purple",
      visualVariant = 0
    ),
    VehicleEntity(
      id = "titan_crusher",
      name = "Titan Crusher 6x6",
      category = "Monster Trucks",
      speed = 70,
      handling = 65,
      durability = 98,
      topSpeedLabel = "112 km/h",
      description = "Oversized reinforced off-road behemoth built to climb steep ridges, crush barricades, and serve as mobile end-game cover.",
      accentColorKey = "magenta",
      visualVariant = 1
    ),
    VehicleEntity(
      id = "volt_viper_r1",
      name = "Volt Viper R1",
      category = "Motorcycles",
      speed = 95,
      handling = 94,
      durability = 48,
      topSpeedLabel = "162 km/h",
      description = "Razor-thin electric cyberbike capable of weaving through dense forests, narrow alleys, and steep mountain trails.",
      accentColorKey = "cyan",
      visualVariant = 2
    ),
    VehicleEntity(
      id = "nomad_ridge",
      name = "Nomad Ridge 4x4",
      category = "Jeeps",
      speed = 78,
      handling = 84,
      durability = 88,
      topSpeedLabel = "126 km/h",
      description = "All-terrain squad transporter with balanced suspension, four protected seats, and dependable uphill torque.",
      accentColorKey = "emerald",
      visualVariant = 3
    ),
    VehicleEntity(
      id = "spectre_hover",
      name = "Spectre Hover-APC",
      category = "Special Vehicles",
      speed = 82,
      handling = 78,
      durability = 95,
      topSpeedLabel = "134 km/h",
      description = "Amphibious mag-lev tactical carrier that glides smoothly across shallow rivers, marshland, and rough craters.",
      accentColorKey = "blue",
      visualVariant = 4
    ),
    VehicleEntity(
      id = "aether_hyper",
      name = "Aether Hyper-Crown",
      category = "Premium Vehicles",
      speed = 99,
      handling = 95,
      durability = 76,
      topSpeedLabel = "174 km/h",
      description = "Collector-tier holographic coupe featuring reactive neon chassis lighting, silent electric drive, and ultra-fast turbo recovery.",
      accentColorKey = "gold",
      visualVariant = 5
    )
  )

  val weapons: List<WeaponEntity> = listOf(
    WeaponEntity(
      id = "nebula_ar9",
      name = "Nebula AR-9",
      category = "Assault Rifles",
      damage = 84,
      accuracy = 88,
      range = 82,
      reloadSpeed = 78,
      fireRate = 83,
      description = "Flagship plasma-assisted assault rifle offering crisp vertical recoil and reliable beam accuracy from 20m to 110m.",
      bestAttachments = "Holographic Sight • Vertical Foregrip • Tactical Compensator",
      accentColorKey = "purple",
      visualVariant = 0
    ),
    WeaponEntity(
      id = "voidrail_s50",
      name = "Voidrail S-50",
      category = "Sniper Rifles",
      damage = 98,
      accuracy = 96,
      range = 99,
      reloadSpeed = 54,
      fireRate = 34,
      description = "High-velocity electromagnetic bolt rifle engineered to pierce heavy helmets and lock down long sightlines.",
      bestAttachments = "8x Variable Thermal Scope • Heavy Suppressor • Cheek Pad",
      accentColorKey = "cyan",
      visualVariant = 1
    ),
    WeaponEntity(
      id = "hellfire_sg12",
      name = "Hellfire SG-12",
      category = "Shotguns",
      damage = 96,
      accuracy = 62,
      range = 34,
      reloadSpeed = 66,
      fireRate = 58,
      description = "Semi-automatic tactical combat shotgun that shreds armor in close-quarters compound breaches.",
      bestAttachments = "Choke Barrel • Extended Shell Tube • Reflex Mini Sight",
      accentColorKey = "magenta",
      visualVariant = 2
    ),
    WeaponEntity(
      id = "viper_smgx",
      name = "Viper SMG-X",
      category = "SMGs",
      damage = 68,
      accuracy = 80,
      range = 52,
      reloadSpeed = 92,
      fireRate = 96,
      description = "Blistering fire-rate submachine gun with near-zero hip-fire bloom for aggressive slide-and-spray entries.",
      bestAttachments = "Laser Sight • Extended Quickdraw Mag • Angled Grip",
      accentColorKey = "blue",
      visualVariant = 3
    ),
    WeaponEntity(
      id = "pulse_p7",
      name = "Pulse Sidearm P7",
      category = "Pistols",
      damage = 60,
      accuracy = 85,
      range = 44,
      reloadSpeed = 95,
      fireRate = 74,
      description = "Lightweight burst-capable sidearm designed for instant draw finishes when your primary magazine runs dry.",
      bestAttachments = "Micro Red Dot • Silencer • Fast-Eject Mag",
      accentColorKey = "emerald",
      visualVariant = 4
    ),
    WeaponEntity(
      id = "arccannon_nova",
      name = "Arc-Cannon Nova",
      category = "Special Weapons",
      damage = 92,
      accuracy = 86,
      range = 76,
      reloadSpeed = 62,
      fireRate = 70,
      description = "Experimental energy launcher firing high-impact ionized rounds that disrupt deployable shields and vehicles.",
      bestAttachments = "Overcharged Capacitor • Integrated Holo Core",
      accentColorKey = "gold",
      visualVariant = 5
    )
  )

  val pets: List<PetEntity> = listOf(
    PetEntity(
      id = "volt_panther",
      name = "Volt Panther",
      rarity = "Mythic",
      abilityName = "Shadow Surge",
      abilityDescription = "Boosts crouch-sprint agility by 15% and highlights enemy footsteps briefly on quick dashes.",
      skillDescription = "Cooldown 35s • Passive stealth dampening during tactical rotations.",
      petCombinations = "Best with Vortex Prime & Kuro Ronin for hyper-aggressive rush setups.",
      supportStat = 84,
      speedStat = 97,
      auraRange = 80,
      cooldownStat = 88,
      accentColorKey = "purple",
      visualVariant = 0
    ),
    PetEntity(
      id = "aether_fox",
      name = "Aether Fox",
      rarity = "Legendary",
      abilityName = "Prism Ping",
      abilityDescription = "Scans a 30m cone every 40 seconds to reveal trap gadgets and nearby supply caches.",
      skillDescription = "Automatically pings high-tier armor and scopes through walls for 6 seconds.",
      petCombinations = "Best with Nyx Shadow & Voidrail S-50 for recon sniper teams.",
      supportStat = 90,
      speedStat = 86,
      auraRange = 96,
      cooldownStat = 82,
      accentColorKey = "cyan",
      visualVariant = 1
    ),
    PetEntity(
      id = "cryo_owl",
      name = "Cryo Owl",
      rarity = "Epic",
      abilityName = "Frost Shielding",
      abilityDescription = "Converts 12% of medkit usage into bonus temporary frost-shield durability.",
      skillDescription = "Reduces smoke cooldown and improves healing efficiency inside the storm edge.",
      petCombinations = "Best with Nova Spark & Aegis Titan for survival-focused end circles.",
      supportStat = 96,
      speedStat = 76,
      auraRange = 85,
      cooldownStat = 84,
      accentColorKey = "blue",
      visualVariant = 2
    ),
    PetEntity(
      id = "pyro_drake",
      name = "Pyro Drake",
      rarity = "Mythic",
      abilityName = "Ember Boost",
      abilityDescription = "Extends grenade throw range by 20% and adds a brief thermal outline on hit targets.",
      skillDescription = "Empowers explosive utility radius and speeds up reload after vehicle exits.",
      petCombinations = "Best with Zephyr Pulse & Arc-Cannon Nova for explosive breach plays.",
      supportStat = 82,
      speedStat = 89,
      auraRange = 88,
      cooldownStat = 79,
      accentColorKey = "magenta",
      visualVariant = 3
    ),
    PetEntity(
      id = "mecha_hound",
      name = "Mecha Hound",
      rarity = "Legendary",
      abilityName = "Armor Link",
      abilityDescription = "Repairs 18 armor durability automatically whenever you revive a squadmate.",
      skillDescription = "Provides +20 backpack capacity for extra grenades and shield cells.",
      petCombinations = "Best with Aegis Titan & Hellfire SG-12 for frontline compound defense.",
      supportStat = 94,
      speedStat = 78,
      auraRange = 82,
      cooldownStat = 90,
      accentColorKey = "emerald",
      visualVariant = 4
    ),
    PetEntity(
      id = "nebula_lynx",
      name = "Nebula Lynx",
      rarity = "Legendary",
      abilityName = "Starlight Reflex",
      abilityDescription = "Grants 10% faster weapon switch speed and crisp ADS stability while strafing.",
      skillDescription = "Ideal companion for fast weapon-swap combos between snipers and SMGs.",
      petCombinations = "Best with Kuro Ronin & Viper SMG-X for high-tempo duelists.",
      supportStat = 80,
      speedStat = 95,
      auraRange = 76,
      cooldownStat = 92,
      accentColorKey = "gold",
      visualVariant = 5
    )
  )

  val emotes: List<EmoteEntity> = listOf(
    EmoteEntity(
      id = "cyber_crown_salute",
      name = "Cyber Crown Salute",
      category = "Victory",
      rarity = "Mythic",
      durationSec = 2.8f,
      actionCue = "Lobby & Final Circle Victory Pose",
      comboTip = "Trigger immediately after securing a squad wipe or champion finish.",
      description = "Projects a holographic neon crown above the hero before snapping into a sharp tactical salute with violet shockwaves.",
      styleScore = 96,
      energyLevel = 88,
      flairRating = 95,
      accentColorKey = "purple",
      visualVariant = 0
    ),
    EmoteEntity(
      id = "neon_moonwalk",
      name = "Neon Moonwalk",
      category = "Dance",
      rarity = "Legendary",
      durationSec = 3.4f,
      actionCue = "Continuous Rhythm Loop",
      comboTip = "Chain with squadmates in the pre-match island for synchronized light trails.",
      description = "Smooth zero-gravity glide leaving electric cyan footprints and rhythmic pulse rings across the arena floor.",
      styleScore = 94,
      energyLevel = 92,
      flairRating = 90,
      accentColorKey = "cyan",
      visualVariant = 1
    ),
    EmoteEntity(
      id = "phantom_mic_drop",
      name = "Phantom Mic Drop",
      category = "Taunt",
      rarity = "Epic",
      durationSec = 2.1f,
      actionCue = "Instant Duel Celebration",
      comboTip = "Ideal quick emote after winning a clutch 1v1 sniper or shotgun duel.",
      description = "Summons a glowing plasma microphone and drops it with a crisp magenta sonic burst.",
      styleScore = 88,
      energyLevel = 84,
      flairRating = 93,
      accentColorKey = "magenta",
      visualVariant = 2
    ),
    EmoteEntity(
      id = "apex_victory_flip",
      name = "Apex Victory Flip",
      category = "Victory",
      rarity = "Mythic",
      durationSec = 2.5f,
      actionCue = "Aerial Acrobatics + Landing Flare",
      comboTip = "Pair with Zephyr Pulse or Kuro Ronin for high-mobility highlight reels.",
      description = "Launches into a crisp mid-air backflip followed by an electric blue ground-slam aura ring.",
      styleScore = 95,
      energyLevel = 98,
      flairRating = 92,
      accentColorKey = "blue",
      visualVariant = 3
    ),
    EmoteEntity(
      id = "holo_heart_wave",
      name = "Holo Heart Wave",
      category = "Greeting",
      rarity = "Epic",
      durationSec = 2.2f,
      actionCue = "Friendly Squad Signal",
      comboTip = "Great for thanking squadmates after a clutch revive or armor drop.",
      description = "Projects floating emerald and cyan holographic sparks with an energetic friendly wave.",
      styleScore = 86,
      energyLevel = 78,
      flairRating = 89,
      accentColorKey = "emerald",
      visualVariant = 4
    ),
    EmoteEntity(
      id = "volt_power_pose",
      name = "Volt Power Pose",
      category = "Taunt",
      rarity = "Legendary",
      durationSec = 3.0f,
      actionCue = "Overcharge Surge Stance",
      comboTip = "Use behind cover before a final zone push to hype up the squad.",
      description = "Channels golden lightning arcs around both gauntlets while locking into an intimidating champion stance.",
      styleScore = 92,
      energyLevel = 96,
      flairRating = 94,
      accentColorKey = "gold",
      visualVariant = 5
    )
  )
}
