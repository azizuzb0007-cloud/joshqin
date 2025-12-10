package org.example;

import org.telegram.telegrambots.meta.api.objects.replykeyboard.*;
import org.telegram.telegrambots.meta.api.objects.replykeyboard.buttons.*;

import java.util.*;

public class MyBotService {

    public ReplyKeyboardMarkup mainMenu() {
        KeyboardRow row1 = new KeyboardRow();
        row1.add("🛍 Buyurtma berish");
        row1.add("🧾 Buyurtmalarim");

        KeyboardRow row2 = new KeyboardRow();
        row2.add("ℹ️ Bot haqida");
        row2.add("🤝 Hamkorlik");

        ReplyKeyboardMarkup keyboard = new ReplyKeyboardMarkup(List.of(row1, row2));
        keyboard.setResizeKeyboard(true);
        return keyboard;
    }

    public ReplyKeyboardMarkup buyurtmaMenu() {
        KeyboardRow row1 = new KeyboardRow();
        row1.add("💻 Asus");
        row1.add("💻 Macbook");

        KeyboardRow row2 = new KeyboardRow();
        row2.add("💻 Hp");
        row2.add("💻 Lenovo");

        KeyboardRow row3 = new KeyboardRow();
        row3.add("⬅️ Orqaga");

        ReplyKeyboardMarkup keyboard = new ReplyKeyboardMarkup(List.of(row1, row2, row3));
        keyboard.setResizeKeyboard(true);
        return keyboard;
    }

    public ReplyKeyboardMarkup tolovMenu() {
        KeyboardRow row1 = new KeyboardRow();
        row1.add("💵 Naxt");
        row1.add("💳 Click orqali to‘lov");

        KeyboardRow row2 = new KeyboardRow();
        row2.add("⬅️ Orqaga");

        ReplyKeyboardMarkup keyboard = new ReplyKeyboardMarkup(List.of(row1, row2));
        keyboard.setResizeKeyboard(true);
        return keyboard;
    }

    public ReplyKeyboardMarkup chekMenu() {
        KeyboardRow row1 = new KeyboardRow();
        row1.add("📸 Chek yuborish");
        row1.add("⬅️ Orqaga");

        ReplyKeyboardMarkup keyboard = new ReplyKeyboardMarkup(List.of(row1));
        keyboard.setResizeKeyboard(true);
        return keyboard;
    }

    public ReplyKeyboardMarkup phoneRequest() {
        KeyboardButton btn = new KeyboardButton("📞 Raqamni yuborish");
        btn.setRequestContact(true);

        KeyboardRow row = new KeyboardRow();
        row.add(btn);

        ReplyKeyboardMarkup keyboard = new ReplyKeyboardMarkup(List.of(row));
        keyboard.setResizeKeyboard(true);
        return keyboard;
    }
}
