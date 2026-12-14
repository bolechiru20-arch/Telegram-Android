package org.telegram.ui;

import org.telegram.messenger.UserConfig;

public class MongramBadge {
    public static String getBadge(int account, String originalName) {
        long userId = UserConfig.getInstance(account).getClientUserId();

        // Fakt tuzhya pahilya ID la Premium badge (Doreamon ID)
        if (userId == 8749190437L) {
            return originalName + " ⭐ Premium";
        }
        
        // Baaki sagle users normal
        return originalName;
    }
}
