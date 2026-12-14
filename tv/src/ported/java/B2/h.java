package B2;

/** IntegerExtensions.kt */
public final class h {
    private h() {}

    public static final int a(android.content.Context context, int value, int value2) {
        kotlin.jvm.internal.p.f((Object) context, "<this>");
        if (value != 0) {
            android.util.TypedValue typedValue = new android.util.TypedValue();
            android.content.res.Resources.Theme theme = context.getTheme();
            boolean flag = theme.resolveAttribute(value, typedValue, true);
            if (!flag) {
                return value2;
            }
            int value3 = typedValue.type;
            if (value3 != 17) {
                return value2;
            }
            return typedValue.data;
        }
        return value2;
    }

    public static final int b(android.content.Context context, int value, int value2) {
        kotlin.jvm.internal.p.f((Object) context, "<this>");
        if (value != 0) {
            android.util.TypedValue typedValue = new android.util.TypedValue();
            android.content.res.Resources.Theme theme = context.getTheme();
            boolean flag = theme.resolveAttribute(value, typedValue, true);
            if (!flag) {
                return value2;
            }
            Integer integer = Integer.valueOf(16);
            Integer integer2 = Integer.valueOf(17);
            Integer[] array = new Integer[] {integer, integer2};
            int value3 = typedValue.type;
            Integer integer3 = Integer.valueOf(value3);
            boolean flag2 = n6.i.D((Object[]) array, (Object) integer3);
            if (!flag2) {
                return value2;
            }
            return typedValue.data;
        }
        return value2;
    }
}
