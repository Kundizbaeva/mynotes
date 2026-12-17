package com.ai.mynotes

import com.ai.mynotes.PersonModel

data class PersonModel(
    val id: Int,
    val name: String,
    val image: String,
)


val personList = listOf(
    PersonModel(id = 0, name = "Durdana", image = "https://picsum.photos/id/324/100/100"),
    PersonModel(id = 1, name = "Gulbanu", image = "https://picsum.photos/id/32/100/100"),
    PersonModel(id = 2, name = "Bagdat", image = "https://picsum.photos/id/43/100/100"),
    PersonModel(id = 3, name = "Gulshat", image = "https://picsum.photos/id/23/100/100"),
    PersonModel(id = 4, name = "Sultanbek", image = "https://picsum.photos/id/21/100/100"),
    PersonModel(id = 5, name = "Shahsanem", image = "https://picsum.photos/id/230/100/100"),
    PersonModel(id = 6, name = "Dastanbek", image = "https://picsum.photos/id/232/100/100"),
    PersonModel(id = 7, name = "Gulchehra", image = "https://picsum.photos/id/237/100/100"),
    PersonModel(id = 8, name = "Mels", image = "https://picsum.photos/id/241/100/100"),
    PersonModel(id = 9, name = "Albina", image = "https://picsum.photos/id/151/100/100"),
    PersonModel(id = 10, name = "Gozzalqan", image = "https://picsum.photos/id/112/100/100"),
    PersonModel(id = 10, name = "Gozzalqan", image = "https://picsum.photos/id/302/100/100"),
    PersonModel(id = 11, name = "Tumaris", image = "https://picsum.photos/id/91/100/100"),
    )
