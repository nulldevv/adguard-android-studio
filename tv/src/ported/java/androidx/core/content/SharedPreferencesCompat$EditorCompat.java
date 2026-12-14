package androidx.core.content;

/** SharedPreferencesCompat.java */
public final class SharedPreferencesCompat$EditorCompat {
    private static androidx.core.content.SharedPreferencesCompat$EditorCompat sInstance;
    private final androidx.core.content.SharedPreferencesCompat$EditorCompat$Helper mHelper;

    private SharedPreferencesCompat$EditorCompat() {
        androidx.core.content.SharedPreferencesCompat$EditorCompat$Helper helper = new androidx.core.content.SharedPreferencesCompat$EditorCompat$Helper();
        this.mHelper = helper;
    }

    public static androidx.core.content.SharedPreferencesCompat$EditorCompat getInstance() {
        androidx.core.content.SharedPreferencesCompat$EditorCompat editorCompat = androidx.core.content.SharedPreferencesCompat$EditorCompat.sInstance;
        if (editorCompat != null) {
            return androidx.core.content.SharedPreferencesCompat$EditorCompat.sInstance;
        }
        androidx.core.content.SharedPreferencesCompat$EditorCompat editorCompat2 = new androidx.core.content.SharedPreferencesCompat$EditorCompat();
        androidx.core.content.SharedPreferencesCompat$EditorCompat.sInstance = editorCompat2;
        return androidx.core.content.SharedPreferencesCompat$EditorCompat.sInstance;
    }

    public void apply(android.content.SharedPreferences.Editor editor) {
        androidx.core.content.SharedPreferencesCompat$EditorCompat$Helper helper = this.mHelper;
        helper.apply(editor);
    }
}
