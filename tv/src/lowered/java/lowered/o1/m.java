package lowered.o1;

/** o1.m */
public final class m {
    /** Lo1/m$a; */
    public static Object l;
    /** Ljava/util/List; */
    public Object e;
    /** Ljava/lang/Boolean; */
    public Object i;
    /** Ljava/lang/Boolean; */
    public Object j;
    /** Ljava/lang/Boolean; */
    public Object k;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.o1.m$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.o1.m$a) o0).$init(o1);
        api.o1.m.l = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        i5 = 15;
        i6 = 0;
        o6 = null;
        i1 = 0;
        o1 = null;
        i2 = 0;
        o2 = null;
        i3 = 0;
        o3 = null;
        i4 = 0;
        o4 = null;
        o0 = self;
        ((api.o1.m) o0).$init(o1, o2, o3, o4, i5, o6);
        return;
    }

    /** <init>(Ljava/util/List;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null;
        o0 = "packageNames";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        ((api.java.lang.Object) self).$init();
        ((api.o1.m) self).e = arg1;
        ((api.o1.m) self).i = arg2;
        ((api.o1.m) self).j = arg3;
        ((api.o1.m) self).k = arg4;
        return;
    }

    /** <init>(Ljava/util/List;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;ILkotlin/jvm/internal/h;)V */
    public static void initialize$3(Object self, Object arg1, Object arg2, Object arg3, Object arg4, int arg5, Object arg6) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA6 = arg5 & 1;
                    if (iA6 == 0) { block = 2; continue; }
                case 1:
                    arg1 = api.n6.q.m();
                case 2:
                    iA6 = arg5 & 2;
                    i0 = 0;
                    o0 = null;
                    if (iA6 == 0) { block = 4; continue; }
                case 3:
                    arg2 = o0;
                case 4:
                    iA6 = arg5 & 4;
                    if (iA6 == 0) { block = 6; continue; }
                case 5:
                    arg3 = o0;
                case 6:
                    arg5 = arg5 & 8;
                    if (arg5 == 0) { block = 8; continue; }
                case 7:
                    arg4 = o0;
                case 8:
                    ((api.o1.m) self).$init(arg1, arg2, arg3, arg4);
                    return;
            }
        }
    }

    /** a()Ljava/lang/Boolean; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.o1.m) self).j;
        return o0;
    }

    /** b()Ljava/lang/Boolean; */
    public static Object b(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.o1.m) self).k;
        return o0;
    }

    /** c()Ljava/lang/Boolean; */
    public static Object c(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.o1.m) self).i;
        return o0;
    }

    /** d()Ljava/util/List; */
    public static Object d(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.o1.m) self).e;
        return o0;
    }

    /** e(Ljava/lang/Boolean;)V */
    public static void e(Object self, Object arg1) throws Throwable {
        ((api.o1.m) self).j = arg1;
        return;
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object arg1) throws Throwable {
        Object o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i4 = 0, i5 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    if (self != arg1) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    i1 = (arg1 instanceof api.o1.m ? 1 : 0);
                    i2 = 0;
                    o2 = null;
                    if (i1 != 0) { block = 4; continue; }
                case 3:
                    return i2;
                case 4:
                    o1 = ((api.o1.m) self).e;
                    arg1 = bridge.Runtime.cast(arg1, api.o1.m.class);
                    o3 = ((api.o1.m) arg1).e;
                    if (o1 != null) { block = 7; continue; }
                case 5:
                    if (o3 != null) { block = 7; continue; }
                case 6:
                    block = 17; continue;
                case 7:
                    if (o1 == null) { block = 24; continue; }
                case 8:
                    if (o3 != null) { block = 10; continue; }
                case 9:
                    block = 24; continue;
                case 10:
                    i4 = ((api.java.util.Collection) o1).size();
                    i5 = ((api.java.util.Collection) o3).size();
                    if (i4 == i5) { block = 12; continue; }
                case 11:
                    block = 24; continue;
                case 12:
                    o1 = api.n6.q.b1(o1);
                    o3 = ((api.java.util.Collection) o3).iterator();
                case 13:
                    i4 = ((api.java.util.Iterator) o3).hasNext();
                    if (i4 == 0) { block = 17; continue; }
                case 14:
                    o4 = ((api.java.util.Iterator) o3).next();
                    i5 = ((api.java.util.List) o1).contains(o4);
                    if (i5 != 0) { block = 16; continue; }
                case 15:
                    block = 24; continue;
                case 16:
                    ((api.java.util.List) o1).remove(o4);
                    block = 13; continue;
                case 17:
                    o1 = ((api.o1.m) self).i;
                    o3 = ((api.o1.m) arg1).i;
                    i1 = api.kotlin.jvm.internal.p.a(o1, o3);
                    if (i1 != 0) { block = 19; continue; }
                case 18:
                    return i2;
                case 19:
                    o1 = ((api.o1.m) self).j;
                    o3 = ((api.o1.m) arg1).j;
                    i1 = api.kotlin.jvm.internal.p.a(o1, o3);
                    if (i1 != 0) { block = 21; continue; }
                case 20:
                    return i2;
                case 21:
                    o1 = ((api.o1.m) self).k;
                    arg1 = ((api.o1.m) arg1).k;
                    iA1 = api.kotlin.jvm.internal.p.a(o1, arg1);
                    if (iA1 != 0) { block = 23; continue; }
                case 22:
                    return i2;
                case 23:
                    return i0;
                case 24:
                    return i2;
            }
        }
    }

    /** f(Ljava/lang/Boolean;)V */
    public static void f(Object self, Object arg1) throws Throwable {
        ((api.o1.m) self).k = arg1;
        return;
    }

    /** g(Ljava/lang/Boolean;)V */
    public static void g(Object self, Object arg1) throws Throwable {
        ((api.o1.m) self).i = arg1;
        return;
    }

    /** h(Ljava/util/List;)V */
    public static void h(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "<set-?>";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        ((api.o1.m) self).e = arg1;
        return;
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.o1.m) self).e;
                    o0 = api.n6.q.d1(o0);
                    i0 = ((api.java.lang.Object) o0).$hashCode();
                    i0 = i0 * 31;
                    o1 = ((api.o1.m) self).i;
                    i2 = 0;
                    o2 = null;
                    if (o1 == null) { block = 2; continue; }
                case 1:
                    i1 = ((api.java.lang.Object) o1).$hashCode();
                    block = 3; continue;
                case 2:
                    i1 = i2;
                case 3:
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    o1 = ((api.o1.m) self).j;
                    if (o1 == null) { block = 5; continue; }
                case 4:
                    i1 = ((api.java.lang.Object) o1).$hashCode();
                    block = 6; continue;
                case 5:
                    i1 = i2;
                case 6:
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    o1 = ((api.o1.m) self).k;
                    if (o1 == null) { block = 8; continue; }
                case 7:
                    i2 = ((api.java.lang.Object) o1).$hashCode();
                case 8:
                    i0 = i0 + i2;
                    return i0;
            }
        }
    }

    /** serialize(Lf3/b;)V */
    public static void serialize(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = "view";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = ((api.o1.m) self).e;
        o1 = api.o1.m$b.e;
        o2 = "packageNames";
        ((api.f3.b) arg1).e(o2, o0, o1);
        o0 = "filterTraffic";
        o1 = ((api.o1.m) self).i;
        ((api.f3.b) arg1).l(o0, o1);
        o0 = "blockAds";
        o1 = ((api.o1.m) self).j;
        ((api.f3.b) arg1).l(o0, o1);
        o0 = "filterHttpsTraffic";
        o1 = ((api.o1.m) self).k;
        ((api.f3.b) arg1).l(o0, o1);
        return;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        o0 = ((api.o1.m) self).e;
        o1 = ((api.o1.m) self).i;
        o2 = ((api.o1.m) self).j;
        o3 = ((api.o1.m) self).k;
        o4 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o4).$init();
        o5 = "PersistentFilteringPermissionsBundle(packageNames=";
        ((api.java.lang.StringBuilder) o4).append(o5);
        ((api.java.lang.StringBuilder) o4).append$2(o0);
        o0 = ", filterTraffic=";
        ((api.java.lang.StringBuilder) o4).append(o0);
        ((api.java.lang.StringBuilder) o4).append$2(o1);
        o0 = ", blockAds=";
        ((api.java.lang.StringBuilder) o4).append(o0);
        ((api.java.lang.StringBuilder) o4).append$2(o2);
        o0 = ", filterHttpsTraffic=";
        ((api.java.lang.StringBuilder) o4).append(o0);
        ((api.java.lang.StringBuilder) o4).append$2(o3);
        o0 = ")";
        ((api.java.lang.StringBuilder) o4).append(o0);
        o0 = ((api.java.lang.StringBuilder) o4).$toString();
        return o0;
    }
}
