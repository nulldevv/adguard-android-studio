package lowered.androidx.core.text.util;

/** androidx.core.text.util.LocalePreferences$1 */
public final class LocalePreferences$1 {
    /** [I */
    public static int[] $SwitchMap$android$icu$text$DateFormat$HourCycle;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.core.text.util.b.a();
                    i0 = java.lang.reflect.Array.getLength(o0);
                    o0 = new int[i0];
                    api.androidx.core.text.util.LocalePreferences$1.$SwitchMap$android$icu$text$DateFormat$HourCycle = o0;
                case 1:
                    try {
                        o1 = api.androidx.core.text.util.c.a();
                        i1 = api.androidx.core.text.util.d.a(o1);
                        i2 = 1;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 2:
                    try {
                        o0 = api.androidx.core.text.util.LocalePreferences$1.$SwitchMap$android$icu$text$DateFormat$HourCycle;
                        o1 = api.androidx.core.text.util.e.a();
                        i1 = api.androidx.core.text.util.d.a(o1);
                        i2 = 2;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    try {
                        o0 = api.androidx.core.text.util.LocalePreferences$1.$SwitchMap$android$icu$text$DateFormat$HourCycle;
                        o1 = api.androidx.core.text.util.f.a();
                        i1 = api.androidx.core.text.util.d.a(o1);
                        i2 = 3;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 4:
                    try {
                        o0 = api.androidx.core.text.util.LocalePreferences$1.$SwitchMap$android$icu$text$DateFormat$HourCycle;
                        o1 = api.androidx.core.text.util.g.a();
                        i1 = api.androidx.core.text.util.d.a(o1);
                        i2 = 4;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 5:
                    return;
            }
        }
    }
}
