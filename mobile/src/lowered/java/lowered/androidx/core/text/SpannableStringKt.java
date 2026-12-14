package lowered.androidx.core.text;

/** androidx.core.text.SpannableStringKt */
public final class SpannableStringKt {

    /** clearSpans(Landroid/text/Spannable;)V */
    public static void clearSpans(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.lang.CharSequence) arg1).length();
                    o1 = api.java.lang.Object.class;
                    i2 = 0;
                    o2 = null;
                    o0 = ((api.android.text.Spanned) arg1).getSpans(i2, i0, o1);
                    i1 = java.lang.reflect.Array.getLength(o0);
                case 1:
                    if (i2 >= i1) { block = 3; continue; }
                case 2:
                    o3 = ((Object[]) o0)[i2];
                    ((api.android.text.Spannable) arg1).removeSpan(o3);
                    i2 = i2 + 1;
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }

    /** set(Landroid/text/Spannable;IILjava/lang/Object;)V */
    public static void set(Object arg1, int arg2, int arg3, Object arg4) throws Throwable {
        int i0 = 0;
        i0 = 17;
        ((api.android.text.Spannable) arg1).setSpan(arg4, arg2, arg3, i0);
        return;
    }

    /** set(Landroid/text/Spannable;Lz7/h;Ljava/lang/Object;)V */
    public static void set$2(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        o0 = ((api.z7.h) arg2).k();
        i0 = ((api.java.lang.Integer) o0).intValue();
        arg2 = ((api.z7.h) arg2).j();
        iA1 = ((api.java.lang.Integer) arg2).intValue();
        i1 = 17;
        ((api.android.text.Spannable) arg1).setSpan(arg3, i0, iA1, i1);
        return;
    }

    /** toSpannable(Ljava/lang/CharSequence;)Landroid/text/Spannable; */
    public static Object toSpannable(Object arg1) throws Throwable {
        arg1 = api.android.text.SpannableString.valueOf(arg1);
        return arg1;
    }
}
