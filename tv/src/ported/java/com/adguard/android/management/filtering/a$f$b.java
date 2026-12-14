package com.adguard.android.management.filtering;

/** FilteringManager.kt */
public final class a$f$b implements P2.d, com.adguard.android.management.filtering.a$f {
    public static final com.adguard.android.management.filtering.a$f$b a;

    static {
        com.adguard.android.management.filtering.a$f$b item = new com.adguard.android.management.filtering.a$f$b();
        a = item;
    }

    public a$f$b() {}

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof com.adguard.android.management.filtering.a$f$b;
            if (flag) {
                return true;
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 0xc845be0;
    }

    public String toString() {
        return "InProgress";
    }
}
