package androidx.core.text;

/** SpannedString.kt */
public final class SpannedStringKt {
    private SpannedStringKt() {}

    public static final Object[] getSpans(android.text.Spanned spanned, int value, int value2) {
        kotlin.jvm.internal.p.l(4, "T");
        Class type = Object.class;
        return spanned.getSpans(value, value2, type);
    }

    public static Object[] getSpans$default(android.text.Spanned spanned, int value, int value2, int T, Object object) {
        int value3 = (T & 1);
        if (value3 == 0) {
            int value4 = (T & 2);
            if (value4 == 0) {
                kotlin.jvm.internal.p.l(4, "T");
                Class type = Object.class;
                return spanned.getSpans(value, value2, type);
            }
            int value5 = ((CharSequence) spanned).length();
            kotlin.jvm.internal.p.l(4, "T");
            Class type2 = Object.class;
            return spanned.getSpans(value, value5, type2);
        }
        int value6 = (T & 2);
        if (value6 == 0) {
            kotlin.jvm.internal.p.l(4, "T");
            Class type3 = Object.class;
            return spanned.getSpans(0, value2, type3);
        }
        int value7 = ((CharSequence) spanned).length();
        kotlin.jvm.internal.p.l(4, "T");
        Class type4 = Object.class;
        return spanned.getSpans(0, value7, type4);
    }

    public static final android.text.Spanned toSpanned(CharSequence charSequence) {
        android.text.SpannedString spannedString = android.text.SpannedString.valueOf(charSequence);
        return spannedString;
    }
}
