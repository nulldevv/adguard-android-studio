package com.adguard.android.ui.fragment;

/** HomeFragment.kt */
public final class HomeFragment$e$b implements com.adguard.android.ui.fragment.HomeFragment$e {
    public final int a;
    public final int b;

    public HomeFragment$e$b(int value, int value2) {
        this.a = value;
        this.b = value2;
    }

    public int a() {
        g5.t item = g5.t.a;
        boolean flag = item.a();
        if (!flag) {
            return this.b;
        }
        int value = this.a;
        return value;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof com.adguard.android.ui.fragment.HomeFragment$e$b;
            if (flag) {
                com.adguard.android.ui.fragment.HomeFragment$e$b item = (com.adguard.android.ui.fragment.HomeFragment$e$b) object;
                int value = this.a;
                int value2 = item.a;
                if (value == value2) {
                    int value3 = this.b;
                    int value4 = item.b;
                    if (value3 == value4) {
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
        int value = this.a;
        int value2 = Integer.hashCode(value);
        int value3 = (value2 * 31);
        int value4 = this.b;
        int value5 = Integer.hashCode(value4);
        return (value3 + value5);
    }

    public String toString() {
        int value = this.a;
        int value2 = this.b;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Dynamic(darkRes=");
        stringBuilder.append(value);
        stringBuilder.append(", lightRes=");
        stringBuilder.append(value2);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
