package lowered.ch.qos.logback.core.subst;

/** ch.qos.logback.core.subst.Tokenizer$TokenizerState */
public final class Tokenizer$TokenizerState {
    /** [Lch/qos/logback/core/subst/Tokenizer$TokenizerState; */
    public static Object[] $VALUES;
    /** Lch/qos/logback/core/subst/Tokenizer$TokenizerState; */
    public static Object DEFAULT_VAL_STATE;
    /** Lch/qos/logback/core/subst/Tokenizer$TokenizerState; */
    public static Object LITERAL_STATE;
    /** Lch/qos/logback/core/subst/Tokenizer$TokenizerState; */
    public static Object START_STATE;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i2 = 0, i3 = 0, i4 = 0;
        o0 = api.ch.qos.logback.core.subst.Tokenizer$TokenizerState.$allocate();
        o1 = "LITERAL_STATE";
        i2 = 0;
        o2 = null;
        ((api.ch.qos.logback.core.subst.Tokenizer$TokenizerState) o0).$init(o1, i2);
        api.ch.qos.logback.core.subst.Tokenizer$TokenizerState.LITERAL_STATE = o0;
        o1 = api.ch.qos.logback.core.subst.Tokenizer$TokenizerState.$allocate();
        o2 = "START_STATE";
        i3 = 1;
        ((api.ch.qos.logback.core.subst.Tokenizer$TokenizerState) o1).$init(o2, i3);
        api.ch.qos.logback.core.subst.Tokenizer$TokenizerState.START_STATE = o1;
        o2 = api.ch.qos.logback.core.subst.Tokenizer$TokenizerState.$allocate();
        o3 = "DEFAULT_VAL_STATE";
        i4 = 2;
        ((api.ch.qos.logback.core.subst.Tokenizer$TokenizerState) o2).$init(o3, i4);
        api.ch.qos.logback.core.subst.Tokenizer$TokenizerState.DEFAULT_VAL_STATE = o2;
        o0 = new api.ch.qos.logback.core.subst.Tokenizer$TokenizerState[] {(api.ch.qos.logback.core.subst.Tokenizer$TokenizerState) o0, (api.ch.qos.logback.core.subst.Tokenizer$TokenizerState) o1, (api.ch.qos.logback.core.subst.Tokenizer$TokenizerState) o2};
        api.ch.qos.logback.core.subst.Tokenizer$TokenizerState.$VALUES = o0;
        return;
    }

    /** <init>(Ljava/lang/String;I)V */
    public static void initialize(Object self, Object arg1, int arg2) throws Throwable {
        ((api.java.lang.Enum) self).$init(arg1, arg2);
        return;
    }

    /** valueOf(Ljava/lang/String;)Lch/qos/logback/core/subst/Tokenizer$TokenizerState; */
    public static Object valueOf(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.ch.qos.logback.core.subst.Tokenizer$TokenizerState.class;
        arg1 = api.java.lang.Enum.valueOf(o0, arg1);
        arg1 = bridge.Runtime.cast(arg1, api.ch.qos.logback.core.subst.Tokenizer$TokenizerState.class);
        return arg1;
    }

    /** values()[Lch/qos/logback/core/subst/Tokenizer$TokenizerState; */
    public static Object values() throws Throwable {
        Object o0 = null;
        o0 = api.ch.qos.logback.core.subst.Tokenizer$TokenizerState.$VALUES;
        o0 = ((api.arrays.api_ch_qos_logback_core_subst_Tokenizer$TokenizerState$1) o0).$clone();
        o0 = bridge.Runtime.cast(o0, api.ch.qos.logback.core.subst.Tokenizer$TokenizerState[].class);
        return o0;
    }
}
