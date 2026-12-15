package lowered.com.fasterxml.jackson.databind.ser;

/** VirtualBeanPropertyWriter.java (com.fasterxml.jackson.databind.ser.VirtualBeanPropertyWriter) */
public abstract class VirtualBeanPropertyWriter {
    public static final long serialVersionUID = 1L;

    /** value(Ljava/lang/Object;Lcom/fasterxml/jackson/core/JsonGenerator;Lcom/fasterxml/jackson/databind/SerializerProvider;)Ljava/lang/Object; */
    public abstract Object value(Object arg1, Object arg2, Object arg3);

    /** withConfig(Lcom/fasterxml/jackson/databind/cfg/MapperConfig;Lcom/fasterxml/jackson/databind/introspect/AnnotatedClass;Lcom/fasterxml/jackson/databind/introspect/BeanPropertyDefinition;Lcom/fasterxml/jackson/databind/JavaType;)Lcom/fasterxml/jackson/databind/ser/VirtualBeanPropertyWriter; */
    public abstract Object withConfig(Object arg1, Object arg2, Object arg3, Object arg4);

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter) self).$init();
        return;
    }

    /** <init>(Lcom/fasterxml/jackson/databind/introspect/BeanPropertyDefinition;Lcom/fasterxml/jackson/databind/util/Annotations;Lcom/fasterxml/jackson/databind/JavaType;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i4 = 0, i5 = 0, i6 = 0;
        o7 = ((api.com.fasterxml.jackson.databind.introspect.BeanPropertyDefinition) arg1).findInclusion();
        i4 = 0;
        o4 = null;
        i5 = 0;
        o5 = null;
        i6 = 0;
        o6 = null;
        o0 = self;
        o1 = arg1;
        o2 = arg2;
        o3 = arg3;
        ((api.com.fasterxml.jackson.databind.ser.VirtualBeanPropertyWriter) o0).$init(o1, o2, o3, o4, o5, o6, o7);
        return;
    }

    /** <init>(Lcom/fasterxml/jackson/databind/introspect/BeanPropertyDefinition;Lcom/fasterxml/jackson/databind/util/Annotations;Lcom/fasterxml/jackson/databind/JavaType;Lcom/fasterxml/jackson/databind/JsonSerializer;Lcom/fasterxml/jackson/databind/jsontype/TypeSerializer;Lcom/fasterxml/jackson/databind/JavaType;Lcom/fasterxml/jackson/annotation/JsonInclude$Value;)V */
    public static void initialize$3(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6, Object arg7) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null;
        int i8 = 0;
        i8 = 0;
        o8 = null;
        o0 = self;
        o1 = arg1;
        o2 = arg2;
        o3 = arg3;
        o4 = arg4;
        o5 = arg5;
        o6 = arg6;
        o7 = arg7;
        ((api.com.fasterxml.jackson.databind.ser.VirtualBeanPropertyWriter) o0).$init(o1, o2, o3, o4, o5, o6, o7, o8);
        return;
    }

    /** <init>(Lcom/fasterxml/jackson/databind/introspect/BeanPropertyDefinition;Lcom/fasterxml/jackson/databind/util/Annotations;Lcom/fasterxml/jackson/databind/JavaType;Lcom/fasterxml/jackson/databind/JsonSerializer;Lcom/fasterxml/jackson/databind/jsontype/TypeSerializer;Lcom/fasterxml/jackson/databind/JavaType;Lcom/fasterxml/jackson/annotation/JsonInclude$Value;[Ljava/lang/Class;)V */
    public static void initialize$4(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6, Object arg7, Object arg8) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o9 = null, o10 = null;
        int i8 = 0;
        o2 = ((api.com.fasterxml.jackson.databind.introspect.BeanPropertyDefinition) arg1).getPrimaryMember();
        i8 = api.com.fasterxml.jackson.databind.ser.VirtualBeanPropertyWriter._suppressNulls(arg7);
        o9 = api.com.fasterxml.jackson.databind.ser.VirtualBeanPropertyWriter._suppressableValue(arg7);
        o0 = self;
        o1 = arg1;
        o3 = arg2;
        o4 = arg3;
        o5 = arg4;
        o6 = arg5;
        o7 = arg6;
        o10 = arg8;
        ((api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter) o0).$init(o1, o2, o3, o4, o5, o6, o7, i8, o9, o10);
        return;
    }

    /** <init>(Lcom/fasterxml/jackson/databind/ser/VirtualBeanPropertyWriter;)V */
    public static void initialize$5(Object self, Object arg1) throws Throwable {
        ((api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter) self).$init(arg1);
        return;
    }

    /** <init>(Lcom/fasterxml/jackson/databind/ser/VirtualBeanPropertyWriter;Lcom/fasterxml/jackson/databind/PropertyName;)V */
    public static void initialize$6(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter) self).$init$2(arg1, arg2);
        return;
    }

    /** _suppressNulls(Lcom/fasterxml/jackson/annotation/JsonInclude$Value;)Z */
    public static int _suppressNulls(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    arg1 = ((api.com.fasterxml.jackson.annotation.JsonInclude$Value) arg1).getValueInclusion();
                    o1 = api.com.fasterxml.jackson.annotation.JsonInclude$Include.ALWAYS;
                    if (arg1 == o1) { block = 5; continue; }
                case 3:
                    o1 = api.com.fasterxml.jackson.annotation.JsonInclude$Include.USE_DEFAULTS;
                    if (arg1 == o1) { block = 5; continue; }
                case 4:
                    i0 = 1;
                case 5:
                    return i0;
            }
        }
    }

    /** _suppressableValue(Lcom/fasterxml/jackson/annotation/JsonInclude$Value;)Ljava/lang/Object; */
    public static Object _suppressableValue(Object arg1) throws Throwable {
        Object o0 = null;
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    arg1 = api.java.lang.Boolean.FALSE;
                    return arg1;
                case 2:
                    arg1 = ((api.com.fasterxml.jackson.annotation.JsonInclude$Value) arg1).getValueInclusion();
                    o0 = api.com.fasterxml.jackson.annotation.JsonInclude$Include.ALWAYS;
                    if (arg1 == o0) { block = 7; continue; }
                case 3:
                    o0 = api.com.fasterxml.jackson.annotation.JsonInclude$Include.NON_NULL;
                    if (arg1 == o0) { block = 7; continue; }
                case 4:
                    o0 = api.com.fasterxml.jackson.annotation.JsonInclude$Include.USE_DEFAULTS;
                    if (arg1 != o0) { block = 6; continue; }
                case 5:
                    block = 7; continue;
                case 6:
                    arg1 = api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter.MARKER_FOR_EMPTY;
                    return arg1;
                case 7:
                    iA0 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** isVirtual()Z */
    public static int isVirtual(Object self) throws Throwable {
        int i0 = 0;
        i0 = 1;
        return i0;
    }

    /** serializeAsElement(Ljava/lang/Object;Lcom/fasterxml/jackson/core/JsonGenerator;Lcom/fasterxml/jackson/databind/SerializerProvider;)V */
    public static void serializeAsElement(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.ser.VirtualBeanPropertyWriter) self).value(arg1, arg2, arg3);
                    if (o0 != null) { block = 5; continue; }
                case 1:
                    arg1 = ((api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter) self)._nullSerializer;
                    if (arg1 == null) { block = 3; continue; }
                case 2:
                    i0 = 0;
                    o0 = null;
                    ((api.com.fasterxml.jackson.databind.JsonSerializer) arg1).serialize(o0, arg2, arg3);
                    block = 4; continue;
                case 3:
                    ((api.com.fasterxml.jackson.core.JsonGenerator) arg2).writeNull();
                case 4:
                    return;
                case 5:
                    o1 = ((api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter) self)._serializer;
                    if (o1 != null) { block = 9; continue; }
                case 6:
                    o1 = ((api.java.lang.Object) o0).$getClass();
                    o2 = ((api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter) self)._dynamicSerializers;
                    o3 = ((api.com.fasterxml.jackson.databind.ser.impl.PropertySerializerMap) o2).serializerFor(o1);
                    if (o3 != null) { block = 8; continue; }
                case 7:
                    o1 = ((api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter) self)._findAndAddDynamic(o2, o1, arg3);
                    block = 9; continue;
                case 8:
                    o1 = o3;
                case 9:
                    o2 = ((api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter) self)._suppressableValue;
                    if (o2 == null) { block = 15; continue; }
                case 10:
                    o3 = api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter.MARKER_FOR_EMPTY;
                    if (o3 != o2) { block = 13; continue; }
                case 11:
                    i2 = ((api.com.fasterxml.jackson.databind.JsonSerializer) o1).isEmpty(arg3, o0);
                    if (i2 == 0) { block = 15; continue; }
                case 12:
                    ((api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter) self).serializeAsPlaceholder(arg1, arg2, arg3);
                    return;
                case 13:
                    i2 = ((api.java.lang.Object) o2).$equals(o0);
                    if (i2 == 0) { block = 15; continue; }
                case 14:
                    ((api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter) self).serializeAsPlaceholder(arg1, arg2, arg3);
                    return;
                case 15:
                    if (o0 != arg1) { block = 18; continue; }
                case 16:
                    iA1 = ((api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter) self)._handleSelfReference(arg1, arg2, arg3, o1);
                    if (iA1 == 0) { block = 18; continue; }
                case 17:
                    return;
                case 18:
                    arg1 = ((api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter) self)._typeSerializer;
                    if (arg1 != null) { block = 20; continue; }
                case 19:
                    ((api.com.fasterxml.jackson.databind.JsonSerializer) o1).serialize(o0, arg2, arg3);
                    block = 21; continue;
                case 20:
                    ((api.com.fasterxml.jackson.databind.JsonSerializer) o1).serializeWithType(o0, arg2, arg3, arg1);
                case 21:
                    return;
            }
        }
    }

    /** serializeAsField(Ljava/lang/Object;Lcom/fasterxml/jackson/core/JsonGenerator;Lcom/fasterxml/jackson/databind/SerializerProvider;)V */
    public static void serializeAsField(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.ser.VirtualBeanPropertyWriter) self).value(arg1, arg2, arg3);
                    if (o0 != null) { block = 4; continue; }
                case 1:
                    arg1 = ((api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter) self)._nullSerializer;
                    if (arg1 == null) { block = 3; continue; }
                case 2:
                    arg1 = ((api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter) self)._name;
                    ((api.com.fasterxml.jackson.core.JsonGenerator) arg2).writeFieldName$2(arg1);
                    arg1 = ((api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter) self)._nullSerializer;
                    i0 = 0;
                    o0 = null;
                    ((api.com.fasterxml.jackson.databind.JsonSerializer) arg1).serialize(o0, arg2, arg3);
                case 3:
                    return;
                case 4:
                    o1 = ((api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter) self)._serializer;
                    if (o1 != null) { block = 8; continue; }
                case 5:
                    o1 = ((api.java.lang.Object) o0).$getClass();
                    o2 = ((api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter) self)._dynamicSerializers;
                    o3 = ((api.com.fasterxml.jackson.databind.ser.impl.PropertySerializerMap) o2).serializerFor(o1);
                    if (o3 != null) { block = 7; continue; }
                case 6:
                    o1 = ((api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter) self)._findAndAddDynamic(o2, o1, arg3);
                    block = 8; continue;
                case 7:
                    o1 = o3;
                case 8:
                    o2 = ((api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter) self)._suppressableValue;
                    if (o2 == null) { block = 14; continue; }
                case 9:
                    o3 = api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter.MARKER_FOR_EMPTY;
                    if (o3 != o2) { block = 12; continue; }
                case 10:
                    i2 = ((api.com.fasterxml.jackson.databind.JsonSerializer) o1).isEmpty(arg3, o0);
                    if (i2 == 0) { block = 14; continue; }
                case 11:
                    return;
                case 12:
                    i2 = ((api.java.lang.Object) o2).$equals(o0);
                    if (i2 == 0) { block = 14; continue; }
                case 13:
                    return;
                case 14:
                    if (o0 != arg1) { block = 17; continue; }
                case 15:
                    iA1 = ((api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter) self)._handleSelfReference(arg1, arg2, arg3, o1);
                    if (iA1 == 0) { block = 17; continue; }
                case 16:
                    return;
                case 17:
                    arg1 = ((api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter) self)._name;
                    ((api.com.fasterxml.jackson.core.JsonGenerator) arg2).writeFieldName$2(arg1);
                    arg1 = ((api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter) self)._typeSerializer;
                    if (arg1 != null) { block = 19; continue; }
                case 18:
                    ((api.com.fasterxml.jackson.databind.JsonSerializer) o1).serialize(o0, arg2, arg3);
                    block = 20; continue;
                case 19:
                    ((api.com.fasterxml.jackson.databind.JsonSerializer) o1).serializeWithType(o0, arg2, arg3, arg1);
                case 20:
                    return;
            }
        }
    }
}
