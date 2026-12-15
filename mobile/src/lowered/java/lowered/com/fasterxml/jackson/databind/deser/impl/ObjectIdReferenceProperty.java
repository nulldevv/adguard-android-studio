package lowered.com.fasterxml.jackson.databind.deser.impl;

/** ObjectIdReferenceProperty.java (com.fasterxml.jackson.databind.deser.impl.ObjectIdReferenceProperty) */
public final class ObjectIdReferenceProperty {
    public static final long serialVersionUID = 1L;
    /** Lcom/fasterxml/jackson/databind/deser/SettableBeanProperty; */
    public Object _forward;

    /** <init>(Lcom/fasterxml/jackson/databind/deser/SettableBeanProperty;Lcom/fasterxml/jackson/databind/introspect/ObjectIdInfo;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) self).$init(arg1);
        ((api.com.fasterxml.jackson.databind.deser.impl.ObjectIdReferenceProperty) self)._forward = arg1;
        ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) self)._objectIdInfo = arg2;
        return;
    }

    /** <init>(Lcom/fasterxml/jackson/databind/deser/impl/ObjectIdReferenceProperty;Lcom/fasterxml/jackson/databind/JsonDeserializer;Lcom/fasterxml/jackson/databind/deser/NullValueProvider;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) self).$init(arg1, arg2, arg3);
        arg2 = ((api.com.fasterxml.jackson.databind.deser.impl.ObjectIdReferenceProperty) arg1)._forward;
        ((api.com.fasterxml.jackson.databind.deser.impl.ObjectIdReferenceProperty) self)._forward = arg2;
        arg1 = ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) arg1)._objectIdInfo;
        ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) self)._objectIdInfo = arg1;
        return;
    }

    /** <init>(Lcom/fasterxml/jackson/databind/deser/impl/ObjectIdReferenceProperty;Lcom/fasterxml/jackson/databind/PropertyName;)V */
    public static void initialize$3(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) self).$init(arg1, arg2);
        arg2 = ((api.com.fasterxml.jackson.databind.deser.impl.ObjectIdReferenceProperty) arg1)._forward;
        ((api.com.fasterxml.jackson.databind.deser.impl.ObjectIdReferenceProperty) self)._forward = arg2;
        arg1 = ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) arg1)._objectIdInfo;
        ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) self)._objectIdInfo = arg1;
        return;
    }

    /** deserializeAndSet(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;Ljava/lang/Object;)V */
    public static void deserializeAndSet(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.com.fasterxml.jackson.databind.deser.impl.ObjectIdReferenceProperty) self).deserializeSetAndReturn(arg1, arg2, arg3);
        return;
    }

    /** deserializeSetAndReturn(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object deserializeSetAndReturn(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        arg2 = ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) self).deserialize(arg1, arg2);
                        arg1 = ((api.com.fasterxml.jackson.databind.deser.impl.ObjectIdReferenceProperty) self).setAndReturn(arg3, arg2);
                    } catch (caught.api.com.fasterxml.jackson.databind.deser.UnresolvedForwardReference error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    return arg1;
                case 2:
                    arg2 = caughtError;
                    o0 = ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) self)._objectIdInfo;
                    if (o0 != null) { block = 6; continue; }
                case 3:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) self)._valueDeserializer;
                    o0 = ((api.com.fasterxml.jackson.databind.JsonDeserializer) o0).getObjectIdReader();
                    if (o0 == null) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    arg3 = "Unresolved forward reference but no identity info";
                    arg1 = api.com.fasterxml.jackson.databind.JsonMappingException.from$3(arg1, arg3, arg2);
                    throw (Throwable) arg1;
                case 6:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.UnresolvedForwardReference) arg2).getRoid();
                    o0 = api.com.fasterxml.jackson.databind.deser.impl.ObjectIdReferenceProperty$PropertyReferring.$allocate();
                    o1 = ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) self)._type;
                    o1 = ((api.com.fasterxml.jackson.databind.JavaType) o1).getRawClass();
                    ((api.com.fasterxml.jackson.databind.deser.impl.ObjectIdReferenceProperty$PropertyReferring) o0).$init(self, arg2, o1, arg3);
                    ((api.com.fasterxml.jackson.databind.deser.impl.ReadableObjectId) arg1).appendReferring(o0);
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** fixAccess(Lcom/fasterxml/jackson/databind/DeserializationConfig;)V */
    public static void fixAccess(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.impl.ObjectIdReferenceProperty) self)._forward;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) o0).fixAccess(arg1);
                case 2:
                    return;
            }
        }
    }

    /** getAnnotation(Ljava/lang/Class;)Ljava/lang/annotation/Annotation; */
    public static Object getAnnotation(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.deser.impl.ObjectIdReferenceProperty) self)._forward;
        arg1 = ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) o0).getAnnotation(arg1);
        return arg1;
    }

    /** getCreatorIndex()I */
    public static int getCreatorIndex(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.com.fasterxml.jackson.databind.deser.impl.ObjectIdReferenceProperty) self)._forward;
        i0 = ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) o0).getCreatorIndex();
        return i0;
    }

    /** getMember()Lcom/fasterxml/jackson/databind/introspect/AnnotatedMember; */
    public static Object getMember(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.deser.impl.ObjectIdReferenceProperty) self)._forward;
        o0 = ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) o0).getMember();
        return o0;
    }

    /** set(Ljava/lang/Object;Ljava/lang/Object;)V */
    public static void set(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.deser.impl.ObjectIdReferenceProperty) self)._forward;
        ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) o0).set(arg1, arg2);
        return;
    }

    /** setAndReturn(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object setAndReturn(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.deser.impl.ObjectIdReferenceProperty) self)._forward;
        arg1 = ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) o0).setAndReturn(arg1, arg2);
        return arg1;
    }

    /** withName(Lcom/fasterxml/jackson/databind/PropertyName;)Lcom/fasterxml/jackson/databind/deser/SettableBeanProperty; */
    public static Object withName(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.databind.deser.impl.ObjectIdReferenceProperty.$allocate();
        ((api.com.fasterxml.jackson.databind.deser.impl.ObjectIdReferenceProperty) o0).$init$2(self, arg1);
        return o0;
    }

    /** withNullProvider(Lcom/fasterxml/jackson/databind/deser/NullValueProvider;)Lcom/fasterxml/jackson/databind/deser/SettableBeanProperty; */
    public static Object withNullProvider(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.com.fasterxml.jackson.databind.deser.impl.ObjectIdReferenceProperty.$allocate();
        o1 = ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) self)._valueDeserializer;
        ((api.com.fasterxml.jackson.databind.deser.impl.ObjectIdReferenceProperty) o0).$init(self, o1, arg1);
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
                    o0 = api.com.fasterxml.jackson.databind.deser.impl.ObjectIdReferenceProperty.$allocate();
                    ((api.com.fasterxml.jackson.databind.deser.impl.ObjectIdReferenceProperty) o0).$init(self, arg1, o1);
                    return o0;
            }
        }
    }
}
