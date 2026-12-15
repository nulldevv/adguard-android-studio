package lowered.com.fasterxml.jackson.databind.deser;

/** BeanDeserializer.java (com.fasterxml.jackson.databind.deser.BeanDeserializer) */
public final class BeanDeserializer {
    public static final long serialVersionUID = 1L;
    /** Lcom/fasterxml/jackson/databind/util/NameTransformer; */
    public volatile transient Object _currentlyTransforming;
    /** Ljava/lang/Exception; */
    public transient Object _nullFromCreator;

    /** <init>(Lcom/fasterxml/jackson/databind/deser/BeanDeserializerBase;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) arg1)._ignoreAllUnknown;
        ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self).$init(arg1, i0);
        return;
    }

    /** <init>(Lcom/fasterxml/jackson/databind/deser/BeanDeserializerBase;Lcom/fasterxml/jackson/databind/deser/impl/BeanPropertyMap;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self).$init(arg1, arg2);
        return;
    }

    /** <init>(Lcom/fasterxml/jackson/databind/deser/BeanDeserializerBase;Lcom/fasterxml/jackson/databind/deser/impl/ObjectIdReader;)V */
    public static void initialize$3(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self).$init$2(arg1, arg2);
        return;
    }

    /** <init>(Lcom/fasterxml/jackson/databind/deser/BeanDeserializerBase;Lcom/fasterxml/jackson/databind/util/NameTransformer;)V */
    public static void initialize$4(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self).$init$3(arg1, arg2);
        return;
    }

    /** <init>(Lcom/fasterxml/jackson/databind/deser/BeanDeserializerBase;Ljava/util/Set;)V */
    public static void initialize$5(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self).$init$4(arg1, arg2);
        return;
    }

    /** <init>(Lcom/fasterxml/jackson/databind/deser/BeanDeserializerBase;Ljava/util/Set;Ljava/util/Set;)V */
    public static void initialize$6(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self).$init(arg1, arg2, arg3);
        return;
    }

    /** <init>(Lcom/fasterxml/jackson/databind/deser/BeanDeserializerBase;Z)V */
    public static void initialize$7(Object self, Object arg1, int arg2) throws Throwable {
        ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self).$init(arg1, arg2);
        return;
    }

    /** <init>(Lcom/fasterxml/jackson/databind/deser/BeanDeserializerBuilder;Lcom/fasterxml/jackson/databind/BeanDescription;Lcom/fasterxml/jackson/databind/deser/impl/BeanPropertyMap;Ljava/util/Map;Ljava/util/HashSet;ZLjava/util/Set;Z)V */
    public static void initialize$8(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, int arg6, Object arg7, int arg8) throws Throwable {
        ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self).$init(arg1, arg2, arg3, arg4, arg5, arg6, arg7, arg8);
        return;
    }

    /** <init>(Lcom/fasterxml/jackson/databind/deser/BeanDeserializerBuilder;Lcom/fasterxml/jackson/databind/BeanDescription;Lcom/fasterxml/jackson/databind/deser/impl/BeanPropertyMap;Ljava/util/Map;Ljava/util/HashSet;ZZ)V */
    public static void initialize$9(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, int arg6, int arg7) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o7 = null;
        int i6 = 0, i7 = 0, i8 = 0;
        i7 = 0;
        o7 = null;
        o0 = self;
        o1 = arg1;
        o2 = arg2;
        o3 = arg3;
        o4 = arg4;
        o5 = arg5;
        i6 = arg6;
        i8 = arg7;
        ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) o0).$init(o1, o2, o3, o4, o5, i6, o7, i8);
        return;
    }

    /** handleUnresolvedReference(Lcom/fasterxml/jackson/databind/DeserializationContext;Lcom/fasterxml/jackson/databind/deser/SettableBeanProperty;Lcom/fasterxml/jackson/databind/deser/impl/PropertyValueBuffer;Lcom/fasterxml/jackson/databind/deser/UnresolvedForwardReference;)Lcom/fasterxml/jackson/databind/deser/BeanDeserializer$BeanReferring; */
    public static Object handleUnresolvedReference(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        o6 = api.com.fasterxml.jackson.databind.deser.BeanDeserializer$BeanReferring.$allocate();
        o3 = ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) arg2).getType();
        o0 = o6;
        o1 = arg1;
        o2 = arg4;
        o4 = arg3;
        o5 = arg2;
        ((api.com.fasterxml.jackson.databind.deser.BeanDeserializer$BeanReferring) o0).$init(o1, o2, o3, o4, o5);
        arg1 = ((api.com.fasterxml.jackson.databind.deser.UnresolvedForwardReference) arg4).getRoid();
        ((api.com.fasterxml.jackson.databind.deser.impl.ReadableObjectId) arg1).appendReferring(o6);
        return o6;
    }

    /** vanillaDeserialize(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;Lcom/fasterxml/jackson/core/JsonToken;)Ljava/lang/Object; */
    public static Object vanillaDeserialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg3 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._valueInstantiator;
                    arg3 = ((api.com.fasterxml.jackson.databind.deser.ValueInstantiator) arg3).createUsingDefault(arg2);
                    ((api.com.fasterxml.jackson.core.JsonParser) arg1).setCurrentValue(arg3);
                    i0 = 5;
                    i0 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).hasTokenId(i0);
                    if (i0 == 0) { block = 8; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).currentName();
                case 2:
                    ((api.com.fasterxml.jackson.core.JsonParser) arg1).nextToken();
                    o1 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._beanProperties;
                    o1 = ((api.com.fasterxml.jackson.databind.deser.impl.BeanPropertyMap) o1).find(o0);
                    if (o1 == null) { block = 6; continue; }
                case 3:
                    try {
                        ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) o1).deserializeAndSet(arg1, arg2, arg3);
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
                    o0 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).nextFieldName();
                    if (o0 != null) { block = 2; continue; }
                case 8:
                    return arg3;
            }
        }
    }

    /** _creatorReturnedNullException()Ljava/lang/Exception; */
    public static Object _creatorReturnedNullException(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializer) self)._nullFromCreator;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.java.lang.NullPointerException.$allocate();
                    o1 = "JSON Creator returned null";
                    ((api.java.lang.NullPointerException) o0).$init(o1);
                    ((api.com.fasterxml.jackson.databind.deser.BeanDeserializer) self)._nullFromCreator = o0;
                case 2:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializer) self)._nullFromCreator;
                    return o0;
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
                    o1 = api.com.fasterxml.jackson.databind.deser.BeanDeserializer$1.$SwitchMap$com$fasterxml$jackson$databind$cfg$CoercionAction;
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
                    o0 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializer) self).deserialize(arg1, arg2);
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
                    return arg1;
            }
        }
    }

    /** _deserializeOther(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;Lcom/fasterxml/jackson/core/JsonToken;)Ljava/lang/Object; */
    public static Object _deserializeOther(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg3 == null) { block = 15; continue; }
                case 1:
                    o0 = api.com.fasterxml.jackson.databind.deser.BeanDeserializer$1.$SwitchMap$com$fasterxml$jackson$core$JsonToken;
                    i1 = ((api.java.lang.Enum) arg3).ordinal();
                    i0 = ((int[]) o0)[i1];
                    switch (i0) {
                        case 1: block = 14; continue;
                        case 2: block = 13; continue;
                        case 3: block = 12; continue;
                        case 4: block = 11; continue;
                        case 5: block = 10; continue;
                        case 6: block = 10; continue;
                        case 7: block = 9; continue;
                        case 8: block = 8; continue;
                        case 9: block = 3; continue;
                        case 10: block = 3; continue;
                    }
                case 2:
                    block = 15; continue;
                case 3:
                    i0 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._vanillaProcessing;
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializer) self).vanillaDeserialize(arg1, arg2, arg3);
                    return arg1;
                case 5:
                    arg3 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._objectIdReader;
                    if (arg3 == null) { block = 7; continue; }
                case 6:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self).deserializeWithObjectId(arg1, arg2);
                    return arg1;
                case 7:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializer) self).deserializeFromObject(arg1, arg2);
                    return arg1;
                case 8:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializer) self)._deserializeFromArray(arg1, arg2);
                    return arg1;
                case 9:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializer) self).deserializeFromNull(arg1, arg2);
                    return arg1;
                case 10:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self).deserializeFromBoolean(arg1, arg2);
                    return arg1;
                case 11:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self).deserializeFromEmbedded(arg1, arg2);
                    return arg1;
                case 12:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self).deserializeFromDouble(arg1, arg2);
                    return arg1;
                case 13:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self).deserializeFromNumber(arg1, arg2);
                    return arg1;
                case 14:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self).deserializeFromString(arg1, arg2);
                    return arg1;
                case 15:
                    arg3 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self).getValueType(arg2);
                    arg1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).handleUnexpectedToken(arg3, arg1);
                    return arg1;
            }
        }
    }

    /** _deserializeUsingPropertyBased(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;)Ljava/lang/Object; */
    public static Object _deserializeUsingPropertyBased(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i7 = 0, i8 = 0;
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
                    o6 = o5;
                case 4:
                    o7 = api.com.fasterxml.jackson.core.JsonToken.FIELD_NAME;
                    if (o4 != o7) { block = 40; continue; }
                case 5:
                    o4 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).currentName();
                    ((api.com.fasterxml.jackson.core.JsonParser) arg1).nextToken();
                    o7 = ((api.com.fasterxml.jackson.databind.deser.impl.PropertyBasedCreator) o0).findCreatorProperty(o4);
                    i8 = ((api.com.fasterxml.jackson.databind.deser.impl.PropertyValueBuffer) o1).readIdProperty(o4);
                    if (i8 == 0) { block = 8; continue; }
                case 6:
                    if (o7 != null) { block = 8; continue; }
                case 7:
                    block = 39; continue;
                case 8:
                    if (o7 == null) { block = 24; continue; }
                case 9:
                    if (o2 == null) { block = 12; continue; }
                case 10:
                    i4 = ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) o7).visibleInView(o2);
                    if (i4 != 0) { block = 12; continue; }
                case 11:
                    ((api.com.fasterxml.jackson.core.JsonParser) arg1).skipChildren();
                    block = 39; continue;
                case 12:
                    o4 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializer) self)._deserializeWithErrorWrapping(arg1, arg2, o7);
                    i4 = ((api.com.fasterxml.jackson.databind.deser.impl.PropertyValueBuffer) o1).assignParameter(o7, o4);
                    if (i4 == 0) { block = 39; continue; }
                case 13:
                    ((api.com.fasterxml.jackson.core.JsonParser) arg1).nextToken();
                case 14:
                    try {
                        o0 = ((api.com.fasterxml.jackson.databind.deser.impl.PropertyBasedCreator) o0).build(arg2, o1);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 16; continue;
                    }
                case 15:
                    block = 17; continue;
                case 16:
                    o0 = caughtError;
                    o0 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self).wrapInstantiationProblem(o0, arg2);
                case 17:
                    if (o0 != null) { block = 19; continue; }
                case 18:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self).handledType();
                    o0 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializer) self)._creatorReturnedNullException();
                    arg1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).handleInstantiationProblem(arg1, o3, o0);
                    return arg1;
                case 19:
                    ((api.com.fasterxml.jackson.core.JsonParser) arg1).setCurrentValue(o0);
                    o1 = ((api.java.lang.Object) o0).$getClass();
                    o2 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._beanType;
                    o2 = ((api.com.fasterxml.jackson.databind.JavaType) o2).getRawClass();
                    if (o1 == o2) { block = 21; continue; }
                case 20:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self).handlePolymorphic(arg1, arg2, o0, o6);
                    return arg1;
                case 21:
                    if (o6 == null) { block = 23; continue; }
                case 22:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self).handleUnknownProperties(arg2, o0, o6);
                case 23:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializer) self).deserialize(arg1, arg2, o0);
                    return arg1;
                case 24:
                    o7 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._beanProperties;
                    o7 = ((api.com.fasterxml.jackson.databind.deser.impl.BeanPropertyMap) o7).find(o4);
                    if (o7 == null) { block = 30; continue; }
                case 25:
                    try {
                        o4 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializer) self)._deserializeWithErrorWrapping(arg1, arg2, o7);
                        ((api.com.fasterxml.jackson.databind.deser.impl.PropertyValueBuffer) o1).bufferProperty(o7, o4);
                    } catch (caught.api.com.fasterxml.jackson.databind.deser.UnresolvedForwardReference error) {
                        caughtError = error;
                        block = 27; continue;
                    }
                case 26:
                    block = 39; continue;
                case 27:
                    o4 = caughtError;
                    o4 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializer) self).handleUnresolvedReference(arg2, o7, o1, o4);
                    if (o5 != null) { block = 29; continue; }
                case 28:
                    o5 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o5).$init();
                case 29:
                    ((api.java.util.List) o5).add(o4);
                    block = 39; continue;
                case 30:
                    o7 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._ignorableProps;
                    o8 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._includableProps;
                    i7 = api.com.fasterxml.jackson.databind.util.IgnorePropertiesUtil.shouldIgnore(o4, o7, o8);
                    if (i7 == 0) { block = 32; continue; }
                case 31:
                    o7 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self).handledType();
                    ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self).handleIgnoredProperty(arg1, arg2, o7, o4);
                    block = 39; continue;
                case 32:
                    o7 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._anySetter;
                    if (o7 == null) { block = 36; continue; }
                case 33:
                    try {
                        o8 = ((api.com.fasterxml.jackson.databind.deser.SettableAnyProperty) o7).deserialize(arg1, arg2);
                        ((api.com.fasterxml.jackson.databind.deser.impl.PropertyValueBuffer) o1).bufferAnyProperty(o7, o4, o8);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 35; continue;
                    }
                case 34:
                    block = 39; continue;
                case 35:
                    o7 = caughtError;
                    o8 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._beanType;
                    o8 = ((api.com.fasterxml.jackson.databind.JavaType) o8).getRawClass();
                    ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self).wrapAndThrow(o7, o8, o4, arg2);
                    block = 39; continue;
                case 36:
                    if (o6 != null) { block = 38; continue; }
                case 37:
                    o6 = api.com.fasterxml.jackson.databind.util.TokenBuffer.$allocate();
                    ((api.com.fasterxml.jackson.databind.util.TokenBuffer) o6).$init(arg1, arg2);
                case 38:
                    ((api.com.fasterxml.jackson.databind.util.TokenBuffer) o6).writeFieldName(o4);
                    ((api.com.fasterxml.jackson.databind.util.TokenBuffer) o6).copyCurrentStructure(arg1);
                case 39:
                    o4 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).nextToken();
                    block = 4; continue;
                case 40:
                    try {
                        arg1 = ((api.com.fasterxml.jackson.databind.deser.impl.PropertyBasedCreator) o0).build(arg2, o1);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 42; continue;
                    }
                case 41:
                    block = 43; continue;
                case 42:
                    arg1 = caughtError;
                    ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self).wrapInstantiationProblem(arg1, arg2);
                    arg1 = o3;
                case 43:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._injectables;
                    if (o0 == null) { block = 45; continue; }
                case 44:
                    ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self).injectValues(arg2, arg1);
                case 45:
                    if (o5 == null) { block = 49; continue; }
                case 46:
                    o0 = ((api.java.util.List) o5).iterator();
                case 47:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 49; continue; }
                case 48:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.com.fasterxml.jackson.databind.deser.BeanDeserializer$BeanReferring.class);
                    ((api.com.fasterxml.jackson.databind.deser.BeanDeserializer$BeanReferring) o1).setBean(arg1);
                    block = 47; continue;
                case 49:
                    if (o6 == null) { block = 53; continue; }
                case 50:
                    o0 = ((api.java.lang.Object) arg1).$getClass();
                    o1 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._beanType;
                    o1 = ((api.com.fasterxml.jackson.databind.JavaType) o1).getRawClass();
                    if (o0 == o1) { block = 52; continue; }
                case 51:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self).handlePolymorphic(o3, arg2, arg1, o6);
                    return arg1;
                case 52:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self).handleUnknownProperties(arg2, arg1, o6);
                case 53:
                    return arg1;
            }
        }
    }

    /** _deserializeWithErrorWrapping(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;Lcom/fasterxml/jackson/databind/deser/SettableBeanProperty;)Ljava/lang/Object; */
    public static Object _deserializeWithErrorWrapping(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        arg1 = ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) arg3).deserialize(arg1, arg2);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    return arg1;
                case 2:
                    arg1 = caughtError;
                    o0 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._beanType;
                    o0 = ((api.com.fasterxml.jackson.databind.JavaType) o0).getRawClass();
                    arg3 = ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) arg3).getName();
                    ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self).wrapAndThrow(arg1, o0, arg3, arg2);
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** _missingToken(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;)Ljava/lang/Object; */
    public static Object _missingToken(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self).handledType();
        arg1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).endOfInputException(arg1);
        throw (Throwable) arg1;
    }

    /** asArrayDeserializer()Lcom/fasterxml/jackson/databind/deser/BeanDeserializerBase; */
    public static Object asArrayDeserializer(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._beanProperties;
        o0 = ((api.com.fasterxml.jackson.databind.deser.impl.BeanPropertyMap) o0).getPropertiesInInsertionOrder();
        o1 = api.com.fasterxml.jackson.databind.deser.impl.BeanAsArrayDeserializer.$allocate();
        ((api.com.fasterxml.jackson.databind.deser.impl.BeanAsArrayDeserializer) o1).$init(self, o0);
        return o1;
    }

    /** deserialize(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;)Ljava/lang/Object; */
    public static Object deserialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).isExpectedStartObjectToken();
                    if (i0 == 0) { block = 6; continue; }
                case 1:
                    i0 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._vanillaProcessing;
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    o0 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).nextToken();
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializer) self).vanillaDeserialize(arg1, arg2, o0);
                    return arg1;
                case 3:
                    ((api.com.fasterxml.jackson.core.JsonParser) arg1).nextToken();
                    o0 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._objectIdReader;
                    if (o0 == null) { block = 5; continue; }
                case 4:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self).deserializeWithObjectId(arg1, arg2);
                    return arg1;
                case 5:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializer) self).deserializeFromObject(arg1, arg2);
                    return arg1;
                case 6:
                    o0 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).currentToken();
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializer) self)._deserializeOther(arg1, arg2, o0);
                    return arg1;
            }
        }
    }

    /** deserialize(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object deserialize$2(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.com.fasterxml.jackson.core.JsonParser) arg1).setCurrentValue(arg3);
                    o0 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._injectables;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self).injectValues(arg2, arg3);
                case 2:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._unwrappedPropertyHandler;
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializer) self).deserializeWithUnwrapped(arg1, arg2, arg3);
                    return arg1;
                case 4:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._externalTypeIdHandler;
                    if (o0 == null) { block = 6; continue; }
                case 5:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializer) self).deserializeWithExternalTypeId(arg1, arg2, arg3);
                    return arg1;
                case 6:
                    i0 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).isExpectedStartObjectToken();
                    if (i0 == 0) { block = 9; continue; }
                case 7:
                    o0 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).nextFieldName();
                    if (o0 != null) { block = 11; continue; }
                case 8:
                    return arg3;
                case 9:
                    i0 = 5;
                    i0 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).hasTokenId(i0);
                    if (i0 == 0) { block = 20; continue; }
                case 10:
                    o0 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).currentName();
                case 11:
                    i1 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._needViewProcesing;
                    if (i1 == 0) { block = 14; continue; }
                case 12:
                    o1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).getActiveView();
                    if (o1 == null) { block = 14; continue; }
                case 13:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializer) self).deserializeWithView(arg1, arg2, arg3, o1);
                    return arg1;
                case 14:
                    ((api.com.fasterxml.jackson.core.JsonParser) arg1).nextToken();
                    o1 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._beanProperties;
                    o1 = ((api.com.fasterxml.jackson.databind.deser.impl.BeanPropertyMap) o1).find(o0);
                    if (o1 == null) { block = 18; continue; }
                case 15:
                    try {
                        ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) o1).deserializeAndSet(arg1, arg2, arg3);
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
                    o0 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).nextFieldName();
                    if (o0 != null) { block = 14; continue; }
                case 20:
                    return arg3;
            }
        }
    }

    /** deserializeFromNull(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;)Ljava/lang/Object; */
    public static Object deserializeFromNull(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).requiresCustomCodec();
                    if (i0 == 0) { block = 5; continue; }
                case 1:
                    o0 = api.com.fasterxml.jackson.databind.util.TokenBuffer.$allocate();
                    ((api.com.fasterxml.jackson.databind.util.TokenBuffer) o0).$init(arg1, arg2);
                    ((api.com.fasterxml.jackson.databind.util.TokenBuffer) o0).writeEndObject();
                    arg1 = ((api.com.fasterxml.jackson.databind.util.TokenBuffer) o0).asParser(arg1);
                    ((api.com.fasterxml.jackson.core.JsonParser) arg1).nextToken();
                    i0 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._vanillaProcessing;
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    o0 = api.com.fasterxml.jackson.core.JsonToken.END_OBJECT;
                    arg2 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializer) self).vanillaDeserialize(arg1, arg2, o0);
                    block = 4; continue;
                case 3:
                    arg2 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializer) self).deserializeFromObject(arg1, arg2);
                case 4:
                    ((api.com.fasterxml.jackson.core.JsonParser) arg1).close();
                    return arg2;
                case 5:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self).getValueType(arg2);
                    arg1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).handleUnexpectedToken(o0, arg1);
                    return arg1;
            }
        }
    }

    /** deserializeFromObject(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;)Ljava/lang/Object; */
    public static Object deserializeFromObject(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._objectIdReader;
                    i1 = 5;
                    if (o0 == null) { block = 5; continue; }
                case 1:
                    i0 = ((api.com.fasterxml.jackson.databind.deser.impl.ObjectIdReader) o0).maySerializeAsObject();
                    if (i0 == 0) { block = 5; continue; }
                case 2:
                    i0 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).hasTokenId(i1);
                    if (i0 == 0) { block = 5; continue; }
                case 3:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._objectIdReader;
                    o2 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).currentName();
                    i0 = ((api.com.fasterxml.jackson.databind.deser.impl.ObjectIdReader) o0).isValidReferencePropertyName(o2, arg1);
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self).deserializeFromObjectId(arg1, arg2);
                    return arg1;
                case 5:
                    i0 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._nonStandardCreation;
                    if (i0 == 0) { block = 11; continue; }
                case 6:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._unwrappedPropertyHandler;
                    if (o0 == null) { block = 8; continue; }
                case 7:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializer) self).deserializeWithUnwrapped(arg1, arg2);
                    return arg1;
                case 8:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._externalTypeIdHandler;
                    if (o0 == null) { block = 10; continue; }
                case 9:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializer) self).deserializeWithExternalTypeId(arg1, arg2);
                    return arg1;
                case 10:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self).deserializeFromObjectUsingNonDefault(arg1, arg2);
                    return arg1;
                case 11:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._valueInstantiator;
                    o0 = ((api.com.fasterxml.jackson.databind.deser.ValueInstantiator) o0).createUsingDefault(arg2);
                    ((api.com.fasterxml.jackson.core.JsonParser) arg1).setCurrentValue(o0);
                    i2 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).canReadObjectId();
                    if (i2 == 0) { block = 14; continue; }
                case 12:
                    o2 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).getObjectId();
                    if (o2 == null) { block = 14; continue; }
                case 13:
                    ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._handleTypedObjectId(arg1, arg2, o0, o2);
                case 14:
                    o2 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._injectables;
                    if (o2 == null) { block = 16; continue; }
                case 15:
                    ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self).injectValues(arg2, o0);
                case 16:
                    i2 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._needViewProcesing;
                    if (i2 == 0) { block = 19; continue; }
                case 17:
                    o2 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).getActiveView();
                    if (o2 == null) { block = 19; continue; }
                case 18:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializer) self).deserializeWithView(arg1, arg2, o0, o2);
                    return arg1;
                case 19:
                    i1 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).hasTokenId(i1);
                    if (i1 == 0) { block = 27; continue; }
                case 20:
                    o1 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).currentName();
                case 21:
                    ((api.com.fasterxml.jackson.core.JsonParser) arg1).nextToken();
                    o2 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._beanProperties;
                    o2 = ((api.com.fasterxml.jackson.databind.deser.impl.BeanPropertyMap) o2).find(o1);
                    if (o2 == null) { block = 25; continue; }
                case 22:
                    try {
                        ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) o2).deserializeAndSet(arg1, arg2, o0);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 24; continue;
                    }
                case 23:
                    block = 26; continue;
                case 24:
                    o2 = caughtError;
                    ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self).wrapAndThrow(o2, o0, o1, arg2);
                    block = 26; continue;
                case 25:
                    ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self).handleUnknownVanilla(arg1, arg2, o0, o1);
                case 26:
                    o1 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).nextFieldName();
                    if (o1 != null) { block = 21; continue; }
                case 27:
                    return o0;
            }
        }
    }

    /** deserializeUsingPropertyBasedWithExternalTypeId(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;)Ljava/lang/Object; */
    public static Object deserializeUsingPropertyBasedWithExternalTypeId(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i5 = 0, i6 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._externalTypeIdHandler;
                    o0 = ((api.com.fasterxml.jackson.databind.deser.impl.ExternalTypeHandler) o0).start();
                    o1 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._propertyBasedCreator;
                    o2 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._objectIdReader;
                    o2 = ((api.com.fasterxml.jackson.databind.deser.impl.PropertyBasedCreator) o1).startBuilding(arg1, arg2, o2);
                    o3 = api.com.fasterxml.jackson.databind.util.TokenBuffer.$allocate();
                    ((api.com.fasterxml.jackson.databind.util.TokenBuffer) o3).$init(arg1, arg2);
                    ((api.com.fasterxml.jackson.databind.util.TokenBuffer) o3).writeStartObject();
                    o4 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).currentToken();
                case 1:
                    o5 = api.com.fasterxml.jackson.core.JsonToken.FIELD_NAME;
                    if (o4 != o5) { block = 27; continue; }
                case 2:
                    o4 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).currentName();
                    ((api.com.fasterxml.jackson.core.JsonParser) arg1).nextToken();
                    o5 = ((api.com.fasterxml.jackson.databind.deser.impl.PropertyBasedCreator) o1).findCreatorProperty(o4);
                    i6 = ((api.com.fasterxml.jackson.databind.deser.impl.PropertyValueBuffer) o2).readIdProperty(o4);
                    if (i6 == 0) { block = 5; continue; }
                case 3:
                    if (o5 != null) { block = 5; continue; }
                case 4:
                    block = 26; continue;
                case 5:
                    i6 = 0;
                    o6 = null;
                    if (o5 == null) { block = 17; continue; }
                case 6:
                    i6 = ((api.com.fasterxml.jackson.databind.deser.impl.ExternalTypeHandler) o0).handlePropertyValue(arg1, arg2, o4, o6);
                    if (i6 == 0) { block = 8; continue; }
                case 7:
                    block = 26; continue;
                case 8:
                    o6 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializer) self)._deserializeWithErrorWrapping(arg1, arg2, o5);
                    i5 = ((api.com.fasterxml.jackson.databind.deser.impl.PropertyValueBuffer) o2).assignParameter(o5, o6);
                    if (i5 == 0) { block = 26; continue; }
                case 9:
                    o5 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).nextToken();
                case 10:
                    try {
                        o1 = ((api.com.fasterxml.jackson.databind.deser.impl.PropertyBasedCreator) o1).build(arg2, o2);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 16; continue;
                    }
                case 11:
                    o2 = api.com.fasterxml.jackson.core.JsonToken.FIELD_NAME;
                    if (o5 != o2) { block = 13; continue; }
                case 12:
                    ((api.com.fasterxml.jackson.core.JsonParser) arg1).nextToken();
                    ((api.com.fasterxml.jackson.databind.util.TokenBuffer) o3).copyCurrentStructure(arg1);
                    o5 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).nextToken();
                    block = 11; continue;
                case 13:
                    o2 = ((api.java.lang.Object) o1).$getClass();
                    o3 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._beanType;
                    o3 = ((api.com.fasterxml.jackson.databind.JavaType) o3).getRawClass();
                    if (o2 == o3) { block = 15; continue; }
                case 14:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._beanType;
                    o0 = ((api.java.lang.Object) o1).$getClass();
                    o0 = new api.java.lang.Object[] {(api.java.lang.Object) arg1, (api.java.lang.Object) o0};
                    o1 = "Cannot create polymorphic instances with external type ids (%s -> %s)";
                    o0 = api.java.lang.String.format(o1, o0);
                    arg1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).reportBadDefinition(arg1, o0);
                    return arg1;
                case 15:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.impl.ExternalTypeHandler) o0).complete(arg1, arg2, o1);
                    return arg1;
                case 16:
                    o5 = caughtError;
                    o6 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._beanType;
                    o6 = ((api.com.fasterxml.jackson.databind.JavaType) o6).getRawClass();
                    ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self).wrapAndThrow(o5, o6, o4, arg2);
                    block = 26; continue;
                case 17:
                    o5 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._beanProperties;
                    o5 = ((api.com.fasterxml.jackson.databind.deser.impl.BeanPropertyMap) o5).find(o4);
                    if (o5 == null) { block = 19; continue; }
                case 18:
                    o4 = ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) o5).deserialize(arg1, arg2);
                    ((api.com.fasterxml.jackson.databind.deser.impl.PropertyValueBuffer) o2).bufferProperty(o5, o4);
                    block = 26; continue;
                case 19:
                    i5 = ((api.com.fasterxml.jackson.databind.deser.impl.ExternalTypeHandler) o0).handlePropertyValue(arg1, arg2, o4, o6);
                    if (i5 == 0) { block = 21; continue; }
                case 20:
                    block = 26; continue;
                case 21:
                    o5 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._ignorableProps;
                    o6 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._includableProps;
                    i5 = api.com.fasterxml.jackson.databind.util.IgnorePropertiesUtil.shouldIgnore(o4, o5, o6);
                    if (i5 == 0) { block = 23; continue; }
                case 22:
                    o5 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self).handledType();
                    ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self).handleIgnoredProperty(arg1, arg2, o5, o4);
                    block = 26; continue;
                case 23:
                    o5 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._anySetter;
                    if (o5 == null) { block = 25; continue; }
                case 24:
                    o6 = ((api.com.fasterxml.jackson.databind.deser.SettableAnyProperty) o5).deserialize(arg1, arg2);
                    ((api.com.fasterxml.jackson.databind.deser.impl.PropertyValueBuffer) o2).bufferAnyProperty(o5, o4, o6);
                    block = 26; continue;
                case 25:
                    o5 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self)._valueClass;
                    ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self).handleUnknownProperty(arg1, arg2, o5, o4);
                case 26:
                    o4 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).nextToken();
                    block = 1; continue;
                case 27:
                    ((api.com.fasterxml.jackson.databind.util.TokenBuffer) o3).writeEndObject();
                case 28:
                    try {
                        arg1 = ((api.com.fasterxml.jackson.databind.deser.impl.ExternalTypeHandler) o0).complete(arg1, arg2, o2, o1);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 30; continue;
                    }
                case 29:
                    return arg1;
                case 30:
                    arg1 = caughtError;
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self).wrapInstantiationProblem(arg1, arg2);
                    return arg1;
            }
        }
    }

    /** deserializeUsingPropertyBasedWithUnwrapped(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;)Ljava/lang/Object; */
    public static Object deserializeUsingPropertyBasedWithUnwrapped(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i3 = 0, i4 = 0, i5 = 0, i6 = 0, iA1 = 0;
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
                    i5 = 0;
                    o5 = null;
                    if (o3 != o4) { block = 30; continue; }
                case 2:
                    o3 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).currentName();
                    ((api.com.fasterxml.jackson.core.JsonParser) arg1).nextToken();
                    o4 = ((api.com.fasterxml.jackson.databind.deser.impl.PropertyBasedCreator) o0).findCreatorProperty(o3);
                    i6 = ((api.com.fasterxml.jackson.databind.deser.impl.PropertyValueBuffer) o1).readIdProperty(o3);
                    if (i6 == 0) { block = 5; continue; }
                case 3:
                    if (o4 != null) { block = 5; continue; }
                case 4:
                    block = 29; continue;
                case 5:
                    if (o4 == null) { block = 19; continue; }
                case 6:
                    o3 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializer) self)._deserializeWithErrorWrapping(arg1, arg2, o4);
                    i3 = ((api.com.fasterxml.jackson.databind.deser.impl.PropertyValueBuffer) o1).assignParameter(o4, o3);
                    if (i3 == 0) { block = 29; continue; }
                case 7:
                    o3 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).nextToken();
                case 8:
                    try {
                        o0 = ((api.com.fasterxml.jackson.databind.deser.impl.PropertyBasedCreator) o0).build(arg2, o1);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 9:
                    block = 11; continue;
                case 10:
                    o0 = caughtError;
                    o0 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self).wrapInstantiationProblem(o0, arg2);
                case 11:
                    ((api.com.fasterxml.jackson.core.JsonParser) arg1).setCurrentValue(o0);
                case 12:
                    o1 = api.com.fasterxml.jackson.core.JsonToken.FIELD_NAME;
                    if (o3 != o1) { block = 14; continue; }
                case 13:
                    ((api.com.fasterxml.jackson.databind.util.TokenBuffer) o2).copyCurrentStructure(arg1);
                    o3 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).nextToken();
                    block = 12; continue;
                case 14:
                    o1 = api.com.fasterxml.jackson.core.JsonToken.END_OBJECT;
                    if (o3 == o1) { block = 16; continue; }
                case 15:
                    o3 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self).handledType();
                    o3 = ((api.java.lang.Class) o3).getName();
                    o3 = new api.java.lang.Object[] {(api.java.lang.Object) o3};
                    o6 = "Attempted to unwrap \'%s\' value";
                    ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).reportWrongTokenException(self, o1, o6, o3);
                case 16:
                    ((api.com.fasterxml.jackson.databind.util.TokenBuffer) o2).writeEndObject();
                    o1 = ((api.java.lang.Object) o0).$getClass();
                    o3 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._beanType;
                    o3 = ((api.com.fasterxml.jackson.databind.JavaType) o3).getRawClass();
                    if (o1 == o3) { block = 18; continue; }
                case 17:
                    iA1 = 0;
                    arg1 = null;
                    arg1 = new api.java.lang.Object[iA1];
                    o0 = "Cannot create polymorphic instances with unwrapped values";
                    ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).reportInputMismatch$3(o4, o0, arg1);
                    return o5;
                case 18:
                    o1 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._unwrappedPropertyHandler;
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.impl.UnwrappedPropertyHandler) o1).processUnwrapped(arg1, arg2, o0, o2);
                    return arg1;
                case 19:
                    o4 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._beanProperties;
                    o4 = ((api.com.fasterxml.jackson.databind.deser.impl.BeanPropertyMap) o4).find(o3);
                    if (o4 == null) { block = 21; continue; }
                case 20:
                    o3 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializer) self)._deserializeWithErrorWrapping(arg1, arg2, o4);
                    ((api.com.fasterxml.jackson.databind.deser.impl.PropertyValueBuffer) o1).bufferProperty(o4, o3);
                    block = 29; continue;
                case 21:
                    o4 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._ignorableProps;
                    o5 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._includableProps;
                    i4 = api.com.fasterxml.jackson.databind.util.IgnorePropertiesUtil.shouldIgnore(o3, o4, o5);
                    if (i4 == 0) { block = 23; continue; }
                case 22:
                    o4 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self).handledType();
                    ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self).handleIgnoredProperty(arg1, arg2, o4, o3);
                    block = 29; continue;
                case 23:
                    o4 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._anySetter;
                    if (o4 != null) { block = 25; continue; }
                case 24:
                    ((api.com.fasterxml.jackson.databind.util.TokenBuffer) o2).writeFieldName(o3);
                    ((api.com.fasterxml.jackson.databind.util.TokenBuffer) o2).copyCurrentStructure(arg1);
                    block = 29; continue;
                case 25:
                    o4 = api.com.fasterxml.jackson.databind.util.TokenBuffer.asCopyOfValue(arg1);
                    ((api.com.fasterxml.jackson.databind.util.TokenBuffer) o2).writeFieldName(o3);
                    ((api.com.fasterxml.jackson.databind.util.TokenBuffer) o2).append(o4);
                case 26:
                    try {
                        o5 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._anySetter;
                        o4 = ((api.com.fasterxml.jackson.databind.util.TokenBuffer) o4).asParserOnFirstToken();
                        o4 = ((api.com.fasterxml.jackson.databind.deser.SettableAnyProperty) o5).deserialize(o4, arg2);
                        ((api.com.fasterxml.jackson.databind.deser.impl.PropertyValueBuffer) o1).bufferAnyProperty(o5, o3, o4);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 28; continue;
                    }
                case 27:
                    block = 29; continue;
                case 28:
                    o4 = caughtError;
                    o5 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._beanType;
                    o5 = ((api.com.fasterxml.jackson.databind.JavaType) o5).getRawClass();
                    ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self).wrapAndThrow(o4, o5, o3, arg2);
                case 29:
                    o3 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).nextToken();
                    block = 1; continue;
                case 30:
                    try {
                        o0 = ((api.com.fasterxml.jackson.databind.deser.impl.PropertyBasedCreator) o0).build(arg2, o1);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 32; continue;
                    }
                case 31:
                    o1 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._unwrappedPropertyHandler;
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.impl.UnwrappedPropertyHandler) o1).processUnwrapped(arg1, arg2, o0, o2);
                    return arg1;
                case 32:
                    arg1 = caughtError;
                    ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self).wrapInstantiationProblem(arg1, arg2);
                    return o5;
            }
        }
    }

    /** deserializeWithExternalTypeId(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;)Ljava/lang/Object; */
    public static Object deserializeWithExternalTypeId(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._propertyBasedCreator;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializer) self).deserializeUsingPropertyBasedWithExternalTypeId(arg1, arg2);
                    return arg1;
                case 2:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._delegateDeserializer;
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    o1 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._valueInstantiator;
                    arg1 = ((api.com.fasterxml.jackson.databind.JsonDeserializer) o0).deserialize(arg1, arg2);
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.ValueInstantiator) o1).createUsingDelegate(arg2, arg1);
                    return arg1;
                case 4:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._valueInstantiator;
                    o0 = ((api.com.fasterxml.jackson.databind.deser.ValueInstantiator) o0).createUsingDefault(arg2);
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializer) self).deserializeWithExternalTypeId(arg1, arg2, o0);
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
                        ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) o4).deserializeAndSet(arg1, arg2, arg3);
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
        int i2 = 0, i3 = 0, i4 = 0, i5 = 0;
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
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializer) self).deserializeUsingPropertyBasedWithUnwrapped(arg1, arg2);
                    return arg1;
                case 4:
                    o0 = api.com.fasterxml.jackson.databind.util.TokenBuffer.$allocate();
                    ((api.com.fasterxml.jackson.databind.util.TokenBuffer) o0).$init(arg1, arg2);
                    ((api.com.fasterxml.jackson.databind.util.TokenBuffer) o0).writeStartObject();
                    o1 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._valueInstantiator;
                    o1 = ((api.com.fasterxml.jackson.databind.deser.ValueInstantiator) o1).createUsingDefault(arg2);
                    ((api.com.fasterxml.jackson.core.JsonParser) arg1).setCurrentValue(o1);
                    o2 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._injectables;
                    if (o2 == null) { block = 6; continue; }
                case 5:
                    ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self).injectValues(arg2, o1);
                case 6:
                    i2 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._needViewProcesing;
                    i3 = 0;
                    o3 = null;
                    if (i2 == 0) { block = 8; continue; }
                case 7:
                    o2 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).getActiveView();
                    block = 9; continue;
                case 8:
                    o2 = o3;
                case 9:
                    i4 = 5;
                    i4 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).hasTokenId(i4);
                    if (i4 == 0) { block = 11; continue; }
                case 10:
                    o3 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).currentName();
                case 11:
                    if (o3 == null) { block = 28; continue; }
                case 12:
                    ((api.com.fasterxml.jackson.core.JsonParser) arg1).nextToken();
                    o4 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._beanProperties;
                    o4 = ((api.com.fasterxml.jackson.databind.deser.impl.BeanPropertyMap) o4).find(o3);
                    if (o4 == null) { block = 19; continue; }
                case 13:
                    if (o2 == null) { block = 16; continue; }
                case 14:
                    i5 = ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) o4).visibleInView(o2);
                    if (i5 != 0) { block = 16; continue; }
                case 15:
                    ((api.com.fasterxml.jackson.core.JsonParser) arg1).skipChildren();
                    block = 27; continue;
                case 16:
                    try {
                        ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) o4).deserializeAndSet(arg1, arg2, o1);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 18; continue;
                    }
                case 17:
                    block = 27; continue;
                case 18:
                    o4 = caughtError;
                    ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self).wrapAndThrow(o4, o1, o3, arg2);
                    block = 27; continue;
                case 19:
                    o4 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._ignorableProps;
                    o5 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._includableProps;
                    i4 = api.com.fasterxml.jackson.databind.util.IgnorePropertiesUtil.shouldIgnore(o3, o4, o5);
                    if (i4 == 0) { block = 21; continue; }
                case 20:
                    ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self).handleIgnoredProperty(arg1, arg2, o1, o3);
                    block = 27; continue;
                case 21:
                    o4 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._anySetter;
                    if (o4 != null) { block = 23; continue; }
                case 22:
                    ((api.com.fasterxml.jackson.databind.util.TokenBuffer) o0).writeFieldName(o3);
                    ((api.com.fasterxml.jackson.databind.util.TokenBuffer) o0).copyCurrentStructure(arg1);
                    block = 27; continue;
                case 23:
                    o4 = api.com.fasterxml.jackson.databind.util.TokenBuffer.asCopyOfValue(arg1);
                    ((api.com.fasterxml.jackson.databind.util.TokenBuffer) o0).writeFieldName(o3);
                    ((api.com.fasterxml.jackson.databind.util.TokenBuffer) o0).append(o4);
                case 24:
                    try {
                        o5 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._anySetter;
                        o4 = ((api.com.fasterxml.jackson.databind.util.TokenBuffer) o4).asParserOnFirstToken();
                        ((api.com.fasterxml.jackson.databind.deser.SettableAnyProperty) o5).deserializeAndSet(o4, arg2, o1, o3);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 26; continue;
                    }
                case 25:
                    block = 27; continue;
                case 26:
                    o4 = caughtError;
                    ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self).wrapAndThrow(o4, o1, o3, arg2);
                case 27:
                    o3 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).nextFieldName();
                    block = 11; continue;
                case 28:
                    ((api.com.fasterxml.jackson.databind.util.TokenBuffer) o0).writeEndObject();
                    o2 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._unwrappedPropertyHandler;
                    ((api.com.fasterxml.jackson.databind.deser.impl.UnwrappedPropertyHandler) o2).processUnwrapped(arg1, arg2, o1, o0);
                    return o1;
            }
        }
    }

    /** deserializeWithUnwrapped(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object deserializeWithUnwrapped$2(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i2 = 0, i3 = 0, i4 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).currentToken();
                    o1 = api.com.fasterxml.jackson.core.JsonToken.START_OBJECT;
                    if (o0 != o1) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).nextToken();
                case 2:
                    o1 = api.com.fasterxml.jackson.databind.util.TokenBuffer.$allocate();
                    ((api.com.fasterxml.jackson.databind.util.TokenBuffer) o1).$init(arg1, arg2);
                    ((api.com.fasterxml.jackson.databind.util.TokenBuffer) o1).writeStartObject();
                    i2 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._needViewProcesing;
                    if (i2 == 0) { block = 4; continue; }
                case 3:
                    o2 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).getActiveView();
                    block = 5; continue;
                case 4:
                    i2 = 0;
                    o2 = null;
                case 5:
                    o3 = api.com.fasterxml.jackson.core.JsonToken.FIELD_NAME;
                    if (o0 != o3) { block = 22; continue; }
                case 6:
                    o0 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).currentName();
                    o3 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._beanProperties;
                    o3 = ((api.com.fasterxml.jackson.databind.deser.impl.BeanPropertyMap) o3).find(o0);
                    ((api.com.fasterxml.jackson.core.JsonParser) arg1).nextToken();
                    if (o3 == null) { block = 13; continue; }
                case 7:
                    if (o2 == null) { block = 10; continue; }
                case 8:
                    i4 = ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) o3).visibleInView(o2);
                    if (i4 != 0) { block = 10; continue; }
                case 9:
                    ((api.com.fasterxml.jackson.core.JsonParser) arg1).skipChildren();
                    block = 21; continue;
                case 10:
                    try {
                        ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) o3).deserializeAndSet(arg1, arg2, arg3);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 11:
                    block = 21; continue;
                case 12:
                    o3 = caughtError;
                    ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self).wrapAndThrow(o3, arg3, o0, arg2);
                    block = 21; continue;
                case 13:
                    o3 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._ignorableProps;
                    o4 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._includableProps;
                    i3 = api.com.fasterxml.jackson.databind.util.IgnorePropertiesUtil.shouldIgnore(o0, o3, o4);
                    if (i3 == 0) { block = 15; continue; }
                case 14:
                    ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self).handleIgnoredProperty(arg1, arg2, arg3, o0);
                    block = 21; continue;
                case 15:
                    o3 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._anySetter;
                    if (o3 != null) { block = 17; continue; }
                case 16:
                    ((api.com.fasterxml.jackson.databind.util.TokenBuffer) o1).writeFieldName(o0);
                    ((api.com.fasterxml.jackson.databind.util.TokenBuffer) o1).copyCurrentStructure(arg1);
                    block = 21; continue;
                case 17:
                    o3 = api.com.fasterxml.jackson.databind.util.TokenBuffer.asCopyOfValue(arg1);
                    ((api.com.fasterxml.jackson.databind.util.TokenBuffer) o1).writeFieldName(o0);
                    ((api.com.fasterxml.jackson.databind.util.TokenBuffer) o1).append(o3);
                case 18:
                    try {
                        o4 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._anySetter;
                        o3 = ((api.com.fasterxml.jackson.databind.util.TokenBuffer) o3).asParserOnFirstToken();
                        ((api.com.fasterxml.jackson.databind.deser.SettableAnyProperty) o4).deserializeAndSet(o3, arg2, arg3, o0);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 20; continue;
                    }
                case 19:
                    block = 21; continue;
                case 20:
                    o3 = caughtError;
                    ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self).wrapAndThrow(o3, arg3, o0, arg2);
                case 21:
                    o0 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).nextToken();
                    block = 5; continue;
                case 22:
                    ((api.com.fasterxml.jackson.databind.util.TokenBuffer) o1).writeEndObject();
                    o0 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._unwrappedPropertyHandler;
                    ((api.com.fasterxml.jackson.databind.deser.impl.UnwrappedPropertyHandler) o0).processUnwrapped(arg1, arg2, arg3, o1);
                    return arg3;
            }
        }
    }

    /** deserializeWithView(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;Ljava/lang/Object;Ljava/lang/Class;)Ljava/lang/Object; */
    public static Object deserializeWithView(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 5;
                    i0 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).hasTokenId(i0);
                    if (i0 == 0) { block = 10; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).currentName();
                case 2:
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
                        ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) o1).deserializeAndSet(arg1, arg2, arg3);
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
                    o0 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).nextFieldName();
                    if (o0 != null) { block = 2; continue; }
                case 10:
                    return arg3;
            }
        }
    }

    /** unwrappingDeserializer(Lcom/fasterxml/jackson/databind/util/NameTransformer;)Lcom/fasterxml/jackson/databind/JsonDeserializer; */
    public static Object unwrappingDeserializer(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.java.lang.Object) self).$getClass();
                    o1 = api.com.fasterxml.jackson.databind.deser.BeanDeserializer.class;
                    if (o0 == o1) { block = 2; continue; }
                case 1:
                    return self;
                case 2:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializer) self)._currentlyTransforming;
                    if (o0 != arg1) { block = 4; continue; }
                case 3:
                    return self;
                case 4:
                    ((api.com.fasterxml.jackson.databind.deser.BeanDeserializer) self)._currentlyTransforming = arg1;
                    i0 = 0;
                    o0 = null;
                case 5:
                    try {
                        o1 = api.com.fasterxml.jackson.databind.deser.BeanDeserializer.$allocate();
                        ((api.com.fasterxml.jackson.databind.deser.BeanDeserializer) o1).$init(self, arg1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 6:
                    ((api.com.fasterxml.jackson.databind.deser.BeanDeserializer) self)._currentlyTransforming = o0;
                    return o1;
                case 7:
                    arg1 = caughtError;
                    ((api.com.fasterxml.jackson.databind.deser.BeanDeserializer) self)._currentlyTransforming = o0;
                    throw (Throwable) arg1;
            }
        }
    }

    /** withBeanProperties(Lcom/fasterxml/jackson/databind/deser/impl/BeanPropertyMap;)Lcom/fasterxml/jackson/databind/deser/BeanDeserializerBase; */
    public static Object withBeanProperties(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.databind.deser.BeanDeserializer.$allocate();
        ((api.com.fasterxml.jackson.databind.deser.BeanDeserializer) o0).$init$2(self, arg1);
        return o0;
    }

    /** withByNameInclusion(Ljava/util/Set;Ljava/util/Set;)Lcom/fasterxml/jackson/databind/deser/BeanDeserializer; */
    public static Object withByNameInclusion(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.databind.deser.BeanDeserializer.$allocate();
        ((api.com.fasterxml.jackson.databind.deser.BeanDeserializer) o0).$init(self, arg1, arg2);
        return o0;
    }

    /** withByNameInclusion(Ljava/util/Set;Ljava/util/Set;)Lcom/fasterxml/jackson/databind/deser/BeanDeserializerBase; */
    public static Object withByNameInclusion$2(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializer) self).withByNameInclusion(arg1, arg2);
        return arg1;
    }

    /** withIgnoreAllUnknown(Z)Lcom/fasterxml/jackson/databind/deser/BeanDeserializerBase; */
    public static Object withIgnoreAllUnknown(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.databind.deser.BeanDeserializer.$allocate();
        ((api.com.fasterxml.jackson.databind.deser.BeanDeserializer) o0).$init(self, arg1);
        return o0;
    }

    /** withObjectIdReader(Lcom/fasterxml/jackson/databind/deser/impl/ObjectIdReader;)Lcom/fasterxml/jackson/databind/deser/BeanDeserializer; */
    public static Object withObjectIdReader(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.databind.deser.BeanDeserializer.$allocate();
        ((api.com.fasterxml.jackson.databind.deser.BeanDeserializer) o0).$init$3(self, arg1);
        return o0;
    }

    /** withObjectIdReader(Lcom/fasterxml/jackson/databind/deser/impl/ObjectIdReader;)Lcom/fasterxml/jackson/databind/deser/BeanDeserializerBase; */
    public static Object withObjectIdReader$2(Object self, Object arg1) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializer) self).withObjectIdReader(arg1);
        return arg1;
    }
}
