
package com.example.universaldynamicisland

import java.time.LocalDate
import java.time.MonthDay

data class BirthdayTheme(
    val name: String,
    val iconName: String
)

object BirthdayThemeManager {

    fun getTodayTheme(
        date: LocalDate = LocalDate.now()
    ): BirthdayTheme? {

        return when (MonthDay.from(date)) {

            MonthDay.of(5, 5) ->
                BirthdayTheme("Monkey D. Luffy", "luffy")

            MonthDay.of(11, 6) ->
                BirthdayTheme("Roronoa Zoro", "zoro")

            MonthDay.of(3, 9) ->
                BirthdayTheme("Franky", "franky")

            MonthDay.of(4, 3) ->
                BirthdayTheme("Brook", "brook")

            MonthDay.of(4, 2) ->
                BirthdayTheme("Jinbe", "jinbe")

            MonthDay.of(2, 2) ->
                BirthdayTheme("Lili", "lili")

            MonthDay.of(12, 19) ->
                BirthdayTheme("Your Birthday", "user")

            MonthDay.of(2, 13) ->
                BirthdayTheme("Your Sister's Birthday", "sister")

            else -> null
        }
    }
}
