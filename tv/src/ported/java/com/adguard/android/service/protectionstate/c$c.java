package com.adguard.android.service.protectionstate;

/** State.kt */
public final class c$c implements com.adguard.android.service.protectionstate.c {
    public static final com.adguard.android.service.protectionstate.c$c e;

    static {
        com.adguard.android.service.protectionstate.c$c item = new com.adguard.android.service.protectionstate.c$c();
        e = item;
    }

    public c$c() {}

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof com.adguard.android.service.protectionstate.c$c;
            if (flag) {
                return true;
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return -921839790;
    }

    public void serialize(f3.b item) {
        com.adguard.android.service.protectionstate.c$b.a((com.adguard.android.service.protectionstate.c) this, item);
    }

    public String toString() {
        return "Paused";
    }
}
