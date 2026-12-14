package lowered.k;

/** k.b$a */
public final class b$a {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** <init>(Lkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        ((api.k.b$a) self).$init();
        return;
    }

    /** a(Lc4/a;)Ljava/lang/Object; */
    public static Object a(Object self, Object arg1) throws Throwable {
        arg1 = ((api.k.b$a) self).b(arg1);
        return arg1;
    }

    /** b(Lc4/a;)Lk/b; */
    public static Object b(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null, o17 = null, o18 = null, o19 = null, o20 = null, o21 = null, o22 = null, o23 = null, o24 = null;
        int i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = arg1;
                    o1 = "view";
                    api.kotlin.jvm.internal.p.g(o0, o1);
                    o1 = "cb_filter_default";
                    o2 = api.k.b$a$f.e;
                    o1 = ((api.c4.a) o0).m(o1, o2);
                    i2 = 0;
                    o2 = null;
                    if (o1 == null) { block = 2; continue; }
                case 1:
                    o1 = api.f7.q.i0(o1);
                    o6 = o1;
                    block = 3; continue;
                case 2:
                    o6 = o2;
                case 3:
                    o1 = "cb_filter_custom";
                    o3 = api.k.b$a$b.e;
                    o1 = ((api.c4.a) o0).m(o1, o3);
                    if (o1 == null) { block = 5; continue; }
                case 4:
                    o1 = api.f7.q.i0(o1);
                    o8 = o1;
                    block = 6; continue;
                case 5:
                    o8 = o2;
                case 6:
                    o1 = "dns_filter_list";
                    o3 = api.k.b$a$d.e;
                    o1 = ((api.c4.a) o0).m(o1, o3);
                    if (o1 == null) { block = 8; continue; }
                case 7:
                    o1 = api.f7.q.i0(o1);
                    o9 = o1;
                    block = 9; continue;
                case 8:
                    o9 = o2;
                case 9:
                    o1 = "disabled_apps";
                    o3 = api.k.b$a$c.e;
                    o1 = ((api.c4.a) o0).m(o1, o3);
                    if (o1 == null) { block = 11; continue; }
                case 10:
                    o1 = api.f7.q.i0(o1);
                    o13 = o1;
                    block = 12; continue;
                case 11:
                    o13 = o2;
                case 12:
                    o1 = "user_rules";
                    o3 = api.k.b$a$g.e;
                    o1 = ((api.c4.a) o0).m(o1, o3);
                    if (o1 == null) { block = 14; continue; }
                case 13:
                    o1 = api.f7.q.i0(o1);
                    o16 = o1;
                    block = 15; continue;
                case 14:
                    o16 = o2;
                case 15:
                    o1 = "dns_user_rules";
                    o3 = api.k.b$a$e.e;
                    o1 = ((api.c4.a) o0).m(o1, o3);
                    if (o1 == null) { block = 17; continue; }
                case 16:
                    o1 = api.f7.q.i0(o1);
                    o18 = o1;
                    block = 18; continue;
                case 17:
                    o18 = o2;
                case 18:
                    o1 = "allowlist_rules";
                    o3 = api.k.b$a$a.e;
                    o1 = ((api.c4.a) o0).m(o1, o3);
                    if (o1 == null) { block = 20; continue; }
                case 19:
                    o2 = api.f7.q.i0(o1);
                case 20:
                    o19 = o2;
                    o1 = api.k.b.$allocate();
                    o3 = o1;
                    o2 = "license";
                    o4 = ((api.c4.a) o0).p(o2);
                    o2 = "cb_filter_default_override";
                    o5 = ((api.c4.a) o0).g(o2);
                    o2 = "cb_filter_custom_override";
                    o7 = ((api.c4.a) o0).g(o2);
                    o2 = "dns_filter_list_override";
                    o10 = ((api.c4.a) o0).g(o2);
                    o2 = "dns_server_id";
                    o11 = ((api.c4.a) o0).b(o2);
                    o2 = "stealth_mode";
                    o12 = ((api.c4.a) o0).b(o2);
                    o2 = "browsing_security";
                    o14 = ((api.c4.a) o0).g(o2);
                    o2 = "user_rules_override";
                    o15 = ((api.c4.a) o0).g(o2);
                    o2 = "dns_user_rules_override";
                    o17 = ((api.c4.a) o0).g(o2);
                    o2 = "disable_youtube_feature";
                    o20 = ((api.c4.a) o0).g(o2);
                    o2 = "disable_integration_feature";
                    o21 = ((api.c4.a) o0).g(o2);
                    o2 = "disable_security_related_features";
                    o22 = ((api.c4.a) o0).g(o2);
                    o2 = "disable_pause_protection_feature";
                    o23 = ((api.c4.a) o0).g(o2);
                    o2 = "simplified_ui_mode";
                    o24 = ((api.c4.a) o0).g(o2);
                    ((api.k.b) o3).$init(o4, o5, o6, o7, o8, o9, o10, o11, o12, o13, o14, o15, o16, o17, o18, o19, o20, o21, o22, o23, o24);
                    return o1;
            }
        }
    }
}
