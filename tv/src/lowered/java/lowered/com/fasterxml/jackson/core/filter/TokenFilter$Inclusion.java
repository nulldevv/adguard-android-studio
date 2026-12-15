package lowered.com.fasterxml.jackson.core.filter;

/** TokenFilter.java (com.fasterxml.jackson.core.filter.TokenFilter$Inclusion) */
public final class TokenFilter$Inclusion {
    /** [Lcom/fasterxml/jackson/core/filter/TokenFilter$Inclusion; */
    public static Object[] $VALUES;
    /** Lcom/fasterxml/jackson/core/filter/TokenFilter$Inclusion; */
    public static Object INCLUDE_ALL_AND_PATH;
    /** Lcom/fasterxml/jackson/core/filter/TokenFilter$Inclusion; */
    public static Object INCLUDE_NON_NULL;
    /** Lcom/fasterxml/jackson/core/filter/TokenFilter$Inclusion; */
    public static Object ONLY_INCLUDE_ALL;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i2 = 0, i3 = 0, i4 = 0;
        o0 = api.com.fasterxml.jackson.core.filter.TokenFilter$Inclusion.$allocate();
        o1 = "ONLY_INCLUDE_ALL";
        i2 = 0;
        o2 = null;
        ((api.com.fasterxml.jackson.core.filter.TokenFilter$Inclusion) o0).$init(o1, i2);
        api.com.fasterxml.jackson.core.filter.TokenFilter$Inclusion.ONLY_INCLUDE_ALL = o0;
        o1 = api.com.fasterxml.jackson.core.filter.TokenFilter$Inclusion.$allocate();
        o2 = "INCLUDE_ALL_AND_PATH";
        i3 = 1;
        ((api.com.fasterxml.jackson.core.filter.TokenFilter$Inclusion) o1).$init(o2, i3);
        api.com.fasterxml.jackson.core.filter.TokenFilter$Inclusion.INCLUDE_ALL_AND_PATH = o1;
        o2 = api.com.fasterxml.jackson.core.filter.TokenFilter$Inclusion.$allocate();
        o3 = "INCLUDE_NON_NULL";
        i4 = 2;
        ((api.com.fasterxml.jackson.core.filter.TokenFilter$Inclusion) o2).$init(o3, i4);
        api.com.fasterxml.jackson.core.filter.TokenFilter$Inclusion.INCLUDE_NON_NULL = o2;
        o0 = new api.com.fasterxml.jackson.core.filter.TokenFilter$Inclusion[] {(api.com.fasterxml.jackson.core.filter.TokenFilter$Inclusion) o0, (api.com.fasterxml.jackson.core.filter.TokenFilter$Inclusion) o1, (api.com.fasterxml.jackson.core.filter.TokenFilter$Inclusion) o2};
        api.com.fasterxml.jackson.core.filter.TokenFilter$Inclusion.$VALUES = o0;
        return;
    }

    /** <init>(Ljava/lang/String;I)V */
    public static void initialize(Object self, Object arg1, int arg2) throws Throwable {
        ((api.java.lang.Enum) self).$init(arg1, arg2);
        return;
    }

    /** valueOf(Ljava/lang/String;)Lcom/fasterxml/jackson/core/filter/TokenFilter$Inclusion; */
    public static Object valueOf(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.core.filter.TokenFilter$Inclusion.class;
        arg1 = api.java.lang.Enum.valueOf(o0, arg1);
        arg1 = bridge.Runtime.cast(arg1, api.com.fasterxml.jackson.core.filter.TokenFilter$Inclusion.class);
        return arg1;
    }

    /** values()[Lcom/fasterxml/jackson/core/filter/TokenFilter$Inclusion; */
    public static Object values() throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.core.filter.TokenFilter$Inclusion.$VALUES;
        o0 = ((api.arrays.api_com_fasterxml_jackson_core_filter_TokenFilter$Inclusion$1) o0).$clone();
        o0 = bridge.Runtime.cast(o0, api.com.fasterxml.jackson.core.filter.TokenFilter$Inclusion[].class);
        return o0;
    }
}
