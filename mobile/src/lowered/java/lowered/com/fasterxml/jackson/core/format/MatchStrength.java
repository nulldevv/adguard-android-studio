package lowered.com.fasterxml.jackson.core.format;

/** MatchStrength.java (com.fasterxml.jackson.core.format.MatchStrength) */
public final class MatchStrength {
    /** [Lcom/fasterxml/jackson/core/format/MatchStrength; */
    public static Object[] $VALUES;
    /** Lcom/fasterxml/jackson/core/format/MatchStrength; */
    public static Object FULL_MATCH;
    /** Lcom/fasterxml/jackson/core/format/MatchStrength; */
    public static Object INCONCLUSIVE;
    /** Lcom/fasterxml/jackson/core/format/MatchStrength; */
    public static Object NO_MATCH;
    /** Lcom/fasterxml/jackson/core/format/MatchStrength; */
    public static Object SOLID_MATCH;
    /** Lcom/fasterxml/jackson/core/format/MatchStrength; */
    public static Object WEAK_MATCH;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        o0 = api.com.fasterxml.jackson.core.format.MatchStrength.$allocate();
        o1 = "NO_MATCH";
        i2 = 0;
        o2 = null;
        ((api.com.fasterxml.jackson.core.format.MatchStrength) o0).$init(o1, i2);
        api.com.fasterxml.jackson.core.format.MatchStrength.NO_MATCH = o0;
        o1 = api.com.fasterxml.jackson.core.format.MatchStrength.$allocate();
        o2 = "INCONCLUSIVE";
        i3 = 1;
        ((api.com.fasterxml.jackson.core.format.MatchStrength) o1).$init(o2, i3);
        api.com.fasterxml.jackson.core.format.MatchStrength.INCONCLUSIVE = o1;
        o2 = api.com.fasterxml.jackson.core.format.MatchStrength.$allocate();
        o3 = "WEAK_MATCH";
        i4 = 2;
        ((api.com.fasterxml.jackson.core.format.MatchStrength) o2).$init(o3, i4);
        api.com.fasterxml.jackson.core.format.MatchStrength.WEAK_MATCH = o2;
        o3 = api.com.fasterxml.jackson.core.format.MatchStrength.$allocate();
        o4 = "SOLID_MATCH";
        i5 = 3;
        ((api.com.fasterxml.jackson.core.format.MatchStrength) o3).$init(o4, i5);
        api.com.fasterxml.jackson.core.format.MatchStrength.SOLID_MATCH = o3;
        o4 = api.com.fasterxml.jackson.core.format.MatchStrength.$allocate();
        o5 = "FULL_MATCH";
        i6 = 4;
        ((api.com.fasterxml.jackson.core.format.MatchStrength) o4).$init(o5, i6);
        api.com.fasterxml.jackson.core.format.MatchStrength.FULL_MATCH = o4;
        o0 = new api.com.fasterxml.jackson.core.format.MatchStrength[] {(api.com.fasterxml.jackson.core.format.MatchStrength) o0, (api.com.fasterxml.jackson.core.format.MatchStrength) o1, (api.com.fasterxml.jackson.core.format.MatchStrength) o2, (api.com.fasterxml.jackson.core.format.MatchStrength) o3, (api.com.fasterxml.jackson.core.format.MatchStrength) o4};
        api.com.fasterxml.jackson.core.format.MatchStrength.$VALUES = o0;
        return;
    }

    /** <init>(Ljava/lang/String;I)V */
    public static void initialize(Object self, Object arg1, int arg2) throws Throwable {
        ((api.java.lang.Enum) self).$init(arg1, arg2);
        return;
    }

    /** valueOf(Ljava/lang/String;)Lcom/fasterxml/jackson/core/format/MatchStrength; */
    public static Object valueOf(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.core.format.MatchStrength.class;
        arg1 = api.java.lang.Enum.valueOf(o0, arg1);
        arg1 = bridge.Runtime.cast(arg1, api.com.fasterxml.jackson.core.format.MatchStrength.class);
        return arg1;
    }

    /** values()[Lcom/fasterxml/jackson/core/format/MatchStrength; */
    public static Object values() throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.core.format.MatchStrength.$VALUES;
        o0 = ((api.arrays.api_com_fasterxml_jackson_core_format_MatchStrength$1) o0).$clone();
        o0 = bridge.Runtime.cast(o0, api.com.fasterxml.jackson.core.format.MatchStrength[].class);
        return o0;
    }
}
