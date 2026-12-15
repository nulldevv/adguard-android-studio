package lowered.com.adguard.android.ui.fragment.tv.user_rules;

/** TvAddUserRuleFragment.kt (com.adguard.android.ui.fragment.tv.user_rules.TvAddUserRuleFragment$b) */
public final class TvAddUserRuleFragment$b {
    /** [I */
    public static int[] a;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.b2.TvAddUserRuleViewModel$a$a$a.values();
                    i0 = java.lang.reflect.Array.getLength(o0);
                    o0 = new int[i0];
                case 1:
                    try {
                        o1 = api.b2.TvAddUserRuleViewModel$a$a$a.Duplicate;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 1;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 2:
                    try {
                        o1 = api.b2.TvAddUserRuleViewModel$a$a$a.Empty;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 2;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    api.com.adguard.android.ui.fragment.tv.user_rules.TvAddUserRuleFragment$b.a = o0;
                    return;
            }
        }
    }
}
