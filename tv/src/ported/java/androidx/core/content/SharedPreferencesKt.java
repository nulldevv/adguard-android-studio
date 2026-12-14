package androidx.core.content;

/** SharedPreferences.kt */
public final class SharedPreferencesKt {
    private SharedPreferencesKt() {}

    public static final void edit(android.content.SharedPreferences sharedPreferences, boolean flag, kotlin.jvm.functions.Function1 function1) {
        android.content.SharedPreferences.Editor editor = sharedPreferences.edit();
        function1.invoke((Object) editor);
        if (!flag) {
            editor.apply();
            return;
        }
        editor.commit();
    }

    public static void edit$default(android.content.SharedPreferences sharedPreferences, boolean flag, kotlin.jvm.functions.Function1 function1, int value, Object object) {
        int value2 = (value & 1);
        if (value2 == 0) {
            android.content.SharedPreferences.Editor editor = sharedPreferences.edit();
            function1.invoke((Object) editor);
            if (!flag) {
                editor.apply();
                return;
            }
            editor.commit();
            return;
        }
        android.content.SharedPreferences.Editor editor2 = sharedPreferences.edit();
        function1.invoke((Object) editor2);
        if (0 == 0) {
            editor2.apply();
            return;
        }
        editor2.commit();
    }
}
