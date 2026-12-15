package lowered.T2;

/** CustomFilterRuleAction.kt (T2.a) */
public final class CustomFilterRuleAction {
    /** Ljava/util/List; */
    public Object allowedModifiers;
    /** Ljava/util/List; */
    public Object requiredModifiers;
    /** Ljava/util/List; */
    public Object templates;
    /** LT2/k; */
    public Object ruleType;
    /** LT2/h; */
    public Object ruleDestination;
    /** Lcom/adguard/filter/NativeFilterRule; */
    public Object rule;

    /** <init>(Ljava/util/List;Ljava/util/List;Ljava/util/List;LT2/k;LT2/h;)V */
    public static void initialize(Object self, Object allowedModifiers, Object requiredModifiers, Object templates, Object ruleType, Object ruleDestination) throws Throwable {
        Object o0 = null;
        o0 = "allowedModifiers";
        api.kotlin.jvm.internal.Intrinsics.g(allowedModifiers, o0);
        o0 = "requiredModifiers";
        api.kotlin.jvm.internal.Intrinsics.g(requiredModifiers, o0);
        o0 = "templates";
        api.kotlin.jvm.internal.Intrinsics.g(templates, o0);
        o0 = "ruleType";
        api.kotlin.jvm.internal.Intrinsics.g(ruleType, o0);
        o0 = "ruleDestination";
        api.kotlin.jvm.internal.Intrinsics.g(ruleDestination, o0);
        ((api.java.lang.Object) self).$init();
        ((api.T2.CustomFilterRuleAction) self).allowedModifiers = allowedModifiers;
        ((api.T2.CustomFilterRuleAction) self).requiredModifiers = requiredModifiers;
        ((api.T2.CustomFilterRuleAction) self).templates = templates;
        ((api.T2.CustomFilterRuleAction) self).ruleType = ruleType;
        ((api.T2.CustomFilterRuleAction) self).ruleDestination = ruleDestination;
        return;
    }

    /** J0()LT2/h; */
    public static Object getRuleDestination(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.T2.CustomFilterRuleAction) self).ruleDestination;
        return o0;
    }

    /** O0()Ljava/util/List; */
    public static Object getAllowedModifiers(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.T2.CustomFilterRuleAction) self).allowedModifiers;
        return o0;
    }

    /** U()Ljava/util/List; */
    public static Object getRequiredModifiers(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.T2.CustomFilterRuleAction) self).requiredModifiers;
        return o0;
    }

    /** Z()LT2/k; */
    public static Object getRuleType(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.T2.CustomFilterRuleAction) self).ruleType;
        return o0;
    }

    /** close()V */
    public static void close(Object self) throws Throwable {
        return;
    }

    /** getTemplates()Ljava/util/List; */
    public static Object getTemplates(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.T2.CustomFilterRuleAction) self).templates;
        return o0;
    }

    /** q()Lcom/adguard/filter/NativeFilterRule; */
    public static Object getRule(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.T2.CustomFilterRuleAction) self).rule;
        return o0;
    }
}
