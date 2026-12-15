package lowered.com.fasterxml.jackson.databind.deser;

/** BuilderBasedDeserializer.java (com.fasterxml.jackson.databind.deser.BuilderBasedDeserializer) */
public final class BuilderBasedDeserializer {
    public static final long serialVersionUID = 1L;
    /** Lcom/fasterxml/jackson/databind/introspect/AnnotatedMethod; */
    public Object _buildMethod;
    /** Lcom/fasterxml/jackson/databind/JavaType; */
    public Object _targetType;

    /** <init>(Lcom/fasterxml/jackson/databind/deser/BeanDeserializerBuilder;Lcom/fasterxml/jackson/databind/BeanDescription;Lcom/fasterxml/jackson/databind/JavaType;Lcom/fasterxml/jackson/databind/deser/impl/BeanPropertyMap;Ljava/util/Map;Ljava/util/Set;ZLjava/util/Set;Z)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6, int arg7, Object arg8, int arg9) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o7 = null, o9 = null;
        int i6 = 0, i8 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o9 = self;
                    o0 = self;
                    o1 = arg1;
                    o2 = arg2;
                    o3 = arg4;
                    o4 = arg5;
                    o5 = arg6;
                    i6 = arg7;
                    o7 = arg8;
                    i8 = arg9;
                    ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) o0).$init(o1, o2, o3, o4, o5, i6, o7, i8);
                    o0 = arg3;
                    ((api.com.fasterxml.jackson.databind.deser.BuilderBasedDeserializer) o9)._targetType = o0;
                    o0 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBuilder) arg1).getBuildMethod();
                    ((api.com.fasterxml.jackson.databind.deser.BuilderBasedDeserializer) o9)._buildMethod = o0;
                    o0 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) o9)._objectIdReader;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = api.java.lang.IllegalArgumentException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Cannot use Object Id with Builder-based deserialization (type ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o2 = ((api.com.fasterxml.jackson.databind.BeanDescription) arg2).getType();
                    ((api.java.lang.StringBuilder) o1).append$2(o2);
                    o2 = ")";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.IllegalArgumentException) o0).$init(o1);
                    throw (Throwable) o0;
            }
        }
    }

    /** <init>(Lcom/fasterxml/jackson/databind/deser/BeanDeserializerBuilder;Lcom/fasterxml/jackson/databind/BeanDescription;Lcom/fasterxml/jackson/databind/JavaType;Lcom/fasterxml/jackson/databind/deser/impl/BeanPropertyMap;Ljava/util/Map;Ljava/util/Set;ZZ)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6, int arg7, int arg8) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o8 = null;
        int i7 = 0, i8 = 0, i9 = 0;
        i8 = 0;
        o8 = null;
        o0 = self;
        o1 = arg1;
        o2 = arg2;
        o3 = arg3;
        o4 = arg4;
        o5 = arg5;
        o6 = arg6;
        i7 = arg7;
        i9 = arg8;
        ((api.com.fasterxml.jackson.databind.deser.BuilderBasedDeserializer) o0).$init(o1, o2, o3, o4, o5, o6, i7, o8, i9);
        return;
    }

    /** <init>(Lcom/fasterxml/jackson/databind/deser/BeanDeserializerBuilder;Lcom/fasterxml/jackson/databind/BeanDescription;Lcom/fasterxml/jackson/databind/deser/impl/BeanPropertyMap;Ljava/util/Map;Ljava/util/Set;ZZ)V */
    public static void initialize$3(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, int arg6, int arg7) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i7 = 0, i8 = 0;
        o3 = ((api.com.fasterxml.jackson.databind.BeanDescription) arg2).getType();
        o0 = self;
        o1 = arg1;
        o2 = arg2;
        o4 = arg3;
        o5 = arg4;
        o6 = arg5;
        i7 = arg6;
        i8 = arg7;
        ((api.com.fasterxml.jackson.databind.deser.BuilderBasedDeserializer) o0).$init(o1, o2, o3, o4, o5, o6, i7, i8);
        return;
    }

    /** <init>(Lcom/fasterxml/jackson/databind/deser/BuilderBasedDeserializer;)V */
    public static void initialize$4(Object self, Object arg1) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) arg1)._ignoreAllUnknown;
        ((api.com.fasterxml.jackson.databind.deser.BuilderBasedDeserializer) self).$init(arg1, i0);
        return;
    }

    /** <init>(Lcom/fasterxml/jackson/databind/deser/BuilderBasedDeserializer;Lcom/fasterxml/jackson/databind/deser/impl/BeanPropertyMap;)V */
    public static void initialize$5(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self).$init(arg1, arg2);
        arg2 = ((api.com.fasterxml.jackson.databind.deser.BuilderBasedDeserializer) arg1)._buildMethod;
        ((api.com.fasterxml.jackson.databind.deser.BuilderBasedDeserializer) self)._buildMethod = arg2;
        arg1 = ((api.com.fasterxml.jackson.databind.deser.BuilderBasedDeserializer) arg1)._targetType;
        ((api.com.fasterxml.jackson.databind.deser.BuilderBasedDeserializer) self)._targetType = arg1;
        return;
    }

    /** <init>(Lcom/fasterxml/jackson/databind/deser/BuilderBasedDeserializer;Lcom/fasterxml/jackson/databind/deser/impl/ObjectIdReader;)V */
    public static void initialize$6(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self).$init$2(arg1, arg2);
        arg2 = ((api.com.fasterxml.jackson.databind.deser.BuilderBasedDeserializer) arg1)._buildMethod;
        ((api.com.fasterxml.jackson.databind.deser.BuilderBasedDeserializer) self)._buildMethod = arg2;
        arg1 = ((api.com.fasterxml.jackson.databind.deser.BuilderBasedDeserializer) arg1)._targetType;
        ((api.com.fasterxml.jackson.databind.deser.BuilderBasedDeserializer) self)._targetType = arg1;
        return;
    }

    /** <init>(Lcom/fasterxml/jackson/databind/deser/BuilderBasedDeserializer;Lcom/fasterxml/jackson/databind/util/NameTransformer;)V */
    public static void initialize$7(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self).$init$3(arg1, arg2);
        arg2 = ((api.com.fasterxml.jackson.databind.deser.BuilderBasedDeserializer) arg1)._buildMethod;
        ((api.com.fasterxml.jackson.databind.deser.BuilderBasedDeserializer) self)._buildMethod = arg2;
        arg1 = ((api.com.fasterxml.jackson.databind.deser.BuilderBasedDeserializer) arg1)._targetType;
        ((api.com.fasterxml.jackson.databind.deser.BuilderBasedDeserializer) self)._targetType = arg1;
        return;
    }

    /** <init>(Lcom/fasterxml/jackson/databind/deser/BuilderBasedDeserializer;Ljava/util/Set;)V */
    public static void initialize$8(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) arg1)._includableProps;
        ((api.com.fasterxml.jackson.databind.deser.BuilderBasedDeserializer) self).$init(arg1, arg2, o0);
        return;
    }

    /** <init>(Lcom/fasterxml/jackson/databind/deser/BuilderBasedDeserializer;Ljava/util/Set;Ljava/util/Set;)V */
    public static void initialize$9(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self).$init(arg1, arg2, arg3);
        arg2 = ((api.com.fasterxml.jackson.databind.deser.BuilderBasedDeserializer) arg1)._buildMethod;
        ((api.com.fasterxml.jackson.databind.deser.BuilderBasedDeserializer) self)._buildMethod = arg2;
        arg1 = ((api.com.fasterxml.jackson.databind.deser.BuilderBasedDeserializer) arg1)._targetType;
        ((api.com.fasterxml.jackson.databind.deser.BuilderBasedDeserializer) self)._targetType = arg1;
        return;
    }

    /** <init>(Lcom/fasterxml/jackson/databind/deser/BuilderBasedDeserializer;Z)V */
    public static void initialize$10(Object self, Object arg1, int arg2) throws Throwable {
        Object oA2 = null;
        ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self).$init(arg1, arg2);
        oA2 = ((api.com.fasterxml.jackson.databind.deser.BuilderBasedDeserializer) arg1)._buildMethod;
        ((api.com.fasterxml.jackson.databind.deser.BuilderBasedDeserializer) self)._buildMethod = oA2;
        arg1 = ((api.com.fasterxml.jackson.databind.deser.BuilderBasedDeserializer) arg1)._targetType;
        ((api.com.fasterxml.jackson.databind.deser.BuilderBasedDeserializer) self)._targetType = arg1;
        return;
    }

    /** vanillaDeserialize(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;Lcom/fasterxml/jackson/core/JsonToken;)Ljava/lang/Object; */
    public static Object vanillaDeserialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg3 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._valueInstantiator;
                    arg3 = ((api.com.fasterxml.jackson.databind.deser.ValueInstantiator) arg3).createUsingDefault(arg2);
                case 1:
                    o0 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).currentToken();
                    o1 = api.com.fasterxml.jackson.core.JsonToken.FIELD_NAME;
                    if (o0 != o1) { block = 8; continue; }
                case 2:
                    o0 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).currentName();
                    ((api.com.fasterxml.jackson.core.JsonParser) arg1).nextToken();
                    o1 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._beanProperties;
                    o1 = ((api.com.fasterxml.jackson.databind.deser.impl.BeanPropertyMap) o1).find(o0);
                    if (o1 == null) { block = 6; continue; }
                case 3:
                    try {
                        arg3 = ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) o1).deserializeSetAndReturn(arg1, arg2, arg3);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    block = 7; continue;
                case 5:
                    o1 = caughtError;
                    ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self).wrapAndThrow(o1, arg3, o0, arg2);
                    block = 7; continue;
                case 6:
                    ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self).handleUnknownVanilla(arg1, arg2, arg3, o0);
                case 7:
                    ((api.com.fasterxml.jackson.core.JsonParser) arg1).nextToken();
                    block = 1; continue;
                case 8:
                    return arg3;
            }
        }
    }

    /** _deserialize(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object _deserialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._injectables;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self).injectValues(arg2, arg3);
                case 2:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._unwrappedPropertyHandler;
                    if (o0 == null) { block = 6; continue; }
                case 3:
                    o0 = api.com.fasterxml.jackson.core.JsonToken.START_OBJECT;
                    i0 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).hasToken(o0);
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    ((api.com.fasterxml.jackson.core.JsonParser) arg1).nextToken();
                case 5:
                    o0 = api.com.fasterxml.jackson.databind.util.TokenBuffer.$allocate();
                    ((api.com.fasterxml.jackson.databind.util.TokenBuffer) o0).$init(arg1, arg2);
                    ((api.com.fasterxml.jackson.databind.util.TokenBuffer) o0).writeStartObject();
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.BuilderBasedDeserializer) self).deserializeWithUnwrapped(arg1, arg2, arg3, o0);
                    return arg1;
                case 6:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._externalTypeIdHandler;
                    if (o0 == null) { block = 8; continue; }
                case 7:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.BuilderBasedDeserializer) self).deserializeWithExternalTypeId(arg1, arg2, arg3);
                    return arg1;
                case 8:
                    i0 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._needViewProcesing;
                    if (i0 == 0) { block = 11; continue; }
                case 9:
                    o0 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).getActiveView();
                    if (o0 == null) { block = 11; continue; }
                case 10:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.BuilderBasedDeserializer) self).deserializeWithView(arg1, arg2, arg3, o0);
                    return arg1;
                case 11:
                    o0 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).currentToken();
                    o1 = api.com.fasterxml.jackson.core.JsonToken.START_OBJECT;
                    if (o0 != o1) { block = 13; continue; }
                case 12:
                    o0 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).nextToken();
                case 13:
                    o1 = api.com.fasterxml.jackson.core.JsonToken.FIELD_NAME;
                    if (o0 != o1) { block = 20; continue; }
                case 14:
                    o0 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).currentName();
                    ((api.com.fasterxml.jackson.core.JsonParser) arg1).nextToken();
                    o1 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._beanProperties;
                    o1 = ((api.com.fasterxml.jackson.databind.deser.impl.BeanPropertyMap) o1).find(o0);
                    if (o1 == null) { block = 18; continue; }
                case 15:
                    try {
                        arg3 = ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) o1).deserializeSetAndReturn(arg1, arg2, arg3);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 17; continue;
                    }
                case 16:
                    block = 19; continue;
                case 17:
                    o1 = caughtError;
                    ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self).wrapAndThrow(o1, arg3, o0, arg2);
                    block = 19; continue;
                case 18:
                    ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self).handleUnknownVanilla(arg1, arg2, arg3, o0);
                case 19:
                    o0 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).nextToken();
                    block = 13; continue;
                case 20:
                    return arg3;
            }
        }
    }

    /** _deserializeFromArray(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;)Ljava/lang/Object; */
    public static Object _deserializeFromArray(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i0 = 0, i1 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._arrayDelegateDeserializer;
                    if (o0 != null) { block = 17; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._delegateDeserializer;
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    block = 17; continue;
                case 3:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self)._findCoercionFromEmptyArray(arg2);
                    o1 = api.com.fasterxml.jackson.databind.DeserializationFeature.UNWRAP_SINGLE_VALUE_ARRAYS;
                    i1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).isEnabled$2(o1);
                    if (i1 != 0) { block = 5; continue; }
                case 4:
                    o2 = api.com.fasterxml.jackson.databind.cfg.CoercionAction.Fail;
                    if (o0 == o2) { block = 16; continue; }
                case 5:
                    o2 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).nextToken();
                    o3 = api.com.fasterxml.jackson.core.JsonToken.END_ARRAY;
                    if (o2 != o3) { block = 12; continue; }
                case 6:
                    o1 = api.com.fasterxml.jackson.databind.deser.BuilderBasedDeserializer$1.$SwitchMap$com$fasterxml$jackson$databind$cfg$CoercionAction;
                    i0 = ((api.java.lang.Enum) o0).ordinal();
                    i0 = ((int[]) o1)[i0];
                    i1 = 1;
                    if (i0 == i1) { block = 11; continue; }
                case 7:
                    i1 = 2;
                    if (i0 == i1) { block = 10; continue; }
                case 8:
                    i1 = 3;
                    if (i0 == i1) { block = 10; continue; }
                case 9:
                    o3 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self).getValueType(arg2);
                    o4 = api.com.fasterxml.jackson.core.JsonToken.START_ARRAY;
                    i0 = 0;
                    o0 = null;
                    o7 = new api.java.lang.Object[i0];
                    i6 = 0;
                    o6 = null;
                    o2 = arg2;
                    o5 = arg1;
                    arg1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) o2).handleUnexpectedToken(o3, o4, o5, o6, o7);
                    return arg1;
                case 10:
                    arg1 = ((api.com.fasterxml.jackson.databind.JsonDeserializer) self).getNullValue(arg2);
                    return arg1;
                case 11:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self).getEmptyValue(arg2);
                    return arg1;
                case 12:
                    if (i1 == 0) { block = 16; continue; }
                case 13:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.BuilderBasedDeserializer) self).deserialize(arg1, arg2);
                    o1 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).nextToken();
                    if (o1 == o3) { block = 15; continue; }
                case 14:
                    ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self).handleMissingEndArrayForSingle(arg1, arg2);
                case 15:
                    return o0;
                case 16:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self).getValueType(arg2);
                    arg1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).handleUnexpectedToken(o0, arg1);
                    return arg1;
                case 17:
                    o1 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._valueInstantiator;
                    arg1 = ((api.com.fasterxml.jackson.databind.JsonDeserializer) o0).deserialize(arg1, arg2);
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.ValueInstantiator) o1).createUsingArrayDelegate(arg2, arg1);
                    o0 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._injectables;
                    if (o0 == null) { block = 19; continue; }
                case 18:
                    ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self).injectValues(arg2, arg1);
                case 19:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.BuilderBasedDeserializer) self).finishBuild(arg2, arg1);
                    return arg1;
            }
        }
    }

    /** _deserializeUsingPropertyBased(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;)Ljava/lang/Object; */
    public static Object _deserializeUsingPropertyBased(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i2 = 0, i3 = 0, i6 = 0, i7 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._propertyBasedCreator;
                    o1 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._objectIdReader;
                    o1 = ((api.com.fasterxml.jackson.databind.deser.impl.PropertyBasedCreator) o0).startBuilding(arg1, arg2, o1);
                    i2 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._needViewProcesing;
                    i3 = 0;
                    o3 = null;
                    if (i2 == 0) { block = 2; continue; }
                case 1:
                    o2 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).getActiveView();
                    block = 3; continue;
                case 2:
                    o2 = o3;
                case 3:
                    o4 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).currentToken();
                    o5 = o3;
                case 4:
                    o6 = api.com.fasterxml.jackson.core.JsonToken.FIELD_NAME;
                    if (o4 != o6) { block = 31; continue; }
                case 5:
                    o4 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).currentName();
                    ((api.com.fasterxml.jackson.core.JsonParser) arg1).nextToken();
                    o6 = ((api.com.fasterxml.jackson.databind.deser.impl.PropertyBasedCreator) o0).findCreatorProperty(o4);
                    i7 = ((api.com.fasterxml.jackson.databind.deser.impl.PropertyValueBuffer) o1).readIdProperty(o4);
                    if (i7 == 0) { block = 8; continue; }
                case 6:
                    if (o6 != null) { block = 8; continue; }
                case 7:
                    block = 30; continue;
                case 8:
                    if (o6 == null) { block = 21; continue; }
                case 9:
                    if (o2 == null) { block = 12; continue; }
                case 10:
                    i7 = ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) o6).visibleInView(o2);
                    if (i7 != 0) { block = 12; continue; }
                case 11:
                    ((api.com.fasterxml.jackson.core.JsonParser) arg1).skipChildren();
                    block = 30; continue;
                case 12:
                    o7 = ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) o6).deserialize(arg1, arg2);
                    i6 = ((api.com.fasterxml.jackson.databind.deser.impl.PropertyValueBuffer) o1).assignParameter(o6, o7);
                    if (i6 == 0) { block = 30; continue; }
                case 13:
                    ((api.com.fasterxml.jackson.core.JsonParser) arg1).nextToken();
                case 14:
                    try {
                        o0 = ((api.com.fasterxml.jackson.databind.deser.impl.PropertyBasedCreator) o0).build(arg2, o1);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 20; continue;
                    }
                case 15:
                    o1 = ((api.java.lang.Object) o0).$getClass();
                    o2 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._beanType;
                    o2 = ((api.com.fasterxml.jackson.databind.JavaType) o2).getRawClass();
                    if (o1 == o2) { block = 17; continue; }
                case 16:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self).handlePolymorphic(arg1, arg2, o0, o5);
                    return arg1;
                case 17:
                    if (o5 == null) { block = 19; continue; }
                case 18:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self).handleUnknownProperties(arg2, o0, o5);
                case 19:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.BuilderBasedDeserializer) self)._deserialize(arg1, arg2, o0);
                    return arg1;
                case 20:
                    o6 = caughtError;
                    o7 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._beanType;
                    o7 = ((api.com.fasterxml.jackson.databind.JavaType) o7).getRawClass();
                    ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self).wrapAndThrow(o6, o7, o4, arg2);
                    block = 30; continue;
                case 21:
                    o6 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._beanProperties;
                    o6 = ((api.com.fasterxml.jackson.databind.deser.impl.BeanPropertyMap) o6).find(o4);
                    if (o6 == null) { block = 23; continue; }
                case 22:
                    o4 = ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) o6).deserialize(arg1, arg2);
                    ((api.com.fasterxml.jackson.databind.deser.impl.PropertyValueBuffer) o1).bufferProperty(o6, o4);
                    block = 30; continue;
                case 23:
                    o6 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._ignorableProps;
                    o7 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._includableProps;
                    i6 = api.com.fasterxml.jackson.databind.util.IgnorePropertiesUtil.shouldIgnore(o4, o6, o7);
                    if (i6 == 0) { block = 25; continue; }
                case 24:
                    o6 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self).handledType();
                    ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self).handleIgnoredProperty(arg1, arg2, o6, o4);
                    block = 30; continue;
                case 25:
                    o6 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._anySetter;
                    if (o6 == null) { block = 27; continue; }
                case 26:
                    o7 = ((api.com.fasterxml.jackson.databind.deser.SettableAnyProperty) o6).deserialize(arg1, arg2);
                    ((api.com.fasterxml.jackson.databind.deser.impl.PropertyValueBuffer) o1).bufferAnyProperty(o6, o4, o7);
                    block = 30; continue;
                case 27:
                    if (o5 != null) { block = 29; continue; }
                case 28:
                    o5 = api.com.fasterxml.jackson.databind.util.TokenBuffer.$allocate();
                    ((api.com.fasterxml.jackson.databind.util.TokenBuffer) o5).$init(arg1, arg2);
                case 29:
                    ((api.com.fasterxml.jackson.databind.util.TokenBuffer) o5).writeFieldName(o4);
                    ((api.com.fasterxml.jackson.databind.util.TokenBuffer) o5).copyCurrentStructure(arg1);
                case 30:
                    o4 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).nextToken();
                    block = 4; continue;
                case 31:
                    try {
                        arg1 = ((api.com.fasterxml.jackson.databind.deser.impl.PropertyBasedCreator) o0).build(arg2, o1);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 33; continue;
                    }
                case 32:
                    block = 34; continue;
                case 33:
                    arg1 = caughtError;
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self).wrapInstantiationProblem(arg1, arg2);
                case 34:
                    if (o5 == null) { block = 38; continue; }
                case 35:
                    o0 = ((api.java.lang.Object) arg1).$getClass();
                    o1 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._beanType;
                    o1 = ((api.com.fasterxml.jackson.databind.JavaType) o1).getRawClass();
                    if (o0 == o1) { block = 37; continue; }
                case 36:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self).handlePolymorphic(o3, arg2, arg1, o5);
                    return arg1;
                case 37:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self).handleUnknownProperties(arg2, arg1, o5);
                case 38:
                    return arg1;
            }
        }
    }

    /** asArrayDeserializer()Lcom/fasterxml/jackson/databind/deser/BeanDeserializerBase; */
    public static Object asArrayDeserializer(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        o0 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._beanProperties;
        o0 = ((api.com.fasterxml.jackson.databind.deser.impl.BeanPropertyMap) o0).getPropertiesInInsertionOrder();
        o1 = api.com.fasterxml.jackson.databind.deser.impl.BeanAsArrayBuilderDeserializer.$allocate();
        o2 = ((api.com.fasterxml.jackson.databind.deser.BuilderBasedDeserializer) self)._targetType;
        o3 = ((api.com.fasterxml.jackson.databind.deser.BuilderBasedDeserializer) self)._buildMethod;
        ((api.com.fasterxml.jackson.databind.deser.impl.BeanAsArrayBuilderDeserializer) o1).$init(self, o2, o0, o3);
        return o1;
    }

    /** deserialize(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;)Ljava/lang/Object; */
    public static Object deserialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).isExpectedStartObjectToken();
                    if (i0 == 0) { block = 4; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).nextToken();
                    i1 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._vanillaProcessing;
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.BuilderBasedDeserializer) self).vanillaDeserialize(arg1, arg2, o0);
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.BuilderBasedDeserializer) self).finishBuild(arg2, arg1);
                    return arg1;
                case 3:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.BuilderBasedDeserializer) self).deserializeFromObject(arg1, arg2);
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.BuilderBasedDeserializer) self).finishBuild(arg2, arg1);
                    return arg1;
                case 4:
                    i0 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).currentTokenId();
                    switch (i0) {
                        case 2: block = 12; continue;
                        case 3: block = 11; continue;
                        case 4: block = 5; continue;
                        case 5: block = 12; continue;
                        case 6: block = 10; continue;
                        case 7: block = 9; continue;
                        case 8: block = 8; continue;
                        case 9: block = 7; continue;
                        case 10: block = 7; continue;
                        case 11: block = 5; continue;
                        case 12: block = 6; continue;
                    }
                case 5:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self).getValueType(arg2);
                    arg1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).handleUnexpectedToken(o0, arg1);
                    return arg1;
                case 6:
                    arg1 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).getEmbeddedObject();
                    return arg1;
                case 7:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self).deserializeFromBoolean(arg1, arg2);
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.BuilderBasedDeserializer) self).finishBuild(arg2, arg1);
                    return arg1;
                case 8:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self).deserializeFromDouble(arg1, arg2);
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.BuilderBasedDeserializer) self).finishBuild(arg2, arg1);
                    return arg1;
                case 9:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self).deserializeFromNumber(arg1, arg2);
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.BuilderBasedDeserializer) self).finishBuild(arg2, arg1);
                    return arg1;
                case 10:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self).deserializeFromString(arg1, arg2);
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.BuilderBasedDeserializer) self).finishBuild(arg2, arg1);
                    return arg1;
                case 11:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.BuilderBasedDeserializer) self)._deserializeFromArray(arg1, arg2);
                    return arg1;
                case 12:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.BuilderBasedDeserializer) self).deserializeFromObject(arg1, arg2);
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.BuilderBasedDeserializer) self).finishBuild(arg2, arg1);
                    return arg1;
            }
        }
    }

    /** deserialize(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object deserialize$2(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.BuilderBasedDeserializer) self)._targetType;
                    o0 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self).handledType();
                    arg3 = ((api.java.lang.Object) arg3).$getClass();
                    i1 = ((api.java.lang.Class) o0).isAssignableFrom(arg3);
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    arg3 = ((api.java.lang.Class) o0).getName();
                    arg3 = new api.java.lang.Object[] {(api.java.lang.Object) arg1, (api.java.lang.Object) arg3};
                    o0 = "Deserialization of %s by passing existing Builder (%s) instance not supported";
                    arg3 = api.java.lang.String.format(o0, arg3);
                    arg1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).reportBadDefinition(arg1, arg3);
                    return arg1;
                case 2:
                    arg3 = ((api.java.lang.Class) arg3).getName();
                    arg3 = new api.java.lang.Object[] {(api.java.lang.Object) arg1, (api.java.lang.Object) arg3};
                    o0 = "Deserialization of %s by passing existing instance (of %s) not supported";
                    arg3 = api.java.lang.String.format(o0, arg3);
                    arg1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).reportBadDefinition(arg1, arg3);
                    return arg1;
            }
        }
    }

    /** deserializeFromObject(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;)Ljava/lang/Object; */
    public static Object deserializeFromObject(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._nonStandardCreation;
                    if (i0 == 0) { block = 6; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._unwrappedPropertyHandler;
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.BuilderBasedDeserializer) self).deserializeWithUnwrapped(arg1, arg2);
                    return arg1;
                case 3:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._externalTypeIdHandler;
                    if (o0 == null) { block = 5; continue; }
                case 4:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.BuilderBasedDeserializer) self).deserializeWithExternalTypeId(arg1, arg2);
                    return arg1;
                case 5:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self).deserializeFromObjectUsingNonDefault(arg1, arg2);
                    return arg1;
                case 6:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._valueInstantiator;
                    o0 = ((api.com.fasterxml.jackson.databind.deser.ValueInstantiator) o0).createUsingDefault(arg2);
                    o1 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._injectables;
                    if (o1 == null) { block = 8; continue; }
                case 7:
                    ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self).injectValues(arg2, o0);
                case 8:
                    i1 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._needViewProcesing;
                    if (i1 == 0) { block = 11; continue; }
                case 9:
                    o1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).getActiveView();
                    if (o1 == null) { block = 11; continue; }
                case 10:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.BuilderBasedDeserializer) self).deserializeWithView(arg1, arg2, o0, o1);
                    return arg1;
                case 11:
                    o1 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).currentToken();
                    o2 = api.com.fasterxml.jackson.core.JsonToken.FIELD_NAME;
                    if (o1 != o2) { block = 18; continue; }
                case 12:
                    o1 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).currentName();
                    ((api.com.fasterxml.jackson.core.JsonParser) arg1).nextToken();
                    o2 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._beanProperties;
                    o2 = ((api.com.fasterxml.jackson.databind.deser.impl.BeanPropertyMap) o2).find(o1);
                    if (o2 == null) { block = 16; continue; }
                case 13:
                    try {
                        o0 = ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) o2).deserializeSetAndReturn(arg1, arg2, o0);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 15; continue;
                    }
                case 14:
                    block = 17; continue;
                case 15:
                    o2 = caughtError;
                    ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self).wrapAndThrow(o2, o0, o1, arg2);
                    block = 17; continue;
                case 16:
                    ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self).handleUnknownVanilla(arg1, arg2, o0, o1);
                case 17:
                    ((api.com.fasterxml.jackson.core.JsonParser) arg1).nextToken();
                    block = 11; continue;
                case 18:
                    return o0;
            }
        }
    }

    /** deserializeUsingPropertyBasedWithExternalTypeId(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;)Ljava/lang/Object; */
    public static Object deserializeUsingPropertyBasedWithExternalTypeId(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        arg1 = ((api.com.fasterxml.jackson.databind.deser.BuilderBasedDeserializer) self)._targetType;
        o0 = "Deserialization (of %s) with Builder, External type id, @JsonCreator not yet implemented";
        o1 = new api.java.lang.Object[] {(api.java.lang.Object) arg1};
        o0 = api.java.lang.String.format(o0, o1);
        arg1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).reportBadDefinition(arg1, o0);
        return arg1;
    }

    /** deserializeUsingPropertyBasedWithUnwrapped(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;)Ljava/lang/Object; */
    public static Object deserializeUsingPropertyBasedWithUnwrapped(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i4 = 0, i5 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._propertyBasedCreator;
                    o1 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._objectIdReader;
                    o1 = ((api.com.fasterxml.jackson.databind.deser.impl.PropertyBasedCreator) o0).startBuilding(arg1, arg2, o1);
                    o2 = api.com.fasterxml.jackson.databind.util.TokenBuffer.$allocate();
                    ((api.com.fasterxml.jackson.databind.util.TokenBuffer) o2).$init(arg1, arg2);
                    ((api.com.fasterxml.jackson.databind.util.TokenBuffer) o2).writeStartObject();
                    o3 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).currentToken();
                case 1:
                    o4 = api.com.fasterxml.jackson.core.JsonToken.FIELD_NAME;
                    if (o3 != o4) { block = 20; continue; }
                case 2:
                    o3 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).currentName();
                    ((api.com.fasterxml.jackson.core.JsonParser) arg1).nextToken();
                    o4 = ((api.com.fasterxml.jackson.databind.deser.impl.PropertyBasedCreator) o0).findCreatorProperty(o3);
                    i5 = ((api.com.fasterxml.jackson.databind.deser.impl.PropertyValueBuffer) o1).readIdProperty(o3);
                    if (i5 == 0) { block = 5; continue; }
                case 3:
                    if (o4 != null) { block = 5; continue; }
                case 4:
                    block = 19; continue;
                case 5:
                    if (o4 == null) { block = 13; continue; }
                case 6:
                    o5 = ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) o4).deserialize(arg1, arg2);
                    i4 = ((api.com.fasterxml.jackson.databind.deser.impl.PropertyValueBuffer) o1).assignParameter(o4, o5);
                    if (i4 == 0) { block = 19; continue; }
                case 7:
                    ((api.com.fasterxml.jackson.core.JsonParser) arg1).nextToken();
                case 8:
                    try {
                        o0 = ((api.com.fasterxml.jackson.databind.deser.impl.PropertyBasedCreator) o0).build(arg2, o1);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 9:
                    o1 = ((api.java.lang.Object) o0).$getClass();
                    o3 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._beanType;
                    o3 = ((api.com.fasterxml.jackson.databind.JavaType) o3).getRawClass();
                    if (o1 == o3) { block = 11; continue; }
                case 10:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self).handlePolymorphic(arg1, arg2, o0, o2);
                    return arg1;
                case 11:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.BuilderBasedDeserializer) self).deserializeWithUnwrapped(arg1, arg2, o0, o2);
                    return arg1;
                case 12:
                    o4 = caughtError;
                    o5 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._beanType;
                    o5 = ((api.com.fasterxml.jackson.databind.JavaType) o5).getRawClass();
                    ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self).wrapAndThrow(o4, o5, o3, arg2);
                    block = 19; continue;
                case 13:
                    o4 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._beanProperties;
                    o4 = ((api.com.fasterxml.jackson.databind.deser.impl.BeanPropertyMap) o4).find(o3);
                    if (o4 == null) { block = 15; continue; }
                case 14:
                    o3 = ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) o4).deserialize(arg1, arg2);
                    ((api.com.fasterxml.jackson.databind.deser.impl.PropertyValueBuffer) o1).bufferProperty(o4, o3);
                    block = 19; continue;
                case 15:
                    o4 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._ignorableProps;
                    o5 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._includableProps;
                    i4 = api.com.fasterxml.jackson.databind.util.IgnorePropertiesUtil.shouldIgnore(o3, o4, o5);
                    if (i4 == 0) { block = 17; continue; }
                case 16:
                    o4 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self).handledType();
                    ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self).handleIgnoredProperty(arg1, arg2, o4, o3);
                    block = 19; continue;
                case 17:
                    ((api.com.fasterxml.jackson.databind.util.TokenBuffer) o2).writeFieldName(o3);
                    ((api.com.fasterxml.jackson.databind.util.TokenBuffer) o2).copyCurrentStructure(arg1);
                    o4 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._anySetter;
                    if (o4 == null) { block = 19; continue; }
                case 18:
                    o5 = ((api.com.fasterxml.jackson.databind.deser.SettableAnyProperty) o4).deserialize(arg1, arg2);
                    ((api.com.fasterxml.jackson.databind.deser.impl.PropertyValueBuffer) o1).bufferAnyProperty(o4, o3, o5);
                case 19:
                    o3 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).nextToken();
                    block = 1; continue;
                case 20:
                    ((api.com.fasterxml.jackson.databind.util.TokenBuffer) o2).writeEndObject();
                case 21:
                    try {
                        o0 = ((api.com.fasterxml.jackson.databind.deser.impl.PropertyBasedCreator) o0).build(arg2, o1);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 23; continue;
                    }
                case 22:
                    o1 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._unwrappedPropertyHandler;
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.impl.UnwrappedPropertyHandler) o1).processUnwrapped(arg1, arg2, o0, o2);
                    return arg1;
                case 23:
                    arg1 = caughtError;
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self).wrapInstantiationProblem(arg1, arg2);
                    return arg1;
            }
        }
    }

    /** deserializeWithExternalTypeId(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;)Ljava/lang/Object; */
    public static Object deserializeWithExternalTypeId(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._propertyBasedCreator;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.BuilderBasedDeserializer) self).deserializeUsingPropertyBasedWithExternalTypeId(arg1, arg2);
                    return arg1;
                case 2:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._valueInstantiator;
                    o0 = ((api.com.fasterxml.jackson.databind.deser.ValueInstantiator) o0).createUsingDefault(arg2);
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.BuilderBasedDeserializer) self).deserializeWithExternalTypeId(arg1, arg2, o0);
                    return arg1;
            }
        }
    }

    /** deserializeWithExternalTypeId(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object deserializeWithExternalTypeId$2(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i3 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._needViewProcesing;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).getActiveView();
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    o1 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._externalTypeIdHandler;
                    o1 = ((api.com.fasterxml.jackson.databind.deser.impl.ExternalTypeHandler) o1).start();
                    o2 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).currentToken();
                case 4:
                    o3 = api.com.fasterxml.jackson.core.JsonToken.FIELD_NAME;
                    if (o2 != o3) { block = 24; continue; }
                case 5:
                    o2 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).currentName();
                    o3 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).nextToken();
                    o4 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._beanProperties;
                    o4 = ((api.com.fasterxml.jackson.databind.deser.impl.BeanPropertyMap) o4).find(o2);
                    if (o4 == null) { block = 14; continue; }
                case 6:
                    i3 = ((api.com.fasterxml.jackson.core.JsonToken) o3).isScalarValue();
                    if (i3 == 0) { block = 8; continue; }
                case 7:
                    ((api.com.fasterxml.jackson.databind.deser.impl.ExternalTypeHandler) o1).handleTypePropertyValue(arg1, arg2, o2, arg3);
                case 8:
                    if (o0 == null) { block = 11; continue; }
                case 9:
                    i3 = ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) o4).visibleInView(o0);
                    if (i3 != 0) { block = 11; continue; }
                case 10:
                    ((api.com.fasterxml.jackson.core.JsonParser) arg1).skipChildren();
                    block = 23; continue;
                case 11:
                    try {
                        arg3 = ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) o4).deserializeSetAndReturn(arg1, arg2, arg3);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 13; continue;
                    }
                case 12:
                    block = 23; continue;
                case 13:
                    o3 = caughtError;
                    ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self).wrapAndThrow(o3, arg3, o2, arg2);
                    block = 23; continue;
                case 14:
                    o3 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._ignorableProps;
                    o4 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._includableProps;
                    i3 = api.com.fasterxml.jackson.databind.util.IgnorePropertiesUtil.shouldIgnore(o2, o3, o4);
                    if (i3 == 0) { block = 16; continue; }
                case 15:
                    ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self).handleIgnoredProperty(arg1, arg2, arg3, o2);
                    block = 23; continue;
                case 16:
                    i3 = ((api.com.fasterxml.jackson.databind.deser.impl.ExternalTypeHandler) o1).handlePropertyValue(arg1, arg2, o2, arg3);
                    if (i3 == 0) { block = 18; continue; }
                case 17:
                    block = 23; continue;
                case 18:
                    o3 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._anySetter;
                    if (o3 == null) { block = 22; continue; }
                case 19:
                    try {
                        ((api.com.fasterxml.jackson.databind.deser.SettableAnyProperty) o3).deserializeAndSet(arg1, arg2, arg3, o2);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 21; continue;
                    }
                case 20:
                    block = 23; continue;
                case 21:
                    o3 = caughtError;
                    ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self).wrapAndThrow(o3, arg3, o2, arg2);
                    block = 23; continue;
                case 22:
                    ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self).handleUnknownProperty(arg1, arg2, arg3, o2);
                case 23:
                    o2 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).nextToken();
                    block = 4; continue;
                case 24:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.impl.ExternalTypeHandler) o1).complete(arg1, arg2, arg3);
                    return arg1;
            }
        }
    }

    /** deserializeWithUnwrapped(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;)Ljava/lang/Object; */
    public static Object deserializeWithUnwrapped(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i2 = 0, i4 = 0, i5 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._delegateDeserializer;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o1 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._valueInstantiator;
                    arg1 = ((api.com.fasterxml.jackson.databind.JsonDeserializer) o0).deserialize(arg1, arg2);
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.ValueInstantiator) o1).createUsingDelegate(arg2, arg1);
                    return arg1;
                case 2:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._propertyBasedCreator;
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.BuilderBasedDeserializer) self).deserializeUsingPropertyBasedWithUnwrapped(arg1, arg2);
                    return arg1;
                case 4:
                    o0 = api.com.fasterxml.jackson.databind.util.TokenBuffer.$allocate();
                    ((api.com.fasterxml.jackson.databind.util.TokenBuffer) o0).$init(arg1, arg2);
                    ((api.com.fasterxml.jackson.databind.util.TokenBuffer) o0).writeStartObject();
                    o1 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._valueInstantiator;
                    o1 = ((api.com.fasterxml.jackson.databind.deser.ValueInstantiator) o1).createUsingDefault(arg2);
                    o2 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._injectables;
                    if (o2 == null) { block = 6; continue; }
                case 5:
                    ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self).injectValues(arg2, o1);
                case 6:
                    i2 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._needViewProcesing;
                    if (i2 == 0) { block = 8; continue; }
                case 7:
                    o2 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).getActiveView();
                    block = 9; continue;
                case 8:
                    i2 = 0;
                    o2 = null;
                case 9:
                    o3 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).currentToken();
                    o4 = api.com.fasterxml.jackson.core.JsonToken.FIELD_NAME;
                    if (o3 != o4) { block = 24; continue; }
                case 10:
                    o3 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).currentName();
                    ((api.com.fasterxml.jackson.core.JsonParser) arg1).nextToken();
                    o4 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._beanProperties;
                    o4 = ((api.com.fasterxml.jackson.databind.deser.impl.BeanPropertyMap) o4).find(o3);
                    if (o4 == null) { block = 17; continue; }
                case 11:
                    if (o2 == null) { block = 14; continue; }
                case 12:
                    i5 = ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) o4).visibleInView(o2);
                    if (i5 != 0) { block = 14; continue; }
                case 13:
                    ((api.com.fasterxml.jackson.core.JsonParser) arg1).skipChildren();
                    block = 23; continue;
                case 14:
                    try {
                        o1 = ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) o4).deserializeSetAndReturn(arg1, arg2, o1);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 16; continue;
                    }
                case 15:
                    block = 23; continue;
                case 16:
                    o4 = caughtError;
                    ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self).wrapAndThrow(o4, o1, o3, arg2);
                    block = 23; continue;
                case 17:
                    o4 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._ignorableProps;
                    o5 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._includableProps;
                    i4 = api.com.fasterxml.jackson.databind.util.IgnorePropertiesUtil.shouldIgnore(o3, o4, o5);
                    if (i4 == 0) { block = 19; continue; }
                case 18:
                    ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self).handleIgnoredProperty(arg1, arg2, o1, o3);
                    block = 23; continue;
                case 19:
                    ((api.com.fasterxml.jackson.databind.util.TokenBuffer) o0).writeFieldName(o3);
                    ((api.com.fasterxml.jackson.databind.util.TokenBuffer) o0).copyCurrentStructure(arg1);
                    o4 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._anySetter;
                    if (o4 == null) { block = 23; continue; }
                case 20:
                    try {
                        ((api.com.fasterxml.jackson.databind.deser.SettableAnyProperty) o4).deserializeAndSet(arg1, arg2, o1, o3);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 22; continue;
                    }
                case 21:
                    block = 23; continue;
                case 22:
                    o4 = caughtError;
                    ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self).wrapAndThrow(o4, o1, o3, arg2);
                case 23:
                    ((api.com.fasterxml.jackson.core.JsonParser) arg1).nextToken();
                    block = 9; continue;
                case 24:
                    ((api.com.fasterxml.jackson.databind.util.TokenBuffer) o0).writeEndObject();
                    o2 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._unwrappedPropertyHandler;
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.impl.UnwrappedPropertyHandler) o2).processUnwrapped(arg1, arg2, o1, o0);
                    return arg1;
            }
        }
    }

    /** deserializeWithUnwrapped(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;Ljava/lang/Object;Lcom/fasterxml/jackson/databind/util/TokenBuffer;)Ljava/lang/Object; */
    public static Object deserializeWithUnwrapped$2(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i2 = 0, i3 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._needViewProcesing;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).getActiveView();
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    o1 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).currentToken();
                case 4:
                    o2 = api.com.fasterxml.jackson.core.JsonToken.FIELD_NAME;
                    if (o1 != o2) { block = 17; continue; }
                case 5:
                    o1 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).currentName();
                    o2 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._beanProperties;
                    o2 = ((api.com.fasterxml.jackson.databind.deser.impl.BeanPropertyMap) o2).find(o1);
                    ((api.com.fasterxml.jackson.core.JsonParser) arg1).nextToken();
                    if (o2 == null) { block = 12; continue; }
                case 6:
                    if (o0 == null) { block = 9; continue; }
                case 7:
                    i3 = ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) o2).visibleInView(o0);
                    if (i3 != 0) { block = 9; continue; }
                case 8:
                    ((api.com.fasterxml.jackson.core.JsonParser) arg1).skipChildren();
                    block = 16; continue;
                case 9:
                    try {
                        arg3 = ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) o2).deserializeSetAndReturn(arg1, arg2, arg3);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 10:
                    block = 16; continue;
                case 11:
                    o2 = caughtError;
                    ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self).wrapAndThrow(o2, arg3, o1, arg2);
                    block = 16; continue;
                case 12:
                    o2 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._ignorableProps;
                    o3 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._includableProps;
                    i2 = api.com.fasterxml.jackson.databind.util.IgnorePropertiesUtil.shouldIgnore(o1, o2, o3);
                    if (i2 == 0) { block = 14; continue; }
                case 13:
                    ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self).handleIgnoredProperty(arg1, arg2, arg3, o1);
                    block = 16; continue;
                case 14:
                    ((api.com.fasterxml.jackson.databind.util.TokenBuffer) arg4).writeFieldName(o1);
                    ((api.com.fasterxml.jackson.databind.util.TokenBuffer) arg4).copyCurrentStructure(arg1);
                    o2 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._anySetter;
                    if (o2 == null) { block = 16; continue; }
                case 15:
                    ((api.com.fasterxml.jackson.databind.deser.SettableAnyProperty) o2).deserializeAndSet(arg1, arg2, arg3, o1);
                case 16:
                    o1 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).nextToken();
                    block = 4; continue;
                case 17:
                    ((api.com.fasterxml.jackson.databind.util.TokenBuffer) arg4).writeEndObject();
                    o0 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._unwrappedPropertyHandler;
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.impl.UnwrappedPropertyHandler) o0).processUnwrapped(arg1, arg2, arg3, arg4);
                    return arg1;
            }
        }
    }

    /** deserializeWithView(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;Ljava/lang/Object;Ljava/lang/Class;)Ljava/lang/Object; */
    public static Object deserializeWithView(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null;
        int i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).currentToken();
                case 1:
                    o1 = api.com.fasterxml.jackson.core.JsonToken.FIELD_NAME;
                    if (o0 != o1) { block = 10; continue; }
                case 2:
                    o0 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).currentName();
                    ((api.com.fasterxml.jackson.core.JsonParser) arg1).nextToken();
                    o1 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._beanProperties;
                    o1 = ((api.com.fasterxml.jackson.databind.deser.impl.BeanPropertyMap) o1).find(o0);
                    if (o1 == null) { block = 8; continue; }
                case 3:
                    i2 = ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) o1).visibleInView(arg4);
                    if (i2 != 0) { block = 5; continue; }
                case 4:
                    ((api.com.fasterxml.jackson.core.JsonParser) arg1).skipChildren();
                    block = 9; continue;
                case 5:
                    try {
                        arg3 = ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) o1).deserializeSetAndReturn(arg1, arg2, arg3);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 6:
                    block = 9; continue;
                case 7:
                    o1 = caughtError;
                    ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self).wrapAndThrow(o1, arg3, o0, arg2);
                    block = 9; continue;
                case 8:
                    ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self).handleUnknownVanilla(arg1, arg2, arg3, o0);
                case 9:
                    o0 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).nextToken();
                    block = 1; continue;
                case 10:
                    return arg3;
            }
        }
    }

    /** finishBuild(Lcom/fasterxml/jackson/databind/DeserializationContext;Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object finishBuild(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.BuilderBasedDeserializer) self)._buildMethod;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return arg2;
                case 2:
                    try {
                        o0 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedMethod) o0).getMember();
                        i1 = 0;
                        o1 = null;
                        arg1 = ((api.java.lang.reflect.Method) o0).invoke(arg2, o1);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    return arg1;
                case 4:
                    arg2 = caughtError;
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self).wrapInstantiationProblem(arg2, arg1);
                    return arg1;
            }
        }
    }

    /** supportsUpdate(Lcom/fasterxml/jackson/databind/DeserializationConfig;)Ljava/lang/Boolean; */
    public static Object supportsUpdate(Object self, Object arg1) throws Throwable {
        arg1 = api.java.lang.Boolean.FALSE;
        return arg1;
    }

    /** unwrappingDeserializer(Lcom/fasterxml/jackson/databind/util/NameTransformer;)Lcom/fasterxml/jackson/databind/JsonDeserializer; */
    public static Object unwrappingDeserializer(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.databind.deser.BuilderBasedDeserializer.$allocate();
        ((api.com.fasterxml.jackson.databind.deser.BuilderBasedDeserializer) o0).$init(self, arg1);
        return o0;
    }

    /** withBeanProperties(Lcom/fasterxml/jackson/databind/deser/impl/BeanPropertyMap;)Lcom/fasterxml/jackson/databind/deser/BeanDeserializerBase; */
    public static Object withBeanProperties(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.databind.deser.BuilderBasedDeserializer.$allocate();
        ((api.com.fasterxml.jackson.databind.deser.BuilderBasedDeserializer) o0).$init$2(self, arg1);
        return o0;
    }

    /** withByNameInclusion(Ljava/util/Set;Ljava/util/Set;)Lcom/fasterxml/jackson/databind/deser/BeanDeserializerBase; */
    public static Object withByNameInclusion(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.databind.deser.BuilderBasedDeserializer.$allocate();
        ((api.com.fasterxml.jackson.databind.deser.BuilderBasedDeserializer) o0).$init(self, arg1, arg2);
        return o0;
    }

    /** withIgnoreAllUnknown(Z)Lcom/fasterxml/jackson/databind/deser/BeanDeserializerBase; */
    public static Object withIgnoreAllUnknown(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.databind.deser.BuilderBasedDeserializer.$allocate();
        ((api.com.fasterxml.jackson.databind.deser.BuilderBasedDeserializer) o0).$init(self, arg1);
        return o0;
    }

    /** withObjectIdReader(Lcom/fasterxml/jackson/databind/deser/impl/ObjectIdReader;)Lcom/fasterxml/jackson/databind/deser/BeanDeserializerBase; */
    public static Object withObjectIdReader(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.databind.deser.BuilderBasedDeserializer.$allocate();
        ((api.com.fasterxml.jackson.databind.deser.BuilderBasedDeserializer) o0).$init$3(self, arg1);
        return o0;
    }
}
