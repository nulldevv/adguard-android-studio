package lowered.com.fasterxml.jackson.databind.deser.std;

/** MapDeserializer.java (com.fasterxml.jackson.databind.deser.std.MapDeserializer) */
public final class MapDeserializer {
    public static final long serialVersionUID = 1L;
    /** Lcom/fasterxml/jackson/databind/JsonDeserializer; */
    public Object _delegateDeserializer;
    public boolean _hasDefaultCreator;
    /** Ljava/util/Set; */
    public Object _ignorableProperties;
    /** Ljava/util/Set; */
    public Object _includableProperties;
    /** Lcom/fasterxml/jackson/databind/util/IgnorePropertiesUtil$Checker; */
    public Object _inclusionChecker;
    /** Lcom/fasterxml/jackson/databind/KeyDeserializer; */
    public Object _keyDeserializer;
    /** Lcom/fasterxml/jackson/databind/deser/impl/PropertyBasedCreator; */
    public Object _propertyBasedCreator;
    public boolean _standardStringKey;
    /** Lcom/fasterxml/jackson/databind/JsonDeserializer; */
    public Object _valueDeserializer;
    /** Lcom/fasterxml/jackson/databind/deser/ValueInstantiator; */
    public Object _valueInstantiator;
    /** Lcom/fasterxml/jackson/databind/jsontype/TypeDeserializer; */
    public Object _valueTypeDeserializer;

    /** <init>(Lcom/fasterxml/jackson/databind/JavaType;Lcom/fasterxml/jackson/databind/deser/ValueInstantiator;Lcom/fasterxml/jackson/databind/KeyDeserializer;Lcom/fasterxml/jackson/databind/JsonDeserializer;Lcom/fasterxml/jackson/databind/jsontype/TypeDeserializer;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0, iA2 = 0;
        i0 = 0;
        o0 = null;
        ((api.com.fasterxml.jackson.databind.deser.std.ContainerDeserializerBase) self).$init(arg1, o0, o0);
        ((api.com.fasterxml.jackson.databind.deser.std.MapDeserializer) self)._keyDeserializer = arg3;
        ((api.com.fasterxml.jackson.databind.deser.std.MapDeserializer) self)._valueDeserializer = arg4;
        ((api.com.fasterxml.jackson.databind.deser.std.MapDeserializer) self)._valueTypeDeserializer = arg5;
        ((api.com.fasterxml.jackson.databind.deser.std.MapDeserializer) self)._valueInstantiator = arg2;
        iA2 = ((api.com.fasterxml.jackson.databind.deser.ValueInstantiator) arg2).canCreateUsingDefault();
        ((api.com.fasterxml.jackson.databind.deser.std.MapDeserializer) self)._hasDefaultCreator = iA2;
        ((api.com.fasterxml.jackson.databind.deser.std.MapDeserializer) self)._delegateDeserializer = o0;
        ((api.com.fasterxml.jackson.databind.deser.std.MapDeserializer) self)._propertyBasedCreator = o0;
        iA1 = ((api.com.fasterxml.jackson.databind.deser.std.MapDeserializer) self)._isStdKeyDeser(arg1, arg3);
        ((api.com.fasterxml.jackson.databind.deser.std.MapDeserializer) self)._standardStringKey = iA1;
        ((api.com.fasterxml.jackson.databind.deser.std.MapDeserializer) self)._inclusionChecker = o0;
        return;
    }

    /** <init>(Lcom/fasterxml/jackson/databind/deser/std/MapDeserializer;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        ((api.com.fasterxml.jackson.databind.deser.std.ContainerDeserializerBase) self).$init(arg1);
        o0 = ((api.com.fasterxml.jackson.databind.deser.std.MapDeserializer) arg1)._keyDeserializer;
        ((api.com.fasterxml.jackson.databind.deser.std.MapDeserializer) self)._keyDeserializer = o0;
        o0 = ((api.com.fasterxml.jackson.databind.deser.std.MapDeserializer) arg1)._valueDeserializer;
        ((api.com.fasterxml.jackson.databind.deser.std.MapDeserializer) self)._valueDeserializer = o0;
        o0 = ((api.com.fasterxml.jackson.databind.deser.std.MapDeserializer) arg1)._valueTypeDeserializer;
        ((api.com.fasterxml.jackson.databind.deser.std.MapDeserializer) self)._valueTypeDeserializer = o0;
        o0 = ((api.com.fasterxml.jackson.databind.deser.std.MapDeserializer) arg1)._valueInstantiator;
        ((api.com.fasterxml.jackson.databind.deser.std.MapDeserializer) self)._valueInstantiator = o0;
        o0 = ((api.com.fasterxml.jackson.databind.deser.std.MapDeserializer) arg1)._propertyBasedCreator;
        ((api.com.fasterxml.jackson.databind.deser.std.MapDeserializer) self)._propertyBasedCreator = o0;
        o0 = ((api.com.fasterxml.jackson.databind.deser.std.MapDeserializer) arg1)._delegateDeserializer;
        ((api.com.fasterxml.jackson.databind.deser.std.MapDeserializer) self)._delegateDeserializer = o0;
        i0 = ((api.com.fasterxml.jackson.databind.deser.std.MapDeserializer) arg1)._hasDefaultCreator;
        ((api.com.fasterxml.jackson.databind.deser.std.MapDeserializer) self)._hasDefaultCreator = i0;
        o0 = ((api.com.fasterxml.jackson.databind.deser.std.MapDeserializer) arg1)._ignorableProperties;
        ((api.com.fasterxml.jackson.databind.deser.std.MapDeserializer) self)._ignorableProperties = o0;
        o0 = ((api.com.fasterxml.jackson.databind.deser.std.MapDeserializer) arg1)._includableProperties;
        ((api.com.fasterxml.jackson.databind.deser.std.MapDeserializer) self)._includableProperties = o0;
        o0 = ((api.com.fasterxml.jackson.databind.deser.std.MapDeserializer) arg1)._inclusionChecker;
        ((api.com.fasterxml.jackson.databind.deser.std.MapDeserializer) self)._inclusionChecker = o0;
        iA1 = ((api.com.fasterxml.jackson.databind.deser.std.MapDeserializer) arg1)._standardStringKey;
        ((api.com.fasterxml.jackson.databind.deser.std.MapDeserializer) self)._standardStringKey = iA1;
        return;
    }

    /** <init>(Lcom/fasterxml/jackson/databind/deser/std/MapDeserializer;Lcom/fasterxml/jackson/databind/KeyDeserializer;Lcom/fasterxml/jackson/databind/JsonDeserializer;Lcom/fasterxml/jackson/databind/jsontype/TypeDeserializer;Lcom/fasterxml/jackson/databind/deser/NullValueProvider;Ljava/util/Set;)V */
    public static void initialize$3(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i7 = 0;
        i7 = 0;
        o7 = null;
        o0 = self;
        o1 = arg1;
        o2 = arg2;
        o3 = arg3;
        o4 = arg4;
        o5 = arg5;
        o6 = arg6;
        ((api.com.fasterxml.jackson.databind.deser.std.MapDeserializer) o0).$init(o1, o2, o3, o4, o5, o6, o7);
        return;
    }

