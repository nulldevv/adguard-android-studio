package lowered.V;

/** V.b */
public final class b {
    /** LV/b$a; */
    public static Object t;
    public int e;
    public int i;
    public String j;
    public String k;
    public String l;
    public String m;
    public String n;
    public String o;
    /** Ljava/util/List; */
    public Object p;
    /** Ljava/util/Date; */
    public Object q;
    /** Ljava/lang/Boolean; */
    public Object r;
    /** Ljava/lang/Boolean; */
    public Object s;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.V.b$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.V.b$a) o0).$init(o1);
        api.V.b.t = o0;
        return;
    }

    /** <init>(IILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/Date;Ljava/lang/Boolean;Ljava/lang/Boolean;)V */
    public static void initialize(Object self, int arg1, int arg2, Object arg3, Object arg4, Object arg5, Object arg6, Object arg7, Object arg8, Object arg9, Object arg10, Object arg11, Object arg12) throws Throwable {
        Object o0 = null;
        o0 = "version";
        api.kotlin.jvm.internal.p.g(arg5, o0);
        o0 = "homepage";
        api.kotlin.jvm.internal.p.g(arg8, o0);
        o0 = "tags";
        api.kotlin.jvm.internal.p.g(arg9, o0);
        ((api.java.lang.Object) self).$init();
        ((api.V.b) self).e = arg1;
        ((api.V.b) self).i = arg2;
        ((api.V.b) self).j = arg3;
        ((api.V.b) self).k = arg4;
        ((api.V.b) self).l = arg5;
        ((api.V.b) self).m = arg6;
        ((api.V.b) self).n = arg7;
        ((api.V.b) self).o = arg8;
        ((api.V.b) self).p = arg9;
        ((api.V.b) self).q = arg10;
        ((api.V.b) self).r = arg11;
        ((api.V.b) self).s = arg12;
        return;
    }

    /** a()I */
    public static int a(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.V.b) self).e;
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
                    i1 = (arg1 instanceof api.V.b ? 1 : 0);
                    i2 = 0;
                    o2 = null;
                    if (i1 != 0) { block = 4; continue; }
                case 3:
                    return i2;
                case 4:
                    arg1 = bridge.Runtime.cast(arg1, api.V.b.class);
                    i1 = ((api.V.b) self).e;
                    i3 = ((api.V.b) arg1).e;
                    if (i1 == i3) { block = 6; continue; }
                case 5:
                    return i2;
                case 6:
                    i1 = ((api.V.b) self).i;
                    i3 = ((api.V.b) arg1).i;
                    if (i1 == i3) { block = 8; continue; }
                case 7:
                    return i2;
                case 8:
                    o1 = ((api.V.b) self).j;
                    o3 = ((api.V.b) arg1).j;
                    i1 = api.kotlin.jvm.internal.p.b(o1, o3);
                    if (i1 != 0) { block = 10; continue; }
                case 9:
                    return i2;
                case 10:
                    o1 = ((api.V.b) self).k;
                    o3 = ((api.V.b) arg1).k;
                    i1 = api.kotlin.jvm.internal.p.b(o1, o3);
                    if (i1 != 0) { block = 12; continue; }
                case 11:
                    return i2;
                case 12:
                    o1 = ((api.V.b) self).l;
                    o3 = ((api.V.b) arg1).l;
                    i1 = api.kotlin.jvm.internal.p.b(o1, o3);
                    if (i1 != 0) { block = 14; continue; }
                case 13:
                    return i2;
                case 14:
                    o1 = ((api.V.b) self).m;
                    o3 = ((api.V.b) arg1).m;
                    i1 = api.kotlin.jvm.internal.p.b(o1, o3);
                    if (i1 != 0) { block = 16; continue; }
                case 15:
                    return i2;
                case 16:
                    o1 = ((api.V.b) self).n;
                    o3 = ((api.V.b) arg1).n;
                    i1 = api.kotlin.jvm.internal.p.b(o1, o3);
                    if (i1 != 0) { block = 18; continue; }
                case 17:
                    return i2;
                case 18:
                    o1 = ((api.V.b) self).o;
                    o3 = ((api.V.b) arg1).o;
                    i1 = api.kotlin.jvm.internal.p.b(o1, o3);
                    if (i1 != 0) { block = 20; continue; }
                case 19:
                    return i2;
                case 20:
                    o1 = ((api.V.b) self).p;
                    o3 = ((api.V.b) arg1).p;
                    i1 = api.kotlin.jvm.internal.p.b(o1, o3);
                    if (i1 != 0) { block = 22; continue; }
                case 21:
                    return i2;
                case 22:
                    o1 = ((api.V.b) self).q;
                    o3 = ((api.V.b) arg1).q;
                    i1 = api.kotlin.jvm.internal.p.b(o1, o3);
                    if (i1 != 0) { block = 24; continue; }
                case 23:
                    return i2;
                case 24:
                    o1 = ((api.V.b) self).r;
                    o3 = ((api.V.b) arg1).r;
                    i1 = api.kotlin.jvm.internal.p.b(o1, o3);
                    if (i1 != 0) { block = 26; continue; }
                case 25:
                    return i2;
                case 26:
                    o1 = ((api.V.b) self).s;
                    arg1 = ((api.V.b) arg1).s;
                    iA1 = api.kotlin.jvm.internal.p.b(o1, arg1);
                    if (iA1 != 0) { block = 28; continue; }
                case 27:
                    return i2;
                case 28:
                    return i0;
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
                    i0 = ((api.V.b) self).e;
                    i0 = api.java.lang.Integer.$hashCode(i0);
                    i0 = i0 * 31;
                    i1 = ((api.V.b) self).i;
                    i1 = api.java.lang.Integer.$hashCode(i1);
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    o1 = ((api.V.b) self).j;
                    i2 = 0;
                    o2 = null;
                    if (o1 != null) { block = 2; continue; }
                case 1:
                    i1 = i2;
                    block = 3; continue;
                case 2:
                    i1 = ((api.java.lang.String) o1).$hashCode();
                case 3:
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    o1 = ((api.V.b) self).k;
                    if (o1 != null) { block = 5; continue; }
                case 4:
                    i1 = i2;
                    block = 6; continue;
                case 5:
                    i1 = ((api.java.lang.String) o1).$hashCode();
                case 6:
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    o1 = ((api.V.b) self).l;
                    i1 = ((api.java.lang.String) o1).$hashCode();
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    o1 = ((api.V.b) self).m;
                    if (o1 != null) { block = 8; continue; }
                case 7:
                    i1 = i2;
                    block = 9; continue;
                case 8:
                    i1 = ((api.java.lang.String) o1).$hashCode();
                case 9:
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    o1 = ((api.V.b) self).n;
                    if (o1 != null) { block = 11; continue; }
                case 10:
                    i1 = i2;
                    block = 12; continue;
                case 11:
                    i1 = ((api.java.lang.String) o1).$hashCode();
                case 12:
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    o1 = ((api.V.b) self).o;
                    i1 = ((api.java.lang.String) o1).$hashCode();
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    o1 = ((api.V.b) self).p;
                    i1 = ((api.java.lang.Object) o1).$hashCode();
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    o1 = ((api.V.b) self).q;
                    if (o1 != null) { block = 14; continue; }
                case 13:
                    i1 = i2;
                    block = 15; continue;
                case 14:
                    i1 = ((api.java.util.Date) o1).$hashCode();
                case 15:
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    o1 = ((api.V.b) self).r;
                    if (o1 != null) { block = 17; continue; }
                case 16:
                    i1 = i2;
                    block = 18; continue;
                case 17:
                    i1 = ((api.java.lang.Object) o1).$hashCode();
                case 18:
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    o1 = ((api.V.b) self).s;
                    if (o1 != null) { block = 20; continue; }
                case 19:
                    block = 21; continue;
                case 20:
                    i2 = ((api.java.lang.Object) o1).$hashCode();
                case 21:
                    i0 = i0 + i2;
                    return i0;
            }
        }
    }

    /** serialize(Lc4/b;)V */
    public static void serialize(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "view";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    i0 = ((api.V.b) self).e;
                    o0 = api.java.lang.Integer.valueOf(i0);
                    o1 = "id";
                    ((api.c4.b) arg1).j(o1, o0);
                    i0 = ((api.V.b) self).i;
                    o0 = api.java.lang.Integer.valueOf(i0);
                    o1 = "displayOrder";
                    ((api.c4.b) arg1).j(o1, o0);
                    o0 = "name";
                    o1 = ((api.V.b) self).j;
                    ((api.c4.b) arg1).e(o0, o1);
                    o0 = "description";
                    o1 = ((api.V.b) self).k;
                    ((api.c4.b) arg1).e(o0, o1);
                    o0 = "version";
                    o1 = ((api.V.b) self).l;
                    ((api.c4.b) arg1).e(o0, o1);
                    o0 = "group";
                    o1 = ((api.V.b) self).m;
                    ((api.c4.b) arg1).e(o0, o1);
                    o0 = "subscriptionUrl";
                    o1 = ((api.V.b) self).n;
                    ((api.c4.b) arg1).e(o0, o1);
                    o0 = "homepage";
                    o1 = ((api.V.b) self).o;
                    ((api.c4.b) arg1).e(o0, o1);
                    o0 = "enabled";
                    o1 = ((api.V.b) self).r;
                    ((api.c4.b) arg1).o(o0, o1);
                    o0 = "trusted";
                    o1 = ((api.V.b) self).s;
                    ((api.c4.b) arg1).o(o0, o1);
                    o0 = "tags";
                    o1 = ((api.V.b) self).p;
                    ((api.c4.b) arg1).p(o0, o1);
                    o0 = ((api.V.b) self).q;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    l0 = ((api.java.util.Date) o0).getTime();
                    o0 = api.java.lang.Long.valueOf(l0);
                    o1 = "lastTimeDownloaded";
                    ((api.c4.b) arg1).f(o1, o0);
                case 2:
                    return;
            }
        }
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null;
        int i0 = 0, i1 = 0;
        i0 = ((api.V.b) self).e;
        i1 = ((api.V.b) self).i;
        o2 = ((api.V.b) self).j;
        o3 = ((api.V.b) self).k;
        o4 = ((api.V.b) self).l;
        o5 = ((api.V.b) self).m;
        o6 = ((api.V.b) self).n;
        o7 = ((api.V.b) self).o;
        o8 = ((api.V.b) self).p;
        o9 = ((api.V.b) self).q;
        o10 = ((api.V.b) self).r;
        o11 = ((api.V.b) self).s;
        o12 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o12).$init();
        o13 = "FilterMetaImpExEntry(id=";
        ((api.java.lang.StringBuilder) o12).append(o13);
        ((api.java.lang.StringBuilder) o12).append(i0);
        o0 = ", displayOrder=";
        ((api.java.lang.StringBuilder) o12).append(o0);
        ((api.java.lang.StringBuilder) o12).append(i1);
        o0 = ", name=";
        ((api.java.lang.StringBuilder) o12).append(o0);
        ((api.java.lang.StringBuilder) o12).append(o2);
        o0 = ", description=";
        ((api.java.lang.StringBuilder) o12).append(o0);
        ((api.java.lang.StringBuilder) o12).append(o3);
        o0 = ", version=";
        ((api.java.lang.StringBuilder) o12).append(o0);
        ((api.java.lang.StringBuilder) o12).append(o4);
        o0 = ", group=";
        ((api.java.lang.StringBuilder) o12).append(o0);
        ((api.java.lang.StringBuilder) o12).append(o5);
        o0 = ", subscriptionUrl=";
        ((api.java.lang.StringBuilder) o12).append(o0);
        ((api.java.lang.StringBuilder) o12).append(o6);
        o0 = ", homepage=";
        ((api.java.lang.StringBuilder) o12).append(o0);
        ((api.java.lang.StringBuilder) o12).append(o7);
        o0 = ", tags=";
        ((api.java.lang.StringBuilder) o12).append(o0);
        ((api.java.lang.StringBuilder) o12).append$2(o8);
        o0 = ", lastTimeDownloaded=";
        ((api.java.lang.StringBuilder) o12).append(o0);
        ((api.java.lang.StringBuilder) o12).append$2(o9);
        o0 = ", enabled=";
        ((api.java.lang.StringBuilder) o12).append(o0);
        ((api.java.lang.StringBuilder) o12).append$2(o10);
        o0 = ", trusted=";
        ((api.java.lang.StringBuilder) o12).append(o0);
        ((api.java.lang.StringBuilder) o12).append$2(o11);
        o0 = ")";
        ((api.java.lang.StringBuilder) o12).append(o0);
        o0 = ((api.java.lang.StringBuilder) o12).$toString();
        return o0;
    }
}
