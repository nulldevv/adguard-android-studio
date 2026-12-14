package com.adguard.mobile.multikit.common.ui.extension;

/** StateListExtensions.kt */
public final class i {
    private i() {}

    public static final android.content.res.ColorStateList a(android.content.res.ColorStateList colorStateList, int[] intArrayChecked, int[] intArrayUnchecked) {
        kotlin.jvm.internal.p.f((Object) colorStateList, "<this>");
        kotlin.jvm.internal.p.f((Object) intArrayChecked, "intArrayChecked");
        kotlin.jvm.internal.p.f((Object) intArrayUnchecked, "intArrayUnchecked");
        n2.a item = n2.a.a;
        boolean flag = item.e();
        if (flag) {
            int value = colorStateList.getColorForState(intArrayChecked, 0);
            int value2 = colorStateList.getColorForState(intArrayUnchecked, 0);
            if (value != 0) {
                if (value2 != 0) {
                    int[] array = new int[] {0x10100a0};
                    int[] array2 = new int[] {-16842912};
                    int[][] array3 = new int[][] {array, array2};
                    int[] array4 = new int[] {value, value2};
                    return new android.content.res.ColorStateList(array3, array4);
                }
                return colorStateList;
            }
            return colorStateList;
        }
        return colorStateList;
    }
}
