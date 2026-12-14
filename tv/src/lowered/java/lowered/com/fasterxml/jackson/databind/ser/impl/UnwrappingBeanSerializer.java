package lowered.com.fasterxml.jackson.databind.ser.impl;

/** com.fasterxml.jackson.databind.ser.impl.UnwrappingBeanSerializer */
public final class UnwrappingBeanSerializer {
    public static final long serialVersionUID = 1L;
    /** Lcom/fasterxml/jackson/databind/util/NameTransformer; */
    public Object _nameTransformer;

    /** <init>(Lcom/fasterxml/jackson/databind/ser/impl/UnwrappingBeanSerializer;Lcom/fasterxml/jackson/databind/ser/impl/ObjectIdWriter;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.com.fasterxml.jackson.databind.ser.std.BeanSerializerBase) self).$init(arg1, arg2);
        arg1 = ((api.com.fasterxml.jackson.databind.ser.impl.UnwrappingBeanSerializer) arg1)._nameTransformer;
        ((api.com.fasterxml.jackson.databind.ser.impl.UnwrappingBeanSerializer) self)._nameTransformer = arg1;
        return;
    }

    /** <init>(Lcom/fasterxml/jackson/databind/ser/impl/UnwrappingBeanSerializer;Lcom/fasterxml/jackson/databind/ser/impl/ObjectIdWriter;Ljava/lang/Object;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.com.fasterxml.jackson.databind.ser.std.BeanSerializerBase) self).$init(arg1, arg2, arg3);
        arg1 = ((api.com.fasterxml.jackson.databind.ser.impl.UnwrappingBeanSerializer) arg1)._nameTransformer;
        ((api.com.fasterxml.jackson.databind.ser.impl.UnwrappingBeanSerializer) self)._nameTransformer = arg1;
        return;
    }

    /** <init>(Lcom/fasterxml/jackson/databind/ser/impl/UnwrappingBeanSerializer;Ljava/util/Set;)V */
    public static void initialize$3(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.com.fasterxml.jackson.databind.ser.impl.UnwrappingBeanSerializer) self).$init(arg1, arg2, o0);
        return;
    }

    /** <init>(Lcom/fasterxml/jackson/databind/ser/impl/UnwrappingBeanSerializer;Ljava/util/Set;Ljava/util/Set;)V */
    public static void initialize$4(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.com.fasterxml.jackson.databind.ser.std.BeanSerializerBase) self).$init$2(arg1, arg2, arg3);
        arg1 = ((api.com.fasterxml.jackson.databind.ser.impl.UnwrappingBeanSerializer) arg1)._nameTransformer;
        ((api.com.fasterxml.jackson.databind.ser.impl.UnwrappingBeanSerializer) self)._nameTransformer = arg1;
        return;
    }

    /** <init>(Lcom/fasterxml/jackson/databind/ser/impl/UnwrappingBeanSerializer;[Lcom/fasterxml/jackson/databind/ser/BeanPropertyWriter;[Lcom/fasterxml/jackson/databind/ser/BeanPropertyWriter;)V */
    public static void initialize$5(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.com.fasterxml.jackson.databind.ser.std.BeanSerializerBase) self).$init$3(arg1, arg2, arg3);
        arg1 = ((api.com.fasterxml.jackson.databind.ser.impl.UnwrappingBeanSerializer) arg1)._nameTransformer;
        ((api.com.fasterxml.jackson.databind.ser.impl.UnwrappingBeanSerializer) self)._nameTransformer = arg1;
        return;
    }

    /** <init>(Lcom/fasterxml/jackson/databind/ser/std/BeanSerializerBase;Lcom/fasterxml/jackson/databind/util/NameTransformer;)V */
    public static void initialize$6(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.com.fasterxml.jackson.databind.ser.std.BeanSerializerBase) self).$init$2(arg1, arg2);
        ((api.com.fasterxml.jackson.databind.ser.impl.UnwrappingBeanSerializer) self)._nameTransformer = arg2;
        return;
    }

    /** asArraySerializer()Lcom/fasterxml/jackson/databind/ser/std/BeanSerializerBase; */
    public static Object asArraySerializer(Object self) throws Throwable {
        return self;
    }

    /** isUnwrappingSerializer()Z */
    public static int isUnwrappingSerializer(Object self) throws Throwable {
        int i0 = 0;
        i0 = 1;
        return i0;
    }

    /** serialize(Ljava/lang/Object;Lcom/fasterxml/jackson/core/JsonGenerator;Lcom/fasterxml/jackson/databind/SerializerProvider;)V */
    public static void serialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.com.fasterxml.jackson.core.JsonGenerator) arg2).setCurrentValue(arg1);
                    o0 = ((api.com.fasterxml.jackson.databind.ser.std.BeanSerializerBase) self)._objectIdWriter;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    ((api.com.fasterxml.jackson.databind.ser.std.BeanSerializerBase) self)._serializeWithObjectId(arg1, arg2, arg3, i0);
                    return;
                case 2:
                    o0 = ((api.com.fasterxml.jackson.databind.ser.std.BeanSerializerBase) self)._propertyFilterId;
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    ((api.com.fasterxml.jackson.databind.ser.std.BeanSerializerBase) self).serializeFieldsFiltered(arg1, arg2, arg3);
                    block = 5; continue;
                case 4:
                    ((api.com.fasterxml.jackson.databind.ser.std.BeanSerializerBase) self).serializeFields(arg1, arg2, arg3);
                case 5:
                    return;
            }
        }
    }

    /** serializeWithType(Ljava/lang/Object;Lcom/fasterxml/jackson/core/JsonGenerator;Lcom/fasterxml/jackson/databind/SerializerProvider;Lcom/fasterxml/jackson/databind/jsontype/TypeSerializer;)V */
    public static void serializeWithType(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.fasterxml.jackson.databind.SerializationFeature.FAIL_ON_UNWRAPPED_TYPE_IDENTIFIERS;
                    i0 = ((api.com.fasterxml.jackson.databind.SerializerProvider) arg3).isEnabled(o0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.databind.ser.std.StdSerializer) self).handledType();
                    o1 = "Unwrapped property requires use of type information: cannot serialize without disabling `SerializationFeature.FAIL_ON_UNWRAPPED_TYPE_IDENTIFIERS`";
                    ((api.com.fasterxml.jackson.databind.DatabindContext) arg3).reportBadDefinition$2(o0, o1);
                case 2:
                    ((api.com.fasterxml.jackson.core.JsonGenerator) arg2).setCurrentValue(arg1);
                    o0 = ((api.com.fasterxml.jackson.databind.ser.std.BeanSerializerBase) self)._objectIdWriter;
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    ((api.com.fasterxml.jackson.databind.ser.std.BeanSerializerBase) self)._serializeWithObjectId(arg1, arg2, arg3, arg4);
                    return;
                case 4:
                    arg4 = ((api.com.fasterxml.jackson.databind.ser.std.BeanSerializerBase) self)._propertyFilterId;
                    if (arg4 == null) { block = 6; continue; }
                case 5:
                    ((api.com.fasterxml.jackson.databind.ser.std.BeanSerializerBase) self).serializeFieldsFiltered(arg1, arg2, arg3);
                    block = 7; continue;
                case 6:
                    ((api.com.fasterxml.jackson.databind.ser.std.BeanSerializerBase) self).serializeFields(arg1, arg2, arg3);
                case 7:
                    return;
            }
        }
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        o1 = "UnwrappingBeanSerializer for ";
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
        o0 = api.com.fasterxml.jackson.databind.ser.impl.UnwrappingBeanSerializer.$allocate();
        ((api.com.fasterxml.jackson.databind.ser.impl.UnwrappingBeanSerializer) o0).$init(self, arg1, arg2);
        return o0;
    }

    /** withFilterId(Ljava/lang/Object;)Lcom/fasterxml/jackson/databind/JsonSerializer; */
    public static Object withFilterId(Object self, Object arg1) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.databind.ser.impl.UnwrappingBeanSerializer) self).withFilterId(arg1);
        return arg1;
    }

    /** withFilterId(Ljava/lang/Object;)Lcom/fasterxml/jackson/databind/ser/std/BeanSerializerBase; */
    public static Object withFilterId$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.com.fasterxml.jackson.databind.ser.impl.UnwrappingBeanSerializer.$allocate();
        o1 = ((api.com.fasterxml.jackson.databind.ser.std.BeanSerializerBase) self)._objectIdWriter;
        ((api.com.fasterxml.jackson.databind.ser.impl.UnwrappingBeanSerializer) o0).$init$2(self, o1, arg1);
        return o0;
    }

    /** withObjectIdWriter(Lcom/fasterxml/jackson/databind/ser/impl/ObjectIdWriter;)Lcom/fasterxml/jackson/databind/ser/std/BeanSerializerBase; */
    public static Object withObjectIdWriter(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.databind.ser.impl.UnwrappingBeanSerializer.$allocate();
        ((api.com.fasterxml.jackson.databind.ser.impl.UnwrappingBeanSerializer) o0).$init$2(self, arg1);
        return o0;
    }

    /** withProperties([Lcom/fasterxml/jackson/databind/ser/BeanPropertyWriter;[Lcom/fasterxml/jackson/databind/ser/BeanPropertyWriter;)Lcom/fasterxml/jackson/databind/ser/std/BeanSerializerBase; */
    public static Object withProperties(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.databind.ser.impl.UnwrappingBeanSerializer.$allocate();
        ((api.com.fasterxml.jackson.databind.ser.impl.UnwrappingBeanSerializer) o0).$init$3(self, arg1, arg2);
        return o0;
    }
}
