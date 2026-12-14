package com.adguard.android.service.protectionstate;

/** State.kt */
public final class c$d implements com.adguard.android.service.protectionstate.c {
    public static final com.adguard.android.service.protectionstate.c$d e;

    static {
        com.adguard.android.service.protectionstate.c$d item = new com.adguard.android.service.protectionstate.c$d();
        e = item;
    }

    public c$d() {}

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof com.adguard.android.service.protectionstate.c$d;
            if (flag) {
                return true;
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 0x7cec51ec;
    }

    public void serialize(f3.b item) {
        com.adguard.android.service.protectionstate.c$b.a((com.adguard.android.service.protectionstate.c) this, item);
    }

    public String toString() {
        return "PausedByThirdPartyVpn";
    }
}
