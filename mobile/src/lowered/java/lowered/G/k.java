package lowered.G;

/** G.k */
public final class k {
    /** LG/k$a; */
    public static Object f;
    /** Ljava/util/Set; */
    public Object a;
    /** Ljava/util/Set; */
    public Object b;
    /** Ljava/util/Set; */
    public Object c;
    /** Ljava/util/Set; */
    public Object d;
    /** Ljava/util/Set; */
    public Object e;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.G.k$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.G.k$a) o0).$init(o1);
        api.G.k.f = o0;
        return;
    }

    /** <init>(Ljava/util/Set;Ljava/util/Set;Ljava/util/Set;Ljava/util/Set;Ljava/util/Set;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        Object o0 = null;
        o0 = "requestTypes";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "requestOrigins";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        o0 = "eventTypes";
        api.kotlin.jvm.internal.p.g(arg3, o0);
        o0 = "resourceTypes";
        api.kotlin.jvm.internal.p.g(arg4, o0);
        o0 = "apps";
        api.kotlin.jvm.internal.p.g(arg5, o0);
        ((api.java.lang.Object) self).$init();
        ((api.G.k) self).a = arg1;
        ((api.G.k) self).b = arg2;
        ((api.G.k) self).c = arg3;
        ((api.G.k) self).d = arg4;
        ((api.G.k) self).e = arg5;
        return;
    }

    /** a(LG/h$o;LG/g;)Z */
    public static int a(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.G.h$o) arg1).b();
                    iA1 = ((api.G.p) arg1).x();
                    iA1 = ((api.G.k) self).c(iA1);
                    if (iA1 == 0) { block = 3; continue; }
                case 1:
                    arg1 = ((api.G.k) self).a;
                    iA1 = ((api.java.util.Set) arg1).contains(arg2);
                    if (iA1 == 0) { block = 3; continue; }
                case 2:
                    iA1 = 1;
                    block = 4; continue;
                case 3:
                    iA1 = 0;
                    arg1 = null;
                case 4:
                    return iA1;
            }
        }
    }

    /** b(LG/h;)Z */
    public static int b(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "event";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = api.G.k.f;
                    o1 = ((api.G.k$a) o0).a(arg1);
                    o2 = ((api.G.k) self).c;
                    i2 = ((api.java.util.Set) o2).isEmpty();
                    i3 = 0;
                    o3 = null;
                    if (i2 == 0) { block = 2; continue; }
                case 1:
                    return i3;
                case 2:
                    o2 = ((api.G.k) self).c;
                    i2 = ((api.java.util.Set) o2).contains(o1);
                    if (i2 != 0) { block = 4; continue; }
                case 3:
                    return i3;
                case 4:
                    o2 = api.G.e.WebRequest;
                    if (o1 != o2) { block = 15; continue; }
                case 5:
                    o1 = ((api.G.k) self).d;
                    i1 = ((api.java.util.Set) o1).isEmpty();
                    if (i1 == 0) { block = 7; continue; }
                case 6:
                    return i3;
                case 7:
                    o0 = ((api.G.k$a) o0).d(arg1);
                    i1 = (o0 instanceof api.java.util.Collection ? 1 : 0);
                    if (i1 == 0) { block = 10; continue; }
                case 8:
                    i1 = ((api.java.util.Collection) o0).isEmpty();
                    if (i1 == 0) { block = 10; continue; }
                case 9:
                    block = 14; continue;
                case 10:
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 11:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 14; continue; }
                case 12:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.d3.a.class);
                    o2 = ((api.G.k) self).d;
                    i1 = ((api.java.util.Set) o2).contains(o1);
                    if (i1 == 0) { block = 11; continue; }
                case 13:
                    block = 15; continue;
                case 14:
                    return i3;
                case 15:
                    o0 = ((api.G.k) self).e;
                    i0 = ((api.java.util.Collection) o0).isEmpty();
                    i0 = i0 ^ 1;
                    if (i0 == 0) { block = 18; continue; }
                case 16:
                    o0 = ((api.G.k) self).e;
                    o1 = api.G.k.f;
                    o1 = ((api.G.k$a) o1).b(arg1);
                    i0 = ((api.java.util.Set) o0).contains(o1);
                    if (i0 != 0) { block = 18; continue; }
                case 17:
                    return i3;
                case 18:
                    i0 = (arg1 instanceof api.G.h$c ? 1 : 0);
                    if (i0 == 0) { block = 20; continue; }
                case 19:
                    arg1 = ((api.G.k) self).a;
                    o0 = api.G.g.Blocked;
                    iA1 = ((api.java.util.Set) arg1).contains(o0);
                    block = 50; continue;
                case 20:
                    i0 = (arg1 instanceof api.G.h$d ? 1 : 0);
                    if (i0 == 0) { block = 22; continue; }
                case 21:
                    arg1 = ((api.G.k) self).a;
                    o0 = api.G.g.Blocked;
                    iA1 = ((api.java.util.Set) arg1).contains(o0);
                    block = 50; continue;
                case 22:
                    i0 = (arg1 instanceof api.G.h$f ? 1 : 0);
                    if (i0 == 0) { block = 24; continue; }
                case 23:
                    arg1 = ((api.G.k) self).a;
                    o0 = api.G.g.Blocked;
                    iA1 = ((api.java.util.Set) arg1).contains(o0);
                    block = 50; continue;
                case 24:
                    i0 = (arg1 instanceof api.G.h$h ? 1 : 0);
                    if (i0 == 0) { block = 26; continue; }
                case 25:
                    arg1 = ((api.G.k) self).a;
                    o0 = api.G.g.Bypassed;
                    iA1 = ((api.java.util.Set) arg1).contains(o0);
                    block = 50; continue;
                case 26:
                    i0 = (arg1 instanceof api.G.h$s ? 1 : 0);
                    if (i0 == 0) { block = 28; continue; }
                case 27:
                    arg1 = ((api.G.k) self).a;
                    o0 = api.G.g.Whitelisted;
                    iA1 = ((api.java.util.Set) arg1).contains(o0);
                    block = 50; continue;
                case 28:
                    i0 = (arg1 instanceof api.G.h$g ? 1 : 0);
                    if (i0 == 0) { block = 30; continue; }
                case 29:
                    arg1 = bridge.Runtime.cast(arg1, api.G.h$o.class);
                    o0 = api.G.g.Blocked;
                    iA1 = ((api.G.k) self).a(arg1, o0);
                    block = 50; continue;
                case 30:
                    i0 = (arg1 instanceof api.G.h$b ? 1 : 0);
                    if (i0 == 0) { block = 32; continue; }
                case 31:
                    arg1 = bridge.Runtime.cast(arg1, api.G.h$o.class);
                    o0 = api.G.g.Whitelisted;
                    iA1 = ((api.G.k) self).a(arg1, o0);
                    block = 50; continue;
                case 32:
                    i0 = (arg1 instanceof api.G.h$m ? 1 : 0);
                    if (i0 == 0) { block = 34; continue; }
                case 33:
                    arg1 = bridge.Runtime.cast(arg1, api.G.h$o.class);
                    o0 = api.G.g.MetaModified;
                    iA1 = ((api.G.k) self).a(arg1, o0);
                    block = 50; continue;
                case 34:
                    i0 = (arg1 instanceof api.G.h$j ? 1 : 0);
                    if (i0 == 0) { block = 36; continue; }
                case 35:
                    arg1 = bridge.Runtime.cast(arg1, api.G.h$o.class);
                    o0 = api.G.g.Modified;
                    iA1 = ((api.G.k) self).a(arg1, o0);
                    block = 50; continue;
                case 36:
                    i0 = (arg1 instanceof api.G.h$q ? 1 : 0);
                    if (i0 == 0) { block = 38; continue; }
                case 37:
                    arg1 = bridge.Runtime.cast(arg1, api.G.h$o.class);
                    o0 = api.G.g.Regular;
                    iA1 = ((api.G.k) self).a(arg1, o0);
                    block = 50; continue;
                case 38:
                    i0 = (arg1 instanceof api.G.h$l ? 1 : 0);
                    if (i0 == 0) { block = 40; continue; }
                case 39:
                    arg1 = bridge.Runtime.cast(arg1, api.G.h$o.class);
                    o0 = api.G.g.Failed;
                    iA1 = ((api.G.k) self).a(arg1, o0);
                    block = 50; continue;
                case 40:
                    i0 = (arg1 instanceof api.G.h$r ? 1 : 0);
                    if (i0 == 0) { block = 42; continue; }
                case 41:
                    arg1 = ((api.G.k) self).a;
                    o0 = api.G.g.Blocked;
                    iA1 = ((api.java.util.Set) arg1).contains(o0);
                    block = 50; continue;
                case 42:
                    i0 = (arg1 instanceof api.G.h$n ? 1 : 0);
                    if (i0 == 0) { block = 44; continue; }
                case 43:
                    arg1 = ((api.G.k) self).a;
                    o0 = api.G.g.Modified;
                    iA1 = ((api.java.util.Set) arg1).contains(o0);
                    block = 50; continue;
                case 44:
                    i0 = (arg1 instanceof api.G.h$e ? 1 : 0);
                    if (i0 == 0) { block = 46; continue; }
                case 45:
                    arg1 = ((api.G.k) self).a;
                    o0 = api.G.g.Blocked;
                    iA1 = ((api.java.util.Set) arg1).contains(o0);
                    block = 50; continue;
                case 46:
                    i0 = (arg1 instanceof api.G.h$a ? 1 : 0);
                    if (i0 == 0) { block = 48; continue; }
                case 47:
                    arg1 = ((api.G.k) self).a;
                    o0 = api.G.g.Whitelisted;
                    iA1 = ((api.java.util.Set) arg1).contains(o0);
                    block = 50; continue;
                case 48:
                    iA1 = (arg1 instanceof api.G.h$p ? 1 : 0);
                    if (iA1 == 0) { block = 51; continue; }
                case 49:
                    arg1 = ((api.G.k) self).a;
                    o0 = api.G.g.Regular;
                    iA1 = ((api.java.util.Set) arg1).contains(o0);
                case 50:
                    return iA1;
                case 51:
                    arg1 = api.e7.l.$allocate();
                    ((api.e7.l) arg1).$init();
                    throw (Throwable) arg1;
            }
        }
    }

    /** c(Z)Z */
    public static int c(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.G.k) self).b;
                    i0 = ((api.java.util.Set) o0).isEmpty();
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return i1;
                case 2:
                    if (arg1 != 0) { block = 5; continue; }
                case 3:
                    o0 = ((api.G.k) self).b;
                    o2 = api.G.f.FirstParty;
                    i0 = ((api.java.util.Set) o0).contains(o2);
                    if (i0 != 0) { block = 5; continue; }
                case 4:
                    return i1;
                case 5:
                    if (arg1 == 0) { block = 8; continue; }
                case 6:
                    oA1 = ((api.G.k) self).b;
                    o0 = api.G.f.ThirdParty;
                    arg1 = ((api.java.util.Set) oA1).contains(o0);
                    if (arg1 != 0) { block = 8; continue; }
                case 7:
                    return i1;
                case 8:
                    arg1 = 1;
                    return arg1;
            }
        }
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object arg1) throws Throwable {
        Object o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    if (self != arg1) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    i1 = (arg1 instanceof api.G.k ? 1 : 0);
                    i2 = 0;
                    o2 = null;
                    if (i1 != 0) { block = 4; continue; }
                case 3:
                    return i2;
                case 4:
                    arg1 = bridge.Runtime.cast(arg1, api.G.k.class);
                    o1 = ((api.G.k) self).a;
                    o3 = ((api.G.k) arg1).a;
                    i1 = api.kotlin.jvm.internal.p.b(o1, o3);
                    if (i1 != 0) { block = 6; continue; }
                case 5:
                    return i2;
                case 6:
                    o1 = ((api.G.k) self).b;
                    o3 = ((api.G.k) arg1).b;
                    i1 = api.kotlin.jvm.internal.p.b(o1, o3);
                    if (i1 != 0) { block = 8; continue; }
                case 7:
                    return i2;
                case 8:
                    o1 = ((api.G.k) self).c;
                    o3 = ((api.G.k) arg1).c;
                    i1 = api.kotlin.jvm.internal.p.b(o1, o3);
                    if (i1 != 0) { block = 10; continue; }
                case 9:
                    return i2;
                case 10:
                    o1 = ((api.G.k) self).d;
                    o3 = ((api.G.k) arg1).d;
                    i1 = api.kotlin.jvm.internal.p.b(o1, o3);
                    if (i1 != 0) { block = 12; continue; }
                case 11:
                    return i2;
                case 12:
                    o1 = ((api.G.k) self).e;
                    arg1 = ((api.G.k) arg1).e;
                    iA1 = api.kotlin.jvm.internal.p.b(o1, arg1);
                    if (iA1 != 0) { block = 14; continue; }
                case 13:
                    return i2;
                case 14:
                    return i0;
            }
        }
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        o0 = ((api.G.k) self).a;
        i0 = ((api.java.lang.Object) o0).$hashCode();
        i0 = i0 * 31;
        o1 = ((api.G.k) self).b;
        i1 = ((api.java.lang.Object) o1).$hashCode();
        i0 = i0 + i1;
        i0 = i0 * 31;
        o1 = ((api.G.k) self).c;
        i1 = ((api.java.lang.Object) o1).$hashCode();
        i0 = i0 + i1;
        i0 = i0 * 31;
        o1 = ((api.G.k) self).d;
        i1 = ((api.java.lang.Object) o1).$hashCode();
        i0 = i0 + i1;
        i0 = i0 * 31;
        o1 = ((api.G.k) self).e;
        i1 = ((api.java.lang.Object) o1).$hashCode();
        i0 = i0 + i1;
        return i0;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        o0 = ((api.G.k) self).a;
        o1 = ((api.G.k) self).b;
        o2 = ((api.G.k) self).c;
        o3 = ((api.G.k) self).d;
        o4 = ((api.G.k) self).e;
        o5 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o5).$init();
        o6 = "FilteringLogEventFilter(requestTypes=";
        ((api.java.lang.StringBuilder) o5).append(o6);
        ((api.java.lang.StringBuilder) o5).append$2(o0);
        o0 = ", requestOrigins=";
        ((api.java.lang.StringBuilder) o5).append(o0);
        ((api.java.lang.StringBuilder) o5).append$2(o1);
        o0 = ", eventTypes=";
        ((api.java.lang.StringBuilder) o5).append(o0);
        ((api.java.lang.StringBuilder) o5).append$2(o2);
        o0 = ", resourceTypes=";
        ((api.java.lang.StringBuilder) o5).append(o0);
        ((api.java.lang.StringBuilder) o5).append$2(o3);
        o0 = ", apps=";
        ((api.java.lang.StringBuilder) o5).append(o0);
        ((api.java.lang.StringBuilder) o5).append$2(o4);
        o0 = ")";
        ((api.java.lang.StringBuilder) o5).append(o0);
        o0 = ((api.java.lang.StringBuilder) o5).$toString();
        return o0;
    }
}
