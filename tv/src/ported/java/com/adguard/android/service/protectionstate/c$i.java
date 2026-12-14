package com.adguard.android.service.protectionstate;

/** State.kt */
public final class c$i implements com.adguard.android.service.protectionstate.c {
    public static final com.adguard.android.service.protectionstate.c$i e;

    static {
        com.adguard.android.service.protectionstate.c$i item = new com.adguard.android.service.protectionstate.c$i();
        e = item;
    }

    public c$i() {}

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof com.adguard.android.service.protectionstate.c$i;
            if (flag) {
                return true;
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 0x17761829;
    }

    public void serialize(f3.b item) {
        com.adguard.android.service.protectionstate.c$b.a((com.adguard.android.service.protectionstate.c) this, item);
    }

    public String toString() {
        return "Stopped";
    }
}
