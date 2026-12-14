package com.adguard.android.ui.fragment;

/** HomeFragment.kt */
public final class HomeFragment$e$a implements com.adguard.android.ui.fragment.HomeFragment$e {
    public final int a;

    public HomeFragment$e$a(int value) {
        this.a = value;
    }

    public int a() {
        return this.a;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof com.adguard.android.ui.fragment.HomeFragment$e$a;
            if (flag) {
                com.adguard.android.ui.fragment.HomeFragment$e$a item = (com.adguard.android.ui.fragment.HomeFragment$e$a) object;
                int value = this.a;
                int value2 = item.a;
                if (value == value2) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int value = this.a;
        return Integer.hashCode(value);
    }

    public String toString() {
        int value = this.a;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Default(defaultRes=");
        stringBuilder.append(value);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
