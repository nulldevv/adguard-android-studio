package lowered.ch.qos.logback.core.joran.action;

/** ch.qos.logback.core.joran.action.ActionUtil$Scope */
public final class ActionUtil$Scope {
    /** [Lch/qos/logback/core/joran/action/ActionUtil$Scope; */
    public static Object[] $VALUES;
    /** Lch/qos/logback/core/joran/action/ActionUtil$Scope; */
    public static Object CONTEXT;
    /** Lch/qos/logback/core/joran/action/ActionUtil$Scope; */
    public static Object LOCAL;
    /** Lch/qos/logback/core/joran/action/ActionUtil$Scope; */
    public static Object SYSTEM;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i2 = 0, i3 = 0, i4 = 0;
        o0 = api.ch.qos.logback.core.joran.action.ActionUtil$Scope.$allocate();
        o1 = "LOCAL";
        i2 = 0;
        o2 = null;
        ((api.ch.qos.logback.core.joran.action.ActionUtil$Scope) o0).$init(o1, i2);
        api.ch.qos.logback.core.joran.action.ActionUtil$Scope.LOCAL = o0;
        o1 = api.ch.qos.logback.core.joran.action.ActionUtil$Scope.$allocate();
        o2 = "CONTEXT";
        i3 = 1;
        ((api.ch.qos.logback.core.joran.action.ActionUtil$Scope) o1).$init(o2, i3);
        api.ch.qos.logback.core.joran.action.ActionUtil$Scope.CONTEXT = o1;
        o2 = api.ch.qos.logback.core.joran.action.ActionUtil$Scope.$allocate();
        o3 = "SYSTEM";
        i4 = 2;
        ((api.ch.qos.logback.core.joran.action.ActionUtil$Scope) o2).$init(o3, i4);
        api.ch.qos.logback.core.joran.action.ActionUtil$Scope.SYSTEM = o2;
        o0 = new api.ch.qos.logback.core.joran.action.ActionUtil$Scope[] {(api.ch.qos.logback.core.joran.action.ActionUtil$Scope) o0, (api.ch.qos.logback.core.joran.action.ActionUtil$Scope) o1, (api.ch.qos.logback.core.joran.action.ActionUtil$Scope) o2};
        api.ch.qos.logback.core.joran.action.ActionUtil$Scope.$VALUES = o0;
        return;
    }

    /** <init>(Ljava/lang/String;I)V */
    public static void initialize(Object self, Object arg1, int arg2) throws Throwable {
        ((api.java.lang.Enum) self).$init(arg1, arg2);
        return;
    }

    /** valueOf(Ljava/lang/String;)Lch/qos/logback/core/joran/action/ActionUtil$Scope; */
    public static Object valueOf(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.ch.qos.logback.core.joran.action.ActionUtil$Scope.class;
        arg1 = api.java.lang.Enum.valueOf(o0, arg1);
        arg1 = bridge.Runtime.cast(arg1, api.ch.qos.logback.core.joran.action.ActionUtil$Scope.class);
        return arg1;
    }

    /** values()[Lch/qos/logback/core/joran/action/ActionUtil$Scope; */
    public static Object values() throws Throwable {
        Object o0 = null;
        o0 = api.ch.qos.logback.core.joran.action.ActionUtil$Scope.$VALUES;
        o0 = ((api.arrays.api_ch_qos_logback_core_joran_action_ActionUtil$Scope$1) o0).$clone();
        o0 = bridge.Runtime.cast(o0, api.ch.qos.logback.core.joran.action.ActionUtil$Scope[].class);
        return o0;
    }
}
