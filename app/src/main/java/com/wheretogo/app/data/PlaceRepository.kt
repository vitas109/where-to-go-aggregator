package com.wheretogo.app.data

import com.wheretogo.app.model.Category
import com.wheretogo.app.model.News
import com.wheretogo.app.model.Place
import com.wheretogo.app.model.Review

object PlaceRepository {
    
    private val places = listOf(
        // Moscow
        Place(1, "Café Latte", "Уютное кафе с авторскими кофейными напитками", "ул. Арбат, 15", "Москва", Category.CAFE, 4.5f, 128, true, "", "+7 (495) 123-45-67", "https://cafelatte.ru", "Круглосуточно"),
        Place(2, "Ресторан «Сибирь»", "Русская кухня в современном исполнении", "ул. Тверская, 28", "Москва", Category.RESTAURANT, 4.7f, 256, false, "", "+7 (495) 234-56-78", "https://sibir.ru", "12:00 - 23:00"),
        Place(3, "Квест «Заброшенная фабрика»", "Мистический квест в заброшенном здании", "пр. Мира, 45", "Москва", Category.QUEST, 4.8f, 89, false, "", "+7 (495) 345-67-89", "https://questfactory.ru", "10:00 - 22:00"),
        Place(4, "Ночной клуб «Известия»", "Один из крупнейших клубов Москвы", "Пушкинская пл., 5", "Москва", Category.CLUBS, 4.3f, 312, true, "", "+7 (495) 456-78-90", "https://izvestia.club", "Круглосуточно"),
        Place(5, "Бар «Стрелка»", "Крафтовый бар с авторскими коктейлями", "Берсеневская наб., 14", "Москва", Category.BARS, 4.6f, 178, true, "", "+7 (495) 567-89-01", "https://strelka.bar", "Круглосуточно"),
        Place(6, "Парк аттракционов «Сокольники»", "Крупнейший парк Москвы с аттракционами", "ул. Сокольнический вал, 1", "Москва", Category.PARKS, 4.4f, 567, false, "", "+7 (495) 678-90-12", "https://sokolniki.com", "06:00 - 00:00"),
        Place(7, "Третьяковская галерея", "Государственный музей русского искусства", "Лаврушинский пер., 10", "Москва", Category.MUSEUMS, 4.9f, 1024, false, "", "+7 (495) 789-01-23", "https://tretyakov.ru", "10:00 - 18:00"),
        Place(8, "Большой театр", "Государственный академический театр", "Театральная пл., 1", "Москва", Category.THEATERS, 4.9f, 2048, false, "", "+7 (495) 890-12-34", "https://bolshoi.ru", "11:00 - 19:00"),
        Place(9, "Выставка «Искусство XXI века»", "Современное искусство со всего мира", "ул. Образцова, 15", "Москва", Category.EXHIBITIONS, 4.5f, 345, false, "", "+7 (495) 901-23-45", "https://art21.ru", "10:00 - 20:00"),
        
        // Saint Petersburg
        Place(10, "Café «Баржка»", "Кафе на воде с видом на Неву", "наб. канала Грибоедова, 7", "Санкт-Петербург", Category.CAFE, 4.6f, 89, false, "", "+7 (812) 123-45-67", "https://bargka.ru", "09:00 - 23:00"),
        Place(11, "Ресторан «Европа»", "Исторический ресторан с изысканной кухней", "ул. Михайловская, 2", "Санкт-Петербург", Category.RESTAURANT, 4.8f, 456, false, "", "+7 (812) 234-56-78", "https://europe-spb.ru", "12:00 - 24:00"),
        Place(12, "Квест «Комната страха»", "Атмосферный хоррор-квест", "ул. Рубинштейна, 23", "Санкт-Петербург", Category.QUEST, 4.7f, 167, false, "", "+7 (812) 345-67-89", "https://fearroom.ru", "12:00 - 00:00"),
        Place(13, "Клуб «Космонавт»", "Легендарный музыкальный клуб", "наб. Фонтанки, 33", "Санкт-Петербург", Category.CLUBS, 4.5f, 234, true, "", "+7 (812) 456-78-90", "https://kosmonavt.club", "Круглосуточно"),
        Place(14, "Бар «Третий»", "Лакей-бар с винной картой", "ул. Маяковского, 3", "Санкт-Петербург", Category.BARS, 4.4f, 123, true, "", "+7 (812) 567-89-01", "https://thirdbar.ru", "18:00 - 02:00"),
        Place(15, "Парк аттракционов «Диво-остров»", "Крупнейший парк развлечений", "Наб. канала Грибоедова, 95", "Санкт-Петербург", Category.PARKS, 4.6f, 678, false, "", "+7 (812) 678-90-12", "https://divo-island.ru", "10:00 - 22:00"),
        Place(16, "Эрмитаж", "Государственный художественный музей", "Дворцовая пл., 2", "Санкт-Петербург", Category.MUSEUMS, 5.0f, 3456, false, "", "+7 (812) 789-01-23", "https://hermitage.ru", "10:30 - 18:00"),
        Place(17, "Мариинский театр", "Государственный академический театр", "Театральная пл., 1", "Санкт-Петербург", Category.THEATERS, 4.9f, 1567, false, "", "+7 (812) 890-12-34", "https://mariinsky.ru", "11:00 - 19:00"),
        Place(18, "Выставка «Мир Воды»", "Интерактивная выставка о воде", "наб. Обводного канала, 74", "Санкт-Петербург", Category.EXHIBITIONS, 4.3f, 234, false, "", "+7 (812) 901-23-45", "https://waterworld.ru", "10:00 - 19:00"),
        
        // Kazan
        Place(19, "Café «Своя компания»", "Уютное кафе с домашней выпечкой", "ул. Баумана, 45", "Казань", Category.CAFE, 4.4f, 67, true, "", "+7 (843) 123-45-67", "https://svoya.ru", "Круглосуточно"),
        Place(20, "Ресторан «Татарская усадьба»", "Национальная татарская кухня", "ул. Кремлёвская, 11", "Казань", Category.RESTAURANT, 4.7f, 189, false, "", "+7 (843) 234-56-78", "https://usadba-kazan.ru", "12:00 - 23:00"),
        Place(21, "Квест «Храмы Казани»", "Квест по историческим местам", "ул. Пушкина, 23", "Казань", Category.QUEST, 4.5f, 45, false, "", "+7 (843) 345-67-89", "https://kazanquest.ru", "10:00 - 22:00"),
        Place(22, "Ночной клуб «Максимилианс»", "Клуб европейского уровня", "ул. Салиха Батыева, 7", "Казань", Category.CLUBS, 4.3f, 123, true, "", "+7 (843) 456-78-90", "https://maximilians.ru", "Круглосуточно"),
        Place(23, "Бар «Harper»", "Коктейльный бар с кальянами", "ул. Университетская, 12", "Казань", Category.BARS, 4.5f, 89, true, "", "+7 (843) 567-89-01", "https://harperbar.ru", "18:00 - 03:00"),
        Place(24, "Парк «Кырлай»", "Парк аттракционов для всей семьи", "ул. Академика Сахарова, 30", "Казань", Category.PARKS, 4.4f, 234, false, "", "+7 (843) 678-90-12", "https://krlay-park.ru", "10:00 - 22:00"),
        Place(25, "Национальный музей РТ", "Музей истории Татарстана", "ул. Кремлёвская, 4", "Казань", Category.MUSEUMS, 4.6f, 345, false, "", "+7 (843) 789-01-23", "https://kazantatar.ru", "10:00 - 18:00"),
        Place(26, "Театр оперы и балета им. М. Джалиля", "Национальный театр", "площадь Свободы, 1", "Казань", Category.THEATERS, 4.7f, 234, false, "", "+7 (843) 890-12-34", "https://operakazan.ru", "11:00 - 19:00"),
        Place(27, "Выставка «Казань в миниатюре»", "Макеты достопримечательностей", "ул. Баумана, 74", "Казань", Category.EXHIBITIONS, 4.2f, 156, false, "", "+7 (843) 901-23-45", "https://kazan-mini.ru", "10:00 - 20:00"),
        
        // Sochi
        Place(28, "Café «На Пляже»", "Кафе на берегу моря", "Морской пер., 2", "Сочи", Category.CAFE, 4.5f, 89, true, "", "+7 (862) 123-45-67", "https://naplyaje.ru", "Круглосуточно"),
        Place(29, "Ресторан «Белая Русь»", "Ресторан русской кухни", "ул. Орджоникидзе, 11", "Сочи", Category.RESTAURANT, 4.6f, 167, false, "", "+7 (862) 234-56-78", "https://belayarus.ru", "12:00 - 00:00"),
        Place(30, "Квест «Побег из тюрьмы»", "Атмосферный квест", "ул. Войкова, 5", "Сочи", Category.QUEST, 4.4f, 56, false, "", "+7 (862) 345-67-89", "https://escape-sochi.ru", "10:00 - 22:00"),
        Place(31, "Ночной клуб «Планета»", "Клуб на морской набережной", "Наб. адмирала Трибуца, 2", "Сочи", Category.CLUBS, 4.2f, 234, true, "", "+7 (862) 456-78-90", "https://planeta-sochi.ru", "Круглосуточно"),
        Place(32, "Бар «Малина»", "Летний бар на пляже", "Курортный пр., 15", "Сочи", Category.BARS, 4.3f, 78, true, "", "+7 (862) 567-89-01", "https://malina-bar.ru", "12:00 - 02:00"),
        Place(33, "Парк «Ривьера»", "Парк развлечений и отдыха", "ул. Егорова, 1", "Сочи", Category.PARKS, 4.5f, 345, false, "", "+7 (862) 678-90-12", "https://riviera-sochi.ru", "08:00 - 00:00"),
        Place(34, "Музей истории Сочи", "Музей истории города", "ул. Воровского, 54", "Сочи", Category.MUSEUMS, 4.3f, 123, false, "", "+7 (862) 789-01-23", "https://sochimuseum.ru", "10:00 - 18:00"),
        Place(35, "Зимний театр", "Театр в центре города", "ул. Театральная, 2", "Сочи", Category.THEATERS, 4.4f, 89, false, "", "+7 (862) 890-12-34", "https://wintertheatre.ru", "11:00 - 19:00"),
        Place(36, "Выставка «Подводный мир»", "Аквариум и выставка морских обитателей", "Морской пер., 8", "Сочи", Category.EXHIBITIONS, 4.6f, 267, false, "", "+7 (862) 901-23-45", "https://underwater.ru", "10:00 - 19:00"),
        
        // Yekaterinburg
        Place(37, "Café «Мёд»", "Кафе-кондитерская с авторскими десертами", "ул. Вайнера, 8", "Екатеринбург", Category.CAFE, 4.7f, 145, true, "", "+7 (343) 123-45-67", "https://med-cafe.ru", "Круглосуточно"),
        Place(38, "Ресторан «Трувор»", "Ресторан уральской кухни", "ул. Ленина, 25", "Екатеринбург", Category.RESTAURANT, 4.6f, 234, false, "", "+7 (343) 234-56-78", "https://trumor.ru", "12:00 - 23:00"),
        Place(39, "Квест «Секретная лаборатория»", "Научный квест-приключение", "ул. 8 Марта, 13", "Екатеринбург", Category.QUEST, 4.8f, 89, false, "", "+7 (343) 345-67-89", "https://secretlab.ru", "10:00 - 22:00"),
        Place(40, "Клуб «Премьер»", "Концертный зал и ночной клуб", "ул. Кузнечная, 1", "Екатеринбург", Category.CLUBS, 4.4f, 178, true, "", "+7 (343) 456-78-90", "https://premier-club.ru", "Круглосуточно"),
        Place(41, "Бар «Чукотка»", "Бар с этнической атмосферой", "ул. Пушкина, 10", "Екатеринбург", Category.BARS, 4.5f, 112, true, "", "+7 (343) 567-89-01", "https://chukotka.bar", "18:00 - 03:00"),
        Place(42, "Парк «Маяковский»", "Парк культуры и отдыха", "ул. Луначарского, 95", "Екатеринбург", Category.PARKS, 4.3f, 289, false, "", "+7 (343) 678-90-12", "https://mayakovsky-park.ru", "06:00 - 00:00"),
        Place(43, "Музей изобразительных искусств", "Государственный музей", "ул. Воеводина, 5", "Екатеринбург", Category.MUSEUMS, 4.6f, 234, false, "", "+7 (343) 789-01-23", "https://usim.ru", "10:00 - 18:00"),
        Place(44, "Свердловский театр музкомедии", "Театр музыкальной комедии", "ул. Советская, 39", "Екатеринбург", Category.THEATERS, 4.5f, 167, false, "", "+7 (343) 890-12-34", "https://uralmusic.ru", "11:00 - 19:00"),
        Place(45, "Выставка «Наш Урал»", "Выставка уральского искусства", "ул. Добролюбова, 19", "Екатеринбург", Category.EXHIBITIONS, 4.4f, 123, false, "", "+7 (343) 901-23-45", "https://nashural.ru", "10:00 - 19:00")
    )

