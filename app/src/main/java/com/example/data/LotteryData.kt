package com.example.data

data class Lottery(
    val id: String,
    val nameSi: String,
    val nameEn: String,
    val drawNumber: String,
    val letter: String? = null,
    val zodiac: String? = null,
    val numbers: List<String>,
    val bonus: String? = null,
    val bonusColor: String? = null, // "yellow" or "blue"
    val isDaily: Boolean = true
)

object LotteryDataSource {
    const val dateTextSi = "2026-06-11 වන | බ්‍රහස්පතින්දා දින"
    const val dateTextEn = "Thursday, June 11, 2026"
    const val agentNameSi = "කේ.කේ.ජගත් පුෂ්පකුමාර"
    const val agentNameEn = "K. K. Jagath Pushpakumara"
    
    val lotteries = listOf(
        Lottery(
            id = "ada_kotipathi",
            nameSi = "අද කෝටිපති",
            nameEn = "Ada Kotipathi",
            drawNumber = "3015",
            letter = "Q",
            numbers = listOf("09", "38", "44", "52")
        ),
        Lottery(
            id = "lagna_wasana",
            nameSi = "ලග්න වාසනාව",
            nameEn = "Lagna Wasana",
            drawNumber = "4901",
            zodiac = "තුලා",
            numbers = listOf("01", "02", "53", "56")
        ),
        Lottery(
            id = "super_dhana_sampatha",
            nameSi = "සුපිරි ධන සම්පත",
            nameEn = "Super Dhana Sampatha",
            drawNumber = "923",
            letter = "B",
            numbers = listOf("2", "9", "1", "1", "2", "5")
        ),
        Lottery(
            id = "jaya_sampatha",
            nameSi = "ජය සම්පත",
            nameEn = "Jaya Sampatha",
            drawNumber = "397",
            letter = "B",
            numbers = listOf("25", "125", "1125")
        ),
        Lottery(
            id = "super_ball",
            nameSi = "සුපර් බෝල්",
            nameEn = "Super Ball",
            drawNumber = "3189",
            letter = "O",
            numbers = listOf("25", "41", "64", "77"),
            bonus = "62014"
        ),
        Lottery(
            id = "shanida_wasana",
            nameSi = "ශනිදා වාසනාව",
            nameEn = "Shanida Wasana",
            drawNumber = "5350",
            letter = "P",
            numbers = listOf("09", "21", "23", "29"),
            bonus = "45780"
        ),
        Lottery(
            id = "kapruka",
            nameSi = "කප්රුක",
            nameEn = "Kapruka",
            drawNumber = "2365",
            letter = "T",
            numbers = listOf("05", "28", "34", "55"),
            bonus = "35",
            bonusColor = "yellow"
        ),
        Lottery(
            id = "sasiri",
            nameSi = "සසිරි",
            nameEn = "Sasiri",
            drawNumber = "1019",
            numbers = listOf("05", "16", "40")
        ),
        Lottery(
            id = "govisetha",
            nameSi = "ගොවිසෙත",
            nameEn = "Govisetha",
            drawNumber = "4457",
            letter = "C",
            numbers = listOf("30", "41", "46", "55")
        ),
        Lottery(
            id = "mahajana_sampatha",
            nameSi = "මහජන සම්පත",
            nameEn = "Mahajana Sampatha",
            drawNumber = "6215",
            letter = "K",
            numbers = listOf("5", "2", "3", "3", "5", "5")
        ),
        Lottery(
            id = "ada_sampatha",
            nameSi = "අද සම්පත",
            nameEn = "Ada Sampatha",
            drawNumber = "0790",
            letter = "K",
            numbers = listOf("55", "355", "3355"),
            bonusColor = "blue"
        ),
        Lottery(
            id = "handahana",
            nameSi = "හඳහන",
            nameEn = "Handahana",
            drawNumber = "1524",
            zodiac = "සිංහ",
            numbers = listOf("12", "21", "42", "54")
        ),
        Lottery(
            id = "mega_power",
            nameSi = "මෙගා පවර්",
            nameEn = "Mega Power",
            drawNumber = "2563",
            letter = "Q",
            bonus = "06",
            bonusColor = "yellow",
            numbers = listOf("03", "24", "55", "77")
        ),
        Lottery(
            id = "nlb_jaya",
            nameSi = "NLB ජය",
            nameEn = "NLB Jaya",
            drawNumber = "0483",
            letter = "Y",
            numbers = listOf("2", "5", "2", "9")
        ),
        Lottery(
            id = "dhana_nidhanaya",
            nameSi = "ධන නිධානය",
            nameEn = "Dhana Nidhanaya",
            drawNumber = "2245",
            letter = "J",
            numbers = listOf("45", "52", "56", "78")
        ),
        Lottery(
            id = "suba_davasa",
            nameSi = "සුබ දවස",
            nameEn = "Suba Davasa",
            drawNumber = "0331",
            zodiac = "කන්‍යා",
            numbers = listOf("51", "59", "65"),
            bonus = "2967"
        )
    )
    
    val zodiacs = listOf(
        "මේෂ" to "Aries",
        "වෘෂභ" to "Taurus",
        "මිථුන" to "Gemini",
        "කටක" to "Cancer",
        "සිංහ" to "Leo",
        "කන්‍යා" to "Virgo",
        "තුලා" to "Libra",
        "වෘශ්චික" to "Scorpio",
        "ධනු" to "Sagittarius",
        "මකර" to "Capricorn",
        "කුම්භ" to "Aquarius",
        "මීන" to "Pisces"
    )
}
