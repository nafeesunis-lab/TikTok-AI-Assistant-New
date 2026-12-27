package com.nafees.tiktokaiassistant.data

/**
 * Offline content generator.
 *
 * Zaroori note: Ye real AI nahi hai. Ye tayyar templates aur hashtag/idea
 * banks se content banata hai, is liye bina internet ke bhi chalta hai.
 * Real AI ke liye backend server aur API key chahiye hoti hai, aur API key
 * kabhi app ke andar hardcode nahi karni chahiye.
 */
object ContentGenerator {

    val captionTones = listOf(
        "Funny", "Motivational", "Attitude", "Romantic", "Islamic", "Business"
    )

    val hashtagCategories = listOf(
        "Viral / General", "Comedy", "Food", "Travel",
        "Fashion", "Fitness", "Islamic", "Business"
    )

    val ideaCategories = listOf(
        "Comedy", "Food", "Travel", "Fashion",
        "Fitness", "Islamic", "Business", "Education"
    )

    private val captionTemplates: Map<String, List<String>> = mapOf(
        "Funny" to listOf(
            "POV: {topic} ne sab ko hansa diya 😂🔥 End tak dekho, maza aayega!",
            "Jab {topic} ho jaye to reaction aisa hi hota hai 🤣💀",
            "{topic} — ye wala scene miss mat karna 😂👇 Comment mein batao kaisa laga!",
            "Maine socha tha normal hoga, phir {topic} ho gaya 😭😂",
            "{topic} part 2 chahiye to comment karo 😂🔥",
            "Ye {topic} dekh kar hansi nahi rukegi 🤣🤣"
        ),
        "Motivational" to listOf(
            "Mehnat kabhi zaya nahi jati 💪 {topic} is baat ka saboot hai 🔥",
            "Har din ek naya mauqa hai. {topic} se shuruaat karo, rukna mat! 🚀",
            "Success unhi ko milti hai jo haar nahi mante ✨ {topic} 💯",
            "Chhoti shuruaat, bada khawab 🌱 {topic}",
            "Waqt sab ka aata hai, bas sabr aur mehnat chahiye ⏳💪 {topic}",
            "Apne kal se behtar bano 🔥 {topic}"
        ),
        "Attitude" to listOf(
            "Hum wahan khade hote hain jahan matter bade hote hain 😎🔥 {topic}",
            "Style apna, rules apne 👑 {topic}",
            "Log kya kahenge, ye sochna chhod diya hai 💯😎 {topic}",
            "Naam hi kaafi hai 🔥👑 {topic}",
            "Hum se jalne wale bhi kamaal karte hain, mehfilen khud ki sajate hain aur charche hamare karte hain 😎 {topic}",
            "Attitude to bachpan se hai 😎🔥 {topic}"
        ),
        "Romantic" to listOf(
            "Tum mile to laga, zindagi mil gayi ❤️ {topic}",
            "Har lamha tumhare saath khaas hai 💕 {topic}",
            "Mohabbat lafzon ki mohtaaj nahi hoti ❤️✨ {topic}",
            "Teri muskurahat hi meri duniya hai 😍 {topic}",
            "Door ho kar bhi paas ho tum 💖 {topic}",
            "Ishq mein haar bhi jeet lagti hai ❤️ {topic}"
        ),
        "Islamic" to listOf(
            "Allah par bharosa rakho, woh behtareen karne wala hai 🤲 {topic}",
            "Sabr ka phal meetha hota hai 🌙 {topic}",
            "Duniya ki mohabbat dhoka hai, Allah ki mohabbat sukoon hai 🤲✨ {topic}",
            "Har mushkil ke baad asani hai 📖 {topic}",
            "Namaz dil ka sukoon hai 🤲 {topic}",
            "Shukar karo, Allah aur dega 🌙 {topic}"
        ),
        "Business" to listOf(
            "Chhota business, bade khawab 💼🚀 {topic}",
            "Customer ki khushi hi hamari kamyabi hai 🤝 {topic}",
            "Quality par kabhi compromise nahi 💯 {topic}",
            "Order karne ke liye inbox karein 📩 {topic}",
            "Mehnat + imandari = kamyabi 💼 {topic}",
            "Aaj ki offer miss mat karein! 🔥 {topic}"
        )
    )