    private val reviews = mutableListOf(
        Review(1, 1, "Анна К.", 5.0f, "Отличный кофе, очень уютная атмосфера!", "15.02.2026"),
        Review(2, 1, "Иван П.", 4.0f, "Хорошее место для встреч с друзьями", "14.02.2026"),
        Review(3, 2, "Мария С.", 5.0f, "Великолепная кухня, рекомендую!", "13.02.2026"),
        Review(4, 3, "Дмитрий В.", 4.5f, "Страшный и интересный квест!", "12.02.2026"),
        Review(5, 7, "Елена Т.", 5.0f, "Обязательно к посещению!", "11.02.2026"),
        Review(6, 8, "Сергей Л.", 5.0f, "Незабываемое впечатление!", "10.02.2026"),
        Review(7, 16, "Алексей Н.", 5.0f, "Шедевры мирового искусства!", "09.02.2026"),
        Review(8, 17, "Наталья М.", 4.8f, "Балет на высшем уровне", "08.02.2026")
    )

    private val newsList = listOf(
        News(1, "Новое меню в Café Latte", "Café Latte представил новую линейку авторских кофейных напитков с сезонными ингредиентами", 1, "Café Latte", "15.02.2026", ""),
        News(2, "Концерт в Космонавте", "В легендарном клубе Космонавт состоится выступление группы Tesla Boy", 13, "Клуб «Космонавт»", "14.02.2026", ""),
        News(3, "Выставка в Третьяковке", "Открылась выставка работ Ильи Репина к 180-летию со дня рождения", 7, "Третьяковская галерея", "13.02.2026", ""),
        News(4, "Премьера в Большом театре", "Состоялась премьера балета «Жизель» в новой постановке", 8, "Большой театр", "12.02.2026", ""),
        News(5, "Новый аттракцион в Сокольниках", "В парке Сокольники открылся новый американские горки", 6, "Парк «Сокольники»", "11.02.2026", ""),
        News(6, "Фестиваль еды в Эрмитаже", "На Дворцовой площади проходит гастрономический фестиваль", 16, "Эрмитаж", "10.02.2026", ""),
        News(7, "Обновление меню в Трувор", "Ресторан Трувор представил новое меню блюд уральской кухни", 38, "Ресторан «Трувор»", "09.02.2026", ""),
        News(8, "Квест-тур по Казани", "Запущен новый квест-тур по историческим местам Казани", 21, "Квест «Храмы Казани»", "08.02.2026", "")
    )

