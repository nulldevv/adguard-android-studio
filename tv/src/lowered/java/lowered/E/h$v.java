package lowered.E;

/** E.h$v */
public final class h$v {
    /** LE/h; */
    public Object e;

    /** <init>(LE/h;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.E.h$v) self).e = arg1;
        iA1 = 1;
        ((api.kotlin.jvm.internal.r) self).$init(iA1);
        return;
    }

    /** a(Lf3/b;)V */
    public static void a(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "view";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    o0 = ((api.E.h$v) self).e;
                    o0 = bridge.Runtime.cast(o0, api.E.h$r.class);
                    o0 = ((api.E.h$r) o0).g();
                    o1 = "packageName";
                    ((api.f3.b) arg1).b(o1, o0);
                    o0 = ((api.E.h$v) self).e;
                    o0 = bridge.Runtime.cast(o0, api.E.h$r.class);
                    o0 = ((api.E.h$r) o0).f();
                    o1 = "htmlElementName";
                    ((api.f3.b) arg1).b(o1, o0);
                    o0 = ((api.E.h$v) self).e;
                    o0 = bridge.Runtime.cast(o0, api.E.h$r.class);
                    o0 = ((api.E.h$r) o0).e();
                    o1 = "htmlElement";
                    ((api.f3.b) arg1).b(o1, o0);
                    o0 = api.E.h.e;
                    o1 = ((api.E.h$v) self).e;
                    o1 = bridge.Runtime.cast(o1, api.E.h$r.class);
                    o1 = ((api.E.h$r) o1).a();
                    o2 = "appliedRule";
                    api.E.h$i.i(o0, arg1, o2, o1);
                    o0 = ((api.E.h$v) self).e;
                    o0 = bridge.Runtime.cast(o0, api.E.h$r.class);
                    o0 = ((api.E.h$r) o0).b();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o1 = "blockedUrl";
                    ((api.f3.b) arg1).b(o1, o0);
                case 2:
                    o0 = ((api.E.h$v) self).e;
                    o0 = bridge.Runtime.cast(o0, api.E.h$r.class);
                    o0 = ((api.E.h$r) o0).i();
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    o1 = "requestUrl";
                    ((api.f3.b) arg1).b(o1, o0);
                case 4:
                    o0 = ((api.E.h$v) self).e;
                    o0 = bridge.Runtime.cast(o0, api.E.h$r.class);
                    o0 = ((api.E.h$r) o0).h();
                    if (o0 == null) { block = 6; continue; }
                case 5:
                    o1 = "referrerUrl";
                    ((api.f3.b) arg1).b(o1, o0);
                case 6:
                    o0 = ((api.E.h$v) self).e;
                    o0 = bridge.Runtime.cast(o0, api.E.h$r.class);
                    o0 = ((api.E.h$r) o0).d();
                    if (o0 == null) { block = 8; continue; }
                case 7:
                    o1 = "domain";
                    ((api.f3.b) arg1).b(o1, o0);
                case 8:
                    o0 = ((api.E.h$v) self).e;
                    o0 = bridge.Runtime.cast(o0, api.E.h$r.class);
                    l0 = ((api.E.h$r) o0).c();
                    o0 = api.java.lang.Long.valueOf(l0);
                    o1 = "creationTime";
                    ((api.f3.b) arg1).c(o1, o0);
                    o0 = ((api.E.h$v) self).e;
                    o0 = bridge.Runtime.cast(o0, api.E.h$r.class);
                    o0 = ((api.E.h$r) o0).j();
                    if (o0 != null) { block = 10; continue; }
                case 9:
                    block = 11; continue;
                case 10:
                    o0 = api.n6.q.Z0(o0);
                    o1 = api.E.h$v$a.e;
                    o2 = "resourceTypes";
                    ((api.f3.b) arg1).e(o2, o0, o1);
                case 11:
                    return;
            }
        }
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.f3.b.class);
        ((api.E.h$v) self).a(arg1);
        arg1 = api.m6.E.a;
        return arg1;
    }
}
