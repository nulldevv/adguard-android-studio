package lowered.com.fasterxml.jackson.databind.deser.impl;

/** InnerClassProperty.java (com.fasterxml.jackson.databind.deser.impl.InnerClassProperty) */
public final class InnerClassProperty {
    public static final long serialVersionUID = 1L;
    /** Lcom/fasterxml/jackson/databind/introspect/AnnotatedConstructor; */
    public Object _annotated;
    /** Ljava/lang/reflect/Constructor; */
    public transient Object _creator;

    /** <init>(Lcom/fasterxml/jackson/databind/deser/SettableBeanProperty;Lcom/fasterxml/jackson/databind/introspect/AnnotatedConstructor;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty$Delegating) self).$init(arg1);
                    ((api.com.fasterxml.jackson.databind.deser.impl.InnerClassProperty) self)._annotated = arg2;
                    if (arg2 != null) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg1 = null;
                    block = 3; continue;
                case 2:
                    arg1 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedConstructor) arg2).getAnnotated();
                case 3:
                    ((api.com.fasterxml.jackson.databind.deser.impl.InnerClassProperty) self)._creator = arg1;
                    if (arg1 == null) { block = 5; continue; }
                case 4:
                    return;
                case 5:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    arg2 = "Missing constructor (broken JDK (de)serialization?)";
                    ((api.java.lang.IllegalArgumentException) arg1).$init(arg2);
                    throw (Throwable) arg1;
            }
        }
    }

    /** <init>(Lcom/fasterxml/jackson/databind/deser/SettableBeanProperty;Ljava/lang/reflect/Constructor;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty$Delegating) self).$init(arg1);
        ((api.com.fasterxml.jackson.databind.deser.impl.InnerClassProperty) self)._creator = arg2;
        return;
    }

    /** deserializeAndSet(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;Ljava/lang/Object;)V */
    public static void deserializeAndSet(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).currentToken();
                    o1 = api.com.fasterxml.jackson.core.JsonToken.VALUE_NULL;
                    if (o0 != o1) { block = 2; continue; }
                case 1:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) self)._valueDeserializer;
                    arg1 = ((api.com.fasterxml.jackson.databind.JsonDeserializer) arg1).getNullValue(arg2);
                    block = 8; continue;
                case 2:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) self)._valueTypeDeserializer;
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    o1 = ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) self)._valueDeserializer;
                    arg1 = ((api.com.fasterxml.jackson.databind.JsonDeserializer) o1).deserializeWithType(arg1, arg2, o0);
                    block = 8; continue;
                case 4:
                    try {
                        o0 = ((api.com.fasterxml.jackson.databind.deser.impl.InnerClassProperty) self)._creator;
                        o1 = new api.java.lang.Object[] {(api.java.lang.Object) arg3};
                        o0 = ((api.java.lang.reflect.Constructor) o0).newInstance(o1);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 5:
                    block = 7; continue;
                case 6:
                    o0 = caughtError;
                    o1 = ((api.com.fasterxml.jackson.databind.deser.impl.InnerClassProperty) self)._creator;
                    o1 = ((api.java.lang.reflect.Constructor) o1).getDeclaringClass();
                    o1 = ((api.java.lang.Class) o1).getName();
                    o2 = ((api.java.lang.Throwable) o0).getMessage();
                    o1 = new api.java.lang.Object[] {(api.java.lang.Object) o1, (api.java.lang.Object) o2};
                    o2 = "Failed to instantiate class %s, problem: %s";
                    o1 = api.java.lang.String.format(o2, o1);
                    api.com.fasterxml.jackson.databind.util.ClassUtil.unwrapAndThrowAsIAE(o0, o1);
                    i0 = 0;
                    o0 = null;
                case 7:
                    o1 = ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) self)._valueDeserializer;
                    ((api.com.fasterxml.jackson.databind.JsonDeserializer) o1).deserialize(arg1, arg2, o0);
                    arg1 = o0;
                case 8:
                    ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty$Delegating) self).set(arg3, arg1);
                    return;
            }
        }
    }

    /** deserializeSetAndReturn(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object deserializeSetAndReturn(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) self).deserialize(arg1, arg2);
        arg1 = ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty$Delegating) self).setAndReturn(arg3, arg1);
        return arg1;
    }

    /** readResolve()Ljava/lang/Object; */
    public static Object readResolve(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.com.fasterxml.jackson.databind.deser.impl.InnerClassProperty.$allocate();
        o1 = ((api.com.fasterxml.jackson.databind.deser.impl.InnerClassProperty) self)._annotated;
        ((api.com.fasterxml.jackson.databind.deser.impl.InnerClassProperty) o0).$init$2(self, o1);
        return o0;
    }

    /** withDelegate(Lcom/fasterxml/jackson/databind/deser/SettableBeanProperty;)Lcom/fasterxml/jackson/databind/deser/SettableBeanProperty; */
    public static Object withDelegate(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty$Delegating) self).delegate;
                    if (arg1 != o0) { block = 2; continue; }
                case 1:
                    return self;
                case 2:
                    o0 = api.com.fasterxml.jackson.databind.deser.impl.InnerClassProperty.$allocate();
                    o1 = ((api.com.fasterxml.jackson.databind.deser.impl.InnerClassProperty) self)._creator;
                    ((api.com.fasterxml.jackson.databind.deser.impl.InnerClassProperty) o0).$init(arg1, o1);
                    return o0;
            }
        }
    }

    /** writeReplace()Ljava/lang/Object; */
    public static Object writeReplace(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.impl.InnerClassProperty) self)._annotated;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.com.fasterxml.jackson.databind.deser.impl.InnerClassProperty.$allocate();
                    o1 = api.com.fasterxml.jackson.databind.introspect.AnnotatedConstructor.$allocate();
                    o2 = ((api.com.fasterxml.jackson.databind.deser.impl.InnerClassProperty) self)._creator;
                    i3 = 0;
                    o3 = null;
                    ((api.com.fasterxml.jackson.databind.introspect.AnnotatedConstructor) o1).$init(o3, o2, o3, o3);
                    ((api.com.fasterxml.jackson.databind.deser.impl.InnerClassProperty) o0).$init$2(self, o1);
                    return o0;
                case 2:
                    return self;
            }
        }
    }
}
