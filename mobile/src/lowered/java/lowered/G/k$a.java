package lowered.G;

/** G.k$a */
public final class k$a {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** <init>(Lkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        ((api.G.k$a) self).$init();
        return;
    }

    /** a(LG/h;)LG/e; */
    public static Object a(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "event";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    i0 = (arg1 instanceof api.G.h$k ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = api.G.e.DNS;
                    block = 24; continue;
                case 2:
                    i0 = (arg1 instanceof api.G.h$o ? 1 : 0);
                    if (i0 == 0) { block = 10; continue; }
                case 3:
                    arg1 = bridge.Runtime.cast(arg1, api.G.h$o.class);
                    arg1 = ((api.G.h$o) arg1).b();
                    arg1 = ((api.G.p) arg1).z();
                    o0 = api.G.k$a$a.a;
                    iA1 = ((api.java.lang.Enum) arg1).ordinal();
                    iA1 = ((int[]) o0)[iA1];
                    i0 = 1;
                    if (iA1 == i0) { block = 9; continue; }
                case 4:
                    i0 = 2;
                    if (iA1 == i0) { block = 8; continue; }
                case 5:
                    i0 = 3;
                    if (iA1 != i0) { block = 7; continue; }
                case 6:
                    arg1 = api.G.e.Connection;
                    block = 24; continue;
                case 7:
                    arg1 = api.e7.l.$allocate();
                    ((api.e7.l) arg1).$init();
                    throw (Throwable) arg1;
                case 8:
                    arg1 = api.G.e.HttpsTunnel;
                    block = 24; continue;
                case 9:
                    arg1 = api.G.e.WebRequest;
                    block = 24; continue;
                case 10:
                    i0 = (arg1 instanceof api.G.h$d ? 1 : 0);
                    if (i0 == 0) { block = 12; continue; }
                case 11:
                    arg1 = api.G.e.WebRequest;
                    block = 24; continue;
                case 12:
                    i0 = (arg1 instanceof api.G.h$s ? 1 : 0);
                    if (i0 == 0) { block = 14; continue; }
                case 13:
                    arg1 = api.G.e.WebRequest;
                    block = 24; continue;
                case 14:
                    i0 = (arg1 instanceof api.G.h$f ? 1 : 0);
                    if (i0 == 0) { block = 16; continue; }
                case 15:
                    arg1 = api.G.e.Connection;
                    block = 24; continue;
                case 16:
                    i0 = (arg1 instanceof api.G.h$c ? 1 : 0);
                    if (i0 == 0) { block = 18; continue; }
                case 17:
                    arg1 = api.G.e.Firewall;
                    block = 24; continue;
                case 18:
                    i0 = (arg1 instanceof api.G.h$h ? 1 : 0);
                    if (i0 == 0) { block = 20; continue; }
                case 19:
                    arg1 = api.G.e.Connection;
                    block = 24; continue;
                case 20:
                    i0 = (arg1 instanceof api.G.h$r ? 1 : 0);
                    if (i0 == 0) { block = 22; continue; }
                case 21:
                    arg1 = api.G.e.RemovedHtmlElement;
                    block = 24; continue;
                case 22:
                    iA1 = (arg1 instanceof api.G.h$n ? 1 : 0);
                    if (iA1 == 0) { block = 25; continue; }
                case 23:
                    arg1 = api.G.e.CookieModified;
                case 24:
                    return arg1;
                case 25:
                    arg1 = api.e7.l.$allocate();
                    ((api.e7.l) arg1).$init();
                    throw (Throwable) arg1;
            }
        }
    }

    /** b(LG/h;)Ljava/lang/String; */
    public static Object b(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "event";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    i0 = (arg1 instanceof api.G.h$c ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.G.h$c.class);
                    arg1 = ((api.G.h$c) arg1).f();
                    block = 18; continue;
                case 2:
                    i0 = (arg1 instanceof api.G.h$d ? 1 : 0);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    arg1 = bridge.Runtime.cast(arg1, api.G.h$d.class);
                    arg1 = ((api.G.h$d) arg1).f();
                    block = 18; continue;
                case 4:
                    i0 = (arg1 instanceof api.G.h$f ? 1 : 0);
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    arg1 = bridge.Runtime.cast(arg1, api.G.h$f.class);
                    arg1 = ((api.G.h$f) arg1).e();
                    block = 18; continue;
                case 6:
                    i0 = (arg1 instanceof api.G.h$h ? 1 : 0);
                    if (i0 == 0) { block = 8; continue; }
                case 7:
                    arg1 = bridge.Runtime.cast(arg1, api.G.h$h.class);
                    arg1 = ((api.G.h$h) arg1).e();
                    block = 18; continue;
                case 8:
                    i0 = (arg1 instanceof api.G.h$s ? 1 : 0);
                    if (i0 == 0) { block = 10; continue; }
                case 9:
                    arg1 = bridge.Runtime.cast(arg1, api.G.h$s.class);
                    arg1 = ((api.G.h$s) arg1).f();
                    block = 18; continue;
                case 10:
                    i0 = (arg1 instanceof api.G.h$o ? 1 : 0);
                    if (i0 == 0) { block = 12; continue; }
                case 11:
                    arg1 = bridge.Runtime.cast(arg1, api.G.h$o.class);
                    arg1 = ((api.G.h$o) arg1).b();
                    arg1 = ((api.G.p) arg1).m();
                    block = 18; continue;
                case 12:
                    i0 = (arg1 instanceof api.G.h$r ? 1 : 0);
                    if (i0 == 0) { block = 14; continue; }
                case 13:
                    arg1 = bridge.Runtime.cast(arg1, api.G.h$r.class);
                    arg1 = ((api.G.h$r) arg1).g();
                    block = 18; continue;
                case 14:
                    i0 = (arg1 instanceof api.G.h$n ? 1 : 0);
                    if (i0 == 0) { block = 16; continue; }
                case 15:
                    arg1 = bridge.Runtime.cast(arg1, api.G.h$n.class);
                    arg1 = ((api.G.h$n) arg1).j();
                    block = 18; continue;
                case 16:
                    i0 = (arg1 instanceof api.G.h$k ? 1 : 0);
                    if (i0 == 0) { block = 19; continue; }
                case 17:
                    arg1 = bridge.Runtime.cast(arg1, api.G.h$k.class);
                    arg1 = ((api.G.h$k) arg1).b();
                    arg1 = ((api.G.a) arg1).e();
                case 18:
                    return arg1;
                case 19:
                    arg1 = api.e7.l.$allocate();
                    ((api.e7.l) arg1).$init();
                    throw (Throwable) arg1;
            }
        }
    }

    /** c(LG/h;)Ljava/lang/String; */
    public static Object c(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "event";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    i0 = (arg1 instanceof api.G.h$c ? 1 : 0);
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.G.h$c.class);
                    o0 = ((api.G.h$c) arg1).g();
                    if (o0 != null) { block = 27; continue; }
                case 2:
                    o0 = ((api.G.h$c) arg1).c();
                    block = 27; continue;
                case 3:
                    i0 = (arg1 instanceof api.G.h$d ? 1 : 0);
                    if (i0 == 0) { block = 6; continue; }
                case 4:
                    arg1 = bridge.Runtime.cast(arg1, api.G.h$d.class);
                    o0 = ((api.G.h$d) arg1).h();
                    if (o0 != null) { block = 27; continue; }
                case 5:
                    o0 = ((api.G.h$d) arg1).d();
                    block = 27; continue;
                case 6:
                    i0 = (arg1 instanceof api.G.h$f ? 1 : 0);
                    if (i0 == 0) { block = 9; continue; }
                case 7:
                    arg1 = bridge.Runtime.cast(arg1, api.G.h$f.class);
                    o0 = ((api.G.h$f) arg1).f();
                    if (o0 != null) { block = 27; continue; }
                case 8:
                    o0 = ((api.G.h$f) arg1).c();
                    block = 27; continue;
                case 9:
                    i0 = (arg1 instanceof api.G.h$h ? 1 : 0);
                    if (i0 == 0) { block = 12; continue; }
                case 10:
                    arg1 = bridge.Runtime.cast(arg1, api.G.h$h.class);
                    o0 = ((api.G.h$h) arg1).g();
                    if (o0 != null) { block = 27; continue; }
                case 11:
                    o0 = ((api.G.h$h) arg1).c();
                    block = 27; continue;
                case 12:
                    i0 = (arg1 instanceof api.G.h$s ? 1 : 0);
                    if (i0 == 0) { block = 15; continue; }
                case 13:
                    arg1 = bridge.Runtime.cast(arg1, api.G.h$s.class);
                    o0 = ((api.G.h$s) arg1).h();
                    if (o0 != null) { block = 27; continue; }
                case 14:
                    o0 = ((api.G.h$s) arg1).d();
                    block = 27; continue;
                case 15:
                    i0 = (arg1 instanceof api.G.h$o ? 1 : 0);
                    if (i0 == 0) { block = 18; continue; }
                case 16:
                    arg1 = bridge.Runtime.cast(arg1, api.G.h$o.class);
                    o0 = ((api.G.h$o) arg1).b();
                    o0 = ((api.G.p) o0).s();
                    if (o0 != null) { block = 27; continue; }
                case 17:
                    arg1 = ((api.G.h$o) arg1).b();
                    o0 = ((api.G.p) arg1).g();
                    block = 27; continue;
                case 18:
                    i0 = (arg1 instanceof api.G.h$r ? 1 : 0);
                    if (i0 == 0) { block = 21; continue; }
                case 19:
                    arg1 = bridge.Runtime.cast(arg1, api.G.h$r.class);
                    o0 = ((api.G.h$r) arg1).i();
                    if (o0 != null) { block = 27; continue; }
                case 20:
                    o0 = ((api.G.h$r) arg1).d();
                    block = 27; continue;
                case 21:
                    i0 = (arg1 instanceof api.G.h$n ? 1 : 0);
                    if (i0 == 0) { block = 24; continue; }
                case 22:
                    arg1 = bridge.Runtime.cast(arg1, api.G.h$n.class);
                    o0 = ((api.G.h$n) arg1).l();
                    if (o0 != null) { block = 27; continue; }
                case 23:
                    o0 = ((api.G.h$n) arg1).e();
                    block = 27; continue;
                case 24:
                    i0 = (arg1 instanceof api.G.h$k ? 1 : 0);
                    if (i0 == 0) { block = 28; continue; }
                case 25:
                    arg1 = bridge.Runtime.cast(arg1, api.G.h$k.class);
                    o0 = ((api.G.h$k) arg1).b();
                    o0 = ((api.G.a) o0).h();
                    if (o0 != null) { block = 27; continue; }
                case 26:
                    arg1 = ((api.G.h$k) arg1).b();
                    o0 = ((api.G.a) arg1).b();
                case 27:
                    return o0;
                case 28:
                    arg1 = api.e7.l.$allocate();
                    ((api.e7.l) arg1).$init();
                    throw (Throwable) arg1;
            }
        }
    }

    /** d(LG/h;)Ljava/util/Set; */
    public static Object d(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "event";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    i0 = (arg1 instanceof api.G.h$o ? 1 : 0);
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.G.h$o.class);
                    arg1 = ((api.G.h$o) arg1).b();
                    arg1 = ((api.G.p) arg1).t();
                    block = 3; continue;
                case 2:
                    arg1 = o1;
                case 3:
                    if (arg1 == null) { block = 8; continue; }
                case 4:
                    i0 = ((api.java.util.Collection) arg1).isEmpty();
                    i0 = i0 ^ 1;
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    o1 = arg1;
                case 6:
                    if (o1 == null) { block = 8; continue; }
                case 7:
                    block = 9; continue;
                case 8:
                    arg1 = api.d3.a.OTHER;
                    o1 = api.java.util.EnumSet.of(arg1);
                    arg1 = "of(...)";
                    api.kotlin.jvm.internal.p.f(o1, arg1);
                case 9:
                    return o1;
            }
        }
    }
}
