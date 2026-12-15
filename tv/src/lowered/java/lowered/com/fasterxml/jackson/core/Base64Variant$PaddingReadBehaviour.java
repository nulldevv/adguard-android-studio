package lowered.com.fasterxml.jackson.core;

/** Base64Variant.java (com.fasterxml.jackson.core.Base64Variant$PaddingReadBehaviour) */
public final class Base64Variant$PaddingReadBehaviour {
    /** [Lcom/fasterxml/jackson/core/Base64Variant$PaddingReadBehaviour; */
    public static Object[] $VALUES;
    /** Lcom/fasterxml/jackson/core/Base64Variant$PaddingReadBehaviour; */
    public static Object PADDING_ALLOWED;
    /** Lcom/fasterxml/jackson/core/Base64Variant$PaddingReadBehaviour; */
    public static Object PADDING_FORBIDDEN;
    /** Lcom/fasterxml/jackson/core/Base64Variant$PaddingReadBehaviour; */
    public static Object PADDING_REQUIRED;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i2 = 0, i3 = 0, i4 = 0;
        o0 = api.com.fasterxml.jackson.core.Base64Variant$PaddingReadBehaviour.$allocate();
        o1 = "PADDING_FORBIDDEN";
        i2 = 0;
        o2 = null;
        ((api.com.fasterxml.jackson.core.Base64Variant$PaddingReadBehaviour) o0).$init(o1, i2);
        api.com.fasterxml.jackson.core.Base64Variant$PaddingReadBehaviour.PADDING_FORBIDDEN = o0;
        o1 = api.com.fasterxml.jackson.core.Base64Variant$PaddingReadBehaviour.$allocate();
        o2 = "PADDING_REQUIRED";
        i3 = 1;
        ((api.com.fasterxml.jackson.core.Base64Variant$PaddingReadBehaviour) o1).$init(o2, i3);
        api.com.fasterxml.jackson.core.Base64Variant$PaddingReadBehaviour.PADDING_REQUIRED = o1;
        o2 = api.com.fasterxml.jackson.core.Base64Variant$PaddingReadBehaviour.$allocate();
        o3 = "PADDING_ALLOWED";
        i4 = 2;
        ((api.com.fasterxml.jackson.core.Base64Variant$PaddingReadBehaviour) o2).$init(o3, i4);
        api.com.fasterxml.jackson.core.Base64Variant$PaddingReadBehaviour.PADDING_ALLOWED = o2;
        o0 = new api.com.fasterxml.jackson.core.Base64Variant$PaddingReadBehaviour[] {(api.com.fasterxml.jackson.core.Base64Variant$PaddingReadBehaviour) o0, (api.com.fasterxml.jackson.core.Base64Variant$PaddingReadBehaviour) o1, (api.com.fasterxml.jackson.core.Base64Variant$PaddingReadBehaviour) o2};
        api.com.fasterxml.jackson.core.Base64Variant$PaddingReadBehaviour.$VALUES = o0;
        return;
    }

    /** <init>(Ljava/lang/String;I)V */
    public static void initialize(Object self, Object arg1, int arg2) throws Throwable {
        ((api.java.lang.Enum) self).$init(arg1, arg2);
        return;
    }

    /** valueOf(Ljava/lang/String;)Lcom/fasterxml/jackson/core/Base64Variant$PaddingReadBehaviour; */
    public static Object valueOf(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.core.Base64Variant$PaddingReadBehaviour.class;
        arg1 = api.java.lang.Enum.valueOf(o0, arg1);
        arg1 = bridge.Runtime.cast(arg1, api.com.fasterxml.jackson.core.Base64Variant$PaddingReadBehaviour.class);
        return arg1;
    }

    /** values()[Lcom/fasterxml/jackson/core/Base64Variant$PaddingReadBehaviour; */
    public static Object values() throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.core.Base64Variant$PaddingReadBehaviour.$VALUES;
        o0 = ((api.arrays.api_com_fasterxml_jackson_core_Base64Variant$PaddingReadBehaviour$1) o0).$clone();
        o0 = bridge.Runtime.cast(o0, api.com.fasterxml.jackson.core.Base64Variant$PaddingReadBehaviour[].class);
        return o0;
    }
}
