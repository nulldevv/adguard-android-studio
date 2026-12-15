package lowered.com.fasterxml.jackson.databind.deser.impl;

/** SetterlessProperty.java (com.fasterxml.jackson.databind.deser.impl.SetterlessProperty) */
public final class SetterlessProperty {
    public static final long serialVersionUID = 1L;
    /** Lcom/fasterxml/jackson/databind/introspect/AnnotatedMethod; */
    public Object _annotated;
    /** Ljava/lang/reflect/Method; */
    public Object _getter;

    /** <init>(Lcom/fasterxml/jackson/databind/deser/impl/SetterlessProperty;Lcom/fasterxml/jackson/databind/JsonDeserializer;Lcom/fasterxml/jackson/databind/deser/NullValueProvider;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) self).$init(arg1, arg2, arg3);
        arg2 = ((api.com.fasterxml.jackson.databind.deser.impl.SetterlessProperty) arg1)._annotated;
        ((api.com.fasterxml.jackson.databind.deser.impl.SetterlessProperty) self)._annotated = arg2;
        arg1 = ((api.com.fasterxml.jackson.databind.deser.impl.SetterlessProperty) arg1)._getter;
        ((api.com.fasterxml.jackson.databind.deser.impl.SetterlessProperty) self)._getter = arg1;
        return;
    }

    /** <init>(Lcom/fasterxml/jackson/databind/deser/impl/SetterlessProperty;Lcom/fasterxml/jackson/databind/PropertyName;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) self).$init(arg1, arg2);
        arg2 = ((api.com.fasterxml.jackson.databind.deser.impl.SetterlessProperty) arg1)._annotated;
        ((api.com.fasterxml.jackson.databind.deser.impl.SetterlessProperty) self)._annotated = arg2;
        arg1 = ((api.com.fasterxml.jackson.databind.deser.impl.SetterlessProperty) arg1)._getter;
        ((api.com.fasterxml.jackson.databind.deser.impl.SetterlessProperty) self)._getter = arg1;
        return;
    }

    /** <init>(Lcom/fasterxml/jackson/databind/introspect/BeanPropertyDefinition;Lcom/fasterxml/jackson/databind/JavaType;Lcom/fasterxml/jackson/databind/jsontype/TypeDeserializer;Lcom/fasterxml/jackson/databind/util/Annotations;Lcom/fasterxml/jackson/databind/introspect/AnnotatedMethod;)V */
    public static void initialize$3(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) self).$init(arg1, arg2, arg3, arg4);
        ((api.com.fasterxml.jackson.databind.deser.impl.SetterlessProperty) self)._annotated = arg5;
        arg1 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedMethod) arg5).getAnnotated();
        ((api.com.fasterxml.jackson.databind.deser.impl.SetterlessProperty) self)._getter = arg1;
        return;
    }

    /** deserializeAndSet(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;Ljava/lang/Object;)V */
    public static void deserializeAndSet(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.fasterxml.jackson.core.JsonToken.VALUE_NULL;
                    i0 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).hasToken(o0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) self)._valueTypeDeserializer;
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) self).getType();
                    o1 = ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) self).getName();
                    o1 = new api.java.lang.Object[] {(api.java.lang.Object) o1};
                    o2 = "Problem deserializing \'setterless\' property (\"%s\"): no way to handle typed deser with setterless yet";
                    o1 = api.java.lang.String.format(o2, o1);
                    ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).reportBadDefinition(o0, o1);
                case 4:
                    try {
                        o0 = ((api.com.fasterxml.jackson.databind.deser.impl.SetterlessProperty) self)._getter;
                        i1 = 0;
                        o1 = null;
                        arg3 = ((api.java.lang.reflect.Method) o0).invoke(arg3, o1);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 5:
                    if (arg3 != null) { block = 7; continue; }
                case 6:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) self).getType();
                    o1 = ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) self).getName();
                    o1 = new api.java.lang.Object[] {(api.java.lang.Object) o1};
                    o2 = "Problem deserializing \'setterless\' property \'%s\': get method returned null";
                    o1 = api.java.lang.String.format(o2, o1);
                    ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).reportBadDefinition(o0, o1);
                case 7:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) self)._valueDeserializer;
                    ((api.com.fasterxml.jackson.databind.JsonDeserializer) o0).deserialize(arg1, arg2, arg3);
                    return;
                case 8:
                    arg2 = caughtError;
                    ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) self)._throwAsIOE(arg1, arg2);
                    return;
            }
        }
    }

    /** deserializeSetAndReturn(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object deserializeSetAndReturn(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.com.fasterxml.jackson.databind.deser.impl.SetterlessProperty) self).deserializeAndSet(arg1, arg2, arg3);
        return arg3;
    }

    /** fixAccess(Lcom/fasterxml/jackson/databind/DeserializationConfig;)V */
    public static void fixAccess(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int iA1 = 0;
        o0 = ((api.com.fasterxml.jackson.databind.deser.impl.SetterlessProperty) self)._annotated;
        o1 = api.com.fasterxml.jackson.databind.MapperFeature.OVERRIDE_PUBLIC_ACCESS_MODIFIERS;
        iA1 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) arg1).isEnabled(o1);
        ((api.com.fasterxml.jackson.databind.introspect.AnnotatedMember) o0).fixAccess(iA1);
        return;
    }

    /** getAnnotation(Ljava/lang/Class;)Ljava/lang/annotation/Annotation; */
    public static Object getAnnotation(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.deser.impl.SetterlessProperty) self)._annotated;
        arg1 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedMember) o0).getAnnotation(arg1);
        return arg1;
    }

    /** getMember()Lcom/fasterxml/jackson/databind/introspect/AnnotatedMember; */
    public static Object getMember(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.deser.impl.SetterlessProperty) self)._annotated;
        return o0;
    }

    /** set(Ljava/lang/Object;Ljava/lang/Object;)V */
    public static void set(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        arg1 = api.java.lang.UnsupportedOperationException.$allocate();
        arg2 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) arg2).$init();
        o0 = "Should never call `set()` on setterless property (\'";
        ((api.java.lang.StringBuilder) arg2).append(o0);
        o0 = ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) self).getName();
        ((api.java.lang.StringBuilder) arg2).append(o0);
        o0 = "\')";
        ((api.java.lang.StringBuilder) arg2).append(o0);
        arg2 = ((api.java.lang.StringBuilder) arg2).$toString();
        ((api.java.lang.UnsupportedOperationException) arg1).$init(arg2);
        throw (Throwable) arg1;
    }

    /** setAndReturn(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object setAndReturn(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.com.fasterxml.jackson.databind.deser.impl.SetterlessProperty) self).set(arg1, arg2);
        return arg1;
    }

    /** withName(Lcom/fasterxml/jackson/databind/PropertyName;)Lcom/fasterxml/jackson/databind/deser/SettableBeanProperty; */
    public static Object withName(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.databind.deser.impl.SetterlessProperty.$allocate();
        ((api.com.fasterxml.jackson.databind.deser.impl.SetterlessProperty) o0).$init(self, arg1);
        return o0;
    }

    /** withNullProvider(Lcom/fasterxml/jackson/databind/deser/NullValueProvider;)Lcom/fasterxml/jackson/databind/deser/SettableBeanProperty; */
    public static Object withNullProvider(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.com.fasterxml.jackson.databind.deser.impl.SetterlessProperty.$allocate();
        o1 = ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) self)._valueDeserializer;
        ((api.com.fasterxml.jackson.databind.deser.impl.SetterlessProperty) o0).$init(self, o1, arg1);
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
                    o0 = api.com.fasterxml.jackson.databind.deser.impl.SetterlessProperty.$allocate();
                    ((api.com.fasterxml.jackson.databind.deser.impl.SetterlessProperty) o0).$init(self, arg1, o1);
                    return o0;
            }
        }
    }
}
