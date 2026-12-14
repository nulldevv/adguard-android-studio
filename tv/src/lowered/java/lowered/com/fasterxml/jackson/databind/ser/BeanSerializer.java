package lowered.com.fasterxml.jackson.databind.ser;

/** com.fasterxml.jackson.databind.ser.BeanSerializer */
public final class BeanSerializer {
    public static final long serialVersionUID = 29L;

    /** <init>(Lcom/fasterxml/jackson/databind/JavaType;Lcom/fasterxml/jackson/databind/ser/BeanSerializerBuilder;[Lcom/fasterxml/jackson/databind/ser/BeanPropertyWriter;[Lcom/fasterxml/jackson/databind/ser/BeanPropertyWriter;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        ((api.com.fasterxml.jackson.databind.ser.std.BeanSerializerBase) self).$init(arg1, arg2, arg3, arg4);
        return;
    }

    /** <init>(Lcom/fasterxml/jackson/databind/ser/std/BeanSerializerBase;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        ((api.com.fasterxml.jackson.databind.ser.std.BeanSerializerBase) self).$init(arg1);
        return;
    }

    /** <init>(Lcom/fasterxml/jackson/databind/ser/std/BeanSerializerBase;Lcom/fasterxml/jackson/databind/ser/impl/ObjectIdWriter;)V */
    public static void initialize$3(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.com.fasterxml.jackson.databind.ser.std.BeanSerializerBase) self).$init(arg1, arg2);
        return;
    }

    /** <init>(Lcom/fasterxml/jackson/databind/ser/std/BeanSerializerBase;Lcom/fasterxml/jackson/databind/ser/impl/ObjectIdWriter;Ljava/lang/Object;)V */
    public static void initialize$4(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.com.fasterxml.jackson.databind.ser.std.BeanSerializerBase) self).$init(arg1, arg2, arg3);
        return;
    }

    /** <init>(Lcom/fasterxml/jackson/databind/ser/std/BeanSerializerBase;Ljava/util/Set;Ljava/util/Set;)V */
    public static void initialize$5(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.com.fasterxml.jackson.databind.ser.std.BeanSerializerBase) self).$init$2(arg1, arg2, arg3);
        return;
    }

    /** <init>(Lcom/fasterxml/jackson/databind/ser/std/BeanSerializerBase;[Lcom/fasterxml/jackson/databind/ser/BeanPropertyWriter;[Lcom/fasterxml/jackson/databind/ser/BeanPropertyWriter;)V */
    public static void initialize$6(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.com.fasterxml.jackson.databind.ser.std.BeanSerializerBase) self).$init$3(arg1, arg2, arg3);
        return;
    }

    /** createDummy(Lcom/fasterxml/jackson/databind/JavaType;)Lcom/fasterxml/jackson/databind/ser/BeanSerializer; */
    public static Object createDummy(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        o0 = api.com.fasterxml.jackson.databind.ser.BeanSerializer.$allocate();
        i1 = 0;
        o1 = null;
        o2 = api.com.fasterxml.jackson.databind.ser.std.BeanSerializerBase.NO_PROPS;
        ((api.com.fasterxml.jackson.databind.ser.BeanSerializer) o0).$init(arg1, o1, o2, o1);
        return o0;
    }

    /** createDummy(Lcom/fasterxml/jackson/databind/JavaType;Lcom/fasterxml/jackson/databind/ser/BeanSerializerBuilder;)Lcom/fasterxml/jackson/databind/ser/BeanSerializer; */
    public static Object createDummy$2(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0;
        o0 = api.com.fasterxml.jackson.databind.ser.BeanSerializer.$allocate();
        o1 = api.com.fasterxml.jackson.databind.ser.std.BeanSerializerBase.NO_PROPS;
        i2 = 0;
        o2 = null;
        ((api.com.fasterxml.jackson.databind.ser.BeanSerializer) o0).$init(arg1, arg2, o1, o2);
        return o0;
    }

    /** asArraySerializer()Lcom/fasterxml/jackson/databind/ser/std/BeanSerializerBase; */
    public static Object asArraySerializer(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.ser.std.BeanSerializerBase) self)._objectIdWriter;
                    if (o0 != null) { block = 4; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.databind.ser.std.BeanSerializerBase) self)._anyGetterWriter;
                    if (o0 != null) { block = 4; continue; }
                case 2:
                    o0 = ((api.com.fasterxml.jackson.databind.ser.std.BeanSerializerBase) self)._propertyFilterId;
                    if (o0 != null) { block = 4; continue; }
                case 3:
                    o0 = api.com.fasterxml.jackson.databind.ser.impl.BeanAsArraySerializer.$allocate();
                    ((api.com.fasterxml.jackson.databind.ser.impl.BeanAsArraySerializer) o0).$init(self);
                    return o0;
                case 4:
                    return self;
            }
        }
    }

    /** serialize(Ljava/lang/Object;Lcom/fasterxml/jackson/core/JsonGenerator;Lcom/fasterxml/jackson/databind/SerializerProvider;)V */
    public static void serialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.ser.std.BeanSerializerBase) self)._objectIdWriter;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.fasterxml.jackson.core.JsonGenerator) arg2).setCurrentValue(arg1);
                    i0 = 1;
                    ((api.com.fasterxml.jackson.databind.ser.std.BeanSerializerBase) self)._serializeWithObjectId(arg1, arg2, arg3, i0);
                    return;
                case 2:
                    ((api.com.fasterxml.jackson.core.JsonGenerator) arg2).writeStartObject(arg1);
                    o0 = ((api.com.fasterxml.jackson.databind.ser.std.BeanSerializerBase) self)._propertyFilterId;
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    ((api.com.fasterxml.jackson.databind.ser.std.BeanSerializerBase) self).serializeFieldsFiltered(arg1, arg2, arg3);
                    block = 5; continue;
                case 4:
                    ((api.com.fasterxml.jackson.databind.ser.std.BeanSerializerBase) self).serializeFields(arg1, arg2, arg3);
                case 5:
                    ((api.com.fasterxml.jackson.core.JsonGenerator) arg2).writeEndObject();
                    return;
            }
        }
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        o1 = "BeanSerializer for ";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = ((api.com.fasterxml.jackson.databind.ser.std.StdSerializer) self).handledType();
        o1 = ((api.java.lang.Class) o1).getName();
        ((api.java.lang.StringBuilder) o0).append(o1);
        o0 = ((api.java.lang.StringBuilder) o0).$toString();
        return o0;
    }

    /** unwrappingSerializer(Lcom/fasterxml/jackson/databind/util/NameTransformer;)Lcom/fasterxml/jackson/databind/JsonSerializer; */
    public static Object unwrappingSerializer(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.databind.ser.impl.UnwrappingBeanSerializer.$allocate();
        ((api.com.fasterxml.jackson.databind.ser.impl.UnwrappingBeanSerializer) o0).$init(self, arg1);
        return o0;
    }

    /** withByNameInclusion(Ljava/util/Set;Ljava/util/Set;)Lcom/fasterxml/jackson/databind/ser/std/BeanSerializerBase; */
    public static Object withByNameInclusion(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.databind.ser.BeanSerializer.$allocate();
        ((api.com.fasterxml.jackson.databind.ser.BeanSerializer) o0).$init(self, arg1, arg2);
        return o0;
    }

    /** withFilterId(Ljava/lang/Object;)Lcom/fasterxml/jackson/databind/JsonSerializer; */
    public static Object withFilterId(Object self, Object arg1) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.databind.ser.BeanSerializer) self).withFilterId(arg1);
        return arg1;
    }

    /** withFilterId(Ljava/lang/Object;)Lcom/fasterxml/jackson/databind/ser/std/BeanSerializerBase; */
    public static Object withFilterId$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.com.fasterxml.jackson.databind.ser.BeanSerializer.$allocate();
        o1 = ((api.com.fasterxml.jackson.databind.ser.std.BeanSerializerBase) self)._objectIdWriter;
        ((api.com.fasterxml.jackson.databind.ser.BeanSerializer) o0).$init$2(self, o1, arg1);
        return o0;
    }

    /** withObjectIdWriter(Lcom/fasterxml/jackson/databind/ser/impl/ObjectIdWriter;)Lcom/fasterxml/jackson/databind/ser/std/BeanSerializerBase; */
    public static Object withObjectIdWriter(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.com.fasterxml.jackson.databind.ser.BeanSerializer.$allocate();
        o1 = ((api.com.fasterxml.jackson.databind.ser.std.BeanSerializerBase) self)._propertyFilterId;
        ((api.com.fasterxml.jackson.databind.ser.BeanSerializer) o0).$init$2(self, arg1, o1);
        return o0;
    }

    /** withProperties([Lcom/fasterxml/jackson/databind/ser/BeanPropertyWriter;[Lcom/fasterxml/jackson/databind/ser/BeanPropertyWriter;)Lcom/fasterxml/jackson/databind/ser/std/BeanSerializerBase; */
    public static Object withProperties(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.databind.ser.BeanSerializer.$allocate();
        ((api.com.fasterxml.jackson.databind.ser.BeanSerializer) o0).$init$3(self, arg1, arg2);
        return o0;
    }
}
