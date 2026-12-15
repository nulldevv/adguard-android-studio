package lowered.T;

/** FirewallSettingsImpExData.kt (T.a) */
public final class FirewallSettingsImpExData {
    /** LT/a$a; */
    public static Object o;
    /** Ljava/lang/Boolean; */
    public Object enabled;
    /** Ljava/lang/Boolean; */
    public Object globalRuleEnabled;
    /** Ljava/lang/Boolean; */
    public Object customRulesEnabled;
    /** LF/B; */
    public Object globalRule;
    /** Ljava/util/List; */
    public Object customRules;
    /** Ljava/lang/Boolean; */
    public Object notificationsEnabled;
    /** Ljava/util/List; */
    public Object firewallNotificationRules;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.T.FirewallSettingsImpExData$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.T.FirewallSettingsImpExData$a) o0).$init(o1);
        api.T.FirewallSettingsImpExData.o = o0;
        return;
    }

    /** <init>(Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;LF/B;Ljava/util/List;Ljava/lang/Boolean;Ljava/util/List;)V */
    public static void initialize(Object self, Object enabled, Object globalRuleEnabled, Object customRulesEnabled, Object globalRule, Object customRules, Object notificationsEnabled, Object firewallNotificationRules) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.T.FirewallSettingsImpExData) self).enabled = enabled;
        ((api.T.FirewallSettingsImpExData) self).globalRuleEnabled = globalRuleEnabled;
        ((api.T.FirewallSettingsImpExData) self).customRulesEnabled = customRulesEnabled;
        ((api.T.FirewallSettingsImpExData) self).globalRule = globalRule;
        ((api.T.FirewallSettingsImpExData) self).customRules = customRules;
        ((api.T.FirewallSettingsImpExData) self).notificationsEnabled = notificationsEnabled;
        ((api.T.FirewallSettingsImpExData) self).firewallNotificationRules = firewallNotificationRules;
        return;
    }

    /** a(Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;LF/B;Ljava/util/List;Ljava/lang/Boolean;Ljava/util/List;)LT/a; */
    public static Object a(Object self, Object enabled, Object globalRuleEnabled, Object customRulesEnabled, Object globalRule, Object customRules, Object notificationsEnabled, Object firewallNotificationRules) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null;
        o8 = api.T.FirewallSettingsImpExData.$allocate();
        o0 = o8;
        o1 = enabled;
        o2 = globalRuleEnabled;
        o3 = customRulesEnabled;
        o4 = globalRule;
        o5 = customRules;
        o6 = notificationsEnabled;
        o7 = firewallNotificationRules;
        ((api.T.FirewallSettingsImpExData) o0).$init(o1, o2, o3, o4, o5, o6, o7);
        return o8;
    }

    /** b()Ljava/util/List; */
    public static Object getCustomRules(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.T.FirewallSettingsImpExData) self).customRules;
        return o0;
    }

    /** c()Ljava/lang/Boolean; */
    public static Object getCustomRulesEnabled(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.T.FirewallSettingsImpExData) self).customRulesEnabled;
        return o0;
    }

    /** d()Ljava/lang/Boolean; */
    public static Object getEnabled(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.T.FirewallSettingsImpExData) self).enabled;
        return o0;
    }

    /** e()Ljava/util/List; */
    public static Object getFirewallNotificationRules(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.T.FirewallSettingsImpExData) self).firewallNotificationRules;
        return o0;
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
                    i1 = (other instanceof api.T.FirewallSettingsImpExData ? 1 : 0);
                    i2 = 0;
                    o2 = null;
                    if (i1 != 0) { block = 4; continue; }
                case 3:
                    return i2;
                case 4:
                    other = bridge.Runtime.cast(other, api.T.FirewallSettingsImpExData.class);
                    o1 = ((api.T.FirewallSettingsImpExData) self).enabled;
                    o3 = ((api.T.FirewallSettingsImpExData) other).enabled;
                    i1 = api.kotlin.jvm.internal.Intrinsics.a(o1, o3);
                    if (i1 != 0) { block = 6; continue; }
                case 5:
                    return i2;
                case 6:
                    o1 = ((api.T.FirewallSettingsImpExData) self).globalRuleEnabled;
                    o3 = ((api.T.FirewallSettingsImpExData) other).globalRuleEnabled;
                    i1 = api.kotlin.jvm.internal.Intrinsics.a(o1, o3);
                    if (i1 != 0) { block = 8; continue; }
                case 7:
                    return i2;
                case 8:
                    o1 = ((api.T.FirewallSettingsImpExData) self).customRulesEnabled;
                    o3 = ((api.T.FirewallSettingsImpExData) other).customRulesEnabled;
                    i1 = api.kotlin.jvm.internal.Intrinsics.a(o1, o3);
                    if (i1 != 0) { block = 10; continue; }
                case 9:
                    return i2;
                case 10:
                    o1 = ((api.T.FirewallSettingsImpExData) self).globalRule;
                    o3 = ((api.T.FirewallSettingsImpExData) other).globalRule;
                    i1 = api.kotlin.jvm.internal.Intrinsics.a(o1, o3);
                    if (i1 != 0) { block = 12; continue; }
                case 11:
                    return i2;
                case 12:
                    o1 = ((api.T.FirewallSettingsImpExData) self).customRules;
                    o3 = ((api.T.FirewallSettingsImpExData) other).customRules;
                    i1 = api.kotlin.jvm.internal.Intrinsics.a(o1, o3);
                    if (i1 != 0) { block = 14; continue; }
                case 13:
                    return i2;
                case 14:
                    o1 = ((api.T.FirewallSettingsImpExData) self).notificationsEnabled;
                    o3 = ((api.T.FirewallSettingsImpExData) other).notificationsEnabled;
                    i1 = api.kotlin.jvm.internal.Intrinsics.a(o1, o3);
                    if (i1 != 0) { block = 16; continue; }
                case 15:
                    return i2;
                case 16:
                    o1 = ((api.T.FirewallSettingsImpExData) self).firewallNotificationRules;
                    other = ((api.T.FirewallSettingsImpExData) other).firewallNotificationRules;
                    iA1 = api.kotlin.jvm.internal.Intrinsics.a(o1, other);
                    if (iA1 != 0) { block = 18; continue; }
                case 17:
                    return i2;
                case 18:
                    return i0;
            }
        }
    }

    /** f()LF/B; */
    public static Object getGlobalRule(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.T.FirewallSettingsImpExData) self).globalRule;
        return o0;
    }

    /** g()Ljava/lang/Boolean; */
    public static Object getGlobalRuleEnabled(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.T.FirewallSettingsImpExData) self).globalRuleEnabled;
        return o0;
    }

    /** h()Ljava/lang/Boolean; */
    public static Object getNotificationsEnabled(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.T.FirewallSettingsImpExData) self).notificationsEnabled;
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
                    o0 = ((api.T.FirewallSettingsImpExData) self).enabled;
                    i1 = 0;
                    o1 = null;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i0 = i1;
                    block = 3; continue;
                case 2:
                    i0 = ((api.java.lang.Object) o0).$hashCode();
                case 3:
                    i0 = i0 * 31;
                    o2 = ((api.T.FirewallSettingsImpExData) self).globalRuleEnabled;
                    if (o2 != null) { block = 5; continue; }
                case 4:
                    i2 = i1;
                    block = 6; continue;
                case 5:
                    i2 = ((api.java.lang.Object) o2).$hashCode();
                case 6:
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    o2 = ((api.T.FirewallSettingsImpExData) self).customRulesEnabled;
                    if (o2 != null) { block = 8; continue; }
                case 7:
                    i2 = i1;
                    block = 9; continue;
                case 8:
                    i2 = ((api.java.lang.Object) o2).$hashCode();
                case 9:
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    o2 = ((api.T.FirewallSettingsImpExData) self).globalRule;
                    if (o2 != null) { block = 11; continue; }
                case 10:
                    i2 = i1;
                    block = 12; continue;
                case 11:
                    i2 = ((api.F.GlobalFirewallRule) o2).$hashCode();
                case 12:
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    o2 = ((api.T.FirewallSettingsImpExData) self).customRules;
                    if (o2 != null) { block = 14; continue; }
                case 13:
                    i2 = i1;
                    block = 15; continue;
                case 14:
                    i2 = ((api.java.lang.Object) o2).$hashCode();
                case 15:
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    o2 = ((api.T.FirewallSettingsImpExData) self).notificationsEnabled;
                    if (o2 != null) { block = 17; continue; }
                case 16:
                    i2 = i1;
                    block = 18; continue;
                case 17:
                    i2 = ((api.java.lang.Object) o2).$hashCode();
                case 18:
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    o2 = ((api.T.FirewallSettingsImpExData) self).firewallNotificationRules;
                    if (o2 != null) { block = 20; continue; }
                case 19:
                    block = 21; continue;
                case 20:
                    i1 = ((api.java.lang.Object) o2).$hashCode();
                case 21:
                    i0 = i0 + i1;
                    return i0;
            }
        }
    }

    /** serialize(Lf3/b;)V */
    public static void serialize(Object self, Object view) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "view";
                    api.kotlin.jvm.internal.Intrinsics.f(view, o0);
                    o0 = api.J.DataKey.FirewallEnabled;
                    o0 = ((api.J.DataKey) o0).getIdentifier();
                    o1 = ((api.T.FirewallSettingsImpExData) self).enabled;
                    ((api.f3.SerializedJsonView) view).l(o0, o1);
                    o0 = api.J.DataKey.FirewallGlobalRuleEnabled;
                    o0 = ((api.J.DataKey) o0).getIdentifier();
                    o1 = ((api.T.FirewallSettingsImpExData) self).globalRuleEnabled;
                    ((api.f3.SerializedJsonView) view).l(o0, o1);
                    o0 = api.J.DataKey.FirewallCustomRuleEnabled;
                    o0 = ((api.J.DataKey) o0).getIdentifier();
                    o1 = ((api.T.FirewallSettingsImpExData) self).customRulesEnabled;
                    ((api.f3.SerializedJsonView) view).l(o0, o1);
                    o0 = api.J.DataKey.FirewallNotificationsEnabled;
                    o0 = ((api.J.DataKey) o0).getIdentifier();
                    o1 = ((api.T.FirewallSettingsImpExData) self).notificationsEnabled;
                    ((api.f3.SerializedJsonView) view).l(o0, o1);
                    o0 = ((api.T.FirewallSettingsImpExData) self).globalRule;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o1 = api.J.DataKey.FirewallGlobalRule;
                    o1 = ((api.J.DataKey) o1).getIdentifier();
                    ((api.f3.SerializedJsonView) view).n(o1, o0);
                case 2:
                    o0 = ((api.T.FirewallSettingsImpExData) self).firewallNotificationRules;
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    o1 = api.J.DataKey.FirewallNotificationRules;
                    o1 = ((api.J.DataKey) o1).getIdentifier();
                    ((api.f3.SerializedJsonView) view).m(o1, o0);
                case 4:
                    o0 = ((api.T.FirewallSettingsImpExData) self).customRules;
                    if (o0 == null) { block = 6; continue; }
                case 5:
                    o1 = api.J.DataKey.FirewallCustomRules;
                    o1 = ((api.J.DataKey) o1).getIdentifier();
                    ((api.f3.SerializedJsonView) view).m(o1, o0);
                case 6:
                    return;
            }
        }
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null;
        o0 = ((api.T.FirewallSettingsImpExData) self).enabled;
        o1 = ((api.T.FirewallSettingsImpExData) self).globalRuleEnabled;
        o2 = ((api.T.FirewallSettingsImpExData) self).customRulesEnabled;
        o3 = ((api.T.FirewallSettingsImpExData) self).globalRule;
        o4 = ((api.T.FirewallSettingsImpExData) self).customRules;
        o5 = ((api.T.FirewallSettingsImpExData) self).notificationsEnabled;
        o6 = ((api.T.FirewallSettingsImpExData) self).firewallNotificationRules;
        o7 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o7).$init();
        o8 = "FirewallSettingsImpExData(enabled=";
        ((api.java.lang.StringBuilder) o7).append(o8);
        ((api.java.lang.StringBuilder) o7).append$2(o0);
        o0 = ", globalRuleEnabled=";
        ((api.java.lang.StringBuilder) o7).append(o0);
        ((api.java.lang.StringBuilder) o7).append$2(o1);
        o0 = ", customRulesEnabled=";
        ((api.java.lang.StringBuilder) o7).append(o0);
        ((api.java.lang.StringBuilder) o7).append$2(o2);
        o0 = ", globalRule=";
        ((api.java.lang.StringBuilder) o7).append(o0);
        ((api.java.lang.StringBuilder) o7).append$2(o3);
        o0 = ", customRules=";
        ((api.java.lang.StringBuilder) o7).append(o0);
        ((api.java.lang.StringBuilder) o7).append$2(o4);
        o0 = ", notificationsEnabled=";
        ((api.java.lang.StringBuilder) o7).append(o0);
        ((api.java.lang.StringBuilder) o7).append$2(o5);
        o0 = ", firewallNotificationRules=";
        ((api.java.lang.StringBuilder) o7).append(o0);
        ((api.java.lang.StringBuilder) o7).append$2(o6);
        o0 = ")";
        ((api.java.lang.StringBuilder) o7).append(o0);
        o0 = ((api.java.lang.StringBuilder) o7).$toString();
        return o0;
    }
}
