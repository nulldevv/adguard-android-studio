package lowered.com.fasterxml.jackson.databind.deser.impl;

/** com.fasterxml.jackson.databind.deser.impl.ObjectIdValueProperty */
public final class ObjectIdValueProperty {
    public static final long serialVersionUID = 1L;
    /** Lcom/fasterxml/jackson/databind/deser/impl/ObjectIdReader; */
    public Object _objectIdReader;

    /** <init>(Lcom/fasterxml/jackson/databind/deser/impl/ObjectIdReader;Lcom/fasterxml/jackson/databind/PropertyMetadata;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.com.fasterxml.jackson.databind.deser.impl.ObjectIdReader) arg1).propertyName;
        o1 = ((api.com.fasterxml.jackson.databind.deser.impl.ObjectIdReader) arg1).getIdType();
        o2 = ((api.com.fasterxml.jackson.databind.deser.impl.ObjectIdReader) arg1).getDeserializer();
        ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) self).$init$2(o0, o1, arg2, o2);
        ((api.com.fasterxml.jackson.databind.deser.impl.ObjectIdValueProperty) self)._objectIdReader = arg1;
        return;
    }

    /** <init>(Lcom/fasterxml/jackson/databind/deser/impl/ObjectIdValueProperty;Lcom/fasterxml/jackson/databind/JsonDeserializer;Lcom/fasterxml/jackson/databind/deser/NullValueProvider;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) self).$init(arg1, arg2, arg3);
        arg1 = ((api.com.fasterxml.jackson.databind.deser.impl.ObjectIdValueProperty) arg1)._objectIdReader;
        ((api.com.fasterxml.jackson.databind.deser.impl.ObjectIdValueProperty) self)._objectIdReader = arg1;
        return;
    }

    /** <init>(Lcom/fasterxml/jackson/databind/deser/impl/ObjectIdValueProperty;Lcom/fasterxml/jackson/databind/PropertyName;)V */
    public static void initialize$3(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) self).$init(arg1, arg2);
        arg1 = ((api.com.fasterxml.jackson.databind.deser.impl.ObjectIdValueProperty) arg1)._objectIdReader;
        ((api.com.fasterxml.jackson.databind.deser.impl.ObjectIdValueProperty) self)._objectIdReader = arg1;
        return;
    }

    /** deserializeAndSet(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;Ljava/lang/Object;)V */
    public static void deserializeAndSet(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.com.fasterxml.jackson.databind.deser.impl.ObjectIdValueProperty) self).deserializeSetAndReturn(arg1, arg2, arg3);
        return;
    }

    /** deserializeSetAndReturn(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object deserializeSetAndReturn(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.fasterxml.jackson.core.JsonToken.VALUE_NULL;
                    i0 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).hasToken(o0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
                case 2:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) self)._valueDeserializer;
                    arg1 = ((api.com.fasterxml.jackson.databind.JsonDeserializer) o0).deserialize(arg1, arg2);
                    o0 = ((api.com.fasterxml.jackson.databind.deser.impl.ObjectIdValueProperty) self)._objectIdReader;
                    o1 = ((api.com.fasterxml.jackson.databind.deser.impl.ObjectIdReader) o0).generator;
                    o0 = ((api.com.fasterxml.jackson.databind.deser.impl.ObjectIdReader) o0).resolver;
                    arg2 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).findObjectId(arg1, o1, o0);
                    ((api.com.fasterxml.jackson.databind.deser.impl.ReadableObjectId) arg2).bindItem(arg3);
                    arg2 = ((api.com.fasterxml.jackson.databind.deser.impl.ObjectIdValueProperty) self)._objectIdReader;
                    arg2 = ((api.com.fasterxml.jackson.databind.deser.impl.ObjectIdReader) arg2).idProperty;
                    if (arg2 == null) { block = 4; continue; }
                case 3:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) arg2).setAndReturn(arg3, arg1);
                    return arg1;
                case 4:
                    return arg3;
            }
        }
    }

    /** getAnnotation(Ljava/lang/Class;)Ljava/lang/annotation/Annotation; */
    public static Object getAnnotation(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        iA1 = 0;
        arg1 = null;
        return arg1;
    }

    /** getMember()Lcom/fasterxml/jackson/databind/introspect/AnnotatedMember; */
    public static Object getMember(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return o0;
    }

    /** set(Ljava/lang/Object;Ljava/lang/Object;)V */
    public static void set(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.com.fasterxml.jackson.databind.deser.impl.ObjectIdValueProperty) self).setAndReturn(arg1, arg2);
        return;
    }

    /** setAndReturn(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object setAndReturn(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.impl.ObjectIdValueProperty) self)._objectIdReader;
                    o0 = ((api.com.fasterxml.jackson.databind.deser.impl.ObjectIdReader) o0).idProperty;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) o0).setAndReturn(arg1, arg2);
                    return arg1;
                case 2:
                    arg1 = api.java.lang.UnsupportedOperationException.$allocate();
                    arg2 = "Should not call set() on ObjectIdProperty that has no SettableBeanProperty";
                    ((api.java.lang.UnsupportedOperationException) arg1).$init(arg2);
                    throw (Throwable) arg1;
            }
        }
    }

    /** withName(Lcom/fasterxml/jackson/databind/PropertyName;)Lcom/fasterxml/jackson/databind/deser/SettableBeanProperty; */
    public static Object withName(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.databind.deser.impl.ObjectIdValueProperty.$allocate();
        ((api.com.fasterxml.jackson.databind.deser.impl.ObjectIdValueProperty) o0).$init$2(self, arg1);
        return o0;
    }

    /** withNullProvider(Lcom/fasterxml/jackson/databind/deser/NullValueProvider;)Lcom/fasterxml/jackson/databind/deser/SettableBeanProperty; */
    public static Object withNullProvider(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.com.fasterxml.jackson.databind.deser.impl.ObjectIdValueProperty.$allocate();
        o1 = ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) self)._valueDeserializer;
        ((api.com.fasterxml.jackson.databind.deser.impl.ObjectIdValueProperty) o0).$init(self, o1, arg1);
        return o0;
    }

    /** withValueDeserializer(Lcom/fasterxml/jackson/databind/JsonDeserializer;)Lcom/fasterxml/jackson/databind/deser/SettableBeanProperty; */
    public static Object withValueDeserializer(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) self)._valueDeserializer;
                    if (o0 != arg1) { block = 2; continue; }
                case 1:
                    return self;
                case 2:
                    o1 = ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) self)._nullProvider;
                    if (o0 != o1) { block = 4; continue; }
                case 3:
                    o1 = arg1;
                case 4:
                    o0 = api.com.fasterxml.jackson.databind.deser.impl.ObjectIdValueProperty.$allocate();
                    ((api.com.fasterxml.jackson.databind.deser.impl.ObjectIdValueProperty) o0).$init(self, arg1, o1);
                    return o0;
            }
        }
    }
}
