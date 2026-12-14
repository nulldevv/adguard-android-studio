package lowered.E;

/** E.h$i$e */
public final class h$i$e {
    /** LE/h$i$e; */
    public static Object e;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.E.h$i$e.$allocate();
        ((api.E.h$i$e) o0).$init();
        api.E.h$i$e.e = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        int i0 = 0;
        i0 = 1;
        ((api.kotlin.jvm.internal.r) self).$init(i0);
        return;
    }

    /** a(Lf3/a;)LE/h$r; */
    public static Object a(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o13 = null;
        int i0 = 0, i1 = 0, i13 = 0, iA1 = 0;
        long l0 = 0L, l11 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "view";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    o0 = "packageName";
                    o0 = ((api.f3.a) arg1).o(o0);
                    o1 = "";
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o3 = o1;
                    block = 3; continue;
                case 2:
                    o3 = o0;
                case 3:
                    o0 = "htmlElementName";
                    o0 = ((api.f3.a) arg1).o(o0);
                    if (o0 != null) { block = 5; continue; }
                case 4:
                    o4 = o1;
                    block = 6; continue;
                case 5:
                    o4 = o0;
                case 6:
                    o0 = "htmlElement";
                    o0 = ((api.f3.a) arg1).o(o0);
                    if (o0 != null) { block = 8; continue; }
                case 7:
                    o5 = o1;
                    block = 9; continue;
                case 8:
                    o5 = o0;
                case 9:
                    o0 = api.E.h.e;
                    o1 = "appliedRule";
                    o6 = api.E.h$i.d(o0, arg1, o1);
                    o0 = "blockedUrl";
                    o7 = ((api.f3.a) arg1).o(o0);
                    o0 = "requestUrl";
                    o8 = ((api.f3.a) arg1).o(o0);
                    o0 = "referrerUrl";
                    o9 = ((api.f3.a) arg1).o(o0);
                    o0 = "domain";
                    o10 = ((api.f3.a) arg1).o(o0);
                    o0 = "creationTime";
                    o0 = ((api.f3.a) arg1).a(o0);
                    if (o0 == null) { block = 12; continue; }
                case 10:
                    l0 = ((api.java.lang.Long) o0).longValue();
                case 11:
                    l11 = l0;
                    block = 13; continue;
                case 12:
                    l0 = 0L;
                    block = 11; continue;
                case 13:
                    o0 = "resourceTypes";
                    o1 = api.E.i.e;
                    arg1 = ((api.f3.a) arg1).m(o0, o1);
                    i0 = 0;
                    o0 = null;
                    if (arg1 == null) { block = 17; continue; }
                case 14:
                    arg1 = api.n6.q.j0(arg1);
                    if (arg1 != null) { block = 16; continue; }
                case 15:
                    block = 17; continue;
                case 16:
                    i1 = ((api.java.util.List) arg1).isEmpty();
                    if (i1 == 0) { block = 18; continue; }
                case 17:
                    o13 = o0;
                    block = 24; continue;
                case 18:
                    o1 = api.i2.a.class;
                    o2 = api.java.util.EnumSet.noneOf(o1);
                    o13 = "noneOf(...)";
                    api.kotlin.jvm.internal.p.e(o2, o13);
                    arg1 = ((api.java.util.List) arg1).iterator();
                case 19:
                    i13 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i13 == 0) { block = 21; continue; }
                case 20:
                    o13 = ((api.java.util.Iterator) arg1).next();
                    o13 = bridge.Runtime.cast(o13, api.java.lang.String.class);
                    o13 = api.java.lang.Enum.valueOf(o1, o13);
                    ((api.java.util.AbstractCollection) o2).add(o13);
                    block = 19; continue;
                case 21:
                    iA1 = ((api.java.util.AbstractCollection) o2).isEmpty();
                    if (iA1 == 0) { block = 23; continue; }
                case 22:
                    block = 17; continue;
                case 23:
                    o13 = o2;
                case 24:
                    arg1 = api.E.h$r.$allocate();
                    o2 = arg1;
                    ((api.E.h$r) o2).$init(o3, o4, o5, o6, o7, o8, o9, o10, l11, o13);
                    return arg1;
            }
        }
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.f3.a.class);
        arg1 = ((api.E.h$i$e) self).a(arg1);
        return arg1;
    }
}
