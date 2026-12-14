package g;

/** StringExtenstions.kt */
public final class o {
    private o() {}

    public static final android.text.SpannableString a(String text) {
        kotlin.jvm.internal.p.g((Object) text, "<this>");
        android.text.SpannableString spannableString = new android.text.SpannableString((CharSequence) text);
        android.text.style.StyleSpan styleSpan = new android.text.style.StyleSpan(1);
        int value = spannableString.length();
        spannableString.setSpan((Object) styleSpan, 0, value, 33);
        return spannableString;
    }

    public static final android.text.SpannableString b(String text, android.content.Context context, int value) {
        kotlin.jvm.internal.p.g((Object) text, "<this>");
        android.text.SpannableString spannableString = new android.text.SpannableString((CharSequence) text);
        android.text.style.StyleSpan styleSpan = new android.text.style.StyleSpan(1);
        int value2 = spannableString.length();
        spannableString.setSpan((Object) styleSpan, 0, value2, 33);
        if (context != null) {
            int value3 = y3.c.a(context, value);
            Integer integer = Integer.valueOf(value3);
            int value4 = ((Number) integer).intValue();
            if (value4 == 0) {
                if (0 == 0) {
                    return spannableString;
                }
                int value5 = ((Integer) 0).intValue();
                android.text.style.ForegroundColorSpan foregroundColorSpan = new android.text.style.ForegroundColorSpan(value5);
                int value6 = spannableString.length();
                spannableString.setSpan((Object) foregroundColorSpan, 0, value6, 33);
                return spannableString;
            }
            if (integer == null) {
                return spannableString;
            }
            int value7 = integer.intValue();
            android.text.style.ForegroundColorSpan foregroundColorSpan2 = new android.text.style.ForegroundColorSpan(value7);
            int value8 = spannableString.length();
            spannableString.setSpan((Object) foregroundColorSpan2, 0, value8, 33);
            return spannableString;
        }
        return spannableString;
    }

    public static final android.text.SpannableString c(String text, android.content.Context context, int value) {
        kotlin.jvm.internal.p.g((Object) text, "<this>");
        android.text.SpannableString spannableString = new android.text.SpannableString((CharSequence) text);
        if (context != null) {
            int value2 = y3.c.a(context, value);
            Integer integer = Integer.valueOf(value2);
            int value3 = ((Number) integer).intValue();
            if (value3 == 0) {
                if (0 == 0) {
                    return spannableString;
                }
                int value4 = ((Integer) 0).intValue();
                android.text.style.ForegroundColorSpan foregroundColorSpan = new android.text.style.ForegroundColorSpan(value4);
                int value5 = spannableString.length();
                spannableString.setSpan((Object) foregroundColorSpan, 0, value5, 33);
                return spannableString;
            }
            if (integer == null) {
                return spannableString;
            }
            int value6 = integer.intValue();
            android.text.style.ForegroundColorSpan foregroundColorSpan2 = new android.text.style.ForegroundColorSpan(value6);
            int value7 = spannableString.length();
            spannableString.setSpan((Object) foregroundColorSpan2, 0, value7, 33);
            return spannableString;
        }
        return spannableString;
    }

    public static final String d(String text) {
        kotlin.jvm.internal.p.g((Object) text, "<this>");
        int value = ((CharSequence) text).length();
        if (value <= 0) {
            return text;
        }
        StringBuilder stringBuilder = new StringBuilder();
        char value2 = text.charAt(0);
        boolean flag = Character.isLowerCase(value2);
        if (!flag) {
            String text2 = String.valueOf(value2);
            stringBuilder.append((Object) text2);
            String text3 = text.substring(1);
            kotlin.jvm.internal.p.f((Object) text3, "substring(...)");
            stringBuilder.append(text3);
            return stringBuilder.toString();
        }
        String text4 = N8.a.e(value2);
        stringBuilder.append((Object) text4);
        String text5 = text.substring(1);
        kotlin.jvm.internal.p.f((Object) text5, "substring(...)");
        stringBuilder.append(text5);
        return stringBuilder.toString();
    }
}
