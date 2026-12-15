package lowered.com.fasterxml.jackson.databind.deser.std;

/** StringArrayDeserializer.java (com.fasterxml.jackson.databind.deser.std.StringArrayDeserializer) */
public final class StringArrayDeserializer {
    /** [Ljava/lang/String; */
    public static String[] NO_STRINGS;
    /** Lcom/fasterxml/jackson/databind/deser/std/StringArrayDeserializer; */
    public static Object instance;
    public static final long serialVersionUID = 2L;
    /** Lcom/fasterxml/jackson/databind/JsonDeserializer; */
    public Object _elementDeserializer;
    /** Lcom/fasterxml/jackson/databind/deser/NullValueProvider; */
    public Object _nullProvider;
    public boolean _skipNullValues;
    /** Ljava/lang/Boolean; */
    public Object _unwrapSingle;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        o0 = new api.java.lang.String[i0];
        api.com.fasterxml.jackson.databind.deser.std.StringArrayDeserializer.NO_STRINGS = o0;
        o0 = api.com.fasterxml.jackson.databind.deser.std.StringArrayDeserializer.$allocate();
        ((api.com.fasterxml.jackson.databind.deser.std.StringArrayDeserializer) o0).$init();
        api.com.fasterxml.jackson.databind.deser.std.StringArrayDeserializer.instance = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.com.fasterxml.jackson.databind.deser.std.StringArrayDeserializer) self).$init(o0, o0, o0);
        return;
    }

    /** <init>(Lcom/fasterxml/jackson/databind/JsonDeserializer;Lcom/fasterxml/jackson/databind/deser/NullValueProvider;Ljava/lang/Boolean;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = api.java.lang.String[].class;
        ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self).$init$2(o0);
        ((api.com.fasterxml.jackson.databind.deser.std.StringArrayDeserializer) self)._elementDeserializer = arg1;
        ((api.com.fasterxml.jackson.databind.deser.std.StringArrayDeserializer) self)._nullProvider = arg2;
        ((api.com.fasterxml.jackson.databind.deser.std.StringArrayDeserializer) self)._unwrapSingle = arg3;
        iA1 = api.com.fasterxml.jackson.databind.deser.impl.NullsConstantProvider.isSkipper(arg2);
        ((api.com.fasterxml.jackson.databind.deser.std.StringArrayDeserializer) self)._skipNullValues = iA1;
        return;
    }

    /** handleNonArray(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;)[Ljava/lang/String; */
    public static Object handleNonArray(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.StringArrayDeserializer) self)._unwrapSingle;
                    o1 = api.java.lang.Boolean.TRUE;
                    if (o0 == o1) { block = 7; continue; }
                case 1:
                    if (o0 != null) { block = 4; continue; }
                case 2:
                    o0 = api.com.fasterxml.jackson.databind.DeserializationFeature.ACCEPT_SINGLE_VALUE_AS_ARRAY;
                    i0 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).isEnabled$2(o0);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    block = 7; continue;
                case 4:
                    o0 = api.com.fasterxml.jackson.core.JsonToken.VALUE_STRING;
                    i0 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).hasToken(o0);
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self)._deserializeFromString(arg1, arg2);
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.String[].class);
                    return arg1;
                case 6:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self)._valueClass;
                    arg1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).handleUnexpectedToken$2(o0, arg1);
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.String[].class);
                    return arg1;
                case 7:
                    o0 = api.com.fasterxml.jackson.core.JsonToken.VALUE_NULL;
                    i0 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).hasToken(o0);
                    if (i0 == 0) { block = 9; continue; }
                case 8:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.std.StringArrayDeserializer) self)._nullProvider;
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.NullValueProvider) arg1).getNullValue(arg2);
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.String.class);
                    block = 10; continue;
                case 9:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self)._parseString(arg1, arg2);
                case 10:
                    arg1 = new api.java.lang.String[] {(api.java.lang.String) arg1};
                    return arg1;
            }
        }
    }

    /** _deserializeCustom(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;[Ljava/lang/String;)[Ljava/lang/String; */
    public static Object _deserializeCustom(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o5 = null, o6 = null;
        int i2 = 0, i3 = 0, i5 = 0, i6 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.lang.String.class;
                    o1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).leaseObjectBuffer();
                    i2 = 0;
                    o2 = null;
                    if (arg3 != null) { block = 2; continue; }
                case 1:
                    arg3 = ((api.com.fasterxml.jackson.databind.util.ObjectBuffer) o1).resetAndStart();
                    i3 = i2;
                    block = 3; continue;
                case 2:
                    i3 = java.lang.reflect.Array.getLength(arg3);
                    arg3 = ((api.com.fasterxml.jackson.databind.util.ObjectBuffer) o1).resetAndStart(arg3, i3);
                case 3:
                    o4 = ((api.com.fasterxml.jackson.databind.deser.std.StringArrayDeserializer) self)._elementDeserializer;
                case 4:
                    try {
                        o5 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).nextTextValue();
                        if (o5 != null) { block = 14; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 5:
                    try {
                        o5 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).currentToken();
                        o6 = api.com.fasterxml.jackson.core.JsonToken.END_ARRAY;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 6:
                    if (o5 != o6) { block = 8; continue; }
                case 7:
                    arg1 = ((api.com.fasterxml.jackson.databind.util.ObjectBuffer) o1).completeAndClearBuffer(arg3, i3, o0);
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.String[].class);
                    ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).returnObjectBuffer(o1);
                    return arg1;
                case 8:
                    try {
                        o6 = api.com.fasterxml.jackson.core.JsonToken.VALUE_NULL;
                        if (o5 != o6) { block = 13; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 9:
                    try {
                        i5 = ((api.com.fasterxml.jackson.databind.deser.std.StringArrayDeserializer) self)._skipNullValues;
                        if (i5 == 0) { block = 11; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 10:
                    try {
                        block = 4; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 11:
                    try {
                        o5 = ((api.com.fasterxml.jackson.databind.deser.std.StringArrayDeserializer) self)._nullProvider;
                        o5 = ((api.com.fasterxml.jackson.databind.deser.NullValueProvider) o5).getNullValue(arg2);
                        o5 = bridge.Runtime.cast(o5, api.java.lang.String.class);
                        block = 15; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 12:
                    try {
                        arg1 = caughtError;
                        block = 22; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 13:
                    try {
                        o5 = ((api.com.fasterxml.jackson.databind.JsonDeserializer) o4).deserialize(arg1, arg2);
                        o5 = bridge.Runtime.cast(o5, api.java.lang.String.class);
                        block = 15; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 14:
                    try {
                        o5 = ((api.com.fasterxml.jackson.databind.JsonDeserializer) o4).deserialize(arg1, arg2);
                        o5 = bridge.Runtime.cast(o5, api.java.lang.String.class);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 15:
                    try {
                        i6 = java.lang.reflect.Array.getLength(arg3);
                        if (i3 < i6) { block = 18; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 16:
                    try {
                        arg3 = ((api.com.fasterxml.jackson.databind.util.ObjectBuffer) o1).appendCompletedChunk(arg3);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 17:
                    i3 = i2;
                case 18:
                    i6 = i3 + 1;
                case 19:
                    try {
                        ((Object[]) arg3)[i3] = o5;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 21; continue;
                    }
                case 20:
                    i3 = i6;
                    block = 4; continue;
                case 21:
                    arg1 = caughtError;
                    i3 = i6;
                case 22:
                    arg1 = api.com.fasterxml.jackson.databind.JsonMappingException.wrapWithPath(arg1, o0, i3);
                    throw (Throwable) arg1;
            }
        }
    }

    /** createContextual(Lcom/fasterxml/jackson/databind/DeserializationContext;Lcom/fasterxml/jackson/databind/BeanProperty;)Lcom/fasterxml/jackson/databind/JsonDeserializer; */
    public static Object createContextual(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.StringArrayDeserializer) self)._elementDeserializer;
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self).findConvertingContentDeserializer(arg1, arg2, o0);
                    o1 = api.java.lang.String.class;
                    o1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg1).constructType(o1);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg1).findContextualValueDeserializer(o1, arg2);
                    block = 3; continue;
                case 2:
                    o0 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg1).handleSecondaryContextualization(o0, arg2, o1);
                case 3:
                    o1 = api.java.lang.String[].class;
                    o2 = api.com.fasterxml.jackson.annotation.JsonFormat$Feature.ACCEPT_SINGLE_VALUE_AS_ARRAY;
                    o1 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self).findFormatFeature(arg1, arg2, o1, o2);
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self).findContentNullProvider(arg1, arg2, o0);
                    if (o0 == null) { block = 6; continue; }
                case 4:
                    iA2 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self).isDefaultDeserializer(o0);
                    if (iA2 == 0) { block = 6; continue; }
                case 5:
                    i0 = 0;
                    o0 = null;
                case 6:
                    arg2 = ((api.com.fasterxml.jackson.databind.deser.std.StringArrayDeserializer) self)._elementDeserializer;
                    if (arg2 != o0) { block = 10; continue; }
                case 7:
                    arg2 = ((api.com.fasterxml.jackson.databind.deser.std.StringArrayDeserializer) self)._unwrapSingle;
                    iA2 = api.java.util.Objects.$equals(arg2, o1);
                    if (iA2 == 0) { block = 10; continue; }
                case 8:
                    arg2 = ((api.com.fasterxml.jackson.databind.deser.std.StringArrayDeserializer) self)._nullProvider;
                    if (arg2 != arg1) { block = 10; continue; }
                case 9:
                    return self;
                case 10:
                    arg2 = api.com.fasterxml.jackson.databind.deser.std.StringArrayDeserializer.$allocate();
                    ((api.com.fasterxml.jackson.databind.deser.std.StringArrayDeserializer) arg2).$init(o0, arg1, o1);
                    return arg2;
            }
        }
    }

    /** deserialize(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;)Ljava/lang/Object; */
    public static Object deserialize(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.databind.deser.std.StringArrayDeserializer) self).deserialize(arg1, arg2);
        return arg1;
    }

    /** deserialize(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object deserialize$2(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        arg3 = bridge.Runtime.cast(arg3, api.java.lang.String[].class);
        arg1 = ((api.com.fasterxml.jackson.databind.deser.std.StringArrayDeserializer) self).deserialize(arg1, arg2, arg3);
        return arg1;
    }

    /** deserialize(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;)[Ljava/lang/String; */
    public static Object deserialize$3(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o5 = null;
        int i0 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, iA2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).isExpectedStartArrayToken();
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.std.StringArrayDeserializer) self).handleNonArray(arg1, arg2);
                    return arg1;
                case 2:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.StringArrayDeserializer) self)._elementDeserializer;
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    i0 = 0;
                    o0 = null;
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.std.StringArrayDeserializer) self)._deserializeCustom(arg1, arg2, o0);
                    return arg1;
                case 4:
                    o0 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).leaseObjectBuffer();
                    o1 = ((api.com.fasterxml.jackson.databind.util.ObjectBuffer) o0).resetAndStart();
                    i2 = 0;
                    o2 = null;
                    i3 = i2;
                case 5:
                    try {
                        o4 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).nextTextValue();
                        if (o4 != null) { block = 15; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 13; continue;
                    }
                case 6:
                    try {
                        o4 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).currentToken();
                        o5 = api.com.fasterxml.jackson.core.JsonToken.END_ARRAY;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 13; continue;
                    }
                case 7:
                    if (o4 != o5) { block = 9; continue; }
                case 8:
                    arg1 = api.java.lang.String.class;
                    arg1 = ((api.com.fasterxml.jackson.databind.util.ObjectBuffer) o0).completeAndClearBuffer(o1, i3, arg1);
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.String[].class);
                    ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).returnObjectBuffer(o0);
                    return arg1;
                case 9:
                    try {
                        o5 = api.com.fasterxml.jackson.core.JsonToken.VALUE_NULL;
                        if (o4 != o5) { block = 14; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 13; continue;
                    }
                case 10:
                    try {
                        i4 = ((api.com.fasterxml.jackson.databind.deser.std.StringArrayDeserializer) self)._skipNullValues;
                        if (i4 == 0) { block = 12; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 13; continue;
                    }
                case 11:
                    try {
                        block = 5; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 13; continue;
                    }
                case 12:
                    try {
                        o4 = ((api.com.fasterxml.jackson.databind.deser.std.StringArrayDeserializer) self)._nullProvider;
                        o4 = ((api.com.fasterxml.jackson.databind.deser.NullValueProvider) o4).getNullValue(arg2);
                        o4 = bridge.Runtime.cast(o4, api.java.lang.String.class);
                        block = 15; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 13; continue;
                    }
                case 13:
                    try {
                        arg1 = caughtError;
                        block = 22; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 13; continue;
                    }
                case 14:
                    try {
                        o4 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self)._parseString(arg1, arg2);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 13; continue;
                    }
                case 15:
                    try {
                        i5 = java.lang.reflect.Array.getLength(o1);
                        if (i3 < i5) { block = 18; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 13; continue;
                    }
                case 16:
                    try {
                        o1 = ((api.com.fasterxml.jackson.databind.util.ObjectBuffer) o0).appendCompletedChunk(o1);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 13; continue;
                    }
                case 17:
                    i3 = i2;
                case 18:
                    i5 = i3 + 1;
                case 19:
                    try {
                        ((Object[]) o1)[i3] = o4;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 21; continue;
                    }
                case 20:
                    i3 = i5;
                    block = 5; continue;
                case 21:
                    arg1 = caughtError;
                    i3 = i5;
                case 22:
                    iA2 = ((api.com.fasterxml.jackson.databind.util.ObjectBuffer) o0).bufferedSize();
                    iA2 = iA2 + i3;
                    arg1 = api.com.fasterxml.jackson.databind.JsonMappingException.wrapWithPath(arg1, o1, iA2);
                    throw (Throwable) arg1;
            }
        }
    }

    /** deserialize(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;[Ljava/lang/String;)[Ljava/lang/String; */
    public static Object deserialize$4(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, iA2 = 0, iA3 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).isExpectedStartArrayToken();
                    i1 = 0;
                    o1 = null;
                    if (i0 != 0) { block = 4; continue; }
                case 1:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.std.StringArrayDeserializer) self).handleNonArray(arg1, arg2);
                    if (arg1 != null) { block = 3; continue; }
                case 2:
                    return arg3;
                case 3:
                    iA2 = java.lang.reflect.Array.getLength(arg3);
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    i0 = i0 + iA2;
                    o0 = new api.java.lang.String[i0];
                    api.java.lang.System.arraycopy(arg3, i1, o0, i1, iA2);
                    iA3 = java.lang.reflect.Array.getLength(arg1);
                    api.java.lang.System.arraycopy(arg1, i1, o0, iA2, iA3);
                    return o0;
                case 4:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.StringArrayDeserializer) self)._elementDeserializer;
                    if (o0 == null) { block = 6; continue; }
                case 5:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.std.StringArrayDeserializer) self)._deserializeCustom(arg1, arg2, arg3);
                    return arg1;
                case 6:
                    o0 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).leaseObjectBuffer();
                    i2 = java.lang.reflect.Array.getLength(arg3);
                    arg3 = ((api.com.fasterxml.jackson.databind.util.ObjectBuffer) o0).resetAndStart(arg3, i2);
                case 7:
                    try {
                        o3 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).nextTextValue();
                        if (o3 != null) { block = 17; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 14; continue;
                    }
                case 8:
                    try {
                        o3 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).currentToken();
                        o4 = api.com.fasterxml.jackson.core.JsonToken.END_ARRAY;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 14; continue;
                    }
                case 9:
                    if (o3 != o4) { block = 11; continue; }
                case 10:
                    arg1 = api.java.lang.String.class;
                    arg1 = ((api.com.fasterxml.jackson.databind.util.ObjectBuffer) o0).completeAndClearBuffer(arg3, i2, arg1);
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.String[].class);
                    ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).returnObjectBuffer(o0);
                    return arg1;
                case 11:
                    try {
                        o4 = api.com.fasterxml.jackson.core.JsonToken.VALUE_NULL;
                        if (o3 != o4) { block = 16; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 14; continue;
                    }
                case 12:
                    try {
                        i3 = ((api.com.fasterxml.jackson.databind.deser.std.StringArrayDeserializer) self)._skipNullValues;
                        if (i3 == 0) { block = 15; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 14; continue;
                    }
                case 13:
                    try {
                        arg1 = api.com.fasterxml.jackson.databind.deser.std.StringArrayDeserializer.NO_STRINGS;
                        return arg1;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 14; continue;
                    }
                case 14:
                    try {
                        arg1 = caughtError;
                        block = 24; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 14; continue;
                    }
                case 15:
                    try {
                        o3 = ((api.com.fasterxml.jackson.databind.deser.std.StringArrayDeserializer) self)._nullProvider;
                        o3 = ((api.com.fasterxml.jackson.databind.deser.NullValueProvider) o3).getNullValue(arg2);
                        o3 = bridge.Runtime.cast(o3, api.java.lang.String.class);
                        block = 17; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 14; continue;
                    }
                case 16:
                    try {
                        o3 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self)._parseString(arg1, arg2);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 14; continue;
                    }
                case 17:
                    try {
                        i4 = java.lang.reflect.Array.getLength(arg3);
                        if (i2 < i4) { block = 20; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 14; continue;
                    }
                case 18:
                    try {
                        arg3 = ((api.com.fasterxml.jackson.databind.util.ObjectBuffer) o0).appendCompletedChunk(arg3);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 14; continue;
                    }
                case 19:
                    i2 = i1;
                case 20:
                    i4 = i2 + 1;
                case 21:
                    try {
                        ((Object[]) arg3)[i2] = o3;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 23; continue;
                    }
                case 22:
                    i2 = i4;
                    block = 7; continue;
                case 23:
                    arg1 = caughtError;
                    i2 = i4;
                case 24:
                    iA2 = ((api.com.fasterxml.jackson.databind.util.ObjectBuffer) o0).bufferedSize();
                    iA2 = iA2 + i2;
                    arg1 = api.com.fasterxml.jackson.databind.JsonMappingException.wrapWithPath(arg1, arg3, iA2);
                    throw (Throwable) arg1;
            }
        }
    }

    /** deserializeWithType(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;Lcom/fasterxml/jackson/databind/jsontype/TypeDeserializer;)Ljava/lang/Object; */
    public static Object deserializeWithType(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.databind.jsontype.TypeDeserializer) arg3).deserializeTypedFromArray(arg1, arg2);
        return arg1;
    }

    /** getEmptyAccessPattern()Lcom/fasterxml/jackson/databind/util/AccessPattern; */
    public static Object getEmptyAccessPattern(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.databind.util.AccessPattern.CONSTANT;
        return o0;
    }

    /** getEmptyValue(Lcom/fasterxml/jackson/databind/DeserializationContext;)Ljava/lang/Object; */
    public static Object getEmptyValue(Object self, Object arg1) throws Throwable {
        arg1 = api.com.fasterxml.jackson.databind.deser.std.StringArrayDeserializer.NO_STRINGS;
        return arg1;
    }

    /** logicalType()Lcom/fasterxml/jackson/databind/type/LogicalType; */
    public static Object logicalType(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.databind.type.LogicalType.Array;
        return o0;
    }

    /** supportsUpdate(Lcom/fasterxml/jackson/databind/DeserializationConfig;)Ljava/lang/Boolean; */
    public static Object supportsUpdate(Object self, Object arg1) throws Throwable {
        arg1 = api.java.lang.Boolean.TRUE;
        return arg1;
    }
}
