package lowered.com.fasterxml.jackson.databind.jsontype.impl;

/** TypeDeserializerBase.java (com.fasterxml.jackson.databind.jsontype.impl.TypeDeserializerBase) */
public abstract class TypeDeserializerBase {
    public static final long serialVersionUID = 1L;
    /** Lcom/fasterxml/jackson/databind/JavaType; */
    public Object _baseType;
    /** Lcom/fasterxml/jackson/databind/JavaType; */
    public Object _defaultImpl;
    /** Lcom/fasterxml/jackson/databind/JsonDeserializer; */
    public Object _defaultImplDeserializer;
    /** Ljava/util/Map; */
    public Object _deserializers;
    /** Lcom/fasterxml/jackson/databind/jsontype/TypeIdResolver; */
    public Object _idResolver;
    /** Lcom/fasterxml/jackson/databind/BeanProperty; */
    public Object _property;
    public boolean _typeIdVisible;
    public String _typePropertyName;

    /** forProperty(Lcom/fasterxml/jackson/databind/BeanProperty;)Lcom/fasterxml/jackson/databind/jsontype/TypeDeserializer; */
    public abstract Object forProperty(Object arg1);

    /** getTypeInclusion()Lcom/fasterxml/jackson/annotation/JsonTypeInfo$As; */
    public abstract Object getTypeInclusion();

