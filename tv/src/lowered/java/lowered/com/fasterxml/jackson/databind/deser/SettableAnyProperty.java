package lowered.com.fasterxml.jackson.databind.deser;

/** SettableAnyProperty.java (com.fasterxml.jackson.databind.deser.SettableAnyProperty) */
public final class SettableAnyProperty {
    public static final long serialVersionUID = 1L;
    /** Lcom/fasterxml/jackson/databind/KeyDeserializer; */
    public Object _keyDeserializer;
    /** Lcom/fasterxml/jackson/databind/BeanProperty; */
    public Object _property;
    /** Lcom/fasterxml/jackson/databind/introspect/AnnotatedMember; */
    public Object _setter;
    public boolean _setterIsField;
    /** Lcom/fasterxml/jackson/databind/JavaType; */
    public Object _type;
    /** Lcom/fasterxml/jackson/databind/JsonDeserializer; */
    public Object _valueDeserializer;
    /** Lcom/fasterxml/jackson/databind/jsontype/TypeDeserializer; */
    public Object _valueTypeDeserializer;

    /** <init>(Lcom/fasterxml/jackson/databind/BeanProperty;Lcom/fasterxml/jackson/databind/introspect/AnnotatedMember;Lcom/fasterxml/jackson/databind/JavaType;Lcom/fasterxml/jackson/databind/JsonDeserializer;Lcom/fasterxml/jackson/databind/jsontype/TypeDeserializer;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i4 = 0;
        i4 = 0;
        o4 = null;
        o0 = self;
        o1 = arg1;
        o2 = arg2;
        o3 = arg3;
        o5 = arg4;
        o6 = arg5;
        ((api.com.fasterxml.jackson.databind.deser.SettableAnyProperty) o0).$init(o1, o2, o3, o4, o5, o6);
        return;
    }

    /** <init>(Lcom/fasterxml/jackson/databind/BeanProperty;Lcom/fasterxml/jackson/databind/introspect/AnnotatedMember;Lcom/fasterxml/jackson/databind/JavaType;Lcom/fasterxml/jackson/databind/KeyDeserializer;Lcom/fasterxml/jackson/databind/JsonDeserializer;Lcom/fasterxml/jackson/databind/jsontype/TypeDeserializer;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6) throws Throwable {
        int iA1 = 0;
        ((api.java.lang.Object) self).$init();
        ((api.com.fasterxml.jackson.databind.deser.SettableAnyProperty) self)._property = arg1;
        ((api.com.fasterxml.jackson.databind.deser.SettableAnyProperty) self)._setter = arg2;
        ((api.com.fasterxml.jackson.databind.deser.SettableAnyProperty) self)._type = arg3;
        ((api.com.fasterxml.jackson.databind.deser.SettableAnyProperty) self)._valueDeserializer = arg5;
        ((api.com.fasterxml.jackson.databind.deser.SettableAnyProperty) self)._valueTypeDeserializer = arg6;
        ((api.com.fasterxml.jackson.databind.deser.SettableAnyProperty) self)._keyDeserializer = arg4;
        iA1 = (arg2 instanceof api.com.fasterxml.jackson.databind.introspect.AnnotatedField ? 1 : 0);
        ((api.com.fasterxml.jackson.databind.deser.SettableAnyProperty) self)._setterIsField = iA1;
        return;
    }

    /** getClassName()Ljava/lang/String; */
    public static Object getClassName(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.deser.SettableAnyProperty) self)._setter;
        o0 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedMember) o0).getDeclaringClass();
        o0 = ((api.java.lang.Class) o0).getName();
        return o0;
    }

    /** _throwAsIOE(Ljava/lang/Exception;Ljava/lang/Object;Ljava/lang/Object;)V */
    public static void _throwAsIOE(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.java.lang.IllegalArgumentException ? 1 : 0);
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 5; continue; }
                case 1:
                    arg3 = api.com.fasterxml.jackson.databind.util.ClassUtil.classNameOf(arg3);
                    o0 = api.java.lang.StringBuilder.$allocate();
                    o2 = "Problem deserializing \"any\" property \'";
                    ((api.java.lang.StringBuilder) o0).$init$2(o2);
                    ((api.java.lang.StringBuilder) o0).append$2(arg2);
                    arg2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg2).$init();
                    o2 = "\' of class ";
                    ((api.java.lang.StringBuilder) arg2).append(o2);
                    o2 = ((api.com.fasterxml.jackson.databind.deser.SettableAnyProperty) self).getClassName();
                    ((api.java.lang.StringBuilder) arg2).append(o2);
                    o2 = " (expected type: ";
                    ((api.java.lang.StringBuilder) arg2).append(o2);
                    arg2 = ((api.java.lang.StringBuilder) arg2).$toString();
                    ((api.java.lang.StringBuilder) o0).append(arg2);
                    arg2 = ((api.com.fasterxml.jackson.databind.deser.SettableAnyProperty) self)._type;
                    ((api.java.lang.StringBuilder) o0).append$2(arg2);
                    arg2 = "; actual type: ";
                    ((api.java.lang.StringBuilder) o0).append(arg2);
                    ((api.java.lang.StringBuilder) o0).append(arg3);
                    arg2 = ")";
                    ((api.java.lang.StringBuilder) o0).append(arg2);
                    arg2 = api.com.fasterxml.jackson.databind.util.ClassUtil.exceptionMessage(arg1);
                    if (arg2 == null) { block = 3; continue; }
                case 2:
                    arg3 = ", problem: ";
                    ((api.java.lang.StringBuilder) o0).append(arg3);
                    ((api.java.lang.StringBuilder) o0).append(arg2);
                    block = 4; continue;
                case 3:
                    arg2 = " (no error message provided)";
                    ((api.java.lang.StringBuilder) o0).append(arg2);
                case 4:
                    arg2 = api.com.fasterxml.jackson.databind.JsonMappingException.$allocate();
                    arg3 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.com.fasterxml.jackson.databind.JsonMappingException) arg2).$init(o1, arg3, arg1);
                    throw (Throwable) arg2;
                case 5:
                    api.com.fasterxml.jackson.databind.util.ClassUtil.throwIfIOE(arg1);
                    api.com.fasterxml.jackson.databind.util.ClassUtil.throwIfRTE(arg1);
                    arg1 = api.com.fasterxml.jackson.databind.util.ClassUtil.getRootCause(arg1);
                    arg2 = api.com.fasterxml.jackson.databind.JsonMappingException.$allocate();
                    arg3 = api.com.fasterxml.jackson.databind.util.ClassUtil.exceptionMessage(arg1);
                    ((api.com.fasterxml.jackson.databind.JsonMappingException) arg2).$init(o1, arg3, arg1);
                    throw (Throwable) arg2;
            }
        }
    }

    /** deserialize(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;)Ljava/lang/Object; */
    public static Object deserialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.fasterxml.jackson.core.JsonToken.VALUE_NULL;
                    i0 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).hasToken(o0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.SettableAnyProperty) self)._valueDeserializer;
                    arg1 = ((api.com.fasterxml.jackson.databind.JsonDeserializer) arg1).getNullValue(arg2);
                    return arg1;
                case 2:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.SettableAnyProperty) self)._valueTypeDeserializer;
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    o1 = ((api.com.fasterxml.jackson.databind.deser.SettableAnyProperty) self)._valueDeserializer;
                    arg1 = ((api.com.fasterxml.jackson.databind.JsonDeserializer) o1).deserializeWithType(arg1, arg2, o0);
                    return arg1;
                case 4:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.SettableAnyProperty) self)._valueDeserializer;
                    arg1 = ((api.com.fasterxml.jackson.databind.JsonDeserializer) o0).deserialize(arg1, arg2);
                    return arg1;
            }
        }
    }

    /** deserializeAndSet(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;Ljava/lang/Object;Ljava/lang/String;)V */
    public static void deserializeAndSet(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = ((api.com.fasterxml.jackson.databind.deser.SettableAnyProperty) self)._keyDeserializer;
                        if (o0 != null) { block = 2; continue; }
                    } catch (caught.api.com.fasterxml.jackson.databind.deser.UnresolvedForwardReference error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 1:
                    try {
                        o0 = arg4;
                        block = 3; continue;
                    } catch (caught.api.com.fasterxml.jackson.databind.deser.UnresolvedForwardReference error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 2:
                    try {
                        o0 = ((api.com.fasterxml.jackson.databind.KeyDeserializer) o0).deserializeKey(arg4, arg2);
                    } catch (caught.api.com.fasterxml.jackson.databind.deser.UnresolvedForwardReference error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 3:
                    try {
                        arg2 = ((api.com.fasterxml.jackson.databind.deser.SettableAnyProperty) self).deserialize(arg1, arg2);
                        ((api.com.fasterxml.jackson.databind.deser.SettableAnyProperty) self).set(arg3, o0, arg2);
                    } catch (caught.api.com.fasterxml.jackson.databind.deser.UnresolvedForwardReference error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    block = 7; continue;
                case 5:
                    arg2 = caughtError;
                    o0 = ((api.com.fasterxml.jackson.databind.deser.SettableAnyProperty) self)._valueDeserializer;
                    o0 = ((api.com.fasterxml.jackson.databind.JsonDeserializer) o0).getObjectIdReader();
                    if (o0 == null) { block = 8; continue; }
                case 6:
                    arg1 = api.com.fasterxml.jackson.databind.deser.SettableAnyProperty$AnySetterReferring.$allocate();
                    o0 = ((api.com.fasterxml.jackson.databind.deser.SettableAnyProperty) self)._type;
                    o3 = ((api.com.fasterxml.jackson.databind.JavaType) o0).getRawClass();
                    o0 = arg1;
                    o1 = self;
                    o2 = arg2;
                    o4 = arg3;
                    o5 = arg4;
                    ((api.com.fasterxml.jackson.databind.deser.SettableAnyProperty$AnySetterReferring) o0).$init(o1, o2, o3, o4, o5);
                    arg2 = ((api.com.fasterxml.jackson.databind.deser.UnresolvedForwardReference) arg2).getRoid();
                    ((api.com.fasterxml.jackson.databind.deser.impl.ReadableObjectId) arg2).appendReferring(arg1);
                case 7:
                    return;
                case 8:
                    arg3 = "Unresolved forward reference but no identity info.";
                    arg1 = api.com.fasterxml.jackson.databind.JsonMappingException.from$3(arg1, arg3, arg2);
                    throw (Throwable) arg1;
            }
        }
    }

    /** fixAccess(Lcom/fasterxml/jackson/databind/DeserializationConfig;)V */
    public static void fixAccess(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int iA1 = 0;
        o0 = ((api.com.fasterxml.jackson.databind.deser.SettableAnyProperty) self)._setter;
        o1 = api.com.fasterxml.jackson.databind.MapperFeature.OVERRIDE_PUBLIC_ACCESS_MODIFIERS;
        iA1 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) arg1).isEnabled(o1);
        ((api.com.fasterxml.jackson.databind.introspect.AnnotatedMember) o0).fixAccess(iA1);
        return;
    }

    /** getProperty()Lcom/fasterxml/jackson/databind/BeanProperty; */
    public static Object getProperty(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.deser.SettableAnyProperty) self)._property;
        return o0;
    }

    /** getType()Lcom/fasterxml/jackson/databind/JavaType; */
    public static Object getType(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.deser.SettableAnyProperty) self)._type;
        return o0;
    }

    /** hasValueDeserializer()Z */
    public static int hasValueDeserializer(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.SettableAnyProperty) self)._valueDeserializer;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = 1;
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return i0;
            }
        }
    }

    /** readResolve()Ljava/lang/Object; */
    public static Object readResolve(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.SettableAnyProperty) self)._setter;
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.Annotated) o0).getAnnotated();
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    return self;
                case 3:
                    o0 = api.java.lang.IllegalArgumentException.$allocate();
                    o1 = "Missing method (broken JDK (de)serialization?)";
                    ((api.java.lang.IllegalArgumentException) o0).$init(o1);
                    throw (Throwable) o0;
            }
        }
    }

    /** set(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V */
    public static void set(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        i0 = ((api.com.fasterxml.jackson.databind.deser.SettableAnyProperty) self)._setterIsField;
                        if (i0 == 0) { block = 4; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 1:
                    try {
                        o0 = ((api.com.fasterxml.jackson.databind.deser.SettableAnyProperty) self)._setter;
                        o0 = bridge.Runtime.cast(o0, api.com.fasterxml.jackson.databind.introspect.AnnotatedField.class);
                        arg1 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedField) o0).getValue(arg1);
                        arg1 = bridge.Runtime.cast(arg1, api.java.util.Map.class);
                        if (arg1 == null) { block = 7; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    try {
                        ((api.java.util.Map) arg1).put(arg2, arg3);
                        block = 7; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    try {
                        arg1 = caughtError;
                        block = 6; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 4:
                    try {
                        o0 = ((api.com.fasterxml.jackson.databind.deser.SettableAnyProperty) self)._setter;
                        o0 = bridge.Runtime.cast(o0, api.com.fasterxml.jackson.databind.introspect.AnnotatedMethod.class);
                        o1 = new api.java.lang.Object[] {(api.java.lang.Object) arg2, (api.java.lang.Object) arg3};
                        ((api.com.fasterxml.jackson.databind.introspect.AnnotatedMethod) o0).callOnWith(arg1, o1);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 5:
                    block = 7; continue;
                case 6:
                    ((api.com.fasterxml.jackson.databind.deser.SettableAnyProperty) self)._throwAsIOE(arg1, arg2, arg3);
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
        o1 = "[any property on class ";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = ((api.com.fasterxml.jackson.databind.deser.SettableAnyProperty) self).getClassName();
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = "]";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o0 = ((api.java.lang.StringBuilder) o0).$toString();
        return o0;
    }

    /** withValueDeserializer(Lcom/fasterxml/jackson/databind/JsonDeserializer;)Lcom/fasterxml/jackson/databind/deser/SettableAnyProperty; */
    public static Object withValueDeserializer(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        o7 = api.com.fasterxml.jackson.databind.deser.SettableAnyProperty.$allocate();
        o1 = ((api.com.fasterxml.jackson.databind.deser.SettableAnyProperty) self)._property;
        o2 = ((api.com.fasterxml.jackson.databind.deser.SettableAnyProperty) self)._setter;
        o3 = ((api.com.fasterxml.jackson.databind.deser.SettableAnyProperty) self)._type;
        o4 = ((api.com.fasterxml.jackson.databind.deser.SettableAnyProperty) self)._keyDeserializer;
        o6 = ((api.com.fasterxml.jackson.databind.deser.SettableAnyProperty) self)._valueTypeDeserializer;
        o0 = o7;
        o5 = arg1;
        ((api.com.fasterxml.jackson.databind.deser.SettableAnyProperty) o0).$init(o1, o2, o3, o4, o5, o6);
        return o7;
    }
}
