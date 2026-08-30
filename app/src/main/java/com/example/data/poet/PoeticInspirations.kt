package com.example.data.poet

data class InspirationPrompt(
    val title: String,
    val thought: String,
    val mood: String,
    val samplePoem: String
)

object PoeticInspirations {
    val samplePrompts = listOf(
        InspirationPrompt(
            title = "Awe",
            thought = "you are so beautiful",
            mood = "Romantic & Tender",
            samplePoem = "God must have smiled the day He painted your soul, because even the stars look unfinished beside you."
        ),
        InspirationPrompt(
            title = "Solitude",
            thought = "drinking morning coffee alone in the quiet",
            mood = "Grounded & Earthy",
            samplePoem = "The morning holds its breath in the steam above the porcelain cup. For a brief span of minutes, the world asks nothing of me, and the quiet feels like forgiveness."
        ),
        InspirationPrompt(
            title = "Longing",
            thought = "I miss you more than words can say",
            mood = "Melancholic & Reflective",
            samplePoem = "Distance is only an illusion of geography; every quiet room I enter carries the invisible weight of your absence. Even the air seems to remember where you used to stand."
        ),
        InspirationPrompt(
            title = "Rain",
            thought = "listening to rain against the glass at midnight",
            mood = "Bittersweet & Nostalgic",
            samplePoem = "The sky taps gently against the windowpane, whispering secrets it carried across oceans. It is the gentlest lullaby for a mind that forgot how to rest."
        ),
        InspirationPrompt(
            title = "Hope",
            thought = "feeling hope after a very long darkness",
            mood = "Luminous & Ethereal",
            samplePoem = "Light does not arrive with a trumpet; it creeps in like dawn over cold hills, quietly deciding that darkness has ruled long enough. The heart, though battered, learns to soften again."
        ),
        InspirationPrompt(
            title = "Passing Time",
            thought = "watching summer turn into autumn",
            mood = "Bittersweet & Nostalgic",
            samplePoem = "The trees surrender their emerald crowns without a fight, turning gold before they let go. It is a quiet lesson in how to release what you love with grace."
        ),
        InspirationPrompt(
            title = "Fatigue",
            thought = "I am so tired of carrying everything",
            mood = "Melancholic & Reflective",
            samplePoem = "My shoulders have become weary monuments to battles no one saw me fight. Tonight, I wish only to set down the armor and let the stillness cradle what is left."
        ),
        InspirationPrompt(
            title = "Serenity",
            thought = "the sea at twilight",
            mood = "Awe & Celestial",
            samplePoem = "The tide comes in like an ancient tide of memory, dissolving the edges of the day into lavender foam. Standing at the shore, even my heaviest thoughts become weightless as driftwood."
        )
    )

    val quickEmotions = listOf(
        "Longing",
        "Quiet Joy",
        "Heartbreak",
        "Serenity",
        "Homesick",
        "Wonder",
        "Gratitude",
        "Wanderlust",
        "Melancholy",
        "Falling in love",
        "Peace after storm",
        "Midnight thoughts"
    )

    val luckySparks = listOf(
        InspirationPrompt("Midnight Rain", "listening to raindrops racing down my bedroom window", "Bittersweet & Nostalgic", "The clouds weep softly for things we never said, turning the night into an emerald lullaby.\n\nEach droplet traces a quiet memory against the glass, washing away the restless dust of yesterday until nothing remains but the silver stillness of grace."),
        InspirationPrompt("A Secret Smile", "thinking of you in the middle of a crowded room", "Romantic & Tender", "Among a hundred wandering voices, your memory is the quiet melody I hum under my breath.\n\nThe noise of the world recedes like an outgoing tide, and in that fleeting sanctuary, my heart finds its truest cadence."),
        InspirationPrompt("Golden Dusk", "watching sunlight slip behind the hills", "Awe & Celestial", "The sun bows low, draping the sky in velvet amber, reminding the earth that rest is a sacred art.\n\nShadows stretch long across the hills, carrying the quiet promise that even the darkest night is only the universe holding its breath for dawn."),
        InspirationPrompt("Ancient Paper", "the smell of an old bookstore on a rainy afternoon", "Grounded & Earthy", "Centuries of quiet whispers pressed into yellowed leaves, waiting for someone to remember.\n\nBetween these weathered covers, time stands still, offering a humble sanctuary where wandering thoughts may rest their weary heads."),
        InspirationPrompt("Unspoken Grace", "forgiving myself for what I did not know then", "Luminous & Ethereal", "We are all walking through our own gentle dawn, learning to love the person we were in the dark.\n\nLet the heavy armor fall to the earth; what broke you was never meant to define you, but to let the morning light reach the places you kept hidden."),
        InspirationPrompt("Ocean Horizon", "standing barefoot where the tide touches sand", "Awe & Celestial", "The sea breathes in and out, washing away the stubborn footprints of my anxieties.\n\nStanding where the continent surrenders to infinity, my smallest griefs dissolve into endless blue, leaving only reverence and quiet courage."),
        InspirationPrompt("Warm Hearth", "holding a warm cup between cold hands", "Grounded & Earthy", "Simple warmth is an ancient kindness, cradling the tired fingers of a wandering soul.\n\nIn the quiet curl of rising steam, the hurry of the world dissolves, and for a sacred moment, existing is more than enough."),
        InspirationPrompt("Starlight Gaze", "looking up at the stars and feeling wonderfully small", "Awe & Celestial", "The cosmos does not demand our perfection; it only asks that we look up and wonder.\n\nUnderneath the vast canopy of galaxies, we are fleeting sparks of consciousness, yet loved by the very mystery that spun the stars."),
        InspirationPrompt("Autumn Leaves", "watching crisp golden leaves fall slowly to earth", "Bittersweet & Nostalgic", "To let go is not defeat; it is the tree's gentle preparation for another spring.\n\nThey dance on amber breezes as they fall, teaching us that there is a quiet elegance in releasing what has run its course."),
        InspirationPrompt("First Light", "the absolute silence before the sun rises", "Luminous & Ethereal", "Dawn arrives without noise, softly repainting the sky with the promise of a clean slate.\n\nBefore the world awakes to judge or hurry, the quiet hour whispers that you are allowed to begin again.")
    )

    fun getRandomLuckySpark(): InspirationPrompt {
        return luckySparks.random()
    }
}