    /** <init>(Lcom/fasterxml/jackson/databind/deser/std/MapDeserializer;Lcom/fasterxml/jackson/databind/KeyDeserializer;Lcom/fasterxml/jackson/databind/JsonDeserializer;Lcom/fasterxml/jackson/databind/jsontype/TypeDeserializer;Lcom/fasterxml/jackson/databind/deser/NullValueProvider;Ljava/util/Set;Ljava/util/Set;)V */
    public static void initialize$4(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6, Object arg7) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = ((api.com.fasterxml.jackson.databind.deser.std.ContainerDeserializerBase) arg1)._unwrapSingle;
        ((api.com.fasterxml.jackson.databind.deser.std.ContainerDeserializerBase) self).$init$2(arg1, arg5, o0);
        ((api.com.fasterxml.jackson.databind.deser.std.MapDeserializer) self)._keyDeserializer = arg2;
        ((api.com.fasterxml.jackson.databind.deser.std.MapDeserializer) self)._valueDeserializer = arg3;
        ((api.com.fasterxml.jackson.databind.deser.std.MapDeserializer) self)._valueTypeDeserializer = arg4;
        arg3 = ((api.com.fasterxml.jackson.databind.deser.std.MapDeserializer) arg1)._valueInstantiator;
        ((api.com.fasterxml.jackson.databind.deser.std.MapDeserializer) self)._valueInstantiator = arg3;
        arg3 = ((api.com.fasterxml.jackson.databind.deser.std.MapDeserializer) arg1)._propertyBasedCreator;
        ((api.com.fasterxml.jackson.databind.deser.std.MapDeserializer) self)._propertyBasedCreator = arg3;
        arg3 = ((api.com.fasterxml.jackson.databind.deser.std.MapDeserializer) arg1)._delegateDeserializer;
        ((api.com.fasterxml.jackson.databind.deser.std.MapDeserializer) self)._delegateDeserializer = arg3;
        iA1 = ((api.com.fasterxml.jackson.databind.deser.std.MapDeserializer) arg1)._hasDefaultCreator;
        ((api.com.fasterxml.jackson.databind.deser.std.MapDeserializer) self)._hasDefaultCreator = iA1;
        ((api.com.fasterxml.jackson.databind.deser.std.MapDeserializer) self)._ignorableProperties = arg6;
        ((api.com.fasterxml.jackson.databind.deser.std.MapDeserializer) self)._includableProperties = arg7;
        arg1 = api.com.fasterxml.jackson.databind.util.IgnorePropertiesUtil.buildCheckerIfNeeded(arg6, arg7);
        ((api.com.fasterxml.jackson.databind.deser.std.MapDeserializer) self)._inclusionChecker = arg1;
        arg1 = ((api.com.fasterxml.jackson.databind.deser.std.ContainerDeserializerBase) self)._containerType;
        iA1 = ((api.com.fasterxml.jackson.databind.deser.std.MapDeserializer) self)._isStdKeyDeser(arg1, arg2);
        ((api.com.fasterxml.jackson.databind.deser.std.MapDeserializer) self)._standardStringKey = iA1;
        return;
    }

    /** handleUnresolvedReference(Lcom/fasterxml/jackson/databind/DeserializationContext;Lcom/fasterxml/jackson/databind/deser/std/MapDeserializer$MapReferringAccumulator;Ljava/lang/Object;Lcom/fasterxml/jackson/databind/deser/UnresolvedForwardReference;)V */
    public static void handleUnresolvedReference(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 != null) { block = 2; continue; }
                case 1:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "Unresolved forward reference but no identity info: ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append$2(arg4);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    i1 = 0;
                    o1 = null;
                    o1 = new api.java.lang.Object[i1];
                    ((api.com.fasterxml.jackson.databind.DeserializationContext) arg1).reportInputMismatch$4(self, o0, o1);
                case 2:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.std.MapDeserializer$MapReferringAccumulator) arg2).handleUnresolvedReference(arg4, arg3);
                    arg2 = ((api.com.fasterxml.jackson.databind.deser.UnresolvedForwardReference) arg4).getRoid();
                    ((api.com.fasterxml.jackson.databind.deser.impl.ReadableObjectId) arg2).appendReferring(arg1);
                    return;
            }
        }
    }

    /** _deserializeUsingCreator(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;)Ljava/util/Map; */
    public static Object _deserializeUsingCreator(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null;
        int i1 = 0, i5 = 0, i6 = 0, i7 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.MapDeserializer) self)._propertyBasedCreator;
                    i1 = 0;
                    o1 = null;
                    o2 = ((api.com.fasterxml.jackson.databind.deser.impl.PropertyBasedCreator) o0).startBuilding(arg1, arg2, o1);
                    o3 = ((api.com.fasterxml.jackson.databind.deser.std.MapDeserializer) self)._valueDeserializer;
                    o4 = ((api.com.fasterxml.jackson.databind.deser.std.MapDeserializer) self)._valueTypeDeserializer;
                    i5 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).isExpectedStartObjectToken();
                    if (i5 == 0) { block = 2; continue; }
                case 1:
                    o5 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).nextFieldName();
                    block = 5; continue;
                case 2:
                    o5 = api.com.fasterxml.jackson.core.JsonToken.FIELD_NAME;
                    i5 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).hasToken(o5);
                    if (i5 == 0) { block = 4; continue; }
                case 3:
                    o5 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).currentName();
                    block = 5; continue;
                case 4:
                    o5 = o1;
                case 5:
                    if (o5 == null) { block = 27; continue; }
                case 6:
                    o6 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).nextToken();
                    o7 = ((api.com.fasterxml.jackson.databind.deser.std.MapDeserializer) self)._inclusionChecker;
                    if (o7 == null) { block = 9; continue; }
                case 7:
                    i7 = ((api.com.fasterxml.jackson.databind.util.IgnorePropertiesUtil$Checker) o7).shouldIgnore(o5);
                    if (i7 == 0) { block = 9; continue; }
                case 8:
                    ((api.com.fasterxml.jackson.core.JsonParser) arg1).skipChildren();
                    block = 25; continue;
                case 9:
                    o7 = ((api.com.fasterxml.jackson.databind.deser.impl.PropertyBasedCreator) o0).findCreatorProperty(o5);
                    if (o7 == null) { block = 15; continue; }
                case 10:
                    o6 = ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) o7).deserialize(arg1, arg2);
                    i6 = ((api.com.fasterxml.jackson.databind.deser.impl.PropertyValueBuffer) o2).assignParameter(o7, o6);
                    if (i6 == 0) { block = 25; continue; }
                case 11:
                    ((api.com.fasterxml.jackson.core.JsonParser) arg1).nextToken();
                case 12:
                    try {
                        o0 = ((api.com.fasterxml.jackson.databind.deser.impl.PropertyBasedCreator) o0).build(arg2, o2);
                        o0 = bridge.Runtime.cast(o0, api.java.util.Map.class);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 14; continue;
                    }
                case 13:
                    ((api.com.fasterxml.jackson.databind.deser.std.MapDeserializer) self)._readAndBind(arg1, arg2, o0);
                    return o0;
                case 14:
                    arg1 = caughtError;
                    arg2 = ((api.com.fasterxml.jackson.databind.deser.std.ContainerDeserializerBase) self)._containerType;
                    arg2 = ((api.com.fasterxml.jackson.databind.JavaType) arg2).getRawClass();
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.std.ContainerDeserializerBase) self).wrapAndThrow(arg1, arg2, o5);
                    arg1 = bridge.Runtime.cast(arg1, api.java.util.Map.class);
                    return arg1;
                case 15:
                    o7 = ((api.com.fasterxml.jackson.databind.deser.std.MapDeserializer) self)._keyDeserializer;
                    o7 = ((api.com.fasterxml.jackson.databind.KeyDeserializer) o7).deserializeKey(o5, arg2);
                case 16:
                    try {
                        o8 = api.com.fasterxml.jackson.core.JsonToken.VALUE_NULL;
                        if (o6 != o8) { block = 21; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 20; continue;
                    }
                case 17:
                    try {
                        i6 = ((api.com.fasterxml.jackson.databind.deser.std.ContainerDeserializerBase) self)._skipNullValues;
                        if (i6 == 0) { block = 19; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 20; continue;
                    }
                case 18:
                    try {
                        block = 25; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 20; continue;
                    }
                case 19:
                    try {
                        o6 = ((api.com.fasterxml.jackson.databind.deser.std.ContainerDeserializerBase) self)._nullProvider;
                        o5 = ((api.com.fasterxml.jackson.databind.deser.NullValueProvider) o6).getNullValue(arg2);
                        block = 24; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 20; continue;
                    }
                case 20:
                    try {
                        arg1 = caughtError;
                        block = 26; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 20; continue;
                    }
                case 21:
                    try {
                        if (o4 != null) { block = 23; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 20; continue;
                    }
                case 22:
                    try {
                        o5 = ((api.com.fasterxml.jackson.databind.JsonDeserializer) o3).deserialize(arg1, arg2);
                        block = 24; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 20; continue;
                    }
                case 23:
                    try {
                        o5 = ((api.com.fasterxml.jackson.databind.JsonDeserializer) o3).deserializeWithType(arg1, arg2, o4);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 20; continue;
                    }
                case 24:
                    ((api.com.fasterxml.jackson.databind.deser.impl.PropertyValueBuffer) o2).bufferMapProperty(o7, o5);
                case 25:
                    o5 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).nextFieldName();
                    block = 5; continue;
                case 26:
                    arg2 = ((api.com.fasterxml.jackson.databind.deser.std.ContainerDeserializerBase) self)._containerType;
                    arg2 = ((api.com.fasterxml.jackson.databind.JavaType) arg2).getRawClass();
                    ((api.com.fasterxml.jackson.databind.deser.std.ContainerDeserializerBase) self).wrapAndThrow(arg1, arg2, o5);
                    return o1;
                case 27:
                    try {
                        arg1 = ((api.com.fasterxml.jackson.databind.deser.impl.PropertyBasedCreator) o0).build(arg2, o2);
                        arg1 = bridge.Runtime.cast(arg1, api.java.util.Map.class);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 29; continue;
                    }
                case 28:
                    return arg1;
                case 29:
                    arg1 = caughtError;
                    arg2 = ((api.com.fasterxml.jackson.databind.deser.std.ContainerDeserializerBase) self)._containerType;
                    arg2 = ((api.com.fasterxml.jackson.databind.JavaType) arg2).getRawClass();
                    ((api.com.fasterxml.jackson.databind.deser.std.ContainerDeserializerBase) self).wrapAndThrow(arg1, arg2, o5);
                    return o1;
            }
        }
    }

    /** _isStdKeyDeser(Lcom/fasterxml/jackson/databind/JavaType;Lcom/fasterxml/jackson/databind/KeyDeserializer;)Z */
    public static int _isStdKeyDeser(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    if (arg2 != null) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    arg1 = ((api.com.fasterxml.jackson.databind.JavaType) arg1).getKeyType();
                    if (arg1 != null) { block = 4; continue; }
                case 3:
                    return i0;
                case 4:
                    arg1 = ((api.com.fasterxml.jackson.databind.JavaType) arg1).getRawClass();
                    o1 = api.java.lang.String.class;
                    if (arg1 == o1) { block = 6; continue; }
                case 5:
                    o1 = api.java.lang.Object.class;
                    if (arg1 != o1) { block = 8; continue; }
                case 6:
                    iA1 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self).isDefaultKeyDeserializer(arg2);
                    if (iA1 == 0) { block = 8; continue; }
                case 7:
                    block = 9; continue;
                case 8:
                    i0 = 0;
                    o0 = null;
                case 9:
                    return i0;
            }
        }
    }

    /** _readAndBind(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;Ljava/util/Map;)V */
    public static void _readAndBind(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null;
        int i3 = 0, i4 = 0, i5 = 0, i7 = 0, i8 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.MapDeserializer) self)._keyDeserializer;
                    o1 = ((api.com.fasterxml.jackson.databind.deser.std.MapDeserializer) self)._valueDeserializer;
                    o2 = ((api.com.fasterxml.jackson.databind.deser.std.MapDeserializer) self)._valueTypeDeserializer;
                    o3 = ((api.com.fasterxml.jackson.databind.JsonDeserializer) o1).getObjectIdReader();
                    i4 = 0;
                    o4 = null;
                    if (o3 == null) { block = 2; continue; }
                case 1:
                    i3 = 1;
                    block = 3; continue;
                case 2:
                    i3 = i4;
                case 3:
                    i5 = 0;
                    o5 = null;
                    if (i3 == 0) { block = 5; continue; }
                case 4:
                    o6 = api.com.fasterxml.jackson.databind.deser.std.MapDeserializer$MapReferringAccumulator.$allocate();
                    o7 = ((api.com.fasterxml.jackson.databind.deser.std.ContainerDeserializerBase) self)._containerType;
                    o7 = ((api.com.fasterxml.jackson.databind.JavaType) o7).getContentType();
                    o7 = ((api.com.fasterxml.jackson.databind.JavaType) o7).getRawClass();
                    ((api.com.fasterxml.jackson.databind.deser.std.MapDeserializer$MapReferringAccumulator) o6).$init(o7, arg3);
                    block = 6; continue;
                case 5:
                    o6 = o5;
                case 6:
                    i7 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).isExpectedStartObjectToken();
                    if (i7 == 0) { block = 8; continue; }
                case 7:
                    o4 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).nextFieldName();
                    block = 13; continue;
                case 8:
                    o7 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).currentToken();
                    o8 = api.com.fasterxml.jackson.core.JsonToken.FIELD_NAME;
                    if (o7 == o8) { block = 12; continue; }
                case 9:
                    o9 = api.com.fasterxml.jackson.core.JsonToken.END_OBJECT;
                    if (o7 != o9) { block = 11; continue; }
                case 10:
                    return;
                case 11:
                    o4 = new api.java.lang.Object[i4];
                    ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).reportWrongTokenException(self, o8, o5, o4);
                case 12:
                    o4 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).currentName();
                case 13:
                    if (o4 == null) { block = 33; continue; }
                case 14:
                    o5 = ((api.com.fasterxml.jackson.databind.KeyDeserializer) o0).deserializeKey(o4, arg2);
                    o7 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).nextToken();
                    o8 = ((api.com.fasterxml.jackson.databind.deser.std.MapDeserializer) self)._inclusionChecker;
                    if (o8 == null) { block = 17; continue; }
                case 15:
                    i8 = ((api.com.fasterxml.jackson.databind.util.IgnorePropertiesUtil$Checker) o8).shouldIgnore(o4);
                    if (i8 == 0) { block = 17; continue; }
                case 16:
                    ((api.com.fasterxml.jackson.core.JsonParser) arg1).skipChildren();
                    block = 32; continue;
                case 17:
                    try {
                        o8 = api.com.fasterxml.jackson.core.JsonToken.VALUE_NULL;
                        if (o7 != o8) { block = 23; continue; }
                    } catch (caught.api.com.fasterxml.jackson.databind.deser.UnresolvedForwardReference error) {
                        caughtError = error;
                        block = 22; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 21; continue;
                    }
                case 18:
                    try {
                        i7 = ((api.com.fasterxml.jackson.databind.deser.std.ContainerDeserializerBase) self)._skipNullValues;
                        if (i7 == 0) { block = 20; continue; }
                    } catch (caught.api.com.fasterxml.jackson.databind.deser.UnresolvedForwardReference error) {
                        caughtError = error;
                        block = 22; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 21; continue;
                    }
                case 19:
                    try {
                        block = 32; continue;
                    } catch (caught.api.com.fasterxml.jackson.databind.deser.UnresolvedForwardReference error) {
                        caughtError = error;
                        block = 22; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 21; continue;
                    }
                case 20:
                    try {
                        o7 = ((api.com.fasterxml.jackson.databind.deser.std.ContainerDeserializerBase) self)._nullProvider;
                        o7 = ((api.com.fasterxml.jackson.databind.deser.NullValueProvider) o7).getNullValue(arg2);
                        block = 26; continue;
                    } catch (caught.api.com.fasterxml.jackson.databind.deser.UnresolvedForwardReference error) {
                        caughtError = error;
                        block = 22; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 21; continue;
                    }
                case 21:
                    try {
                        o5 = caughtError;
                        block = 30; continue;
                    } catch (caught.api.com.fasterxml.jackson.databind.deser.UnresolvedForwardReference error) {
                        caughtError = error;
                        block = 22; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 21; continue;
                    }
                case 22:
                    try {
                        o4 = caughtError;
                        block = 31; continue;
                    } catch (caught.api.com.fasterxml.jackson.databind.deser.UnresolvedForwardReference error) {
                        caughtError = error;
                        block = 22; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 21; continue;
                    }
                case 23:
                    try {
                        if (o2 != null) { block = 25; continue; }
                    } catch (caught.api.com.fasterxml.jackson.databind.deser.UnresolvedForwardReference error) {
                        caughtError = error;
                        block = 22; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 21; continue;
                    }
                case 24:
                    try {
                        o7 = ((api.com.fasterxml.jackson.databind.JsonDeserializer) o1).deserialize(arg1, arg2);
                        block = 26; continue;
                    } catch (caught.api.com.fasterxml.jackson.databind.deser.UnresolvedForwardReference error) {
                        caughtError = error;
                        block = 22; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 21; continue;
                    }
                case 25:
                    try {
                        o7 = ((api.com.fasterxml.jackson.databind.JsonDeserializer) o1).deserializeWithType(arg1, arg2, o2);
                    } catch (caught.api.com.fasterxml.jackson.databind.deser.UnresolvedForwardReference error) {
                        caughtError = error;
                        block = 22; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 21; continue;
                    }
                case 26:
                    try {
                        if (i3 == 0) { block = 28; continue; }
                    } catch (caught.api.com.fasterxml.jackson.databind.deser.UnresolvedForwardReference error) {
                        caughtError = error;
                        block = 22; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 21; continue;
                    }
                case 27:
                    try {
                        ((api.com.fasterxml.jackson.databind.deser.std.MapDeserializer$MapReferringAccumulator) o6).put(o5, o7);
                        block = 32; continue;
                    } catch (caught.api.com.fasterxml.jackson.databind.deser.UnresolvedForwardReference error) {
                        caughtError = error;
                        block = 22; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 21; continue;
                    }
                case 28:
                    try {
                        ((api.java.util.Map) arg3).put(o5, o7);
                    } catch (caught.api.com.fasterxml.jackson.databind.deser.UnresolvedForwardReference error) {
                        caughtError = error;
                        block = 22; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 21; continue;
                    }
                case 29:
                    block = 32; continue;
                case 30:
                    ((api.com.fasterxml.jackson.databind.deser.std.ContainerDeserializerBase) self).wrapAndThrow(o5, arg3, o4);
                    block = 32; continue;
                case 31:
                    ((api.com.fasterxml.jackson.databind.deser.std.MapDeserializer) self).handleUnresolvedReference(arg2, o6, o5, o4);
                case 32:
                    o4 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).nextFieldName();
                    block = 13; continue;
                case 33:
                    return;
            }
        }
    }

    /** _readAndBindStringKeyMap(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;Ljava/util/Map;)V */
    public static void _readAndBindStringKeyMap(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i2 = 0, i3 = 0, i4 = 0, i6 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.MapDeserializer) self)._valueDeserializer;
                    o1 = ((api.com.fasterxml.jackson.databind.deser.std.MapDeserializer) self)._valueTypeDeserializer;
                    o2 = ((api.com.fasterxml.jackson.databind.JsonDeserializer) o0).getObjectIdReader();
                    i3 = 0;
                    o3 = null;
                    if (o2 == null) { block = 2; continue; }
                case 1:
                    i2 = 1;
                    block = 3; continue;
                case 2:
                    i2 = i3;
                case 3:
                    i4 = 0;
                    o4 = null;
                    if (i2 == 0) { block = 5; continue; }
                case 4:
                    o5 = api.com.fasterxml.jackson.databind.deser.std.MapDeserializer$MapReferringAccumulator.$allocate();
                    o6 = ((api.com.fasterxml.jackson.databind.deser.std.ContainerDeserializerBase) self)._containerType;
                    o6 = ((api.com.fasterxml.jackson.databind.JavaType) o6).getContentType();
                    o6 = ((api.com.fasterxml.jackson.databind.JavaType) o6).getRawClass();
                    ((api.com.fasterxml.jackson.databind.deser.std.MapDeserializer$MapReferringAccumulator) o5).$init(o6, arg3);
                    block = 6; continue;
                case 5:
                    o5 = o4;
                case 6:
                    i6 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).isExpectedStartObjectToken();
                    if (i6 == 0) { block = 8; continue; }
                case 7:
                    o3 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).nextFieldName();
                    block = 13; continue;
                case 8:
                    o6 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).currentToken();
                    o7 = api.com.fasterxml.jackson.core.JsonToken.END_OBJECT;
                    if (o6 != o7) { block = 10; continue; }
                case 9:
                    return;
                case 10:
                    o7 = api.com.fasterxml.jackson.core.JsonToken.FIELD_NAME;
                    if (o6 == o7) { block = 12; continue; }
                case 11:
                    o3 = new api.java.lang.Object[i3];
                    ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).reportWrongTokenException(self, o7, o4, o3);
                case 12:
                    o3 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).currentName();
                case 13:
                    if (o3 == null) { block = 33; continue; }
                case 14:
                    o4 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).nextToken();
                    o6 = ((api.com.fasterxml.jackson.databind.deser.std.MapDeserializer) self)._inclusionChecker;
                    if (o6 == null) { block = 17; continue; }
                case 15:
                    i6 = ((api.com.fasterxml.jackson.databind.util.IgnorePropertiesUtil$Checker) o6).shouldIgnore(o3);
                    if (i6 == 0) { block = 17; continue; }
                case 16:
                    ((api.com.fasterxml.jackson.core.JsonParser) arg1).skipChildren();
                    block = 32; continue;
                case 17:
                    try {
                        o6 = api.com.fasterxml.jackson.core.JsonToken.VALUE_NULL;
                        if (o4 != o6) { block = 23; continue; }
                    } catch (caught.api.com.fasterxml.jackson.databind.deser.UnresolvedForwardReference error) {
                        caughtError = error;
                        block = 22; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 21; continue;
                    }
                case 18:
                    try {
                        i4 = ((api.com.fasterxml.jackson.databind.deser.std.ContainerDeserializerBase) self)._skipNullValues;
                        if (i4 == 0) { block = 20; continue; }
                    } catch (caught.api.com.fasterxml.jackson.databind.deser.UnresolvedForwardReference error) {
                        caughtError = error;
                        block = 22; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 21; continue;
                    }
                case 19:
                    try {
                        block = 32; continue;
                    } catch (caught.api.com.fasterxml.jackson.databind.deser.UnresolvedForwardReference error) {
                        caughtError = error;
                        block = 22; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 21; continue;
                    }
                case 20:
                    try {
                        o4 = ((api.com.fasterxml.jackson.databind.deser.std.ContainerDeserializerBase) self)._nullProvider;
                        o4 = ((api.com.fasterxml.jackson.databind.deser.NullValueProvider) o4).getNullValue(arg2);
                        block = 26; continue;
                    } catch (caught.api.com.fasterxml.jackson.databind.deser.UnresolvedForwardReference error) {
                        caughtError = error;
                        block = 22; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 21; continue;
                    }
                case 21:
                    try {
                        o4 = caughtError;
                        block = 30; continue;
                    } catch (caught.api.com.fasterxml.jackson.databind.deser.UnresolvedForwardReference error) {
                        caughtError = error;
                        block = 22; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 21; continue;
                    }
                case 22:
                    try {
                        o4 = caughtError;
                        block = 31; continue;
                    } catch (caught.api.com.fasterxml.jackson.databind.deser.UnresolvedForwardReference error) {
                        caughtError = error;
                        block = 22; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 21; continue;
                    }
                case 23:
                    try {
                        if (o1 != null) { block = 25; continue; }
                    } catch (caught.api.com.fasterxml.jackson.databind.deser.UnresolvedForwardReference error) {
                        caughtError = error;
                        block = 22; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 21; continue;
                    }
                case 24:
                    try {
                        o4 = ((api.com.fasterxml.jackson.databind.JsonDeserializer) o0).deserialize(arg1, arg2);
                        block = 26; continue;
                    } catch (caught.api.com.fasterxml.jackson.databind.deser.UnresolvedForwardReference error) {
                        caughtError = error;
                        block = 22; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 21; continue;
                    }
                case 25:
                    try {
                        o4 = ((api.com.fasterxml.jackson.databind.JsonDeserializer) o0).deserializeWithType(arg1, arg2, o1);
                    } catch (caught.api.com.fasterxml.jackson.databind.deser.UnresolvedForwardReference error) {
                        caughtError = error;
                        block = 22; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 21; continue;
                    }
                case 26:
                    try {
                        if (i2 == 0) { block = 28; continue; }
                    } catch (caught.api.com.fasterxml.jackson.databind.deser.UnresolvedForwardReference error) {
                        caughtError = error;
                        block = 22; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 21; continue;
                    }
                case 27:
                    try {
                        ((api.com.fasterxml.jackson.databind.deser.std.MapDeserializer$MapReferringAccumulator) o5).put(o3, o4);
                        block = 32; continue;
                    } catch (caught.api.com.fasterxml.jackson.databind.deser.UnresolvedForwardReference error) {
                        caughtError = error;
                        block = 22; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 21; continue;
                    }
                case 28:
                    try {
                        ((api.java.util.Map) arg3).put(o3, o4);
                    } catch (caught.api.com.fasterxml.jackson.databind.deser.UnresolvedForwardReference error) {
                        caughtError = error;
                        block = 22; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 21; continue;
                    }
                case 29:
                    block = 32; continue;
                case 30:
                    ((api.com.fasterxml.jackson.databind.deser.std.ContainerDeserializerBase) self).wrapAndThrow(o4, arg3, o3);
                    block = 32; continue;
                case 31:
                    ((api.com.fasterxml.jackson.databind.deser.std.MapDeserializer) self).handleUnresolvedReference(arg2, o5, o3, o4);
                case 32:
                    o3 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).nextFieldName();
                    block = 13; continue;
                case 33:
                    return;
            }
        }
    }

    /** _readAndUpdate(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;Ljava/util/Map;)V */
    public static void _readAndUpdate(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i3 = 0, i5 = 0, i6 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.MapDeserializer) self)._keyDeserializer;
                    o1 = ((api.com.fasterxml.jackson.databind.deser.std.MapDeserializer) self)._valueDeserializer;
                    o2 = ((api.com.fasterxml.jackson.databind.deser.std.MapDeserializer) self)._valueTypeDeserializer;
                    i3 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).isExpectedStartObjectToken();
                    if (i3 == 0) { block = 2; continue; }
                case 1:
                    o3 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).nextFieldName();
                    block = 7; continue;
                case 2:
                    o3 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).currentToken();
                    o4 = api.com.fasterxml.jackson.core.JsonToken.END_OBJECT;
                    if (o3 != o4) { block = 4; continue; }
                case 3:
                    return;
                case 4:
                    o4 = api.com.fasterxml.jackson.core.JsonToken.FIELD_NAME;
                    if (o3 == o4) { block = 6; continue; }
                case 5:
                    i3 = 0;
                    o3 = null;
                    o3 = new api.java.lang.Object[i3];
                    i5 = 0;
                    o5 = null;
                    ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).reportWrongTokenException(self, o4, o5, o3);
                case 6:
                    o3 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).currentName();
                case 7:
                    if (o3 == null) { block = 28; continue; }
                case 8:
                    o4 = ((api.com.fasterxml.jackson.databind.KeyDeserializer) o0).deserializeKey(o3, arg2);
                    o5 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).nextToken();
                    o6 = ((api.com.fasterxml.jackson.databind.deser.std.MapDeserializer) self)._inclusionChecker;
                    if (o6 == null) { block = 11; continue; }
                case 9:
                    i6 = ((api.com.fasterxml.jackson.databind.util.IgnorePropertiesUtil$Checker) o6).shouldIgnore(o3);
                    if (i6 == 0) { block = 11; continue; }
                case 10:
                    ((api.com.fasterxml.jackson.core.JsonParser) arg1).skipChildren();
                    block = 27; continue;
                case 11:
                    try {
                        o6 = api.com.fasterxml.jackson.core.JsonToken.VALUE_NULL;
                        if (o5 != o6) { block = 16; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 15; continue;
                    }
                case 12:
                    try {
                        i5 = ((api.com.fasterxml.jackson.databind.deser.std.ContainerDeserializerBase) self)._skipNullValues;
                        if (i5 == 0) { block = 14; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 15; continue;
                    }
                case 13:
                    try {
                        block = 27; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 15; continue;
                    }
                case 14:
                    try {
                        o5 = ((api.com.fasterxml.jackson.databind.deser.std.ContainerDeserializerBase) self)._nullProvider;
                        o5 = ((api.com.fasterxml.jackson.databind.deser.NullValueProvider) o5).getNullValue(arg2);
                        ((api.java.util.Map) arg3).put(o4, o5);
                        block = 27; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 15; continue;
                    }
                case 15:
                    try {
                        o4 = caughtError;
                        block = 26; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 15; continue;
                    }
                case 16:
                    try {
                        o5 = ((api.java.util.Map) arg3).get(o4);
                        if (o5 == null) { block = 20; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 15; continue;
                    }
                case 17:
                    try {
                        if (o2 != null) { block = 19; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 15; continue;
                    }
                case 18:
                    try {
                        o6 = ((api.com.fasterxml.jackson.databind.JsonDeserializer) o1).deserialize(arg1, arg2, o5);
                        block = 23; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 15; continue;
                    }
                case 19:
                    try {
                        o6 = ((api.com.fasterxml.jackson.databind.JsonDeserializer) o1).deserializeWithType(arg1, arg2, o2, o5);
                        block = 23; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 15; continue;
                    }
                case 20:
                    try {
                        if (o2 != null) { block = 22; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 15; continue;
                    }
                case 21:
                    try {
                        o6 = ((api.com.fasterxml.jackson.databind.JsonDeserializer) o1).deserialize(arg1, arg2);
                        block = 23; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 15; continue;
                    }
                case 22:
                    try {
                        o6 = ((api.com.fasterxml.jackson.databind.JsonDeserializer) o1).deserializeWithType(arg1, arg2, o2);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 15; continue;
                    }
                case 23:
                    try {
                        if (o6 == o5) { block = 27; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 15; continue;
                    }
                case 24:
                    try {
                        ((api.java.util.Map) arg3).put(o4, o6);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 15; continue;
                    }
                case 25:
                    block = 27; continue;
                case 26:
                    ((api.com.fasterxml.jackson.databind.deser.std.ContainerDeserializerBase) self).wrapAndThrow(o4, arg3, o3);
                case 27:
                    o3 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).nextFieldName();
                    block = 7; continue;
                case 28:
                    return;
            }
        }
    }

    /** _readAndUpdateStringKeyMap(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;Ljava/util/Map;)V */
    public static void _readAndUpdateStringKeyMap(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i2 = 0, i3 = 0, i4 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.MapDeserializer) self)._valueDeserializer;
                    o1 = ((api.com.fasterxml.jackson.databind.deser.std.MapDeserializer) self)._valueTypeDeserializer;
                    i2 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).isExpectedStartObjectToken();
                    if (i2 == 0) { block = 2; continue; }
                case 1:
                    o2 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).nextFieldName();
                    block = 7; continue;
                case 2:
                    o2 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).currentToken();
                    o3 = api.com.fasterxml.jackson.core.JsonToken.END_OBJECT;
                    if (o2 != o3) { block = 4; continue; }
                case 3:
                    return;
                case 4:
                    o3 = api.com.fasterxml.jackson.core.JsonToken.FIELD_NAME;
                    if (o2 == o3) { block = 6; continue; }
                case 5:
                    i2 = 0;
                    o2 = null;
                    o2 = new api.java.lang.Object[i2];
                    i4 = 0;
                    o4 = null;
                    ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).reportWrongTokenException(self, o3, o4, o2);
                case 6:
                    o2 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).currentName();
                case 7:
                    if (o2 == null) { block = 28; continue; }
                case 8:
                    o3 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).nextToken();
                    o4 = ((api.com.fasterxml.jackson.databind.deser.std.MapDeserializer) self)._inclusionChecker;
                    if (o4 == null) { block = 11; continue; }
                case 9:
                    i4 = ((api.com.fasterxml.jackson.databind.util.IgnorePropertiesUtil$Checker) o4).shouldIgnore(o2);
                    if (i4 == 0) { block = 11; continue; }
                case 10:
                    ((api.com.fasterxml.jackson.core.JsonParser) arg1).skipChildren();
                    block = 27; continue;
                case 11:
                    try {
                        o4 = api.com.fasterxml.jackson.core.JsonToken.VALUE_NULL;
                        if (o3 != o4) { block = 16; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 15; continue;
                    }
                case 12:
                    try {
                        i3 = ((api.com.fasterxml.jackson.databind.deser.std.ContainerDeserializerBase) self)._skipNullValues;
                        if (i3 == 0) { block = 14; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 15; continue;
                    }
                case 13:
                    try {
                        block = 27; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 15; continue;
                    }
                case 14:
                    try {
                        o3 = ((api.com.fasterxml.jackson.databind.deser.std.ContainerDeserializerBase) self)._nullProvider;
                        o3 = ((api.com.fasterxml.jackson.databind.deser.NullValueProvider) o3).getNullValue(arg2);
                        ((api.java.util.Map) arg3).put(o2, o3);
                        block = 27; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 15; continue;
                    }
                case 15:
                    try {
                        o3 = caughtError;
                        block = 26; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 15; continue;
                    }
                case 16:
                    try {
                        o3 = ((api.java.util.Map) arg3).get(o2);
                        if (o3 == null) { block = 20; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 15; continue;
                    }
                case 17:
                    try {
                        if (o1 != null) { block = 19; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 15; continue;
                    }
                case 18:
                    try {
                        o4 = ((api.com.fasterxml.jackson.databind.JsonDeserializer) o0).deserialize(arg1, arg2, o3);
                        block = 23; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 15; continue;
                    }
                case 19:
                    try {
                        o4 = ((api.com.fasterxml.jackson.databind.JsonDeserializer) o0).deserializeWithType(arg1, arg2, o1, o3);
                        block = 23; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 15; continue;
                    }
                case 20:
                    try {
                        if (o1 != null) { block = 22; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 15; continue;
                    }
                case 21:
                    try {
                        o4 = ((api.com.fasterxml.jackson.databind.JsonDeserializer) o0).deserialize(arg1, arg2);
                        block = 23; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 15; continue;
                    }
                case 22:
                    try {
                        o4 = ((api.com.fasterxml.jackson.databind.JsonDeserializer) o0).deserializeWithType(arg1, arg2, o1);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 15; continue;
                    }
                case 23:
                    try {
                        if (o4 == o3) { block = 27; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 15; continue;
                    }
                case 24:
                    try {
                        ((api.java.util.Map) arg3).put(o2, o4);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 15; continue;
                    }
                case 25:
                    block = 27; continue;
                case 26:
                    ((api.com.fasterxml.jackson.databind.deser.std.ContainerDeserializerBase) self).wrapAndThrow(o3, arg3, o2);
                case 27:
                    o2 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).nextFieldName();
                    block = 7; continue;
                case 28:
                    return;
            }
        }
    }

    /** createContextual(Lcom/fasterxml/jackson/databind/DeserializationContext;Lcom/fasterxml/jackson/databind/BeanProperty;)Lcom/fasterxml/jackson/databind/JsonDeserializer; */
    public static Object createContextual(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null;
        int i1 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.MapDeserializer) self)._keyDeserializer;
                    if (o0 != null) { block = 3; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.ContainerDeserializerBase) self)._containerType;
                    o0 = ((api.com.fasterxml.jackson.databind.JavaType) o0).getKeyType();
                    o0 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg1).findKeyDeserializer(o0, arg2);
                case 2:
                    o2 = o0;
                    block = 5; continue;
                case 3:
                    i1 = (o0 instanceof api.com.fasterxml.jackson.databind.deser.ContextualKeyDeserializer ? 1 : 0);
                    if (i1 == 0) { block = 2; continue; }
                case 4:
                    o0 = bridge.Runtime.cast(o0, api.com.fasterxml.jackson.databind.deser.ContextualKeyDeserializer.class);
                    o0 = ((api.com.fasterxml.jackson.databind.deser.ContextualKeyDeserializer) o0).createContextual(arg1, arg2);
                    block = 2; continue;
                case 5:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.MapDeserializer) self)._valueDeserializer;
                    if (arg2 == null) { block = 7; continue; }
                case 6:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self).findConvertingContentDeserializer(arg1, arg2, o0);
                case 7:
                    o1 = ((api.com.fasterxml.jackson.databind.deser.std.ContainerDeserializerBase) self)._containerType;
                    o1 = ((api.com.fasterxml.jackson.databind.JavaType) o1).getContentType();
                    if (o0 != null) { block = 10; continue; }
                case 8:
                    o0 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg1).findContextualValueDeserializer(o1, arg2);
                case 9:
                    o4 = o0;
                    block = 11; continue;
                case 10:
                    o0 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg1).handleSecondaryContextualization(o0, arg2, o1);
                    block = 9; continue;
                case 11:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.MapDeserializer) self)._valueTypeDeserializer;
                    if (o0 == null) { block = 13; continue; }
                case 12:
                    o0 = ((api.com.fasterxml.jackson.databind.jsontype.TypeDeserializer) o0).forProperty(arg2);
                case 13:
                    o3 = o0;
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.MapDeserializer) self)._ignorableProperties;
                    o1 = ((api.com.fasterxml.jackson.databind.deser.std.MapDeserializer) self)._includableProperties;
                    o5 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg1).getAnnotationIntrospector();
                    i6 = api.com.fasterxml.jackson.databind.deser.std.StdDeserializer._neitherNull(o5, arg2);
                    if (i6 == 0) { block = 32; continue; }
                case 14:
                    o6 = ((api.com.fasterxml.jackson.databind.BeanProperty) arg2).getMember();
                    if (o6 == null) { block = 32; continue; }
                case 15:
                    o7 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg1).getConfig();
                    o8 = ((api.com.fasterxml.jackson.databind.AnnotationIntrospector) o5).findPropertyIgnoralByName(o7, o6);
                    if (o8 == null) { block = 23; continue; }
                case 16:
                    o8 = ((api.com.fasterxml.jackson.annotation.JsonIgnoreProperties$Value) o8).findIgnoredForDeserialization();
                    i9 = ((api.java.util.Set) o8).isEmpty();
                    if (i9 != 0) { block = 23; continue; }
                case 17:
                    if (o0 != null) { block = 19; continue; }
                case 18:
                    o0 = api.java.util.HashSet.$allocate();
                    ((api.java.util.HashSet) o0).$init();
                    block = 20; continue;
                case 19:
                    o9 = api.java.util.HashSet.$allocate();
                    ((api.java.util.HashSet) o9).$init(o0);
                    o0 = o9;
                case 20:
                    o8 = ((api.java.util.Set) o8).iterator();
                case 21:
                    i9 = ((api.java.util.Iterator) o8).hasNext();
                    if (i9 == 0) { block = 23; continue; }
                case 22:
                    o9 = ((api.java.util.Iterator) o8).next();
                    o9 = bridge.Runtime.cast(o9, api.java.lang.String.class);
                    ((api.java.util.Set) o0).add(o9);
                    block = 21; continue;
                case 23:
                    o5 = ((api.com.fasterxml.jackson.databind.AnnotationIntrospector) o5).findPropertyInclusionByName(o7, o6);
                    if (o5 == null) { block = 32; continue; }
                case 24:
                    o5 = ((api.com.fasterxml.jackson.annotation.JsonIncludeProperties$Value) o5).getIncluded();
                    if (o5 == null) { block = 32; continue; }
                case 25:
                    o6 = api.java.util.HashSet.$allocate();
                    ((api.java.util.HashSet) o6).$init();
                    if (o1 != null) { block = 27; continue; }
                case 26:
                    o6 = api.java.util.HashSet.$allocate();
                    ((api.java.util.HashSet) o6).$init(o5);
                    block = 31; continue;
                case 27:
                    o5 = ((api.java.util.Set) o5).iterator();
                case 28:
                    i7 = ((api.java.util.Iterator) o5).hasNext();
                    if (i7 == 0) { block = 31; continue; }
                case 29:
                    o7 = ((api.java.util.Iterator) o5).next();
                    o7 = bridge.Runtime.cast(o7, api.java.lang.String.class);
                    i8 = ((api.java.util.Set) o1).contains(o7);
                    if (i8 == 0) { block = 28; continue; }
                case 30:
                    ((api.java.util.Set) o6).add(o7);
                    block = 28; continue;
                case 31:
                    o7 = o6;
                    o6 = o0;
                    block = 33; continue;
                case 32:
                    o6 = o0;
                    o7 = o1;
                case 33:
                    o5 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self).findContentNullProvider(arg1, arg2, o4);
                    o1 = self;
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.std.MapDeserializer) o1).withResolved(o2, o3, o4, o5, o6, o7);
                    return arg1;
            }
        }
    }

    /** deserialize(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;)Ljava/lang/Object; */
    public static Object deserialize(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.databind.deser.std.MapDeserializer) self).deserialize(arg1, arg2);
        return arg1;
    }

    /** deserialize(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object deserialize$2(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        arg3 = bridge.Runtime.cast(arg3, api.java.util.Map.class);
        arg1 = ((api.com.fasterxml.jackson.databind.deser.std.MapDeserializer) self).deserialize(arg1, arg2, arg3);
        return arg1;
    }

    /** deserialize(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;)Ljava/util/Map; */
    public static Object deserialize$3(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.MapDeserializer) self)._propertyBasedCreator;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.std.MapDeserializer) self)._deserializeUsingCreator(arg1, arg2);
                    return arg1;
                case 2:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.MapDeserializer) self)._delegateDeserializer;
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    o1 = ((api.com.fasterxml.jackson.databind.deser.std.MapDeserializer) self)._valueInstantiator;
                    arg1 = ((api.com.fasterxml.jackson.databind.JsonDeserializer) o0).deserialize(arg1, arg2);
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.ValueInstantiator) o1).createUsingDelegate(arg2, arg1);
                    arg1 = bridge.Runtime.cast(arg1, api.java.util.Map.class);
                    return arg1;
                case 4:
                    i0 = ((api.com.fasterxml.jackson.databind.deser.std.MapDeserializer) self)._hasDefaultCreator;
                    if (i0 != 0) { block = 6; continue; }
                case 5:
                    o2 = ((api.com.fasterxml.jackson.databind.deser.std.MapDeserializer) self).getMapClass();
                    o3 = ((api.com.fasterxml.jackson.databind.deser.std.MapDeserializer) self).getValueInstantiator();
                    i0 = 0;
                    o0 = null;
                    o6 = new api.java.lang.Object[i0];
                    o5 = "no default constructor found";
                    o1 = arg2;
                    o4 = arg1;
                    arg1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) o1).handleMissingInstantiator(o2, o3, o4, o5, o6);
                    arg1 = bridge.Runtime.cast(arg1, api.java.util.Map.class);
                    return arg1;
                case 6:
                    i0 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).currentTokenId();
                    i1 = 1;
                    if (i0 == i1) { block = 14; continue; }
                case 7:
                    i1 = 2;
                    if (i0 == i1) { block = 14; continue; }
                case 8:
                    i1 = 3;
                    if (i0 == i1) { block = 13; continue; }
                case 9:
                    i1 = 5;
                    if (i0 == i1) { block = 14; continue; }
                case 10:
                    i1 = 6;
                    if (i0 == i1) { block = 12; continue; }
                case 11:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self).getValueType(arg2);
                    arg1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).handleUnexpectedToken(o0, arg1);
                    arg1 = bridge.Runtime.cast(arg1, api.java.util.Map.class);
                    return arg1;
                case 12:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self)._deserializeFromString(arg1, arg2);
                    arg1 = bridge.Runtime.cast(arg1, api.java.util.Map.class);
                    return arg1;
                case 13:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self)._deserializeFromArray(arg1, arg2);
                    arg1 = bridge.Runtime.cast(arg1, api.java.util.Map.class);
                    return arg1;
                case 14:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.MapDeserializer) self)._valueInstantiator;
                    o0 = ((api.com.fasterxml.jackson.databind.deser.ValueInstantiator) o0).createUsingDefault(arg2);
                    o0 = bridge.Runtime.cast(o0, api.java.util.Map.class);
                    i1 = ((api.com.fasterxml.jackson.databind.deser.std.MapDeserializer) self)._standardStringKey;
                    if (i1 == 0) { block = 16; continue; }
                case 15:
                    ((api.com.fasterxml.jackson.databind.deser.std.MapDeserializer) self)._readAndBindStringKeyMap(arg1, arg2, o0);
                    return o0;
                case 16:
                    ((api.com.fasterxml.jackson.databind.deser.std.MapDeserializer) self)._readAndBind(arg1, arg2, o0);
                    return o0;
            }
        }
    }

    /** deserialize(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;Ljava/util/Map;)Ljava/util/Map; */
    public static Object deserialize$4(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.com.fasterxml.jackson.core.JsonParser) arg1).setCurrentValue(arg3);
                    o0 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).currentToken();
                    o1 = api.com.fasterxml.jackson.core.JsonToken.START_OBJECT;
                    if (o0 == o1) { block = 3; continue; }
                case 1:
                    o1 = api.com.fasterxml.jackson.core.JsonToken.FIELD_NAME;
                    if (o0 == o1) { block = 3; continue; }
                case 2:
                    arg3 = ((api.com.fasterxml.jackson.databind.deser.std.MapDeserializer) self).getMapClass();
                    arg1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).handleUnexpectedToken$2(arg3, arg1);
                    arg1 = bridge.Runtime.cast(arg1, api.java.util.Map.class);
                    return arg1;
                case 3:
                    i0 = ((api.com.fasterxml.jackson.databind.deser.std.MapDeserializer) self)._standardStringKey;
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    ((api.com.fasterxml.jackson.databind.deser.std.MapDeserializer) self)._readAndUpdateStringKeyMap(arg1, arg2, arg3);
                    return arg3;
                case 5:
                    ((api.com.fasterxml.jackson.databind.deser.std.MapDeserializer) self)._readAndUpdate(arg1, arg2, arg3);
                    return arg3;
            }
        }
    }

    /** deserializeWithType(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;Lcom/fasterxml/jackson/databind/jsontype/TypeDeserializer;)Ljava/lang/Object; */
    public static Object deserializeWithType(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.databind.jsontype.TypeDeserializer) arg3).deserializeTypedFromObject(arg1, arg2);
        return arg1;
    }

    /** getContentDeserializer()Lcom/fasterxml/jackson/databind/JsonDeserializer; */
    public static Object getContentDeserializer(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.deser.std.MapDeserializer) self)._valueDeserializer;
        return o0;
    }

    /** getMapClass()Ljava/lang/Class; */
    public static Object getMapClass(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.deser.std.ContainerDeserializerBase) self)._containerType;
        o0 = ((api.com.fasterxml.jackson.databind.JavaType) o0).getRawClass();
        return o0;
    }

    /** getValueInstantiator()Lcom/fasterxml/jackson/databind/deser/ValueInstantiator; */
    public static Object getValueInstantiator(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.deser.std.MapDeserializer) self)._valueInstantiator;
        return o0;
    }

    /** getValueType()Lcom/fasterxml/jackson/databind/JavaType; */
    public static Object getValueType(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.deser.std.ContainerDeserializerBase) self)._containerType;
        return o0;
    }

    /** isCachable()Z */
    public static int isCachable(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.MapDeserializer) self)._valueDeserializer;
                    if (o0 != null) { block = 6; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.MapDeserializer) self)._keyDeserializer;
                    if (o0 != null) { block = 6; continue; }
                case 2:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.MapDeserializer) self)._valueTypeDeserializer;
                    if (o0 != null) { block = 6; continue; }
                case 3:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.MapDeserializer) self)._ignorableProperties;
                    if (o0 != null) { block = 6; continue; }
                case 4:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.MapDeserializer) self)._includableProperties;
                    if (o0 != null) { block = 6; continue; }
                case 5:
                    i0 = 1;
                    block = 7; continue;
                case 6:
                    i0 = 0;
                    o0 = null;
                case 7:
                    return i0;
            }
        }
    }

    /** logicalType()Lcom/fasterxml/jackson/databind/type/LogicalType; */
    public static Object logicalType(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.databind.type.LogicalType.Map;
        return o0;
    }

    /** resolve(Lcom/fasterxml/jackson/databind/DeserializationContext;)V */
    public static void resolve(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.MapDeserializer) self)._valueInstantiator;
                    i0 = ((api.com.fasterxml.jackson.databind.deser.ValueInstantiator) o0).canCreateUsingDelegate();
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 4; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.MapDeserializer) self)._valueInstantiator;
                    o2 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg1).getConfig();
                    o0 = ((api.com.fasterxml.jackson.databind.deser.ValueInstantiator) o0).getDelegateType(o2);
                    if (o0 != null) { block = 3; continue; }
                case 2:
                    o2 = ((api.com.fasterxml.jackson.databind.deser.std.ContainerDeserializerBase) self)._containerType;
                    o3 = ((api.com.fasterxml.jackson.databind.deser.std.MapDeserializer) self)._valueInstantiator;
                    o3 = ((api.java.lang.Object) o3).$getClass();
                    o3 = ((api.java.lang.Class) o3).getName();
                    o3 = new api.java.lang.Object[] {(api.java.lang.Object) o2, (api.java.lang.Object) o3};
                    o4 = "Invalid delegate-creator definition for %s: value instantiator (%s) returned true for \'canCreateUsingDelegate()\', but null for \'getDelegateType()\'";
                    o3 = api.java.lang.String.format(o4, o3);
                    ((api.com.fasterxml.jackson.databind.DeserializationContext) arg1).reportBadDefinition(o2, o3);
                case 3:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self).findDeserializer(arg1, o0, o1);
                    ((api.com.fasterxml.jackson.databind.deser.std.MapDeserializer) self)._delegateDeserializer = o0;
                    block = 8; continue;
                case 4:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.MapDeserializer) self)._valueInstantiator;
                    i0 = ((api.com.fasterxml.jackson.databind.deser.ValueInstantiator) o0).canCreateUsingArrayDelegate();
                    if (i0 == 0) { block = 8; continue; }
                case 5:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.MapDeserializer) self)._valueInstantiator;
                    o2 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg1).getConfig();
                    o0 = ((api.com.fasterxml.jackson.databind.deser.ValueInstantiator) o0).getArrayDelegateType(o2);
                    if (o0 != null) { block = 7; continue; }
                case 6:
                    o2 = ((api.com.fasterxml.jackson.databind.deser.std.ContainerDeserializerBase) self)._containerType;
                    o3 = ((api.com.fasterxml.jackson.databind.deser.std.MapDeserializer) self)._valueInstantiator;
                    o3 = ((api.java.lang.Object) o3).$getClass();
                    o3 = ((api.java.lang.Class) o3).getName();
                    o3 = new api.java.lang.Object[] {(api.java.lang.Object) o2, (api.java.lang.Object) o3};
                    o4 = "Invalid delegate-creator definition for %s: value instantiator (%s) returned true for \'canCreateUsingArrayDelegate()\', but null for \'getArrayDelegateType()\'";
                    o3 = api.java.lang.String.format(o4, o3);
                    ((api.com.fasterxml.jackson.databind.DeserializationContext) arg1).reportBadDefinition(o2, o3);
                case 7:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self).findDeserializer(arg1, o0, o1);
                    ((api.com.fasterxml.jackson.databind.deser.std.MapDeserializer) self)._delegateDeserializer = o0;
                case 8:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.MapDeserializer) self)._valueInstantiator;
                    i0 = ((api.com.fasterxml.jackson.databind.deser.ValueInstantiator) o0).canCreateFromObjectWith();
                    if (i0 == 0) { block = 10; continue; }
                case 9:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.MapDeserializer) self)._valueInstantiator;
                    o1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg1).getConfig();
                    o0 = ((api.com.fasterxml.jackson.databind.deser.ValueInstantiator) o0).getFromObjectArguments(o1);
                    o1 = ((api.com.fasterxml.jackson.databind.deser.std.MapDeserializer) self)._valueInstantiator;
                    o2 = api.com.fasterxml.jackson.databind.MapperFeature.ACCEPT_CASE_INSENSITIVE_PROPERTIES;
                    i2 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg1).isEnabled(o2);
                    arg1 = api.com.fasterxml.jackson.databind.deser.impl.PropertyBasedCreator.construct(arg1, o1, o0, i2);
                    ((api.com.fasterxml.jackson.databind.deser.std.MapDeserializer) self)._propertyBasedCreator = arg1;
                case 10:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.std.ContainerDeserializerBase) self)._containerType;
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.MapDeserializer) self)._keyDeserializer;
                    iA1 = ((api.com.fasterxml.jackson.databind.deser.std.MapDeserializer) self)._isStdKeyDeser(arg1, o0);
                    ((api.com.fasterxml.jackson.databind.deser.std.MapDeserializer) self)._standardStringKey = iA1;
                    return;
            }
        }
    }

    /** setIgnorableProperties(Ljava/util/Set;)V */
    public static void setIgnorableProperties(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.util.Set) arg1).size();
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    iA1 = 0;
                    arg1 = null;
                case 3:
                    ((api.com.fasterxml.jackson.databind.deser.std.MapDeserializer) self)._ignorableProperties = arg1;
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.MapDeserializer) self)._includableProperties;
                    arg1 = api.com.fasterxml.jackson.databind.util.IgnorePropertiesUtil.buildCheckerIfNeeded(arg1, o0);
                    ((api.com.fasterxml.jackson.databind.deser.std.MapDeserializer) self)._inclusionChecker = arg1;
                    return;
            }
        }
    }

    /** setIgnorableProperties([Ljava/lang/String;)V */
    public static void setIgnorableProperties$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 4; continue; }
                case 1:
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    arg1 = api.com.fasterxml.jackson.databind.util.ArrayBuilders.arrayToSet(arg1);
                    block = 5; continue;
                case 4:
                    iA1 = 0;
                    arg1 = null;
                case 5:
                    ((api.com.fasterxml.jackson.databind.deser.std.MapDeserializer) self)._ignorableProperties = arg1;
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.MapDeserializer) self)._includableProperties;
                    arg1 = api.com.fasterxml.jackson.databind.util.IgnorePropertiesUtil.buildCheckerIfNeeded(arg1, o0);
                    ((api.com.fasterxml.jackson.databind.deser.std.MapDeserializer) self)._inclusionChecker = arg1;
                    return;
            }
        }
    }

    /** setIncludableProperties(Ljava/util/Set;)V */
    public static void setIncludableProperties(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        ((api.com.fasterxml.jackson.databind.deser.std.MapDeserializer) self)._includableProperties = arg1;
        o0 = ((api.com.fasterxml.jackson.databind.deser.std.MapDeserializer) self)._ignorableProperties;
        arg1 = api.com.fasterxml.jackson.databind.util.IgnorePropertiesUtil.buildCheckerIfNeeded(o0, arg1);
        ((api.com.fasterxml.jackson.databind.deser.std.MapDeserializer) self)._inclusionChecker = arg1;
        return;
    }

    /** withResolved(Lcom/fasterxml/jackson/databind/KeyDeserializer;Lcom/fasterxml/jackson/databind/jsontype/TypeDeserializer;Lcom/fasterxml/jackson/databind/JsonDeserializer;Lcom/fasterxml/jackson/databind/deser/NullValueProvider;Ljava/util/Set;)Lcom/fasterxml/jackson/databind/deser/std/MapDeserializer; */
    public static Object withResolved(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        o6 = ((api.com.fasterxml.jackson.databind.deser.std.MapDeserializer) self)._includableProperties;
        o0 = self;
        o1 = arg1;
        o2 = arg2;
        o3 = arg3;
        o4 = arg4;
        o5 = arg5;
        arg1 = ((api.com.fasterxml.jackson.databind.deser.std.MapDeserializer) o0).withResolved(o1, o2, o3, o4, o5, o6);
        return arg1;
    }

    /** withResolved(Lcom/fasterxml/jackson/databind/KeyDeserializer;Lcom/fasterxml/jackson/databind/jsontype/TypeDeserializer;Lcom/fasterxml/jackson/databind/JsonDeserializer;Lcom/fasterxml/jackson/databind/deser/NullValueProvider;Ljava/util/Set;Ljava/util/Set;)Lcom/fasterxml/jackson/databind/deser/std/MapDeserializer; */
    public static Object withResolved$2(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.MapDeserializer) self)._keyDeserializer;
                    if (o0 != arg1) { block = 7; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.MapDeserializer) self)._valueDeserializer;
                    if (o0 != arg3) { block = 7; continue; }
                case 2:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.MapDeserializer) self)._valueTypeDeserializer;
                    if (o0 != arg2) { block = 7; continue; }
                case 3:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.ContainerDeserializerBase) self)._nullProvider;
                    if (o0 != arg4) { block = 7; continue; }
                case 4:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.MapDeserializer) self)._ignorableProperties;
                    if (o0 != arg5) { block = 7; continue; }
                case 5:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.MapDeserializer) self)._includableProperties;
                    if (o0 != arg6) { block = 7; continue; }
                case 6:
                    return self;
                case 7:
                    o0 = api.com.fasterxml.jackson.databind.deser.std.MapDeserializer.$allocate();
                    o1 = o0;
                    o2 = self;
                    o3 = arg1;
                    o4 = arg3;
                    o5 = arg2;
                    o6 = arg4;
                    o7 = arg5;
                    o8 = arg6;
                    ((api.com.fasterxml.jackson.databind.deser.std.MapDeserializer) o1).$init(o2, o3, o4, o5, o6, o7, o8);
                    return o0;
            }
        }
    }
}
