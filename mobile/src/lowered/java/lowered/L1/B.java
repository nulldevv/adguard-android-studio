package lowered.L1;

/** L1.B */
public final class B {
    /** LL1/B$a; */
    public static Object n;
    /** Ljava/util/List; */
    public Object e;
    /** Ljava/lang/Boolean; */
    public Object i;
    /** Ljava/lang/Boolean; */
    public Object j;
    /** Ljava/lang/Boolean; */
    public Object k;
    /** Ljava/lang/Boolean; */
    public Object l;
    /** Ljava/lang/Boolean; */
    public Object m;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.L1.B$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.L1.B$a) o0).$init(o1);
        api.L1.B.n = o0;
        return;
    }

    /** <init>(Ljava/util/List;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6) throws Throwable {
        Object o0 = null;
        o0 = "packageNames";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        ((api.java.lang.Object) self).$init();
        ((api.L1.B) self).e = arg1;
        ((api.L1.B) self).i = arg2;
        ((api.L1.B) self).j = arg3;
        ((api.L1.B) self).k = arg4;
        ((api.L1.B) self).l = arg5;
        ((api.L1.B) self).m = arg6;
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
                    i1 = (arg1 instanceof api.L1.B ? 1 : 0);
                    i2 = 0;
                    o2 = null;
                    if (i1 != 0) { block = 4; continue; }
                case 3:
                    return i2;
                case 4:
                    arg1 = bridge.Runtime.cast(arg1, api.L1.B.class);
                    o1 = ((api.L1.B) self).e;
                    o3 = ((api.L1.B) arg1).e;
                    i1 = api.kotlin.jvm.internal.p.b(o1, o3);
                    if (i1 != 0) { block = 6; continue; }
                case 5:
                    return i2;
                case 6:
                    o1 = ((api.L1.B) self).i;
                    o3 = ((api.L1.B) arg1).i;
                    i1 = api.kotlin.jvm.internal.p.b(o1, o3);
                    if (i1 != 0) { block = 8; continue; }
                case 7:
                    return i2;
                case 8:
                    o1 = ((api.L1.B) self).j;
                    o3 = ((api.L1.B) arg1).j;
                    i1 = api.kotlin.jvm.internal.p.b(o1, o3);
                    if (i1 != 0) { block = 10; continue; }
                case 9:
                    return i2;
                case 10:
                    o1 = ((api.L1.B) self).k;
                    o3 = ((api.L1.B) arg1).k;
                    i1 = api.kotlin.jvm.internal.p.b(o1, o3);
                    if (i1 != 0) { block = 12; continue; }
                case 11:
                    return i2;
                case 12:
                    o1 = ((api.L1.B) self).l;
                    o3 = ((api.L1.B) arg1).l;
                    i1 = api.kotlin.jvm.internal.p.b(o1, o3);
                    if (i1 != 0) { block = 14; continue; }
                case 13:
                    return i2;
                case 14:
                    o1 = ((api.L1.B) self).m;
                    arg1 = ((api.L1.B) arg1).m;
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
                    o0 = ((api.L1.B) self).e;
                    i0 = ((api.java.lang.Object) o0).$hashCode();
                    i0 = i0 * 31;
                    o1 = ((api.L1.B) self).i;
                    i2 = 0;
                    o2 = null;
                    if (o1 != null) { block = 2; continue; }
                case 1:
                    i1 = i2;
                    block = 3; continue;
                case 2:
                    i1 = ((api.java.lang.Object) o1).$hashCode();
                case 3:
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    o1 = ((api.L1.B) self).j;
                    if (o1 != null) { block = 5; continue; }
                case 4:
                    i1 = i2;
                    block = 6; continue;
                case 5:
                    i1 = ((api.java.lang.Object) o1).$hashCode();
                case 6:
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    o1 = ((api.L1.B) self).k;
                    if (o1 != null) { block = 8; continue; }
                case 7:
                    i1 = i2;
                    block = 9; continue;
                case 8:
                    i1 = ((api.java.lang.Object) o1).$hashCode();
                case 9:
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    o1 = ((api.L1.B) self).l;
                    if (o1 != null) { block = 11; continue; }
                case 10:
                    i1 = i2;
                    block = 12; continue;
                case 11:
                    i1 = ((api.java.lang.Object) o1).$hashCode();
                case 12:
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    o1 = ((api.L1.B) self).m;
                    if (o1 != null) { block = 14; continue; }
                case 13:
                    block = 15; continue;
                case 14:
                    i2 = ((api.java.lang.Object) o1).$hashCode();
                case 15:
                    i0 = i0 + i2;
                    return i0;
            }
        }
    }

    /** serialize(Lc4/b;)V */
    public static void serialize(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = "view";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "internetOnCellularIsAllowed";
        o1 = ((api.L1.B) self).i;
        ((api.c4.b) arg1).o(o0, o1);
        o0 = "internetOnCellularIsAllowedWhenScreenTurnedOff";
        o1 = ((api.L1.B) self).j;
        ((api.c4.b) arg1).o(o0, o1);
        o0 = "internetOnWiFiIsAllowed";
        o1 = ((api.L1.B) self).k;
        ((api.c4.b) arg1).o(o0, o1);
        o0 = "internetOnWiFiIsAllowedWhenScreenTurnedOff";
        o1 = ((api.L1.B) self).l;
        ((api.c4.b) arg1).o(o0, o1);
        o0 = "internetRoamingState";
        o1 = ((api.L1.B) self).m;
        ((api.c4.b) arg1).o(o0, o1);
        o0 = ((api.L1.B) self).e;
        o1 = api.L1.B$b.e;
        o2 = "packageNames";
        ((api.c4.b) arg1).h(o2, o0, o1);
        return;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        o0 = ((api.L1.B) self).e;
        o1 = ((api.L1.B) self).i;
        o2 = ((api.L1.B) self).j;
        o3 = ((api.L1.B) self).k;
        o4 = ((api.L1.B) self).l;
        o5 = ((api.L1.B) self).m;
        o6 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o6).$init();
        o7 = "PersistentCustomFirewallRuleBundle_N93_3707ec4543(packageNames=";
        ((api.java.lang.StringBuilder) o6).append(o7);
        ((api.java.lang.StringBuilder) o6).append$2(o0);
        o0 = ", internetOnCellularIsAllowed=";
        ((api.java.lang.StringBuilder) o6).append(o0);
        ((api.java.lang.StringBuilder) o6).append$2(o1);
        o0 = ", internetOnCellularIsAllowedWhenScreenTurnedOff=";
        ((api.java.lang.StringBuilder) o6).append(o0);
        ((api.java.lang.StringBuilder) o6).append$2(o2);
        o0 = ", internetOnWiFiIsAllowed=";
        ((api.java.lang.StringBuilder) o6).append(o0);
        ((api.java.lang.StringBuilder) o6).append$2(o3);
        o0 = ", internetOnWiFiIsAllowedWhenScreenTurnedOff=";
        ((api.java.lang.StringBuilder) o6).append(o0);
        ((api.java.lang.StringBuilder) o6).append$2(o4);
        o0 = ", internetRoamingState=";
        ((api.java.lang.StringBuilder) o6).append(o0);
        ((api.java.lang.StringBuilder) o6).append$2(o5);
        o0 = ")";
        ((api.java.lang.StringBuilder) o6).append(o0);
        o0 = ((api.java.lang.StringBuilder) o6).$toString();
        return o0;
    }
}
