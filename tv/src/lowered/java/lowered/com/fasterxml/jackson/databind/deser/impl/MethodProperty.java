package lowered.com.fasterxml.jackson.databind.deser.impl;

/** MethodProperty.java (com.fasterxml.jackson.databind.deser.impl.MethodProperty) */
public final class MethodProperty {
    public static final long serialVersionUID = 1L;
    /** Lcom/fasterxml/jackson/databind/introspect/AnnotatedMethod; */
    public Object _annotated;
    /** Ljava/lang/reflect/Method; */
    public transient Object _setter;
    public boolean _skipNulls;

    /** <init>(Lcom/fasterxml/jackson/databind/deser/impl/MethodProperty;Lcom/fasterxml/jackson/databind/JsonDeserializer;Lcom/fasterxml/jackson/databind/deser/NullValueProvider;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        int iA1 = 0;
        ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) self).$init(arg1, arg2, arg3);
        arg2 = ((api.com.fasterxml.jackson.databind.deser.impl.MethodProperty) arg1)._annotated;
        ((api.com.fasterxml.jackson.databind.deser.impl.MethodProperty) self)._annotated = arg2;
        arg1 = ((api.com.fasterxml.jackson.databind.deser.impl.MethodProperty) arg1)._setter;
        ((api.com.fasterxml.jackson.databind.deser.impl.MethodProperty) self)._setter = arg1;
        iA1 = api.com.fasterxml.jackson.databind.deser.impl.NullsConstantProvider.isSkipper(arg3);
        ((api.com.fasterxml.jackson.databind.deser.impl.MethodProperty) self)._skipNulls = iA1;
        return;
    }

    /** <init>(Lcom/fasterxml/jackson/databind/deser/impl/MethodProperty;Lcom/fasterxml/jackson/databind/PropertyName;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) self).$init(arg1, arg2);
        arg2 = ((api.com.fasterxml.jackson.databind.deser.impl.MethodProperty) arg1)._annotated;
        ((api.com.fasterxml.jackson.databind.deser.impl.MethodProperty) self)._annotated = arg2;
        arg2 = ((api.com.fasterxml.jackson.databind.deser.impl.MethodProperty) arg1)._setter;
        ((api.com.fasterxml.jackson.databind.deser.impl.MethodProperty) self)._setter = arg2;
        iA1 = ((api.com.fasterxml.jackson.databind.deser.impl.MethodProperty) arg1)._skipNulls;
        ((api.com.fasterxml.jackson.databind.deser.impl.MethodProperty) self)._skipNulls = iA1;
        return;
    }

    /** <init>(Lcom/fasterxml/jackson/databind/deser/impl/MethodProperty;Ljava/lang/reflect/Method;)V */
    public static void initialize$3(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) self).$init(arg1);
        o0 = ((api.com.fasterxml.jackson.databind.deser.impl.MethodProperty) arg1)._annotated;
        ((api.com.fasterxml.jackson.databind.deser.impl.MethodProperty) self)._annotated = o0;
        ((api.com.fasterxml.jackson.databind.deser.impl.MethodProperty) self)._setter = arg2;
        iA1 = ((api.com.fasterxml.jackson.databind.deser.impl.MethodProperty) arg1)._skipNulls;
        ((api.com.fasterxml.jackson.databind.deser.impl.MethodProperty) self)._skipNulls = iA1;
        return;
    }

    /** <init>(Lcom/fasterxml/jackson/databind/introspect/BeanPropertyDefinition;Lcom/fasterxml/jackson/databind/JavaType;Lcom/fasterxml/jackson/databind/jsontype/TypeDeserializer;Lcom/fasterxml/jackson/databind/util/Annotations;Lcom/fasterxml/jackson/databind/introspect/AnnotatedMethod;)V */
    public static void initialize$4(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        int iA1 = 0;
        ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) self).$init(arg1, arg2, arg3, arg4);
        ((api.com.fasterxml.jackson.databind.deser.impl.MethodProperty) self)._annotated = arg5;
        arg1 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedMethod) arg5).getAnnotated();
        ((api.com.fasterxml.jackson.databind.deser.impl.MethodProperty) self)._setter = arg1;
        arg1 = ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) self)._nullProvider;
        iA1 = api.com.fasterxml.jackson.databind.deser.impl.NullsConstantProvider.isSkipper(arg1);
        ((api.com.fasterxml.jackson.databind.deser.impl.MethodProperty) self)._skipNulls = iA1;
        return;
    }

    /** deserializeAndSet(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;Ljava/lang/Object;)V */
    public static void deserializeAndSet(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.fasterxml.jackson.core.JsonToken.VALUE_NULL;
                    i0 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).hasToken(o0);
                    if (i0 == 0) { block = 4; continue; }
                case 1:
                    i0 = ((api.com.fasterxml.jackson.databind.deser.impl.MethodProperty) self)._skipNulls;
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    return;
                case 3:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) self)._nullProvider;
                    arg2 = ((api.com.fasterxml.jackson.databind.deser.NullValueProvider) o0).getNullValue(arg2);
                    block = 11; continue;
                case 4:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) self)._valueTypeDeserializer;
                    if (o0 != null) { block = 10; continue; }
                case 5:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) self)._valueDeserializer;
                    o0 = ((api.com.fasterxml.jackson.databind.JsonDeserializer) o0).deserialize(arg1, arg2);
                    if (o0 != null) { block = 9; continue; }
                case 6:
                    i0 = ((api.com.fasterxml.jackson.databind.deser.impl.MethodProperty) self)._skipNulls;
                    if (i0 == 0) { block = 8; continue; }
                case 7:
                    return;
                case 8:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) self)._nullProvider;
                    arg2 = ((api.com.fasterxml.jackson.databind.deser.NullValueProvider) o0).getNullValue(arg2);
                    block = 11; continue;
                case 9:
                    arg2 = o0;
                    block = 11; continue;
                case 10:
                    o1 = ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) self)._valueDeserializer;
                    arg2 = ((api.com.fasterxml.jackson.databind.JsonDeserializer) o1).deserializeWithType(arg1, arg2, o0);
                case 11:
                    try {
                        o0 = ((api.com.fasterxml.jackson.databind.deser.impl.MethodProperty) self)._setter;
                        o1 = new api.java.lang.Object[] {(api.java.lang.Object) arg2};
                        ((api.java.lang.reflect.Method) o0).invoke(arg3, o1);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 13; continue;
                    }
                case 12:
                    block = 14; continue;
                case 13:
                    arg3 = caughtError;
                    ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) self)._throwAsIOE(arg1, arg3, arg2);
                case 14:
                    return;
            }
        }
    }

    /** deserializeSetAndReturn(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object deserializeSetAndReturn(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.fasterxml.jackson.core.JsonToken.VALUE_NULL;
                    i0 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).hasToken(o0);
                    if (i0 == 0) { block = 4; continue; }
                case 1:
                    i0 = ((api.com.fasterxml.jackson.databind.deser.impl.MethodProperty) self)._skipNulls;
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    return arg3;
                case 3:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) self)._nullProvider;
                    arg2 = ((api.com.fasterxml.jackson.databind.deser.NullValueProvider) o0).getNullValue(arg2);
                    block = 11; continue;
                case 4:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) self)._valueTypeDeserializer;
                    if (o0 != null) { block = 10; continue; }
                case 5:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) self)._valueDeserializer;
                    o0 = ((api.com.fasterxml.jackson.databind.JsonDeserializer) o0).deserialize(arg1, arg2);
                    if (o0 != null) { block = 9; continue; }
                case 6:
                    i0 = ((api.com.fasterxml.jackson.databind.deser.impl.MethodProperty) self)._skipNulls;
                    if (i0 == 0) { block = 8; continue; }
                case 7:
                    return arg3;
                case 8:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) self)._nullProvider;
                    arg2 = ((api.com.fasterxml.jackson.databind.deser.NullValueProvider) o0).getNullValue(arg2);
                    block = 11; continue;
                case 9:
                    arg2 = o0;
                    block = 11; continue;
                case 10:
                    o1 = ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) self)._valueDeserializer;
                    arg2 = ((api.com.fasterxml.jackson.databind.JsonDeserializer) o1).deserializeWithType(arg1, arg2, o0);
                case 11:
                    try {
                        o0 = ((api.com.fasterxml.jackson.databind.deser.impl.MethodProperty) self)._setter;
                        o1 = new api.java.lang.Object[] {(api.java.lang.Object) arg2};
                        arg1 = ((api.java.lang.reflect.Method) o0).invoke(arg3, o1);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 16; continue;
                    }
                case 12:
                    if (arg1 != null) { block = 14; continue; }
                case 13:
                    block = 15; continue;
                case 14:
                    arg3 = arg1;
                case 15:
                    return arg3;
                case 16:
                    arg3 = caughtError;
                    ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) self)._throwAsIOE(arg1, arg3, arg2);
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** fixAccess(Lcom/fasterxml/jackson/databind/DeserializationConfig;)V */
    public static void fixAccess(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int iA1 = 0;
        o0 = ((api.com.fasterxml.jackson.databind.deser.impl.MethodProperty) self)._annotated;
        o1 = api.com.fasterxml.jackson.databind.MapperFeature.OVERRIDE_PUBLIC_ACCESS_MODIFIERS;
        iA1 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) arg1).isEnabled(o1);
        ((api.com.fasterxml.jackson.databind.introspect.AnnotatedMember) o0).fixAccess(iA1);
        return;
    }

    /** getAnnotation(Ljava/lang/Class;)Ljava/lang/annotation/Annotation; */
    public static Object getAnnotation(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.impl.MethodProperty) self)._annotated;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg1 = null;
                    block = 3; continue;
                case 2:
                    arg1 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedMember) o0).getAnnotation(arg1);
                case 3:
                    return arg1;
            }
        }
    }

    /** getMember()Lcom/fasterxml/jackson/databind/introspect/AnnotatedMember; */
    public static Object getMember(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.deser.impl.MethodProperty) self)._annotated;
        return o0;
    }

    /** readResolve()Ljava/lang/Object; */
    public static Object readResolve(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.com.fasterxml.jackson.databind.deser.impl.MethodProperty.$allocate();
        o1 = ((api.com.fasterxml.jackson.databind.deser.impl.MethodProperty) self)._annotated;
        o1 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedMethod) o1).getAnnotated();
        ((api.com.fasterxml.jackson.databind.deser.impl.MethodProperty) o0).$init(self, o1);
        return o0;
    }

    /** set(Ljava/lang/Object;Ljava/lang/Object;)V */
    public static void set(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = ((api.com.fasterxml.jackson.databind.deser.impl.MethodProperty) self)._setter;
                        o1 = new api.java.lang.Object[] {(api.java.lang.Object) arg2};
                        ((api.java.lang.reflect.Method) o0).invoke(arg1, o1);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    block = 3; continue;
                case 2:
                    arg1 = caughtError;
                    ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) self)._throwAsIOE$2(arg1, arg2);
                case 3:
                    return;
            }
        }
    }

    /** setAndReturn(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object setAndReturn(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = ((api.com.fasterxml.jackson.databind.deser.impl.MethodProperty) self)._setter;
                        o1 = new api.java.lang.Object[] {(api.java.lang.Object) arg2};
                        arg2 = ((api.java.lang.reflect.Method) o0).invoke(arg1, o1);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 1:
                    if (arg2 != null) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    arg1 = arg2;
                case 4:
                    return arg1;
                case 5:
                    arg1 = caughtError;
                    ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) self)._throwAsIOE$2(arg1, arg2);
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** withName(Lcom/fasterxml/jackson/databind/PropertyName;)Lcom/fasterxml/jackson/databind/deser/SettableBeanProperty; */
    public static Object withName(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.databind.deser.impl.MethodProperty.$allocate();
        ((api.com.fasterxml.jackson.databind.deser.impl.MethodProperty) o0).$init$2(self, arg1);
        return o0;
    }

    /** withNullProvider(Lcom/fasterxml/jackson/databind/deser/NullValueProvider;)Lcom/fasterxml/jackson/databind/deser/SettableBeanProperty; */
    public static Object withNullProvider(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.com.fasterxml.jackson.databind.deser.impl.MethodProperty.$allocate();
        o1 = ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) self)._valueDeserializer;
        ((api.com.fasterxml.jackson.databind.deser.impl.MethodProperty) o0).$init(self, o1, arg1);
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
                    o0 = api.com.fasterxml.jackson.databind.deser.impl.MethodProperty.$allocate();
                    ((api.com.fasterxml.jackson.databind.deser.impl.MethodProperty) o0).$init(self, arg1, o1);
                    return o0;
            }
        }
    }
}
