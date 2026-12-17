package com.example

import com.example.data.local.ItemType
import com.example.data.repository.EliteRepository
import com.example.data.seed.EliteSeedData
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

    assertEquals(6, EliteSeedData.characters.size)
    assertEquals(6, EliteSeedData.pets.size)
    assertEquals(6, EliteSeedData.emotes.size)
  }

  @Test
  fun `composite key and routes are deterministic`() {
    assertEquals("GUIDE:beginner_guide", EliteRepository.compositeKey(ItemType.GUIDE, "beginner_guide"))
    assertEquals("weapon_detail/nebula_ar9", Routes.weaponDetail("nebula_ar9"))
    assertEquals("emote_detail/cyber_crown_salute", Routes.emoteDetail("cyber_crown_salute"))
  }
}
