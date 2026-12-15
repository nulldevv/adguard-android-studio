package lowered.com.fasterxml.jackson.databind.util;

/** TokenBuffer.java (com.fasterxml.jackson.databind.util.TokenBuffer) */
public final class TokenBuffer {
    public static int DEFAULT_GENERATOR_FEATURES;
    public int _appendAt;
    public boolean _closed;
    /** Lcom/fasterxml/jackson/databind/util/TokenBuffer$Segment; */
    public Object _first;
    public boolean _forceBigDecimal;
    public int _generatorFeatures;
    public boolean _hasNativeId;
    public boolean _hasNativeObjectIds;
    public boolean _hasNativeTypeIds;
    /** Lcom/fasterxml/jackson/databind/util/TokenBuffer$Segment; */
    public Object _last;
    public boolean _mayHaveNativeIds;
    /** Lcom/fasterxml/jackson/core/ObjectCodec; */
    public Object _objectCodec;
    /** Ljava/lang/Object; */
    public Object _objectId;
    /** Lcom/fasterxml/jackson/core/JsonStreamContext; */
    public Object _parentContext;
    /** Ljava/lang/Object; */
    public Object _typeId;
    /** Lcom/fasterxml/jackson/core/json/JsonWriteContext; */
    public Object _writeContext;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        int i0 = 0;
        i0 = api.com.fasterxml.jackson.core.JsonGenerator$Feature.collectDefaults();
        api.com.fasterxml.jackson.databind.util.TokenBuffer.DEFAULT_GENERATOR_FEATURES = i0;
        return;
    }

    /** <init>(Lcom/fasterxml/jackson/core/JsonParser;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.com.fasterxml.jackson.databind.util.TokenBuffer) self).$init(arg1, o0);
        return;
    }

    /** <init>(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.com.fasterxml.jackson.core.JsonGenerator) self).$init();
                    i0 = 0;
                    o0 = null;
                    ((api.com.fasterxml.jackson.databind.util.TokenBuffer) self)._hasNativeId = i0;
                    o1 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).getCodec();
                    ((api.com.fasterxml.jackson.databind.util.TokenBuffer) self)._objectCodec = o1;
                    o1 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).getParsingContext();
                    ((api.com.fasterxml.jackson.databind.util.TokenBuffer) self)._parentContext = o1;
                    i1 = api.com.fasterxml.jackson.databind.util.TokenBuffer.DEFAULT_GENERATOR_FEATURES;
                    ((api.com.fasterxml.jackson.databind.util.TokenBuffer) self)._generatorFeatures = i1;
                    i1 = 0;
                    o1 = null;
                    o1 = api.com.fasterxml.jackson.core.json.JsonWriteContext.createRootContext(o1);
                    ((api.com.fasterxml.jackson.databind.util.TokenBuffer) self)._writeContext = o1;
                    o1 = api.com.fasterxml.jackson.databind.util.TokenBuffer$Segment.$allocate();
                    ((api.com.fasterxml.jackson.databind.util.TokenBuffer$Segment) o1).$init();
                    ((api.com.fasterxml.jackson.databind.util.TokenBuffer) self)._last = o1;
                    ((api.com.fasterxml.jackson.databind.util.TokenBuffer) self)._first = o1;
                    ((api.com.fasterxml.jackson.databind.util.TokenBuffer) self)._appendAt = i0;
                    i1 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).canReadTypeId();
                    ((api.com.fasterxml.jackson.databind.util.TokenBuffer) self)._hasNativeTypeIds = i1;
                    iA1 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).canReadObjectId();
                    ((api.com.fasterxml.jackson.databind.util.TokenBuffer) self)._hasNativeObjectIds = iA1;
                    i1 = ((api.com.fasterxml.jackson.databind.util.TokenBuffer) self)._hasNativeTypeIds;
                    if (i1 != 0) { block = 4; continue; }
                case 1:
                    if (iA1 == 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    iA1 = i0;
                    block = 5; continue;
                case 4:
                    iA1 = 1;
                case 5:
                    ((api.com.fasterxml.jackson.databind.util.TokenBuffer) self)._mayHaveNativeIds = iA1;
                    if (arg2 != null) { block = 7; continue; }
                case 6:
                    block = 8; continue;
                case 7:
                    arg1 = api.com.fasterxml.jackson.databind.DeserializationFeature.USE_BIG_DECIMAL_FOR_FLOATS;
                    i0 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).isEnabled$2(arg1);
                case 8:
                    ((api.com.fasterxml.jackson.databind.util.TokenBuffer) self)._forceBigDecimal = i0;
                    return;
            }
        }
    }

    /** <init>(Lcom/fasterxml/jackson/core/ObjectCodec;Z)V */
    public static void initialize$3(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.com.fasterxml.jackson.core.JsonGenerator) self).$init();
                    i0 = 0;
                    o0 = null;
                    ((api.com.fasterxml.jackson.databind.util.TokenBuffer) self)._hasNativeId = i0;
                    ((api.com.fasterxml.jackson.databind.util.TokenBuffer) self)._objectCodec = arg1;
                    iA1 = api.com.fasterxml.jackson.databind.util.TokenBuffer.DEFAULT_GENERATOR_FEATURES;
                    ((api.com.fasterxml.jackson.databind.util.TokenBuffer) self)._generatorFeatures = iA1;
                    iA1 = 0;
                    arg1 = null;
                    arg1 = api.com.fasterxml.jackson.core.json.JsonWriteContext.createRootContext(arg1);
                    ((api.com.fasterxml.jackson.databind.util.TokenBuffer) self)._writeContext = arg1;
                    arg1 = api.com.fasterxml.jackson.databind.util.TokenBuffer$Segment.$allocate();
                    ((api.com.fasterxml.jackson.databind.util.TokenBuffer$Segment) arg1).$init();
                    ((api.com.fasterxml.jackson.databind.util.TokenBuffer) self)._last = arg1;
                    ((api.com.fasterxml.jackson.databind.util.TokenBuffer) self)._first = arg1;
                    ((api.com.fasterxml.jackson.databind.util.TokenBuffer) self)._appendAt = i0;
                    ((api.com.fasterxml.jackson.databind.util.TokenBuffer) self)._hasNativeTypeIds = arg2;
                    ((api.com.fasterxml.jackson.databind.util.TokenBuffer) self)._hasNativeObjectIds = arg2;
                    if (arg2 != 0) { block = 2; continue; }
                case 1:
                    if (arg2 == 0) { block = 3; continue; }
                case 2:
                    i0 = 1;
                case 3:
                    ((api.com.fasterxml.jackson.databind.util.TokenBuffer) self)._mayHaveNativeIds = i0;
                    return;
            }
        }
    }

    /** _appendNativeIds(Ljava/lang/StringBuilder;)V */
    public static void _appendNativeIds(Object self, Object arg1) throws Throwable {
        Object o0 = null, o2 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.util.TokenBuffer) self)._last;
                    i1 = ((api.com.fasterxml.jackson.databind.util.TokenBuffer) self)._appendAt;
                    i1 = i1 + -1;
                    o0 = ((api.com.fasterxml.jackson.databind.util.TokenBuffer$Segment) o0).findObjectId(i1);
                    i1 = 93;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o2 = "[objectId=";
                    ((api.java.lang.StringBuilder) arg1).append(o2);
                    o0 = api.java.lang.String.valueOf(o0);
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    ((api.java.lang.StringBuilder) arg1).append$3(i1);
                case 2:
                    o0 = ((api.com.fasterxml.jackson.databind.util.TokenBuffer) self)._last;
                    i2 = ((api.com.fasterxml.jackson.databind.util.TokenBuffer) self)._appendAt;
                    i2 = i2 + -1;
                    o0 = ((api.com.fasterxml.jackson.databind.util.TokenBuffer$Segment) o0).findTypeId(i2);
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    o2 = "[typeId=";
                    ((api.java.lang.StringBuilder) arg1).append(o2);
                    o0 = api.java.lang.String.valueOf(o0);
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    ((api.java.lang.StringBuilder) arg1).append$3(i1);
                case 4:
                    return;
            }
        }
    }

    /** _checkNativeIds(Lcom/fasterxml/jackson/core/JsonParser;)V */
    public static void _checkNativeIds(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).getTypeId();
                    ((api.com.fasterxml.jackson.databind.util.TokenBuffer) self)._typeId = o0;
                    i1 = 1;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.fasterxml.jackson.databind.util.TokenBuffer) self)._hasNativeId = i1;
                case 2:
                    arg1 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).getObjectId();
                    ((api.com.fasterxml.jackson.databind.util.TokenBuffer) self)._objectId = arg1;
                    if (arg1 == null) { block = 4; continue; }
                case 3:
                    ((api.com.fasterxml.jackson.databind.util.TokenBuffer) self)._hasNativeId = i1;
                case 4:
                    return;
            }
        }
    }

    /** _copyBufferValue(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/core/JsonToken;)V */
    public static void _copyBufferValue(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA1 = 0, iA2 = 0;
        long lA1 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.databind.util.TokenBuffer) self)._mayHaveNativeIds;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    ((api.com.fasterxml.jackson.databind.util.TokenBuffer) self)._checkNativeIds(arg1);
                case 2:
                    o0 = api.com.fasterxml.jackson.databind.util.TokenBuffer$1.$SwitchMap$com$fasterxml$jackson$core$JsonToken;
                    i1 = ((api.java.lang.Enum) arg2).ordinal();
                    i0 = ((int[]) o0)[i1];
                    i1 = 1;
                    switch (i0) {
                        case 6: block = 16; continue;
                        case 7: block = 11; continue;
                        case 8: block = 8; continue;
                        case 9: block = 7; continue;
                        case 10: block = 6; continue;
                        case 11: block = 5; continue;
                        case 12: block = 4; continue;
                    }
                case 3:
                    arg1 = api.java.lang.RuntimeException.$allocate();
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "Internal error: unexpected token: ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append$2(arg2);
                    arg2 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.java.lang.RuntimeException) arg1).$init(arg2);
                    throw (Throwable) arg1;
                case 4:
                    arg1 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).getEmbeddedObject();
                    ((api.com.fasterxml.jackson.databind.util.TokenBuffer) self).writeObject(arg1);
                    block = 19; continue;
                case 5:
                    ((api.com.fasterxml.jackson.databind.util.TokenBuffer) self).writeNull();
                    block = 19; continue;
                case 6:
                    iA1 = 0;
                    arg1 = null;
                    ((api.com.fasterxml.jackson.databind.util.TokenBuffer) self).writeBoolean(iA1);
                    block = 19; continue;
                case 7:
                    ((api.com.fasterxml.jackson.databind.util.TokenBuffer) self).writeBoolean(i1);
                    block = 19; continue;
                case 8:
                    iA2 = ((api.com.fasterxml.jackson.databind.util.TokenBuffer) self)._forceBigDecimal;
                    if (iA2 == 0) { block = 10; continue; }
                case 9:
                    arg1 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).getDecimalValue();
                    ((api.com.fasterxml.jackson.databind.util.TokenBuffer) self).writeNumber(arg1);
                    block = 19; continue;
                case 10:
                    arg1 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).getNumberValueExact();
                    arg2 = api.com.fasterxml.jackson.core.JsonToken.VALUE_NUMBER_FLOAT;
                    ((api.com.fasterxml.jackson.databind.util.TokenBuffer) self)._appendValue(arg2, arg1);
                    block = 19; continue;
                case 11:
                    arg2 = api.com.fasterxml.jackson.databind.util.TokenBuffer$1.$SwitchMap$com$fasterxml$jackson$core$JsonParser$NumberType;
                    o0 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).getNumberType();
                    i0 = ((api.java.lang.Enum) o0).ordinal();
                    iA2 = ((int[]) arg2)[i0];
                    if (iA2 == i1) { block = 15; continue; }
                case 12:
                    i0 = 2;
                    if (iA2 == i0) { block = 14; continue; }
                case 13:
                    lA1 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).getLongValue();
                    ((api.com.fasterxml.jackson.databind.util.TokenBuffer) self).writeNumber(lA1);
                    block = 19; continue;
                case 14:
                    arg1 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).getBigIntegerValue();
                    ((api.com.fasterxml.jackson.databind.util.TokenBuffer) self).writeNumber$2(arg1);
                    block = 19; continue;
                case 15:
                    iA1 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).getIntValue();
                    ((api.com.fasterxml.jackson.databind.util.TokenBuffer) self).writeNumber(iA1);
                    block = 19; continue;
                case 16:
                    iA2 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).hasTextCharacters();
                    if (iA2 == 0) { block = 18; continue; }
                case 17:
                    arg2 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).getTextCharacters();
                    i0 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).getTextOffset();
                    iA1 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).getTextLength();
                    ((api.com.fasterxml.jackson.databind.util.TokenBuffer) self).writeString(arg2, i0, iA1);
                    block = 19; continue;
                case 18:
                    arg1 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).getText();
                    ((api.com.fasterxml.jackson.databind.util.TokenBuffer) self).writeString(arg1);
                case 19:
                    return;
            }
        }
    }

    /** asCopyOfValue(Lcom/fasterxml/jackson/core/JsonParser;)Lcom/fasterxml/jackson/databind/util/TokenBuffer; */
    public static Object asCopyOfValue(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.databind.util.TokenBuffer.$allocate();
        ((api.com.fasterxml.jackson.databind.util.TokenBuffer) o0).$init(arg1);
        ((api.com.fasterxml.jackson.databind.util.TokenBuffer) o0).copyCurrentStructure(arg1);
        return o0;
    }

    /** _appendEndMarker(Lcom/fasterxml/jackson/core/JsonToken;)V */
    public static void _appendEndMarker(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.util.TokenBuffer) self)._last;
                    i1 = ((api.com.fasterxml.jackson.databind.util.TokenBuffer) self)._appendAt;
                    arg1 = ((api.com.fasterxml.jackson.databind.util.TokenBuffer$Segment) o0).append(i1, arg1);
                    i0 = 1;
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    iA1 = ((api.com.fasterxml.jackson.databind.util.TokenBuffer) self)._appendAt;
                    iA1 = iA1 + i0;
                    ((api.com.fasterxml.jackson.databind.util.TokenBuffer) self)._appendAt = iA1;
                    block = 3; continue;
                case 2:
                    ((api.com.fasterxml.jackson.databind.util.TokenBuffer) self)._last = arg1;
                    ((api.com.fasterxml.jackson.databind.util.TokenBuffer) self)._appendAt = i0;
                case 3:
                    return;
            }
        }
    }

    /** _appendFieldName(Ljava/lang/Object;)V */
    public static void _appendFieldName(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.databind.util.TokenBuffer) self)._hasNativeId;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o1 = ((api.com.fasterxml.jackson.databind.util.TokenBuffer) self)._last;
                    i2 = ((api.com.fasterxml.jackson.databind.util.TokenBuffer) self)._appendAt;
                    o3 = api.com.fasterxml.jackson.core.JsonToken.FIELD_NAME;
                    o5 = ((api.com.fasterxml.jackson.databind.util.TokenBuffer) self)._objectId;
                    o6 = ((api.com.fasterxml.jackson.databind.util.TokenBuffer) self)._typeId;
                    o4 = arg1;
                    arg1 = ((api.com.fasterxml.jackson.databind.util.TokenBuffer$Segment) o1).append(i2, o3, o4, o5, o6);
                    block = 3; continue;
                case 2:
                    o0 = ((api.com.fasterxml.jackson.databind.util.TokenBuffer) self)._last;
                    i1 = ((api.com.fasterxml.jackson.databind.util.TokenBuffer) self)._appendAt;
                    o2 = api.com.fasterxml.jackson.core.JsonToken.FIELD_NAME;
                    arg1 = ((api.com.fasterxml.jackson.databind.util.TokenBuffer$Segment) o0).append(i1, o2, arg1);
                case 3:
                    i0 = 1;
                    if (arg1 != null) { block = 5; continue; }
                case 4:
                    iA1 = ((api.com.fasterxml.jackson.databind.util.TokenBuffer) self)._appendAt;
                    iA1 = iA1 + i0;
                    ((api.com.fasterxml.jackson.databind.util.TokenBuffer) self)._appendAt = iA1;
                    block = 6; continue;
                case 5:
                    ((api.com.fasterxml.jackson.databind.util.TokenBuffer) self)._last = arg1;
                    ((api.com.fasterxml.jackson.databind.util.TokenBuffer) self)._appendAt = i0;
                case 6:
                    return;
            }
        }
    }

    /** _appendStartMarker(Lcom/fasterxml/jackson/core/JsonToken;)V */
    public static void _appendStartMarker(Object self, Object arg1) throws Throwable {
        Object o0 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.databind.util.TokenBuffer) self)._hasNativeId;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.databind.util.TokenBuffer) self)._last;
                    i1 = ((api.com.fasterxml.jackson.databind.util.TokenBuffer) self)._appendAt;
                    o2 = ((api.com.fasterxml.jackson.databind.util.TokenBuffer) self)._objectId;
                    o3 = ((api.com.fasterxml.jackson.databind.util.TokenBuffer) self)._typeId;
                    arg1 = ((api.com.fasterxml.jackson.databind.util.TokenBuffer$Segment) o0).append(i1, arg1, o2, o3);
                    block = 3; continue;
                case 2:
                    o0 = ((api.com.fasterxml.jackson.databind.util.TokenBuffer) self)._last;
                    i1 = ((api.com.fasterxml.jackson.databind.util.TokenBuffer) self)._appendAt;
                    arg1 = ((api.com.fasterxml.jackson.databind.util.TokenBuffer$Segment) o0).append(i1, arg1);
                case 3:
                    i0 = 1;
                    if (arg1 != null) { block = 5; continue; }
                case 4:
                    iA1 = ((api.com.fasterxml.jackson.databind.util.TokenBuffer) self)._appendAt;
                    iA1 = iA1 + i0;
                    ((api.com.fasterxml.jackson.databind.util.TokenBuffer) self)._appendAt = iA1;
                    block = 6; continue;
                case 5:
                    ((api.com.fasterxml.jackson.databind.util.TokenBuffer) self)._last = arg1;
                    ((api.com.fasterxml.jackson.databind.util.TokenBuffer) self)._appendAt = i0;
                case 6:
                    return;
            }
        }
    }

    /** _appendValue(Lcom/fasterxml/jackson/core/JsonToken;)V */
    public static void _appendValue(Object self, Object arg1) throws Throwable {
        Object o0 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.util.TokenBuffer) self)._writeContext;
                    ((api.com.fasterxml.jackson.core.json.JsonWriteContext) o0).writeValue();
                    i0 = ((api.com.fasterxml.jackson.databind.util.TokenBuffer) self)._hasNativeId;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.databind.util.TokenBuffer) self)._last;
                    i1 = ((api.com.fasterxml.jackson.databind.util.TokenBuffer) self)._appendAt;
                    o2 = ((api.com.fasterxml.jackson.databind.util.TokenBuffer) self)._objectId;
                    o3 = ((api.com.fasterxml.jackson.databind.util.TokenBuffer) self)._typeId;
                    arg1 = ((api.com.fasterxml.jackson.databind.util.TokenBuffer$Segment) o0).append(i1, arg1, o2, o3);
                    block = 3; continue;
                case 2:
                    o0 = ((api.com.fasterxml.jackson.databind.util.TokenBuffer) self)._last;
                    i1 = ((api.com.fasterxml.jackson.databind.util.TokenBuffer) self)._appendAt;
                    arg1 = ((api.com.fasterxml.jackson.databind.util.TokenBuffer$Segment) o0).append(i1, arg1);
                case 3:
                    i0 = 1;
                    if (arg1 != null) { block = 5; continue; }
                case 4:
                    iA1 = ((api.com.fasterxml.jackson.databind.util.TokenBuffer) self)._appendAt;
                    iA1 = iA1 + i0;
                    ((api.com.fasterxml.jackson.databind.util.TokenBuffer) self)._appendAt = iA1;
                    block = 6; continue;
                case 5:
                    ((api.com.fasterxml.jackson.databind.util.TokenBuffer) self)._last = arg1;
                    ((api.com.fasterxml.jackson.databind.util.TokenBuffer) self)._appendAt = i0;
                case 6:
                    return;
            }
        }
    }

    /** _appendValue(Lcom/fasterxml/jackson/core/JsonToken;Ljava/lang/Object;)V */
    public static void _appendValue$2(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.util.TokenBuffer) self)._writeContext;
                    ((api.com.fasterxml.jackson.core.json.JsonWriteContext) o0).writeValue();
                    i0 = ((api.com.fasterxml.jackson.databind.util.TokenBuffer) self)._hasNativeId;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o1 = ((api.com.fasterxml.jackson.databind.util.TokenBuffer) self)._last;
                    i2 = ((api.com.fasterxml.jackson.databind.util.TokenBuffer) self)._appendAt;
                    o5 = ((api.com.fasterxml.jackson.databind.util.TokenBuffer) self)._objectId;
                    o6 = ((api.com.fasterxml.jackson.databind.util.TokenBuffer) self)._typeId;
                    o3 = arg1;
                    o4 = arg2;
                    arg1 = ((api.com.fasterxml.jackson.databind.util.TokenBuffer$Segment) o1).append(i2, o3, o4, o5, o6);
                    block = 3; continue;
                case 2:
                    o0 = ((api.com.fasterxml.jackson.databind.util.TokenBuffer) self)._last;
                    i1 = ((api.com.fasterxml.jackson.databind.util.TokenBuffer) self)._appendAt;
                    arg1 = ((api.com.fasterxml.jackson.databind.util.TokenBuffer$Segment) o0).append(i1, arg1, arg2);
                case 3:
                    iA2 = 1;
                    if (arg1 != null) { block = 5; continue; }
                case 4:
                    iA1 = ((api.com.fasterxml.jackson.databind.util.TokenBuffer) self)._appendAt;
                    iA1 = iA1 + iA2;
                    ((api.com.fasterxml.jackson.databind.util.TokenBuffer) self)._appendAt = iA1;
                    block = 6; continue;
                case 5:
                    ((api.com.fasterxml.jackson.databind.util.TokenBuffer) self)._last = arg1;
                    ((api.com.fasterxml.jackson.databind.util.TokenBuffer) self)._appendAt = iA2;
                case 6:
                    return;
            }
        }
    }

    /** _copyBufferContents(Lcom/fasterxml/jackson/core/JsonParser;)V */
    public static void _copyBufferContents(Object self, Object arg1) throws Throwable {
        Object o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    i1 = i0;
                case 1:
                    o2 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).nextToken();
                    if (o2 == null) { block = 22; continue; }
                case 2:
                    o3 = api.com.fasterxml.jackson.databind.util.TokenBuffer$1.$SwitchMap$com$fasterxml$jackson$core$JsonToken;
                    i4 = ((api.java.lang.Enum) o2).ordinal();
                    i3 = ((int[]) o3)[i4];
                    if (i3 == i0) { block = 19; continue; }
                case 3:
                    i4 = 2;
                    if (i3 == i4) { block = 17; continue; }
                case 4:
                    i4 = 3;
                    if (i3 == i4) { block = 13; continue; }
                case 5:
                    i4 = 4;
                    if (i3 == i4) { block = 11; continue; }
                case 6:
                    i4 = 5;
                    if (i3 == i4) { block = 8; continue; }
                case 7:
                    ((api.com.fasterxml.jackson.databind.util.TokenBuffer) self)._copyBufferValue(arg1, o2);
                    block = 1; continue;
                case 8:
                    i2 = ((api.com.fasterxml.jackson.databind.util.TokenBuffer) self)._mayHaveNativeIds;
                    if (i2 == 0) { block = 10; continue; }
                case 9:
                    ((api.com.fasterxml.jackson.databind.util.TokenBuffer) self)._checkNativeIds(arg1);
                case 10:
                    o2 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).currentName();
                    ((api.com.fasterxml.jackson.databind.util.TokenBuffer) self).writeFieldName(o2);
                    block = 1; continue;
                case 11:
                    ((api.com.fasterxml.jackson.databind.util.TokenBuffer) self).writeEndArray();
                    i1 = i1 + -1;
                    if (i1 != 0) { block = 1; continue; }
                case 12:
                    return;
                case 13:
                    i2 = ((api.com.fasterxml.jackson.databind.util.TokenBuffer) self)._mayHaveNativeIds;
                    if (i2 == 0) { block = 15; continue; }
                case 14:
                    ((api.com.fasterxml.jackson.databind.util.TokenBuffer) self)._checkNativeIds(arg1);
                case 15:
                    ((api.com.fasterxml.jackson.databind.util.TokenBuffer) self).writeStartArray();
                case 16:
                    i1 = i1 + 1;
                    block = 1; continue;
                case 17:
                    ((api.com.fasterxml.jackson.databind.util.TokenBuffer) self).writeEndObject();
                    i1 = i1 + -1;
                    if (i1 != 0) { block = 1; continue; }
                case 18:
                    return;
                case 19:
                    i2 = ((api.com.fasterxml.jackson.databind.util.TokenBuffer) self)._mayHaveNativeIds;
                    if (i2 == 0) { block = 21; continue; }
                case 20:
                    ((api.com.fasterxml.jackson.databind.util.TokenBuffer) self)._checkNativeIds(arg1);
                case 21:
                    ((api.com.fasterxml.jackson.databind.util.TokenBuffer) self).writeStartObject();
                    block = 16; continue;
                case 22:
                    return;
            }
        }
    }

    /** _reportUnsupportedOperation()V */
    public static void _reportUnsupportedOperation(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.java.lang.UnsupportedOperationException.$allocate();
        o1 = "Called operation not supported for TokenBuffer";
        ((api.java.lang.UnsupportedOperationException) o0).$init(o1);
        throw (Throwable) o0;
    }

    /** append(Lcom/fasterxml/jackson/databind/util/TokenBuffer;)Lcom/fasterxml/jackson/databind/util/TokenBuffer; */
    public static Object append(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.databind.util.TokenBuffer) self)._hasNativeTypeIds;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    i0 = ((api.com.fasterxml.jackson.databind.util.TokenBuffer) arg1).canWriteTypeId();
                    ((api.com.fasterxml.jackson.databind.util.TokenBuffer) self)._hasNativeTypeIds = i0;
                case 2:
                    i0 = ((api.com.fasterxml.jackson.databind.util.TokenBuffer) self)._hasNativeObjectIds;
                    if (i0 != 0) { block = 4; continue; }
                case 3:
                    i0 = ((api.com.fasterxml.jackson.databind.util.TokenBuffer) arg1).canWriteObjectId();
                    ((api.com.fasterxml.jackson.databind.util.TokenBuffer) self)._hasNativeObjectIds = i0;
                case 4:
                    i0 = ((api.com.fasterxml.jackson.databind.util.TokenBuffer) self)._hasNativeTypeIds;
                    if (i0 != 0) { block = 8; continue; }
                case 5:
                    i0 = ((api.com.fasterxml.jackson.databind.util.TokenBuffer) self)._hasNativeObjectIds;
                    if (i0 == 0) { block = 7; continue; }
                case 6:
                    block = 8; continue;
                case 7:
                    i0 = 0;
                    o0 = null;
                    block = 9; continue;
                case 8:
                    i0 = 1;
                case 9:
                    ((api.com.fasterxml.jackson.databind.util.TokenBuffer) self)._mayHaveNativeIds = i0;
                    arg1 = ((api.com.fasterxml.jackson.databind.util.TokenBuffer) arg1).asParser();
                case 10:
                    o0 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).nextToken();
                    if (o0 == null) { block = 12; continue; }
                case 11:
                    ((api.com.fasterxml.jackson.databind.util.TokenBuffer) self).copyCurrentStructure(arg1);
                    block = 10; continue;
                case 12:
                    return self;
            }
        }
    }

    /** asParser()Lcom/fasterxml/jackson/core/JsonParser; */
    public static Object asParser(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.util.TokenBuffer) self)._objectCodec;
        o0 = ((api.com.fasterxml.jackson.databind.util.TokenBuffer) self).asParser$2(o0);
        return o0;
    }

    /** asParser(Lcom/fasterxml/jackson/core/JsonParser;)Lcom/fasterxml/jackson/core/JsonParser; */
    public static Object asParser$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o5 = null, o6 = null;
        int i3 = 0, i4 = 0;
        o6 = api.com.fasterxml.jackson.databind.util.TokenBuffer$Parser.$allocate();
        o1 = ((api.com.fasterxml.jackson.databind.util.TokenBuffer) self)._first;
        o2 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).getCodec();
        i3 = ((api.com.fasterxml.jackson.databind.util.TokenBuffer) self)._hasNativeTypeIds;
        i4 = ((api.com.fasterxml.jackson.databind.util.TokenBuffer) self)._hasNativeObjectIds;
        o5 = ((api.com.fasterxml.jackson.databind.util.TokenBuffer) self)._parentContext;
        o0 = o6;
        ((api.com.fasterxml.jackson.databind.util.TokenBuffer$Parser) o0).$init(o1, o2, i3, i4, o5);
        arg1 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).getTokenLocation();
        ((api.com.fasterxml.jackson.databind.util.TokenBuffer$Parser) o6).setLocation(arg1);
        return o6;
    }

    /** asParser(Lcom/fasterxml/jackson/core/ObjectCodec;)Lcom/fasterxml/jackson/core/JsonParser; */
    public static Object asParser$3(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o5 = null, o6 = null;
        int i3 = 0, i4 = 0;
        o6 = api.com.fasterxml.jackson.databind.util.TokenBuffer$Parser.$allocate();
        o1 = ((api.com.fasterxml.jackson.databind.util.TokenBuffer) self)._first;
        i3 = ((api.com.fasterxml.jackson.databind.util.TokenBuffer) self)._hasNativeTypeIds;
        i4 = ((api.com.fasterxml.jackson.databind.util.TokenBuffer) self)._hasNativeObjectIds;
        o5 = ((api.com.fasterxml.jackson.databind.util.TokenBuffer) self)._parentContext;
        o0 = o6;
        o2 = arg1;
        ((api.com.fasterxml.jackson.databind.util.TokenBuffer$Parser) o0).$init(o1, o2, i3, i4, o5);
        return o6;
    }

    /** asParserOnFirstToken()Lcom/fasterxml/jackson/core/JsonParser; */
    public static Object asParserOnFirstToken(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.util.TokenBuffer) self)._objectCodec;
        o0 = ((api.com.fasterxml.jackson.databind.util.TokenBuffer) self).asParser$2(o0);
        ((api.com.fasterxml.jackson.core.JsonParser) o0).nextToken();
        return o0;
    }

    /** canWriteBinaryNatively()Z */
    public static int canWriteBinaryNatively(Object self) throws Throwable {
        int i0 = 0;
        i0 = 1;
        return i0;
    }

    /** canWriteObjectId()Z */
    public static int canWriteObjectId(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.fasterxml.jackson.databind.util.TokenBuffer) self)._hasNativeObjectIds;
        return i0;
    }

    /** canWriteTypeId()Z */
    public static int canWriteTypeId(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.fasterxml.jackson.databind.util.TokenBuffer) self)._hasNativeTypeIds;
        return i0;
    }

    /** close()V */
    public static void close(Object self) throws Throwable {
        int i0 = 0;
        i0 = 1;
        ((api.com.fasterxml.jackson.databind.util.TokenBuffer) self)._closed = i0;
        return;
    }

    /** copyCurrentEvent(Lcom/fasterxml/jackson/core/JsonParser;)V */
    public static void copyCurrentEvent(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.databind.util.TokenBuffer) self)._mayHaveNativeIds;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    ((api.com.fasterxml.jackson.databind.util.TokenBuffer) self)._checkNativeIds(arg1);
                case 2:
                    o0 = api.com.fasterxml.jackson.databind.util.TokenBuffer$1.$SwitchMap$com$fasterxml$jackson$core$JsonToken;
                    o1 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).currentToken();
                    i1 = ((api.java.lang.Enum) o1).ordinal();
                    i0 = ((int[]) o0)[i1];
                    i1 = 1;
                    switch (i0) {
                        case 1: block = 27; continue;
                        case 2: block = 26; continue;
                        case 3: block = 25; continue;
                        case 4: block = 24; continue;
                        case 5: block = 23; continue;
                        case 6: block = 20; continue;
                        case 7: block = 15; continue;
                        case 8: block = 8; continue;
                        case 9: block = 7; continue;
                        case 10: block = 6; continue;
                        case 11: block = 5; continue;
                        case 12: block = 4; continue;
                    }
                case 3:
                    o0 = api.java.lang.RuntimeException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Internal error: unexpected token: ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    arg1 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).currentToken();
                    ((api.java.lang.StringBuilder) o1).append$2(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.RuntimeException) o0).$init(arg1);
                    throw (Throwable) o0;
                case 4:
                    arg1 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).getEmbeddedObject();
                    ((api.com.fasterxml.jackson.databind.util.TokenBuffer) self).writeObject(arg1);
                    block = 28; continue;
                case 5:
                    ((api.com.fasterxml.jackson.databind.util.TokenBuffer) self).writeNull();
                    block = 28; continue;
                case 6:
                    iA1 = 0;
                    arg1 = null;
                    ((api.com.fasterxml.jackson.databind.util.TokenBuffer) self).writeBoolean(iA1);
                    block = 28; continue;
                case 7:
                    ((api.com.fasterxml.jackson.databind.util.TokenBuffer) self).writeBoolean(i1);
                    block = 28; continue;
                case 8:
                    i0 = ((api.com.fasterxml.jackson.databind.util.TokenBuffer) self)._forceBigDecimal;
                    if (i0 == 0) { block = 10; continue; }
                case 9:
                    arg1 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).getDecimalValue();
                    ((api.com.fasterxml.jackson.databind.util.TokenBuffer) self).writeNumber(arg1);
                    block = 28; continue;
                case 10:
                    o0 = api.com.fasterxml.jackson.databind.util.TokenBuffer$1.$SwitchMap$com$fasterxml$jackson$core$JsonParser$NumberType;
                    o1 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).getNumberType();
                    i1 = ((api.java.lang.Enum) o1).ordinal();
                    i0 = ((int[]) o0)[i1];
                    i1 = 3;
                    if (i0 == i1) { block = 14; continue; }
                case 11:
                    i1 = 4;
                    if (i0 == i1) { block = 13; continue; }
                case 12:
                    l0 = Double.doubleToRawLongBits(((api.com.fasterxml.jackson.core.JsonParser) arg1).getDoubleValue());
                    ((api.com.fasterxml.jackson.databind.util.TokenBuffer) self).writeNumber(Double.longBitsToDouble(l0));
                    block = 28; continue;
                case 13:
                    iA1 = Float.floatToRawIntBits(((api.com.fasterxml.jackson.core.JsonParser) arg1).getFloatValue());
                    ((api.com.fasterxml.jackson.databind.util.TokenBuffer) self).writeNumber(Float.intBitsToFloat(iA1));
                    block = 28; continue;
                case 14:
                    arg1 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).getDecimalValue();
                    ((api.com.fasterxml.jackson.databind.util.TokenBuffer) self).writeNumber(arg1);
                    block = 28; continue;
                case 15:
                    o0 = api.com.fasterxml.jackson.databind.util.TokenBuffer$1.$SwitchMap$com$fasterxml$jackson$core$JsonParser$NumberType;
                    o2 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).getNumberType();
                    i2 = ((api.java.lang.Enum) o2).ordinal();
                    i0 = ((int[]) o0)[i2];
                    if (i0 == i1) { block = 19; continue; }
                case 16:
                    i1 = 2;
                    if (i0 == i1) { block = 18; continue; }
                case 17:
                    l0 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).getLongValue();
                    ((api.com.fasterxml.jackson.databind.util.TokenBuffer) self).writeNumber(l0);
                    block = 28; continue;
                case 18:
                    arg1 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).getBigIntegerValue();
                    ((api.com.fasterxml.jackson.databind.util.TokenBuffer) self).writeNumber$2(arg1);
                    block = 28; continue;
                case 19:
                    iA1 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).getIntValue();
                    ((api.com.fasterxml.jackson.databind.util.TokenBuffer) self).writeNumber(iA1);
                    block = 28; continue;
                case 20:
                    i0 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).hasTextCharacters();
                    if (i0 == 0) { block = 22; continue; }
                case 21:
                    o0 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).getTextCharacters();
                    i1 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).getTextOffset();
                    iA1 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).getTextLength();
                    ((api.com.fasterxml.jackson.databind.util.TokenBuffer) self).writeString(o0, i1, iA1);
                    block = 28; continue;
                case 22:
                    arg1 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).getText();
                    ((api.com.fasterxml.jackson.databind.util.TokenBuffer) self).writeString(arg1);
                    block = 28; continue;
                case 23:
                    arg1 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).currentName();
                    ((api.com.fasterxml.jackson.databind.util.TokenBuffer) self).writeFieldName(arg1);
                    block = 28; continue;
                case 24:
                    ((api.com.fasterxml.jackson.databind.util.TokenBuffer) self).writeEndArray();
                    block = 28; continue;
                case 25:
                    ((api.com.fasterxml.jackson.databind.util.TokenBuffer) self).writeStartArray();
                    block = 28; continue;
                case 26:
                    ((api.com.fasterxml.jackson.databind.util.TokenBuffer) self).writeEndObject();
                    block = 28; continue;
                case 27:
                    ((api.com.fasterxml.jackson.databind.util.TokenBuffer) self).writeStartObject();
                case 28:
                    return;
            }
        }
    }

    /** copyCurrentStructure(Lcom/fasterxml/jackson/core/JsonParser;)V */
    public static void copyCurrentStructure(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).currentToken();
                    o1 = api.com.fasterxml.jackson.core.JsonToken.FIELD_NAME;
                    if (o0 != o1) { block = 4; continue; }
                case 1:
                    i0 = ((api.com.fasterxml.jackson.databind.util.TokenBuffer) self)._mayHaveNativeIds;
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    ((api.com.fasterxml.jackson.databind.util.TokenBuffer) self)._checkNativeIds(arg1);
                case 3:
                    o0 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).currentName();
                    ((api.com.fasterxml.jackson.databind.util.TokenBuffer) self).writeFieldName(o0);
                    o0 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).nextToken();
                    block = 5; continue;
                case 4:
                    if (o0 == null) { block = 19; continue; }
                case 5:
                    o1 = api.com.fasterxml.jackson.databind.util.TokenBuffer$1.$SwitchMap$com$fasterxml$jackson$core$JsonToken;
                    i2 = ((api.java.lang.Enum) o0).ordinal();
                    i1 = ((int[]) o1)[i2];
                    i2 = 1;
                    if (i1 == i2) { block = 15; continue; }
                case 6:
                    i2 = 2;
                    if (i1 == i2) { block = 14; continue; }
                case 7:
                    i2 = 3;
                    if (i1 == i2) { block = 11; continue; }
                case 8:
                    i2 = 4;
                    if (i1 == i2) { block = 10; continue; }
                case 9:
                    ((api.com.fasterxml.jackson.databind.util.TokenBuffer) self)._copyBufferValue(arg1, o0);
                    block = 18; continue;
                case 10:
                    ((api.com.fasterxml.jackson.databind.util.TokenBuffer) self).writeEndArray();
                    block = 18; continue;
                case 11:
                    i0 = ((api.com.fasterxml.jackson.databind.util.TokenBuffer) self)._mayHaveNativeIds;
                    if (i0 == 0) { block = 13; continue; }
                case 12:
                    ((api.com.fasterxml.jackson.databind.util.TokenBuffer) self)._checkNativeIds(arg1);
                case 13:
                    ((api.com.fasterxml.jackson.databind.util.TokenBuffer) self).writeStartArray();
                    ((api.com.fasterxml.jackson.databind.util.TokenBuffer) self)._copyBufferContents(arg1);
                    block = 18; continue;
                case 14:
                    ((api.com.fasterxml.jackson.databind.util.TokenBuffer) self).writeEndObject();
                    block = 18; continue;
                case 15:
                    i0 = ((api.com.fasterxml.jackson.databind.util.TokenBuffer) self)._mayHaveNativeIds;
                    if (i0 == 0) { block = 17; continue; }
                case 16:
                    ((api.com.fasterxml.jackson.databind.util.TokenBuffer) self)._checkNativeIds(arg1);
                case 17:
                    ((api.com.fasterxml.jackson.databind.util.TokenBuffer) self).writeStartObject();
                    ((api.com.fasterxml.jackson.databind.util.TokenBuffer) self)._copyBufferContents(arg1);
                case 18:
                    return;
                case 19:
                    arg1 = api.java.lang.IllegalStateException.$allocate();
                    o0 = "No token available from argument `JsonParser`";
                    ((api.java.lang.IllegalStateException) arg1).$init(o0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** deserialize(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;)Lcom/fasterxml/jackson/databind/util/TokenBuffer; */
    public static Object deserialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.fasterxml.jackson.core.JsonToken.FIELD_NAME;
                    i0 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).hasToken(o0);
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    ((api.com.fasterxml.jackson.databind.util.TokenBuffer) self).copyCurrentStructure(arg1);
                    return self;
                case 2:
                    ((api.com.fasterxml.jackson.databind.util.TokenBuffer) self).writeStartObject();
                case 3:
                    ((api.com.fasterxml.jackson.databind.util.TokenBuffer) self).copyCurrentStructure(arg1);
                    o0 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).nextToken();
                    o1 = api.com.fasterxml.jackson.core.JsonToken.FIELD_NAME;
                    if (o0 == o1) { block = 3; continue; }
                case 4:
                    arg1 = api.com.fasterxml.jackson.core.JsonToken.END_OBJECT;
                    if (o0 == arg1) { block = 6; continue; }
                case 5:
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Expected END_OBJECT after copying contents of a JsonParser into TokenBuffer, got ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append$2(o0);
                    o0 = ((api.java.lang.StringBuilder) o1).$toString();
                    i1 = 0;
                    o1 = null;
                    o1 = new api.java.lang.Object[i1];
                    o2 = api.com.fasterxml.jackson.databind.util.TokenBuffer.class;
                    ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).reportWrongTokenException$3(o2, arg1, o0, o1);
                case 6:
                    ((api.com.fasterxml.jackson.databind.util.TokenBuffer) self).writeEndObject();
                    return self;
            }
        }
    }

    /** disable(Lcom/fasterxml/jackson/core/JsonGenerator$Feature;)Lcom/fasterxml/jackson/core/JsonGenerator; */
    public static Object disable(Object self, Object arg1) throws Throwable {
        int i0 = 0, iA1 = 0;
        i0 = ((api.com.fasterxml.jackson.databind.util.TokenBuffer) self)._generatorFeatures;
        iA1 = ((api.com.fasterxml.jackson.core.JsonGenerator$Feature) arg1).getMask();
        iA1 = ~iA1;
        iA1 = iA1 & i0;
        ((api.com.fasterxml.jackson.databind.util.TokenBuffer) self)._generatorFeatures = iA1;
        return self;
    }

    /** enable(Lcom/fasterxml/jackson/core/JsonGenerator$Feature;)Lcom/fasterxml/jackson/core/JsonGenerator; */
    public static Object enable(Object self, Object arg1) throws Throwable {
        int i0 = 0, iA1 = 0;
        i0 = ((api.com.fasterxml.jackson.databind.util.TokenBuffer) self)._generatorFeatures;
        iA1 = ((api.com.fasterxml.jackson.core.JsonGenerator$Feature) arg1).getMask();
        iA1 = iA1 | i0;
        ((api.com.fasterxml.jackson.databind.util.TokenBuffer) self)._generatorFeatures = iA1;
        return self;
    }

    /** firstToken()Lcom/fasterxml/jackson/core/JsonToken; */
    public static Object firstToken(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = ((api.com.fasterxml.jackson.databind.util.TokenBuffer) self)._first;
        i1 = 0;
        o1 = null;
        o0 = ((api.com.fasterxml.jackson.databind.util.TokenBuffer$Segment) o0).type(i1);
        return o0;
    }

    /** flush()V */
    public static void flush(Object self) throws Throwable {
        return;
    }

    /** forceUseOfBigDecimal(Z)Lcom/fasterxml/jackson/databind/util/TokenBuffer; */
    public static Object forceUseOfBigDecimal(Object self, int arg1) throws Throwable {
        ((api.com.fasterxml.jackson.databind.util.TokenBuffer) self)._forceBigDecimal = arg1;
        return self;
    }

    /** getCodec()Lcom/fasterxml/jackson/core/ObjectCodec; */
    public static Object getCodec(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.util.TokenBuffer) self)._objectCodec;
        return o0;
    }

    /** getFeatureMask()I */
    public static int getFeatureMask(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.fasterxml.jackson.databind.util.TokenBuffer) self)._generatorFeatures;
        return i0;
    }

    /** getOutputContext()Lcom/fasterxml/jackson/core/JsonStreamContext; */
    public static Object getOutputContext(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.util.TokenBuffer) self).getOutputContext();
        return o0;
    }

    /** getOutputContext()Lcom/fasterxml/jackson/core/json/JsonWriteContext; */
    public static Object getOutputContext$2(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.util.TokenBuffer) self)._writeContext;
        return o0;
    }

    /** getWriteCapabilities()Lcom/fasterxml/jackson/core/util/JacksonFeatureSet; */
    public static Object getWriteCapabilities(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.core.JsonGenerator.DEFAULT_WRITE_CAPABILITIES;
        return o0;
    }

    /** isClosed()Z */
    public static int isClosed(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.fasterxml.jackson.databind.util.TokenBuffer) self)._closed;
        return i0;
    }

    /** isEnabled(Lcom/fasterxml/jackson/core/JsonGenerator$Feature;)Z */
    public static int isEnabled(Object self, Object arg1) throws Throwable {
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.databind.util.TokenBuffer) self)._generatorFeatures;
                    iA1 = ((api.com.fasterxml.jackson.core.JsonGenerator$Feature) arg1).getMask();
                    iA1 = iA1 & i0;
                    if (iA1 == 0) { block = 2; continue; }
                case 1:
                    iA1 = 1;
                    block = 3; continue;
                case 2:
                    iA1 = 0;
                    arg1 = null;
                case 3:
                    return iA1;
            }
        }
    }

    /** overrideParentContext(Lcom/fasterxml/jackson/core/JsonStreamContext;)Lcom/fasterxml/jackson/databind/util/TokenBuffer; */
    public static Object overrideParentContext(Object self, Object arg1) throws Throwable {
        ((api.com.fasterxml.jackson.databind.util.TokenBuffer) self)._parentContext = arg1;
        return self;
    }

    /** overrideStdFeatures(II)Lcom/fasterxml/jackson/core/JsonGenerator; */
    public static Object overrideStdFeatures(Object self, int arg1, int arg2) throws Throwable {
        int i0 = 0, i1 = 0;
        i0 = ((api.com.fasterxml.jackson.databind.util.TokenBuffer) self).getFeatureMask();
        i1 = ~arg2;
        i0 = i0 & i1;
        arg1 = arg1 & arg2;
        arg1 = arg1 | i0;
        ((api.com.fasterxml.jackson.databind.util.TokenBuffer) self)._generatorFeatures = arg1;
        return self;
    }

    /** serialize(Lcom/fasterxml/jackson/core/JsonGenerator;)V */
    public static void serialize(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o6 = null, o7 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0;
        long l6 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.util.TokenBuffer) self)._first;
                    i1 = ((api.com.fasterxml.jackson.databind.util.TokenBuffer) self)._mayHaveNativeIds;
                    i2 = 0;
                    o2 = null;
                    i3 = 1;
                    if (i1 == 0) { block = 3; continue; }
                case 1:
                    i4 = ((api.com.fasterxml.jackson.databind.util.TokenBuffer$Segment) o0).hasIds();
                    if (i4 == 0) { block = 3; continue; }
                case 2:
                    i4 = i3;
                    block = 4; continue;
                case 3:
                    i4 = i2;
                case 4:
                    i5 = -1;
                case 5:
                    i5 = i5 + i3;
                    i6 = 16;
                    if (i5 < i6) { block = 13; continue; }
                case 6:
                    o0 = ((api.com.fasterxml.jackson.databind.util.TokenBuffer$Segment) o0).next();
                    if (o0 != null) { block = 8; continue; }
                case 7:
                    block = 14; continue;
                case 8:
                    if (i1 == 0) { block = 11; continue; }
                case 9:
                    i4 = ((api.com.fasterxml.jackson.databind.util.TokenBuffer$Segment) o0).hasIds();
                    if (i4 == 0) { block = 11; continue; }
                case 10:
                    i4 = i3;
                    block = 12; continue;
                case 11:
                    i4 = i2;
                case 12:
                    i5 = i2;
                case 13:
                    o6 = ((api.com.fasterxml.jackson.databind.util.TokenBuffer$Segment) o0).type(i5);
                    if (o6 != null) { block = 15; continue; }
                case 14:
                    return;
                case 15:
                    if (i4 == 0) { block = 20; continue; }
                case 16:
                    o7 = ((api.com.fasterxml.jackson.databind.util.TokenBuffer$Segment) o0).findObjectId(i5);
                    if (o7 == null) { block = 18; continue; }
                case 17:
                    ((api.com.fasterxml.jackson.core.JsonGenerator) arg1).writeObjectId(o7);
                case 18:
                    o7 = ((api.com.fasterxml.jackson.databind.util.TokenBuffer$Segment) o0).findTypeId(i5);
                    if (o7 == null) { block = 20; continue; }
                case 19:
                    ((api.com.fasterxml.jackson.core.JsonGenerator) arg1).writeTypeId(o7);
                case 20:
                    o7 = api.com.fasterxml.jackson.databind.util.TokenBuffer$1.$SwitchMap$com$fasterxml$jackson$core$JsonToken;
                    i6 = ((api.java.lang.Enum) o6).ordinal();
                    i6 = ((int[]) o7)[i6];
                    switch (i6) {
                        case 1: block = 59; continue;
                        case 2: block = 58; continue;
                        case 3: block = 57; continue;
                        case 4: block = 56; continue;
                        case 5: block = 53; continue;
                        case 6: block = 50; continue;
                        case 7: block = 41; continue;
                        case 8: block = 30; continue;
                        case 9: block = 29; continue;
                        case 10: block = 28; continue;
                        case 11: block = 27; continue;
                        case 12: block = 22; continue;
                    }
                case 21:
                    arg1 = api.java.lang.RuntimeException.$allocate();
                    o0 = "Internal error: should never end up through this code path";
                    ((api.java.lang.RuntimeException) arg1).$init(o0);
                    throw (Throwable) arg1;
                case 22:
                    o6 = ((api.com.fasterxml.jackson.databind.util.TokenBuffer$Segment) o0).get(i5);
                    i7 = (o6 instanceof api.com.fasterxml.jackson.databind.util.RawValue ? 1 : 0);
                    if (i7 == 0) { block = 24; continue; }
                case 23:
                    o6 = bridge.Runtime.cast(o6, api.com.fasterxml.jackson.databind.util.RawValue.class);
                    ((api.com.fasterxml.jackson.databind.util.RawValue) o6).serialize(arg1);
                    block = 5; continue;
                case 24:
                    i7 = (o6 instanceof api.com.fasterxml.jackson.databind.JsonSerializable ? 1 : 0);
                    if (i7 == 0) { block = 26; continue; }
                case 25:
                    ((api.com.fasterxml.jackson.core.JsonGenerator) arg1).writeObject(o6);
                    block = 5; continue;
                case 26:
                    ((api.com.fasterxml.jackson.core.JsonGenerator) arg1).writeEmbeddedObject(o6);
                    block = 5; continue;
                case 27:
                    ((api.com.fasterxml.jackson.core.JsonGenerator) arg1).writeNull();
                    block = 5; continue;
                case 28:
                    ((api.com.fasterxml.jackson.core.JsonGenerator) arg1).writeBoolean(i2);
                    block = 5; continue;
                case 29:
                    ((api.com.fasterxml.jackson.core.JsonGenerator) arg1).writeBoolean(i3);
                    block = 5; continue;
                case 30:
                    o6 = ((api.com.fasterxml.jackson.databind.util.TokenBuffer$Segment) o0).get(i5);
                    i7 = (o6 instanceof api.java.lang.Double ? 1 : 0);
                    if (i7 == 0) { block = 32; continue; }
                case 31:
                    o6 = bridge.Runtime.cast(o6, api.java.lang.Double.class);
                    l6 = Double.doubleToRawLongBits(((api.java.lang.Double) o6).doubleValue());
                    ((api.com.fasterxml.jackson.core.JsonGenerator) arg1).writeNumber(Double.longBitsToDouble(l6));
                    block = 5; continue;
                case 32:
                    i7 = (o6 instanceof api.java.math.BigDecimal ? 1 : 0);
                    if (i7 == 0) { block = 34; continue; }
                case 33:
                    o6 = bridge.Runtime.cast(o6, api.java.math.BigDecimal.class);
                    ((api.com.fasterxml.jackson.core.JsonGenerator) arg1).writeNumber(o6);
                    block = 5; continue;
                case 34:
                    i7 = (o6 instanceof api.java.lang.Float ? 1 : 0);
                    if (i7 == 0) { block = 36; continue; }
                case 35:
                    o6 = bridge.Runtime.cast(o6, api.java.lang.Float.class);
                    i6 = Float.floatToRawIntBits(((api.java.lang.Float) o6).floatValue());
                    ((api.com.fasterxml.jackson.core.JsonGenerator) arg1).writeNumber(Float.intBitsToFloat(i6));
                    block = 5; continue;
                case 36:
                    if (o6 != null) { block = 38; continue; }
                case 37:
                    ((api.com.fasterxml.jackson.core.JsonGenerator) arg1).writeNull();
                    block = 5; continue;
                case 38:
                    i7 = (o6 instanceof api.java.lang.String ? 1 : 0);
                    if (i7 == 0) { block = 40; continue; }
                case 39:
                    o6 = bridge.Runtime.cast(o6, api.java.lang.String.class);
                    ((api.com.fasterxml.jackson.core.JsonGenerator) arg1).writeNumber$3(o6);
                    block = 5; continue;
                case 40:
                    o0 = api.com.fasterxml.jackson.core.JsonGenerationException.$allocate();
                    o1 = ((api.java.lang.Object) o6).$getClass();
                    o1 = ((api.java.lang.Class) o1).getName();
                    o1 = new api.java.lang.Object[] {(api.java.lang.Object) o1};
                    o2 = "Unrecognized value type for VALUE_NUMBER_FLOAT: %s, cannot serialize";
                    o1 = api.java.lang.String.format(o2, o1);
                    ((api.com.fasterxml.jackson.core.JsonGenerationException) o0).$init(o1, arg1);
                    throw (Throwable) o0;
                case 41:
                    o6 = ((api.com.fasterxml.jackson.databind.util.TokenBuffer$Segment) o0).get(i5);
                    i7 = (o6 instanceof api.java.lang.Integer ? 1 : 0);
                    if (i7 == 0) { block = 43; continue; }
                case 42:
                    o6 = bridge.Runtime.cast(o6, api.java.lang.Integer.class);
                    i6 = ((api.java.lang.Integer) o6).intValue();
                    ((api.com.fasterxml.jackson.core.JsonGenerator) arg1).writeNumber(i6);
                    block = 5; continue;
                case 43:
                    i7 = (o6 instanceof api.java.math.BigInteger ? 1 : 0);
                    if (i7 == 0) { block = 45; continue; }
                case 44:
                    o6 = bridge.Runtime.cast(o6, api.java.math.BigInteger.class);
                    ((api.com.fasterxml.jackson.core.JsonGenerator) arg1).writeNumber$2(o6);
                    block = 5; continue;
                case 45:
                    i7 = (o6 instanceof api.java.lang.Long ? 1 : 0);
                    if (i7 == 0) { block = 47; continue; }
                case 46:
                    o6 = bridge.Runtime.cast(o6, api.java.lang.Long.class);
                    l6 = ((api.java.lang.Long) o6).longValue();
                    ((api.com.fasterxml.jackson.core.JsonGenerator) arg1).writeNumber(l6);
                    block = 5; continue;
                case 47:
                    i7 = (o6 instanceof api.java.lang.Short ? 1 : 0);
                    if (i7 == 0) { block = 49; continue; }
                case 48:
                    o6 = bridge.Runtime.cast(o6, api.java.lang.Short.class);
                    i6 = ((api.java.lang.Short) o6).shortValue();
                    ((api.com.fasterxml.jackson.core.JsonGenerator) arg1).writeNumber$2(i6);
                    block = 5; continue;
                case 49:
                    o6 = bridge.Runtime.cast(o6, api.java.lang.Number.class);
                    i6 = ((api.java.lang.Number) o6).intValue();
                    ((api.com.fasterxml.jackson.core.JsonGenerator) arg1).writeNumber(i6);
                    block = 5; continue;
                case 50:
                    o6 = ((api.com.fasterxml.jackson.databind.util.TokenBuffer$Segment) o0).get(i5);
                    i7 = (o6 instanceof api.com.fasterxml.jackson.core.SerializableString ? 1 : 0);
                    if (i7 == 0) { block = 52; continue; }
                case 51:
                    o6 = bridge.Runtime.cast(o6, api.com.fasterxml.jackson.core.SerializableString.class);
                    ((api.com.fasterxml.jackson.core.JsonGenerator) arg1).writeString$2(o6);
                    block = 5; continue;
                case 52:
                    o6 = bridge.Runtime.cast(o6, api.java.lang.String.class);
                    ((api.com.fasterxml.jackson.core.JsonGenerator) arg1).writeString(o6);
                    block = 5; continue;
                case 53:
                    o6 = ((api.com.fasterxml.jackson.databind.util.TokenBuffer$Segment) o0).get(i5);
                    i7 = (o6 instanceof api.com.fasterxml.jackson.core.SerializableString ? 1 : 0);
                    if (i7 == 0) { block = 55; continue; }
                case 54:
                    o6 = bridge.Runtime.cast(o6, api.com.fasterxml.jackson.core.SerializableString.class);
                    ((api.com.fasterxml.jackson.core.JsonGenerator) arg1).writeFieldName$2(o6);
                    block = 5; continue;
                case 55:
                    o6 = bridge.Runtime.cast(o6, api.java.lang.String.class);
                    ((api.com.fasterxml.jackson.core.JsonGenerator) arg1).writeFieldName(o6);
                    block = 5; continue;
                case 56:
                    ((api.com.fasterxml.jackson.core.JsonGenerator) arg1).writeEndArray();
                    block = 5; continue;
                case 57:
                    ((api.com.fasterxml.jackson.core.JsonGenerator) arg1).writeStartArray();
                    block = 5; continue;
                case 58:
                    ((api.com.fasterxml.jackson.core.JsonGenerator) arg1).writeEndObject();
                    block = 5; continue;
                case 59:
                    ((api.com.fasterxml.jackson.core.JsonGenerator) arg1).writeStartObject();
                    block = 5; continue;
            }
        }
    }

    /** setCodec(Lcom/fasterxml/jackson/core/ObjectCodec;)Lcom/fasterxml/jackson/core/JsonGenerator; */
    public static Object setCodec(Object self, Object arg1) throws Throwable {
        ((api.com.fasterxml.jackson.databind.util.TokenBuffer) self)._objectCodec = arg1;
        return self;
    }

    /** setFeatureMask(I)Lcom/fasterxml/jackson/core/JsonGenerator; */
    public static Object setFeatureMask(Object self, int arg1) throws Throwable {
        ((api.com.fasterxml.jackson.databind.util.TokenBuffer) self)._generatorFeatures = arg1;
        return self;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null, o5 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "[TokenBuffer: ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = ((api.com.fasterxml.jackson.databind.util.TokenBuffer) self).asParser();
                    i2 = ((api.com.fasterxml.jackson.databind.util.TokenBuffer) self)._hasNativeTypeIds;
                    i3 = 0;
                    o3 = null;
                    if (i2 != 0) { block = 4; continue; }
                case 1:
                    i2 = ((api.com.fasterxml.jackson.databind.util.TokenBuffer) self)._hasNativeObjectIds;
                    if (i2 == 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    i2 = i3;
                    block = 5; continue;
                case 4:
                    i2 = 1;
                case 5:
                    try {
                        o4 = ((api.com.fasterxml.jackson.core.JsonParser) o1).nextToken();
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 6:
                    i5 = 100;
                    if (o4 != null) { block = 10; continue; }
                case 7:
                    if (i3 < i5) { block = 9; continue; }
                case 8:
                    o1 = " ... (truncated ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    i3 = i3 - i5;
                    ((api.java.lang.StringBuilder) o0).append(i3);
                    o1 = " entries)";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                case 9:
                    i1 = 93;
                    ((api.java.lang.StringBuilder) o0).append$3(i1);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    return o0;
                case 10:
                    if (i2 == 0) { block = 13; continue; }
                case 11:
                    try {
                        ((api.com.fasterxml.jackson.databind.util.TokenBuffer) self)._appendNativeIds(o0);
                        block = 13; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 12:
                    try {
                        o0 = caughtError;
                        block = 19; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 13:
                    try {
                        if (i3 >= i5) { block = 18; continue; }
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 14:
                    try {
                        if (i3 <= 0) { block = 16; continue; }
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 15:
                    try {
                        o5 = ", ";
                        ((api.java.lang.StringBuilder) o0).append(o5);
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 16:
                    try {
                        o5 = ((api.java.lang.Object) o4).$toString();
                        ((api.java.lang.StringBuilder) o0).append(o5);
                        o5 = api.com.fasterxml.jackson.core.JsonToken.FIELD_NAME;
                        if (o4 != o5) { block = 18; continue; }
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 17:
                    try {
                        i4 = 40;
                        ((api.java.lang.StringBuilder) o0).append$3(i4);
                        o4 = ((api.com.fasterxml.jackson.core.JsonParser) o1).currentName();
                        ((api.java.lang.StringBuilder) o0).append(o4);
                        i4 = 41;
                        ((api.java.lang.StringBuilder) o0).append$3(i4);
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 18:
                    i3 = i3 + 1;
                    block = 5; continue;
                case 19:
                    o1 = api.java.lang.IllegalStateException.$allocate();
                    ((api.java.lang.IllegalStateException) o1).$init$2(o0);
                    throw (Throwable) o1;
            }
        }
    }

    /** useDefaultPrettyPrinter()Lcom/fasterxml/jackson/core/JsonGenerator; */
    public static Object useDefaultPrettyPrinter(Object self) throws Throwable {
        return self;
    }

    /** version()Lcom/fasterxml/jackson/core/Version; */
    public static Object version(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.databind.cfg.PackageVersion.VERSION;
        return o0;
    }

    /** writeBinary(Lcom/fasterxml/jackson/core/Base64Variant;Ljava/io/InputStream;I)I */
    public static int writeBinary(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        arg1 = api.java.lang.UnsupportedOperationException.$allocate();
        ((api.java.lang.UnsupportedOperationException) arg1).$init();
        throw (Throwable) arg1;
    }

    /** writeBinary(Lcom/fasterxml/jackson/core/Base64Variant;[BII)V */
    public static void writeBinary$2(Object self, Object arg1, Object arg2, int arg3, int arg4) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        arg1 = new byte[arg4];
        i0 = 0;
        o0 = null;
        api.java.lang.System.arraycopy(arg2, arg3, arg1, i0, arg4);
        ((api.com.fasterxml.jackson.databind.util.TokenBuffer) self).writeObject(arg1);
        return;
    }

    /** writeBoolean(Z)V */
    public static void writeBoolean(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == 0) { block = 2; continue; }
                case 1:
                    oA1 = api.com.fasterxml.jackson.core.JsonToken.VALUE_TRUE;
                    block = 3; continue;
                case 2:
                    oA1 = api.com.fasterxml.jackson.core.JsonToken.VALUE_FALSE;
                case 3:
                    ((api.com.fasterxml.jackson.databind.util.TokenBuffer) self)._appendValue(oA1);
                    return;
            }
        }
    }

    /** writeEmbeddedObject(Ljava/lang/Object;)V */
    public static void writeEmbeddedObject(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.core.JsonToken.VALUE_EMBEDDED_OBJECT;
        ((api.com.fasterxml.jackson.databind.util.TokenBuffer) self)._appendValue(o0, arg1);
        return;
    }

    /** writeEndArray()V */
    public static void writeEndArray(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.fasterxml.jackson.core.JsonToken.END_ARRAY;
                    ((api.com.fasterxml.jackson.databind.util.TokenBuffer) self)._appendEndMarker(o0);
                    o0 = ((api.com.fasterxml.jackson.databind.util.TokenBuffer) self)._writeContext;
                    o0 = ((api.com.fasterxml.jackson.core.json.JsonWriteContext) o0).getParent();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.fasterxml.jackson.databind.util.TokenBuffer) self)._writeContext = o0;
                case 2:
                    return;
            }
        }
    }

    /** writeEndObject()V */
    public static void writeEndObject(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.fasterxml.jackson.core.JsonToken.END_OBJECT;
                    ((api.com.fasterxml.jackson.databind.util.TokenBuffer) self)._appendEndMarker(o0);
                    o0 = ((api.com.fasterxml.jackson.databind.util.TokenBuffer) self)._writeContext;
                    o0 = ((api.com.fasterxml.jackson.core.json.JsonWriteContext) o0).getParent();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.fasterxml.jackson.databind.util.TokenBuffer) self)._writeContext = o0;
                case 2:
                    return;
            }
        }
    }

    /** writeFieldName(Lcom/fasterxml/jackson/core/SerializableString;)V */
    public static void writeFieldName(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.com.fasterxml.jackson.databind.util.TokenBuffer) self)._writeContext;
        o1 = ((api.com.fasterxml.jackson.core.SerializableString) arg1).getValue();
        ((api.com.fasterxml.jackson.core.json.JsonWriteContext) o0).writeFieldName(o1);
        ((api.com.fasterxml.jackson.databind.util.TokenBuffer) self)._appendFieldName(arg1);
        return;
    }

    /** writeFieldName(Ljava/lang/String;)V */
    public static void writeFieldName$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.util.TokenBuffer) self)._writeContext;
        ((api.com.fasterxml.jackson.core.json.JsonWriteContext) o0).writeFieldName(arg1);
        ((api.com.fasterxml.jackson.databind.util.TokenBuffer) self)._appendFieldName(arg1);
        return;
    }

    /** writeNull()V */
    public static void writeNull(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.core.JsonToken.VALUE_NULL;
        ((api.com.fasterxml.jackson.databind.util.TokenBuffer) self)._appendValue(o0);
        return;
    }

    /** writeNumber(D)V */
    public static void writeNumber(Object self, double arg1) throws Throwable {
        long bits1 = Double.doubleToRawLongBits(arg1);
        Object o0 = null, oA1 = null;
        o0 = api.com.fasterxml.jackson.core.JsonToken.VALUE_NUMBER_FLOAT;
        oA1 = api.java.lang.Double.valueOf(Double.longBitsToDouble(bits1));
        ((api.com.fasterxml.jackson.databind.util.TokenBuffer) self)._appendValue(o0, oA1);
        return;
    }

    /** writeNumber(F)V */
    public static void writeNumber$2(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        Object o0 = null, oA1 = null;
        o0 = api.com.fasterxml.jackson.core.JsonToken.VALUE_NUMBER_FLOAT;
        oA1 = api.java.lang.Float.valueOf(Float.intBitsToFloat(bits1));
        ((api.com.fasterxml.jackson.databind.util.TokenBuffer) self)._appendValue(o0, oA1);
        return;
    }

    /** writeNumber(I)V */
    public static void writeNumber$3(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = api.com.fasterxml.jackson.core.JsonToken.VALUE_NUMBER_INT;
        oA1 = api.java.lang.Integer.valueOf(arg1);
        ((api.com.fasterxml.jackson.databind.util.TokenBuffer) self)._appendValue(o0, oA1);
        return;
    }

    /** writeNumber(J)V */
    public static void writeNumber$4(Object self, long arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = api.com.fasterxml.jackson.core.JsonToken.VALUE_NUMBER_INT;
        oA1 = api.java.lang.Long.valueOf(arg1);
        ((api.com.fasterxml.jackson.databind.util.TokenBuffer) self)._appendValue(o0, oA1);
        return;
    }

    /** writeNumber(Ljava/lang/String;)V */
    public static void writeNumber$5(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.core.JsonToken.VALUE_NUMBER_FLOAT;
        ((api.com.fasterxml.jackson.databind.util.TokenBuffer) self)._appendValue(o0, arg1);
        return;
    }

    /** writeNumber(Ljava/math/BigDecimal;)V */
    public static void writeNumber$6(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    ((api.com.fasterxml.jackson.databind.util.TokenBuffer) self).writeNull();
                    block = 3; continue;
                case 2:
                    o0 = api.com.fasterxml.jackson.core.JsonToken.VALUE_NUMBER_FLOAT;
                    ((api.com.fasterxml.jackson.databind.util.TokenBuffer) self)._appendValue(o0, arg1);
                case 3:
                    return;
            }
        }
    }

    /** writeNumber(Ljava/math/BigInteger;)V */
    public static void writeNumber$7(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    ((api.com.fasterxml.jackson.databind.util.TokenBuffer) self).writeNull();
                    block = 3; continue;
                case 2:
                    o0 = api.com.fasterxml.jackson.core.JsonToken.VALUE_NUMBER_INT;
                    ((api.com.fasterxml.jackson.databind.util.TokenBuffer) self)._appendValue(o0, arg1);
                case 3:
                    return;
            }
        }
    }

    /** writeNumber(S)V */
    public static void writeNumber$8(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = api.com.fasterxml.jackson.core.JsonToken.VALUE_NUMBER_INT;
        oA1 = api.java.lang.Short.valueOf(arg1);
        ((api.com.fasterxml.jackson.databind.util.TokenBuffer) self)._appendValue(o0, oA1);
        return;
    }

    /** writeObject(Ljava/lang/Object;)V */
    public static void writeObject(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    ((api.com.fasterxml.jackson.databind.util.TokenBuffer) self).writeNull();
                    return;
                case 2:
                    o0 = ((api.java.lang.Object) arg1).$getClass();
                    o1 = byte[].class;
                    if (o0 == o1) { block = 9; continue; }
                case 3:
                    i0 = (arg1 instanceof api.com.fasterxml.jackson.databind.util.RawValue ? 1 : 0);
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    block = 9; continue;
                case 5:
                    o0 = ((api.com.fasterxml.jackson.databind.util.TokenBuffer) self)._objectCodec;
                    if (o0 != null) { block = 7; continue; }
                case 6:
                    o0 = api.com.fasterxml.jackson.core.JsonToken.VALUE_EMBEDDED_OBJECT;
                    ((api.com.fasterxml.jackson.databind.util.TokenBuffer) self)._appendValue(o0, arg1);
                    block = 8; continue;
                case 7:
                    ((api.com.fasterxml.jackson.core.ObjectCodec) o0).writeValue(self, arg1);
                case 8:
                    return;
                case 9:
                    o0 = api.com.fasterxml.jackson.core.JsonToken.VALUE_EMBEDDED_OBJECT;
                    ((api.com.fasterxml.jackson.databind.util.TokenBuffer) self)._appendValue(o0, arg1);
                    return;
            }
        }
    }

    /** writeObjectId(Ljava/lang/Object;)V */
    public static void writeObjectId(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.com.fasterxml.jackson.databind.util.TokenBuffer) self)._objectId = arg1;
        iA1 = 1;
        ((api.com.fasterxml.jackson.databind.util.TokenBuffer) self)._hasNativeId = iA1;
        return;
    }

    /** writeRaw(C)V */
    public static void writeRaw(Object self, int arg1) throws Throwable {
        ((api.com.fasterxml.jackson.databind.util.TokenBuffer) self)._reportUnsupportedOperation();
        return;
    }

    /** writeRaw(Lcom/fasterxml/jackson/core/SerializableString;)V */
    public static void writeRaw$2(Object self, Object arg1) throws Throwable {
        ((api.com.fasterxml.jackson.databind.util.TokenBuffer) self)._reportUnsupportedOperation();
        return;
    }

    /** writeRaw(Ljava/lang/String;)V */
    public static void writeRaw$3(Object self, Object arg1) throws Throwable {
        ((api.com.fasterxml.jackson.databind.util.TokenBuffer) self)._reportUnsupportedOperation();
        return;
    }

    /** writeRaw(Ljava/lang/String;II)V */
    public static void writeRaw$4(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        ((api.com.fasterxml.jackson.databind.util.TokenBuffer) self)._reportUnsupportedOperation();
        return;
    }

    /** writeRaw([CII)V */
    public static void writeRaw$5(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        ((api.com.fasterxml.jackson.databind.util.TokenBuffer) self)._reportUnsupportedOperation();
        return;
    }

    /** writeRawUTF8String([BII)V */
    public static void writeRawUTF8String(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        ((api.com.fasterxml.jackson.databind.util.TokenBuffer) self)._reportUnsupportedOperation();
        return;
    }

    /** writeRawValue(Ljava/lang/String;)V */
    public static void writeRawValue(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.com.fasterxml.jackson.core.JsonToken.VALUE_EMBEDDED_OBJECT;
        o1 = api.com.fasterxml.jackson.databind.util.RawValue.$allocate();
        ((api.com.fasterxml.jackson.databind.util.RawValue) o1).$init(arg1);
        ((api.com.fasterxml.jackson.databind.util.TokenBuffer) self)._appendValue(o0, o1);
        return;
    }

    /** writeRawValue(Ljava/lang/String;II)V */
    public static void writeRawValue$2(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        Object oA2 = null, oA3 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 > 0) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.String) arg1).length();
                    if (arg3 == i0) { block = 3; continue; }
                case 2:
                    arg3 = arg3 + arg2;
                    arg1 = ((api.java.lang.String) arg1).substring(arg2, arg3);
                case 3:
                    oA2 = api.com.fasterxml.jackson.core.JsonToken.VALUE_EMBEDDED_OBJECT;
                    oA3 = api.com.fasterxml.jackson.databind.util.RawValue.$allocate();
                    ((api.com.fasterxml.jackson.databind.util.RawValue) oA3).$init(arg1);
                    ((api.com.fasterxml.jackson.databind.util.TokenBuffer) self)._appendValue(oA2, oA3);
                    return;
            }
        }
    }

    /** writeRawValue([CII)V */
    public static void writeRawValue$3(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.com.fasterxml.jackson.core.JsonToken.VALUE_EMBEDDED_OBJECT;
        o1 = api.java.lang.String.$allocate();
        ((api.java.lang.String) o1).$init(arg1, arg2, arg3);
        ((api.com.fasterxml.jackson.databind.util.TokenBuffer) self)._appendValue(o0, o1);
        return;
    }

    /** writeStartArray()V */
    public static void writeStartArray(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.util.TokenBuffer) self)._writeContext;
        ((api.com.fasterxml.jackson.core.json.JsonWriteContext) o0).writeValue();
        o0 = api.com.fasterxml.jackson.core.JsonToken.START_ARRAY;
        ((api.com.fasterxml.jackson.databind.util.TokenBuffer) self)._appendStartMarker(o0);
        o0 = ((api.com.fasterxml.jackson.databind.util.TokenBuffer) self)._writeContext;
        o0 = ((api.com.fasterxml.jackson.core.json.JsonWriteContext) o0).createChildArrayContext();
        ((api.com.fasterxml.jackson.databind.util.TokenBuffer) self)._writeContext = o0;
        return;
    }

    /** writeStartArray(Ljava/lang/Object;)V */
    public static void writeStartArray$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.util.TokenBuffer) self)._writeContext;
        ((api.com.fasterxml.jackson.core.json.JsonWriteContext) o0).writeValue();
        o0 = api.com.fasterxml.jackson.core.JsonToken.START_ARRAY;
        ((api.com.fasterxml.jackson.databind.util.TokenBuffer) self)._appendStartMarker(o0);
        o0 = ((api.com.fasterxml.jackson.databind.util.TokenBuffer) self)._writeContext;
        arg1 = ((api.com.fasterxml.jackson.core.json.JsonWriteContext) o0).createChildArrayContext(arg1);
        ((api.com.fasterxml.jackson.databind.util.TokenBuffer) self)._writeContext = arg1;
        return;
    }

    /** writeStartArray(Ljava/lang/Object;I)V */
    public static void writeStartArray$3(Object self, Object arg1, int arg2) throws Throwable {
        Object oA2 = null;
        oA2 = ((api.com.fasterxml.jackson.databind.util.TokenBuffer) self)._writeContext;
        ((api.com.fasterxml.jackson.core.json.JsonWriteContext) oA2).writeValue();
        oA2 = api.com.fasterxml.jackson.core.JsonToken.START_ARRAY;
        ((api.com.fasterxml.jackson.databind.util.TokenBuffer) self)._appendStartMarker(oA2);
        oA2 = ((api.com.fasterxml.jackson.databind.util.TokenBuffer) self)._writeContext;
        arg1 = ((api.com.fasterxml.jackson.core.json.JsonWriteContext) oA2).createChildArrayContext(arg1);
        ((api.com.fasterxml.jackson.databind.util.TokenBuffer) self)._writeContext = arg1;
        return;
    }

    /** writeStartObject()V */
    public static void writeStartObject(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.util.TokenBuffer) self)._writeContext;
        ((api.com.fasterxml.jackson.core.json.JsonWriteContext) o0).writeValue();
        o0 = api.com.fasterxml.jackson.core.JsonToken.START_OBJECT;
        ((api.com.fasterxml.jackson.databind.util.TokenBuffer) self)._appendStartMarker(o0);
        o0 = ((api.com.fasterxml.jackson.databind.util.TokenBuffer) self)._writeContext;
        o0 = ((api.com.fasterxml.jackson.core.json.JsonWriteContext) o0).createChildObjectContext();
        ((api.com.fasterxml.jackson.databind.util.TokenBuffer) self)._writeContext = o0;
        return;
    }

    /** writeStartObject(Ljava/lang/Object;)V */
    public static void writeStartObject$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.util.TokenBuffer) self)._writeContext;
        ((api.com.fasterxml.jackson.core.json.JsonWriteContext) o0).writeValue();
        o0 = api.com.fasterxml.jackson.core.JsonToken.START_OBJECT;
        ((api.com.fasterxml.jackson.databind.util.TokenBuffer) self)._appendStartMarker(o0);
        o0 = ((api.com.fasterxml.jackson.databind.util.TokenBuffer) self)._writeContext;
        arg1 = ((api.com.fasterxml.jackson.core.json.JsonWriteContext) o0).createChildObjectContext(arg1);
        ((api.com.fasterxml.jackson.databind.util.TokenBuffer) self)._writeContext = arg1;
        return;
    }

    /** writeStartObject(Ljava/lang/Object;I)V */
    public static void writeStartObject$3(Object self, Object arg1, int arg2) throws Throwable {
        Object oA2 = null;
        oA2 = ((api.com.fasterxml.jackson.databind.util.TokenBuffer) self)._writeContext;
        ((api.com.fasterxml.jackson.core.json.JsonWriteContext) oA2).writeValue();
        oA2 = api.com.fasterxml.jackson.core.JsonToken.START_OBJECT;
        ((api.com.fasterxml.jackson.databind.util.TokenBuffer) self)._appendStartMarker(oA2);
        oA2 = ((api.com.fasterxml.jackson.databind.util.TokenBuffer) self)._writeContext;
        arg1 = ((api.com.fasterxml.jackson.core.json.JsonWriteContext) oA2).createChildObjectContext(arg1);
        ((api.com.fasterxml.jackson.databind.util.TokenBuffer) self)._writeContext = arg1;
        return;
    }

    /** writeString(Lcom/fasterxml/jackson/core/SerializableString;)V */
    public static void writeString(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    ((api.com.fasterxml.jackson.databind.util.TokenBuffer) self).writeNull();
                    block = 3; continue;
                case 2:
                    o0 = api.com.fasterxml.jackson.core.JsonToken.VALUE_STRING;
                    ((api.com.fasterxml.jackson.databind.util.TokenBuffer) self)._appendValue(o0, arg1);
                case 3:
                    return;
            }
        }
    }

    /** writeString(Ljava/lang/String;)V */
    public static void writeString$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    ((api.com.fasterxml.jackson.databind.util.TokenBuffer) self).writeNull();
                    block = 3; continue;
                case 2:
                    o0 = api.com.fasterxml.jackson.core.JsonToken.VALUE_STRING;
                    ((api.com.fasterxml.jackson.databind.util.TokenBuffer) self)._appendValue(o0, arg1);
                case 3:
                    return;
            }
        }
    }

    /** writeString([CII)V */
    public static void writeString$3(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null;
        o0 = api.java.lang.String.$allocate();
        ((api.java.lang.String) o0).$init(arg1, arg2, arg3);
        ((api.com.fasterxml.jackson.databind.util.TokenBuffer) self).writeString(o0);
        return;
    }

    /** writeTree(Lcom/fasterxml/jackson/core/TreeNode;)V */
    public static void writeTree(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    ((api.com.fasterxml.jackson.databind.util.TokenBuffer) self).writeNull();
                    return;
                case 2:
                    o0 = ((api.com.fasterxml.jackson.databind.util.TokenBuffer) self)._objectCodec;
                    if (o0 != null) { block = 4; continue; }
                case 3:
                    o0 = api.com.fasterxml.jackson.core.JsonToken.VALUE_EMBEDDED_OBJECT;
                    ((api.com.fasterxml.jackson.databind.util.TokenBuffer) self)._appendValue(o0, arg1);
                    block = 5; continue;
                case 4:
                    ((api.com.fasterxml.jackson.core.ObjectCodec) o0).writeTree(self, arg1);
                case 5:
                    return;
            }
        }
    }

    /** writeTypeId(Ljava/lang/Object;)V */
    public static void writeTypeId(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.com.fasterxml.jackson.databind.util.TokenBuffer) self)._typeId = arg1;
        iA1 = 1;
        ((api.com.fasterxml.jackson.databind.util.TokenBuffer) self)._hasNativeId = iA1;
        return;
    }

    /** writeUTF8String([BII)V */
    public static void writeUTF8String(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        ((api.com.fasterxml.jackson.databind.util.TokenBuffer) self)._reportUnsupportedOperation();
        return;
    }
}