    private val hashtagBanks: Map<String, List<String>> = mapOf(
        "Viral / General" to listOf(
            "#fyp", "#foryou", "#foryoupage", "#viral", "#trending",
            "#tiktokpakistan", "#pakistan", "#viralvideo", "#trend", "#fypシ",
            "#foru", "#tiktokviral", "#explore", "#shorts", "#video",
            "#love", "#funny", "#like", "#follow", "#reels"
        ),
        "Comedy" to listOf(
            "#funny", "#comedy", "#hansi", "#mazak", "#funnyvideo",
            "#comedypakistan", "#desicomedy", "#jokes", "#memes", "#funnyreels",
            "#pakistanicomedy", "#funnytiktok", "#comedyvideo", "#lol", "#hasna"
        ),
        "Food" to listOf(
            "#food", "#foodie", "#desifood", "#pakistanifood", "#biryani",
            "#foodlover", "#streetfood", "#recipe", "#cooking", "#foodtiktok",
            "#yummy", "#desikhana", "#foodvlog", "#tasty", "#foodporn"
        ),
        "Travel" to listOf(
            "#travel", "#travelpakistan", "#northernareas", "#hunza", "#skardu",
            "#mountains", "#nature", "#travelvlog", "#explorepakistan",
            "#beautifulpakistan", "#tourism", "#wanderlust", "#travelgram",
            "#adventure", "#gilgitbaltistan"
        ),
        "Fashion" to listOf(
            "#fashion", "#style", "#ootd", "#pakistanifashion", "#desifashion",
            "#outfit", "#fashionista", "#styleinspo", "#lookbook", "#fashiontiktok",
            "#trendingfashion", "#kurti", "#fashionlover", "#streetstyle", "#model"
        ),
        "Fitness" to listOf(
            "#fitness", "#gym", "#workout", "#fitnessmotivation", "#gymlife",
            "#health", "#bodybuilding", "#fit", "#exercise", "#gymmotivation",
            "#fitnesspakistan", "#training", "#muscle", "#healthylifestyle", "#fitfam"
        ),
        "Islamic" to listOf(
            "#islam", "#islamic", "#quran", "#islamicquotes", "#muslim",
            "#islamicreminder", "#deen", "#allah", "#islamicpost", "#sunnah",
            "#islamicvideo", "#bayan", "#naat", "#ramadan", "#islamicstatus"
        ),
        "Business" to listOf(
            "#business", "#smallbusiness", "#entrepreneur", "#onlineshopping",
            "#pakistanibusiness", "#startup", "#marketing", "#sales",
            "#businessowner", "#ecommerce", "#shoponline", "#businessgrowth",
            "#success", "#motivation", "#hustle"
        )
    )

