package lowered.L1;

/** L1.M */
public final class M {
    /** LL1/M$a; */
    public static Object n;
    public String e;
    public String i;
    /** Ljava/lang/Boolean; */
    public Object j;
    public String k;
    public String l;
    /** Ljava/lang/Long; */
    public Object m;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.L1.M$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.L1.M$a) o0).$init(o1);
        api.L1.M.n = o0;
        return;
    }

    /** <init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.L1.M) self).e = arg1;
        ((api.L1.M) self).i = arg2;
        ((api.L1.M) self).j = arg3;
        ((api.L1.M) self).k = arg4;
        ((api.L1.M) self).l = arg5;
        ((api.L1.M) self).m = arg6;
        return;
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
                    i1 = (arg1 instanceof api.L1.M ? 1 : 0);
                    i2 = 0;
                    o2 = null;
                    if (i1 != 0) { block = 4; continue; }
                case 3:
                    return i2;
                case 4:
                    arg1 = bridge.Runtime.cast(arg1, api.L1.M.class);
                    o1 = ((api.L1.M) self).e;
                    o3 = ((api.L1.M) arg1).e;
                    i1 = api.kotlin.jvm.internal.p.b(o1, o3);
                    if (i1 != 0) { block = 6; continue; }
                case 5:
                    return i2;
                case 6:
                    o1 = ((api.L1.M) self).i;
                    o3 = ((api.L1.M) arg1).i;
                    i1 = api.kotlin.jvm.internal.p.b(o1, o3);
                    if (i1 != 0) { block = 8; continue; }
                case 7:
                    return i2;
                case 8:
                    o1 = ((api.L1.M) self).j;
                    o3 = ((api.L1.M) arg1).j;
                    i1 = api.kotlin.jvm.internal.p.b(o1, o3);
                    if (i1 != 0) { block = 10; continue; }
                case 9:
                    return i2;
                case 10:
                    o1 = ((api.L1.M) self).k;
                    o3 = ((api.L1.M) arg1).k;
                    i1 = api.kotlin.jvm.internal.p.b(o1, o3);
                    if (i1 != 0) { block = 12; continue; }
                case 11:
                    return i2;
                case 12:
                    o1 = ((api.L1.M) self).l;
                    o3 = ((api.L1.M) arg1).l;
                    i1 = api.kotlin.jvm.internal.p.b(o1, o3);
                    if (i1 != 0) { block = 14; continue; }
                case 13:
                    return i2;
                case 14:
                    o1 = ((api.L1.M) self).m;
                    arg1 = ((api.L1.M) arg1).m;
                    iA1 = api.kotlin.jvm.internal.p.b(o1, arg1);
                    if (iA1 != 0) { block = 16; continue; }
                case 15:
                    return i2;
                case 16:
                    return i0;
            }
        }
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.L1.M) self).e;
                    i1 = 0;
                    o1 = null;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i0 = i1;
                    block = 3; continue;
                case 2:
                    i0 = ((api.java.lang.String) o0).$hashCode();
                case 3:
                    i0 = i0 * 31;
                    o2 = ((api.L1.M) self).i;
                    if (o2 != null) { block = 5; continue; }
                case 4:
                    i2 = i1;
                    block = 6; continue;
                case 5:
                    i2 = ((api.java.lang.String) o2).$hashCode();
                case 6:
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    o2 = ((api.L1.M) self).j;
                    if (o2 != null) { block = 8; continue; }
                case 7:
                    i2 = i1;
                    block = 9; continue;
                case 8:
                    i2 = ((api.java.lang.Object) o2).$hashCode();
                case 9:
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    o2 = ((api.L1.M) self).k;
                    if (o2 != null) { block = 11; continue; }
                case 10:
                    i2 = i1;
                    block = 12; continue;
                case 11:
                    i2 = ((api.java.lang.String) o2).$hashCode();
                case 12:
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    o2 = ((api.L1.M) self).l;
                    if (o2 != null) { block = 14; continue; }
                case 13:
                    i2 = i1;
                    block = 15; continue;
                case 14:
                    i2 = ((api.java.lang.String) o2).$hashCode();
                case 15:
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    o2 = ((api.L1.M) self).m;
                    if (o2 != null) { block = 17; continue; }
                case 16:
                    block = 18; continue;
                case 17:
                    i1 = ((api.java.lang.Object) o2).$hashCode();
                case 18:
                    i0 = i0 + i1;
                    return i0;
            }
        }
    }

    /** serialize(Lc4/b;)V */
    public static void serialize(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "view";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "name";
        o1 = ((api.L1.M) self).e;
        ((api.c4.b) arg1).e(o0, o1);
        o0 = "url";
        o1 = ((api.L1.M) self).i;
        ((api.c4.b) arg1).e(o0, o1);
        o0 = "enabled";
        o1 = ((api.L1.M) self).j;
        ((api.c4.b) arg1).o(o0, o1);
        o0 = "sourcePath";
        o1 = ((api.L1.M) self).k;
        ((api.c4.b) arg1).e(o0, o1);
        o0 = "metaPath";
        o1 = ((api.L1.M) self).l;
        ((api.c4.b) arg1).e(o0, o1);
        o0 = "lastUpdateTime";
        o1 = ((api.L1.M) self).m;
        ((api.c4.b) arg1).f(o0, o1);
        return;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        o0 = ((api.L1.M) self).e;
        o1 = ((api.L1.M) self).i;
        o2 = ((api.L1.M) self).j;
        o3 = ((api.L1.M) self).k;
        o4 = ((api.L1.M) self).l;
        o5 = ((api.L1.M) self).m;
        o6 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o6).$init();
        o7 = "UserscriptInfo_N93_3707ec4543(name=";
        ((api.java.lang.StringBuilder) o6).append(o7);
        ((api.java.lang.StringBuilder) o6).append(o0);
        o0 = ", url=";
        ((api.java.lang.StringBuilder) o6).append(o0);
        ((api.java.lang.StringBuilder) o6).append(o1);
        o0 = ", enabled=";
        ((api.java.lang.StringBuilder) o6).append(o0);
        ((api.java.lang.StringBuilder) o6).append$2(o2);
        o0 = ", sourcePath=";
        ((api.java.lang.StringBuilder) o6).append(o0);
        ((api.java.lang.StringBuilder) o6).append(o3);
        o0 = ", metaPath=";
        ((api.java.lang.StringBuilder) o6).append(o0);
        ((api.java.lang.StringBuilder) o6).append(o4);
        o0 = ", lastUpdateTime=";
        ((api.java.lang.StringBuilder) o6).append(o0);
        ((api.java.lang.StringBuilder) o6).append$2(o5);
        o0 = ")";
        ((api.java.lang.StringBuilder) o6).append(o0);
        o0 = ((api.java.lang.StringBuilder) o6).$toString();
        return o0;
    }
}
