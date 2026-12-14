package m2;

/** RequestsStatsSummaryExtensions.kt */
public final class c {
    private c() {}

    public static final CharSequence a(android.content.Context context, F5.f localization, long value, long value2, long value3) {
        kotlin.jvm.internal.p.g((Object) context, "<this>");
        kotlin.jvm.internal.p.g((Object) localization, "localization");
        Z2.a item = Z2.a.a;
        y5.b item2 = Z2.a.b(item, localization, (Z2.a$a) null, 2, (Object) null);
        x5.w item3 = y5.b.b(item2, value, 0, 2, (Object) null);
        String text = g.q.b(item3, context);
        x5.w item4 = y5.b.b(item2, value2, 0, 2, (Object) null);
        String text2 = g.q.b(item4, context);
        x5.w item5 = y5.b.b(item2, value3, 0, 2, (Object) null);
        String text3 = g.q.b(item5, context);
        int value4 = e.b.C;
        android.text.SpannableString spannableString = g.o.c(" / ", context, value4);
        android.text.SpannableStringBuilder spannableStringBuilder = new android.text.SpannableStringBuilder();
        int value5 = e.b.H;
        android.text.SpannableString spannableString2 = g.o.c(text, context, value5);
        android.text.SpannableStringBuilder spannableStringBuilder2 = spannableStringBuilder.append((CharSequence) spannableString2);
        android.text.SpannableStringBuilder spannableStringBuilder3 = spannableStringBuilder2.append((CharSequence) spannableString);
        int value6 = e.b.F;
        android.text.SpannableString spannableString3 = g.o.c(text2, context, value6);
        android.text.SpannableStringBuilder spannableStringBuilder4 = spannableStringBuilder3.append((CharSequence) spannableString3);
        android.text.SpannableStringBuilder spannableStringBuilder5 = spannableStringBuilder4.append((CharSequence) spannableString);
        int value7 = e.b.J;
        android.text.SpannableString spannableString4 = g.o.c(text3, context, value7);
        android.text.SpannableStringBuilder spannableStringBuilder6 = spannableStringBuilder5.append((CharSequence) spannableString4);
        kotlin.jvm.internal.p.f((Object) spannableStringBuilder6, "append(...)");
        return spannableStringBuilder6;
    }
}
