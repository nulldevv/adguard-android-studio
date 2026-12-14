package B2;

/** BooleanExtensions.kt */
public final class b {
    private b() {}

    public static final boolean a(android.content.Context context, int value, boolean flag) {
        kotlin.jvm.internal.p.f((Object) context, "<this>");
        if (value != 0) {
            android.util.TypedValue typedValue = new android.util.TypedValue();
            android.content.res.Resources.Theme theme = context.getTheme();
            boolean flag2 = theme.resolveAttribute(value, typedValue, true);
            if (!flag2) {
                return flag;
            }
            int value2 = typedValue.type;
            if (value2 != 18) {
                return flag;
            }
            int value3 = typedValue.data;
            if (value3 == 0) {
                return false;
            }
            return true;
        }
        return flag;
    }

    public static boolean b(android.content.Context context, int value, boolean flag, int value2, Object object) {
        int value3 = (value2 & 2);
        if (value3 == 0) {
            return B2.b.a(context, value, flag);
        }
        return B2.b.a(context, value, false);
    }
}
