package androidx.emoji2.text;

/** EmojiExclusions.java */
class EmojiExclusions {
    private EmojiExclusions() {}

    public static java.util.Set getEmojiExclusions() {
        int value = android.os.Build.VERSION.SDK_INT;
        if (value < 34) {
            return androidx.emoji2.text.EmojiExclusions$EmojiExclusions_Reflections.getExclusions();
        }
        return androidx.emoji2.text.EmojiExclusions$EmojiExclusions_Api34.getExclusions();
    }
}
