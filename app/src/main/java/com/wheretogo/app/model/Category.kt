package com.wheretogo.app.model

enum class Category(val displayName: String, val colorResName: String) {
    CAFE("Кафе", "category_cafe"),
    RESTAURANT("Рестораны", "category_restaurant"),
    QUEST("Квесты", "category_quest"),
    CLUBS("Клубы", "category_clubs"),
    BARS("Бары", "category_bars"),
    PARKS("Парки аттракционов", "category_parks"),
    MUSEUMS("Музеи", "category_museums"),
    THEATERS("Театры", "category_theaters"),
    EXHIBITIONS("Выставки", "category_exhibitions")
}
