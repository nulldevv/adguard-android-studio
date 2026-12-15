package lowered.com.fasterxml.jackson.databind.deser;

/** AbstractDeserializer.java (com.fasterxml.jackson.databind.deser.AbstractDeserializer) */
public final class AbstractDeserializer {
    public static final long serialVersionUID = 1L;
    public boolean _acceptBoolean;
    public boolean _acceptDouble;
    public boolean _acceptInt;
    public boolean _acceptString;
    /** Ljava/util/Map; */
    public Object _backRefProperties;
    /** Lcom/fasterxml/jackson/databind/JavaType; */
    public Object _baseType;
    /** Lcom/fasterxml/jackson/databind/deser/impl/ObjectIdReader; */
    public Object _objectIdReader;
    /** Ljava/util/Map; */
    public transient Object _properties;

    /** <init>(Lcom/fasterxml/jackson/databind/BeanDescription;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.com.fasterxml.jackson.databind.JsonDeserializer) self).$init();
                    arg1 = ((api.com.fasterxml.jackson.databind.BeanDescription) arg1).getType();
                    ((api.com.fasterxml.jackson.databind.deser.AbstractDeserializer) self)._baseType = arg1;
                    i0 = 0;
                    o0 = null;
                    ((api.com.fasterxml.jackson.databind.deser.AbstractDeserializer) self)._objectIdReader = o0;
                    ((api.com.fasterxml.jackson.databind.deser.AbstractDeserializer) self)._backRefProperties = o0;
                    arg1 = ((api.com.fasterxml.jackson.databind.JavaType) arg1).getRawClass();
                    o0 = api.java.lang.String.class;
                    i0 = ((api.java.lang.Class) arg1).isAssignableFrom(o0);
                    ((api.com.fasterxml.jackson.databind.deser.AbstractDeserializer) self)._acceptString = i0;
                    o0 = api.java.lang.Boolean.TYPE;
                    i1 = 1;
                    i2 = 0;
                    o2 = null;
                    if (arg1 == o0) { block = 4; continue; }
                case 1:
                    o0 = api.java.lang.Boolean.class;
                    i0 = ((api.java.lang.Class) arg1).isAssignableFrom(o0);
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    i0 = i2;
                    block = 5; continue;
                case 4:
                    i0 = i1;
                case 5:
                    ((api.com.fasterxml.jackson.databind.deser.AbstractDeserializer) self)._acceptBoolean = i0;
                    o0 = api.java.lang.Integer.TYPE;
                    if (arg1 == o0) { block = 9; continue; }
                case 6:
                    o0 = api.java.lang.Integer.class;
                    i0 = ((api.java.lang.Class) arg1).isAssignableFrom(o0);
                    if (i0 == 0) { block = 8; continue; }
                case 7:
                    block = 9; continue;
                case 8:
                    i0 = i2;
                    block = 10; continue;
                case 9:
                    i0 = i1;
                case 10:
                    ((api.com.fasterxml.jackson.databind.deser.AbstractDeserializer) self)._acceptInt = i0;
                    o0 = api.java.lang.Double.TYPE;
                    if (arg1 == o0) { block = 14; continue; }
                case 11:
                    o0 = api.java.lang.Double.class;
                    iA1 = ((api.java.lang.Class) arg1).isAssignableFrom(o0);
                    if (iA1 == 0) { block = 13; continue; }
                case 12:
                    block = 14; continue;
                case 13:
                    i1 = i2;
                case 14:
                    ((api.com.fasterxml.jackson.databind.deser.AbstractDeserializer) self)._acceptDouble = i1;
                    return;
            }
        }
    }

    /** <init>(Lcom/fasterxml/jackson/databind/deser/AbstractDeserializer;Lcom/fasterxml/jackson/databind/deser/impl/ObjectIdReader;Ljava/util/Map;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        ((api.com.fasterxml.jackson.databind.JsonDeserializer) self).$init();
        o0 = ((api.com.fasterxml.jackson.databind.deser.AbstractDeserializer) arg1)._baseType;
        ((api.com.fasterxml.jackson.databind.deser.AbstractDeserializer) self)._baseType = o0;
        o0 = ((api.com.fasterxml.jackson.databind.deser.AbstractDeserializer) arg1)._backRefProperties;
        ((api.com.fasterxml.jackson.databind.deser.AbstractDeserializer) self)._backRefProperties = o0;
        i0 = ((api.com.fasterxml.jackson.databind.deser.AbstractDeserializer) arg1)._acceptString;
        ((api.com.fasterxml.jackson.databind.deser.AbstractDeserializer) self)._acceptString = i0;
        i0 = ((api.com.fasterxml.jackson.databind.deser.AbstractDeserializer) arg1)._acceptBoolean;
        ((api.com.fasterxml.jackson.databind.deser.AbstractDeserializer) self)._acceptBoolean = i0;
        i0 = ((api.com.fasterxml.jackson.databind.deser.AbstractDeserializer) arg1)._acceptInt;
        ((api.com.fasterxml.jackson.databind.deser.AbstractDeserializer) self)._acceptInt = i0;
        iA1 = ((api.com.fasterxml.jackson.databind.deser.AbstractDeserializer) arg1)._acceptDouble;
        ((api.com.fasterxml.jackson.databind.deser.AbstractDeserializer) self)._acceptDouble = iA1;
        ((api.com.fasterxml.jackson.databind.deser.AbstractDeserializer) self)._objectIdReader = arg2;
        ((api.com.fasterxml.jackson.databind.deser.AbstractDeserializer) self)._properties = arg3;
        return;
    }

    /** <init>(Lcom/fasterxml/jackson/databind/deser/BeanDeserializerBuilder;Lcom/fasterxml/jackson/databind/BeanDescription;Ljava/util/Map;)V */
    public static void initialize$3(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.com.fasterxml.jackson.databind.deser.AbstractDeserializer) self).$init(arg1, arg2, arg3, o0);
        return;
    }

    /** <init>(Lcom/fasterxml/jackson/databind/deser/BeanDeserializerBuilder;Lcom/fasterxml/jackson/databind/BeanDescription;Ljava/util/Map;Ljava/util/Map;)V */
    public static void initialize$4(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        int iA1 = 0, iA2 = 0, iA3 = 0, iA4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.com.fasterxml.jackson.databind.JsonDeserializer) self).$init();
                    arg2 = ((api.com.fasterxml.jackson.databind.BeanDescription) arg2).getType();
                    ((api.com.fasterxml.jackson.databind.deser.AbstractDeserializer) self)._baseType = arg2;
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBuilder) arg1).getObjectIdReader();
                    ((api.com.fasterxml.jackson.databind.deser.AbstractDeserializer) self)._objectIdReader = arg1;
                    ((api.com.fasterxml.jackson.databind.deser.AbstractDeserializer) self)._backRefProperties = arg3;
                    ((api.com.fasterxml.jackson.databind.deser.AbstractDeserializer) self)._properties = arg4;
                    arg1 = ((api.com.fasterxml.jackson.databind.JavaType) arg2).getRawClass();
                    arg2 = api.java.lang.String.class;
                    iA2 = ((api.java.lang.Class) arg1).isAssignableFrom(arg2);
                    ((api.com.fasterxml.jackson.databind.deser.AbstractDeserializer) self)._acceptString = iA2;
                    arg2 = api.java.lang.Boolean.TYPE;
                    iA3 = 1;
                    iA4 = 0;
                    arg4 = null;
                    if (arg1 == arg2) { block = 4; continue; }
                case 1:
                    arg2 = api.java.lang.Boolean.class;
                    iA2 = ((api.java.lang.Class) arg1).isAssignableFrom(arg2);
                    if (iA2 == 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    iA2 = iA4;
                    block = 5; continue;
                case 4:
                    iA2 = iA3;
                case 5:
                    ((api.com.fasterxml.jackson.databind.deser.AbstractDeserializer) self)._acceptBoolean = iA2;
                    arg2 = api.java.lang.Integer.TYPE;
                    if (arg1 == arg2) { block = 9; continue; }
                case 6:
                    arg2 = api.java.lang.Integer.class;
                    iA2 = ((api.java.lang.Class) arg1).isAssignableFrom(arg2);
                    if (iA2 == 0) { block = 8; continue; }
                case 7:
                    block = 9; continue;
                case 8:
                    iA2 = iA4;
                    block = 10; continue;
                case 9:
                    iA2 = iA3;
                case 10:
                    ((api.com.fasterxml.jackson.databind.deser.AbstractDeserializer) self)._acceptInt = iA2;
                    arg2 = api.java.lang.Double.TYPE;
                    if (arg1 == arg2) { block = 14; continue; }
                case 11:
                    arg2 = api.java.lang.Double.class;
                    iA1 = ((api.java.lang.Class) arg1).isAssignableFrom(arg2);
                    if (iA1 == 0) { block = 13; continue; }
                case 12:
                    block = 14; continue;
                case 13:
                    iA3 = iA4;
                case 14:
                    ((api.com.fasterxml.jackson.databind.deser.AbstractDeserializer) self)._acceptDouble = iA3;
                    return;
            }
        }
    }

    /** constructForNonPOJO(Lcom/fasterxml/jackson/databind/BeanDescription;)Lcom/fasterxml/jackson/databind/deser/AbstractDeserializer; */
    public static Object constructForNonPOJO(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.databind.deser.AbstractDeserializer.$allocate();
        ((api.com.fasterxml.jackson.databind.deser.AbstractDeserializer) o0).$init(arg1);
        return o0;
    }

    /** _deserializeFromObjectId(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;)Ljava/lang/Object; */
    public static Object _deserializeFromObjectId(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.AbstractDeserializer) self)._objectIdReader;
                    o0 = ((api.com.fasterxml.jackson.databind.deser.impl.ObjectIdReader) o0).readObjectReference(arg1, arg2);
                    o1 = ((api.com.fasterxml.jackson.databind.deser.AbstractDeserializer) self)._objectIdReader;
                    o2 = ((api.com.fasterxml.jackson.databind.deser.impl.ObjectIdReader) o1).generator;
                    o1 = ((api.com.fasterxml.jackson.databind.deser.impl.ObjectIdReader) o1).resolver;
                    arg2 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).findObjectId(o0, o2, o1);
                    o1 = ((api.com.fasterxml.jackson.databind.deser.impl.ReadableObjectId) arg2).resolve();
                    if (o1 == null) { block = 2; continue; }
                case 1:
                    return o1;
                case 2:
                    o1 = api.com.fasterxml.jackson.databind.deser.UnresolvedForwardReference.$allocate();
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "Could not resolve Object Id [";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append$2(o0);
                    o0 = "] -- unresolved forward-reference?";
                    ((api.java.lang.StringBuilder) o2).append(o0);
                    o0 = ((api.java.lang.StringBuilder) o2).$toString();
                    o2 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).getCurrentLocation();
                    ((api.com.fasterxml.jackson.databind.deser.UnresolvedForwardReference) o1).$init(arg1, o0, o2, arg2);
                    throw (Throwable) o1;
            }
        }
    }

    /** _deserializeIfNatural(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;)Ljava/lang/Object; */
    public static Object _deserializeIfNatural(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0, iA2 = 0;
        long lA1 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA2 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).currentTokenId();
                    switch (iA2) {
                        case 6: block = 10; continue;
                        case 7: block = 8; continue;
                        case 8: block = 6; continue;
                        case 9: block = 4; continue;
                        case 10: block = 2; continue;
                    }
                case 1:
                    block = 12; continue;
                case 2:
                    iA1 = ((api.com.fasterxml.jackson.databind.deser.AbstractDeserializer) self)._acceptBoolean;
                    if (iA1 == 0) { block = 12; continue; }
                case 3:
                    arg1 = api.java.lang.Boolean.FALSE;
                    return arg1;
                case 4:
                    iA1 = ((api.com.fasterxml.jackson.databind.deser.AbstractDeserializer) self)._acceptBoolean;
                    if (iA1 == 0) { block = 12; continue; }
                case 5:
                    arg1 = api.java.lang.Boolean.TRUE;
                    return arg1;
                case 6:
                    iA2 = ((api.com.fasterxml.jackson.databind.deser.AbstractDeserializer) self)._acceptDouble;
                    if (iA2 == 0) { block = 12; continue; }
                case 7:
                    lA1 = Double.doubleToRawLongBits(((api.com.fasterxml.jackson.core.JsonParser) arg1).getDoubleValue());
                    arg1 = api.java.lang.Double.valueOf(Double.longBitsToDouble(lA1));
                    return arg1;
                case 8:
                    iA2 = ((api.com.fasterxml.jackson.databind.deser.AbstractDeserializer) self)._acceptInt;
                    if (iA2 == 0) { block = 12; continue; }
                case 9:
                    iA1 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).getIntValue();
                    arg1 = api.java.lang.Integer.valueOf(iA1);
                    return arg1;
                case 10:
                    iA2 = ((api.com.fasterxml.jackson.databind.deser.AbstractDeserializer) self)._acceptString;
                    if (iA2 == 0) { block = 12; continue; }
                case 11:
                    arg1 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).getText();
                    return arg1;
                case 12:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** createContextual(Lcom/fasterxml/jackson/databind/DeserializationContext;Lcom/fasterxml/jackson/databind/BeanProperty;)Lcom/fasterxml/jackson/databind/JsonDeserializer; */
    public static Object createContextual(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null;
        int i1 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg1).getAnnotationIntrospector();
                    i1 = 0;
                    o1 = null;
                    if (arg2 == null) { block = 14; continue; }
                case 1:
                    if (o0 == null) { block = 14; continue; }
                case 2:
                    arg2 = ((api.com.fasterxml.jackson.databind.BeanProperty) arg2).getMember();
                    if (arg2 == null) { block = 14; continue; }
                case 3:
                    o2 = ((api.com.fasterxml.jackson.databind.AnnotationIntrospector) o0).findObjectIdInfo(arg2);
                    if (o2 == null) { block = 14; continue; }
                case 4:
                    o3 = ((api.com.fasterxml.jackson.databind.DatabindContext) arg1).objectIdResolverInstance(arg2, o2);
                    o0 = ((api.com.fasterxml.jackson.databind.AnnotationIntrospector) o0).findObjectReferenceInfo(arg2, o2);
                    o2 = ((api.com.fasterxml.jackson.databind.introspect.ObjectIdInfo) o0).getGeneratorType();
                    o4 = api.com.fasterxml.jackson.annotation.ObjectIdGenerators$PropertyGenerator.class;
                    if (o2 != o4) { block = 12; continue; }
                case 5:
                    arg2 = ((api.com.fasterxml.jackson.databind.introspect.ObjectIdInfo) o0).getPropertyName();
                    o2 = ((api.com.fasterxml.jackson.databind.deser.AbstractDeserializer) self)._properties;
                    if (o2 != null) { block = 7; continue; }
                case 6:
                    o2 = o1;
                    block = 8; continue;
                case 7:
                    o4 = ((api.com.fasterxml.jackson.databind.PropertyName) arg2).getSimpleName();
                    o2 = ((api.java.util.Map) o2).get(o4);
                    o2 = bridge.Runtime.cast(o2, api.com.fasterxml.jackson.databind.deser.SettableBeanProperty.class);
                case 8:
                    if (o2 != null) { block = 10; continue; }
                case 9:
                    o4 = ((api.com.fasterxml.jackson.databind.deser.AbstractDeserializer) self)._baseType;
                    o5 = ((api.com.fasterxml.jackson.databind.deser.AbstractDeserializer) self).handledType();
                    o5 = api.com.fasterxml.jackson.databind.util.ClassUtil.nameOf(o5);
                    arg2 = api.com.fasterxml.jackson.databind.util.ClassUtil.name(arg2);
                    arg2 = new api.java.lang.Object[] {(api.java.lang.Object) o5, (api.java.lang.Object) arg2};
                    o5 = "Invalid Object Id definition for %s: cannot find property with name %s";
                    arg2 = api.java.lang.String.format(o5, arg2);
                    ((api.com.fasterxml.jackson.databind.DeserializationContext) arg1).reportBadDefinition(o4, arg2);
                case 10:
                    arg2 = ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) o2).getType();
                    o4 = api.com.fasterxml.jackson.databind.deser.impl.PropertyBasedObjectIdGenerator.$allocate();
                    o5 = ((api.com.fasterxml.jackson.databind.introspect.ObjectIdInfo) o0).getScope();
                    ((api.com.fasterxml.jackson.databind.deser.impl.PropertyBasedObjectIdGenerator) o4).$init(o5);
                    o5 = arg2;
                    o9 = o2;
                case 11:
                    o10 = o3;
                    o7 = o4;
                    block = 13; continue;
                case 12:
                    o3 = ((api.com.fasterxml.jackson.databind.DatabindContext) arg1).objectIdResolverInstance(arg2, o0);
                    o2 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg1).constructType(o2);
                    o4 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg1).getTypeFactory();
                    o5 = api.com.fasterxml.jackson.annotation.ObjectIdGenerator.class;
                    o2 = ((api.com.fasterxml.jackson.databind.type.TypeFactory) o4).findTypeParameters(o2, o5);
                    i4 = 0;
                    o4 = null;
                    o2 = ((Object[]) o2)[i4];
                    o4 = ((api.com.fasterxml.jackson.databind.DatabindContext) arg1).objectIdGeneratorInstance(arg2, o0);
                    o9 = o1;
                    o5 = o2;
                    block = 11; continue;
                case 13:
                    o8 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg1).findRootValueDeserializer(o5);
                    o6 = ((api.com.fasterxml.jackson.databind.introspect.ObjectIdInfo) o0).getPropertyName();
                    arg1 = api.com.fasterxml.jackson.databind.deser.impl.ObjectIdReader.construct(o5, o6, o7, o8, o9, o10);
                    arg2 = api.com.fasterxml.jackson.databind.deser.AbstractDeserializer.$allocate();
                    ((api.com.fasterxml.jackson.databind.deser.AbstractDeserializer) arg2).$init(self, arg1, o1);
                    return arg2;
                case 14:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.AbstractDeserializer) self)._properties;
                    if (arg1 != null) { block = 16; continue; }
                case 15:
                    return self;
                case 16:
                    arg1 = api.com.fasterxml.jackson.databind.deser.AbstractDeserializer.$allocate();
                    arg2 = ((api.com.fasterxml.jackson.databind.deser.AbstractDeserializer) self)._objectIdReader;
                    ((api.com.fasterxml.jackson.databind.deser.AbstractDeserializer) arg1).$init(self, arg2, o1);
                    return arg1;
            }
        }
    }

    /** deserialize(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;)Ljava/lang/Object; */
    public static Object deserialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0;
        o2 = api.com.fasterxml.jackson.databind.deser.ValueInstantiator$Base.$allocate();
        o0 = ((api.com.fasterxml.jackson.databind.deser.AbstractDeserializer) self)._baseType;
        ((api.com.fasterxml.jackson.databind.deser.ValueInstantiator$Base) o2).$init(o0);
        o0 = ((api.com.fasterxml.jackson.databind.deser.AbstractDeserializer) self)._baseType;
        o1 = ((api.com.fasterxml.jackson.databind.JavaType) o0).getRawClass();
        i0 = 0;
        o0 = null;
        o5 = new api.java.lang.Object[i0];
        o4 = "abstract types either need to be mapped to concrete types, have custom deserializer, or contain additional type information";
        o0 = arg2;
        o3 = arg1;
        arg1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) o0).handleMissingInstantiator(o1, o2, o3, o4, o5);
        return arg1;
    }

    /** deserializeWithType(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;Lcom/fasterxml/jackson/databind/jsontype/TypeDeserializer;)Ljava/lang/Object; */
    public static Object deserializeWithType(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.AbstractDeserializer) self)._objectIdReader;
                    if (o0 == null) { block = 10; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).currentToken();
                    if (o0 == null) { block = 10; continue; }
                case 2:
                    i1 = ((api.com.fasterxml.jackson.core.JsonToken) o0).isScalarValue();
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.AbstractDeserializer) self)._deserializeFromObjectId(arg1, arg2);
                    return arg1;
                case 4:
                    o1 = api.com.fasterxml.jackson.core.JsonToken.START_OBJECT;
                    if (o0 != o1) { block = 6; continue; }
                case 5:
                    o0 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).nextToken();
                case 6:
                    o1 = api.com.fasterxml.jackson.core.JsonToken.FIELD_NAME;
                    if (o0 != o1) { block = 10; continue; }
                case 7:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.AbstractDeserializer) self)._objectIdReader;
                    i0 = ((api.com.fasterxml.jackson.databind.deser.impl.ObjectIdReader) o0).maySerializeAsObject();
                    if (i0 == 0) { block = 10; continue; }
                case 8:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.AbstractDeserializer) self)._objectIdReader;
                    o1 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).currentName();
                    i0 = ((api.com.fasterxml.jackson.databind.deser.impl.ObjectIdReader) o0).isValidReferencePropertyName(o1, arg1);
                    if (i0 == 0) { block = 10; continue; }
                case 9:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.AbstractDeserializer) self)._deserializeFromObjectId(arg1, arg2);
                    return arg1;
                case 10:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.AbstractDeserializer) self)._deserializeIfNatural(arg1, arg2);
                    if (o0 == null) { block = 12; continue; }
                case 11:
                    return o0;
                case 12:
                    arg1 = ((api.com.fasterxml.jackson.databind.jsontype.TypeDeserializer) arg3).deserializeTypedFromObject(arg1, arg2);
                    return arg1;
            }
        }
    }

    /** findBackReference(Ljava/lang/String;)Lcom/fasterxml/jackson/databind/deser/SettableBeanProperty; */
    public static Object findBackReference(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.AbstractDeserializer) self)._backRefProperties;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg1 = null;
                    block = 3; continue;
                case 2:
                    arg1 = ((api.java.util.Map) o0).get(arg1);
                    arg1 = bridge.Runtime.cast(arg1, api.com.fasterxml.jackson.databind.deser.SettableBeanProperty.class);
                case 3:
                    return arg1;
            }
        }
    }

    /** getObjectIdReader()Lcom/fasterxml/jackson/databind/deser/impl/ObjectIdReader; */
    public static Object getObjectIdReader(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.deser.AbstractDeserializer) self)._objectIdReader;
        return o0;
    }

    /** handledType()Ljava/lang/Class; */
    public static Object handledType(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.deser.AbstractDeserializer) self)._baseType;
        o0 = ((api.com.fasterxml.jackson.databind.JavaType) o0).getRawClass();
        return o0;
    }

    /** isCachable()Z */
    public static int isCachable(Object self) throws Throwable {
        int i0 = 0;
        i0 = 1;
        return i0;
    }

    /** logicalType()Lcom/fasterxml/jackson/databind/type/LogicalType; */
    public static Object logicalType(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.databind.type.LogicalType.POJO;
        return o0;
    }

    /** supportsUpdate(Lcom/fasterxml/jackson/databind/DeserializationConfig;)Ljava/lang/Boolean; */
    public static Object supportsUpdate(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        iA1 = 0;
        arg1 = null;
        return arg1;
    }
}
