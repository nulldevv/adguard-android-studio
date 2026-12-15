package lowered.com.fasterxml.jackson.databind.deser.impl;

/** ExternalTypeHandler.java (com.fasterxml.jackson.databind.deser.impl.ExternalTypeHandler) */
public final class ExternalTypeHandler {
    /** Lcom/fasterxml/jackson/databind/JavaType; */
    public Object _beanType;
    /** Ljava/util/Map; */
    public Object _nameToPropertyIndex;
    /** [Lcom/fasterxml/jackson/databind/deser/impl/ExternalTypeHandler$ExtTypedProperty; */
    public Object[] _properties;
    /** [Lcom/fasterxml/jackson/databind/util/TokenBuffer; */
    public Object[] _tokens;
    /** [Ljava/lang/String; */
    public String[] _typeIds;

    /** <init>(Lcom/fasterxml/jackson/databind/JavaType;[Lcom/fasterxml/jackson/databind/deser/impl/ExternalTypeHandler$ExtTypedProperty;Ljava/util/Map;[Ljava/lang/String;[Lcom/fasterxml/jackson/databind/util/TokenBuffer;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.com.fasterxml.jackson.databind.deser.impl.ExternalTypeHandler) self)._beanType = arg1;
        ((api.com.fasterxml.jackson.databind.deser.impl.ExternalTypeHandler) self)._properties = arg2;
        ((api.com.fasterxml.jackson.databind.deser.impl.ExternalTypeHandler) self)._nameToPropertyIndex = arg3;
        ((api.com.fasterxml.jackson.databind.deser.impl.ExternalTypeHandler) self)._typeIds = arg4;
        ((api.com.fasterxml.jackson.databind.deser.impl.ExternalTypeHandler) self)._tokens = arg5;
        return;
    }

    /** <init>(Lcom/fasterxml/jackson/databind/deser/impl/ExternalTypeHandler;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        ((api.java.lang.Object) self).$init();
        o0 = ((api.com.fasterxml.jackson.databind.deser.impl.ExternalTypeHandler) arg1)._beanType;
        ((api.com.fasterxml.jackson.databind.deser.impl.ExternalTypeHandler) self)._beanType = o0;
        o0 = ((api.com.fasterxml.jackson.databind.deser.impl.ExternalTypeHandler) arg1)._properties;
        ((api.com.fasterxml.jackson.databind.deser.impl.ExternalTypeHandler) self)._properties = o0;
        arg1 = ((api.com.fasterxml.jackson.databind.deser.impl.ExternalTypeHandler) arg1)._nameToPropertyIndex;
        ((api.com.fasterxml.jackson.databind.deser.impl.ExternalTypeHandler) self)._nameToPropertyIndex = arg1;
        iA1 = java.lang.reflect.Array.getLength(o0);
        o0 = new api.java.lang.String[iA1];
        ((api.com.fasterxml.jackson.databind.deser.impl.ExternalTypeHandler) self)._typeIds = o0;
        arg1 = new api.com.fasterxml.jackson.databind.util.TokenBuffer[iA1];
        ((api.com.fasterxml.jackson.databind.deser.impl.ExternalTypeHandler) self)._tokens = arg1;
        return;
    }

    /** _handleTypePropertyValue(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;Ljava/lang/String;Ljava/lang/Object;Ljava/lang/String;I)Z */
    public static int _handleTypePropertyValue(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, int arg6) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null;
        int i4 = 0, iA1 = 0, iA2 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.impl.ExternalTypeHandler) self)._properties;
                    o0 = ((Object[]) o0)[arg6];
                    iA3 = ((api.com.fasterxml.jackson.databind.deser.impl.ExternalTypeHandler$ExtTypedProperty) o0).hasTypePropertyName(arg3);
                    if (iA3 != 0) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
                case 2:
                    if (arg4 == null) { block = 5; continue; }
                case 3:
                    arg3 = ((api.com.fasterxml.jackson.databind.deser.impl.ExternalTypeHandler) self)._tokens;
                    arg3 = ((Object[]) arg3)[arg6];
                    if (arg3 == null) { block = 5; continue; }
                case 4:
                    o0 = self;
                    o1 = arg1;
                    o2 = arg2;
                    o3 = arg4;
                    i4 = arg6;
                    o5 = arg5;
                    ((api.com.fasterxml.jackson.databind.deser.impl.ExternalTypeHandler) o0)._deserializeAndSet(o1, o2, o3, i4, o5);
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.impl.ExternalTypeHandler) self)._tokens;
                    iA2 = 0;
                    arg2 = null;
                    ((Object[]) arg1)[arg6] = arg2;
                    block = 6; continue;
                case 5:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.impl.ExternalTypeHandler) self)._typeIds;
                    ((Object[]) arg1)[arg6] = arg5;
                case 6:
                    iA1 = 1;
                    return iA1;
            }
        }
    }

    /** builder(Lcom/fasterxml/jackson/databind/JavaType;)Lcom/fasterxml/jackson/databind/deser/impl/ExternalTypeHandler$Builder; */
    public static Object builder(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.databind.deser.impl.ExternalTypeHandler$Builder.$allocate();
        ((api.com.fasterxml.jackson.databind.deser.impl.ExternalTypeHandler$Builder) o0).$init(arg1);
        return o0;
    }

    /** _deserialize(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;ILjava/lang/String;)Ljava/lang/Object; */
    public static Object _deserialize(Object self, Object arg1, Object arg2, int arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA3 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.impl.ExternalTypeHandler) self)._tokens;
                    o0 = ((Object[]) o0)[arg3];
                    o0 = ((api.com.fasterxml.jackson.databind.util.TokenBuffer) o0).asParser(arg1);
                    o1 = ((api.com.fasterxml.jackson.core.JsonParser) o0).nextToken();
                    o2 = api.com.fasterxml.jackson.core.JsonToken.VALUE_NULL;
                    if (o1 != o2) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
                case 2:
                    o1 = api.com.fasterxml.jackson.databind.util.TokenBuffer.$allocate();
                    ((api.com.fasterxml.jackson.databind.util.TokenBuffer) o1).$init(arg1, arg2);
                    ((api.com.fasterxml.jackson.databind.util.TokenBuffer) o1).writeStartArray();
                    ((api.com.fasterxml.jackson.databind.util.TokenBuffer) o1).writeString(arg4);
                    ((api.com.fasterxml.jackson.databind.util.TokenBuffer) o1).copyCurrentStructure(o0);
                    ((api.com.fasterxml.jackson.databind.util.TokenBuffer) o1).writeEndArray();
                    arg1 = ((api.com.fasterxml.jackson.databind.util.TokenBuffer) o1).asParser(arg1);
                    ((api.com.fasterxml.jackson.core.JsonParser) arg1).nextToken();
                    arg4 = ((api.com.fasterxml.jackson.databind.deser.impl.ExternalTypeHandler) self)._properties;
                    oA3 = ((Object[]) arg4)[arg3];
                    oA3 = ((api.com.fasterxml.jackson.databind.deser.impl.ExternalTypeHandler$ExtTypedProperty) oA3).getProperty();
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) oA3).deserialize(arg1, arg2);
                    return arg1;
            }
        }
    }

    /** _deserializeAndSet(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;Ljava/lang/Object;ILjava/lang/String;)V */
    public static void _deserializeAndSet(Object self, Object arg1, Object arg2, Object arg3, int arg4, Object arg5) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA4 = null;
        int i1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg5 != null) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.impl.ExternalTypeHandler) self)._beanType;
                    i1 = 0;
                    o1 = null;
                    o1 = new api.java.lang.Object[i1];
                    o2 = "Internal error in external Type Id handling: `null` type id passed";
                    ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).reportInputMismatch$2(o0, o2, o1);
                case 2:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.impl.ExternalTypeHandler) self)._tokens;
                    o0 = ((Object[]) o0)[arg4];
                    o0 = ((api.com.fasterxml.jackson.databind.util.TokenBuffer) o0).asParser(arg1);
                    o1 = ((api.com.fasterxml.jackson.core.JsonParser) o0).nextToken();
                    o2 = api.com.fasterxml.jackson.core.JsonToken.VALUE_NULL;
                    if (o1 != o2) { block = 4; continue; }
                case 3:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.impl.ExternalTypeHandler) self)._properties;
                    arg1 = ((Object[]) arg1)[arg4];
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.impl.ExternalTypeHandler$ExtTypedProperty) arg1).getProperty();
                    iA2 = 0;
                    arg2 = null;
                    ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) arg1).set(arg3, arg2);
                    return;
                case 4:
                    o1 = api.com.fasterxml.jackson.databind.util.TokenBuffer.$allocate();
                    ((api.com.fasterxml.jackson.databind.util.TokenBuffer) o1).$init(arg1, arg2);
                    ((api.com.fasterxml.jackson.databind.util.TokenBuffer) o1).writeStartArray();
                    ((api.com.fasterxml.jackson.databind.util.TokenBuffer) o1).writeString(arg5);
                    ((api.com.fasterxml.jackson.databind.util.TokenBuffer) o1).copyCurrentStructure(o0);
                    ((api.com.fasterxml.jackson.databind.util.TokenBuffer) o1).writeEndArray();
                    arg1 = ((api.com.fasterxml.jackson.databind.util.TokenBuffer) o1).asParser(arg1);
                    ((api.com.fasterxml.jackson.core.JsonParser) arg1).nextToken();
                    arg5 = ((api.com.fasterxml.jackson.databind.deser.impl.ExternalTypeHandler) self)._properties;
                    oA4 = ((Object[]) arg5)[arg4];
                    oA4 = ((api.com.fasterxml.jackson.databind.deser.impl.ExternalTypeHandler$ExtTypedProperty) oA4).getProperty();
                    ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) oA4).deserializeAndSet(arg1, arg2, arg3);
                    return;
            }
        }
    }

    /** complete(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;Lcom/fasterxml/jackson/databind/deser/impl/PropertyValueBuffer;Lcom/fasterxml/jackson/databind/deser/impl/PropertyBasedCreator;)Ljava/lang/Object; */
    public static Object complete(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null;
        int i0 = 0, i2 = 0, i3 = 0, i6 = 0, i7 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.impl.ExternalTypeHandler) self)._properties;
                    i0 = java.lang.reflect.Array.getLength(o0);
                    o1 = new api.java.lang.Object[i0];
                    i2 = 0;
                    o2 = null;
                    i3 = i2;
                case 1:
                    if (i3 >= i0) { block = 22; continue; }
                case 2:
                    o4 = ((api.com.fasterxml.jackson.databind.deser.impl.ExternalTypeHandler) self)._typeIds;
                    o4 = ((Object[]) o4)[i3];
                    o5 = ((api.com.fasterxml.jackson.databind.deser.impl.ExternalTypeHandler) self)._properties;
                    o5 = ((Object[]) o5)[i3];
                    if (o4 != null) { block = 8; continue; }
                case 3:
                    o6 = ((api.com.fasterxml.jackson.databind.deser.impl.ExternalTypeHandler) self)._tokens;
                    o6 = ((Object[]) o6)[i3];
                    if (o6 != null) { block = 5; continue; }
                case 4:
                    block = 21; continue;
                case 5:
                    i6 = ((api.com.fasterxml.jackson.databind.deser.impl.ExternalTypeHandler$ExtTypedProperty) o5).hasDefaultType();
                    if (i6 != 0) { block = 7; continue; }
                case 6:
                    o6 = ((api.com.fasterxml.jackson.databind.deser.impl.ExternalTypeHandler) self)._beanType;
                    o7 = ((api.com.fasterxml.jackson.databind.deser.impl.ExternalTypeHandler$ExtTypedProperty) o5).getProperty();
                    o7 = ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) o7).getName();
                    o8 = ((api.com.fasterxml.jackson.databind.deser.impl.ExternalTypeHandler$ExtTypedProperty) o5).getTypePropertyName();
                    o8 = new api.java.lang.Object[] {(api.java.lang.Object) o8};
                    o9 = "Missing external type id property \'%s\'";
                    ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).reportPropertyInputMismatch$2(o6, o7, o9, o8);
                    block = 12; continue;
                case 7:
                    o4 = ((api.com.fasterxml.jackson.databind.deser.impl.ExternalTypeHandler$ExtTypedProperty) o5).getDefaultTypeId();
                    block = 12; continue;
                case 8:
                    o6 = ((api.com.fasterxml.jackson.databind.deser.impl.ExternalTypeHandler) self)._tokens;
                    o6 = ((Object[]) o6)[i3];
                    if (o6 != null) { block = 12; continue; }
                case 9:
                    o6 = ((api.com.fasterxml.jackson.databind.deser.impl.ExternalTypeHandler$ExtTypedProperty) o5).getProperty();
                    i7 = ((api.com.fasterxml.jackson.databind.introspect.ConcreteBeanPropertyBase) o6).isRequired();
                    if (i7 != 0) { block = 11; continue; }
                case 10:
                    o7 = api.com.fasterxml.jackson.databind.DeserializationFeature.FAIL_ON_MISSING_EXTERNAL_TYPE_ID_PROPERTY;
                    i7 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).isEnabled$2(o7);
                    if (i7 == 0) { block = 12; continue; }
                case 11:
                    o7 = ((api.com.fasterxml.jackson.databind.deser.impl.ExternalTypeHandler) self)._beanType;
                    o8 = ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) o6).getName();
                    o6 = ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) o6).getName();
                    o9 = ((api.com.fasterxml.jackson.databind.deser.impl.ExternalTypeHandler) self)._properties;
                    o9 = ((Object[]) o9)[i3];
                    o9 = ((api.com.fasterxml.jackson.databind.deser.impl.ExternalTypeHandler$ExtTypedProperty) o9).getTypePropertyName();
                    o6 = new api.java.lang.Object[] {(api.java.lang.Object) o6, (api.java.lang.Object) o9};
                    o9 = "Missing property \'%s\' for external type id \'%s\'";
                    ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).reportPropertyInputMismatch$2(o7, o8, o9, o6);
                case 12:
                    o6 = ((api.com.fasterxml.jackson.databind.deser.impl.ExternalTypeHandler) self)._tokens;
                    o6 = ((Object[]) o6)[i3];
                    if (o6 == null) { block = 14; continue; }
                case 13:
                    o6 = ((api.com.fasterxml.jackson.databind.deser.impl.ExternalTypeHandler) self)._deserialize(arg1, arg2, i3, o4);
                    ((Object[]) o1)[i3] = o6;
                case 14:
                    o6 = ((api.com.fasterxml.jackson.databind.deser.impl.ExternalTypeHandler$ExtTypedProperty) o5).getProperty();
                    i7 = ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) o6).getCreatorIndex();
                    if (i7 < 0) { block = 21; continue; }
                case 15:
                    o7 = ((Object[]) o1)[i3];
                    ((api.com.fasterxml.jackson.databind.deser.impl.PropertyValueBuffer) arg3).assignParameter(o6, o7);
                    o5 = ((api.com.fasterxml.jackson.databind.deser.impl.ExternalTypeHandler$ExtTypedProperty) o5).getTypeProperty();
                    if (o5 == null) { block = 21; continue; }
                case 16:
                    i6 = ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) o5).getCreatorIndex();
                    if (i6 < 0) { block = 21; continue; }
                case 17:
                    o6 = ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) o5).getType();
                    o7 = api.java.lang.String.class;
                    i6 = ((api.com.fasterxml.jackson.databind.JavaType) o6).hasRawClass(o7);
                    if (i6 == 0) { block = 19; continue; }
                case 18:
                    block = 20; continue;
                case 19:
                    o6 = api.com.fasterxml.jackson.databind.util.TokenBuffer.$allocate();
                    ((api.com.fasterxml.jackson.databind.util.TokenBuffer) o6).$init(arg1, arg2);
                    ((api.com.fasterxml.jackson.databind.util.TokenBuffer) o6).writeString(o4);
                    o4 = ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) o5).getValueDeserializer();
                    o7 = ((api.com.fasterxml.jackson.databind.util.TokenBuffer) o6).asParserOnFirstToken();
                    o4 = ((api.com.fasterxml.jackson.databind.JsonDeserializer) o4).deserialize(o7, arg2);
                    ((api.com.fasterxml.jackson.databind.util.TokenBuffer) o6).close();
                case 20:
                    ((api.com.fasterxml.jackson.databind.deser.impl.PropertyValueBuffer) arg3).assignParameter(o5, o4);
                case 21:
                    i3 = i3 + 1;
                    block = 1; continue;
                case 22:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.impl.PropertyBasedCreator) arg4).build(arg2, arg3);
                case 23:
                    if (i2 >= i0) { block = 27; continue; }
                case 24:
                    arg2 = ((api.com.fasterxml.jackson.databind.deser.impl.ExternalTypeHandler) self)._properties;
                    arg2 = ((Object[]) arg2)[i2];
                    arg2 = ((api.com.fasterxml.jackson.databind.deser.impl.ExternalTypeHandler$ExtTypedProperty) arg2).getProperty();
                    iA3 = ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) arg2).getCreatorIndex();
                    if (iA3 >= 0) { block = 26; continue; }
                case 25:
                    arg3 = ((Object[]) o1)[i2];
                    ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) arg2).set(arg1, arg3);
                case 26:
                    i2 = i2 + 1;
                    block = 23; continue;
                case 27:
                    return arg1;
            }
        }
    }

    /** complete(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object complete$2(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i0 = 0, i1 = 0, i4 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.impl.ExternalTypeHandler) self)._properties;
                    i0 = java.lang.reflect.Array.getLength(o0);
                    i1 = 0;
                    o1 = null;
                case 1:
                    if (i1 >= i0) { block = 20; continue; }
                case 2:
                    o2 = ((api.com.fasterxml.jackson.databind.deser.impl.ExternalTypeHandler) self)._typeIds;
                    o2 = ((Object[]) o2)[i1];
                    o3 = ((api.com.fasterxml.jackson.databind.deser.impl.ExternalTypeHandler) self)._properties;
                    o3 = ((Object[]) o3)[i1];
                    if (o2 != null) { block = 13; continue; }
                case 3:
                    o4 = ((api.com.fasterxml.jackson.databind.deser.impl.ExternalTypeHandler) self)._tokens;
                    o4 = ((Object[]) o4)[i1];
                    if (o4 != null) { block = 5; continue; }
                case 4:
                    block = 19; continue;
                case 5:
                    o5 = ((api.com.fasterxml.jackson.databind.util.TokenBuffer) o4).firstToken();
                    i5 = ((api.com.fasterxml.jackson.core.JsonToken) o5).isScalarValue();
                    if (i5 == 0) { block = 8; continue; }
                case 6:
                    o4 = ((api.com.fasterxml.jackson.databind.util.TokenBuffer) o4).asParser(arg1);
                    ((api.com.fasterxml.jackson.core.JsonParser) o4).nextToken();
                    o5 = ((api.com.fasterxml.jackson.databind.deser.impl.ExternalTypeHandler$ExtTypedProperty) o3).getProperty();
                    o6 = ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) o5).getType();
                    o4 = api.com.fasterxml.jackson.databind.jsontype.TypeDeserializer.deserializeIfNatural(o4, arg2, o6);
                    if (o4 == null) { block = 8; continue; }
                case 7:
                    ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) o5).set(arg3, o4);
                    block = 19; continue;
                case 8:
                    i4 = ((api.com.fasterxml.jackson.databind.deser.impl.ExternalTypeHandler$ExtTypedProperty) o3).hasDefaultType();
                    if (i4 != 0) { block = 10; continue; }
                case 9:
                    o4 = ((api.com.fasterxml.jackson.databind.deser.impl.ExternalTypeHandler) self)._beanType;
                    o5 = ((api.com.fasterxml.jackson.databind.deser.impl.ExternalTypeHandler$ExtTypedProperty) o3).getProperty();
                    o5 = ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) o5).getName();
                    o3 = ((api.com.fasterxml.jackson.databind.deser.impl.ExternalTypeHandler$ExtTypedProperty) o3).getTypePropertyName();
                    o3 = new api.java.lang.Object[] {(api.java.lang.Object) o3};
                    o6 = "Missing external type id property \'%s\' (and no \'defaultImpl\' specified)";
                    ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).reportPropertyInputMismatch$2(o4, o5, o6, o3);
                    block = 12; continue;
                case 10:
                    o2 = ((api.com.fasterxml.jackson.databind.deser.impl.ExternalTypeHandler$ExtTypedProperty) o3).getDefaultTypeId();
                    if (o2 != null) { block = 12; continue; }
                case 11:
                    o4 = ((api.com.fasterxml.jackson.databind.deser.impl.ExternalTypeHandler) self)._beanType;
                    o5 = ((api.com.fasterxml.jackson.databind.deser.impl.ExternalTypeHandler$ExtTypedProperty) o3).getProperty();
                    o5 = ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) o5).getName();
                    o3 = ((api.com.fasterxml.jackson.databind.deser.impl.ExternalTypeHandler$ExtTypedProperty) o3).getTypePropertyName();
                    o3 = new api.java.lang.Object[] {(api.java.lang.Object) o3};
                    o6 = "Invalid default type id for property \'%s\': `null` returned by TypeIdResolver";
                    ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).reportPropertyInputMismatch$2(o4, o5, o6, o3);
                case 12:
                    o7 = o2;
                    block = 18; continue;
                case 13:
                    o4 = ((api.com.fasterxml.jackson.databind.deser.impl.ExternalTypeHandler) self)._tokens;
                    o4 = ((Object[]) o4)[i1];
                    if (o4 != null) { block = 12; continue; }
                case 14:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.impl.ExternalTypeHandler$ExtTypedProperty) o3).getProperty();
                    i0 = ((api.com.fasterxml.jackson.databind.introspect.ConcreteBeanPropertyBase) arg1).isRequired();
                    if (i0 != 0) { block = 16; continue; }
                case 15:
                    o0 = api.com.fasterxml.jackson.databind.DeserializationFeature.FAIL_ON_MISSING_EXTERNAL_TYPE_ID_PROPERTY;
                    i0 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).isEnabled$2(o0);
                    if (i0 == 0) { block = 17; continue; }
                case 16:
                    o0 = ((api.java.lang.Object) arg3).$getClass();
                    o1 = ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) arg1).getName();
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) arg1).getName();
                    o2 = ((api.com.fasterxml.jackson.databind.deser.impl.ExternalTypeHandler$ExtTypedProperty) o3).getTypePropertyName();
                    arg1 = new api.java.lang.Object[] {(api.java.lang.Object) arg1, (api.java.lang.Object) o2};
                    o2 = "Missing property \'%s\' for external type id \'%s\'";
                    ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).reportPropertyInputMismatch(o0, o1, o2, arg1);
                case 17:
                    return arg3;
                case 18:
                    o2 = self;
                    o3 = arg1;
                    o4 = arg2;
                    o5 = arg3;
                    i6 = i1;
                    ((api.com.fasterxml.jackson.databind.deser.impl.ExternalTypeHandler) o2)._deserializeAndSet(o3, o4, o5, i6, o7);
                case 19:
                    i1 = i1 + 1;
                    block = 1; continue;
                case 20:
                    return arg3;
            }
        }
    }

    /** handlePropertyValue(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;Ljava/lang/String;Ljava/lang/Object;)Z */
    public static int handlePropertyValue(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null, o5 = null, o6 = null, o8 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i7 = 0, iA1 = 0, iA2 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.impl.ExternalTypeHandler) self)._nameToPropertyIndex;
                    o0 = ((api.java.util.Map) o0).get(arg3);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
                case 2:
                    i1 = (o0 instanceof api.java.util.List ? 1 : 0);
                    i2 = 1;
                    if (i1 == 0) { block = 11; continue; }
                case 3:
                    o0 = bridge.Runtime.cast(o0, api.java.util.List.class);
                    arg4 = ((api.java.util.List) o0).iterator();
                    o0 = ((api.java.util.Iterator) arg4).next();
                    o0 = bridge.Runtime.cast(o0, api.java.lang.Integer.class);
                    o1 = ((api.com.fasterxml.jackson.databind.deser.impl.ExternalTypeHandler) self)._properties;
                    i3 = ((api.java.lang.Integer) o0).intValue();
                    o1 = ((Object[]) o1)[i3];
                    iA3 = ((api.com.fasterxml.jackson.databind.deser.impl.ExternalTypeHandler$ExtTypedProperty) o1).hasTypePropertyName(arg3);
                    if (iA3 == 0) { block = 7; continue; }
                case 4:
                    arg2 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).getText();
                    ((api.com.fasterxml.jackson.core.JsonParser) arg1).skipChildren();
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.impl.ExternalTypeHandler) self)._typeIds;
                    iA3 = ((api.java.lang.Integer) o0).intValue();
                    ((Object[]) arg1)[iA3] = arg2;
                case 5:
                    iA1 = ((api.java.util.Iterator) arg4).hasNext();
                    if (iA1 == 0) { block = 10; continue; }
                case 6:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.impl.ExternalTypeHandler) self)._typeIds;
                    arg3 = ((api.java.util.Iterator) arg4).next();
                    arg3 = bridge.Runtime.cast(arg3, api.java.lang.Integer.class);
                    iA3 = ((api.java.lang.Integer) arg3).intValue();
                    ((Object[]) arg1)[iA3] = arg2;
                    block = 5; continue;
                case 7:
                    arg3 = api.com.fasterxml.jackson.databind.util.TokenBuffer.$allocate();
                    ((api.com.fasterxml.jackson.databind.util.TokenBuffer) arg3).$init(arg1, arg2);
                    ((api.com.fasterxml.jackson.databind.util.TokenBuffer) arg3).copyCurrentStructure(arg1);
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.impl.ExternalTypeHandler) self)._tokens;
                    iA2 = ((api.java.lang.Integer) o0).intValue();
                    ((Object[]) arg1)[iA2] = arg3;
                case 8:
                    iA1 = ((api.java.util.Iterator) arg4).hasNext();
                    if (iA1 == 0) { block = 10; continue; }
                case 9:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.impl.ExternalTypeHandler) self)._tokens;
                    arg2 = ((api.java.util.Iterator) arg4).next();
                    arg2 = bridge.Runtime.cast(arg2, api.java.lang.Integer.class);
                    iA2 = ((api.java.lang.Integer) arg2).intValue();
                    ((Object[]) arg1)[iA2] = arg3;
                    block = 8; continue;
                case 10:
                    return i2;
                case 11:
                    o0 = bridge.Runtime.cast(o0, api.java.lang.Integer.class);
                    i0 = ((api.java.lang.Integer) o0).intValue();
                    o1 = ((api.com.fasterxml.jackson.databind.deser.impl.ExternalTypeHandler) self)._properties;
                    o1 = ((Object[]) o1)[i0];
                    iA3 = ((api.com.fasterxml.jackson.databind.deser.impl.ExternalTypeHandler$ExtTypedProperty) o1).hasTypePropertyName(arg3);
                    if (iA3 == 0) { block = 15; continue; }
                case 12:
                    arg3 = ((api.com.fasterxml.jackson.databind.deser.impl.ExternalTypeHandler) self)._typeIds;
                    o1 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).getText();
                    ((Object[]) arg3)[i0] = o1;
                    ((api.com.fasterxml.jackson.core.JsonParser) arg1).skipChildren();
                    if (arg4 == null) { block = 18; continue; }
                case 13:
                    arg3 = ((api.com.fasterxml.jackson.databind.deser.impl.ExternalTypeHandler) self)._tokens;
                    arg3 = ((Object[]) arg3)[i0];
                    if (arg3 == null) { block = 18; continue; }
                case 14:
                    block = 17; continue;
                case 15:
                    arg3 = api.com.fasterxml.jackson.databind.util.TokenBuffer.$allocate();
                    ((api.com.fasterxml.jackson.databind.util.TokenBuffer) arg3).$init(arg1, arg2);
                    ((api.com.fasterxml.jackson.databind.util.TokenBuffer) arg3).copyCurrentStructure(arg1);
                    o1 = ((api.com.fasterxml.jackson.databind.deser.impl.ExternalTypeHandler) self)._tokens;
                    ((Object[]) o1)[i0] = arg3;
                    if (arg4 == null) { block = 18; continue; }
                case 16:
                    arg3 = ((api.com.fasterxml.jackson.databind.deser.impl.ExternalTypeHandler) self)._typeIds;
                    arg3 = ((Object[]) arg3)[i0];
                    if (arg3 == null) { block = 18; continue; }
                case 17:
                    arg3 = ((api.com.fasterxml.jackson.databind.deser.impl.ExternalTypeHandler) self)._typeIds;
                    o8 = ((Object[]) arg3)[i0];
                    i1 = 0;
                    o1 = null;
                    ((Object[]) arg3)[i0] = o1;
                    o3 = self;
                    o4 = arg1;
                    o5 = arg2;
                    o6 = arg4;
                    i7 = i0;
                    ((api.com.fasterxml.jackson.databind.deser.impl.ExternalTypeHandler) o3)._deserializeAndSet(o4, o5, o6, i7, o8);
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.impl.ExternalTypeHandler) self)._tokens;
                    ((Object[]) arg1)[i0] = o1;
                case 18:
                    return i2;
            }
        }
    }

    /** handleTypePropertyValue(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;Ljava/lang/String;Ljava/lang/Object;)Z */
    public static int handleTypePropertyValue(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o9 = null;
        int i1 = 0, i2 = 0, i8 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.impl.ExternalTypeHandler) self)._nameToPropertyIndex;
                    o0 = ((api.java.util.Map) o0).get(arg3);
                    i1 = 0;
                    o1 = null;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return i1;
                case 2:
                    o9 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).getText();
                    i2 = (o0 instanceof api.java.util.List ? 1 : 0);
                    if (i2 == 0) { block = 8; continue; }
                case 3:
                    o0 = bridge.Runtime.cast(o0, api.java.util.List.class);
                    o0 = ((api.java.util.List) o0).iterator();
                case 4:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 7; continue; }
                case 5:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o2 = bridge.Runtime.cast(o2, api.java.lang.Integer.class);
                    i8 = ((api.java.lang.Integer) o2).intValue();
                    o2 = self;
                    o3 = arg1;
                    o4 = arg2;
                    o5 = arg3;
                    o6 = arg4;
                    o7 = o9;
                    i2 = ((api.com.fasterxml.jackson.databind.deser.impl.ExternalTypeHandler) o2)._handleTypePropertyValue(o3, o4, o5, o6, o7, i8);
                    if (i2 == 0) { block = 4; continue; }
                case 6:
                    i1 = 1;
                    block = 4; continue;
                case 7:
                    return i1;
                case 8:
                    o0 = bridge.Runtime.cast(o0, api.java.lang.Integer.class);
                    i8 = ((api.java.lang.Integer) o0).intValue();
                    o2 = self;
                    o3 = arg1;
                    o4 = arg2;
                    o5 = arg3;
                    o6 = arg4;
                    o7 = o9;
                    iA1 = ((api.com.fasterxml.jackson.databind.deser.impl.ExternalTypeHandler) o2)._handleTypePropertyValue(o3, o4, o5, o6, o7, i8);
                    return iA1;
            }
        }
    }

    /** start()Lcom/fasterxml/jackson/databind/deser/impl/ExternalTypeHandler; */
    public static Object start(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.databind.deser.impl.ExternalTypeHandler.$allocate();
        ((api.com.fasterxml.jackson.databind.deser.impl.ExternalTypeHandler) o0).$init(self);
        return o0;
    }
}
