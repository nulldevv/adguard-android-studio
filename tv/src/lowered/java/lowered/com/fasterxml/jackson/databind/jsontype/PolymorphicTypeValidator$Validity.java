package lowered.com.fasterxml.jackson.databind.jsontype;

/** PolymorphicTypeValidator.java (com.fasterxml.jackson.databind.jsontype.PolymorphicTypeValidator$Validity) */
public final class PolymorphicTypeValidator$Validity {
    /** [Lcom/fasterxml/jackson/databind/jsontype/PolymorphicTypeValidator$Validity; */
    public static Object[] $VALUES;
    /** Lcom/fasterxml/jackson/databind/jsontype/PolymorphicTypeValidator$Validity; */
    public static Object ALLOWED;
    /** Lcom/fasterxml/jackson/databind/jsontype/PolymorphicTypeValidator$Validity; */
    public static Object DENIED;
    /** Lcom/fasterxml/jackson/databind/jsontype/PolymorphicTypeValidator$Validity; */
    public static Object INDETERMINATE;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i2 = 0, i3 = 0, i4 = 0;
        o0 = api.com.fasterxml.jackson.databind.jsontype.PolymorphicTypeValidator$Validity.$allocate();
        o1 = "ALLOWED";
        i2 = 0;
        o2 = null;
        ((api.com.fasterxml.jackson.databind.jsontype.PolymorphicTypeValidator$Validity) o0).$init(o1, i2);
        api.com.fasterxml.jackson.databind.jsontype.PolymorphicTypeValidator$Validity.ALLOWED = o0;
        o1 = api.com.fasterxml.jackson.databind.jsontype.PolymorphicTypeValidator$Validity.$allocate();
        o2 = "DENIED";
        i3 = 1;
        ((api.com.fasterxml.jackson.databind.jsontype.PolymorphicTypeValidator$Validity) o1).$init(o2, i3);
        api.com.fasterxml.jackson.databind.jsontype.PolymorphicTypeValidator$Validity.DENIED = o1;
        o2 = api.com.fasterxml.jackson.databind.jsontype.PolymorphicTypeValidator$Validity.$allocate();
        o3 = "INDETERMINATE";
        i4 = 2;
        ((api.com.fasterxml.jackson.databind.jsontype.PolymorphicTypeValidator$Validity) o2).$init(o3, i4);
        api.com.fasterxml.jackson.databind.jsontype.PolymorphicTypeValidator$Validity.INDETERMINATE = o2;
        o0 = new api.com.fasterxml.jackson.databind.jsontype.PolymorphicTypeValidator$Validity[] {(api.com.fasterxml.jackson.databind.jsontype.PolymorphicTypeValidator$Validity) o0, (api.com.fasterxml.jackson.databind.jsontype.PolymorphicTypeValidator$Validity) o1, (api.com.fasterxml.jackson.databind.jsontype.PolymorphicTypeValidator$Validity) o2};
        api.com.fasterxml.jackson.databind.jsontype.PolymorphicTypeValidator$Validity.$VALUES = o0;
        return;
    }

    /** <init>(Ljava/lang/String;I)V */
    public static void initialize(Object self, Object arg1, int arg2) throws Throwable {
        ((api.java.lang.Enum) self).$init(arg1, arg2);
        return;
    }

    /** valueOf(Ljava/lang/String;)Lcom/fasterxml/jackson/databind/jsontype/PolymorphicTypeValidator$Validity; */
    public static Object valueOf(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.databind.jsontype.PolymorphicTypeValidator$Validity.class;
        arg1 = api.java.lang.Enum.valueOf(o0, arg1);
        arg1 = bridge.Runtime.cast(arg1, api.com.fasterxml.jackson.databind.jsontype.PolymorphicTypeValidator$Validity.class);
        return arg1;
    }

    /** values()[Lcom/fasterxml/jackson/databind/jsontype/PolymorphicTypeValidator$Validity; */
    public static Object values() throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.databind.jsontype.PolymorphicTypeValidator$Validity.$VALUES;
        o0 = ((api.arrays.api_com_fasterxml_jackson_databind_jsontype_PolymorphicTypeValidator$Validity$1) o0).$clone();
        o0 = bridge.Runtime.cast(o0, api.com.fasterxml.jackson.databind.jsontype.PolymorphicTypeValidator$Validity[].class);
        return o0;
    }
}
