package lowered.L1;

/** PersistentCustomFirewallRuleBundle_N93_3707ec4543.kt (L1.B) */
public final class PersistentCustomFirewallRuleBundle_N93_3707ec4543 {
    /** LL1/B$a; */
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
        o0 = api.L1.PersistentCustomFirewallRuleBundle_N93_3707ec4543$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.L1.PersistentCustomFirewallRuleBundle_N93_3707ec4543$a) o0).$init(o1);
        api.L1.PersistentCustomFirewallRuleBundle_N93_3707ec4543.n = o0;
        return;
    }

    /** <init>(Ljava/util/List;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;)V */
    public static void initialize(Object self, Object packageNames, Object internetOnCellularIsAllowed, Object internetOnCellularIsAllowedWhenScreenTurnedOff, Object internetOnWiFiIsAllowed, Object internetOnWiFiIsAllowedWhenScreenTurnedOff, Object internetRoamingState) throws Throwable {
        Object o0 = null;
        o0 = "packageNames";
        api.kotlin.jvm.internal.Intrinsics.g(packageNames, o0);
        ((api.java.lang.Object) self).$init();
        ((api.L1.PersistentCustomFirewallRuleBundle_N93_3707ec4543) self).packageNames = packageNames;
        ((api.L1.PersistentCustomFirewallRuleBundle_N93_3707ec4543) self).internetOnCellularIsAllowed = internetOnCellularIsAllowed;
        ((api.L1.PersistentCustomFirewallRuleBundle_N93_3707ec4543) self).internetOnCellularIsAllowedWhenScreenTurnedOff = internetOnCellularIsAllowedWhenScreenTurnedOff;
        ((api.L1.PersistentCustomFirewallRuleBundle_N93_3707ec4543) self).internetOnWiFiIsAllowed = internetOnWiFiIsAllowed;
        ((api.L1.PersistentCustomFirewallRuleBundle_N93_3707ec4543) self).internetOnWiFiIsAllowedWhenScreenTurnedOff = internetOnWiFiIsAllowedWhenScreenTurnedOff;
        ((api.L1.PersistentCustomFirewallRuleBundle_N93_3707ec4543) self).internetRoamingState = internetRoamingState;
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
                    i1 = (other instanceof api.L1.PersistentCustomFirewallRuleBundle_N93_3707ec4543 ? 1 : 0);
                    i2 = 0;
                    o2 = null;
                    if (i1 != 0) { block = 4; continue; }
                case 3:
                    return i2;
                case 4:
                    other = bridge.Runtime.cast(other, api.L1.PersistentCustomFirewallRuleBundle_N93_3707ec4543.class);
                    o1 = ((api.L1.PersistentCustomFirewallRuleBundle_N93_3707ec4543) self).packageNames;
                    o3 = ((api.L1.PersistentCustomFirewallRuleBundle_N93_3707ec4543) other).packageNames;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o3);
                    if (i1 != 0) { block = 6; continue; }
                case 5:
                    return i2;
                case 6:
                    o1 = ((api.L1.PersistentCustomFirewallRuleBundle_N93_3707ec4543) self).internetOnCellularIsAllowed;
                    o3 = ((api.L1.PersistentCustomFirewallRuleBundle_N93_3707ec4543) other).internetOnCellularIsAllowed;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o3);
                    if (i1 != 0) { block = 8; continue; }
                case 7:
                    return i2;
                case 8:
                    o1 = ((api.L1.PersistentCustomFirewallRuleBundle_N93_3707ec4543) self).internetOnCellularIsAllowedWhenScreenTurnedOff;
                    o3 = ((api.L1.PersistentCustomFirewallRuleBundle_N93_3707ec4543) other).internetOnCellularIsAllowedWhenScreenTurnedOff;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o3);
                    if (i1 != 0) { block = 10; continue; }
                case 9:
                    return i2;
                case 10:
                    o1 = ((api.L1.PersistentCustomFirewallRuleBundle_N93_3707ec4543) self).internetOnWiFiIsAllowed;
                    o3 = ((api.L1.PersistentCustomFirewallRuleBundle_N93_3707ec4543) other).internetOnWiFiIsAllowed;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o3);
                    if (i1 != 0) { block = 12; continue; }
                case 11:
                    return i2;
                case 12:
                    o1 = ((api.L1.PersistentCustomFirewallRuleBundle_N93_3707ec4543) self).internetOnWiFiIsAllowedWhenScreenTurnedOff;
                    o3 = ((api.L1.PersistentCustomFirewallRuleBundle_N93_3707ec4543) other).internetOnWiFiIsAllowedWhenScreenTurnedOff;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o3);
                    if (i1 != 0) { block = 14; continue; }
                case 13:
                    return i2;
                case 14:
                    o1 = ((api.L1.PersistentCustomFirewallRuleBundle_N93_3707ec4543) self).internetRoamingState;
                    other = ((api.L1.PersistentCustomFirewallRuleBundle_N93_3707ec4543) other).internetRoamingState;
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
                    o0 = ((api.L1.PersistentCustomFirewallRuleBundle_N93_3707ec4543) self).packageNames;
                    i0 = ((api.java.lang.Object) o0).$hashCode();
                    i0 = i0 * 31;
                    o1 = ((api.L1.PersistentCustomFirewallRuleBundle_N93_3707ec4543) self).internetOnCellularIsAllowed;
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
                    o1 = ((api.L1.PersistentCustomFirewallRuleBundle_N93_3707ec4543) self).internetOnCellularIsAllowedWhenScreenTurnedOff;
                    if (o1 != null) { block = 5; continue; }
                case 4:
                    i1 = i2;
                    block = 6; continue;
                case 5:
                    i1 = ((api.java.lang.Object) o1).$hashCode();
                case 6:
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    o1 = ((api.L1.PersistentCustomFirewallRuleBundle_N93_3707ec4543) self).internetOnWiFiIsAllowed;
                    if (o1 != null) { block = 8; continue; }
                case 7:
                    i1 = i2;
                    block = 9; continue;
                case 8:
                    i1 = ((api.java.lang.Object) o1).$hashCode();
                case 9:
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    o1 = ((api.L1.PersistentCustomFirewallRuleBundle_N93_3707ec4543) self).internetOnWiFiIsAllowedWhenScreenTurnedOff;
                    if (o1 != null) { block = 11; continue; }
                case 10:
                    i1 = i2;
                    block = 12; continue;
                case 11:
                    i1 = ((api.java.lang.Object) o1).$hashCode();
                case 12:
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    o1 = ((api.L1.PersistentCustomFirewallRuleBundle_N93_3707ec4543) self).internetRoamingState;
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
        o1 = ((api.L1.PersistentCustomFirewallRuleBundle_N93_3707ec4543) self).internetOnCellularIsAllowed;
        ((api.c4.SerializedJsonView) view).o(o0, o1);
        o0 = "internetOnCellularIsAllowedWhenScreenTurnedOff";
        o1 = ((api.L1.PersistentCustomFirewallRuleBundle_N93_3707ec4543) self).internetOnCellularIsAllowedWhenScreenTurnedOff;
        ((api.c4.SerializedJsonView) view).o(o0, o1);
        o0 = "internetOnWiFiIsAllowed";
        o1 = ((api.L1.PersistentCustomFirewallRuleBundle_N93_3707ec4543) self).internetOnWiFiIsAllowed;
        ((api.c4.SerializedJsonView) view).o(o0, o1);
        o0 = "internetOnWiFiIsAllowedWhenScreenTurnedOff";
        o1 = ((api.L1.PersistentCustomFirewallRuleBundle_N93_3707ec4543) self).internetOnWiFiIsAllowedWhenScreenTurnedOff;
        ((api.c4.SerializedJsonView) view).o(o0, o1);
        o0 = "internetRoamingState";
        o1 = ((api.L1.PersistentCustomFirewallRuleBundle_N93_3707ec4543) self).internetRoamingState;
        ((api.c4.SerializedJsonView) view).o(o0, o1);
        o0 = ((api.L1.PersistentCustomFirewallRuleBundle_N93_3707ec4543) self).packageNames;
        o1 = api.L1.PersistentCustomFirewallRuleBundle_N93_3707ec4543$b.e;
        o2 = "packageNames";
        ((api.c4.SerializedJsonView) view).h(o2, o0, o1);
        return;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        o0 = ((api.L1.PersistentCustomFirewallRuleBundle_N93_3707ec4543) self).packageNames;
        o1 = ((api.L1.PersistentCustomFirewallRuleBundle_N93_3707ec4543) self).internetOnCellularIsAllowed;
        o2 = ((api.L1.PersistentCustomFirewallRuleBundle_N93_3707ec4543) self).internetOnCellularIsAllowedWhenScreenTurnedOff;
        o3 = ((api.L1.PersistentCustomFirewallRuleBundle_N93_3707ec4543) self).internetOnWiFiIsAllowed;
        o4 = ((api.L1.PersistentCustomFirewallRuleBundle_N93_3707ec4543) self).internetOnWiFiIsAllowedWhenScreenTurnedOff;
        o5 = ((api.L1.PersistentCustomFirewallRuleBundle_N93_3707ec4543) self).internetRoamingState;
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
