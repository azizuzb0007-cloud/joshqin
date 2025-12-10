package org.example;

import org.telegram.telegrambots.bots.TelegramLongPollingBot;
import org.telegram.telegrambots.meta.api.objects.*;
import org.telegram.telegrambots.meta.api.methods.send.SendMessage;
import org.telegram.telegrambots.meta.api.methods.ForwardMessage;
import org.telegram.telegrambots.meta.exceptions.TelegramApiException;

import java.util.*;

public class MyBot extends TelegramLongPollingBot {

    private final String BOT_USERNAME = "@Mas1terjushqin_bot";
    private final String BOT_TOKEN = "8282693015:AAHHROVJRwVfRzjCXt5w4l5u1K1qIhEveHc";
    private final String ADMIN_CHAT_ID = "https://t.me/ilkhomjonof";

    private final MyBotService service = new MyBotService();
    private final Map<Long, List<String>> orders = new HashMap<>();

    @Override
    public String getBotUsername() {
        return BOT_USERNAME;
    }

    @Override
    public String getBotToken() {
        return BOT_TOKEN;
    }

    @Override
    public void onUpdateReceived(Update update) {
        if (!update.hasMessage()) return;

        Message msg = update.getMessage();
        Long chatId = msg.getChatId();

        try {
            if (msg.hasText()) handleText(chatId, msg.getText());
            if (msg.hasContact()) sendMainMenu(chatId);
            if (msg.hasPhoto()) handlePhoto(chatId, msg);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void handleText(Long chatId, String text) throws TelegramApiException {

        switch (text) {

            case "/start" -> {
                SendMessage m = new SendMessage(chatId.toString(),
                        "👋 Assalomu alaykum!\nTelefon raqamingizni yuboring:");
                m.setReplyMarkup(service.phoneRequest());
                execute(m);
            }

            case "🛍 Buyurtma berish" -> {
                SendMessage m = new SendMessage(chatId.toString(),
                        "💻 Mahsulotni tanlang:");
                m.setReplyMarkup(service.buyurtmaMenu());
                execute(m);
            }

            case "⬅️ Orqaga" -> sendMainMenu(chatId);

            case "🧾 Buyurtmalarim" -> {
                showOrders(chatId);
                sendMainMenu(chatId);
            }

            case "ℹ️ Bot haqida" -> {
                sendText(chatId, "📌 Bu bot orqali laptop buyurtma qilishingiz mumkin.");
                sendMainMenu(chatId);
            }

            case "🤝 Hamkorlik" -> {
                sendText(chatId, "📞 Hamkorlik: +998937170728");
                sendMainMenu(chatId);
            }

            case "💻 Asus", "💻 Macbook", "💻 Hp", "💻 Lenovo" -> {
                orders.computeIfAbsent(chatId, x -> new ArrayList<>()).add(text);

                SendMessage m = new SendMessage(chatId.toString(),
                        "💰 To‘lov turini tanlang:");
                m.setReplyMarkup(service.tolovMenu());
                execute(m);
            }

            case "💵 Naxt" -> {
                sendText(chatId, "✅ Buyurtma qabul qilindi");
                sendMainMenu(chatId);
            }

            case "💳 Click orqali to‘lov" -> {
                SendMessage m = new SendMessage(chatId.toString(),
                        "💳 Karta: 9860 1201 1718 2945\nChekni yuboring.");
                m.setReplyMarkup(service.chekMenu());
                execute(m);
            }

            case "📸 Chek yuborish" -> sendText(chatId, "Chek rasmini yuboring");

            default -> sendText(chatId, "📍 Menyudan foydalaning.");
        }
    }

    private void handlePhoto(Long chatId, Message msg) throws TelegramApiException {
        ForwardMessage fwd = new ForwardMessage(ADMIN_CHAT_ID, chatId.toString(), msg.getMessageId());
        execute(fwd);
        sendText(chatId, "✅ Chek qabul qilindi");
        sendMainMenu(chatId);
    }

    private void showOrders(Long chatId) {
        List<String> list = orders.get(chatId);

        if (list == null || list.isEmpty()) {
            sendText(chatId, "📦 Buyurtma yo‘q");
            return;
        }

        StringBuilder sb = new StringBuilder("📦 Buyurtmalar:\n");
        for (String s : list) sb.append("- ").append(s).append("\n");

        sendText(chatId, sb.toString());
    }

    private void sendMainMenu(Long chatId) {
        SendMessage m = new SendMessage(chatId.toString(), "📋 Asosiy menyu:");
        m.setReplyMarkup(service.mainMenu());
        try { execute(m); } catch (Exception ignored) {}
    }

    private void sendText(Long chatId, String text) {
        try { execute(new SendMessage(chatId.toString(), text)); }
        catch (Exception ignored) {}
    }
}
