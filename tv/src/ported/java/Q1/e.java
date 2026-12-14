package Q1;

/** DeepLinkDispatcher.kt */
public final class e {
    private e() {}

    public static final void a(Q1.f item, android.content.Context context, Q1.c action, android.net.Uri uri, int value, F2.n log) {
        kotlin.jvm.internal.p.f((Object) item, "<this>");
        kotlin.jvm.internal.p.f((Object) context, "context");
        kotlin.jvm.internal.p.f((Object) action, "action");
        kotlin.jvm.internal.p.f((Object) log, "log");
        Q1.g item2 = item.a(context, action, uri, value);
        Q1.g$a item3 = Q1.g$a.a;
        boolean flag = kotlin.jvm.internal.p.a((Object) item2, (Object) item3);
        if (flag) {
            return;
        }
        Q1.g$b item4 = Q1.g$b.a;
        boolean flag2 = kotlin.jvm.internal.p.a((Object) item2, (Object) item4);
        if (!flag2) {
            return;
        }
        String text = Q1.e.c(action);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Deep-link action is unsupported by the current product flavor: ");
        stringBuilder.append(text);
        String text2 = stringBuilder.toString();
        log.warn(text2);
    }

    public static void b(Q1.f item, android.content.Context context, Q1.c item2, android.net.Uri uri, int value, F2.n item3, int value2, Object object) {
        int value3 = (value2 & 4);
        if (value3 == 0) {
            int value4 = (value2 & 8);
            if (value4 == 0) {
                Q1.e.a(item, context, item2, uri, value, item3);
                return;
            }
            Q1.e.a(item, context, item2, uri, 0x20000, item3);
            return;
        }
        int value5 = (value2 & 8);
        if (value5 == 0) {
            Q1.e.a(item, context, item2, (android.net.Uri) null, value, item3);
            return;
        }
        Q1.e.a(item, context, item2, (android.net.Uri) null, 0x20000, item3);
    }

    public static final String c(Q1.c item) {
        Q1.c$i item2 = Q1.c$i.a;
        boolean flag = kotlin.jvm.internal.p.a((Object) item, (Object) item2);
        if (!flag) {
            Q1.c$j item3 = Q1.c$j.a;
            boolean flag2 = kotlin.jvm.internal.p.a((Object) item, (Object) item3);
            if (!flag2) {
                boolean flag3 = item instanceof Q1.c$c;
                if (!flag3) {
                    boolean flag4 = item instanceof Q1.c$d;
                    if (!flag4) {
                        boolean flag5 = item instanceof Q1.c$b;
                        if (!flag5) {
                            boolean flag6 = item instanceof Q1.c$f;
                            if (!flag6) {
                                Q1.c$l item4 = Q1.c$l.a;
                                boolean flag7 = kotlin.jvm.internal.p.a((Object) item, (Object) item4);
                                if (!flag7) {
                                    boolean flag8 = item instanceof Q1.c$a;
                                    if (!flag8) {
                                        boolean flag9 = item instanceof Q1.c$g;
                                        if (!flag9) {
                                            Q1.c$k item5 = Q1.c$k.a;
                                            boolean flag10 = kotlin.jvm.internal.p.a((Object) item, (Object) item5);
                                            if (!flag10) {
                                                boolean flag11 = item instanceof Q1.c$e;
                                                if (!flag11) {
                                                    boolean flag12 = item instanceof Q1.c$h;
                                                    if (!flag12) {
                                                        m6.l item6 = new m6.l();
                                                        throw item6;
                                                    }
                                                    return "import_settings";
                                                }
                                                return "add_extension";
                                            }
                                            return "open_firewall_quick_actions";
                                        }
                                        return "check_activation";
                                    }
                                    return "activate_license";
                                }
                                return "open_license";
                            }
                            return "apply_settings";
                        }
                        return "add_custom_filter";
                    }
                    return "add_dns_server_stamp";
                }
                return "add_dns_server";
            }
            return "open_apps_operating_through_proxy";
        }
        return "open_apps_management";
    }
}
