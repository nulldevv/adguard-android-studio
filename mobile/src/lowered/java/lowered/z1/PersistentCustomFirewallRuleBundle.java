package lowered.z1;

/** PersistentCustomFirewallRuleBundle.kt (z1.l) */
public final class PersistentCustomFirewallRuleBundle {
    /** Ljava/util/List; */
    public Object packageNames;
    /** Ljava/lang/Boolean; */
    public Object internetOnCellularIsAllowed;
    /** Ljava/lang/Boolean; */
    public Object internetOnCellularIsAllowedWhenScreenTurnedOff;
    /** Ljava/lang/Boolean; */
    public Object internetOnWiFiIsAllowed;
    /** Ljava/lang/Boolean; */
    public Object internetOnWiFiIsAllowedWhenScreenTurnedOff;
    /** Ljava/lang/Boolean; */
    public Object internetRoamingState;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o8 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0;
        i7 = 63;
        i8 = 0;
        o8 = null;
        i1 = 0;
        o1 = null;
        i2 = 0;
        o2 = null;
        i3 = 0;
        o3 = null;
        i4 = 0;
        o4 = null;
        i5 = 0;
        o5 = null;
        i6 = 0;
        o6 = null;
        o0 = self;
        ((api.z1.PersistentCustomFirewallRuleBundle) o0).$init(o1, o2, o3, o4, o5, o6, i7, o8);
        return;
    }

    /** <init>(Ljava/util/List;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;)V */
    public static void initialize$2(Object self, Object packageNames, Object internetOnCellularIsAllowed, Object internetOnCellularIsAllowedWhenScreenTurnedOff, Object internetOnWiFiIsAllowed, Object internetOnWiFiIsAllowedWhenScreenTurnedOff, Object internetRoamingState) throws Throwable {
        Object o0 = null;
        o0 = "packageNames";
        api.kotlin.jvm.internal.Intrinsics.g(packageNames, o0);
        ((api.java.lang.Object) self).$init();
        ((api.z1.PersistentCustomFirewallRuleBundle) self).packageNames = packageNames;
        ((api.z1.PersistentCustomFirewallRuleBundle) self).internetOnCellularIsAllowed = internetOnCellularIsAllowed;
        ((api.z1.PersistentCustomFirewallRuleBundle) self).internetOnCellularIsAllowedWhenScreenTurnedOff = internetOnCellularIsAllowedWhenScreenTurnedOff;
        ((api.z1.PersistentCustomFirewallRuleBundle) self).internetOnWiFiIsAllowed = internetOnWiFiIsAllowed;
        ((api.z1.PersistentCustomFirewallRuleBundle) self).internetOnWiFiIsAllowedWhenScreenTurnedOff = internetOnWiFiIsAllowedWhenScreenTurnedOff;
        ((api.z1.PersistentCustomFirewallRuleBundle) self).internetRoamingState = internetRoamingState;
        return;
    }

    /** <init>(Ljava/util/List;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;ILkotlin/jvm/internal/h;)V */
    public static void initialize$3(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6, int arg7, Object arg8) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, oA7 = null;
        int i0 = 0, iA2 = 0, iA8 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA8 = arg7 & 1;
                    if (iA8 == 0) { block = 2; continue; }
                case 1:
                    arg1 = api.f7.q.m();
                case 2:
                    iA8 = arg7 & 2;
                    i0 = 0;
                    o0 = null;
                    if (iA8 == 0) { block = 4; continue; }
                case 3:
                    arg8 = o0;
                    block = 5; continue;
                case 4:
                    arg8 = arg2;
                case 5:
                    iA2 = arg7 & 4;
                    if (iA2 == 0) { block = 7; continue; }
                case 6:
                    o1 = o0;
                    block = 8; continue;
                case 7:
                    o1 = arg3;
                case 8:
                    iA2 = arg7 & 8;
                    if (iA2 == 0) { block = 10; continue; }
                case 9:
                    o2 = o0;
                    block = 11; continue;
                case 10:
                    o2 = arg4;
                case 11:
                    iA2 = arg7 & 16;
                    if (iA2 == 0) { block = 13; continue; }
                case 12:
                    o3 = o0;
                    block = 14; continue;
                case 13:
                    o3 = arg5;
                case 14:
                    iA2 = arg7 & 32;
                    if (iA2 == 0) { block = 16; continue; }
                case 15:
                    block = 17; continue;
                case 16:
                    o0 = arg6;
                case 17:
                    arg2 = self;
                    arg3 = arg1;
                    arg4 = arg8;
                    arg5 = o1;
                    arg6 = o2;
                    oA7 = o3;
                    arg8 = o0;
                    ((api.z1.PersistentCustomFirewallRuleBundle) arg2).$init(arg3, arg4, arg5, arg6, oA7, arg8);
                    return;
            }
        }
    }

    /** a(Lc4/a;)Ljava/lang/Object; */
    public static Object a(Object self, Object arg1) throws Throwable {
        arg1 = ((api.z1.PersistentCustomFirewallRuleBundle) self).b(arg1);
        return arg1;
    }

    /** b(Lc4/a;)Lz1/l; */
    public static Object b(Object self, Object view) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "view";
                    api.kotlin.jvm.internal.Intrinsics.g(view, o0);
                    o0 = "internetOnCellularIsAllowed";
                    o3 = ((api.c4.DeserializedJsonView) view).g(o0);
                    o0 = "internetOnCellularIsAllowedWhenScreenTurnedOff";
                    o4 = ((api.c4.DeserializedJsonView) view).g(o0);
                    o0 = "internetOnWiFiIsAllowed";
                    o5 = ((api.c4.DeserializedJsonView) view).g(o0);
                    o0 = "internetOnWiFiIsAllowedWhenScreenTurnedOff";
                    o6 = ((api.c4.DeserializedJsonView) view).g(o0);
                    o0 = "internetRoamingState";
                    o7 = ((api.c4.DeserializedJsonView) view).g(o0);
                    o0 = "packageNames";
                    o1 = api.z1.PersistentCustomFirewallRuleBundle$a.e;
                    view = ((api.c4.DeserializedJsonView) view).m(o0, o1);
                    if (view == null) { block = 3; continue; }
                case 1:
                    view = api.f7.q.i0(view);
                    if (view == null) { block = 3; continue; }
                case 2:
                    o2 = view;
                    block = 4; continue;
                case 3:
                    view = api.f7.q.m();
                    block = 2; continue;
                case 4:
                    view = api.z1.PersistentCustomFirewallRuleBundle.$allocate();
                    o1 = view;
                    ((api.z1.PersistentCustomFirewallRuleBundle) o1).$init(o2, o3, o4, o5, o6, o7);
                    return view;
            }
        }
    }

    /** c()Ljava/lang/Boolean; */
    public static Object getInternetOnCellularIsAllowed(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.z1.PersistentCustomFirewallRuleBundle) self).internetOnCellularIsAllowed;
        return o0;
    }

    /** d()Ljava/lang/Boolean; */
    public static Object getInternetOnCellularIsAllowedWhenScreenTurnedOff(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.z1.PersistentCustomFirewallRuleBundle) self).internetOnCellularIsAllowedWhenScreenTurnedOff;
        return o0;
    }

    /** e()Ljava/lang/Boolean; */
    public static Object getInternetOnWiFiIsAllowed(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.z1.PersistentCustomFirewallRuleBundle) self).internetOnWiFiIsAllowed;
        return o0;
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object other) throws Throwable {
        Object o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i4 = 0, i5 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    if (self != other) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    i1 = (other instanceof api.z1.PersistentCustomFirewallRuleBundle ? 1 : 0);
                    i2 = 0;
                    o2 = null;
                    if (i1 != 0) { block = 4; continue; }
                case 3:
                    return i2;
                case 4:
                    o1 = ((api.z1.PersistentCustomFirewallRuleBundle) self).packageNames;
                    other = bridge.Runtime.cast(other, api.z1.PersistentCustomFirewallRuleBundle.class);
                    o3 = ((api.z1.PersistentCustomFirewallRuleBundle) other).packageNames;
                    if (o1 != null) { block = 7; continue; }
                case 5:
                    if (o3 != null) { block = 7; continue; }
                case 6:
                    block = 17; continue;
                case 7:
                    if (o1 == null) { block = 28; continue; }
                case 8:
                    if (o3 != null) { block = 10; continue; }
                case 9:
                    block = 28; continue;
                case 10:
                    i4 = ((api.java.util.Collection) o1).size();
                    i5 = ((api.java.util.Collection) o3).size();
                    if (i4 == i5) { block = 12; continue; }
                case 11:
                    block = 28; continue;
                case 12:
                    o1 = api.f7.q.b1(o1);
                    o3 = ((api.java.util.Collection) o3).iterator();
                case 13:
                    i4 = ((api.java.util.Iterator) o3).hasNext();
                    if (i4 == 0) { block = 17; continue; }
                case 14:
                    o4 = ((api.java.util.Iterator) o3).next();
                    i5 = ((api.java.util.List) o1).contains(o4);
                    if (i5 != 0) { block = 16; continue; }
                case 15:
                    block = 28; continue;
                case 16:
                    ((api.java.util.List) o1).remove(o4);
                    block = 13; continue;
                case 17:
                    o1 = ((api.z1.PersistentCustomFirewallRuleBundle) self).internetOnCellularIsAllowed;
                    o3 = ((api.z1.PersistentCustomFirewallRuleBundle) other).internetOnCellularIsAllowed;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o3);
                    if (i1 != 0) { block = 19; continue; }
                case 18:
                    return i2;
                case 19:
                    o1 = ((api.z1.PersistentCustomFirewallRuleBundle) self).internetOnCellularIsAllowedWhenScreenTurnedOff;
                    o3 = ((api.z1.PersistentCustomFirewallRuleBundle) other).internetOnCellularIsAllowedWhenScreenTurnedOff;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o3);
                    if (i1 != 0) { block = 21; continue; }
                case 20:
                    return i2;
                case 21:
                    o1 = ((api.z1.PersistentCustomFirewallRuleBundle) self).internetOnWiFiIsAllowed;
                    o3 = ((api.z1.PersistentCustomFirewallRuleBundle) other).internetOnWiFiIsAllowed;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o3);
                    if (i1 != 0) { block = 23; continue; }
                case 22:
                    return i2;
                case 23:
                    o1 = ((api.z1.PersistentCustomFirewallRuleBundle) self).internetOnWiFiIsAllowedWhenScreenTurnedOff;
                    o3 = ((api.z1.PersistentCustomFirewallRuleBundle) other).internetOnWiFiIsAllowedWhenScreenTurnedOff;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o3);
                    if (i1 != 0) { block = 25; continue; }
                case 24:
                    return i2;
                case 25:
                    o1 = ((api.z1.PersistentCustomFirewallRuleBundle) self).internetRoamingState;
                    other = ((api.z1.PersistentCustomFirewallRuleBundle) other).internetRoamingState;
                    iA1 = api.kotlin.jvm.internal.Intrinsics.b(o1, other);
                    if (iA1 != 0) { block = 27; continue; }
                case 26:
                    return i2;
                case 27:
                    return i0;
                case 28:
                    return i2;
            }
        }
    }

    /** f()Ljava/lang/Boolean; */
    public static Object getInternetOnWiFiIsAllowedWhenScreenTurnedOff(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.z1.PersistentCustomFirewallRuleBundle) self).internetOnWiFiIsAllowedWhenScreenTurnedOff;
        return o0;
    }

    /** g()Ljava/lang/Boolean; */
    public static Object getInternetRoamingState(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.z1.PersistentCustomFirewallRuleBundle) self).internetRoamingState;
        return o0;
    }

    /** h()Ljava/util/List; */
    public static Object getPackageNames(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.z1.PersistentCustomFirewallRuleBundle) self).packageNames;
        return o0;
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.z1.PersistentCustomFirewallRuleBundle) self).packageNames;
                    o0 = api.f7.q.d1(o0);
                    i0 = ((api.java.lang.Object) o0).$hashCode();
                    i0 = i0 * 31;
                    o1 = ((api.z1.PersistentCustomFirewallRuleBundle) self).internetOnCellularIsAllowed;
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
                    o1 = ((api.z1.PersistentCustomFirewallRuleBundle) self).internetOnCellularIsAllowedWhenScreenTurnedOff;
                    if (o1 == null) { block = 5; continue; }
                case 4:
                    i1 = ((api.java.lang.Object) o1).$hashCode();
                    block = 6; continue;
                case 5:
                    i1 = i2;
                case 6:
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    o1 = ((api.z1.PersistentCustomFirewallRuleBundle) self).internetOnWiFiIsAllowed;
                    if (o1 == null) { block = 8; continue; }
                case 7:
                    i1 = ((api.java.lang.Object) o1).$hashCode();
                    block = 9; continue;
                case 8:
                    i1 = i2;
                case 9:
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    o1 = ((api.z1.PersistentCustomFirewallRuleBundle) self).internetOnWiFiIsAllowedWhenScreenTurnedOff;
                    if (o1 == null) { block = 11; continue; }
                case 10:
                    i1 = ((api.java.lang.Object) o1).$hashCode();
                    block = 12; continue;
                case 11:
                    i1 = i2;
                case 12:
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    o1 = ((api.z1.PersistentCustomFirewallRuleBundle) self).internetRoamingState;
                    if (o1 == null) { block = 14; continue; }
                case 13:
                    i2 = ((api.java.lang.Object) o1).$hashCode();
                case 14:
                    i0 = i0 + i2;
                    return i0;
            }
        }
    }

    /** i(Ljava/lang/Boolean;)V */
    public static void setInternetOnCellularIsAllowed(Object self, Object arg1) throws Throwable {
        ((api.z1.PersistentCustomFirewallRuleBundle) self).internetOnCellularIsAllowed = arg1;
        return;
    }

    /** j(Ljava/lang/Boolean;)V */
    public static void setInternetOnCellularIsAllowedWhenScreenTurnedOff(Object self, Object arg1) throws Throwable {
        ((api.z1.PersistentCustomFirewallRuleBundle) self).internetOnCellularIsAllowedWhenScreenTurnedOff = arg1;
        return;
    }

    /** k(Ljava/lang/Boolean;)V */
    public static void setInternetOnWiFiIsAllowed(Object self, Object arg1) throws Throwable {
        ((api.z1.PersistentCustomFirewallRuleBundle) self).internetOnWiFiIsAllowed = arg1;
        return;
    }

    /** l(Ljava/lang/Boolean;)V */
    public static void setInternetOnWiFiIsAllowedWhenScreenTurnedOff(Object self, Object arg1) throws Throwable {
        ((api.z1.PersistentCustomFirewallRuleBundle) self).internetOnWiFiIsAllowedWhenScreenTurnedOff = arg1;
        return;
    }

    /** m(Ljava/lang/Boolean;)V */
    public static void setInternetRoamingState(Object self, Object arg1) throws Throwable {
        ((api.z1.PersistentCustomFirewallRuleBundle) self).internetRoamingState = arg1;
        return;
    }

    /** n(Ljava/util/List;)V */
    public static void setPackageNames(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "<set-?>";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        ((api.z1.PersistentCustomFirewallRuleBundle) self).packageNames = arg1;
        return;
    }

    /** serialize(Lc4/b;)V */
    public static void serialize(Object self, Object view) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = "view";
        api.kotlin.jvm.internal.Intrinsics.g(view, o0);
        o0 = ((api.z1.PersistentCustomFirewallRuleBundle) self).packageNames;
        o1 = api.z1.PersistentCustomFirewallRuleBundle$b.e;
        o2 = "packageNames";
        ((api.c4.SerializedJsonView) view).h(o2, o0, o1);
        o0 = "internetOnCellularIsAllowed";
        o1 = ((api.z1.PersistentCustomFirewallRuleBundle) self).internetOnCellularIsAllowed;
        ((api.c4.SerializedJsonView) view).o(o0, o1);
        o0 = "internetOnCellularIsAllowedWhenScreenTurnedOff";
        o1 = ((api.z1.PersistentCustomFirewallRuleBundle) self).internetOnCellularIsAllowedWhenScreenTurnedOff;
        ((api.c4.SerializedJsonView) view).o(o0, o1);
        o0 = "internetOnWiFiIsAllowed";
        o1 = ((api.z1.PersistentCustomFirewallRuleBundle) self).internetOnWiFiIsAllowed;
        ((api.c4.SerializedJsonView) view).o(o0, o1);
        o0 = "internetOnWiFiIsAllowedWhenScreenTurnedOff";
        o1 = ((api.z1.PersistentCustomFirewallRuleBundle) self).internetOnWiFiIsAllowedWhenScreenTurnedOff;
        ((api.c4.SerializedJsonView) view).o(o0, o1);
        o0 = "internetRoamingState";
        o1 = ((api.z1.PersistentCustomFirewallRuleBundle) self).internetRoamingState;
        ((api.c4.SerializedJsonView) view).o(o0, o1);
        return;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        o0 = ((api.z1.PersistentCustomFirewallRuleBundle) self).packageNames;
        o1 = ((api.z1.PersistentCustomFirewallRuleBundle) self).internetOnCellularIsAllowed;
        o2 = ((api.z1.PersistentCustomFirewallRuleBundle) self).internetOnCellularIsAllowedWhenScreenTurnedOff;
        o3 = ((api.z1.PersistentCustomFirewallRuleBundle) self).internetOnWiFiIsAllowed;
        o4 = ((api.z1.PersistentCustomFirewallRuleBundle) self).internetOnWiFiIsAllowedWhenScreenTurnedOff;
        o5 = ((api.z1.PersistentCustomFirewallRuleBundle) self).internetRoamingState;
        o6 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o6).$init();
        o7 = "PersistentCustomFirewallRuleBundle(packageNames=";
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