    private val ideaBanks: Map<String, List<String>> = mapOf(
        "Comedy" to listOf(
            "Apne dost ki nakal (mimicry) karke dikhao",
            "Ghar walon ke common dialogues par skit banao",
            "Expectation vs Reality: parhai ka scene",
            "POV: Ammi ne bazaar bheja aur list bhool gaye",
            "Purane zamane vs aaj ka zamana comparison",
            "Teacher ke sawal par student ke funny jawab",
            "Mobile battery 1% par reaction skit",
            "Dost ki shaadi mein dance practice funny version"
        ),
        "Food" to listOf(
            "Ghar ki bani biryani ki 60 second recipe",
            "Street food review: apne sheher ki mashhoor chaat",
            "Rs. 500 mein full day khana challenge",
            "Ammi ke haath ke parathay banane ka tareeqa",
            "3 ingredients se easy dessert",
            "Dhaba style daal fry ghar par",
            "Ramadan special: crispy pakoray recipe",
            "Bachpan ki pasandeeda mithaas dobara banayein"
        ),
        "Travel" to listOf(
            "Apne sheher ki 5 chhupi hui jagahen",
            "Northern areas budget trip plan",
            "Subah ki sair: apne ilaqay ki khoobsurati",
            "Ek din mein apne sheher ki sair",
            "Paharon mein camping ka experience",
            "Purani galiyon ki sair aur tareekh",
            "Train safar ki jhalakiyan",
            "Gaon ki zindagi: ek din ka vlog"
        ),
        "Fashion" to listOf(
            "Eid ke liye 3 outfit ideas",
            "Budget mein stylish look kaise banayein",
            "Kurti styling 5 tareeqon se",
            "Garmi ke liye halke rangon ke outfit",
            "Thrift shopping haul video",
            "No-makeup look tutorial",
            "Shalwar kameez ko modern style dein",
            "Accessories se simple outfit ko khaas banayein"
        ),
        "Fitness" to listOf(
            "Ghar par 10 minute full body workout",
            "Bina equipment ke pet kam karne ki exercise",
            "Subah ki 5 asan stretches",
            "Gym beginner ke liye pehla hafta plan",
            "Protein wali desi diet chart",
            "30 din push-up challenge day 1",
            "Wazan kam karne ki 5 ghaltiyan",
            "Walking ke faide aur sahi tareeqa"
        ),
        "Islamic" to listOf(
            "Roz ki ek chhoti si dua aur uska matlab",
            "Seerat ka ek waqia asan alfaaz mein",
            "Namaz ki ahmiyat par short bayan",
            "Quran ki ek ayat aur uski tashreeh",
            "Sabr par islami kahani",
            "Walidain ke huqooq",
            "Jumma ke din ki sunnatein",
            "Allah ki nematon par shukar ki reminder"
        ),
        "Business" to listOf(
            "Chhota business shuru karne ke 5 steps",
            "Online selling ke liye product photo tips",
            "Customer ko khush rakhne ke tareeqay",
            "Apni product ki kahani sunayein",
            "Packing process ki video",
            "Customer reviews dikhayein",
            "Offer announce karne ka creative tareeqa",
            "Behind the scenes: order tayyar karte hue"
        ),
        "Education" to listOf(
            "English ke 5 rozmarra jumlay",
            "Math ka asan shortcut trick",
            "Exam ki tayyari ke tips",
            "Computer ki basic maloomat",
            "Urdu adab: ek mashhoor shair ki tashreeh",
            "Science ka mazaydar fact",
            "Time management students ke liye",
            "Interview mein kamyabi ke tips"
        )
    )

    fun generateCaption(topic: String, tone: String): String {
        val templates = captionTemplates[tone] ?: captionTemplates.getValue("Funny")
        val caption = templates.random().replace("{topic}", topic)
        val tags = hashtagBanks.getValue("Viral / General").shuffled().take(4)
        return caption + "\n\n" + tags.joinToString(" ")
    }

    fun generateHashtags(category: String, keyword: String): String {
        val bank = hashtagBanks[category] ?: hashtagBanks.getValue("Viral / General")
        val result = bank.shuffled().take(15).toMutableList()
        val cleanKeyword = keyword.trim().replace(" ", "").replace("#", "")
        if (cleanKeyword.isNotEmpty()) {
            result.add(0, "#$cleanKeyword")
            result.add(1, "#${cleanKeyword}video")
        }
        return result.joinToString(" ")
    }

    fun generateDescription(topic: String, tone: String): String {
        val templates = captionTemplates[tone] ?: captionTemplates.getValue("Funny")
        val hook = templates.random().replace("{topic}", topic)
        val tags = hashtagBanks.getValue("Viral / General").shuffled().take(8)
        return buildString {
            append(hook)
            append("\n\n")
            append("Is video mein aap ko $topic ke baare mein sab kuch milega. ")
            append("Video ko end tak zaroor dekhein aur apni raaye comment mein dein.\n\n")
            append("👇 Comment mein batayein aap ko video kaisi lagi\n")
            append("❤️ Like karein | 🔔 Follow karein roz nayi videos ke liye\n\n")
            append(tags.joinToString(" "))
        }
    }

    fun generateIdea(category: String): String {
        val bank = ideaBanks[category] ?: ideaBanks.getValue("Comedy")
        return "💡 " + bank.random()
    }
}
