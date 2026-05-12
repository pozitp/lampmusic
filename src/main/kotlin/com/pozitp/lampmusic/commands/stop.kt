package com.pozitp.lampmusic.commands

import com.pozitp.lampmusic.channel
import com.pozitp.lampmusic.jda

fun stop() {
    channel.sendMessage("ok. goodbye!").queue()
    jda.shutdown()
}