    fun getAllPlaces(): List<Place> = places

    fun getPlacesByCity(city: String): List<Place> = places.filter { it.city == city }

    fun getPlacesByCategory(category: Category): List<Place> = places.filter { it.category == category }

    fun getPlacesByCityAndCategory(city: String, category: Category): List<Place> = 
        places.filter { it.city == city && it.category == category }

    fun searchPlaces(
        query: String = "",
        city: String? = null,
        category: Category? = null,
        is24Hours: Boolean? = null,
        sortByRating: Boolean = false
    ): List<Place> {
        var result = places

        if (query.isNotBlank()) {
            result = result.filter { 
                it.name.contains(query, ignoreCase = true) || 
                it.description.contains(query, ignoreCase = true) ||
                it.address.contains(query, ignoreCase = true)
            }
        }

        if (city != null && city.isNotBlank() && city != "Все города") {
            result = result.filter { it.city == city }
        }

        if (category != null) {
            result = result.filter { it.category == category }
        }

        if (is24Hours == true) {
            result = result.filter { it.is24Hours }
        }

        if (sortByRating) {
            result = result.sortedByDescending { it.rating }
        }

        return result
    }

    fun getRandomPlace(city: String, category: Category): Place? {
        return getPlacesByCityAndCategory(city, category).randomOrNull()
    }

    fun getAllCities(): List<String> = places.map { it.city }.distinct().sorted()

    fun getAllCategories(): List<Category> = Category.values().toList()

    fun getReviewsByPlaceId(placeId: Int): List<Review> = reviews.filter { it.placeId == placeId }

    fun addReview(review: Review) {
        reviews.add(review)
    }

    fun getNews(): List<News> = newsList

    fun getNewsByPlaceId(placeId: Int): List<News> = newsList.filter { it.placeId == placeId }
}
