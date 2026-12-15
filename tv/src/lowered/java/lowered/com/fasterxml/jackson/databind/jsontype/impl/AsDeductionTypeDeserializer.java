package lowered.com.fasterxml.jackson.databind.jsontype.impl;

/** AsDeductionTypeDeserializer.java (com.fasterxml.jackson.databind.jsontype.impl.AsDeductionTypeDeserializer) */
public final class AsDeductionTypeDeserializer {
    public static final long serialVersionUID = 1L;
    /** Ljava/util/Map; */
    public Object fieldBitIndex;
    /** Ljava/util/Map; */
    public Object subtypeFingerprints;

    /** <init>(Lcom/fasterxml/jackson/databind/JavaType;Lcom/fasterxml/jackson/databind/jsontype/TypeIdResolver;Lcom/fasterxml/jackson/databind/JavaType;Lcom/fasterxml/jackson/databind/DeserializationConfig;Ljava/util/Collection;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i3 = 0, i4 = 0;
        i3 = 0;
        o3 = null;
        i4 = 0;
        o4 = null;
        o0 = self;
        o1 = arg1;
        o2 = arg2;
        o5 = arg3;
        ((api.com.fasterxml.jackson.databind.jsontype.impl.AsPropertyTypeDeserializer) o0).$init(o1, o2, o3, i4, o5);
        arg1 = api.java.util.HashMap.$allocate();
        ((api.java.util.HashMap) arg1).$init();
        ((api.com.fasterxml.jackson.databind.jsontype.impl.AsDeductionTypeDeserializer) self).fieldBitIndex = arg1;
        arg1 = ((api.com.fasterxml.jackson.databind.jsontype.impl.AsDeductionTypeDeserializer) self).buildFingerprints(arg4, arg5);
        ((api.com.fasterxml.jackson.databind.jsontype.impl.AsDeductionTypeDeserializer) self).subtypeFingerprints = arg1;
        return;
    }

    /** <init>(Lcom/fasterxml/jackson/databind/jsontype/impl/AsDeductionTypeDeserializer;Lcom/fasterxml/jackson/databind/BeanProperty;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.com.fasterxml.jackson.databind.jsontype.impl.AsPropertyTypeDeserializer) self).$init(arg1, arg2);
        arg2 = ((api.com.fasterxml.jackson.databind.jsontype.impl.AsDeductionTypeDeserializer) arg1).fieldBitIndex;
        ((api.com.fasterxml.jackson.databind.jsontype.impl.AsDeductionTypeDeserializer) self).fieldBitIndex = arg2;
        arg1 = ((api.com.fasterxml.jackson.databind.jsontype.impl.AsDeductionTypeDeserializer) arg1).subtypeFingerprints;
        ((api.com.fasterxml.jackson.databind.jsontype.impl.AsDeductionTypeDeserializer) self).subtypeFingerprints = arg1;
        return;
    }

    /** prune(Ljava/util/List;I)V */
    public static void prune(Object arg1, int arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.java.util.List) arg1).iterator();
                case 1:
                    i0 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i0 == 0) { block = 4; continue; }
                case 2:
                    o0 = ((api.java.util.Iterator) arg1).next();
                    o0 = bridge.Runtime.cast(o0, api.java.util.BitSet.class);
                    i0 = ((api.java.util.BitSet) o0).get(arg2);
                    if (i0 != 0) { block = 1; continue; }
                case 3:
                    ((api.java.util.Iterator) arg1).remove();
                    block = 1; continue;
                case 4:
                    return;
            }
        }
    }

    /** buildFingerprints(Lcom/fasterxml/jackson/databind/DeserializationConfig;Ljava/util/Collection;)Ljava/util/Map; */
    public static Object buildFingerprints(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null;
        int i0 = 0, i2 = 0, i3 = 0, i6 = 0, i9 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.fasterxml.jackson.databind.MapperFeature.ACCEPT_CASE_INSENSITIVE_PROPERTIES;
                    i0 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) arg1).isEnabled(o0);
                    o1 = api.java.util.HashMap.$allocate();
                    ((api.java.util.HashMap) o1).$init();
                    arg2 = ((api.java.util.Collection) arg2).iterator();
                    i2 = 0;
                    o2 = null;
                case 1:
                    i3 = ((api.java.util.Iterator) arg2).hasNext();
                    if (i3 == 0) { block = 12; continue; }
                case 2:
                    o3 = ((api.java.util.Iterator) arg2).next();
                    o3 = bridge.Runtime.cast(o3, api.com.fasterxml.jackson.databind.jsontype.NamedType.class);
                    o4 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) arg1).getTypeFactory();
                    o5 = ((api.com.fasterxml.jackson.databind.jsontype.NamedType) o3).getType();
                    o4 = ((api.com.fasterxml.jackson.databind.type.TypeFactory) o4).constructType(o5);
                    o4 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) arg1).introspect(o4);
                    o4 = ((api.com.fasterxml.jackson.databind.BeanDescription) o4).findProperties();
                    o5 = api.java.util.BitSet.$allocate();
                    i6 = ((api.java.util.List) o4).size();
                    i6 = i6 + i2;
                    ((api.java.util.BitSet) o5).$init(i6);
                    o4 = ((api.java.util.List) o4).iterator();
                case 3:
                    i6 = ((api.java.util.Iterator) o4).hasNext();
                    if (i6 == 0) { block = 9; continue; }
                case 4:
                    o6 = ((api.java.util.Iterator) o4).next();
                    o6 = bridge.Runtime.cast(o6, api.com.fasterxml.jackson.databind.introspect.BeanPropertyDefinition.class);
                    o6 = ((api.com.fasterxml.jackson.databind.introspect.BeanPropertyDefinition) o6).getName();
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    o6 = ((api.java.lang.String) o6).toLowerCase();
                case 6:
                    o7 = ((api.com.fasterxml.jackson.databind.jsontype.impl.AsDeductionTypeDeserializer) self).fieldBitIndex;
                    o7 = ((api.java.util.Map) o7).get(o6);
                    o7 = bridge.Runtime.cast(o7, api.java.lang.Integer.class);
                    if (o7 != null) { block = 8; continue; }
                case 7:
                    o7 = api.java.lang.Integer.valueOf(i2);
                    o8 = ((api.com.fasterxml.jackson.databind.jsontype.impl.AsDeductionTypeDeserializer) self).fieldBitIndex;
                    i9 = i2 + 1;
                    o2 = api.java.lang.Integer.valueOf(i2);
                    ((api.java.util.Map) o8).put(o6, o2);
                    i2 = i9;
                case 8:
                    i6 = ((api.java.lang.Integer) o7).intValue();
                    ((api.java.util.BitSet) o5).set(i6);
                    block = 3; continue;
                case 9:
                    o4 = ((api.com.fasterxml.jackson.databind.jsontype.NamedType) o3).getType();
                    o4 = ((api.java.lang.Class) o4).getName();
                    o4 = ((api.java.util.Map) o1).put(o5, o4);
                    o4 = bridge.Runtime.cast(o4, api.java.lang.String.class);
                    if (o4 != null) { block = 11; continue; }
                case 10:
                    block = 1; continue;
                case 11:
                    arg1 = api.java.lang.IllegalStateException.$allocate();
                    arg2 = ((api.com.fasterxml.jackson.databind.jsontype.NamedType) o3).getType();
                    arg2 = ((api.java.lang.Class) arg2).getName();
                    arg2 = new api.java.lang.Object[] {(api.java.lang.Object) o4, (api.java.lang.Object) arg2};
                    o0 = "Subtypes %s and %s have the same signature and cannot be uniquely deduced.";
                    arg2 = api.java.lang.String.format(o0, arg2);
                    ((api.java.lang.IllegalStateException) arg1).$init(arg2);
                    throw (Throwable) arg1;
                case 12:
                    return o1;
            }
        }
    }

    /** deserializeTypedFromObject(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;)Ljava/lang/Object; */
    public static Object deserializeTypedFromObject(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).currentToken();
                    o1 = api.com.fasterxml.jackson.core.JsonToken.START_OBJECT;
                    if (o0 != o1) { block = 10; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).nextToken();
                    o1 = api.java.util.LinkedList.$allocate();
                    o2 = ((api.com.fasterxml.jackson.databind.jsontype.impl.AsDeductionTypeDeserializer) self).subtypeFingerprints;
                    o2 = ((api.java.util.Map) o2).keySet();
                    ((api.java.util.LinkedList) o1).$init(o2);
                    o2 = api.com.fasterxml.jackson.databind.util.TokenBuffer.$allocate();
                    ((api.com.fasterxml.jackson.databind.util.TokenBuffer) o2).$init(arg1, arg2);
                    o3 = api.com.fasterxml.jackson.databind.MapperFeature.ACCEPT_CASE_INSENSITIVE_PROPERTIES;
                    i3 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).isEnabled(o3);
                case 2:
                    o4 = api.com.fasterxml.jackson.core.JsonToken.FIELD_NAME;
                    if (o0 != o4) { block = 9; continue; }
                case 3:
                    o0 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).currentName();
                    if (i3 == 0) { block = 5; continue; }
                case 4:
                    o0 = ((api.java.lang.String) o0).toLowerCase();
                case 5:
                    ((api.com.fasterxml.jackson.databind.util.TokenBuffer) o2).copyCurrentStructure(arg1);
                    o4 = ((api.com.fasterxml.jackson.databind.jsontype.impl.AsDeductionTypeDeserializer) self).fieldBitIndex;
                    o0 = ((api.java.util.Map) o4).get(o0);
                    o0 = bridge.Runtime.cast(o0, api.java.lang.Integer.class);
                    if (o0 == null) { block = 8; continue; }
                case 6:
                    i0 = ((api.java.lang.Integer) o0).intValue();
                    api.com.fasterxml.jackson.databind.jsontype.impl.AsDeductionTypeDeserializer.prune(o1, i0);
                    i0 = ((api.java.util.List) o1).size();
                    i4 = 1;
                    if (i0 != i4) { block = 8; continue; }
                case 7:
                    o0 = ((api.com.fasterxml.jackson.databind.jsontype.impl.AsDeductionTypeDeserializer) self).subtypeFingerprints;
                    i3 = 0;
                    o3 = null;
                    o1 = ((api.java.util.List) o1).get(i3);
                    o0 = ((api.java.util.Map) o0).get(o1);
                    o0 = bridge.Runtime.cast(o0, api.java.lang.String.class);
                    arg1 = ((api.com.fasterxml.jackson.databind.jsontype.impl.AsPropertyTypeDeserializer) self)._deserializeTypedForId(arg1, arg2, o2, o0);
                    return arg1;
                case 8:
                    o0 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).nextToken();
                    block = 2; continue;
                case 9:
                    arg2 = api.com.fasterxml.jackson.databind.exc.InvalidTypeIdException.$allocate();
                    o0 = ((api.com.fasterxml.jackson.databind.jsontype.impl.TypeDeserializerBase) self)._baseType;
                    o0 = api.com.fasterxml.jackson.databind.util.ClassUtil.getTypeDescription(o0);
                    i1 = ((api.java.util.List) o1).size();
                    o1 = api.java.lang.Integer.valueOf(i1);
                    o0 = new api.java.lang.Object[] {(api.java.lang.Object) o0, (api.java.lang.Object) o1};
                    o1 = "Cannot deduce unique subtype of %s (%d candidates match)";
                    o0 = api.java.lang.String.format(o1, o0);
                    o1 = ((api.com.fasterxml.jackson.databind.jsontype.impl.TypeDeserializerBase) self)._baseType;
                    o2 = "DEDUCED";
                    ((api.com.fasterxml.jackson.databind.exc.InvalidTypeIdException) arg2).$init(arg1, o0, o1, o2);
                    throw (Throwable) arg2;
                case 10:
                    i0 = 0;
                    o0 = null;
                    arg1 = ((api.com.fasterxml.jackson.databind.jsontype.impl.AsPropertyTypeDeserializer) self)._deserializeTypedUsingDefaultImpl(arg1, arg2, o0);
                    return arg1;
            }
        }
    }

    /** forProperty(Lcom/fasterxml/jackson/databind/BeanProperty;)Lcom/fasterxml/jackson/databind/jsontype/TypeDeserializer; */
    public static Object forProperty(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.jsontype.impl.TypeDeserializerBase) self)._property;
                    if (arg1 != o0) { block = 2; continue; }
                case 1:
                    o0 = self;
                    block = 3; continue;
                case 2:
                    o0 = api.com.fasterxml.jackson.databind.jsontype.impl.AsDeductionTypeDeserializer.$allocate();
                    ((api.com.fasterxml.jackson.databind.jsontype.impl.AsDeductionTypeDeserializer) o0).$init(self, arg1);
                case 3:
                    return o0;
            }
        }
    }

    /** getTypeInclusion()Lcom/fasterxml/jackson/annotation/JsonTypeInfo$As; */
    public static Object getTypeInclusion(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return o0;
    }
}
