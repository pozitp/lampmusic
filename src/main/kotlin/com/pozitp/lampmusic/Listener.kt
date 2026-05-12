package com.pozitp.lampmusic

import com.pozitp.lampmusic.commands.help
import com.pozitp.lampmusic.commands.play
import com.pozitp.lampmusic.commands.stop
import net.dv8tion.jda.api.entities.MessageChannel
import net.dv8tion.jda.api.events.message.MessageReceivedEvent
import net.dv8tion.jda.api.hooks.ListenerAdapter


lateinit var channel: MessageChannel

class Listener : ListenerAdapter() {
    override fun onMessageReceived(event: MessageReceivedEvent) {
        val prefix = ","
        val message = event.message
        val content = message.contentRaw
        channel = event.channel
        if (message.author.isBot) return
        println("${message.author.name}: $content in ${channel.type}")
        val cmdList:HashMap<String, Runnable> = hashMapOf(
            "${prefix}stop" to Runnable { stop() },
            "${prefix}help" to Runnable { help() },
            "${prefix}play" to Runnable { play() }
        )
        if (cmdList.containsKey(content)) cmdList[content]!!.run()
    }
}
