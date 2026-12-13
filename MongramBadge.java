package org.telegram.ui;

public class MongramBadge {
    public static String getBadge(long userId, String originalName) {
        if (userId == 8749190437L) {
            return originalName + " 👑 <tg-emoji emoji-id=\"6120806499674492772\">😈</tg-emoji> 👑";
        } else if (userId == 8903938267L) {
            return originalName + " 💠 <tg-emoji emoji-id=\"6120473214507290876\">✅</tg-emoji> 💠";
        }
        return originalName;
    }
}
