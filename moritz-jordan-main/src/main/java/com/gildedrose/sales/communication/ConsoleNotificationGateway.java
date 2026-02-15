package com.gildedrose.sales.communication;

import net.dv8tion.jda.api.JDA;
import net.dv8tion.jda.api.JDABuilder;
import net.dv8tion.jda.api.entities.channel.concrete.TextChannel;

public class ConsoleNotificationGateway implements NotificationGateway {
    private final TextChannel channel;

    public ConsoleNotificationGateway() throws InterruptedException {
        System.setProperty("org.slf4j.simpleLogger.defaultLogLevel", "off");

        String token = System.getenv("DISCORD_TOKEN");
        String channelId = System.getenv("DISCORD_CHANNEL_ID");

        if (token == null || channelId == null) {
            throw new IllegalStateException("Variables d'environnement manquantes");
        }

        JDA jda = JDABuilder.createDefault(token).build();
        jda.awaitReady();
        this.channel = obtainTextChannel(jda, channelId);
    }

    @Override
    public void sendNotification(String message) {
        channel.sendMessage(message).queue();
    }

    private TextChannel obtainTextChannel(JDA jda, String channelId) {
        TextChannel channel = jda.getTextChannelById(channelId);
        if (channel == null) {
            throw new IllegalStateException("Canal Discord introuvable");
        }
        return channel;
    }
}
