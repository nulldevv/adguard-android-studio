package W4;

/** ViewExtensionsForState.kt */
public final class p {
    private p() {}

    public static final void a(android.widget.TextView textView, android.content.res.ColorStateList colorStateList, int[] intArray) {
        kotlin.jvm.internal.p.g((Object) textView, "<this>");
        kotlin.jvm.internal.p.g((Object) intArray, "intArray");
        if (colorStateList == null) {
            if (0 != 0) {
                int value = ((Integer) 0).intValue();
                if (value == 0) {
                    if (0 == 0) {
                        return;
                    }
                    int value2 = ((Number) 0).intValue();
                    textView.setTextColor(value2);
                    return;
                }
                if (0 == 0) {
                    return;
                }
                int value3 = ((Number) 0).intValue();
                textView.setTextColor(value3);
                return;
            }
            if (0 == 0) {
                return;
            }
            int value4 = ((Number) 0).intValue();
            textView.setTextColor(value4);
            return;
        }
        int value5 = colorStateList.getColorForState(intArray, 0);
        Integer integer = Integer.valueOf(value5);
        if (integer != null) {
            int value6 = integer.intValue();
            if (value6 == 0) {
                if (0 == 0) {
                    return;
                }
                int value7 = ((Number) 0).intValue();
                textView.setTextColor(value7);
                return;
            }
            if (integer == null) {
                return;
            }
            int value8 = ((Number) integer).intValue();
            textView.setTextColor(value8);
            return;
        }
        if (integer == null) {
            return;
        }
        int value9 = ((Number) integer).intValue();
        textView.setTextColor(value9);
    }
}
