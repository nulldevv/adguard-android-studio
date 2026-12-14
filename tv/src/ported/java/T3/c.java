package T3;

/** FontStyleExtensions.kt */
public final class c {
    private c() {}

    public static final void a(android.widget.TextView textView, int value, android.content.res.ColorStateList colorStateList, float value2, boolean flag) {
        kotlin.jvm.internal.p.f((Object) textView, "<this>");
        if (colorStateList == null) {
            if (value == 0) {
                T3.c.c(textView, value2, flag);
                return;
            }
            android.content.Context context = ((android.view.View) textView).getContext();
            android.graphics.Typeface typeface = androidx.core.content.res.ResourcesCompat.getFont(context, value);
            textView.setTypeface(typeface);
            T3.c.c(textView, value2, flag);
            return;
        }
        textView.setTextColor(colorStateList);
        if (value == 0) {
            T3.c.c(textView, value2, flag);
            return;
        }
        android.content.Context context2 = ((android.view.View) textView).getContext();
        android.graphics.Typeface typeface2 = androidx.core.content.res.ResourcesCompat.getFont(context2, value);
        textView.setTypeface(typeface2);
        T3.c.c(textView, value2, flag);
    }

    public static void b(android.widget.TextView textView, int value, android.content.res.ColorStateList colorStateList, float value2, boolean flag, int value3, Object object) {
        int value4 = (value3 & 1);
        if (value4 == 0) {
            int value5 = (value3 & 2);
            if (value5 == 0) {
                int value6 = (value3 & 4);
                if (value6 == 0) {
                    int value7 = (value3 & 8);
                    if (value7 == 0) {
                        T3.c.a(textView, value, colorStateList, value2, flag);
                        return;
                    }
                    T3.c.a(textView, value, colorStateList, value2, false);
                    return;
                }
                int value8 = (value3 & 8);
                if (value8 == 0) {
                    T3.c.a(textView, value, colorStateList, 0.0f, flag);
                    return;
                }
                T3.c.a(textView, value, colorStateList, 0.0f, false);
                return;
            }
            int value9 = (value3 & 4);
            if (value9 == 0) {
                int value10 = (value3 & 8);
                if (value10 == 0) {
                    T3.c.a(textView, value, (android.content.res.ColorStateList) null, value2, flag);
                    return;
                }
                T3.c.a(textView, value, (android.content.res.ColorStateList) null, value2, false);
                return;
            }
            int value11 = (value3 & 8);
            if (value11 == 0) {
                T3.c.a(textView, value, (android.content.res.ColorStateList) null, 0.0f, flag);
                return;
            }
            T3.c.a(textView, value, (android.content.res.ColorStateList) null, 0.0f, false);
            return;
        }
        int value12 = (value3 & 2);
        if (value12 == 0) {
            int value13 = (value3 & 4);
            if (value13 == 0) {
                int value14 = (value3 & 8);
                if (value14 == 0) {
                    T3.c.a(textView, 0, colorStateList, value2, flag);
                    return;
                }
                T3.c.a(textView, 0, colorStateList, value2, false);
                return;
            }
            int value15 = (value3 & 8);
            if (value15 == 0) {
                T3.c.a(textView, 0, colorStateList, 0.0f, flag);
                return;
            }
            T3.c.a(textView, 0, colorStateList, 0.0f, false);
            return;
        }
        int value16 = (value3 & 4);
        if (value16 == 0) {
            int value17 = (value3 & 8);
            if (value17 == 0) {
                T3.c.a(textView, 0, (android.content.res.ColorStateList) null, value2, flag);
                return;
            }
            T3.c.a(textView, 0, (android.content.res.ColorStateList) null, value2, false);
            return;
        }
        int value18 = (value3 & 8);
        if (value18 == 0) {
            T3.c.a(textView, 0, (android.content.res.ColorStateList) null, 0.0f, flag);
            return;
        }
        T3.c.a(textView, 0, (android.content.res.ColorStateList) null, 0.0f, false);
    }

    public static final void c(android.widget.TextView textView, float value, boolean flag) {
        int value2 = (value == 0.0f ? 0 : value < 0.0f ? -1 : 1);
        if (value2 != 0) {
            textView.setTextSize(0, value);
            textView.setAllCaps(flag);
            return;
        }
        textView.setAllCaps(flag);
    }
}