    /** <init>(Lcom/fasterxml/jackson/databind/JavaType;Lcom/fasterxml/jackson/databind/jsontype/TypeIdResolver;Ljava/lang/String;ZLcom/fasterxml/jackson/databind/JavaType;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, int arg4, Object arg5) throws Throwable {
        int iA1 = 0, iA2 = 0, iA3 = 0;
        ((api.com.fasterxml.jackson.databind.jsontype.TypeDeserializer) self).$init();
        ((api.com.fasterxml.jackson.databind.jsontype.impl.TypeDeserializerBase) self)._baseType = arg1;
        ((api.com.fasterxml.jackson.databind.jsontype.impl.TypeDeserializerBase) self)._idResolver = arg2;
        arg1 = api.com.fasterxml.jackson.databind.util.ClassUtil.nonNullString(arg3);
        ((api.com.fasterxml.jackson.databind.jsontype.impl.TypeDeserializerBase) self)._typePropertyName = arg1;
        ((api.com.fasterxml.jackson.databind.jsontype.impl.TypeDeserializerBase) self)._typeIdVisible = arg4;
        arg1 = api.java.util.concurrent.ConcurrentHashMap.$allocate();
        iA2 = 0x3f400000;
        iA3 = 2;
        arg4 = 16;
        ((api.java.util.concurrent.ConcurrentHashMap) arg1).$init(arg4, Float.intBitsToFloat(iA2), iA3);
        ((api.com.fasterxml.jackson.databind.jsontype.impl.TypeDeserializerBase) self)._deserializers = arg1;
        ((api.com.fasterxml.jackson.databind.jsontype.impl.TypeDeserializerBase) self)._defaultImpl = arg5;
        iA1 = 0;
        arg1 = null;
        ((api.com.fasterxml.jackson.databind.jsontype.impl.TypeDeserializerBase) self)._property = arg1;
        return;
    }

    /** <init>(Lcom/fasterxml/jackson/databind/jsontype/impl/TypeDeserializerBase;Lcom/fasterxml/jackson/databind/BeanProperty;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        ((api.com.fasterxml.jackson.databind.jsontype.TypeDeserializer) self).$init();
        o0 = ((api.com.fasterxml.jackson.databind.jsontype.impl.TypeDeserializerBase) arg1)._baseType;
        ((api.com.fasterxml.jackson.databind.jsontype.impl.TypeDeserializerBase) self)._baseType = o0;
        o0 = ((api.com.fasterxml.jackson.databind.jsontype.impl.TypeDeserializerBase) arg1)._idResolver;
        ((api.com.fasterxml.jackson.databind.jsontype.impl.TypeDeserializerBase) self)._idResolver = o0;
        o0 = ((api.com.fasterxml.jackson.databind.jsontype.impl.TypeDeserializerBase) arg1)._typePropertyName;
        ((api.com.fasterxml.jackson.databind.jsontype.impl.TypeDeserializerBase) self)._typePropertyName = o0;
        i0 = ((api.com.fasterxml.jackson.databind.jsontype.impl.TypeDeserializerBase) arg1)._typeIdVisible;
        ((api.com.fasterxml.jackson.databind.jsontype.impl.TypeDeserializerBase) self)._typeIdVisible = i0;
        o0 = ((api.com.fasterxml.jackson.databind.jsontype.impl.TypeDeserializerBase) arg1)._deserializers;
        ((api.com.fasterxml.jackson.databind.jsontype.impl.TypeDeserializerBase) self)._deserializers = o0;
        o0 = ((api.com.fasterxml.jackson.databind.jsontype.impl.TypeDeserializerBase) arg1)._defaultImpl;
        ((api.com.fasterxml.jackson.databind.jsontype.impl.TypeDeserializerBase) self)._defaultImpl = o0;
        arg1 = ((api.com.fasterxml.jackson.databind.jsontype.impl.TypeDeserializerBase) arg1)._defaultImplDeserializer;
        ((api.com.fasterxml.jackson.databind.jsontype.impl.TypeDeserializerBase) self)._defaultImplDeserializer = arg1;
        ((api.com.fasterxml.jackson.databind.jsontype.impl.TypeDeserializerBase) self)._property = arg2;
        return;
    }

    /** _deserializeWithNativeTypeId(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;)Ljava/lang/Object; */
    public static Object _deserializeWithNativeTypeId(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).getTypeId();
        arg1 = ((api.com.fasterxml.jackson.databind.jsontype.impl.TypeDeserializerBase) self)._deserializeWithNativeTypeId(arg1, arg2, o0);
        return arg1;
    }

    /** _deserializeWithNativeTypeId(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object _deserializeWithNativeTypeId$2(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg3 != null) { block = 3; continue; }
                case 1:
                    arg3 = ((api.com.fasterxml.jackson.databind.jsontype.impl.TypeDeserializerBase) self)._findDefaultImplDeserializer(arg2);
                    if (arg3 != null) { block = 7; continue; }
                case 2:
                    arg1 = ((api.com.fasterxml.jackson.databind.jsontype.impl.TypeDeserializerBase) self).baseType();
                    iA3 = 0;
                    arg3 = null;
                    arg3 = new api.java.lang.Object[iA3];
                    o0 = "No (native) type id found when one was expected for polymorphic type handling";
                    arg1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).reportInputMismatch$2(arg1, o0, arg3);
                    return arg1;
                case 3:
                    i0 = (arg3 instanceof api.java.lang.String ? 1 : 0);
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    arg3 = bridge.Runtime.cast(arg3, api.java.lang.String.class);
                    block = 6; continue;
                case 5:
                    arg3 = api.java.lang.String.valueOf(arg3);
                case 6:
                    arg3 = ((api.com.fasterxml.jackson.databind.jsontype.impl.TypeDeserializerBase) self)._findDeserializer(arg2, arg3);
                case 7:
                    arg1 = ((api.com.fasterxml.jackson.databind.JsonDeserializer) arg3).deserialize(arg1, arg2);
                    return arg1;
            }
        }
    }

    /** _findDefaultImplDeserializer(Lcom/fasterxml/jackson/databind/DeserializationContext;)Lcom/fasterxml/jackson/databind/JsonDeserializer; */
    public static Object _findDefaultImplDeserializer(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.jsontype.impl.TypeDeserializerBase) self)._defaultImpl;
                    if (o0 != null) { block = 4; continue; }
                case 1:
                    o0 = api.com.fasterxml.jackson.databind.DeserializationFeature.FAIL_ON_INVALID_SUBTYPE;
                    iA1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg1).isEnabled$2(o0);
                    if (iA1 != 0) { block = 3; continue; }
                case 2:
                    arg1 = api.com.fasterxml.jackson.databind.deser.std.NullifyingDeserializer.instance;
                    return arg1;
                case 3:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
                case 4:
                    o0 = ((api.com.fasterxml.jackson.databind.JavaType) o0).getRawClass();
                    i0 = api.com.fasterxml.jackson.databind.util.ClassUtil.isBogusClass(o0);
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    arg1 = api.com.fasterxml.jackson.databind.deser.std.NullifyingDeserializer.instance;
                    return arg1;
                case 6:
                    o0 = ((api.com.fasterxml.jackson.databind.jsontype.impl.TypeDeserializerBase) self)._defaultImpl;
                    bridge.Runtime.lock(o0);
                case 7:
                    try {
                        o1 = ((api.com.fasterxml.jackson.databind.jsontype.impl.TypeDeserializerBase) self)._defaultImplDeserializer;
                        if (o1 != null) { block = 10; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 8:
                    try {
                        o1 = ((api.com.fasterxml.jackson.databind.jsontype.impl.TypeDeserializerBase) self)._defaultImpl;
                        o2 = ((api.com.fasterxml.jackson.databind.jsontype.impl.TypeDeserializerBase) self)._property;
                        arg1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg1).findContextualValueDeserializer(o1, o2);
                        ((api.com.fasterxml.jackson.databind.jsontype.impl.TypeDeserializerBase) self)._defaultImplDeserializer = arg1;
                        block = 10; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 9:
                    try {
                        arg1 = caughtError;
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 10:
                    try {
                        arg1 = ((api.com.fasterxml.jackson.databind.jsontype.impl.TypeDeserializerBase) self)._defaultImplDeserializer;
                        bridge.Runtime.unlock(o0);
                        return arg1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 11:
                    try {
                        bridge.Runtime.unlock(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 12:
                    throw (Throwable) arg1;
            }
        }
    }

    /** _findDeserializer(Lcom/fasterxml/jackson/databind/DeserializationContext;Ljava/lang/String;)Lcom/fasterxml/jackson/databind/JsonDeserializer; */
    public static Object _findDeserializer(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.jsontype.impl.TypeDeserializerBase) self)._deserializers;
                    o0 = ((api.java.util.Map) o0).get(arg2);
                    o0 = bridge.Runtime.cast(o0, api.com.fasterxml.jackson.databind.JsonDeserializer.class);
                    if (o0 != null) { block = 15; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.databind.jsontype.impl.TypeDeserializerBase) self)._idResolver;
                    o0 = ((api.com.fasterxml.jackson.databind.jsontype.TypeIdResolver) o0).typeFromId(arg1, arg2);
                    if (o0 != null) { block = 7; continue; }
                case 2:
                    o0 = ((api.com.fasterxml.jackson.databind.jsontype.impl.TypeDeserializerBase) self)._findDefaultImplDeserializer(arg1);
                    if (o0 != null) { block = 14; continue; }
                case 3:
                    o0 = ((api.com.fasterxml.jackson.databind.jsontype.impl.TypeDeserializerBase) self)._handleUnknownTypeId(arg1, arg2);
                    if (o0 != null) { block = 5; continue; }
                case 4:
                    arg1 = api.com.fasterxml.jackson.databind.deser.std.NullifyingDeserializer.instance;
                    return arg1;
                case 5:
                    o1 = ((api.com.fasterxml.jackson.databind.jsontype.impl.TypeDeserializerBase) self)._property;
                    arg1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg1).findContextualValueDeserializer(o0, o1);
                case 6:
                    o0 = arg1;
                    block = 14; continue;
                case 7:
                    o1 = ((api.com.fasterxml.jackson.databind.jsontype.impl.TypeDeserializerBase) self)._baseType;
                    if (o1 == null) { block = 13; continue; }
                case 8:
                    o1 = ((api.java.lang.Object) o1).$getClass();
                    o2 = ((api.java.lang.Object) o0).$getClass();
                    if (o1 != o2) { block = 13; continue; }
                case 9:
                    i1 = ((api.com.fasterxml.jackson.databind.JavaType) o0).hasGenericTypes();
                    if (i1 != 0) { block = 13; continue; }
                case 10:
                    try {
                        o1 = ((api.com.fasterxml.jackson.databind.jsontype.impl.TypeDeserializerBase) self)._baseType;
                        o0 = ((api.com.fasterxml.jackson.databind.JavaType) o0).getRawClass();
                        o0 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg1).constructSpecializedType(o1, o0);
                    } catch (caught.api.java.lang.IllegalArgumentException error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 11:
                    block = 13; continue;
                case 12:
                    o0 = caughtError;
                    o1 = ((api.com.fasterxml.jackson.databind.jsontype.impl.TypeDeserializerBase) self)._baseType;
                    o0 = ((api.java.lang.Throwable) o0).getMessage();
                    arg1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg1).invalidTypeIdException(o1, arg2, o0);
                    throw (Throwable) arg1;
                case 13:
                    o1 = ((api.com.fasterxml.jackson.databind.jsontype.impl.TypeDeserializerBase) self)._property;
                    arg1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg1).findContextualValueDeserializer(o0, o1);
                    block = 6; continue;
                case 14:
                    arg1 = ((api.com.fasterxml.jackson.databind.jsontype.impl.TypeDeserializerBase) self)._deserializers;
                    ((api.java.util.Map) arg1).put(arg2, o0);
                case 15:
                    return o0;
            }
        }
    }

    /** _handleMissingTypeId(Lcom/fasterxml/jackson/databind/DeserializationContext;Ljava/lang/String;)Lcom/fasterxml/jackson/databind/JavaType; */
    public static Object _handleMissingTypeId(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.com.fasterxml.jackson.databind.jsontype.impl.TypeDeserializerBase) self)._baseType;
        o1 = ((api.com.fasterxml.jackson.databind.jsontype.impl.TypeDeserializerBase) self)._idResolver;
        arg1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg1).handleMissingTypeId(o0, o1, arg2);
        return arg1;
    }

    /** _handleUnknownTypeId(Lcom/fasterxml/jackson/databind/DeserializationContext;Ljava/lang/String;)Lcom/fasterxml/jackson/databind/JavaType; */
    public static Object _handleUnknownTypeId(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.jsontype.impl.TypeDeserializerBase) self)._idResolver;
                    o0 = ((api.com.fasterxml.jackson.databind.jsontype.TypeIdResolver) o0).getDescForKnownTypeIds();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = "type ids are not statically known";
                    block = 3; continue;
                case 2:
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "known type ids = ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    o0 = ((api.java.lang.StringBuilder) o1).$toString();
                case 3:
                    o1 = ((api.com.fasterxml.jackson.databind.jsontype.impl.TypeDeserializerBase) self)._property;
                    if (o1 == null) { block = 5; continue; }
                case 4:
                    o1 = ((api.com.fasterxml.jackson.databind.BeanProperty) o1).getName();
                    o0 = new api.java.lang.Object[] {(api.java.lang.Object) o0, (api.java.lang.Object) o1};
                    o1 = "%s (for POJO property \'%s\')";
                    o0 = api.java.lang.String.format(o1, o0);
                case 5:
                    o1 = ((api.com.fasterxml.jackson.databind.jsontype.impl.TypeDeserializerBase) self)._baseType;
                    o2 = ((api.com.fasterxml.jackson.databind.jsontype.impl.TypeDeserializerBase) self)._idResolver;
                    arg1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg1).handleUnknownTypeId(o1, arg2, o2, o0);
                    return arg1;
            }
        }
    }

    /** baseType()Lcom/fasterxml/jackson/databind/JavaType; */
    public static Object baseType(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.jsontype.impl.TypeDeserializerBase) self)._baseType;
        return o0;
    }

    /** baseTypeName()Ljava/lang/String; */
    public static Object baseTypeName(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.jsontype.impl.TypeDeserializerBase) self)._baseType;
        o0 = ((api.com.fasterxml.jackson.databind.JavaType) o0).getRawClass();
        o0 = ((api.java.lang.Class) o0).getName();
        return o0;
    }

    /** getDefaultImpl()Ljava/lang/Class; */
    public static Object getDefaultImpl(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.jsontype.impl.TypeDeserializerBase) self)._defaultImpl;
        o0 = api.com.fasterxml.jackson.databind.util.ClassUtil.rawClass(o0);
        return o0;
    }

    /** getPropertyName()Ljava/lang/String; */
    public static Object getPropertyName(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.jsontype.impl.TypeDeserializerBase) self)._typePropertyName;
        return o0;
    }

    /** getTypeIdResolver()Lcom/fasterxml/jackson/databind/jsontype/TypeIdResolver; */
    public static Object getTypeIdResolver(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.jsontype.impl.TypeDeserializerBase) self)._idResolver;
        return o0;
    }

    /** hasDefaultImpl()Z */
    public static int hasDefaultImpl(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.jsontype.impl.TypeDeserializerBase) self)._defaultImpl;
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

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        i1 = 91;
        ((api.java.lang.StringBuilder) o0).append$3(i1);
        o1 = ((api.java.lang.Object) self).$getClass();
        o1 = ((api.java.lang.Class) o1).getName();
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = "; base-type:";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = ((api.com.fasterxml.jackson.databind.jsontype.impl.TypeDeserializerBase) self)._baseType;
        ((api.java.lang.StringBuilder) o0).append$2(o1);
        o1 = "; id-resolver: ";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = ((api.com.fasterxml.jackson.databind.jsontype.impl.TypeDeserializerBase) self)._idResolver;
        ((api.java.lang.StringBuilder) o0).append$2(o1);
        i1 = 93;
        ((api.java.lang.StringBuilder) o0).append$3(i1);
        o0 = ((api.java.lang.StringBuilder) o0).$toString();
        return o0;
    }
}
