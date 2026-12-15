package lowered.com.fasterxml.jackson.core;

/** JsonEncoding.java (com.fasterxml.jackson.core.JsonEncoding) */
public final class JsonEncoding {
    /** [Lcom/fasterxml/jackson/core/JsonEncoding; */
    public static Object[] $VALUES;
    /** Lcom/fasterxml/jackson/core/JsonEncoding; */
    public static Object UTF16_BE;
    /** Lcom/fasterxml/jackson/core/JsonEncoding; */
    public static Object UTF16_LE;
    /** Lcom/fasterxml/jackson/core/JsonEncoding; */
    public static Object UTF32_BE;
    /** Lcom/fasterxml/jackson/core/JsonEncoding; */
    public static Object UTF32_LE;
    /** Lcom/fasterxml/jackson/core/JsonEncoding; */
    public static Object UTF8;
    public boolean _bigEndian;
    public int _bits;
    public String _javaName;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null, o7 = null, o8 = null, o10 = null, o13 = null, o14 = null, o16 = null, o17 = null;
        int i2 = 0, i4 = 0, i5 = 0, i9 = 0, i11 = 0, i12 = 0, i15 = 0, i17 = 0, i18 = 0;
        o6 = api.com.fasterxml.jackson.core.JsonEncoding.$allocate();
        i4 = 0;
        o4 = null;
        i5 = 8;
        o1 = "UTF8";
        i2 = 0;
        o2 = null;
        o3 = "UTF-8";
        o0 = o6;
        ((api.com.fasterxml.jackson.core.JsonEncoding) o0).$init(o1, i2, o3, i4, i5);
        api.com.fasterxml.jackson.core.JsonEncoding.UTF8 = o6;
        o0 = api.com.fasterxml.jackson.core.JsonEncoding.$allocate();
        i11 = 1;
        i12 = 16;
        o8 = "UTF16_BE";
        i9 = 1;
        o10 = "UTF-16BE";
        o7 = o0;
        ((api.com.fasterxml.jackson.core.JsonEncoding) o7).$init(o8, i9, o10, i11, i12);
        api.com.fasterxml.jackson.core.JsonEncoding.UTF16_BE = o0;
        o1 = api.com.fasterxml.jackson.core.JsonEncoding.$allocate();
        i17 = 0;
        o17 = null;
        i18 = 16;
        o14 = "UTF16_LE";
        i15 = 2;
        o16 = "UTF-16LE";
        o13 = o1;
        ((api.com.fasterxml.jackson.core.JsonEncoding) o13).$init(o14, i15, o16, i17, i18);
        api.com.fasterxml.jackson.core.JsonEncoding.UTF16_LE = o1;
        o2 = api.com.fasterxml.jackson.core.JsonEncoding.$allocate();
        i12 = 32;
        o8 = "UTF32_BE";
        i9 = 3;
        o10 = "UTF-32BE";
        o7 = o2;
        ((api.com.fasterxml.jackson.core.JsonEncoding) o7).$init(o8, i9, o10, i11, i12);
        api.com.fasterxml.jackson.core.JsonEncoding.UTF32_BE = o2;
        o3 = api.com.fasterxml.jackson.core.JsonEncoding.$allocate();
        i18 = 32;
        o14 = "UTF32_LE";
        i15 = 4;
        o16 = "UTF-32LE";
        o13 = o3;
        ((api.com.fasterxml.jackson.core.JsonEncoding) o13).$init(o14, i15, o16, i17, i18);
        api.com.fasterxml.jackson.core.JsonEncoding.UTF32_LE = o3;
        o0 = new api.com.fasterxml.jackson.core.JsonEncoding[] {(api.com.fasterxml.jackson.core.JsonEncoding) o6, (api.com.fasterxml.jackson.core.JsonEncoding) o0, (api.com.fasterxml.jackson.core.JsonEncoding) o1, (api.com.fasterxml.jackson.core.JsonEncoding) o2, (api.com.fasterxml.jackson.core.JsonEncoding) o3};
        api.com.fasterxml.jackson.core.JsonEncoding.$VALUES = o0;
        return;
    }

    /** <init>(Ljava/lang/String;ILjava/lang/String;ZI)V */
    public static void initialize(Object self, Object arg1, int arg2, Object arg3, int arg4, int arg5) throws Throwable {
        ((api.java.lang.Enum) self).$init(arg1, arg2);
        ((api.com.fasterxml.jackson.core.JsonEncoding) self)._javaName = arg3;
        ((api.com.fasterxml.jackson.core.JsonEncoding) self)._bigEndian = arg4;
        ((api.com.fasterxml.jackson.core.JsonEncoding) self)._bits = arg5;
        return;
    }

    /** valueOf(Ljava/lang/String;)Lcom/fasterxml/jackson/core/JsonEncoding; */
    public static Object valueOf(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.core.JsonEncoding.class;
        arg1 = api.java.lang.Enum.valueOf(o0, arg1);
        arg1 = bridge.Runtime.cast(arg1, api.com.fasterxml.jackson.core.JsonEncoding.class);
        return arg1;
    }

    /** values()[Lcom/fasterxml/jackson/core/JsonEncoding; */
    public static Object values() throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.core.JsonEncoding.$VALUES;
        o0 = ((api.arrays.api_com_fasterxml_jackson_core_JsonEncoding$1) o0).$clone();
        o0 = bridge.Runtime.cast(o0, api.com.fasterxml.jackson.core.JsonEncoding[].class);
        return o0;
    }

    /** bits()I */
    public static int bits(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.fasterxml.jackson.core.JsonEncoding) self)._bits;
        return i0;
    }

    /** getJavaName()Ljava/lang/String; */
    public static Object getJavaName(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.core.JsonEncoding) self)._javaName;
        return o0;
    }

    /** isBigEndian()Z */
    public static int isBigEndian(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.fasterxml.jackson.core.JsonEncoding) self)._bigEndian;
        return i0;
    }
}
