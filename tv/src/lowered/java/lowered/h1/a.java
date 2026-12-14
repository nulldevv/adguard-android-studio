package lowered.h1;

/** h1.a */
public final class a {
    /** Lh1/a$a; */
    public static Object r;
    public int e;
    public int i;
    public String j;
    public String k;
    public String l;
    /** Lcom/adguard/android/model/filter/FilterGroup; */
    public Object m;
    public String n;
    public String o;
    /** Ljava/util/List; */
    public Object p;
    /** Ljava/util/Date; */
    public Object q;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.h1.a$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.h1.a$a) o0).$init(o1);
        api.h1.a.r = o0;
        return;
    }

    /** <init>(IILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/adguard/android/model/filter/FilterGroup;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/Date;)V */
    public static void initialize(Object self, int arg1, int arg2, Object arg3, Object arg4, Object arg5, Object arg6, Object arg7, Object arg8, Object arg9, Object arg10) throws Throwable {
        Object o0 = null;
        o0 = "name";
        api.kotlin.jvm.internal.p.f(arg3, o0);
        o0 = "version";
        api.kotlin.jvm.internal.p.f(arg5, o0);
        o0 = "homepage";
        api.kotlin.jvm.internal.p.f(arg8, o0);
        o0 = "tags";
        api.kotlin.jvm.internal.p.f(arg9, o0);
        ((api.java.lang.Object) self).$init();
        ((api.h1.a) self).e = arg1;
        ((api.h1.a) self).i = arg2;
        ((api.h1.a) self).j = arg3;
        ((api.h1.a) self).k = arg4;
        ((api.h1.a) self).l = arg5;
        ((api.h1.a) self).m = arg6;
        ((api.h1.a) self).n = arg7;
        ((api.h1.a) self).o = arg8;
        ((api.h1.a) self).p = arg9;
        ((api.h1.a) self).q = arg10;
        return;
    }

    /** a()Ljava/lang/String; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.h1.a) self).k;
        return o0;
    }

    /** b()I */
    public static int b(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.h1.a) self).i;
        return i0;
    }

    /** c()Lcom/adguard/android/model/filter/FilterGroup; */
    public static Object c(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.h1.a) self).m;
        return o0;
    }

    /** d()Ljava/lang/String; */
    public static Object d(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.h1.a) self).o;
        return o0;
    }

    /** e()I */
    public static int e(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.h1.a) self).e;
        return i0;
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object arg1) throws Throwable {
        Object o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    if (self != arg1) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    i1 = (arg1 instanceof api.h1.a ? 1 : 0);
                    i2 = 0;
                    o2 = null;
                    if (i1 != 0) { block = 4; continue; }
                case 3:
                    return i2;
                case 4:
                    i1 = ((api.h1.a) self).e;
                    arg1 = bridge.Runtime.cast(arg1, api.h1.a.class);
                    i3 = ((api.h1.a) arg1).e;
                    if (i1 == i3) { block = 6; continue; }
                case 5:
                    return i2;
                case 6:
                    i1 = ((api.h1.a) self).i;
                    i3 = ((api.h1.a) arg1).i;
                    if (i1 == i3) { block = 8; continue; }
                case 7:
                    return i2;
                case 8:
                    o1 = ((api.h1.a) self).j;
                    o3 = ((api.h1.a) arg1).j;
                    i1 = api.kotlin.jvm.internal.p.a(o1, o3);
                    if (i1 != 0) { block = 10; continue; }
                case 9:
                    return i2;
                case 10:
                    o1 = ((api.h1.a) self).k;
                    o3 = ((api.h1.a) arg1).k;
                    i1 = api.kotlin.jvm.internal.p.a(o1, o3);
                    if (i1 != 0) { block = 12; continue; }
                case 11:
                    return i2;
                case 12:
                    o1 = ((api.h1.a) self).l;
                    o3 = ((api.h1.a) arg1).l;
                    i1 = api.kotlin.jvm.internal.p.a(o1, o3);
                    if (i1 != 0) { block = 14; continue; }
                case 13:
                    return i2;
                case 14:
                    o1 = ((api.h1.a) self).m;
                    o3 = ((api.h1.a) arg1).m;
                    if (o1 == o3) { block = 16; continue; }
                case 15:
                    return i2;
                case 16:
                    o1 = ((api.h1.a) self).n;
                    o3 = ((api.h1.a) arg1).n;
                    i1 = api.kotlin.jvm.internal.p.a(o1, o3);
                    if (i1 != 0) { block = 18; continue; }
                case 17:
                    return i2;
                case 18:
                    o1 = ((api.h1.a) self).o;
                    o3 = ((api.h1.a) arg1).o;
                    i1 = api.kotlin.jvm.internal.p.a(o1, o3);
                    if (i1 != 0) { block = 20; continue; }
                case 19:
                    return i2;
                case 20:
                    o1 = ((api.h1.a) self).p;
                    o3 = ((api.h1.a) arg1).p;
                    i1 = api.kotlin.jvm.internal.p.a(o1, o3);
                    if (i1 != 0) { block = 22; continue; }
                case 21:
                    return i2;
                case 22:
                    o1 = ((api.h1.a) self).q;
                    arg1 = ((api.h1.a) arg1).q;
                    iA1 = api.kotlin.jvm.internal.p.a(o1, arg1);
                    if (iA1 != 0) { block = 24; continue; }
                case 23:
                    return i2;
                case 24:
                    return i0;
            }
        }
    }

    /** f()Ljava/util/Date; */
    public static Object f(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.h1.a) self).q;
        return o0;
    }

    /** g()Ljava/lang/String; */
    public static Object g(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.h1.a) self).j;
        return o0;
    }

    /** h()Z */
    public static int h(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.h1.a) self).p;
                    i1 = (o0 instanceof api.java.util.Collection ? 1 : 0);
                    i2 = 0;
                    o2 = null;
                    if (i1 == 0) { block = 3; continue; }
                case 1:
                    i1 = ((api.java.util.Collection) o0).isEmpty();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    block = 7; continue;
                case 3:
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 4:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 7; continue; }
                case 5:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.h1.c.class);
                    i1 = ((api.h1.c) o1).a();
                    if (i1 == 0) { block = 4; continue; }
                case 6:
                    i2 = 1;
                case 7:
                    return i2;
            }
        }
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.h1.a) self).e;
                    i0 = i0 * 31;
                    i1 = ((api.h1.a) self).i;
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    o1 = ((api.h1.a) self).j;
                    i1 = ((api.java.lang.String) o1).$hashCode();
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    o1 = ((api.h1.a) self).k;
                    i2 = 0;
                    o2 = null;
                    if (o1 == null) { block = 2; continue; }
                case 1:
                    i1 = ((api.java.lang.String) o1).$hashCode();
                    block = 3; continue;
                case 2:
                    i1 = i2;
                case 3:
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    o1 = ((api.h1.a) self).l;
                    i1 = ((api.java.lang.String) o1).$hashCode();
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    o1 = ((api.h1.a) self).m;
                    if (o1 == null) { block = 5; continue; }
                case 4:
                    i1 = ((api.java.lang.Object) o1).$hashCode();
                    block = 6; continue;
                case 5:
                    i1 = i2;
                case 6:
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    o1 = ((api.h1.a) self).n;
                    if (o1 == null) { block = 8; continue; }
                case 7:
                    i1 = ((api.java.lang.String) o1).$hashCode();
                    block = 9; continue;
                case 8:
                    i1 = i2;
                case 9:
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    o1 = ((api.h1.a) self).o;
                    i1 = ((api.java.lang.String) o1).$hashCode();
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    o1 = ((api.h1.a) self).p;
                    i1 = ((api.java.lang.Object) o1).$hashCode();
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    o1 = ((api.h1.a) self).q;
                    if (o1 == null) { block = 11; continue; }
                case 10:
                    i2 = ((api.java.util.Date) o1).$hashCode();
                case 11:
                    i0 = i0 + i2;
                    return i0;
            }
        }
    }

    /** i()Z */
    public static int i(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.h1.a) self).p;
                    i1 = (o0 instanceof api.java.util.Collection ? 1 : 0);
                    i2 = 0;
                    o2 = null;
                    if (i1 == 0) { block = 3; continue; }
                case 1:
                    i1 = ((api.java.util.Collection) o0).isEmpty();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    block = 7; continue;
                case 3:
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 4:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 7; continue; }
                case 5:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.h1.c.class);
                    i1 = ((api.h1.c) o1).b();
                    if (i1 == 0) { block = 4; continue; }
                case 6:
                    i2 = 1;
                case 7:
                    return i2;
            }
        }
    }

    /** j()Ljava/lang/String; */
    public static Object j(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.h1.a) self).n;
        return o0;
    }

    /** k()Ljava/util/List; */
    public static Object k(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.h1.a) self).p;
        return o0;
    }

    /** l()Ljava/lang/String; */
    public static Object l(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.h1.a) self).l;
        return o0;
    }

    /** serialize(Lf3/b;)V */
    public static void serialize(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "view";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    i0 = ((api.h1.a) self).e;
                    o0 = api.java.lang.Integer.valueOf(i0);
                    o1 = "id";
                    ((api.f3.b) arg1).g(o1, o0);
                    i0 = ((api.h1.a) self).i;
                    o0 = api.java.lang.Integer.valueOf(i0);
                    o1 = "displayOrder";
                    ((api.f3.b) arg1).g(o1, o0);
                    o0 = "name";
                    o1 = ((api.h1.a) self).j;
                    ((api.f3.b) arg1).b(o0, o1);
                    o0 = "description";
                    o1 = ((api.h1.a) self).k;
                    ((api.f3.b) arg1).b(o0, o1);
                    o0 = "version";
                    o1 = ((api.h1.a) self).l;
                    ((api.f3.b) arg1).b(o0, o1);
                    o0 = "subscriptionUrl";
                    o1 = ((api.h1.a) self).n;
                    ((api.f3.b) arg1).b(o0, o1);
                    o0 = "homepage";
                    o1 = ((api.h1.a) self).o;
                    ((api.f3.b) arg1).b(o0, o1);
                    o0 = "tags";
                    o1 = ((api.h1.a) self).p;
                    ((api.f3.b) arg1).m(o0, o1);
                    o0 = ((api.h1.a) self).m;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o1 = "group";
                    o0 = ((api.java.lang.Enum) o0).name();
                    ((api.f3.b) arg1).b(o1, o0);
                case 2:
                    o0 = ((api.h1.a) self).q;
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    l0 = ((api.java.util.Date) o0).getTime();
                    o0 = api.java.lang.Long.valueOf(l0);
                    o1 = "lastTimeDownloaded";
                    ((api.f3.b) arg1).c(o1, o0);
                case 4:
                    return;
            }
        }
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i0 = 0;
        i0 = ((api.h1.a) self).e;
        o1 = ((api.h1.a) self).j;
        o2 = ((api.h1.a) self).l;
        o3 = ((api.h1.a) self).m;
        o4 = ((api.h1.a) self).n;
        o5 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o5).$init();
        o6 = "[id=";
        ((api.java.lang.StringBuilder) o5).append(o6);
        ((api.java.lang.StringBuilder) o5).append(i0);
        o0 = " name=\'";
        ((api.java.lang.StringBuilder) o5).append(o0);
        ((api.java.lang.StringBuilder) o5).append(o1);
        o0 = "\' version=\'";
        ((api.java.lang.StringBuilder) o5).append(o0);
        ((api.java.lang.StringBuilder) o5).append(o2);
        o0 = "\' group=";
        ((api.java.lang.StringBuilder) o5).append(o0);
        ((api.java.lang.StringBuilder) o5).append$2(o3);
        o0 = " subscriptionUrl=\'";
        ((api.java.lang.StringBuilder) o5).append(o0);
        ((api.java.lang.StringBuilder) o5).append(o4);
        o0 = "\']";
        ((api.java.lang.StringBuilder) o5).append(o0);
        o0 = ((api.java.lang.StringBuilder) o5).$toString();
        return o0;
    }
}
