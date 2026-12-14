package lowered.ch.qos.logback.core.pattern.parser;

/** ch.qos.logback.core.pattern.parser.TokenStream$TokenizerState */
public final class TokenStream$TokenizerState {
    /** [Lch/qos/logback/core/pattern/parser/TokenStream$TokenizerState; */
    public static Object[] $VALUES;
    /** Lch/qos/logback/core/pattern/parser/TokenStream$TokenizerState; */
    public static Object FORMAT_MODIFIER_STATE;
    /** Lch/qos/logback/core/pattern/parser/TokenStream$TokenizerState; */
    public static Object KEYWORD_STATE;
    /** Lch/qos/logback/core/pattern/parser/TokenStream$TokenizerState; */
    public static Object LITERAL_STATE;
    /** Lch/qos/logback/core/pattern/parser/TokenStream$TokenizerState; */
    public static Object OPTION_STATE;
    /** Lch/qos/logback/core/pattern/parser/TokenStream$TokenizerState; */
    public static Object RIGHT_PARENTHESIS_STATE;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        o0 = api.ch.qos.logback.core.pattern.parser.TokenStream$TokenizerState.$allocate();
        o1 = "LITERAL_STATE";
        i2 = 0;
        o2 = null;
        ((api.ch.qos.logback.core.pattern.parser.TokenStream$TokenizerState) o0).$init(o1, i2);
        api.ch.qos.logback.core.pattern.parser.TokenStream$TokenizerState.LITERAL_STATE = o0;
        o1 = api.ch.qos.logback.core.pattern.parser.TokenStream$TokenizerState.$allocate();
        o2 = "FORMAT_MODIFIER_STATE";
        i3 = 1;
        ((api.ch.qos.logback.core.pattern.parser.TokenStream$TokenizerState) o1).$init(o2, i3);
        api.ch.qos.logback.core.pattern.parser.TokenStream$TokenizerState.FORMAT_MODIFIER_STATE = o1;
        o2 = api.ch.qos.logback.core.pattern.parser.TokenStream$TokenizerState.$allocate();
        o3 = "KEYWORD_STATE";
        i4 = 2;
        ((api.ch.qos.logback.core.pattern.parser.TokenStream$TokenizerState) o2).$init(o3, i4);
        api.ch.qos.logback.core.pattern.parser.TokenStream$TokenizerState.KEYWORD_STATE = o2;
        o3 = api.ch.qos.logback.core.pattern.parser.TokenStream$TokenizerState.$allocate();
        o4 = "OPTION_STATE";
        i5 = 3;
        ((api.ch.qos.logback.core.pattern.parser.TokenStream$TokenizerState) o3).$init(o4, i5);
        api.ch.qos.logback.core.pattern.parser.TokenStream$TokenizerState.OPTION_STATE = o3;
        o4 = api.ch.qos.logback.core.pattern.parser.TokenStream$TokenizerState.$allocate();
        o5 = "RIGHT_PARENTHESIS_STATE";
        i6 = 4;
        ((api.ch.qos.logback.core.pattern.parser.TokenStream$TokenizerState) o4).$init(o5, i6);
        api.ch.qos.logback.core.pattern.parser.TokenStream$TokenizerState.RIGHT_PARENTHESIS_STATE = o4;
        o0 = new api.ch.qos.logback.core.pattern.parser.TokenStream$TokenizerState[] {(api.ch.qos.logback.core.pattern.parser.TokenStream$TokenizerState) o0, (api.ch.qos.logback.core.pattern.parser.TokenStream$TokenizerState) o1, (api.ch.qos.logback.core.pattern.parser.TokenStream$TokenizerState) o2, (api.ch.qos.logback.core.pattern.parser.TokenStream$TokenizerState) o3, (api.ch.qos.logback.core.pattern.parser.TokenStream$TokenizerState) o4};
        api.ch.qos.logback.core.pattern.parser.TokenStream$TokenizerState.$VALUES = o0;
        return;
    }

    /** <init>(Ljava/lang/String;I)V */
    public static void initialize(Object self, Object arg1, int arg2) throws Throwable {
        ((api.java.lang.Enum) self).$init(arg1, arg2);
        return;
    }

    /** valueOf(Ljava/lang/String;)Lch/qos/logback/core/pattern/parser/TokenStream$TokenizerState; */
    public static Object valueOf(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.ch.qos.logback.core.pattern.parser.TokenStream$TokenizerState.class;
        arg1 = api.java.lang.Enum.valueOf(o0, arg1);
        arg1 = bridge.Runtime.cast(arg1, api.ch.qos.logback.core.pattern.parser.TokenStream$TokenizerState.class);
        return arg1;
    }

    /** values()[Lch/qos/logback/core/pattern/parser/TokenStream$TokenizerState; */
    public static Object values() throws Throwable {
        Object o0 = null;
        o0 = api.ch.qos.logback.core.pattern.parser.TokenStream$TokenizerState.$VALUES;
        o0 = ((api.arrays.api_ch_qos_logback_core_pattern_parser_TokenStream$TokenizerState$1) o0).$clone();
        o0 = bridge.Runtime.cast(o0, api.ch.qos.logback.core.pattern.parser.TokenStream$TokenizerState[].class);
        return o0;
    }
}
