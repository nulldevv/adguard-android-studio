package com.adguard.android.service.protectionstate;

/** PausedTimerEventTracker.kt */
public final class a {
    public com.adguard.android.management.protection.PauseDuration a;

    public a() {}

    public final boolean a(com.adguard.android.service.protectionstate.c state) {
        kotlin.jvm.internal.p.g((Object) state, "state");
        boolean flag = state instanceof com.adguard.android.service.protectionstate.c$e;
        if (flag) {
            com.adguard.android.management.protection.PauseDuration pauseDuration = this.a;
            com.adguard.android.service.protectionstate.c$e item = (com.adguard.android.service.protectionstate.c$e) state;
            com.adguard.android.management.protection.PauseDuration pauseDuration2 = item.a();
            if (pauseDuration != pauseDuration2) {
                com.adguard.android.management.protection.PauseDuration pauseDuration3 = item.a();
                this.a = pauseDuration3;
                return true;
            }
            return false;
        }
        this.a = null;
        return false;
    }

    public final void b() {
        this.a = null;
    }
}
