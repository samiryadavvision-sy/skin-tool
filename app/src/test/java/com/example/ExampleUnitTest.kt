package com.example

import com.example.data.local.ItemType
import com.example.data.repository.EliteRepository
import com.example.data.seed.EliteSeedData
import com.example.ui.components.resolveItemDrawable
import com.example.ui.viewmodel.CollectionTab
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class ExampleUnitTest {
  @Test
  fun `seed data includes all required guides and categories`() {
    val guideTitles = EliteSeedData.guides.map { it.title }
    assertEquals(8, guideTitles.size)
    assertTrue(guideTitles.containsAll(listOf(
      "Beginner Guide",
      "Advanced Guide",
      "Elite Strategy",
      "Battle Tips",
      "Survival Tips",
      "Pro Player Tips",
      "Best Settings",
      "Game Techniques"
    )))

    val vehicleCategories = EliteSeedData.vehicles.map { it.category }.toSet()
    assertEquals(
      setOf(
        "Sports Cars",
        "Monster Trucks",
        "Motorcycles",
        "Jeeps",
        "Special Vehicles",
        "Premium Vehicles"
      ),
      vehicleCategories
    )

    val weaponCategories = EliteSeedData.weapons.map { it.category }.toSet()
    assertEquals(
      setOf(
        "Assault Rifles",
        "Sniper Rifles",
        "Shotguns",
        "SMGs",
        "Pistols",
        "Special Weapons"
      ),
      weaponCategories
    )

    assertEquals(10, EliteSeedData.characters.size)
    assertEquals(10, EliteSeedData.vehicles.size)
    assertEquals(10, EliteSeedData.weapons.size)
    assertEquals(10, EliteSeedData.pets.size)
    assertEquals(10, EliteSeedData.emotes.size)
  }

  @Test
  fun `all 50 game items map to unique individual drawables`() {
    val resolvedDrawables = buildList {
      EliteSeedData.characters.forEach { add(resolveItemDrawable(ItemType.CHARACTER, it.id)) }
      EliteSeedData.vehicles.forEach { add(resolveItemDrawable(ItemType.VEHICLE, it.id)) }
      EliteSeedData.weapons.forEach { add(resolveItemDrawable(ItemType.WEAPON, it.id)) }
      EliteSeedData.pets.forEach { add(resolveItemDrawable(ItemType.PET, it.id)) }
      EliteSeedData.emotes.forEach { add(resolveItemDrawable(ItemType.EMOTE, it.id)) }
    }
    assertEquals(50, resolvedDrawables.size)
    assertEquals(50, resolvedDrawables.toSet().size)
    assertEquals(CollectionTab.ALL, CollectionTab.entries.first())
  }

  @Test
  fun `composite key and routes are deterministic`() {
    assertEquals("GUIDE:beginner_guide", EliteRepository.compositeKey(ItemType.GUIDE, "beginner_guide"))
    assertEquals("weapon_detail/nebula_ar9", Routes.weaponDetail("nebula_ar9"))
    assertEquals("emote_detail/cyber_crown_salute", Routes.emoteDetail("cyber_crown_salute"))
  }
}
