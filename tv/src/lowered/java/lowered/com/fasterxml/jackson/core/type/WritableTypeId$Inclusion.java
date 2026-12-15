package lowered.com.fasterxml.jackson.core.type;

/** WritableTypeId.java (com.fasterxml.jackson.core.type.WritableTypeId$Inclusion) */
public final class WritableTypeId$Inclusion {
    /** [Lcom/fasterxml/jackson/core/type/WritableTypeId$Inclusion; */
    public static Object[] $VALUES;
    /** Lcom/fasterxml/jackson/core/type/WritableTypeId$Inclusion; */
    public static Object METADATA_PROPERTY;
    /** Lcom/fasterxml/jackson/core/type/WritableTypeId$Inclusion; */
    public static Object PARENT_PROPERTY;
    /** Lcom/fasterxml/jackson/core/type/WritableTypeId$Inclusion; */
    public static Object PAYLOAD_PROPERTY;
    /** Lcom/fasterxml/jackson/core/type/WritableTypeId$Inclusion; */
    public static Object WRAPPER_ARRAY;
    /** Lcom/fasterxml/jackson/core/type/WritableTypeId$Inclusion; */
    public static Object WRAPPER_OBJECT;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        o0 = api.com.fasterxml.jackson.core.type.WritableTypeId$Inclusion.$allocate();
        o1 = "WRAPPER_ARRAY";
        i2 = 0;
        o2 = null;
        ((api.com.fasterxml.jackson.core.type.WritableTypeId$Inclusion) o0).$init(o1, i2);
        api.com.fasterxml.jackson.core.type.WritableTypeId$Inclusion.WRAPPER_ARRAY = o0;
        o1 = api.com.fasterxml.jackson.core.type.WritableTypeId$Inclusion.$allocate();
        o2 = "WRAPPER_OBJECT";
        i3 = 1;
        ((api.com.fasterxml.jackson.core.type.WritableTypeId$Inclusion) o1).$init(o2, i3);
        api.com.fasterxml.jackson.core.type.WritableTypeId$Inclusion.WRAPPER_OBJECT = o1;
        o2 = api.com.fasterxml.jackson.core.type.WritableTypeId$Inclusion.$allocate();
        o3 = "METADATA_PROPERTY";
        i4 = 2;
        ((api.com.fasterxml.jackson.core.type.WritableTypeId$Inclusion) o2).$init(o3, i4);
        api.com.fasterxml.jackson.core.type.WritableTypeId$Inclusion.METADATA_PROPERTY = o2;
        o3 = api.com.fasterxml.jackson.core.type.WritableTypeId$Inclusion.$allocate();
        o4 = "PAYLOAD_PROPERTY";
        i5 = 3;
        ((api.com.fasterxml.jackson.core.type.WritableTypeId$Inclusion) o3).$init(o4, i5);
        api.com.fasterxml.jackson.core.type.WritableTypeId$Inclusion.PAYLOAD_PROPERTY = o3;
        o4 = api.com.fasterxml.jackson.core.type.WritableTypeId$Inclusion.$allocate();
        o5 = "PARENT_PROPERTY";
        i6 = 4;
        ((api.com.fasterxml.jackson.core.type.WritableTypeId$Inclusion) o4).$init(o5, i6);
        api.com.fasterxml.jackson.core.type.WritableTypeId$Inclusion.PARENT_PROPERTY = o4;
        o0 = new api.com.fasterxml.jackson.core.type.WritableTypeId$Inclusion[] {(api.com.fasterxml.jackson.core.type.WritableTypeId$Inclusion) o0, (api.com.fasterxml.jackson.core.type.WritableTypeId$Inclusion) o1, (api.com.fasterxml.jackson.core.type.WritableTypeId$Inclusion) o2, (api.com.fasterxml.jackson.core.type.WritableTypeId$Inclusion) o3, (api.com.fasterxml.jackson.core.type.WritableTypeId$Inclusion) o4};
        api.com.fasterxml.jackson.core.type.WritableTypeId$Inclusion.$VALUES = o0;
        return;
    }

    /** <init>(Ljava/lang/String;I)V */
    public static void initialize(Object self, Object arg1, int arg2) throws Throwable {
        ((api.java.lang.Enum) self).$init(arg1, arg2);
        return;
    }

    /** valueOf(Ljava/lang/String;)Lcom/fasterxml/jackson/core/type/WritableTypeId$Inclusion; */
    public static Object valueOf(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.core.type.WritableTypeId$Inclusion.class;
        arg1 = api.java.lang.Enum.valueOf(o0, arg1);
        arg1 = bridge.Runtime.cast(arg1, api.com.fasterxml.jackson.core.type.WritableTypeId$Inclusion.class);
        return arg1;
    }

    /** values()[Lcom/fasterxml/jackson/core/type/WritableTypeId$Inclusion; */
    public static Object values() throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.core.type.WritableTypeId$Inclusion.$VALUES;
        o0 = ((api.arrays.api_com_fasterxml_jackson_core_type_WritableTypeId$Inclusion$1) o0).$clone();
        o0 = bridge.Runtime.cast(o0, api.com.fasterxml.jackson.core.type.WritableTypeId$Inclusion[].class);
        return o0;
    }

    /** requiresObjectContext()Z */
    public static int requiresObjectContext(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.fasterxml.jackson.core.type.WritableTypeId$Inclusion.METADATA_PROPERTY;
                    if (self == o0) { block = 4; continue; }
                case 1:
                    o0 = api.com.fasterxml.jackson.core.type.WritableTypeId$Inclusion.PAYLOAD_PROPERTY;
                    if (self != o0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    i0 = 0;
                    o0 = null;
                    block = 5; continue;
                case 4:
                    i0 = 1;
                case 5:
                    return i0;
            }
        }
    }
}
