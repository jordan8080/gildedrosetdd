package com.gildedrose.sales.communication;

import net.dv8tion.jda.api.JDA;
import net.dv8tion.jda.api.JDABuilder;
import net.dv8tion.jda.api.entities.channel.concrete.TextChannel;

/**
 * Implémentation de NotificationGateway utilisant Discord pour envoyer des notifications.
 */
public class ConsoleNotificationGateway implements NotificationGateway {

    private final TextChannel channel;

    public ConsoleNotificationGateway() throws InterruptedException {

        // Désactive les logs SLF4J
        System.setProperty("org.slf4j.simpleLogger.defaultLogLevel", "off");

        // Récupération des variables d'environnement
        String token = System.getenv("DISCORD_TOKEN");
        String channelId = System.getenv("DISCORD_CHANNEL_ID");

        if (token == null || channelId == null) {
            throw new IllegalStateException("Variables d'environnement DISCORD_TOKEN ou DISCORD_CHANNEL_ID manquantes");
        }

        // Initialisation du client Discord
        JDA jda = JDABuilder.createDefault(token).build();
        jda.awaitReady();

        this.channel = obtainTextChannel(jda, channelId);
    }

    @Override
    public void sendNotification(String message) {
        if (message == null || message.isBlank()) return;
        channel.sendMessage(message).queue();
    }

    /**
     * Récupère le canal Discord cible.
     *
     * @param jda       instance JDA
     * @param channelId ID du canal
     * @return le TextChannel correspondant
     */
    private TextChannel obtainTextChannel(JDA jda, String channelId) {
        TextChannel channel = jda.getTextChannelById(channelId);
        if (channel == null) {
            throw new IllegalStateException("Canal Discord introuvable pour l'ID : " + channelId);
        }
        return channel;
    }
}
