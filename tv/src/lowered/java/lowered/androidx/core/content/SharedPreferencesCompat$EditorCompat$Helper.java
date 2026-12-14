package lowered.androidx.core.content;

/** androidx.core.content.SharedPreferencesCompat$EditorCompat$Helper */
public final class SharedPreferencesCompat$EditorCompat$Helper {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** apply(Landroid/content/SharedPreferences$Editor;)V */
    public static void apply(Object self, Object arg1) throws Throwable {
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        ((api.android.content.SharedPreferences$Editor) arg1).apply();
                    } catch (caught.api.java.lang.AbstractMethodError error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    block = 3; continue;
                case 2:
                    ((api.android.content.SharedPreferences$Editor) arg1).commit();
                case 3:
                    return;
            }
        }
    }
}
