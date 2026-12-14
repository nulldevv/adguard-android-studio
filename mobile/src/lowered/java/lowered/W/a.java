package lowered.W;

/** W.a */
public final class a {
    /** Ljava/util/Set; */
    public Object e;
    /** Ljava/util/Set; */
    public Object i;
    /** Ljava/util/Set; */
    public Object j;
    /** Ljava/util/Set; */
    public Object k;
    /** Ljava/util/Set; */
    public Object l;
    /** Ljava/util/Set; */
    public Object m;
    /** Ljava/lang/Boolean; */
    public Object n;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** a(Lc4/a;)Ljava/lang/Object; */
    public static Object a(Object self, Object arg1) throws Throwable {
        arg1 = ((api.W.a) self).b(arg1);
        return arg1;
    }

    /** b(Lc4/a;)LW/a; */
    public static Object b(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "view";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = api.L.c.FilterRequestsTypes;
                    o0 = ((api.L.c) o0).getIdentifier();
                    o1 = api.W.a$b.e;
                    o0 = ((api.c4.a) arg1).m(o0, o1);
                    if (o0 == null) { block = 4; continue; }
                case 1:
                    o0 = api.f7.q.i0(o0);
                    if (o0 == null) { block = 4; continue; }
                case 2:
                    o0 = api.f7.q.d1(o0);
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    ((api.W.a) self).e = o0;
                case 4:
                    o0 = api.L.c.FilterRequestsOrigins;
                    o0 = ((api.L.c) o0).getIdentifier();
                    o1 = api.W.a$c.e;
                    o0 = ((api.c4.a) arg1).m(o0, o1);
                    if (o0 == null) { block = 8; continue; }
                case 5:
                    o0 = api.f7.q.i0(o0);
                    if (o0 == null) { block = 8; continue; }
                case 6:
                    o0 = api.f7.q.d1(o0);
                    if (o0 == null) { block = 8; continue; }
                case 7:
                    ((api.W.a) self).i = o0;
                case 8:
                    o0 = api.L.c.FilterEventTypes;
                    o0 = ((api.L.c) o0).getIdentifier();
                    o1 = api.W.a$d.e;
                    o0 = ((api.c4.a) arg1).m(o0, o1);
                    if (o0 == null) { block = 12; continue; }
                case 9:
                    o0 = api.f7.q.i0(o0);
                    if (o0 == null) { block = 12; continue; }
                case 10:
                    o0 = api.f7.q.d1(o0);
                    if (o0 == null) { block = 12; continue; }
                case 11:
                    ((api.W.a) self).j = o0;
                case 12:
                    o0 = api.L.c.FilterResourceTypes;
                    o0 = ((api.L.c) o0).getIdentifier();
                    o1 = api.W.a$e.e;
                    o0 = ((api.c4.a) arg1).m(o0, o1);
                    if (o0 == null) { block = 16; continue; }
                case 13:
                    o0 = api.f7.q.i0(o0);
                    if (o0 == null) { block = 16; continue; }
                case 14:
                    o0 = api.f7.q.d1(o0);
                    if (o0 == null) { block = 16; continue; }
                case 15:
                    ((api.W.a) self).k = o0;
                case 16:
                    o0 = api.L.c.FilterApps;
                    o0 = ((api.L.c) o0).getIdentifier();
                    o1 = api.W.a$f.e;
                    o0 = ((api.c4.a) arg1).m(o0, o1);
                    if (o0 == null) { block = 20; continue; }
                case 17:
                    o0 = api.f7.q.i0(o0);
                    if (o0 == null) { block = 20; continue; }
                case 18:
                    o0 = api.f7.q.d1(o0);
                    if (o0 == null) { block = 20; continue; }
                case 19:
                    ((api.W.a) self).l = o0;
                case 20:
                    o0 = api.L.c.FilterCompanies;
                    o0 = ((api.L.c) o0).getIdentifier();
                    o1 = api.W.a$a.e;
                    o0 = ((api.c4.a) arg1).m(o0, o1);
                    if (o0 == null) { block = 24; continue; }
                case 21:
                    o0 = api.f7.q.i0(o0);
                    if (o0 == null) { block = 24; continue; }
                case 22:
                    o0 = api.f7.q.d1(o0);
                    if (o0 == null) { block = 24; continue; }
                case 23:
                    ((api.W.a) self).m = o0;
                case 24:
                    o0 = api.L.c.ShowUniqueUrlsOnly;
                    o0 = ((api.L.c) o0).getIdentifier();
                    arg1 = ((api.c4.a) arg1).g(o0);
                    if (arg1 == null) { block = 26; continue; }
                case 25:
                    ((api.W.a) self).n = arg1;
                case 26:
                    return self;
            }
        }
    }

    /** c()Ljava/util/Set; */
    public static Object c(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.W.a) self).l;
        return o0;
    }

    /** d()Ljava/util/Set; */
    public static Object d(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.W.a) self).m;
        return o0;
    }

    /** e()Ljava/util/Set; */
    public static Object e(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.W.a) self).j;
        return o0;
    }

    /** f()Ljava/util/Set; */
    public static Object f(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.W.a) self).i;
        return o0;
    }

    /** g()Ljava/util/Set; */
    public static Object g(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.W.a) self).e;
        return o0;
    }

    /** h()Ljava/util/Set; */
    public static Object h(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.W.a) self).k;
        return o0;
    }

    /** i()Ljava/lang/Boolean; */
    public static Object i(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.W.a) self).n;
        return o0;
    }

    /** j(Ljava/util/Set;)V */
    public static void j(Object self, Object arg1) throws Throwable {
        ((api.W.a) self).l = arg1;
        return;
    }

    /** k(Ljava/util/Set;)V */
    public static void k(Object self, Object arg1) throws Throwable {
        ((api.W.a) self).m = arg1;
        return;
    }

    /** l(Ljava/util/Set;)V */
    public static void l(Object self, Object arg1) throws Throwable {
        ((api.W.a) self).j = arg1;
        return;
    }

    /** m(Ljava/util/Set;)V */
    public static void m(Object self, Object arg1) throws Throwable {
        ((api.W.a) self).i = arg1;
        return;
    }

    /** n(Ljava/util/Set;)V */
    public static void n(Object self, Object arg1) throws Throwable {
        ((api.W.a) self).e = arg1;
        return;
    }

    /** o(Ljava/util/Set;)V */
    public static void o(Object self, Object arg1) throws Throwable {
        ((api.W.a) self).k = arg1;
        return;
    }

    /** p(Ljava/lang/Boolean;)V */
    public static void p(Object self, Object arg1) throws Throwable {
        ((api.W.a) self).n = arg1;
        return;
    }

    /** serialize(Lc4/b;)V */
    public static void serialize(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "view";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = ((api.W.a) self).e;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o1 = api.L.c.FilterRequestsTypes;
                    o1 = ((api.L.c) o1).getIdentifier();
                    o0 = api.f7.q.Z0(o0);
                    o2 = api.W.a$g.e;
                    ((api.c4.b) arg1).h(o1, o0, o2);
                case 2:
                    o0 = ((api.W.a) self).i;
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    o1 = api.L.c.FilterRequestsOrigins;
                    o1 = ((api.L.c) o1).getIdentifier();
                    o0 = api.f7.q.Z0(o0);
                    o2 = api.W.a$h.e;
                    ((api.c4.b) arg1).h(o1, o0, o2);
                case 4:
                    o0 = ((api.W.a) self).j;
                    if (o0 == null) { block = 6; continue; }
                case 5:
                    o1 = api.L.c.FilterEventTypes;
                    o1 = ((api.L.c) o1).getIdentifier();
                    o0 = api.f7.q.Z0(o0);
                    o2 = api.W.a$i.e;
                    ((api.c4.b) arg1).h(o1, o0, o2);
                case 6:
                    o0 = ((api.W.a) self).k;
                    if (o0 == null) { block = 8; continue; }
                case 7:
                    o1 = api.L.c.FilterResourceTypes;
                    o1 = ((api.L.c) o1).getIdentifier();
                    o0 = api.f7.q.Z0(o0);
                    o2 = api.W.a$j.e;
                    ((api.c4.b) arg1).h(o1, o0, o2);
                case 8:
                    o0 = ((api.W.a) self).l;
                    if (o0 == null) { block = 10; continue; }
                case 9:
                    o1 = api.L.c.FilterApps;
                    o1 = ((api.L.c) o1).getIdentifier();
                    o0 = api.f7.q.Z0(o0);
                    o2 = api.W.a$k.e;
                    ((api.c4.b) arg1).h(o1, o0, o2);
                case 10:
                    o0 = ((api.W.a) self).m;
                    if (o0 == null) { block = 12; continue; }
                case 11:
                    o1 = api.L.c.FilterCompanies;
                    o1 = ((api.L.c) o1).getIdentifier();
                    o0 = api.f7.q.Z0(o0);
                    o2 = api.W.a$l.e;
                    ((api.c4.b) arg1).h(o1, o0, o2);
                case 12:
                    o0 = api.L.c.ShowUniqueUrlsOnly;
                    o0 = ((api.L.c) o0).getIdentifier();
                    o1 = ((api.W.a) self).n;
                    ((api.c4.b) arg1).o(o0, o1);
                    return;
            }
        }
    }
}
