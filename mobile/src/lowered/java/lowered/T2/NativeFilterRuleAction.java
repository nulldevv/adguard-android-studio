package lowered.T2;

/** NativeFilterRuleAction.kt (T2.e) */
public final class NativeFilterRuleAction {
    /** Lcom/adguard/corelibs/proxy/FilteringLogAction; */
    public Object filteringLogAction;
    /** Lcom/adguard/corelibs/proxy/RequestProcessedEvent; */
    public Object requestProcessedEvent;
    /** LT2/k; */
    public Object ruleType;
    /** Lcom/adguard/filter/NativeFilterRule; */
    public Object rule;
    /** Ljava/util/List; */
    public Object requiredModifiers;
    /** Ljava/util/List; */
    public Object allowedModifiers;
    /** Ljava/util/List; */
    public Object templates;
    /** LT2/h; */
    public Object ruleDestination;

    /** <init>(Lcom/adguard/corelibs/proxy/FilteringLogAction;Lcom/adguard/corelibs/proxy/RequestProcessedEvent;LT2/k;Lcom/adguard/filter/NativeFilterRule;)V */
    public static void initialize(Object self, Object filteringLogAction, Object requestProcessedEvent, Object ruleType, Object rule) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA3 = 0, iA4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "filteringLogAction";
                    api.kotlin.jvm.internal.Intrinsics.g(filteringLogAction, o0);
                    o0 = "requestProcessedEvent";
                    api.kotlin.jvm.internal.Intrinsics.g(requestProcessedEvent, o0);
                    o0 = "ruleType";
                    api.kotlin.jvm.internal.Intrinsics.g(ruleType, o0);
                    ((api.java.lang.Object) self).$init();
                    ((api.T2.NativeFilterRuleAction) self).filteringLogAction = filteringLogAction;
                    ((api.T2.NativeFilterRuleAction) self).requestProcessedEvent = requestProcessedEvent;
                    ((api.T2.NativeFilterRuleAction) self).ruleType = ruleType;
                    ((api.T2.NativeFilterRuleAction) self).rule = rule;
                    filteringLogAction = ((api.com.adguard.corelibs.proxy.FilteringLogAction) filteringLogAction).getRequiredOptions();
                    requestProcessedEvent = "getRequiredOptions(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(filteringLogAction, requestProcessedEvent);
                    ruleType = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) ruleType).$init();
                    filteringLogAction = ((api.java.lang.Iterable) filteringLogAction).iterator();
                case 1:
                    iA4 = ((api.java.util.Iterator) filteringLogAction).hasNext();
                    if (iA4 == 0) { block = 4; continue; }
                case 2:
                    rule = ((api.java.util.Iterator) filteringLogAction).next();
                    rule = bridge.Runtime.cast(rule, api.com.adguard.corelibs.proxy.FilteringLogAction$RuleTemplate$Option.class);
                    api.kotlin.jvm.internal.Intrinsics.d(rule);
                    i0 = 1;
                    rule = ((api.T2.NativeFilterRuleAction) self).i(rule, i0);
                    if (rule == null) { block = 1; continue; }
                case 3:
                    ((api.java.util.Collection) ruleType).add(rule);
                    block = 1; continue;
                case 4:
                    ((api.T2.NativeFilterRuleAction) self).requiredModifiers = ruleType;
                    filteringLogAction = ((api.T2.NativeFilterRuleAction) self).filteringLogAction;
                    filteringLogAction = ((api.com.adguard.corelibs.proxy.FilteringLogAction) filteringLogAction).getAllowedOptions();
                    ruleType = "getAllowedOptions(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(filteringLogAction, ruleType);
                    ruleType = ((api.T2.NativeFilterRuleAction) self).filteringLogAction;
                    ruleType = ((api.com.adguard.corelibs.proxy.FilteringLogAction) ruleType).getRequiredOptions();
                    api.kotlin.jvm.internal.Intrinsics.f(ruleType, requestProcessedEvent);
                    filteringLogAction = api.f7.V.j(filteringLogAction, ruleType);
                    requestProcessedEvent = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) requestProcessedEvent).$init();
                    filteringLogAction = ((api.java.lang.Iterable) filteringLogAction).iterator();
                case 5:
                    iA3 = ((api.java.util.Iterator) filteringLogAction).hasNext();
                    if (iA3 == 0) { block = 8; continue; }
                case 6:
                    ruleType = ((api.java.util.Iterator) filteringLogAction).next();
                    ruleType = bridge.Runtime.cast(ruleType, api.com.adguard.corelibs.proxy.FilteringLogAction$RuleTemplate$Option.class);
                    api.kotlin.jvm.internal.Intrinsics.d(ruleType);
                    iA4 = ((api.T2.NativeFilterRuleAction) self).getEnabled(ruleType);
                    ruleType = ((api.T2.NativeFilterRuleAction) self).i(ruleType, iA4);
                    if (ruleType == null) { block = 5; continue; }
                case 7:
                    ((api.java.util.Collection) requestProcessedEvent).add(ruleType);
                    block = 5; continue;
                case 8:
                    ((api.T2.NativeFilterRuleAction) self).allowedModifiers = requestProcessedEvent;
                    filteringLogAction = ((api.T2.NativeFilterRuleAction) self).filteringLogAction;
                    filteringLogAction = ((api.com.adguard.corelibs.proxy.FilteringLogAction) filteringLogAction).getTemplates();
                    requestProcessedEvent = "getTemplates(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(filteringLogAction, requestProcessedEvent);
                    requestProcessedEvent = api.java.util.ArrayList.$allocate();
                    iA3 = 10;
                    iA3 = api.f7.q.x(filteringLogAction, iA3);
                    ((api.java.util.ArrayList) requestProcessedEvent).$init(iA3);
                    filteringLogAction = ((api.java.lang.Iterable) filteringLogAction).iterator();
                case 9:
                    iA3 = ((api.java.util.Iterator) filteringLogAction).hasNext();
                    if (iA3 == 0) { block = 11; continue; }
                case 10:
                    ruleType = ((api.java.util.Iterator) filteringLogAction).next();
                    ruleType = bridge.Runtime.cast(ruleType, api.com.adguard.corelibs.proxy.FilteringLogAction$RuleTemplate.class);
                    rule = api.T2.NativeTemplate.$allocate();
                    api.kotlin.jvm.internal.Intrinsics.d(ruleType);
                    ((api.T2.NativeTemplate) rule).$init(ruleType);
                    ((api.java.util.Collection) requestProcessedEvent).add(rule);
                    block = 9; continue;
                case 11:
                    ((api.T2.NativeFilterRuleAction) self).templates = requestProcessedEvent;
                    filteringLogAction = api.T2.RuleDestination.UserRules;
                    ((api.T2.NativeFilterRuleAction) self).ruleDestination = filteringLogAction;
                    return;
            }
        }
    }

    /** J0()LT2/h; */
    public static Object getRuleDestination(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.T2.NativeFilterRuleAction) self).ruleDestination;
        return o0;
    }

    /** O0()Ljava/util/List; */
    public static Object getAllowedModifiers(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.T2.NativeFilterRuleAction) self).allowedModifiers;
        return o0;
    }

    /** U()Ljava/util/List; */
    public static Object getRequiredModifiers(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.T2.NativeFilterRuleAction) self).requiredModifiers;
        return o0;
    }

    /** Z()LT2/k; */
    public static Object getRuleType(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.T2.NativeFilterRuleAction) self).ruleType;
        return o0;
    }

    /** close()V */
    public static void close(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.T2.NativeFilterRuleAction) self).filteringLogAction;
        ((api.com.adguard.corelibs.proxy.FilteringLogAction) o0).close();
        return;
    }

    /** f(Lcom/adguard/corelibs/proxy/FilteringLogAction$RuleTemplate$Option;)Z */
    public static int getEnabled(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = ((api.T2.NativeFilterRuleAction) self).filteringLogAction;
        o0 = ((api.com.adguard.corelibs.proxy.FilteringLogAction) o0).getSuggestedOptions();
        iA1 = ((api.java.util.AbstractCollection) o0).contains(arg1);
        return iA1;
    }

    /** getTemplates()Ljava/util/List; */
    public static Object getTemplates(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.T2.NativeFilterRuleAction) self).templates;
        return o0;
    }

    /** i(Lcom/adguard/corelibs/proxy/FilteringLogAction$RuleTemplate$Option;Z)LT2/i; */
    public static Object i(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.T2.NativeFilterRuleAction$a.a;
                    iA1 = ((api.java.lang.Enum) arg1).ordinal();
                    iA1 = ((int[]) o0)[iA1];
                    i0 = 1;
                    if (iA1 == i0) { block = 10; continue; }
                case 1:
                    i0 = 2;
                    if (iA1 == i0) { block = 9; continue; }
                case 2:
                    i0 = 3;
                    if (iA1 == i0) { block = 8; continue; }
                case 3:
                    i0 = 4;
                    if (iA1 == i0) { block = 7; continue; }
                case 4:
                    i0 = 5;
                    if (iA1 == i0) { block = 6; continue; }
                case 5:
                    iA1 = 0;
                    arg1 = null;
                    block = 13; continue;
                case 6:
                    arg1 = api.T2.RuleModifier$d.$allocate();
                    ((api.T2.RuleModifier$d) arg1).$init(arg2);
                    block = 13; continue;
                case 7:
                    arg1 = api.T2.RuleModifier$b.$allocate();
                    o0 = ((api.T2.NativeFilterRuleAction) self).requestProcessedEvent;
                    o0 = ((api.com.adguard.corelibs.proxy.RequestProcessedEvent) o0).appName;
                    o1 = "appName";
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
                    ((api.T2.RuleModifier$b) arg1).$init(arg2, o0);
                    block = 13; continue;
                case 8:
                    arg1 = api.T2.RuleModifier$e.$allocate();
                    ((api.T2.RuleModifier$e) arg1).$init(arg2);
                    block = 13; continue;
                case 9:
                    arg1 = api.T2.RuleModifier$c.$allocate();
                    ((api.T2.RuleModifier$c) arg1).$init(arg2);
                    block = 13; continue;
                case 10:
                    arg1 = api.T2.RuleModifier$a.$allocate();
                    o0 = ((api.T2.NativeFilterRuleAction) self).requestProcessedEvent;
                    o1 = ((api.com.adguard.corelibs.proxy.RequestProcessedEvent) o0).requestUrl;
                    if (o1 != null) { block = 12; continue; }
                case 11:
                    o1 = ((api.com.adguard.corelibs.proxy.RequestProcessedEvent) o0).referrerUrl;
                case 12:
                    ((api.T2.RuleModifier$a) arg1).$init(arg2, o1);
                case 13:
                    return arg1;
            }
        }
    }

    /** q()Lcom/adguard/filter/NativeFilterRule; */
    public static Object getRule(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.T2.NativeFilterRuleAction) self).rule;
        return o0;
    }
}
