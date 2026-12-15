package androidx.core.content;

import android.content.SharedPreferences.Editor;

/** SharedPreferencesCompat.java */
class SharedPreferencesCompat$EditorCompat$Helper {
    public SharedPreferencesCompat$EditorCompat$Helper() {
    }

    public void apply(Editor editor) {
        try {
            editor.apply();
        } catch (AbstractMethodError abstractMethodError) {
            editor.commit();
        }
    }
}
