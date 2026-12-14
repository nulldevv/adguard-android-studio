package com.adguard.android.service.protectionstate;

/** State.kt */
public final class c$b {
    private c$b() {}

    public static void a(com.adguard.android.service.protectionstate.c item, f3.b view) {
        kotlin.jvm.internal.p.f((Object) view, "view");
        boolean flag = item instanceof com.adguard.android.service.protectionstate.c$h;
        if (!flag) {
            boolean flag2 = item instanceof com.adguard.android.service.protectionstate.c$g;
            if (!flag2) {
                boolean flag3 = item instanceof com.adguard.android.service.protectionstate.c$i;
                if (!flag3) {
                    boolean flag4 = item instanceof com.adguard.android.service.protectionstate.c$c;
                    if (!flag4) {
                        boolean flag5 = item instanceof com.adguard.android.service.protectionstate.c$e;
                        if (!flag5) {
                            boolean flag6 = item instanceof com.adguard.android.service.protectionstate.c$d;
                            if (!flag6) {
                                boolean flag7 = item instanceof com.adguard.android.service.protectionstate.c$f;
                                if (!flag7) {
                                    m6.l item2 = new m6.l();
                                    throw item2;
                                }
                                com.adguard.android.service.protectionstate.c$b$g item3 = com.adguard.android.service.protectionstate.c$b$g.e;
                                view.a("Restarting", (kotlin.jvm.functions.Function1) item3);
                                return;
                            }
                            com.adguard.android.service.protectionstate.c$b$f item4 = com.adguard.android.service.protectionstate.c$b$f.e;
                            view.a("PausedByThirdPartyVpn", (kotlin.jvm.functions.Function1) item4);
                            return;
                        }
                        com.adguard.android.service.protectionstate.c$b$e item5 = new com.adguard.android.service.protectionstate.c$b$e(item);
                        view.a("PausedTimer", (kotlin.jvm.functions.Function1) item5);
                        return;
                    }
                    com.adguard.android.service.protectionstate.c$b$d item6 = com.adguard.android.service.protectionstate.c$b$d.e;
                    view.a("Paused", (kotlin.jvm.functions.Function1) item6);
                    return;
                }
                com.adguard.android.service.protectionstate.c$b$c item7 = com.adguard.android.service.protectionstate.c$b$c.e;
                view.a("Stopped", (kotlin.jvm.functions.Function1) item7);
                return;
            }
            com.adguard.android.service.protectionstate.c$b$b item8 = com.adguard.android.service.protectionstate.c$b$b.e;
            view.a("Started", (kotlin.jvm.functions.Function1) item8);
            return;
        }
        com.adguard.android.service.protectionstate.c$b$a item9 = com.adguard.android.service.protectionstate.c$b$a.e;
        view.a("Starting", (kotlin.jvm.functions.Function1) item9);
    }
}
