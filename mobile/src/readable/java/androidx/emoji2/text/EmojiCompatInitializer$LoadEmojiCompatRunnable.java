package androidx.emoji2.text;

import androidx.core.os.TraceCompat;

/** EmojiCompatInitializer.java */
class EmojiCompatInitializer$LoadEmojiCompatRunnable implements Runnable {
    public EmojiCompatInitializer$LoadEmojiCompatRunnable() {
    }

    public void run() {
        try {
            TraceCompat.beginSection("EmojiCompat.EmojiCompatInitializer.run");
            if (EmojiCompat.isConfigured()) {
                EmojiCompat.get().load();
            }
        } finally {
            TraceCompat.endSection();
        }
    }
}
