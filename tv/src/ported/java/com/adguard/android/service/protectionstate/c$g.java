package com.adguard.android.service.protectionstate;

/** State.kt */
public final class c$g implements com.adguard.android.service.protectionstate.c {
    public static final com.adguard.android.service.protectionstate.c$g e;

    static {
        com.adguard.android.service.protectionstate.c$g item = new com.adguard.android.service.protectionstate.c$g();
        e = item;
    }

    public c$g() {}

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof com.adguard.android.service.protectionstate.c$g;
            if (flag) {
                return true;
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 0x16b1c6dd;
    }

    public void serialize(f3.b item) {
        com.adguard.android.service.protectionstate.c$b.a((com.adguard.android.service.protectionstate.c) this, item);
    }

    public String toString() {
        return "Started";
    }
}
