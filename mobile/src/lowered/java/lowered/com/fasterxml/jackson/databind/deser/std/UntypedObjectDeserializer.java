package lowered.com.fasterxml.jackson.databind.deser.std;

/** UntypedObjectDeserializer.java (com.fasterxml.jackson.databind.deser.std.UntypedObjectDeserializer) */
public final class UntypedObjectDeserializer {
    /** [Ljava/lang/Object; */
    public static Object[] NO_OBJECTS;
    public static final long serialVersionUID = 1L;
    /** Lcom/fasterxml/jackson/databind/JsonDeserializer; */
    public Object _listDeserializer;
    /** Lcom/fasterxml/jackson/databind/JavaType; */
    public Object _listType;
    /** Lcom/fasterxml/jackson/databind/JsonDeserializer; */
    public Object _mapDeserializer;
    /** Lcom/fasterxml/jackson/databind/JavaType; */
    public Object _mapType;
    public boolean _nonMerging;
    /** Lcom/fasterxml/jackson/databind/JsonDeserializer; */
    public Object _numberDeserializer;
    /** Lcom/fasterxml/jackson/databind/JsonDeserializer; */
    public Object _stringDeserializer;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        o0 = new api.java.lang.Object[i0];
        api.com.fasterxml.jackson.databind.deser.std.UntypedObjectDeserializer.NO_OBJECTS = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.com.fasterxml.jackson.databind.deser.std.UntypedObjectDeserializer) self).$init(o0, o0);
        return;
    }

    /** <init>(Lcom/fasterxml/jackson/databind/JavaType;Lcom/fasterxml/jackson/databind/JavaType;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = api.java.lang.Object.class;
        ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self).$init$2(o0);
        ((api.com.fasterxml.jackson.databind.deser.std.UntypedObjectDeserializer) self)._listType = arg1;
        ((api.com.fasterxml.jackson.databind.deser.std.UntypedObjectDeserializer) self)._mapType = arg2;
        iA1 = 0;
        arg1 = null;
        ((api.com.fasterxml.jackson.databind.deser.std.UntypedObjectDeserializer) self)._nonMerging = iA1;
        return;
    }

    /** <init>(Lcom/fasterxml/jackson/databind/deser/std/UntypedObjectDeserializer;Lcom/fasterxml/jackson/databind/JsonDeserializer;Lcom/fasterxml/jackson/databind/JsonDeserializer;Lcom/fasterxml/jackson/databind/JsonDeserializer;Lcom/fasterxml/jackson/databind/JsonDeserializer;)V */
    public static void initialize$3(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = api.java.lang.Object.class;
        ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self).$init$2(o0);
        ((api.com.fasterxml.jackson.databind.deser.std.UntypedObjectDeserializer) self)._mapDeserializer = arg2;
        ((api.com.fasterxml.jackson.databind.deser.std.UntypedObjectDeserializer) self)._listDeserializer = arg3;
        ((api.com.fasterxml.jackson.databind.deser.std.UntypedObjectDeserializer) self)._stringDeserializer = arg4;
        ((api.com.fasterxml.jackson.databind.deser.std.UntypedObjectDeserializer) self)._numberDeserializer = arg5;
        arg2 = ((api.com.fasterxml.jackson.databind.deser.std.UntypedObjectDeserializer) arg1)._listType;
        ((api.com.fasterxml.jackson.databind.deser.std.UntypedObjectDeserializer) self)._listType = arg2;
        arg2 = ((api.com.fasterxml.jackson.databind.deser.std.UntypedObjectDeserializer) arg1)._mapType;
        ((api.com.fasterxml.jackson.databind.deser.std.UntypedObjectDeserializer) self)._mapType = arg2;
        iA1 = ((api.com.fasterxml.jackson.databind.deser.std.UntypedObjectDeserializer) arg1)._nonMerging;
        ((api.com.fasterxml.jackson.databind.deser.std.UntypedObjectDeserializer) self)._nonMerging = iA1;
        return;
    }

    /** <init>(Lcom/fasterxml/jackson/databind/deser/std/UntypedObjectDeserializer;Z)V */
    public static void initialize$4(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null;
        o0 = api.java.lang.Object.class;
        ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self).$init$2(o0);
        o0 = ((api.com.fasterxml.jackson.databind.deser.std.UntypedObjectDeserializer) arg1)._mapDeserializer;
        ((api.com.fasterxml.jackson.databind.deser.std.UntypedObjectDeserializer) self)._mapDeserializer = o0;
        o0 = ((api.com.fasterxml.jackson.databind.deser.std.UntypedObjectDeserializer) arg1)._listDeserializer;
        ((api.com.fasterxml.jackson.databind.deser.std.UntypedObjectDeserializer) self)._listDeserializer = o0;
        o0 = ((api.com.fasterxml.jackson.databind.deser.std.UntypedObjectDeserializer) arg1)._stringDeserializer;
        ((api.com.fasterxml.jackson.databind.deser.std.UntypedObjectDeserializer) self)._stringDeserializer = o0;
        o0 = ((api.com.fasterxml.jackson.databind.deser.std.UntypedObjectDeserializer) arg1)._numberDeserializer;
        ((api.com.fasterxml.jackson.databind.deser.std.UntypedObjectDeserializer) self)._numberDeserializer = o0;
        o0 = ((api.com.fasterxml.jackson.databind.deser.std.UntypedObjectDeserializer) arg1)._listType;
        ((api.com.fasterxml.jackson.databind.deser.std.UntypedObjectDeserializer) self)._listType = o0;
        arg1 = ((api.com.fasterxml.jackson.databind.deser.std.UntypedObjectDeserializer) arg1)._mapType;
        ((api.com.fasterxml.jackson.databind.deser.std.UntypedObjectDeserializer) self)._mapType = arg1;
        ((api.com.fasterxml.jackson.databind.deser.std.UntypedObjectDeserializer) self)._nonMerging = arg2;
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

    /** _clearIfStdImpl(Lcom/fasterxml/jackson/databind/JsonDeserializer;)Lcom/fasterxml/jackson/databind/JsonDeserializer; */
    public static Object _clearIfStdImpl(Object self, Object arg1) throws Throwable {
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.com.fasterxml.jackson.databind.util.ClassUtil.isJacksonStdImpl(arg1);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg1 = null;
                case 2:
                    return arg1;
            }
        }
    }

    /** _findCustomDeser(Lcom/fasterxml/jackson/databind/DeserializationContext;Lcom/fasterxml/jackson/databind/JavaType;)Lcom/fasterxml/jackson/databind/JsonDeserializer; */
    public static Object _findCustomDeser(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg1).findNonContextualValueDeserializer(arg2);
        return arg1;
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
                    ((api.com.fasterxml.jackson.databind.deser.std.UntypedObjectDeserializer) self)._squashDups(arg3, arg4, arg5, arg6);
                case 2:
                    if (arg7 == null) { block = 7; continue; }
                case 3:
                    ((api.com.fasterxml.jackson.core.JsonParser) arg1).nextToken();
                    arg5 = ((api.com.fasterxml.jackson.databind.deser.std.UntypedObjectDeserializer) self).deserialize(arg1, arg2);
                    arg6 = ((api.java.util.Map) arg3).put(arg7, arg5);
                    if (arg6 == null) { block = 6; continue; }
                case 4:
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    ((api.com.fasterxml.jackson.databind.deser.std.UntypedObjectDeserializer) self)._squashDups(arg3, arg4, arg6, arg5);
                case 6:
                    arg7 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).nextFieldName();
                    block = 2; continue;
                case 7:
                    return arg3;
            }
        }
    }

    /** createContextual(Lcom/fasterxml/jackson/databind/DeserializationContext;Lcom/fasterxml/jackson/databind/BeanProperty;)Lcom/fasterxml/jackson/databind/JsonDeserializer; */
    public static Object createContextual(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 != null) { block = 3; continue; }
                case 1:
                    arg2 = api.java.lang.Boolean.FALSE;
                    arg1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg1).getConfig();
                    o0 = api.java.lang.Object.class;
                    arg1 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfigBase) arg1).getDefaultMergeable(o0);
                    iA1 = ((api.java.lang.Boolean) arg2).$equals(arg1);
                    if (iA1 == 0) { block = 3; continue; }
                case 2:
                    iA1 = 1;
                    block = 4; continue;
                case 3:
                    iA1 = 0;
                    arg1 = null;
                case 4:
                    arg2 = ((api.com.fasterxml.jackson.databind.deser.std.UntypedObjectDeserializer) self)._stringDeserializer;
                    if (arg2 != null) { block = 10; continue; }
                case 5:
                    arg2 = ((api.com.fasterxml.jackson.databind.deser.std.UntypedObjectDeserializer) self)._numberDeserializer;
                    if (arg2 != null) { block = 10; continue; }
                case 6:
                    arg2 = ((api.com.fasterxml.jackson.databind.deser.std.UntypedObjectDeserializer) self)._mapDeserializer;
                    if (arg2 != null) { block = 10; continue; }
                case 7:
                    arg2 = ((api.com.fasterxml.jackson.databind.deser.std.UntypedObjectDeserializer) self)._listDeserializer;
                    if (arg2 != null) { block = 10; continue; }
                case 8:
                    arg2 = ((api.java.lang.Object) self).$getClass();
                    o0 = api.com.fasterxml.jackson.databind.deser.std.UntypedObjectDeserializer.class;
                    if (arg2 != o0) { block = 10; continue; }
                case 9:
                    arg1 = api.com.fasterxml.jackson.databind.deser.std.UntypedObjectDeserializer$Vanilla.instance(iA1);
                    return arg1;
                case 10:
                    iA2 = ((api.com.fasterxml.jackson.databind.deser.std.UntypedObjectDeserializer) self)._nonMerging;
                    if (iA1 == iA2) { block = 12; continue; }
                case 11:
                    arg2 = api.com.fasterxml.jackson.databind.deser.std.UntypedObjectDeserializer.$allocate();
                    ((api.com.fasterxml.jackson.databind.deser.std.UntypedObjectDeserializer) arg2).$init(self, iA1);
                    return arg2;
                case 12:
                    return self;
            }
        }
    }

    /** deserialize(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;)Ljava/lang/Object; */
    public static Object deserialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).currentTokenId();
                    switch (i0) {
                        case 1: block = 24; continue;
                        case 2: block = 24; continue;
                        case 3: block = 19; continue;
                        case 4: block = 1; continue;
                        case 5: block = 24; continue;
                        case 6: block = 16; continue;
                        case 7: block = 11; continue;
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
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.UntypedObjectDeserializer) self)._numberDeserializer;
                    if (o0 == null) { block = 8; continue; }
                case 7:
                    arg1 = ((api.com.fasterxml.jackson.databind.JsonDeserializer) o0).deserialize(arg1, arg2);
                    return arg1;
                case 8:
                    o0 = api.com.fasterxml.jackson.databind.DeserializationFeature.USE_BIG_DECIMAL_FOR_FLOATS;
                    iA2 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).isEnabled$2(o0);
                    if (iA2 == 0) { block = 10; continue; }
                case 9:
                    arg1 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).getDecimalValue();
                    return arg1;
                case 10:
                    arg1 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).getNumberValue();
                    return arg1;
                case 11:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.UntypedObjectDeserializer) self)._numberDeserializer;
                    if (o0 == null) { block = 13; continue; }
                case 12:
                    arg1 = ((api.com.fasterxml.jackson.databind.JsonDeserializer) o0).deserialize(arg1, arg2);
                    return arg1;
                case 13:
                    i0 = api.com.fasterxml.jackson.databind.deser.std.StdDeserializer.F_MASK_INT_COERCIONS;
                    i0 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).hasSomeOfFeatures(i0);
                    if (i0 == 0) { block = 15; continue; }
                case 14:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self)._coerceIntegral(arg1, arg2);
                    return arg1;
                case 15:
                    arg1 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).getNumberValue();
                    return arg1;
                case 16:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.UntypedObjectDeserializer) self)._stringDeserializer;
                    if (o0 == null) { block = 18; continue; }
                case 17:
                    arg1 = ((api.com.fasterxml.jackson.databind.JsonDeserializer) o0).deserialize(arg1, arg2);
                    return arg1;
                case 18:
                    arg1 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).getText();
                    return arg1;
                case 19:
                    o0 = api.com.fasterxml.jackson.databind.DeserializationFeature.USE_JAVA_ARRAY_FOR_JSON_ARRAY;
                    i0 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).isEnabled$2(o0);
                    if (i0 == 0) { block = 21; continue; }
                case 20:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.std.UntypedObjectDeserializer) self).mapArrayToArray(arg1, arg2);
                    return arg1;
                case 21:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.UntypedObjectDeserializer) self)._listDeserializer;
                    if (o0 == null) { block = 23; continue; }
                case 22:
                    arg1 = ((api.com.fasterxml.jackson.databind.JsonDeserializer) o0).deserialize(arg1, arg2);
                    return arg1;
                case 23:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.std.UntypedObjectDeserializer) self).mapArray(arg1, arg2);
                    return arg1;
                case 24:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.UntypedObjectDeserializer) self)._mapDeserializer;
                    if (o0 == null) { block = 26; continue; }
                case 25:
                    arg1 = ((api.com.fasterxml.jackson.databind.JsonDeserializer) o0).deserialize(arg1, arg2);
                    return arg1;
                case 26:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.std.UntypedObjectDeserializer) self).mapObject(arg1, arg2);
                    return arg1;
            }
        }
    }

    /** deserialize(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object deserialize$2(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0, iA2 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.databind.deser.std.UntypedObjectDeserializer) self)._nonMerging;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.std.UntypedObjectDeserializer) self).deserialize(arg1, arg2);
                    return arg1;
                case 2:
                    i0 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).currentTokenId();
                    switch (i0) {
                        case 1: block = 28; continue;
                        case 2: block = 28; continue;
                        case 3: block = 21; continue;
                        case 4: block = 3; continue;
                        case 5: block = 28; continue;
                        case 6: block = 18; continue;
                        case 7: block = 13; continue;
                        case 8: block = 8; continue;
                        case 9: block = 7; continue;
                        case 10: block = 6; continue;
                        case 11: block = 5; continue;
                        case 12: block = 4; continue;
                    }
                case 3:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.std.UntypedObjectDeserializer) self).deserialize(arg1, arg2);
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
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.UntypedObjectDeserializer) self)._numberDeserializer;
                    if (o0 == null) { block = 10; continue; }
                case 9:
                    arg1 = ((api.com.fasterxml.jackson.databind.JsonDeserializer) o0).deserialize(arg1, arg2, arg3);
                    return arg1;
                case 10:
                    arg3 = api.com.fasterxml.jackson.databind.DeserializationFeature.USE_BIG_DECIMAL_FOR_FLOATS;
                    iA2 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).isEnabled$2(arg3);
                    if (iA2 == 0) { block = 12; continue; }
                case 11:
                    arg1 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).getDecimalValue();
                    return arg1;
                case 12:
                    arg1 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).getNumberValue();
                    return arg1;
                case 13:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.UntypedObjectDeserializer) self)._numberDeserializer;
                    if (o0 == null) { block = 15; continue; }
                case 14:
                    arg1 = ((api.com.fasterxml.jackson.databind.JsonDeserializer) o0).deserialize(arg1, arg2, arg3);
                    return arg1;
                case 15:
                    iA3 = api.com.fasterxml.jackson.databind.deser.std.StdDeserializer.F_MASK_INT_COERCIONS;
                    iA3 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).hasSomeOfFeatures(iA3);
                    if (iA3 == 0) { block = 17; continue; }
                case 16:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self)._coerceIntegral(arg1, arg2);
                    return arg1;
                case 17:
                    arg1 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).getNumberValue();
                    return arg1;
                case 18:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.UntypedObjectDeserializer) self)._stringDeserializer;
                    if (o0 == null) { block = 20; continue; }
                case 19:
                    arg1 = ((api.com.fasterxml.jackson.databind.JsonDeserializer) o0).deserialize(arg1, arg2, arg3);
                    return arg1;
                case 20:
                    arg1 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).getText();
                    return arg1;
                case 21:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.UntypedObjectDeserializer) self)._listDeserializer;
                    if (o0 == null) { block = 23; continue; }
                case 22:
                    arg1 = ((api.com.fasterxml.jackson.databind.JsonDeserializer) o0).deserialize(arg1, arg2, arg3);
                    return arg1;
                case 23:
                    i0 = (arg3 instanceof api.java.util.Collection ? 1 : 0);
                    if (i0 == 0) { block = 25; continue; }
                case 24:
                    arg3 = bridge.Runtime.cast(arg3, api.java.util.Collection.class);
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.std.UntypedObjectDeserializer) self).mapArray(arg1, arg2, arg3);
                    return arg1;
                case 25:
                    arg3 = api.com.fasterxml.jackson.databind.DeserializationFeature.USE_JAVA_ARRAY_FOR_JSON_ARRAY;
                    iA3 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).isEnabled$2(arg3);
                    if (iA3 == 0) { block = 27; continue; }
                case 26:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.std.UntypedObjectDeserializer) self).mapArrayToArray(arg1, arg2);
                    return arg1;
                case 27:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.std.UntypedObjectDeserializer) self).mapArray(arg1, arg2);
                    return arg1;
                case 28:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.UntypedObjectDeserializer) self)._mapDeserializer;
                    if (o0 == null) { block = 30; continue; }
                case 29:
                    arg1 = ((api.com.fasterxml.jackson.databind.JsonDeserializer) o0).deserialize(arg1, arg2, arg3);
                    return arg1;
                case 30:
                    i0 = (arg3 instanceof api.java.util.Map ? 1 : 0);
                    if (i0 == 0) { block = 32; continue; }
                case 31:
                    arg3 = bridge.Runtime.cast(arg3, api.java.util.Map.class);
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.std.UntypedObjectDeserializer) self).mapObject(arg1, arg2, arg3);
                    return arg1;
                case 32:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.std.UntypedObjectDeserializer) self).mapObject(arg1, arg2);
                    return arg1;
            }
        }
    }

    /** deserializeWithType(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;Lcom/fasterxml/jackson/databind/jsontype/TypeDeserializer;)Ljava/lang/Object; */
    public static Object deserializeWithType(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        int i0 = 0, i1 = 0, iA1 = 0, iA2 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).currentTokenId();
                    i1 = 1;
                    if (i0 == i1) { block = 21; continue; }
                case 1:
                    i1 = 3;
                    if (i0 == i1) { block = 21; continue; }
                case 2:
                    switch (i0) {
                        case 5: block = 21; continue;
                        case 6: block = 18; continue;
                        case 7: block = 13; continue;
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
                    arg3 = ((api.com.fasterxml.jackson.databind.deser.std.UntypedObjectDeserializer) self)._numberDeserializer;
                    if (arg3 == null) { block = 10; continue; }
                case 9:
                    arg1 = ((api.com.fasterxml.jackson.databind.JsonDeserializer) arg3).deserialize(arg1, arg2);
                    return arg1;
                case 10:
                    arg3 = api.com.fasterxml.jackson.databind.DeserializationFeature.USE_BIG_DECIMAL_FOR_FLOATS;
                    iA2 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).isEnabled$2(arg3);
                    if (iA2 == 0) { block = 12; continue; }
                case 11:
                    arg1 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).getDecimalValue();
                    return arg1;
                case 12:
                    arg1 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).getNumberValue();
                    return arg1;
                case 13:
                    arg3 = ((api.com.fasterxml.jackson.databind.deser.std.UntypedObjectDeserializer) self)._numberDeserializer;
                    if (arg3 == null) { block = 15; continue; }
                case 14:
                    arg1 = ((api.com.fasterxml.jackson.databind.JsonDeserializer) arg3).deserialize(arg1, arg2);
                    return arg1;
                case 15:
                    iA3 = api.com.fasterxml.jackson.databind.deser.std.StdDeserializer.F_MASK_INT_COERCIONS;
                    iA3 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).hasSomeOfFeatures(iA3);
                    if (iA3 == 0) { block = 17; continue; }
                case 16:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self)._coerceIntegral(arg1, arg2);
                    return arg1;
                case 17:
                    arg1 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).getNumberValue();
                    return arg1;
                case 18:
                    arg3 = ((api.com.fasterxml.jackson.databind.deser.std.UntypedObjectDeserializer) self)._stringDeserializer;
                    if (arg3 == null) { block = 20; continue; }
                case 19:
                    arg1 = ((api.com.fasterxml.jackson.databind.JsonDeserializer) arg3).deserialize(arg1, arg2);
                    return arg1;
                case 20:
                    arg1 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).getText();
                    return arg1;
                case 21:
                    arg1 = ((api.com.fasterxml.jackson.databind.jsontype.TypeDeserializer) arg3).deserializeTypedFromAny(arg1, arg2);
                    return arg1;
            }
        }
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
        o0 = api.com.fasterxml.jackson.databind.type.LogicalType.Untyped;
        return o0;
    }

    /** mapArray(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;)Ljava/lang/Object; */
    public static Object mapArray(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i0 = 0, i2 = 0, i3 = 0, i5 = 0, i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).nextToken();
                    o1 = api.com.fasterxml.jackson.core.JsonToken.END_ARRAY;
                    i2 = 2;
                    if (o0 != o1) { block = 2; continue; }
                case 1:
                    arg1 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) arg1).$init(i2);
                    return arg1;
                case 2:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.UntypedObjectDeserializer) self).deserialize(arg1, arg2);
                    o3 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).nextToken();
                    if (o3 != o1) { block = 4; continue; }
                case 3:
                    arg1 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) arg1).$init(i2);
                    ((api.java.util.ArrayList) arg1).add(o0);
                    return arg1;
                case 4:
                    o3 = ((api.com.fasterxml.jackson.databind.deser.std.UntypedObjectDeserializer) self).deserialize(arg1, arg2);
                    o4 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).nextToken();
                    if (o4 != o1) { block = 6; continue; }
                case 5:
                    arg1 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) arg1).$init(i2);
                    ((api.java.util.ArrayList) arg1).add(o0);
                    ((api.java.util.ArrayList) arg1).add(o3);
                    return arg1;
                case 6:
                    o1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).leaseObjectBuffer();
                    o4 = ((api.com.fasterxml.jackson.databind.util.ObjectBuffer) o1).resetAndStart();
                    i5 = 0;
                    o5 = null;
                    ((Object[]) o4)[i5] = o0;
                    i0 = 1;
                    ((Object[]) o4)[i0] = o3;
                    i3 = i2;
                case 7:
                    o6 = ((api.com.fasterxml.jackson.databind.deser.std.UntypedObjectDeserializer) self).deserialize(arg1, arg2);
                    i2 = i2 + i0;
                    i7 = java.lang.reflect.Array.getLength(o4);
                    if (i3 < i7) { block = 9; continue; }
                case 8:
                    o3 = ((api.com.fasterxml.jackson.databind.util.ObjectBuffer) o1).appendCompletedChunk(o4);
                    o4 = o3;
                    i3 = i5;
                case 9:
                    i7 = i3 + 1;
                    ((Object[]) o4)[i3] = o6;
                    o3 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).nextToken();
                    o6 = api.com.fasterxml.jackson.core.JsonToken.END_ARRAY;
                    if (o3 != o6) { block = 11; continue; }
                case 10:
                    arg1 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) arg1).$init(i2);
                    ((api.com.fasterxml.jackson.databind.util.ObjectBuffer) o1).completeAndClearBuffer$2(o4, i7, arg1);
                    return arg1;
                case 11:
                    i3 = i7;
                    block = 7; continue;
            }
        }
    }

    /** mapArray(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;Ljava/util/Collection;)Ljava/lang/Object; */
    public static Object mapArray$2(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).nextToken();
                    o1 = api.com.fasterxml.jackson.core.JsonToken.END_ARRAY;
                    if (o0 == o1) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.UntypedObjectDeserializer) self).deserialize(arg1, arg2);
                    ((api.java.util.Collection) arg3).add(o0);
                    block = 0; continue;
                case 2:
                    return arg3;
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
                    o0 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).nextToken();
                    o1 = api.com.fasterxml.jackson.core.JsonToken.END_ARRAY;
                    if (o0 != o1) { block = 2; continue; }
                case 1:
                    arg1 = api.com.fasterxml.jackson.databind.deser.std.UntypedObjectDeserializer.NO_OBJECTS;
                    return arg1;
                case 2:
                    o0 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).leaseObjectBuffer();
                    o1 = ((api.com.fasterxml.jackson.databind.util.ObjectBuffer) o0).resetAndStart();
                    i2 = 0;
                    o2 = null;
                    i3 = i2;
                case 3:
                    o4 = ((api.com.fasterxml.jackson.databind.deser.std.UntypedObjectDeserializer) self).deserialize(arg1, arg2);
                    i5 = java.lang.reflect.Array.getLength(o1);
                    if (i3 < i5) { block = 5; continue; }
                case 4:
                    o1 = ((api.com.fasterxml.jackson.databind.util.ObjectBuffer) o0).appendCompletedChunk(o1);
                    i3 = i2;
                case 5:
                    i5 = i3 + 1;
                    ((Object[]) o1)[i3] = o4;
                    o3 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).nextToken();
                    o4 = api.com.fasterxml.jackson.core.JsonToken.END_ARRAY;
                    if (o3 != o4) { block = 7; continue; }
                case 6:
                    arg1 = ((api.com.fasterxml.jackson.databind.util.ObjectBuffer) o0).completeAndClearBuffer(o1, i5);
                    return arg1;
                case 7:
                    i3 = i5;
                    block = 3; continue;
            }
        }
    }

    /** mapObject(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;)Ljava/lang/Object; */
    public static Object mapObject(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).currentToken();
                    o1 = api.com.fasterxml.jackson.core.JsonToken.START_OBJECT;
                    if (o0 != o1) { block = 3; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).nextFieldName();
                case 2:
                    o5 = o0;
                    block = 8; continue;
                case 3:
                    o1 = api.com.fasterxml.jackson.core.JsonToken.FIELD_NAME;
                    if (o0 != o1) { block = 5; continue; }
                case 4:
                    o0 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).currentName();
                    block = 2; continue;
                case 5:
                    o1 = api.com.fasterxml.jackson.core.JsonToken.END_OBJECT;
                    if (o0 == o1) { block = 7; continue; }
                case 6:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self).handledType();
                    arg1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).handleUnexpectedToken$2(o0, arg1);
                    return arg1;
                case 7:
                    i0 = 0;
                    o0 = null;
                    block = 2; continue;
                case 8:
                    i0 = 2;
                    if (o5 != null) { block = 10; continue; }
                case 9:
                    arg1 = api.java.util.LinkedHashMap.$allocate();
                    ((api.java.util.LinkedHashMap) arg1).$init(i0);
                    return arg1;
                case 10:
                    ((api.com.fasterxml.jackson.core.JsonParser) arg1).nextToken();
                    o6 = ((api.com.fasterxml.jackson.databind.deser.std.UntypedObjectDeserializer) self).deserialize(arg1, arg2);
                    o1 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).nextFieldName();
                    if (o1 != null) { block = 12; continue; }
                case 11:
                    arg1 = api.java.util.LinkedHashMap.$allocate();
                    ((api.java.util.LinkedHashMap) arg1).$init(i0);
                    ((api.java.util.AbstractMap) arg1).put(o5, o6);
                    return arg1;
                case 12:
                    ((api.com.fasterxml.jackson.core.JsonParser) arg1).nextToken();
                    o7 = ((api.com.fasterxml.jackson.databind.deser.std.UntypedObjectDeserializer) self).deserialize(arg1, arg2);
                    o8 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).nextFieldName();
                    if (o8 != null) { block = 16; continue; }
                case 13:
                    o4 = api.java.util.LinkedHashMap.$allocate();
                    i0 = 4;
                    ((api.java.util.LinkedHashMap) o4).$init(i0);
                    ((api.java.util.AbstractMap) o4).put(o5, o6);
                    o0 = ((api.java.util.AbstractMap) o4).put(o1, o7);
                    if (o0 == null) { block = 15; continue; }
                case 14:
                    o1 = self;
                    o2 = arg1;
                    o3 = arg2;
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.std.UntypedObjectDeserializer) o1)._mapObjectWithDups(o2, o3, o4, o5, o6, o7, o8);
                    return arg1;
                case 15:
                    return o4;
                case 16:
                    o4 = api.java.util.LinkedHashMap.$allocate();
                    ((api.java.util.LinkedHashMap) o4).$init();
                    ((api.java.util.AbstractMap) o4).put(o5, o6);
                    o0 = ((api.java.util.AbstractMap) o4).put(o1, o7);
                    if (o0 == null) { block = 18; continue; }
                case 17:
                    o1 = self;
                    o2 = arg1;
                    o3 = arg2;
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.std.UntypedObjectDeserializer) o1)._mapObjectWithDups(o2, o3, o4, o5, o6, o7, o8);
                    return arg1;
                case 18:
                    ((api.com.fasterxml.jackson.core.JsonParser) arg1).nextToken();
                    o6 = ((api.com.fasterxml.jackson.databind.deser.std.UntypedObjectDeserializer) self).deserialize(arg1, arg2);
                    o5 = ((api.java.util.AbstractMap) o4).put(o8, o6);
                    if (o5 == null) { block = 20; continue; }
                case 19:
                    o7 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).nextFieldName();
                    o0 = self;
                    o1 = arg1;
                    o2 = arg2;
                    o3 = o4;
                    o4 = o8;
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.std.UntypedObjectDeserializer) o0)._mapObjectWithDups(o1, o2, o3, o4, o5, o6, o7);
                    return arg1;
                case 20:
                    o8 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).nextFieldName();
                    if (o8 != null) { block = 18; continue; }
                case 21:
                    return o4;
            }
        }
    }

    /** mapObject(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;Ljava/util/Map;)Ljava/lang/Object; */
    public static Object mapObject$2(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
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
                    o1 = api.com.fasterxml.jackson.core.JsonToken.END_OBJECT;
                    if (o0 != o1) { block = 4; continue; }
                case 3:
                    return arg3;
                case 4:
                    o0 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).currentName();
                case 5:
                    ((api.com.fasterxml.jackson.core.JsonParser) arg1).nextToken();
                    o1 = ((api.java.util.Map) arg3).get(o0);
                    if (o1 == null) { block = 7; continue; }
                case 6:
                    o2 = ((api.com.fasterxml.jackson.databind.deser.std.UntypedObjectDeserializer) self).deserialize(arg1, arg2, o1);
                    block = 8; continue;
                case 7:
                    o2 = ((api.com.fasterxml.jackson.databind.deser.std.UntypedObjectDeserializer) self).deserialize(arg1, arg2);
                case 8:
                    if (o2 == o1) { block = 10; continue; }
                case 9:
                    ((api.java.util.Map) arg3).put(o0, o2);
                case 10:
                    o0 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).nextFieldName();
                    if (o0 != null) { block = 5; continue; }
                case 11:
                    return arg3;
            }
        }
    }

    /** resolve(Lcom/fasterxml/jackson/databind/DeserializationContext;)V */
    public static void resolve(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.lang.Object.class;
                    o0 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg1).constructType(o0);
                    o1 = api.java.lang.String.class;
                    o1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg1).constructType(o1);
                    o2 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg1).getTypeFactory();
                    o3 = ((api.com.fasterxml.jackson.databind.deser.std.UntypedObjectDeserializer) self)._listType;
                    if (o3 != null) { block = 2; continue; }
                case 1:
                    o3 = api.java.util.List.class;
                    o3 = ((api.com.fasterxml.jackson.databind.type.TypeFactory) o2).constructCollectionType$2(o3, o0);
                    o3 = ((api.com.fasterxml.jackson.databind.deser.std.UntypedObjectDeserializer) self)._findCustomDeser(arg1, o3);
                    o3 = ((api.com.fasterxml.jackson.databind.deser.std.UntypedObjectDeserializer) self)._clearIfStdImpl(o3);
                    ((api.com.fasterxml.jackson.databind.deser.std.UntypedObjectDeserializer) self)._listDeserializer = o3;
                    block = 3; continue;
                case 2:
                    o3 = ((api.com.fasterxml.jackson.databind.deser.std.UntypedObjectDeserializer) self)._findCustomDeser(arg1, o3);
                    ((api.com.fasterxml.jackson.databind.deser.std.UntypedObjectDeserializer) self)._listDeserializer = o3;
                case 3:
                    o3 = ((api.com.fasterxml.jackson.databind.deser.std.UntypedObjectDeserializer) self)._mapType;
                    if (o3 != null) { block = 5; continue; }
                case 4:
                    o3 = api.java.util.Map.class;
                    o0 = ((api.com.fasterxml.jackson.databind.type.TypeFactory) o2).constructMapType$2(o3, o1, o0);
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.UntypedObjectDeserializer) self)._findCustomDeser(arg1, o0);
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.UntypedObjectDeserializer) self)._clearIfStdImpl(o0);
                    ((api.com.fasterxml.jackson.databind.deser.std.UntypedObjectDeserializer) self)._mapDeserializer = o0;
                    block = 6; continue;
                case 5:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.UntypedObjectDeserializer) self)._findCustomDeser(arg1, o3);
                    ((api.com.fasterxml.jackson.databind.deser.std.UntypedObjectDeserializer) self)._mapDeserializer = o0;
                case 6:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.UntypedObjectDeserializer) self)._findCustomDeser(arg1, o1);
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.UntypedObjectDeserializer) self)._clearIfStdImpl(o0);
                    ((api.com.fasterxml.jackson.databind.deser.std.UntypedObjectDeserializer) self)._stringDeserializer = o0;
                    o0 = api.java.lang.Number.class;
                    o0 = ((api.com.fasterxml.jackson.databind.type.TypeFactory) o2).constructType(o0);
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.UntypedObjectDeserializer) self)._findCustomDeser(arg1, o0);
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.UntypedObjectDeserializer) self)._clearIfStdImpl(o0);
                    ((api.com.fasterxml.jackson.databind.deser.std.UntypedObjectDeserializer) self)._numberDeserializer = o0;
                    o0 = api.com.fasterxml.jackson.databind.type.TypeFactory.unknownType();
                    o1 = ((api.com.fasterxml.jackson.databind.deser.std.UntypedObjectDeserializer) self)._mapDeserializer;
                    i2 = 0;
                    o2 = null;
                    o1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg1).handleSecondaryContextualization(o1, o2, o0);
                    ((api.com.fasterxml.jackson.databind.deser.std.UntypedObjectDeserializer) self)._mapDeserializer = o1;
                    o1 = ((api.com.fasterxml.jackson.databind.deser.std.UntypedObjectDeserializer) self)._listDeserializer;
                    o1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg1).handleSecondaryContextualization(o1, o2, o0);
                    ((api.com.fasterxml.jackson.databind.deser.std.UntypedObjectDeserializer) self)._listDeserializer = o1;
                    o1 = ((api.com.fasterxml.jackson.databind.deser.std.UntypedObjectDeserializer) self)._stringDeserializer;
                    o1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg1).handleSecondaryContextualization(o1, o2, o0);
                    ((api.com.fasterxml.jackson.databind.deser.std.UntypedObjectDeserializer) self)._stringDeserializer = o1;
                    o1 = ((api.com.fasterxml.jackson.databind.deser.std.UntypedObjectDeserializer) self)._numberDeserializer;
                    arg1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg1).handleSecondaryContextualization(o1, o2, o0);
                    ((api.com.fasterxml.jackson.databind.deser.std.UntypedObjectDeserializer) self)._numberDeserializer = arg1;
                    return;
            }
        }
    }

    /** supportsUpdate(Lcom/fasterxml/jackson/databind/DeserializationConfig;)Ljava/lang/Boolean; */
    public static Object supportsUpdate(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        iA1 = 0;
        arg1 = null;
        return arg1;
    }
}
