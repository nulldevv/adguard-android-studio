package com.adguard.android.service.protectionstate;

/** State.kt */
public final class c$a implements X3.a {
    public static final com.adguard.android.service.protectionstate.c$a e;

    static {
        com.adguard.android.service.protectionstate.c$a item = new com.adguard.android.service.protectionstate.c$a();
        e = item;
    }

    public c$a() {}

    public Object a(c4.a item) {
        com.adguard.android.service.protectionstate.c item2 = this.b(item);
        return item2;
    }

    public com.adguard.android.service.protectionstate.c b(c4.a view) {
        kotlin.jvm.internal.p.g((Object) view, "view");
        java.util.List list = view.i();
        if (list == null) {
            com.adguard.android.service.protectionstate.c$i item = com.adguard.android.service.protectionstate.c$i.e;
            return item;
        }
        Object object = f7.q.n0(list);
        String text = (String) object;
        if (text != null) {
            int value = text.hashCode();
            switch (value) {
                case -1911454386:
                {
                    boolean flag = text.equals((Object) "Paused");
                    if (flag) {
                        com.adguard.android.service.protectionstate.c$c item2 = com.adguard.android.service.protectionstate.c$c.e;
                        return item2;
                    }
                    com.adguard.android.service.protectionstate.c$i item3 = com.adguard.android.service.protectionstate.c$i.e;
                    return item3;
                }
                case -232531871:
                {
                    boolean flag2 = text.equals((Object) "Started");
                    if (flag2) {
                        com.adguard.android.service.protectionstate.c$g item4 = com.adguard.android.service.protectionstate.c$g.e;
                        return item4;
                    }
                    com.adguard.android.service.protectionstate.c$i item5 = com.adguard.android.service.protectionstate.c$i.e;
                    return item5;
                }
                case -219666003:
                {
                    boolean flag3 = text.equals((Object) "Stopped");
                    if (flag3) {
                        com.adguard.android.service.protectionstate.c$i item6 = com.adguard.android.service.protectionstate.c$i.e;
                        return item6;
                    }
                    com.adguard.android.service.protectionstate.c$i item7 = com.adguard.android.service.protectionstate.c$i.e;
                    return item7;
                }
                case 218294163:
                {
                    boolean flag4 = text.equals((Object) "Restarting");
                    if (flag4) {
                        com.adguard.android.service.protectionstate.c$f item8 = com.adguard.android.service.protectionstate.c$f.e;
                        return item8;
                    }
                    com.adguard.android.service.protectionstate.c$i item9 = com.adguard.android.service.protectionstate.c$i.e;
                    return item9;
                }
                case 319074967:
                {
                    boolean flag5 = text.equals((Object) "PausedTimer");
                    if (flag5) {
                        com.adguard.android.service.protectionstate.c$a$a item10 = com.adguard.android.service.protectionstate.c$a$a.e;
                        Object object2 = view.k(text, (kotlin.jvm.functions.Function1) item10);
                        com.adguard.android.service.protectionstate.c$e item11 = (com.adguard.android.service.protectionstate.c$e) object2;
                        if (item11 != null) {
                            return item11;
                        }
                        com.adguard.android.management.protection.PauseDuration pauseDuration = com.adguard.android.management.protection.PauseDuration.Minutes_2;
                        com.adguard.android.service.protectionstate.c$e item12 = new com.adguard.android.service.protectionstate.c$e(pauseDuration);
                        return item12;
                    }
                    com.adguard.android.service.protectionstate.c$i item13 = com.adguard.android.service.protectionstate.c$i.e;
                    return item13;
                }
                case 1343188080:
                {
                    boolean flag6 = text.equals((Object) "PausedByThirdPartyVpn");
                    if (flag6) {
                        com.adguard.android.service.protectionstate.c$d item14 = com.adguard.android.service.protectionstate.c$d.e;
                        return item14;
                    }
                    com.adguard.android.service.protectionstate.c$i item15 = com.adguard.android.service.protectionstate.c$i.e;
                    return item15;
                }
                case 1381450848:
                {
                    boolean flag7 = text.equals((Object) "Starting");
                    if (flag7) {
                        com.adguard.android.service.protectionstate.c$h item16 = com.adguard.android.service.protectionstate.c$h.e;
                        return item16;
                    }
                    com.adguard.android.service.protectionstate.c$i item17 = com.adguard.android.service.protectionstate.c$i.e;
                    return item17;
                }
            }
            com.adguard.android.service.protectionstate.c$i item18 = com.adguard.android.service.protectionstate.c$i.e;
            return item18;
        }
        com.adguard.android.service.protectionstate.c$i item19 = com.adguard.android.service.protectionstate.c$i.e;
        return item19;
    }
}
