package lowered.q3;

/** q3.i */
public final class i {
    /** Lq3/i$a; */
    public static Object i;
    /** LF2/n; */
    public static Object j;
    /** Lp2/e; */
    public Object a;
    /** Lp3/a; */
    public Object b;
    /** Lq3/j; */
    public Object c;
    /** Lq3/m; */
    public Object d;
    /** Lq3/f; */
    public Object e;
    /** Lq3/e; */
    public Object f;
    /** Lp2/K; */
    public Object g;
    /** Lq3/k; */
    public volatile Object h;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.q3.i$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.q3.i$a) o0).$init(o1);
        api.q3.i.i = o0;
        o0 = api.F2.q.a;
        o1 = api.q3.i.class;
        o1 = api.kotlin.jvm.internal.G.b(o1);
        o0 = ((api.F2.q) o0).b(o1);
        api.q3.i.j = o0;
        return;
    }

    /** <init>(Lp2/e;Lp3/a;Lq3/j;Lq3/m;Lq3/f;Lq3/e;Lp2/K;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6, Object arg7) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.q3.i) self).a = arg1;
        ((api.q3.i) self).b = arg2;
        ((api.q3.i) self).c = arg3;
        ((api.q3.i) self).d = arg4;
        ((api.q3.i) self).e = arg5;
        ((api.q3.i) self).f = arg6;
        ((api.q3.i) self).g = arg7;
        return;
    }

    /** <init>(Lp2/e;Lp3/a;Lq3/j;Lq3/m;Lq3/f;Lq3/e;Lp2/M;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6, Object arg7) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null;
        o0 = arg7;
        o1 = "bus";
        o3 = arg1;
        api.kotlin.jvm.internal.p.f(arg1, o1);
        o1 = "ipcLocker";
        o4 = arg2;
        api.kotlin.jvm.internal.p.f(arg2, o1);
        o1 = "migrationRequisite";
        o5 = arg3;
        api.kotlin.jvm.internal.p.f(arg3, o1);
        o1 = "timeline";
        o6 = arg4;
        api.kotlin.jvm.internal.p.f(arg4, o1);
        o1 = "hansel";
        o7 = arg5;
        api.kotlin.jvm.internal.p.f(arg5, o1);
        o1 = "cleanSlateExecutor";
        o8 = arg6;
        api.kotlin.jvm.internal.p.f(o8, o1);
        o1 = "threading";
        api.kotlin.jvm.internal.p.f(o0, o1);
        o1 = "migration-manager";
        o9 = ((api.p2.M) o0).b(o1);
        o2 = self;
        ((api.q3.i) o2).$init$2(o3, o4, o5, o6, o7, o8, o9);
        return;
    }

    /** c(Lq3/i;)Lp3/a; */
    public static Object c(Object arg1) throws Throwable {
        arg1 = ((api.q3.i) arg1).b;
        return arg1;
    }

    /** d()LF2/n; */
    public static Object d() throws Throwable {
        Object o0 = null;
        o0 = api.q3.i.j;
        return o0;
    }

    /** e(Lq3/i;)Lq3/j; */
    public static Object e(Object arg1) throws Throwable {
        arg1 = ((api.q3.i) arg1).c;
        return arg1;
    }

    /** f(Lq3/i;)Lq3/k; */
    public static Object f(Object arg1) throws Throwable {
        arg1 = ((api.q3.i) arg1).h;
        return arg1;
    }

    /** g(Lq3/i;)Lq3/m; */
    public static Object g(Object arg1) throws Throwable {
        arg1 = ((api.q3.i) arg1).d;
        return arg1;
    }

    /** h(Lq3/i;)Lq3/k$a; */
    public static Object h(Object arg1) throws Throwable {
        arg1 = ((api.q3.i) arg1).m();
        return arg1;
    }

    /** i(Lq3/i;Lq3/k;)V */
    public static void i(Object arg1, Object arg2) throws Throwable {
        ((api.q3.i) arg1).r(arg2);
        return;
    }

    /** a()Lq3/k$a; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.q3.i) self).g;
        o1 = api.q3.i$e.$allocate();
        ((api.q3.i$e) o1).$init(self);
        o0 = api.p2.E.a(o0, o1);
        o0 = bridge.Runtime.cast(o0, api.q3.k$a.class);
        return o0;
    }

    /** b()Lq3/k; */
    public static Object b(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.q3.i) self).h;
                    if (o0 != null) { block = 6; continue; }
                case 1:
                    o0 = ((api.q3.i) self).n();
                    i1 = (o0 instanceof api.q3.i$b$b ? 1 : 0);
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o0 = bridge.Runtime.cast(o0, api.q3.i$b$b.class);
                    o0 = ((api.q3.i$b$b) o0).a();
                    block = 6; continue;
                case 3:
                    i0 = (o0 instanceof api.q3.i$b$a ? 1 : 0);
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    o0 = api.q3.k$a$e.b;
                    block = 6; continue;
                case 5:
                    o0 = api.q3.k$c.b;
                case 6:
                    return o0;
            }
        }
    }

    /** j()V */
    public static void j(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.q3.i.j;
        o1 = "Request \'activate the Clean Slate protocol\' received";
        ((api.F2.n) o0).info(o1);
        o1 = ((api.q3.i) self).f;
        ((api.q3.e) o1).a();
        o1 = "The Clean Slate protocol has been completed";
        ((api.F2.n) o0).info(o1);
        return;
    }

    /** k(Ljava/util/List;)Ljava/util/List; */
    public static Object k(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null, o6 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.q3.i.j;
                    i1 = ((api.java.util.List) arg1).size();
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "The difference in Timeline between the point here we are and the point we should be is ";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append(i1);
                    o1 = ".";
                    ((api.java.lang.StringBuilder) o2).append(o1);
                    o1 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.F2.n) o0).info(o1);
                    o1 = "Let\'s apply adaptations for all Timeline points";
                    ((api.F2.n) o0).info(o1);
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    o1 = ((api.java.lang.Iterable) arg1).iterator();
                    i2 = 0;
                    o2 = null;
                case 1:
                    i3 = ((api.java.util.Iterator) o1).hasNext();
                    if (i3 == 0) { block = 16; continue; }
                case 2:
                    o3 = ((api.java.util.Iterator) o1).next();
                    i4 = i2 + 1;
                    if (i2 >= 0) { block = 4; continue; }
                case 3:
                    api.n6.q.w();
                case 4:
                    o3 = bridge.Runtime.cast(o3, api.m6.n.class);
                    o5 = ((api.m6.n) o3).a();
                    o5 = bridge.Runtime.cast(o5, api.q3.n.class);
                    o3 = ((api.m6.n) o3).b();
                    o3 = bridge.Runtime.cast(o3, api.q3.a.class);
                    o6 = api.q3.k$b$a.$allocate();
                    i7 = ((api.java.util.List) arg1).size();
                    ((api.q3.k$b$a) o6).$init(o5, i2, i7);
                    ((api.q3.i) self).r(o6);
                    ((api.q3.i) self).q(o5);
                    if (o3 == null) { block = 6; continue; }
                case 5:
                    o2 = ((api.q3.a) o3).b();
                    block = 7; continue;
                case 6:
                    i2 = 0;
                    o2 = null;
                case 7:
                    ((api.java.util.ArrayList) o0).add(o2);
                    i3 = (o2 instanceof api.q3.b$a ? 1 : 0);
                    o6 = "#";
                    if (i3 == 0) { block = 9; continue; }
                case 8:
                    i2 = ((api.q3.n) o5).b();
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    ((api.java.lang.StringBuilder) o3).append(o6);
                    ((api.java.lang.StringBuilder) o3).append(i2);
                    o2 = ((api.java.lang.StringBuilder) o3).$toString();
                    o3 = "Adaptation applied successfully";
                    o6 = "All Okay";
                    ((api.q3.i) self).o(o5, o6, o2, o3);
                    block = 15; continue;
                case 9:
                    i3 = (o2 instanceof api.q3.b$c ? 1 : 0);
                    if (i3 == 0) { block = 11; continue; }
                case 10:
                    i2 = ((api.q3.n) o5).b();
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    ((api.java.lang.StringBuilder) o3).append(o6);
                    ((api.java.lang.StringBuilder) o3).append(i2);
                    o2 = ((api.java.lang.StringBuilder) o3).$toString();
                    o3 = "Something was wrong, but we can continue";
                    o6 = "Applied with some problems";
                    ((api.q3.i) self).o(o5, o6, o2, o3);
                    block = 15; continue;
                case 11:
                    i3 = (o2 instanceof api.q3.b$b ? 1 : 0);
                    if (i3 == 0) { block = 13; continue; }
                case 12:
                    arg1 = "unknown";
                    o1 = "\'Clean State\' protocol should be activated";
                    o2 = "Has not been applied";
                    ((api.q3.i) self).o(o5, o2, arg1, o1);
                    ((api.q3.i) self).j();
                    return o0;
                case 13:
                    if (o2 != null) { block = 15; continue; }
                case 14:
                    i2 = ((api.q3.n) o5).b();
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    ((api.java.lang.StringBuilder) o3).append(o6);
                    ((api.java.lang.StringBuilder) o3).append(i2);
                    o2 = ((api.java.lang.StringBuilder) o3).$toString();
                    o3 = "No adaptation, but we can continue";
                    o6 = "No adaptation specified for this point";
                    ((api.q3.i) self).o(o5, o6, o2, o3);
                case 15:
                    i2 = i4;
                    block = 1; continue;
                case 16:
                    arg1 = api.q3.i.j;
                    o1 = "Adaptations have been finished, Timeline is normalized";
                    ((api.F2.n) arg1).info(o1);
                    return o0;
            }
        }
    }

    /** l(Ljava/lang/String;I)Ljava/lang/String; */
    public static Object l(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        o0 = api.kotlin.jvm.internal.F.$allocate();
        ((api.kotlin.jvm.internal.F) o0).$init();
        o1 = "";
        ((api.kotlin.jvm.internal.F) o0).e = o1;
        o1 = "Name";
        o2 = "Value";
        o1 = new api.java.lang.String[] {(api.java.lang.String) o1, (api.java.lang.String) o2};
        o1 = api.n6.q.p(o1);
        o2 = api.q3.i$c.$allocate();
        ((api.q3.i$c) o2).$init(o0);
        o3 = api.q3.i$d.$allocate();
        ((api.q3.i$d) o3).$init(arg1, arg2, self);
        api.X2.f.a(o1, o2, o3);
        arg1 = ((api.kotlin.jvm.internal.F) o0).e;
        arg1 = bridge.Runtime.cast(arg1, api.java.lang.String.class);
        return arg1;
    }

    /** m()Lq3/k$a; */
    public static Object m(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.q3.i) self).n();
                    i1 = (o0 instanceof api.q3.i$b$b ? 1 : 0);
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    o1 = api.q3.i.j;
                    o0 = bridge.Runtime.cast(o0, api.q3.i$b$b.class);
                    o2 = ((api.q3.i$b$b) o0).a();
                    o2 = ((api.q3.k) o2).a();
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    o4 = "No migration to run: ";
                    ((api.java.lang.StringBuilder) o3).append(o4);
                    ((api.java.lang.StringBuilder) o3).append(o2);
                    o2 = ((api.java.lang.StringBuilder) o3).$toString();
                    ((api.F2.n) o1).info(o2);
                    o0 = ((api.q3.i$b$b) o0).a();
                    block = 15; continue;
                case 2:
                    i1 = (o0 instanceof api.q3.i$b$a ? 1 : 0);
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    o1 = api.q3.i.j;
                    o2 = "The point on Timeline not found, maybe application has been started just now, migration is not required";
                    ((api.F2.n) o1).info(o2);
                    o0 = bridge.Runtime.cast(o0, api.q3.i$b$a.class);
                    o0 = ((api.q3.i$b$a) o0).a();
                    ((api.q3.i) self).s(o0);
                    o0 = api.q3.k$a$e.b;
                    block = 15; continue;
                case 4:
                    i1 = (o0 instanceof api.q3.i$b$d ? 1 : 0);
                    if (i1 == 0) { block = 6; continue; }
                case 5:
                    o1 = api.q3.i.j;
                    o0 = bridge.Runtime.cast(o0, api.q3.i$b$d.class);
                    i2 = ((api.q3.i$b$d) o0).a();
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    o4 = "\n                The point #";
                    ((api.java.lang.StringBuilder) o3).append(o4);
                    ((api.java.lang.StringBuilder) o3).append(i2);
                    o2 = " the data claims to be at is not on this Timeline.\n\n                The migration of the app from unregistered point is too dangerous for entire application, the \'Clean Slate\' protocol should be activated.\n                ";
                    ((api.java.lang.StringBuilder) o3).append(o2);
                    o2 = ((api.java.lang.StringBuilder) o3).$toString();
                    o2 = api.V7.o.g(o2);
                    ((api.F2.n) o1).info(o2);
                    ((api.q3.i) self).j();
                    o0 = ((api.q3.i$b$d) o0).b();
                    ((api.q3.i) self).s(o0);
                    o0 = api.q3.k$a$e.b;
                    block = 15; continue;
                case 6:
                    i1 = (o0 instanceof api.q3.i$b$c ? 1 : 0);
                    if (i1 == 0) { block = 16; continue; }
                case 7:
                    o0 = bridge.Runtime.cast(o0, api.q3.i$b$c.class);
                    i1 = ((api.q3.i$b$c) o0).a();
                    o2 = ((api.q3.i$b$c) o0).c();
                    ((api.q3.i) self).p(i1, o2);
                    o1 = ((api.q3.i$b$c) o0).b();
                    o1 = ((api.q3.i) self).k(o1);
                    o2 = ((api.q3.i$b$c) o0).c();
                    ((api.q3.i) self).s(o2);
                    i2 = (o1 instanceof api.java.util.Collection ? 1 : 0);
                    if (i2 == 0) { block = 10; continue; }
                case 8:
                    i2 = ((api.java.util.Collection) o1).isEmpty();
                    if (i2 == 0) { block = 10; continue; }
                case 9:
                    block = 14; continue;
                case 10:
                    o1 = ((api.java.lang.Iterable) o1).iterator();
                case 11:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 14; continue; }
                case 12:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o2 = bridge.Runtime.cast(o2, api.q3.b.class);
                    i2 = (o2 instanceof api.q3.b$b ? 1 : 0);
                    if (i2 == 0) { block = 11; continue; }
                case 13:
                    o0 = api.q3.k$a$a.b;
                    block = 15; continue;
                case 14:
                    o1 = api.q3.k$a$c.$allocate();
                    o0 = ((api.q3.i$b$c) o0).c();
                    ((api.q3.k$a$c) o1).$init(o0);
                    o0 = o1;
                case 15:
                    return o0;
                case 16:
                    o0 = api.m6.l.$allocate();
                    ((api.m6.l) o0).$init();
                    throw (Throwable) o0;
            }
        }
    }

    /** n()Lq3/i$b; */
    public static Object n(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.q3.i) self).d;
                    o0 = ((api.q3.m) o0).a();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.q3.i$b$b.$allocate();
                    o1 = api.q3.k$a$b.b;
                    ((api.q3.i$b$b) o0).$init(o1);
                    return o0;
                case 2:
                    o1 = ((api.q3.i) self).e;
                    o1 = ((api.q3.f) o1).a();
                    if (o1 == null) { block = 8; continue; }
                case 3:
                    i1 = ((api.java.lang.Integer) o1).intValue();
                    o2 = ((api.q3.i) self).d;
                    o2 = ((api.q3.m) o2).b(i1);
                    if (o2 != null) { block = 5; continue; }
                case 4:
                    o2 = api.q3.i$b$d.$allocate();
                    ((api.q3.i$b$d) o2).$init(o0, i1);
                    return o2;
                case 5:
                    i3 = ((api.java.util.List) o2).isEmpty();
                    if (i3 == 0) { block = 7; continue; }
                case 6:
                    o0 = api.q3.i$b$b.$allocate();
                    o1 = api.q3.k$a$d.b;
                    ((api.q3.i$b$b) o0).$init(o1);
                    return o0;
                case 7:
                    o3 = api.q3.i$b$c.$allocate();
                    ((api.q3.i$b$c) o3).$init(o2, o0, i1);
                    return o3;
                case 8:
                    o1 = api.q3.i$b$a.$allocate();
                    ((api.q3.i$b$a) o1).$init(o0);
                    return o1;
            }
        }
    }

    /** o(Lq3/n;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V */
    public static void o(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        i0 = ((api.q3.n) arg1).b();
        arg1 = ((api.q3.n) arg1).a();
        o1 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o1).$init();
        o2 = "#";
        ((api.java.lang.StringBuilder) o1).append(o2);
        ((api.java.lang.StringBuilder) o1).append(i0);
        o0 = " ";
        ((api.java.lang.StringBuilder) o1).append(o0);
        ((api.java.lang.StringBuilder) o1).append(arg1);
        arg1 = ((api.java.lang.StringBuilder) o1).$toString();
        o0 = "Point";
        arg1 = new api.java.lang.String[] {(api.java.lang.String) o0, (api.java.lang.String) arg1};
        arg1 = api.n6.q.p(arg1);
        o0 = api.q3.i$f.$allocate();
        o1 = api.q3.i.j;
        ((api.q3.i$f) o0).$init(o1);
        o1 = api.q3.i$g.$allocate();
        ((api.q3.i$g) o1).$init(arg2, arg3, arg4);
        api.X2.f.a(arg1, o0, o1);
        return;
    }

    /** p(ILq3/n;)V */
    public static void p(Object self, int arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, oA1 = null;
        int i2 = 0, iA2 = 0;
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        o1 = "Migration is needed.";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = "append(...)";
        api.kotlin.jvm.internal.p.e(o0, o1);
        i2 = 10;
        ((api.java.lang.StringBuilder) o0).append$2(i2);
        api.kotlin.jvm.internal.p.e(o0, o1);
        o3 = "The Timeline point here we are";
        oA1 = ((api.q3.i) self).l(o3, arg1);
        ((api.java.lang.StringBuilder) o0).append(oA1);
        api.kotlin.jvm.internal.p.e(o0, o1);
        ((api.java.lang.StringBuilder) o0).append$2(i2);
        api.kotlin.jvm.internal.p.e(o0, o1);
        ((api.java.lang.StringBuilder) o0).append$2(i2);
        api.kotlin.jvm.internal.p.e(o0, o1);
        oA1 = "The newest Timeline point we should be";
        iA2 = ((api.q3.n) arg2).b();
        oA1 = ((api.q3.i) self).l(oA1, iA2);
        ((api.java.lang.StringBuilder) o0).append(oA1);
        api.kotlin.jvm.internal.p.e(o0, o1);
        ((api.java.lang.StringBuilder) o0).append$2(i2);
        api.kotlin.jvm.internal.p.e(o0, o1);
        oA1 = api.q3.i.j;
        arg2 = ((api.java.lang.StringBuilder) o0).$toString();
        o0 = "toString(...)";
        api.kotlin.jvm.internal.p.e(arg2, o0);
        ((api.F2.n) oA1).info(arg2);
        return;
    }

    /** q(Lq3/n;)V */
    public static void q(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = "Name";
        o1 = "Value";
        o0 = new api.java.lang.String[] {(api.java.lang.String) o0, (api.java.lang.String) o1};
        o0 = api.n6.q.p(o0);
        o1 = api.q3.i$h.$allocate();
        o2 = api.q3.i.j;
        ((api.q3.i$h) o1).$init(o2);
        o2 = api.q3.i$i.$allocate();
        ((api.q3.i$i) o2).$init(arg1);
        api.X2.f.a(o0, o1, o2);
        return;
    }

    /** r(Lq3/k;)V */
    public static void r(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        ((api.q3.i) self).h = arg1;
        o0 = api.q3.i.j;
        o1 = ((api.q3.k) arg1).a();
        o2 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o2).$init();
        o3 = "Migration state: ";
        ((api.java.lang.StringBuilder) o2).append(o3);
        ((api.java.lang.StringBuilder) o2).append(o1);
        o1 = ((api.java.lang.StringBuilder) o2).$toString();
        ((api.F2.n) o0).info(o1);
        o0 = ((api.q3.i) self).a;
        o1 = api.q3.k.class;
        o1 = api.kotlin.jvm.internal.G.b(o1);
        ((api.p2.e) o0).b(o1, arg1);
        return;
    }

    /** s(Lq3/n;)V */
    public static void s(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, iA1 = 0;
        o0 = api.q3.i.j;
        i1 = ((api.q3.n) arg1).b();
        o2 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o2).$init();
        o3 = "The data has reached the point #";
        ((api.java.lang.StringBuilder) o2).append(o3);
        ((api.java.lang.StringBuilder) o2).append(i1);
        o1 = ", let\'s save it as a bread crumb";
        ((api.java.lang.StringBuilder) o2).append(o1);
        o1 = ((api.java.lang.StringBuilder) o2).$toString();
        ((api.F2.n) o0).info(o1);
        o0 = ((api.q3.i) self).e;
        iA1 = ((api.q3.n) arg1).b();
        ((api.q3.f) o0).b(iA1);
        return;
    }
}
