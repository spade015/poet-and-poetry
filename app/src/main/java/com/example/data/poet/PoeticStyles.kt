package com.example.data.poet

data class PoeticStyle(
    val name: String,
    val description: String,
    val iconName: String,
    val promptModifier: String
)

object PoeticStyles {
    val styles = listOf(
        PoeticStyle(
            name = "Romantic & Tender",
            description = "Intimate warmth, deep affection, and delicate heartstrings.",
            iconName = "Favorite",
            promptModifier = "Emphasize tender affection, intimate warmth, and gentle devotion."
        ),
        PoeticStyle(
            name = "Luminous & Ethereal",
            description = "Starlight, dawn, grace, and shimmering transcendent imagery.",
            iconName = "AutoAwesome",
            promptModifier = "Infuse celestial light, starlight, dawn, and transcendent wonder."
        ),
        PoeticStyle(
            name = "Melancholic & Reflective",
            description = "Shadows, rain, soft yearning, and quiet poignant truths.",
            iconName = "WaterDrop",
            promptModifier = "Lean into quiet introspection, poignant longing, and gentle sorrow."
        ),
        PoeticStyle(
            name = "Grounded & Earthy",
            description = "Petrichor, ancient wood, salt, soil, and sensory human truth.",
            iconName = "Spa",
            promptModifier = "Anchor the words in sensory natural elements, soil, cedar, tea, and tangible human touch."
        ),
        PoeticStyle(
            name = "Bittersweet & Nostalgic",
            description = "Golden hour memories, faded letters, and passing seasons.",
            iconName = "HourglassBottom",
            promptModifier = "Evoke amber nostalgia, cherished memories, and the graceful passing of time."
        ),
        PoeticStyle(
            name = "Awe & Celestial",
            description = "Vast skies, cosmic echoes, and breathtaking perspective.",
            iconName = "WbSunny",
            promptModifier = "Expand into grand cosmic horizons, silent oceans, and deep timeless perspective."
        )
    )
}
