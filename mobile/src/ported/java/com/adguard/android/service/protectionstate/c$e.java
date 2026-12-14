package com.adguard.android.service.protectionstate;

/** State.kt */
public final class c$e implements com.adguard.android.service.protectionstate.c {
    public final com.adguard.android.management.protection.PauseDuration e;

    public c$e(com.adguard.android.management.protection.PauseDuration duration) {
        kotlin.jvm.internal.p.g((Object) duration, "duration");
        this.e = duration;
    }

    public final com.adguard.android.management.protection.PauseDuration a() {
        return this.e;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof com.adguard.android.service.protectionstate.c$e;
            if (flag) {
                com.adguard.android.service.protectionstate.c$e item = (com.adguard.android.service.protectionstate.c$e) object;
                com.adguard.android.management.protection.PauseDuration pauseDuration = this.e;
                com.adguard.android.management.protection.PauseDuration pauseDuration2 = item.e;
                if (pauseDuration == pauseDuration2) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        com.adguard.android.management.protection.PauseDuration pauseDuration = this.e;
        return pauseDuration.hashCode();
    }

    public void serialize(c4.b item) {
        com.adguard.android.service.protectionstate.c$b.a((com.adguard.android.service.protectionstate.c) this, item);
    }

    public String toString() {
        com.adguard.android.management.protection.PauseDuration pauseDuration = this.e;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("PausedTimer(duration=");
        stringBuilder.append((Object) pauseDuration);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
