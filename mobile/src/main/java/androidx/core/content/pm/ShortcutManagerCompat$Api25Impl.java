package androidx.core.content.pm;

import android.content.pm.ShortcutInfo;
import java.util.Iterator;
import java.util.List;

/** ShortcutManagerCompat.java */
class ShortcutManagerCompat$Api25Impl {
    private ShortcutManagerCompat$Api25Impl() {
    }

    public static String getShortcutInfoWithLowestRank(List list) {
        Iterator iterator = list.iterator();
        int rank = -1;
        String id = null;

        while (iterator.hasNext()) {
            ShortcutInfo shortcutInfo = (ShortcutInfo)iterator.next();
            if (shortcutInfo.getRank() > rank) {
                id = shortcutInfo.getId();
                rank = shortcutInfo.getRank();
            }
        }

        return id;
    }
}
