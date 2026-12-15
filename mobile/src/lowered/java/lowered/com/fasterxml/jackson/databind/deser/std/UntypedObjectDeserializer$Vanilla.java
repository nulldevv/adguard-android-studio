package lowered.com.fasterxml.jackson.databind.deser.std;

/** UntypedObjectDeserializer.java (com.fasterxml.jackson.databind.deser.std.UntypedObjectDeserializer$Vanilla) */
public final class UntypedObjectDeserializer$Vanilla {
    public static final long serialVersionUID = 1L;
    /** Lcom/fasterxml/jackson/databind/deser/std/UntypedObjectDeserializer$Vanilla; */
    public static Object std;
    public boolean _nonMerging;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.databind.deser.std.UntypedObjectDeserializer$Vanilla.$allocate();
        ((api.com.fasterxml.jackson.databind.deser.std.UntypedObjectDeserializer$Vanilla) o0).$init();
        api.com.fasterxml.jackson.databind.deser.std.UntypedObjectDeserializer$Vanilla.std = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.com.fasterxml.jackson.databind.deser.std.UntypedObjectDeserializer$Vanilla) self).$init(i0);
        return;
    }

    /** <init>(Z)V */
    public static void initialize$2(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = api.java.lang.Object.class;
        ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self).$init$2(o0);
        ((api.com.fasterxml.jackson.databind.deser.std.UntypedObjectDeserializer$Vanilla) self)._nonMerging = arg1;
        return;
    }

    /** _squashDups(Ljava/util/Map;Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V */
    public static void _squashDups(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg3 instanceof api.java.util.List ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = arg3;
                    o0 = bridge.Runtime.cast(o0, api.java.util.List.class);
                    ((api.java.util.List) o0).add(arg4);
                    ((api.java.util.Map) arg1).put(arg2, arg3);
                    block = 3; continue;
                case 2:
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    ((api.java.util.ArrayList) o0).add(arg3);
                    ((api.java.util.ArrayList) o0).add(arg4);
                    ((api.java.util.Map) arg1).put(arg2, o0);
                case 3:
                    return;
            }
        }
    }

    /** instance(Z)Lcom/fasterxml/jackson/databind/deser/std/UntypedObjectDeserializer$Vanilla; */
    public static Object instance(int arg1) throws Throwable {
        Object oA0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == 0) { block = 2; continue; }
                case 1:
                    oA0 = api.com.fasterxml.jackson.databind.deser.std.UntypedObjectDeserializer$Vanilla.$allocate();
                    i0 = 1;
                    ((api.com.fasterxml.jackson.databind.deser.std.UntypedObjectDeserializer$Vanilla) oA0).$init(i0);
                    return oA0;
                case 2:
                    oA0 = api.com.fasterxml.jackson.databind.deser.std.UntypedObjectDeserializer$Vanilla.std;
                    return oA0;
            }
        }
    }

    /** _mapObjectWithDups(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;Ljava/util/Map;Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object; */
    public static Object _mapObjectWithDups(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6, Object arg7) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.fasterxml.jackson.core.StreamReadCapability.DUPLICATE_PROPERTIES;
                    i0 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).isEnabled$3(o0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    ((api.com.fasterxml.jackson.databind.deser.std.UntypedObjectDeserializer$Vanilla) self)._squashDups(arg3, arg4, arg5, arg6);
                case 2:
                    if (arg7 == null) { block = 7; continue; }
                case 3:
                    ((api.com.fasterxml.jackson.core.JsonParser) arg1).nextToken();
                    arg5 = ((api.com.fasterxml.jackson.databind.deser.std.UntypedObjectDeserializer$Vanilla) self).deserialize(arg1, arg2);
                    arg6 = ((api.java.util.Map) arg3).put(arg7, arg5);
                    if (arg6 == null) { block = 6; continue; }
                case 4:
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    ((api.com.fasterxml.jackson.databind.deser.std.UntypedObjectDeserializer$Vanilla) self)._squashDups(arg3, arg4, arg6, arg5);
                case 6:
                    arg7 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).nextFieldName();
                    block = 2; continue;
                case 7:
                    return arg3;
            }
        }
    }

    /** deserialize(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;)Ljava/lang/Object; */
    public static Object deserialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o2 = null;
        int i0 = 0, i1 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).currentTokenId();
                    i1 = 2;
                    switch (i0) {
                        case 1: block = 21; continue;
                        case 2: block = 20; continue;
                        case 3: block = 13; continue;
                        case 4: block = 1; continue;
                        case 5: block = 23; continue;
                        case 6: block = 12; continue;
                        case 7: block = 9; continue;
                        case 8: block = 6; continue;
                        case 9: block = 5; continue;
                        case 10: block = 4; continue;
                        case 11: block = 3; continue;
                        case 12: block = 2; continue;
                    }
                case 1:
                    o0 = api.java.lang.Object.class;
                    arg1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).handleUnexpectedToken$2(o0, arg1);
                    return arg1;
                case 2:
                    arg1 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).getEmbeddedObject();
                    return arg1;
                case 3:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
                case 4:
                    arg1 = api.java.lang.Boolean.FALSE;
                    return arg1;
                case 5:
                    arg1 = api.java.lang.Boolean.TRUE;
                    return arg1;
                case 6:
                    o0 = api.com.fasterxml.jackson.databind.DeserializationFeature.USE_BIG_DECIMAL_FOR_FLOATS;
                    iA2 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).isEnabled$2(o0);
                    if (iA2 == 0) { block = 8; continue; }
                case 7:
                    arg1 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).getDecimalValue();
                    return arg1;
                case 8:
                    arg1 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).getNumberValue();
                    return arg1;
                case 9:
                    i0 = api.com.fasterxml.jackson.databind.deser.std.StdDeserializer.F_MASK_INT_COERCIONS;
                    i0 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).hasSomeOfFeatures(i0);
                    if (i0 == 0) { block = 11; continue; }
                case 10:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self)._coerceIntegral(arg1, arg2);
                    return arg1;
                case 11:
                    arg1 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).getNumberValue();
                    return arg1;
                case 12:
                    arg1 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).getText();
                    return arg1;
                case 13:
                    o0 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).nextToken();
                    o2 = api.com.fasterxml.jackson.core.JsonToken.END_ARRAY;
                    if (o0 != o2) { block = 17; continue; }
                case 14:
                    arg1 = api.com.fasterxml.jackson.databind.DeserializationFeature.USE_JAVA_ARRAY_FOR_JSON_ARRAY;
                    iA1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).isEnabled$2(arg1);
                    if (iA1 == 0) { block = 16; continue; }
                case 15:
                    arg1 = api.com.fasterxml.jackson.databind.deser.std.UntypedObjectDeserializer.NO_OBJECTS;
                    return arg1;
                case 16:
                    arg1 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) arg1).$init(i1);
                    return arg1;
                case 17:
                    o0 = api.com.fasterxml.jackson.databind.DeserializationFeature.USE_JAVA_ARRAY_FOR_JSON_ARRAY;
                    i0 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).isEnabled$2(o0);
                    if (i0 == 0) { block = 19; continue; }
                case 18:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.std.UntypedObjectDeserializer$Vanilla) self).mapArrayToArray(arg1, arg2);
                    return arg1;
                case 19:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.std.UntypedObjectDeserializer$Vanilla) self).mapArray(arg1, arg2);
                    return arg1;
                case 20:
                    arg1 = api.java.util.LinkedHashMap.$allocate();
                    ((api.java.util.LinkedHashMap) arg1).$init(i1);
                    return arg1;
                case 21:
                    o0 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).nextToken();
                    o2 = api.com.fasterxml.jackson.core.JsonToken.END_OBJECT;
                    if (o0 != o2) { block = 23; continue; }
                case 22:
                    arg1 = api.java.util.LinkedHashMap.$allocate();
                    ((api.java.util.LinkedHashMap) arg1).$init(i1);
                    return arg1;
                case 23:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.std.UntypedObjectDeserializer$Vanilla) self).mapObject(arg1, arg2);
                    return arg1;
            }
        }
    }

    /** deserialize(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object deserialize$2(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.databind.deser.std.UntypedObjectDeserializer$Vanilla) self)._nonMerging;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.std.UntypedObjectDeserializer$Vanilla) self).deserialize(arg1, arg2);
                    return arg1;
                case 2:
                    i0 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).currentTokenId();
                    i1 = 1;
                    if (i0 == i1) { block = 14; continue; }
                case 3:
                    i1 = 2;
                    if (i0 == i1) { block = 13; continue; }
                case 4:
                    i1 = 3;
                    if (i0 == i1) { block = 8; continue; }
                case 5:
                    i1 = 4;
                    if (i0 == i1) { block = 13; continue; }
                case 6:
                    i1 = 5;
                    if (i0 == i1) { block = 16; continue; }
                case 7:
                    block = 25; continue;
                case 8:
                    o0 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).nextToken();
                    o1 = api.com.fasterxml.jackson.core.JsonToken.END_ARRAY;
                    if (o0 != o1) { block = 10; continue; }
                case 9:
                    return arg3;
                case 10:
                    i0 = (arg3 instanceof api.java.util.Collection ? 1 : 0);
                    if (i0 == 0) { block = 25; continue; }
                case 11:
                    o0 = arg3;
                    o0 = bridge.Runtime.cast(o0, api.java.util.Collection.class);
                case 12:
                    o1 = ((api.com.fasterxml.jackson.databind.deser.std.UntypedObjectDeserializer$Vanilla) self).deserialize(arg1, arg2);
                    ((api.java.util.Collection) o0).add(o1);
                    o1 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).nextToken();
                    o2 = api.com.fasterxml.jackson.core.JsonToken.END_ARRAY;
                    if (o1 != o2) { block = 12; continue; }
                case 13:
                    return arg3;
                case 14:
                    o0 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).nextToken();
                    o1 = api.com.fasterxml.jackson.core.JsonToken.END_OBJECT;
                    if (o0 != o1) { block = 16; continue; }
                case 15:
                    return arg3;
                case 16:
                    i0 = (arg3 instanceof api.java.util.Map ? 1 : 0);
                    if (i0 == 0) { block = 25; continue; }
                case 17:
                    o0 = arg3;
                    o0 = bridge.Runtime.cast(o0, api.java.util.Map.class);
                    o1 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).currentName();
                case 18:
                    ((api.com.fasterxml.jackson.core.JsonParser) arg1).nextToken();
                    o2 = ((api.java.util.Map) o0).get(o1);
                    if (o2 == null) { block = 20; continue; }
                case 19:
                    o3 = ((api.com.fasterxml.jackson.databind.deser.std.UntypedObjectDeserializer$Vanilla) self).deserialize(arg1, arg2, o2);
                    block = 21; continue;
                case 20:
                    o3 = ((api.com.fasterxml.jackson.databind.deser.std.UntypedObjectDeserializer$Vanilla) self).deserialize(arg1, arg2);
                case 21:
                    if (o3 == o2) { block = 23; continue; }
                case 22:
                    ((api.java.util.Map) o0).put(o1, o3);
                case 23:
                    o1 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).nextFieldName();
                    if (o1 != null) { block = 18; continue; }
                case 24:
                    return arg3;
                case 25:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.std.UntypedObjectDeserializer$Vanilla) self).deserialize(arg1, arg2);
                    return arg1;
            }
        }
    }

    /** deserializeWithType(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;Lcom/fasterxml/jackson/databind/jsontype/TypeDeserializer;)Ljava/lang/Object; */
    public static Object deserializeWithType(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        int i0 = 0, i1 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).currentTokenId();
                    i1 = 1;
                    if (i0 == i1) { block = 15; continue; }
                case 1:
                    i1 = 3;
                    if (i0 == i1) { block = 15; continue; }
                case 2:
                    switch (i0) {
                        case 5: block = 15; continue;
                        case 6: block = 14; continue;
                        case 7: block = 11; continue;
                        case 8: block = 8; continue;
                        case 9: block = 7; continue;
                        case 10: block = 6; continue;
                        case 11: block = 5; continue;
                        case 12: block = 4; continue;
                    }
                case 3:
                    arg3 = api.java.lang.Object.class;
                    arg1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).handleUnexpectedToken$2(arg3, arg1);
                    return arg1;
                case 4:
                    arg1 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).getEmbeddedObject();
                    return arg1;
                case 5:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
                case 6:
                    arg1 = api.java.lang.Boolean.FALSE;
                    return arg1;
                case 7:
                    arg1 = api.java.lang.Boolean.TRUE;
                    return arg1;
                case 8:
                    arg3 = api.com.fasterxml.jackson.databind.DeserializationFeature.USE_BIG_DECIMAL_FOR_FLOATS;
                    iA2 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).isEnabled$2(arg3);
                    if (iA2 == 0) { block = 10; continue; }
                case 9:
                    arg1 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).getDecimalValue();
                    return arg1;
                case 10:
                    arg1 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).getNumberValue();
                    return arg1;
                case 11:
                    arg3 = api.com.fasterxml.jackson.databind.DeserializationFeature.USE_BIG_INTEGER_FOR_INTS;
                    iA2 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).isEnabled$2(arg3);
                    if (iA2 == 0) { block = 13; continue; }
                case 12:
                    arg1 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).getBigIntegerValue();
                    return arg1;
                case 13:
                    arg1 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).getNumberValue();
                    return arg1;
                case 14:
                    arg1 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).getText();
                    return arg1;
                case 15:
                    arg1 = ((api.com.fasterxml.jackson.databind.jsontype.TypeDeserializer) arg3).deserializeTypedFromAny(arg1, arg2);
                    return arg1;
            }
        }
    }

    /** logicalType()Lcom/fasterxml/jackson/databind/type/LogicalType; */
    public static Object logicalType(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.databind.type.LogicalType.Untyped;
        return o0;
    }

    /** mapArray(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;)Ljava/lang/Object; */
    public static Object mapArray(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o5 = null, o6 = null;
        int i0 = 0, i1 = 0, i3 = 0, i5 = 0, i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.UntypedObjectDeserializer$Vanilla) self).deserialize(arg1, arg2);
                    o1 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).nextToken();
                    o2 = api.com.fasterxml.jackson.core.JsonToken.END_ARRAY;
                    i3 = 2;
                    if (o1 != o2) { block = 2; continue; }
                case 1:
                    arg1 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) arg1).$init(i3);
                    ((api.java.util.ArrayList) arg1).add(o0);
                    return arg1;
                case 2:
                    o1 = ((api.com.fasterxml.jackson.databind.deser.std.UntypedObjectDeserializer$Vanilla) self).deserialize(arg1, arg2);
                    o4 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).nextToken();
                    if (o4 != o2) { block = 4; continue; }
                case 3:
                    arg1 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) arg1).$init(i3);
                    ((api.java.util.ArrayList) arg1).add(o0);
                    ((api.java.util.ArrayList) arg1).add(o1);
                    return arg1;
                case 4:
                    o2 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).leaseObjectBuffer();
                    o4 = ((api.com.fasterxml.jackson.databind.util.ObjectBuffer) o2).resetAndStart();
                    i5 = 0;
                    o5 = null;
                    ((Object[]) o4)[i5] = o0;
                    i0 = 1;
                    ((Object[]) o4)[i0] = o1;
                    i1 = i3;
                case 5:
                    o6 = ((api.com.fasterxml.jackson.databind.deser.std.UntypedObjectDeserializer$Vanilla) self).deserialize(arg1, arg2);
                    i3 = i3 + i0;
                    i7 = java.lang.reflect.Array.getLength(o4);
                    if (i1 < i7) { block = 7; continue; }
                case 6:
                    o1 = ((api.com.fasterxml.jackson.databind.util.ObjectBuffer) o2).appendCompletedChunk(o4);
                    o4 = o1;
                    i1 = i5;
                case 7:
                    i7 = i1 + 1;
                    ((Object[]) o4)[i1] = o6;
                    o1 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).nextToken();
                    o6 = api.com.fasterxml.jackson.core.JsonToken.END_ARRAY;
                    if (o1 != o6) { block = 9; continue; }
                case 8:
                    arg1 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) arg1).$init(i3);
                    ((api.com.fasterxml.jackson.databind.util.ObjectBuffer) o2).completeAndClearBuffer$2(o4, i7, arg1);
                    return arg1;
                case 9:
                    i1 = i7;
                    block = 5; continue;
            }
        }
    }

    /** mapArrayToArray(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;)[Ljava/lang/Object; */
    public static Object mapArrayToArray(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i2 = 0, i3 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).leaseObjectBuffer();
                    o1 = ((api.com.fasterxml.jackson.databind.util.ObjectBuffer) o0).resetAndStart();
                    i2 = 0;
                    o2 = null;
                    i3 = i2;
                case 1:
                    o4 = ((api.com.fasterxml.jackson.databind.deser.std.UntypedObjectDeserializer$Vanilla) self).deserialize(arg1, arg2);
                    i5 = java.lang.reflect.Array.getLength(o1);
                    if (i3 < i5) { block = 3; continue; }
                case 2:
                    o1 = ((api.com.fasterxml.jackson.databind.util.ObjectBuffer) o0).appendCompletedChunk(o1);
                    i3 = i2;
                case 3:
                    i5 = i3 + 1;
                    ((Object[]) o1)[i3] = o4;
                    o3 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).nextToken();
                    o4 = api.com.fasterxml.jackson.core.JsonToken.END_ARRAY;
                    if (o3 != o4) { block = 5; continue; }
                case 4:
                    arg1 = ((api.com.fasterxml.jackson.databind.util.ObjectBuffer) o0).completeAndClearBuffer(o1, i5);
                    return arg1;
                case 5:
                    i3 = i5;
                    block = 1; continue;
            }
        }
    }

    /** mapObject(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;)Ljava/lang/Object; */
    public static Object mapObject(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o4 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).getText();
                    ((api.com.fasterxml.jackson.core.JsonParser) arg1).nextToken();
                    o5 = ((api.com.fasterxml.jackson.databind.deser.std.UntypedObjectDeserializer$Vanilla) self).deserialize(arg1, arg2);
                    o0 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).nextFieldName();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    arg1 = api.java.util.LinkedHashMap.$allocate();
                    iA2 = 2;
                    ((api.java.util.LinkedHashMap) arg1).$init(iA2);
                    ((api.java.util.AbstractMap) arg1).put(o4, o5);
                    return arg1;
                case 2:
                    ((api.com.fasterxml.jackson.core.JsonParser) arg1).nextToken();
                    o6 = ((api.com.fasterxml.jackson.databind.deser.std.UntypedObjectDeserializer$Vanilla) self).deserialize(arg1, arg2);
                    o7 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).nextFieldName();
                    if (o7 != null) { block = 6; continue; }
                case 3:
                    o3 = api.java.util.LinkedHashMap.$allocate();
                    i1 = 4;
                    ((api.java.util.LinkedHashMap) o3).$init(i1);
                    ((api.java.util.AbstractMap) o3).put(o4, o5);
                    o0 = ((api.java.util.AbstractMap) o3).put(o0, o6);
                    if (o0 == null) { block = 5; continue; }
                case 4:
                    o0 = self;
                    o1 = arg1;
                    o2 = arg2;
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.std.UntypedObjectDeserializer$Vanilla) o0)._mapObjectWithDups(o1, o2, o3, o4, o5, o6, o7);
                    return arg1;
                case 5:
                    return o3;
                case 6:
                    o3 = api.java.util.LinkedHashMap.$allocate();
                    ((api.java.util.LinkedHashMap) o3).$init();
                    ((api.java.util.AbstractMap) o3).put(o4, o5);
                    o0 = ((api.java.util.AbstractMap) o3).put(o0, o6);
                    if (o0 == null) { block = 8; continue; }
                case 7:
                    o0 = self;
                    o1 = arg1;
                    o2 = arg2;
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.std.UntypedObjectDeserializer$Vanilla) o0)._mapObjectWithDups(o1, o2, o3, o4, o5, o6, o7);
                    return arg1;
                case 8:
                    o4 = o7;
                case 9:
                    ((api.com.fasterxml.jackson.core.JsonParser) arg1).nextToken();
                    o6 = ((api.com.fasterxml.jackson.databind.deser.std.UntypedObjectDeserializer$Vanilla) self).deserialize(arg1, arg2);
                    o5 = ((api.java.util.AbstractMap) o3).put(o4, o6);
                    if (o5 == null) { block = 11; continue; }
                case 10:
                    o7 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).nextFieldName();
                    o0 = self;
                    o1 = arg1;
                    o2 = arg2;
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.std.UntypedObjectDeserializer$Vanilla) o0)._mapObjectWithDups(o1, o2, o3, o4, o5, o6, o7);
                    return arg1;
                case 11:
                    o4 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).nextFieldName();
                    if (o4 != null) { block = 9; continue; }
                case 12:
                    return o3;
            }
        }
    }

    /** supportsUpdate(Lcom/fasterxml/jackson/databind/DeserializationConfig;)Ljava/lang/Boolean; */
    public static Object supportsUpdate(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA1 = ((api.com.fasterxml.jackson.databind.deser.std.UntypedObjectDeserializer$Vanilla) self)._nonMerging;
                    if (iA1 == 0) { block = 2; continue; }
                case 1:
                    arg1 = api.java.lang.Boolean.FALSE;
                    block = 3; continue;
                case 2:
                    iA1 = 0;
                    arg1 = null;
                case 3:
                    return arg1;
            }
        }
    }
}
