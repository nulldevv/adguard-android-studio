package com.adguard.android.service.protectionstate;

/** State.kt */
public final class c$h implements com.adguard.android.service.protectionstate.c {
    public static final com.adguard.android.service.protectionstate.c$h e;

    static {
        com.adguard.android.service.protectionstate.c$h item = new com.adguard.android.service.protectionstate.c$h();
        e = item;
    }

    public c$h() {}

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof com.adguard.android.service.protectionstate.c$h;
            if (flag) {
                return true;
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return -1081662108;
    }

    public void serialize(c4.b item) {
        com.adguard.android.service.protectionstate.c$b.a((com.adguard.android.service.protectionstate.c) this, item);
    }

    public String toString() {
        return "Starting";
    }
}
