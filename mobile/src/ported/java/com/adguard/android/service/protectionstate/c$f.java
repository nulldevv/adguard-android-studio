package com.adguard.android.service.protectionstate;

/** State.kt */
public final class c$f implements com.adguard.android.service.protectionstate.c {
    public static final com.adguard.android.service.protectionstate.c$f e;

    static {
        com.adguard.android.service.protectionstate.c$f item = new com.adguard.android.service.protectionstate.c$f();
        e = item;
    }

    public c$f() {}

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof com.adguard.android.service.protectionstate.c$f;
            if (flag) {
                return true;
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return -306276457;
    }

    public void serialize(c4.b item) {
        com.adguard.android.service.protectionstate.c$b.a((com.adguard.android.service.protectionstate.c) this, item);
    }

    public String toString() {
        return "Restarting";
    }
}
