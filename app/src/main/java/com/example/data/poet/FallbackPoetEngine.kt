package com.example.data.poet

import java.util.Locale

object FallbackPoetEngine {
    fun generateProse(input: String, style: String): String {
        val lower = input.lowercase(Locale.ROOT).trim()

        if (lower.contains("beautiful") || lower.contains("pretty") || lower.contains("gorgeous")) {
            return "God must have smiled the day He painted your soul, because even the stars look unfinished beside you.\n\nThere is an unhurried grace in the way you exist, turning the simplest corridor into a sunlit meadow. When you speak, the chaos of the world softens into rhythm, and all the hurried hours learn to pause and admire what true beauty was meant to be."
        }
        if (lower.contains("miss you") || lower.contains("missing") || lower.contains("longing")) {
            return "Distance is merely an illusion of geography; every quiet room I enter carries the invisible weight of your absence, as if the air itself remembers where you used to breathe.\n\nI catch your laughter in the cadence of passing songs, and in the twilight silence, my thoughts wander toward you like homeward birds across an open sea."
        }
        if (lower.contains("rain") || lower.contains("storm") || lower.contains("water")) {
            return "The sky taps softly against the glass, releasing sorrow it carried across thousand-mile winds. In the silver hush of the downpour, even the restless heart finds permission to lay its burdens down.\n\nEach falling droplet washes away the dust of yesterday, whispering that what feels like breaking is only the earth learning how to bloom again."
        }
        if (lower.contains("love") || lower.contains("heart") || lower.contains("fall in love")) {
            return "To love you is to watch morning arrive in a place that had only known winter. You are the quiet miracle my hurried life was always waiting to notice.\n\nIn your gaze, the world ceases to be a race against time and becomes a temple of quiet wonders, where every beat of my heart finds its truest home."
        }
        if (lower.contains("tired") || lower.contains("exhausted") || lower.contains("sleep") || lower.contains("heavy")) {
            return "My shoulders have become weary sanctuaries for burdens no one ever saw me lift. Tonight, I yield to the quiet, letting the darkness wrap around me like a mother's wool blanket.\n\nThere is no shame in closing your eyes and setting down the armor. Even the restless oceans sleep at midnight, and the moon watches over all who need to heal."
        }
        if (lower.contains("coffee") || lower.contains("tea") || lower.contains("morning")) {
            return "The morning holds its breath in the steam rising above the warm cup. For a handful of golden moments, the world asks nothing of me, and the stillness tastes like grace.\n\nBefore the clock begins its demanding stride, I sit with the quiet sunlight, gathering the gentle strength to greet whatever the day may bring."
        }
        if (lower.contains("sad") || lower.contains("grief") || lower.contains("cry") || lower.contains("crying") || lower.contains("hurt")) {
            return "Grief is love with no place to go, folding itself into the quiet creases of our days. Even so, the shattered pieces catch the light and prove we were capable of something vast.\n\nDo not rush through the weeping; sorrow is not the end of the song, but the deep cello note that gives the melody its unforgettable depth."
        }
        if (lower.contains("hope") || lower.contains("light") || lower.contains("dream") || lower.contains("tomorrow")) {
            return "Hope does not arrive with a fanfare of horns; it settles like a single amber spark upon cold hearthstones. Softly, inevitably, it whispers that winter does not get the final word.\n\nTomorrow stands waiting behind the veil of dawn, holding an unwritten page and an open horizon for whoever dares to begin again."
        }
        if (lower.contains("sea") || lower.contains("ocean") || lower.contains("wave") || lower.contains("beach")) {
            return "The tide washes over ancient sands, forgiving the shores for every scar left by the storm. Standing at the water's edge, my smallest worries dissolve into endless blue.\n\nHere, where the infinite touches the shoreline, the rhythm of the waves reminds the soul that life was made for depth, not shallow fears."
        }
        if (lower.contains("solitude") || lower.contains("alone") || lower.contains("quiet") || lower.contains("silence")) {
            return "Solitude is not an empty room, but a sacred sanctuary where the scattered fragments of who you are finally come home to rest. In the silence, you remember how to breathe without hesitation.\n\nAway from the noise and expectations of the crowd, you rediscover the quiet compass within your own heart."
        }
        if (lower.contains("nostalgia") || lower.contains("memory") || lower.contains("past") || lower.contains("remember")) {
            return "Old memories linger like the scent of dried lavender tucked between forgotten pages. We cannot step backward into those sunlit rooms, yet their warmth never truly leaves our hands.\n\nTime may carry us forward on its relentless river, but love preserves every golden afternoon in the quiet museum of the soul."
        }

        // Generic evocative elevation based on style
        return when {
            style.contains("Romantic", ignoreCase = true) ->
                "In the tender grammar of the heart, '$input' becomes a sacred cadence—a quiet promise whispered between the shadows, where two souls recognize each other without needing to speak.\n\nEvery word is an offering, every breath a gentle voyage toward the one who makes the entire universe feel like home."
            style.contains("Luminous", ignoreCase = true) ->
                "Like starlight traveling across centuries just to grace the dark, the essence of '$input' glows with a luminous grace, turning an ordinary second into a timeless reverence.\n\nIt shines through the cracks of daily life, illuminating the quiet marvels that only a receptive spirit can witness."
            style.contains("Melancholic", ignoreCase = true) ->
                "A soft ache lingers in the spaces left behind by '$input', much like rain lingering upon pine needles after the storm has drifted away into the evening mist.\n\nYet within this poignant stillness lies a rare and honest beauty, reminding us that to feel deeply is the greatest privilege of being alive."
            style.contains("Grounded", ignoreCase = true) ->
                "There is an honest beauty in '$input'—rooted deep like ancient cedar trees, holding the scent of petrichor, wild earth, and the unwavering warmth of hearth-fire.\n\nIt strips away the frivolous and stands firm against the winds, anchored in the simple truth of who we are."
            style.contains("Bittersweet", ignoreCase = true) ->
                "Like golden leaves drifting on October breezes, '$input' carries the amber hue of time passing, beautiful precisely because it cannot stay forever.\n\nWe cherish the moment not in spite of its fleeting nature, but because its brevity makes every second precious beyond measure."
            else ->
                "Behind the simple words of '$input' lies a quiet universe of feeling, where an unuttered longing finds its voice in the gentle rhythm of the dusk.\n\nIt unfolds slowly like a secret flower, releasing its fragrance into the quiet air of memory and contemplation."
        }
    }
}
