package lowered.com.fasterxml.jackson.databind.ser.std;

/** MapProperty.java (com.fasterxml.jackson.databind.ser.std.MapProperty) */
public final class MapProperty {
    /** Lcom/fasterxml/jackson/databind/BeanProperty; */
    public static Object BOGUS_PROP;
    public static final long serialVersionUID = 1L;
    /** Ljava/lang/Object; */
    public Object _key;
    /** Lcom/fasterxml/jackson/databind/JsonSerializer; */
    public Object _keySerializer;
    /** Lcom/fasterxml/jackson/databind/BeanProperty; */
    public Object _property;
    /** Lcom/fasterxml/jackson/databind/jsontype/TypeSerializer; */
    public Object _typeSerializer;
    /** Ljava/lang/Object; */
    public Object _value;
    /** Lcom/fasterxml/jackson/databind/JsonSerializer; */
    public Object _valueSerializer;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.databind.BeanProperty$Bogus.$allocate();
        ((api.com.fasterxml.jackson.databind.BeanProperty$Bogus) o0).$init();
        api.com.fasterxml.jackson.databind.ser.std.MapProperty.BOGUS_PROP = o0;
        return;
    }

    /** <init>(Lcom/fasterxml/jackson/databind/jsontype/TypeSerializer;Lcom/fasterxml/jackson/databind/BeanProperty;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 != null) { block = 2; continue; }
                case 1:
                    o0 = api.com.fasterxml.jackson.databind.PropertyMetadata.STD_REQUIRED_OR_OPTIONAL;
                    block = 3; continue;
                case 2:
                    o0 = ((api.com.fasterxml.jackson.databind.BeanProperty) arg2).getMetadata();
                case 3:
                    ((api.com.fasterxml.jackson.databind.ser.PropertyWriter) self).$init(o0);
                    ((api.com.fasterxml.jackson.databind.ser.std.MapProperty) self)._typeSerializer = arg1;
                    if (arg2 != null) { block = 5; continue; }
                case 4:
                    arg2 = api.com.fasterxml.jackson.databind.ser.std.MapProperty.BOGUS_PROP;
                case 5:
                    ((api.com.fasterxml.jackson.databind.ser.std.MapProperty) self)._property = arg2;
                    return;
            }
        }
    }

    /** depositSchemaProperty(Lcom/fasterxml/jackson/databind/jsonFormatVisitors/JsonObjectFormatVisitor;Lcom/fasterxml/jackson/databind/SerializerProvider;)V */
    public static void depositSchemaProperty(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.ser.std.MapProperty) self)._property;
        ((api.com.fasterxml.jackson.databind.BeanProperty) o0).depositSchemaProperty(arg1, arg2);
        return;
    }

    /** depositSchemaProperty(Lcom/fasterxml/jackson/databind/node/ObjectNode;Lcom/fasterxml/jackson/databind/SerializerProvider;)V */
    public static void depositSchemaProperty$2(Object self, Object arg1, Object arg2) throws Throwable {
        return;
    }

    /** getAnnotation(Ljava/lang/Class;)Ljava/lang/annotation/Annotation; */
    public static Object getAnnotation(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.ser.std.MapProperty) self)._property;
        arg1 = ((api.com.fasterxml.jackson.databind.BeanProperty) o0).getAnnotation(arg1);
        return arg1;
    }

    /** getContextAnnotation(Ljava/lang/Class;)Ljava/lang/annotation/Annotation; */
    public static Object getContextAnnotation(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.ser.std.MapProperty) self)._property;
        arg1 = ((api.com.fasterxml.jackson.databind.BeanProperty) o0).getContextAnnotation(arg1);
        return arg1;
    }

    /** getFullName()Lcom/fasterxml/jackson/databind/PropertyName; */
    public static Object getFullName(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.com.fasterxml.jackson.databind.PropertyName.$allocate();
        o1 = ((api.com.fasterxml.jackson.databind.ser.std.MapProperty) self).getName();
        ((api.com.fasterxml.jackson.databind.PropertyName) o0).$init(o1);
        return o0;
    }

    /** getMember()Lcom/fasterxml/jackson/databind/introspect/AnnotatedMember; */
    public static Object getMember(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.ser.std.MapProperty) self)._property;
        o0 = ((api.com.fasterxml.jackson.databind.BeanProperty) o0).getMember();
        return o0;
    }

    /** getName()Ljava/lang/String; */
    public static Object getName(Object self) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.ser.std.MapProperty) self)._key;
                    i1 = (o0 instanceof api.java.lang.String ? 1 : 0);
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    o0 = bridge.Runtime.cast(o0, api.java.lang.String.class);
                    return o0;
                case 2:
                    o0 = api.java.lang.String.valueOf(o0);
                    return o0;
            }
        }
    }

    /** getType()Lcom/fasterxml/jackson/databind/JavaType; */
    public static Object getType(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.ser.std.MapProperty) self)._property;
        o0 = ((api.com.fasterxml.jackson.databind.BeanProperty) o0).getType();
        return o0;
    }

    /** getValue()Ljava/lang/Object; */
    public static Object getValue(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.ser.std.MapProperty) self)._value;
        return o0;
    }

    /** getWrapperName()Lcom/fasterxml/jackson/databind/PropertyName; */
    public static Object getWrapperName(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.ser.std.MapProperty) self)._property;
        o0 = ((api.com.fasterxml.jackson.databind.BeanProperty) o0).getWrapperName();
        return o0;
    }

    /** reset(Ljava/lang/Object;Lcom/fasterxml/jackson/databind/JsonSerializer;Lcom/fasterxml/jackson/databind/JsonSerializer;)V */
    public static void reset(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.ser.std.MapProperty) self)._value;
        ((api.com.fasterxml.jackson.databind.ser.std.MapProperty) self).reset(arg1, o0, arg2, arg3);
        return;
    }

    /** reset(Ljava/lang/Object;Ljava/lang/Object;Lcom/fasterxml/jackson/databind/JsonSerializer;Lcom/fasterxml/jackson/databind/JsonSerializer;)V */
    public static void reset$2(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        ((api.com.fasterxml.jackson.databind.ser.std.MapProperty) self)._key = arg1;
        ((api.com.fasterxml.jackson.databind.ser.std.MapProperty) self)._value = arg2;
        ((api.com.fasterxml.jackson.databind.ser.std.MapProperty) self)._keySerializer = arg3;
        ((api.com.fasterxml.jackson.databind.ser.std.MapProperty) self)._valueSerializer = arg4;
        return;
    }

    /** serializeAsElement(Ljava/lang/Object;Lcom/fasterxml/jackson/core/JsonGenerator;Lcom/fasterxml/jackson/databind/SerializerProvider;)V */
    public static void serializeAsElement(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.com.fasterxml.jackson.databind.ser.std.MapProperty) self)._typeSerializer;
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    arg1 = ((api.com.fasterxml.jackson.databind.ser.std.MapProperty) self)._valueSerializer;
                    o0 = ((api.com.fasterxml.jackson.databind.ser.std.MapProperty) self)._value;
                    ((api.com.fasterxml.jackson.databind.JsonSerializer) arg1).serialize(o0, arg2, arg3);
                    block = 3; continue;
                case 2:
                    o0 = ((api.com.fasterxml.jackson.databind.ser.std.MapProperty) self)._valueSerializer;
                    o1 = ((api.com.fasterxml.jackson.databind.ser.std.MapProperty) self)._value;
                    ((api.com.fasterxml.jackson.databind.JsonSerializer) o0).serializeWithType(o1, arg2, arg3, arg1);
                case 3:
                    return;
            }
        }
    }

    /** serializeAsField(Ljava/lang/Object;Lcom/fasterxml/jackson/core/JsonGenerator;Lcom/fasterxml/jackson/databind/SerializerProvider;)V */
    public static void serializeAsField(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.com.fasterxml.jackson.databind.ser.std.MapProperty) self)._keySerializer;
                    o0 = ((api.com.fasterxml.jackson.databind.ser.std.MapProperty) self)._key;
                    ((api.com.fasterxml.jackson.databind.JsonSerializer) arg1).serialize(o0, arg2, arg3);
                    arg1 = ((api.com.fasterxml.jackson.databind.ser.std.MapProperty) self)._typeSerializer;
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    arg1 = ((api.com.fasterxml.jackson.databind.ser.std.MapProperty) self)._valueSerializer;
                    o0 = ((api.com.fasterxml.jackson.databind.ser.std.MapProperty) self)._value;
                    ((api.com.fasterxml.jackson.databind.JsonSerializer) arg1).serialize(o0, arg2, arg3);
                    block = 3; continue;
                case 2:
                    o0 = ((api.com.fasterxml.jackson.databind.ser.std.MapProperty) self)._valueSerializer;
                    o1 = ((api.com.fasterxml.jackson.databind.ser.std.MapProperty) self)._value;
                    ((api.com.fasterxml.jackson.databind.JsonSerializer) o0).serializeWithType(o1, arg2, arg3, arg1);
                case 3:
                    return;
            }
        }
    }

    /** serializeAsOmittedField(Ljava/lang/Object;Lcom/fasterxml/jackson/core/JsonGenerator;Lcom/fasterxml/jackson/databind/SerializerProvider;)V */
    public static void serializeAsOmittedField(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA1 = ((api.com.fasterxml.jackson.core.JsonGenerator) arg2).canOmitFields();
                    if (iA1 != 0) { block = 2; continue; }
                case 1:
                    arg1 = ((api.com.fasterxml.jackson.databind.ser.std.MapProperty) self).getName();
                    ((api.com.fasterxml.jackson.core.JsonGenerator) arg2).writeOmittedField(arg1);
                case 2:
                    return;
            }
        }
    }

    /** serializeAsPlaceholder(Ljava/lang/Object;Lcom/fasterxml/jackson/core/JsonGenerator;Lcom/fasterxml/jackson/databind/SerializerProvider;)V */
    public static void serializeAsPlaceholder(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.com.fasterxml.jackson.core.JsonGenerator) arg2).writeNull();
        return;
    }

    /** setValue(Ljava/lang/Object;)V */
    public static void setValue(Object self, Object arg1) throws Throwable {
        ((api.com.fasterxml.jackson.databind.ser.std.MapProperty) self)._value = arg1;
        return;
    }
}
