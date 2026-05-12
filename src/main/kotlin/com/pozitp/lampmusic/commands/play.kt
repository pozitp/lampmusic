package com.pozitp.lampmusic.commands

import com.pozitp.lampmusic.channel
import com.sedmelluq.discord.lavaplayer.player.DefaultAudioPlayerManager
import com.sedmelluq.discord.lavaplayer.source.AudioSourceManagers

fun play() {
    channel.sendMessage("я работаю над этим...").queue()
    val playerManager = DefaultAudioPlayerManager()
    AudioSourceManagers.registerRemoteSources(playerManager)
    val player = playerManager.createPlayer()
//           val trackScheduler = TrackScheduler(player)
//           player.addListener(trackScheduler)
    // TODO: TrackScheduler, Player
}