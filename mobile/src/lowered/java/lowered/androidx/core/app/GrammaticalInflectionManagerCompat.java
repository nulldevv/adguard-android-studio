package lowered.androidx.core.app;

/** androidx.core.app.GrammaticalInflectionManagerCompat */
public final class GrammaticalInflectionManagerCompat {
    public static final int GRAMMATICAL_GENDER_FEMININE = 2;
    public static final int GRAMMATICAL_GENDER_MASCULINE = 3;
    public static final int GRAMMATICAL_GENDER_NEUTRAL = 1;
    public static int GRAMMATICAL_GENDER_NOT_SPECIFIED;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** getApplicationGrammaticalGender(Landroid/content/Context;)I */
    public static int getApplicationGrammaticalGender(Object arg1) throws Throwable {
        int i0 = 0, i1 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.android.os.Build$VERSION.SDK_INT;
                    i1 = 34;
                    if (i0 < i1) { block = 2; continue; }
                case 1:
                    iA0 = api.androidx.core.app.GrammaticalInflectionManagerCompat$Api34Impl.getApplicationGrammaticalGender(arg1);
                    return iA0;
                case 2:
                    iA0 = 0;
                    arg1 = null;
                    return iA0;
            }
        }
    }

    /** setRequestedApplicationGrammaticalGender(Landroid/content/Context;I)V */
    public static void setRequestedApplicationGrammaticalGender(Object arg1, int arg2) throws Throwable {
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.android.os.Build$VERSION.SDK_INT;
                    i1 = 34;
                    if (i0 < i1) { block = 2; continue; }
                case 1:
                    api.androidx.core.app.GrammaticalInflectionManagerCompat$Api34Impl.setRequestedApplicationGrammaticalGender(arg1, arg2);
                case 2:
                    return;
            }
        }
    }
}
