package lowered.com.fasterxml.jackson.databind.cfg;

/** CoercionAction.java (com.fasterxml.jackson.databind.cfg.CoercionAction) */
public final class CoercionAction {
    /** [Lcom/fasterxml/jackson/databind/cfg/CoercionAction; */
    public static Object[] $VALUES;
    /** Lcom/fasterxml/jackson/databind/cfg/CoercionAction; */
    public static Object AsEmpty;
    /** Lcom/fasterxml/jackson/databind/cfg/CoercionAction; */
    public static Object AsNull;
    /** Lcom/fasterxml/jackson/databind/cfg/CoercionAction; */
    public static Object Fail;
    /** Lcom/fasterxml/jackson/databind/cfg/CoercionAction; */
    public static Object TryConvert;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        o0 = api.com.fasterxml.jackson.databind.cfg.CoercionAction.$allocate();
        o1 = "Fail";
        i2 = 0;
        o2 = null;
        ((api.com.fasterxml.jackson.databind.cfg.CoercionAction) o0).$init(o1, i2);
        api.com.fasterxml.jackson.databind.cfg.CoercionAction.Fail = o0;
        o1 = api.com.fasterxml.jackson.databind.cfg.CoercionAction.$allocate();
        o2 = "TryConvert";
        i3 = 1;
        ((api.com.fasterxml.jackson.databind.cfg.CoercionAction) o1).$init(o2, i3);
        api.com.fasterxml.jackson.databind.cfg.CoercionAction.TryConvert = o1;
        o2 = api.com.fasterxml.jackson.databind.cfg.CoercionAction.$allocate();
        o3 = "AsNull";
        i4 = 2;
        ((api.com.fasterxml.jackson.databind.cfg.CoercionAction) o2).$init(o3, i4);
        api.com.fasterxml.jackson.databind.cfg.CoercionAction.AsNull = o2;
        o3 = api.com.fasterxml.jackson.databind.cfg.CoercionAction.$allocate();
        o4 = "AsEmpty";
        i5 = 3;
        ((api.com.fasterxml.jackson.databind.cfg.CoercionAction) o3).$init(o4, i5);
        api.com.fasterxml.jackson.databind.cfg.CoercionAction.AsEmpty = o3;
        o0 = new api.com.fasterxml.jackson.databind.cfg.CoercionAction[] {(api.com.fasterxml.jackson.databind.cfg.CoercionAction) o0, (api.com.fasterxml.jackson.databind.cfg.CoercionAction) o1, (api.com.fasterxml.jackson.databind.cfg.CoercionAction) o2, (api.com.fasterxml.jackson.databind.cfg.CoercionAction) o3};
        api.com.fasterxml.jackson.databind.cfg.CoercionAction.$VALUES = o0;
        return;
    }

    /** <init>(Ljava/lang/String;I)V */
    public static void initialize(Object self, Object arg1, int arg2) throws Throwable {
        ((api.java.lang.Enum) self).$init(arg1, arg2);
        return;
    }

    /** valueOf(Ljava/lang/String;)Lcom/fasterxml/jackson/databind/cfg/CoercionAction; */
    public static Object valueOf(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.databind.cfg.CoercionAction.class;
        arg1 = api.java.lang.Enum.valueOf(o0, arg1);
        arg1 = bridge.Runtime.cast(arg1, api.com.fasterxml.jackson.databind.cfg.CoercionAction.class);
        return arg1;
    }

    /** values()[Lcom/fasterxml/jackson/databind/cfg/CoercionAction; */
    public static Object values() throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.databind.cfg.CoercionAction.$VALUES;
        o0 = ((api.arrays.api_com_fasterxml_jackson_databind_cfg_CoercionAction$1) o0).$clone();
        o0 = bridge.Runtime.cast(o0, api.com.fasterxml.jackson.databind.cfg.CoercionAction[].class);
        return o0;
    }
}
