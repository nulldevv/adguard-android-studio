package com.adguard.mobile.multikit.common.ui.embryo.symbiote.utils;

/** RecreateSupportActivity.kt */
public final class RecreateSupportActivity$b {
    public final android.graphics.Bitmap a;
    public final int b;

    public RecreateSupportActivity$b(android.graphics.Bitmap bitmap, int value) {
        kotlin.jvm.internal.p.g((Object) bitmap, "bitmap");
        this.a = bitmap;
        this.b = value;
    }

    public final android.graphics.Bitmap a() {
        return this.a;
    }

    public final int b() {
        return this.b;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof com.adguard.mobile.multikit.common.ui.embryo.symbiote.utils.RecreateSupportActivity$b;
            if (flag) {
                com.adguard.mobile.multikit.common.ui.embryo.symbiote.utils.RecreateSupportActivity$b item = (com.adguard.mobile.multikit.common.ui.embryo.symbiote.utils.RecreateSupportActivity$b) object;
                android.graphics.Bitmap bitmap = this.a;
                android.graphics.Bitmap bitmap2 = item.a;
                boolean flag2 = kotlin.jvm.internal.p.b((Object) bitmap, (Object) bitmap2);
                if (flag2) {
                    int value = this.b;
                    int value2 = item.b;
                    if (value == value2) {
                        return true;
                    }
                    return false;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        android.graphics.Bitmap bitmap = this.a;
        int value = bitmap.hashCode();
        int value2 = (value * 31);
        int value3 = this.b;
        int value4 = Integer.hashCode(value3);
        return (value2 + value4);
    }

    public String toString() {
        android.graphics.Bitmap bitmap = this.a;
        int value = this.b;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("KitRecreatePhase1(bitmap=");
        stringBuilder.append((Object) bitmap);
        stringBuilder.append(", color=");
        stringBuilder.append(value);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
