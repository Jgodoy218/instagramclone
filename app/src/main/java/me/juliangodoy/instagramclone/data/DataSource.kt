package me.juliangodoy.instagramclone.data

import me.juliangodoy.instagramclone.model.Post
import me.juliangodoy.instagramclone.model.Story

object DataSource {

    fun getPosts(): List<Post> = listOf(
        Post(
            id = 1,
            username = "julian_dev",
            profileImageUrl = "https://i.pravatar.cc/200?img=12",
            imageUrl = "https://picsum.photos/seed/newpost1/800/800",
            likes = 950,
            caption = "Probando mi clon de Instagram en Jetpack Compose 🚀"
        ),
        Post(
            id = 2,
            username = "mobile_creator",
            profileImageUrl = "https://i.pravatar.cc/200?img=22",
            imageUrl = "https://picsum.photos/seed/newpost2/800/800",
            likes = 430,
            caption = "Creando interfaces modernas con Compose 🎨",
            isLiked = true
        ),
        Post(
            id = 3,
            username = "dev_latam",
            profileImageUrl = "https://i.pravatar.cc/200?img=33",
            imageUrl = "https://picsum.photos/seed/newpost3/800/800",
            likes = 1340,
            caption = "Programando apps Android desde Latinoamérica 💻"
        ),
        Post(
            id = 4,
            username = "compose_master",
            profileImageUrl = "https://i.pravatar.cc/200?img=41",
            imageUrl = "https://picsum.photos/seed/newpost4/800/800",
            likes = 3890,
            caption = "Jetpack Compose simplifica mucho el UI 😍"
        ),
        Post(
            id = 5,
            username = "android_world",
            profileImageUrl = "https://i.pravatar.cc/200?img=15",
            imageUrl = "https://picsum.photos/seed/newpost5/800/800",
            likes = 720,
            caption = "Aprendiendo arquitectura limpia en Android 🧠"
        ),
        Post(
            id = 6,
            username = "kotlin_power",
            profileImageUrl = "https://i.pravatar.cc/200?img=52",
            imageUrl = "https://picsum.photos/seed/newpost6/800/800",
            likes = 2600,
            caption = "Kotlin es uno de los mejores lenguajes ❤️",
            isLiked = true
        ),
        Post(
            id = 7,
            username = "tech_explorer",
            profileImageUrl = "https://i.pravatar.cc/200?img=63",
            imageUrl = "https://picsum.photos/seed/newpost7/800/800",
            likes = 510,
            caption = "Siempre explorando nuevas tecnologías 🔍"
        ),
        Post(
            id = 8,
            username = "ui_designer",
            profileImageUrl = "https://i.pravatar.cc/200?img=28",
            imageUrl = "https://picsum.photos/seed/newpost8/800/800",
            likes = 1890,
            caption = "Diseño limpio y minimalista para apps 📱"
        ),
        Post(
            id = 9,
            username = "code_daily",
            profileImageUrl = "https://i.pravatar.cc/200?img=36",
            imageUrl = "https://picsum.photos/seed/newpost9/800/800",
            likes = 640,
            caption = "Programando todos los días para mejorar 💪"
        ),
        Post(
            id = 10,
            username = "android_future",
            profileImageUrl = "https://i.pravatar.cc/200?img=44",
            imageUrl = "https://picsum.photos/seed/newpost10/800/800",
            likes = 3100,
            caption = "El futuro del desarrollo Android es Compose ⚡"
        )
    )

    fun getStories(): List<Story> = listOf(
        Story(1, "Tu historia", "", hasSeen = false),
        Story(2, "julian_dev", "https://i.pravatar.cc/200?img=12"),
        Story(3, "android_latam", "https://i.pravatar.cc/200?img=25"),
        Story(4, "compose_guru", "https://i.pravatar.cc/200?img=31", hasSeen = true),
        Story(5, "mobile_artist", "https://i.pravatar.cc/200?img=45"),
        Story(6, "kotlin_dev", "https://i.pravatar.cc/200?img=50", hasSeen = true),
        Story(7, "tech_daily", "https://i.pravatar.cc/200?img=60")
    )
}