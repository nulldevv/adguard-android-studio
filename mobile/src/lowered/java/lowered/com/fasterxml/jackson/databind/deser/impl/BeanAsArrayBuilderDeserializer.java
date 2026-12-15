package lowered.com.fasterxml.jackson.databind.deser.impl;

/** BeanAsArrayBuilderDeserializer.java (com.fasterxml.jackson.databind.deser.impl.BeanAsArrayBuilderDeserializer) */
public final class BeanAsArrayBuilderDeserializer {
    public static final long serialVersionUID = 1L;
    /** Lcom/fasterxml/jackson/databind/introspect/AnnotatedMethod; */
    public Object _buildMethod;
    /** Lcom/fasterxml/jackson/databind/deser/BeanDeserializerBase; */
    public Object _delegate;
    /** [Lcom/fasterxml/jackson/databind/deser/SettableBeanProperty; */
    public Object[] _orderedProperties;
    /** Lcom/fasterxml/jackson/databind/JavaType; */
    public Object _targetType;

    /** <init>(Lcom/fasterxml/jackson/databind/deser/BeanDeserializerBase;Lcom/fasterxml/jackson/databind/JavaType;[Lcom/fasterxml/jackson/databind/deser/SettableBeanProperty;Lcom/fasterxml/jackson/databind/introspect/AnnotatedMethod;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self).$init(arg1);
        ((api.com.fasterxml.jackson.databind.deser.impl.BeanAsArrayBuilderDeserializer) self)._delegate = arg1;
        ((api.com.fasterxml.jackson.databind.deser.impl.BeanAsArrayBuilderDeserializer) self)._targetType = arg2;
        ((api.com.fasterxml.jackson.databind.deser.impl.BeanAsArrayBuilderDeserializer) self)._orderedProperties = arg3;
        ((api.com.fasterxml.jackson.databind.deser.impl.BeanAsArrayBuilderDeserializer) self)._buildMethod = arg4;
        return;
    }

    /** _deserializeFromNonArray(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;)Ljava/lang/Object; */
    public static Object _deserializeFromNonArray(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        o1 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self).getValueType(arg2);
        o2 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).currentToken();
        o0 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._beanType;
        o0 = ((api.com.fasterxml.jackson.databind.JavaType) o0).getRawClass();
        o0 = ((api.java.lang.Class) o0).getName();
        o3 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).currentToken();
        o5 = new api.java.lang.Object[] {(api.java.lang.Object) o0, (api.java.lang.Object) o3};
        o4 = "Cannot deserialize a POJO (of type %s) from non-Array representation (token: %s): type/property designed to be serialized as JSON Array";
        o0 = arg2;
        o3 = arg1;
        arg1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) o0).handleUnexpectedToken(o1, o2, o3, o4, o5);
        return arg1;
    }

    /** _deserializeNonVanilla(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;)Ljava/lang/Object; */
    public static Object _deserializeNonVanilla(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o5 = null, o6 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0, i6 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._nonStandardCreation;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self).deserializeFromObjectUsingNonDefault(arg1, arg2);
                    return arg1;
                case 2:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._valueInstantiator;
                    o0 = ((api.com.fasterxml.jackson.databind.deser.ValueInstantiator) o0).createUsingDefault(arg2);
                    o1 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._injectables;
                    if (o1 == null) { block = 4; continue; }
                case 3:
                    ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self).injectValues(arg2, o0);
                case 4:
                    i1 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._needViewProcesing;
                    if (i1 == 0) { block = 6; continue; }
                case 5:
                    o1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).getActiveView();
                    block = 7; continue;
                case 6:
                    i1 = 0;
                    o1 = null;
                case 7:
                    o2 = ((api.com.fasterxml.jackson.databind.deser.impl.BeanAsArrayBuilderDeserializer) self)._orderedProperties;
                    i3 = java.lang.reflect.Array.getLength(o2);
                    i4 = 0;
                    o4 = null;
                case 8:
                    o5 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).nextToken();
                    o6 = api.com.fasterxml.jackson.core.JsonToken.END_ARRAY;
                    if (o5 != o6) { block = 10; continue; }
                case 9:
                    return o0;
                case 10:
                    if (i4 != i3) { block = 17; continue; }
                case 11:
                    i1 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._ignoreAllUnknown;
                    if (i1 != 0) { block = 14; continue; }
                case 12:
                    o1 = api.com.fasterxml.jackson.databind.DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES;
                    i1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).isEnabled$2(o1);
                    if (i1 == 0) { block = 14; continue; }
                case 13:
                    o1 = api.java.lang.Integer.valueOf(i3);
                    o1 = new api.java.lang.Object[] {(api.java.lang.Object) o1};
                    o2 = "Unexpected JSON value(s); expected at most %d properties (in JSON Array)";
                    ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).reportWrongTokenException(self, o6, o2, o1);
                case 14:
                    arg2 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).nextToken();
                    o1 = api.com.fasterxml.jackson.core.JsonToken.END_ARRAY;
                    if (arg2 == o1) { block = 16; continue; }
                case 15:
                    ((api.com.fasterxml.jackson.core.JsonParser) arg1).skipChildren();
                    block = 14; continue;
                case 16:
                    return o0;
                case 17:
                    o5 = ((Object[]) o2)[i4];
                    i4 = i4 + 1;
                    if (o5 == null) { block = 23; continue; }
                case 18:
                    if (o1 == null) { block = 20; continue; }
                case 19:
                    i6 = ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) o5).visibleInView(o1);
                    if (i6 == 0) { block = 23; continue; }
                case 20:
                    try {
                        ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) o5).deserializeSetAndReturn(arg1, arg2, o0);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 22; continue;
                    }
                case 21:
                    block = 8; continue;
                case 22:
                    o6 = caughtError;
                    o5 = ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) o5).getName();
                    ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self).wrapAndThrow(o6, o0, o5, arg2);
                    block = 8; continue;
                case 23:
                    ((api.com.fasterxml.jackson.core.JsonParser) arg1).skipChildren();
                    block = 8; continue;
            }
        }
    }

    /** _deserializeUsingPropertyBased(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;)Ljava/lang/Object; */
    public static Object _deserializeUsingPropertyBased(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null;
        int i3 = 0, i4 = 0, i5 = 0, i6 = 0, i8 = 0, i9 = 0, i11 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._propertyBasedCreator;
                    o1 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._objectIdReader;
                    o1 = ((api.com.fasterxml.jackson.databind.deser.impl.PropertyBasedCreator) o0).startBuilding(arg1, arg2, o1);
                    o2 = ((api.com.fasterxml.jackson.databind.deser.impl.BeanAsArrayBuilderDeserializer) self)._orderedProperties;
                    i3 = java.lang.reflect.Array.getLength(o2);
                    i4 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._needViewProcesing;
                    i5 = 0;
                    o5 = null;
                    if (i4 == 0) { block = 2; continue; }
                case 1:
                    o4 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).getActiveView();
                    block = 3; continue;
                case 2:
                    o4 = o5;
                case 3:
                    i6 = 0;
                    o6 = null;
                    o7 = o5;
                case 4:
                    o8 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).nextToken();
                    o9 = api.com.fasterxml.jackson.core.JsonToken.END_ARRAY;
                    if (o8 == o9) { block = 28; continue; }
                case 5:
                    if (i6 >= i3) { block = 7; continue; }
                case 6:
                    o8 = ((Object[]) o2)[i6];
                    block = 8; continue;
                case 7:
                    o8 = o5;
                case 8:
                    if (o8 != null) { block = 10; continue; }
                case 9:
                    ((api.com.fasterxml.jackson.core.JsonParser) arg1).skipChildren();
                    block = 27; continue;
                case 10:
                    if (o4 == null) { block = 13; continue; }
                case 11:
                    i9 = ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) o8).visibleInView(o4);
                    if (i9 != 0) { block = 13; continue; }
                case 12:
                    ((api.com.fasterxml.jackson.core.JsonParser) arg1).skipChildren();
                    block = 27; continue;
                case 13:
                    if (o7 == null) { block = 17; continue; }
                case 14:
                    try {
                        o7 = ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) o8).deserializeSetAndReturn(arg1, arg2, o7);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 16; continue;
                    }
                case 15:
                    block = 27; continue;
                case 16:
                    o9 = caughtError;
                    o8 = ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) o8).getName();
                    ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self).wrapAndThrow(o9, o7, o8, arg2);
                    block = 27; continue;
                case 17:
                    o9 = ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) o8).getName();
                    o10 = ((api.com.fasterxml.jackson.databind.deser.impl.PropertyBasedCreator) o0).findCreatorProperty(o9);
                    i11 = ((api.com.fasterxml.jackson.databind.deser.impl.PropertyValueBuffer) o1).readIdProperty(o9);
                    if (i11 == 0) { block = 20; continue; }
                case 18:
                    if (o10 != null) { block = 20; continue; }
                case 19:
                    block = 27; continue;
                case 20:
                    if (o10 == null) { block = 26; continue; }
                case 21:
                    o8 = ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) o10).deserialize(arg1, arg2);
                    i8 = ((api.com.fasterxml.jackson.databind.deser.impl.PropertyValueBuffer) o1).assignParameter(o10, o8);
                    if (i8 == 0) { block = 27; continue; }
                case 22:
                    try {
                        o7 = ((api.com.fasterxml.jackson.databind.deser.impl.PropertyBasedCreator) o0).build(arg2, o1);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 25; continue;
                    }
                case 23:
                    o8 = ((api.java.lang.Object) o7).$getClass();
                    o9 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._beanType;
                    o9 = ((api.com.fasterxml.jackson.databind.JavaType) o9).getRawClass();
                    if (o8 == o9) { block = 27; continue; }
                case 24:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._beanType;
                    o0 = api.com.fasterxml.jackson.databind.util.ClassUtil.getTypeDescription(arg1);
                    o1 = ((api.java.lang.Object) o7).$getClass();
                    o1 = ((api.java.lang.Class) o1).getName();
                    o0 = new api.java.lang.Object[] {(api.java.lang.Object) o0, (api.java.lang.Object) o1};
                    o1 = "Cannot support implicit polymorphic deserialization for POJOs-as-Arrays style: nominal type %s, actual type %s";
                    o0 = api.java.lang.String.format(o1, o0);
                    arg1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).reportBadDefinition(arg1, o0);
                    return arg1;
                case 25:
                    o8 = caughtError;
                    o10 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._beanType;
                    o10 = ((api.com.fasterxml.jackson.databind.JavaType) o10).getRawClass();
                    ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self).wrapAndThrow(o8, o10, o9, arg2);
                    block = 27; continue;
                case 26:
                    o9 = ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) o8).deserialize(arg1, arg2);
                    ((api.com.fasterxml.jackson.databind.deser.impl.PropertyValueBuffer) o1).bufferProperty(o8, o9);
                case 27:
                    i6 = i6 + 1;
                    block = 4; continue;
                case 28:
                    if (o7 != null) { block = 32; continue; }
                case 29:
                    try {
                        o7 = ((api.com.fasterxml.jackson.databind.deser.impl.PropertyBasedCreator) o0).build(arg2, o1);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 31; continue;
                    }
                case 30:
                    block = 32; continue;
                case 31:
                    arg1 = caughtError;
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self).wrapInstantiationProblem(arg1, arg2);
                    return arg1;
                case 32:
                    return o7;
            }
        }
    }

    /** asArrayDeserializer()Lcom/fasterxml/jackson/databind/deser/BeanDeserializerBase; */
    public static Object asArrayDeserializer(Object self) throws Throwable {
        return self;
    }

    /** deserialize(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;)Ljava/lang/Object; */
    public static Object deserialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).isExpectedStartArrayToken();
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.impl.BeanAsArrayBuilderDeserializer) self)._deserializeFromNonArray(arg1, arg2);
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.impl.BeanAsArrayBuilderDeserializer) self).finishBuild(arg2, arg1);
                    return arg1;
                case 2:
                    i0 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._vanillaProcessing;
                    if (i0 != 0) { block = 4; continue; }
                case 3:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.impl.BeanAsArrayBuilderDeserializer) self)._deserializeNonVanilla(arg1, arg2);
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.impl.BeanAsArrayBuilderDeserializer) self).finishBuild(arg2, arg1);
                    return arg1;
                case 4:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._valueInstantiator;
                    o0 = ((api.com.fasterxml.jackson.databind.deser.ValueInstantiator) o0).createUsingDefault(arg2);
                    o1 = ((api.com.fasterxml.jackson.databind.deser.impl.BeanAsArrayBuilderDeserializer) self)._orderedProperties;
                    i2 = java.lang.reflect.Array.getLength(o1);
                    i3 = 0;
                    o3 = null;
                case 5:
                    o4 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).nextToken();
                    o5 = api.com.fasterxml.jackson.core.JsonToken.END_ARRAY;
                    if (o4 != o5) { block = 7; continue; }
                case 6:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.impl.BeanAsArrayBuilderDeserializer) self).finishBuild(arg2, o0);
                    return arg1;
                case 7:
                    if (i3 != i2) { block = 14; continue; }
                case 8:
                    i1 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._ignoreAllUnknown;
                    if (i1 != 0) { block = 11; continue; }
                case 9:
                    o1 = api.com.fasterxml.jackson.databind.DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES;
                    i1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).isEnabled$2(o1);
                    if (i1 == 0) { block = 11; continue; }
                case 10:
                    o1 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self).handledType();
                    o2 = api.java.lang.Integer.valueOf(i2);
                    o2 = new api.java.lang.Object[] {(api.java.lang.Object) o2};
                    o3 = "Unexpected JSON values; expected at most %d properties (in JSON Array)";
                    ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).reportInputMismatch(o1, o3, o2);
                case 11:
                    o1 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).nextToken();
                    o2 = api.com.fasterxml.jackson.core.JsonToken.END_ARRAY;
                    if (o1 == o2) { block = 13; continue; }
                case 12:
                    ((api.com.fasterxml.jackson.core.JsonParser) arg1).skipChildren();
                    block = 11; continue;
                case 13:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.impl.BeanAsArrayBuilderDeserializer) self).finishBuild(arg2, o0);
                    return arg1;
                case 14:
                    o4 = ((Object[]) o1)[i3];
                    if (o4 == null) { block = 18; continue; }
                case 15:
                    try {
                        o0 = ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) o4).deserializeSetAndReturn(arg1, arg2, o0);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 17; continue;
                    }
                case 16:
                    block = 19; continue;
                case 17:
                    o5 = caughtError;
                    o4 = ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) o4).getName();
                    ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self).wrapAndThrow(o5, o0, o4, arg2);
                    block = 19; continue;
                case 18:
                    ((api.com.fasterxml.jackson.core.JsonParser) arg1).skipChildren();
                case 19:
                    i3 = i3 + 1;
                    block = 5; continue;
            }
        }
    }

    /** deserialize(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object deserialize$2(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.deser.impl.BeanAsArrayBuilderDeserializer) self)._delegate;
        arg1 = ((api.com.fasterxml.jackson.databind.JsonDeserializer) o0).deserialize(arg1, arg2, arg3);
        return arg1;
    }

    /** deserializeFromObject(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;)Ljava/lang/Object; */
    public static Object deserializeFromObject(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.databind.deser.impl.BeanAsArrayBuilderDeserializer) self)._deserializeFromNonArray(arg1, arg2);
        return arg1;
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
                    try {
                        o0 = ((api.com.fasterxml.jackson.databind.deser.impl.BeanAsArrayBuilderDeserializer) self)._buildMethod;
                        o0 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedMethod) o0).getMember();
                        i1 = 0;
                        o1 = null;
                        arg1 = ((api.java.lang.reflect.Method) o0).invoke(arg2, o1);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    return arg1;
                case 2:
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
        o0 = ((api.com.fasterxml.jackson.databind.deser.impl.BeanAsArrayBuilderDeserializer) self)._delegate;
        arg1 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) o0).unwrappingDeserializer(arg1);
        return arg1;
    }

    /** withBeanProperties(Lcom/fasterxml/jackson/databind/deser/impl/BeanPropertyMap;)Lcom/fasterxml/jackson/databind/deser/BeanDeserializerBase; */
    public static Object withBeanProperties(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        o0 = api.com.fasterxml.jackson.databind.deser.impl.BeanAsArrayBuilderDeserializer.$allocate();
        o1 = ((api.com.fasterxml.jackson.databind.deser.impl.BeanAsArrayBuilderDeserializer) self)._delegate;
        arg1 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) o1).withBeanProperties(arg1);
        o1 = ((api.com.fasterxml.jackson.databind.deser.impl.BeanAsArrayBuilderDeserializer) self)._targetType;
        o2 = ((api.com.fasterxml.jackson.databind.deser.impl.BeanAsArrayBuilderDeserializer) self)._orderedProperties;
        o3 = ((api.com.fasterxml.jackson.databind.deser.impl.BeanAsArrayBuilderDeserializer) self)._buildMethod;
        ((api.com.fasterxml.jackson.databind.deser.impl.BeanAsArrayBuilderDeserializer) o0).$init(arg1, o1, o2, o3);
        return o0;
    }

    /** withByNameInclusion(Ljava/util/Set;Ljava/util/Set;)Lcom/fasterxml/jackson/databind/deser/BeanDeserializerBase; */
    public static Object withByNameInclusion(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = api.com.fasterxml.jackson.databind.deser.impl.BeanAsArrayBuilderDeserializer.$allocate();
        o1 = ((api.com.fasterxml.jackson.databind.deser.impl.BeanAsArrayBuilderDeserializer) self)._delegate;
        arg1 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) o1).withByNameInclusion(arg1, arg2);
        arg2 = ((api.com.fasterxml.jackson.databind.deser.impl.BeanAsArrayBuilderDeserializer) self)._targetType;
        o1 = ((api.com.fasterxml.jackson.databind.deser.impl.BeanAsArrayBuilderDeserializer) self)._orderedProperties;
        o2 = ((api.com.fasterxml.jackson.databind.deser.impl.BeanAsArrayBuilderDeserializer) self)._buildMethod;
        ((api.com.fasterxml.jackson.databind.deser.impl.BeanAsArrayBuilderDeserializer) o0).$init(arg1, arg2, o1, o2);
        return o0;
    }

    /** withIgnoreAllUnknown(Z)Lcom/fasterxml/jackson/databind/deser/BeanDeserializerBase; */
    public static Object withIgnoreAllUnknown(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, oA1 = null;
        o0 = api.com.fasterxml.jackson.databind.deser.impl.BeanAsArrayBuilderDeserializer.$allocate();
        o1 = ((api.com.fasterxml.jackson.databind.deser.impl.BeanAsArrayBuilderDeserializer) self)._delegate;
        oA1 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) o1).withIgnoreAllUnknown(arg1);
        o1 = ((api.com.fasterxml.jackson.databind.deser.impl.BeanAsArrayBuilderDeserializer) self)._targetType;
        o2 = ((api.com.fasterxml.jackson.databind.deser.impl.BeanAsArrayBuilderDeserializer) self)._orderedProperties;
        o3 = ((api.com.fasterxml.jackson.databind.deser.impl.BeanAsArrayBuilderDeserializer) self)._buildMethod;
        ((api.com.fasterxml.jackson.databind.deser.impl.BeanAsArrayBuilderDeserializer) o0).$init(oA1, o1, o2, o3);
        return o0;
    }

    /** withObjectIdReader(Lcom/fasterxml/jackson/databind/deser/impl/ObjectIdReader;)Lcom/fasterxml/jackson/databind/deser/BeanDeserializerBase; */
    public static Object withObjectIdReader(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        o0 = api.com.fasterxml.jackson.databind.deser.impl.BeanAsArrayBuilderDeserializer.$allocate();
        o1 = ((api.com.fasterxml.jackson.databind.deser.impl.BeanAsArrayBuilderDeserializer) self)._delegate;
        arg1 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) o1).withObjectIdReader(arg1);
        o1 = ((api.com.fasterxml.jackson.databind.deser.impl.BeanAsArrayBuilderDeserializer) self)._targetType;
        o2 = ((api.com.fasterxml.jackson.databind.deser.impl.BeanAsArrayBuilderDeserializer) self)._orderedProperties;
        o3 = ((api.com.fasterxml.jackson.databind.deser.impl.BeanAsArrayBuilderDeserializer) self)._buildMethod;
        ((api.com.fasterxml.jackson.databind.deser.impl.BeanAsArrayBuilderDeserializer) o0).$init(arg1, o1, o2, o3);
        return o0;
    }
}
