package y2;

/** DeepLinkDispatcher.kt */
public final class e {
    private e() {}

    public static final void a(y2.f item, android.content.Context context, y2.c action, android.net.Uri uri, int value, C3.n log) {
        kotlin.jvm.internal.p.g((Object) item, "<this>");
        kotlin.jvm.internal.p.g((Object) context, "context");
        kotlin.jvm.internal.p.g((Object) action, "action");
        kotlin.jvm.internal.p.g((Object) log, "log");
        y2.g item2 = item.a(context, action, uri, value);
        y2.g$a item3 = y2.g$a.a;
        boolean flag = kotlin.jvm.internal.p.b((Object) item2, (Object) item3);
        if (flag) {
            return;
        }
        y2.g$b item4 = y2.g$b.a;
        boolean flag2 = kotlin.jvm.internal.p.b((Object) item2, (Object) item4);
        if (!flag2) {
            return;
        }
        String text = y2.e.c(action);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Deep-link action is unsupported by the current product flavor: ");
        stringBuilder.append(text);
        String text2 = stringBuilder.toString();
        log.warn(text2);
    }

    public static void b(y2.f item, android.content.Context context, y2.c item2, android.net.Uri uri, int value, C3.n item3, int value2, Object object) {
        int value3 = (value2 & 4);
        if (value3 == 0) {
            int value4 = (value2 & 8);
            if (value4 == 0) {
                y2.e.a(item, context, item2, uri, value, item3);
                return;
            }
            y2.e.a(item, context, item2, uri, 0x20000, item3);
            return;
        }
        int value5 = (value2 & 8);
        if (value5 == 0) {
            y2.e.a(item, context, item2, (android.net.Uri) null, value, item3);
            return;
        }
        y2.e.a(item, context, item2, (android.net.Uri) null, 0x20000, item3);
    }

    public static final String c(y2.c item) {
        y2.c$i item2 = y2.c$i.a;
        boolean flag = kotlin.jvm.internal.p.b((Object) item, (Object) item2);
        if (!flag) {
            y2.c$j item3 = y2.c$j.a;
            boolean flag2 = kotlin.jvm.internal.p.b((Object) item, (Object) item3);
            if (!flag2) {
                boolean flag3 = item instanceof y2.c$c;
                if (!flag3) {
                    boolean flag4 = item instanceof y2.c$d;
                    if (!flag4) {
                        boolean flag5 = item instanceof y2.c$b;
                        if (!flag5) {
                            boolean flag6 = item instanceof y2.c$f;
                            if (!flag6) {
                                y2.c$l item4 = y2.c$l.a;
                                boolean flag7 = kotlin.jvm.internal.p.b((Object) item, (Object) item4);
                                if (!flag7) {
                                    boolean flag8 = item instanceof y2.c$a;
                                    if (!flag8) {
                                        boolean flag9 = item instanceof y2.c$g;
                                        if (!flag9) {
                                            y2.c$k item5 = y2.c$k.a;
                                            boolean flag10 = kotlin.jvm.internal.p.b((Object) item, (Object) item5);
                                            if (!flag10) {
                                                boolean flag11 = item instanceof y2.c$e;
                                                if (!flag11) {
                                                    boolean flag12 = item instanceof y2.c$h;
                                                    if (!flag12) {
                                                        e7.l item6 = new e7.l();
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
