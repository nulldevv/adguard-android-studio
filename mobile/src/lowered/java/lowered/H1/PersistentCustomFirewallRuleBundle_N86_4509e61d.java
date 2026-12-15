package lowered.H1;

/** PersistentCustomFirewallRuleBundle_N86_4509e61d.kt (H1.r) */
public final class PersistentCustomFirewallRuleBundle_N86_4509e61d {
    /** LH1/r$a; */
    public static Object n;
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

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.H1.PersistentCustomFirewallRuleBundle_N86_4509e61d$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.H1.PersistentCustomFirewallRuleBundle_N86_4509e61d$a) o0).$init(o1);
        api.H1.PersistentCustomFirewallRuleBundle_N86_4509e61d.n = o0;
        return;
    }

    /** <init>(Ljava/util/List;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;)V */
    public static void initialize(Object self, Object packageNames, Object internetOnCellularIsAllowed, Object internetOnCellularIsAllowedWhenScreenTurnedOff, Object internetOnWiFiIsAllowed, Object internetOnWiFiIsAllowedWhenScreenTurnedOff, Object internetRoamingState) throws Throwable {
        Object o0 = null;
        o0 = "packageNames";
        api.kotlin.jvm.internal.Intrinsics.g(packageNames, o0);
        ((api.java.lang.Object) self).$init();
        ((api.H1.PersistentCustomFirewallRuleBundle_N86_4509e61d) self).packageNames = packageNames;
        ((api.H1.PersistentCustomFirewallRuleBundle_N86_4509e61d) self).internetOnCellularIsAllowed = internetOnCellularIsAllowed;
        ((api.H1.PersistentCustomFirewallRuleBundle_N86_4509e61d) self).internetOnCellularIsAllowedWhenScreenTurnedOff = internetOnCellularIsAllowedWhenScreenTurnedOff;
        ((api.H1.PersistentCustomFirewallRuleBundle_N86_4509e61d) self).internetOnWiFiIsAllowed = internetOnWiFiIsAllowed;
        ((api.H1.PersistentCustomFirewallRuleBundle_N86_4509e61d) self).internetOnWiFiIsAllowedWhenScreenTurnedOff = internetOnWiFiIsAllowedWhenScreenTurnedOff;
        ((api.H1.PersistentCustomFirewallRuleBundle_N86_4509e61d) self).internetRoamingState = internetRoamingState;
        return;
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object other) throws Throwable {
        Object o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    if (self != other) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    i1 = (other instanceof api.H1.PersistentCustomFirewallRuleBundle_N86_4509e61d ? 1 : 0);
                    i2 = 0;
                    o2 = null;
                    if (i1 != 0) { block = 4; continue; }
                case 3:
                    return i2;
                case 4:
                    other = bridge.Runtime.cast(other, api.H1.PersistentCustomFirewallRuleBundle_N86_4509e61d.class);
                    o1 = ((api.H1.PersistentCustomFirewallRuleBundle_N86_4509e61d) self).packageNames;
                    o3 = ((api.H1.PersistentCustomFirewallRuleBundle_N86_4509e61d) other).packageNames;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o3);
                    if (i1 != 0) { block = 6; continue; }
                case 5:
                    return i2;
                case 6:
                    o1 = ((api.H1.PersistentCustomFirewallRuleBundle_N86_4509e61d) self).internetOnCellularIsAllowed;
                    o3 = ((api.H1.PersistentCustomFirewallRuleBundle_N86_4509e61d) other).internetOnCellularIsAllowed;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o3);
                    if (i1 != 0) { block = 8; continue; }
                case 7:
                    return i2;
                case 8:
                    o1 = ((api.H1.PersistentCustomFirewallRuleBundle_N86_4509e61d) self).internetOnCellularIsAllowedWhenScreenTurnedOff;
                    o3 = ((api.H1.PersistentCustomFirewallRuleBundle_N86_4509e61d) other).internetOnCellularIsAllowedWhenScreenTurnedOff;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o3);
                    if (i1 != 0) { block = 10; continue; }
                case 9:
                    return i2;
                case 10:
                    o1 = ((api.H1.PersistentCustomFirewallRuleBundle_N86_4509e61d) self).internetOnWiFiIsAllowed;
                    o3 = ((api.H1.PersistentCustomFirewallRuleBundle_N86_4509e61d) other).internetOnWiFiIsAllowed;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o3);
                    if (i1 != 0) { block = 12; continue; }
                case 11:
                    return i2;
                case 12:
                    o1 = ((api.H1.PersistentCustomFirewallRuleBundle_N86_4509e61d) self).internetOnWiFiIsAllowedWhenScreenTurnedOff;
                    o3 = ((api.H1.PersistentCustomFirewallRuleBundle_N86_4509e61d) other).internetOnWiFiIsAllowedWhenScreenTurnedOff;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o3);
                    if (i1 != 0) { block = 14; continue; }
                case 13:
                    return i2;
                case 14:
                    o1 = ((api.H1.PersistentCustomFirewallRuleBundle_N86_4509e61d) self).internetRoamingState;
                    other = ((api.H1.PersistentCustomFirewallRuleBundle_N86_4509e61d) other).internetRoamingState;
                    iA1 = api.kotlin.jvm.internal.Intrinsics.b(o1, other);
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
                    o0 = ((api.H1.PersistentCustomFirewallRuleBundle_N86_4509e61d) self).packageNames;
                    i0 = ((api.java.lang.Object) o0).$hashCode();
                    i0 = i0 * 31;
                    o1 = ((api.H1.PersistentCustomFirewallRuleBundle_N86_4509e61d) self).internetOnCellularIsAllowed;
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
                    o1 = ((api.H1.PersistentCustomFirewallRuleBundle_N86_4509e61d) self).internetOnCellularIsAllowedWhenScreenTurnedOff;
                    if (o1 != null) { block = 5; continue; }
                case 4:
                    i1 = i2;
                    block = 6; continue;
                case 5:
                    i1 = ((api.java.lang.Object) o1).$hashCode();
                case 6:
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    o1 = ((api.H1.PersistentCustomFirewallRuleBundle_N86_4509e61d) self).internetOnWiFiIsAllowed;
                    if (o1 != null) { block = 8; continue; }
                case 7:
                    i1 = i2;
                    block = 9; continue;
                case 8:
                    i1 = ((api.java.lang.Object) o1).$hashCode();
                case 9:
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    o1 = ((api.H1.PersistentCustomFirewallRuleBundle_N86_4509e61d) self).internetOnWiFiIsAllowedWhenScreenTurnedOff;
                    if (o1 != null) { block = 11; continue; }
                case 10:
                    i1 = i2;
                    block = 12; continue;
                case 11:
                    i1 = ((api.java.lang.Object) o1).$hashCode();
                case 12:
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    o1 = ((api.H1.PersistentCustomFirewallRuleBundle_N86_4509e61d) self).internetRoamingState;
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
    public static void serialize(Object self, Object view) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = "view";
        api.kotlin.jvm.internal.Intrinsics.g(view, o0);
        o0 = "internetOnCellularIsAllowed";
        o1 = ((api.H1.PersistentCustomFirewallRuleBundle_N86_4509e61d) self).internetOnCellularIsAllowed;
        ((api.c4.SerializedJsonView) view).o(o0, o1);
        o0 = "internetOnCellularIsAllowedWhenScreenTurnedOff";
        o1 = ((api.H1.PersistentCustomFirewallRuleBundle_N86_4509e61d) self).internetOnCellularIsAllowedWhenScreenTurnedOff;
        ((api.c4.SerializedJsonView) view).o(o0, o1);
        o0 = "internetOnWiFiIsAllowed";
        o1 = ((api.H1.PersistentCustomFirewallRuleBundle_N86_4509e61d) self).internetOnWiFiIsAllowed;
        ((api.c4.SerializedJsonView) view).o(o0, o1);
        o0 = "internetOnWiFiIsAllowedWhenScreenTurnedOff";
        o1 = ((api.H1.PersistentCustomFirewallRuleBundle_N86_4509e61d) self).internetOnWiFiIsAllowedWhenScreenTurnedOff;
        ((api.c4.SerializedJsonView) view).o(o0, o1);
        o0 = "internetRoamingState";
        o1 = ((api.H1.PersistentCustomFirewallRuleBundle_N86_4509e61d) self).internetRoamingState;
        ((api.c4.SerializedJsonView) view).o(o0, o1);
        o0 = ((api.H1.PersistentCustomFirewallRuleBundle_N86_4509e61d) self).packageNames;
        o1 = api.H1.PersistentCustomFirewallRuleBundle_N86_4509e61d$b.e;
        o2 = "packageNames";
        ((api.c4.SerializedJsonView) view).h(o2, o0, o1);
        return;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        o0 = ((api.H1.PersistentCustomFirewallRuleBundle_N86_4509e61d) self).packageNames;
        o1 = ((api.H1.PersistentCustomFirewallRuleBundle_N86_4509e61d) self).internetOnCellularIsAllowed;
        o2 = ((api.H1.PersistentCustomFirewallRuleBundle_N86_4509e61d) self).internetOnCellularIsAllowedWhenScreenTurnedOff;
        o3 = ((api.H1.PersistentCustomFirewallRuleBundle_N86_4509e61d) self).internetOnWiFiIsAllowed;
        o4 = ((api.H1.PersistentCustomFirewallRuleBundle_N86_4509e61d) self).internetOnWiFiIsAllowedWhenScreenTurnedOff;
        o5 = ((api.H1.PersistentCustomFirewallRuleBundle_N86_4509e61d) self).internetRoamingState;
        o6 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o6).$init();
        o7 = "PersistentCustomFirewallRuleBundle_N86_4509e61d(packageNames=";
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
