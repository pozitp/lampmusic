package com.pozitp.lampmusic

import net.dv8tion.jda.api.JDABuilder
import net.dv8tion.jda.api.OnlineStatus
import net.dv8tion.jda.api.entities.Activity

val jda = JDABuilder
        .createDefault("TOKEN REDACTED")
        .setStatus(OnlineStatus.DO_NOT_DISTURB)
        .setActivity(Activity.listening("to your conversations"))
        .addEventListeners(Listener())
        .build()

fun main() {
        jda
}
