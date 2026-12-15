package lowered.com.fasterxml.jackson.databind.deser.std;

/** EnumSetDeserializer.java (com.fasterxml.jackson.databind.deser.std.EnumSetDeserializer) */
public final class EnumSetDeserializer {
    public static final long serialVersionUID = 1L;
    /** Lcom/fasterxml/jackson/databind/JsonDeserializer; */
    public Object _enumDeserializer;
    /** Lcom/fasterxml/jackson/databind/JavaType; */
    public Object _enumType;
    /** Lcom/fasterxml/jackson/databind/deser/NullValueProvider; */
    public Object _nullProvider;
    public boolean _skipNullValues;
    /** Ljava/lang/Boolean; */
    public Object _unwrapSingle;

    /** <init>(Lcom/fasterxml/jackson/databind/JavaType;Lcom/fasterxml/jackson/databind/JsonDeserializer;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.util.EnumSet.class;
                    ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self).$init$2(o0);
                    ((api.com.fasterxml.jackson.databind.deser.std.EnumSetDeserializer) self)._enumType = arg1;
                    i0 = ((api.com.fasterxml.jackson.databind.JavaType) arg1).isEnumType();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    ((api.com.fasterxml.jackson.databind.deser.std.EnumSetDeserializer) self)._enumDeserializer = arg2;
                    iA1 = 0;
                    arg1 = null;
                    ((api.com.fasterxml.jackson.databind.deser.std.EnumSetDeserializer) self)._unwrapSingle = arg1;
                    ((api.com.fasterxml.jackson.databind.deser.std.EnumSetDeserializer) self)._nullProvider = arg1;
                    iA1 = 0;
                    arg1 = null;
                    ((api.com.fasterxml.jackson.databind.deser.std.EnumSetDeserializer) self)._skipNullValues = iA1;
                    return;
                case 2:
                    arg2 = api.java.lang.IllegalArgumentException.$allocate();
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "Type ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append$2(arg1);
                    arg1 = " not Java Enum type";
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.java.lang.IllegalArgumentException) arg2).$init(arg1);
                    throw (Throwable) arg2;
            }
        }
    }

    /** <init>(Lcom/fasterxml/jackson/databind/deser/std/EnumSetDeserializer;Lcom/fasterxml/jackson/databind/JsonDeserializer;Lcom/fasterxml/jackson/databind/deser/NullValueProvider;Ljava/lang/Boolean;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        int iA1 = 0;
        ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self).$init$3(arg1);
        arg1 = ((api.com.fasterxml.jackson.databind.deser.std.EnumSetDeserializer) arg1)._enumType;
        ((api.com.fasterxml.jackson.databind.deser.std.EnumSetDeserializer) self)._enumType = arg1;
        ((api.com.fasterxml.jackson.databind.deser.std.EnumSetDeserializer) self)._enumDeserializer = arg2;
        ((api.com.fasterxml.jackson.databind.deser.std.EnumSetDeserializer) self)._nullProvider = arg3;
        iA1 = api.com.fasterxml.jackson.databind.deser.impl.NullsConstantProvider.isSkipper(arg3);
        ((api.com.fasterxml.jackson.databind.deser.std.EnumSetDeserializer) self)._skipNullValues = iA1;
        ((api.com.fasterxml.jackson.databind.deser.std.EnumSetDeserializer) self)._unwrapSingle = arg4;
        return;
    }

    /** <init>(Lcom/fasterxml/jackson/databind/deser/std/EnumSetDeserializer;Lcom/fasterxml/jackson/databind/JsonDeserializer;Ljava/lang/Boolean;)V */
    public static void initialize$3(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.deser.std.EnumSetDeserializer) arg1)._nullProvider;
        ((api.com.fasterxml.jackson.databind.deser.std.EnumSetDeserializer) self).$init(arg1, arg2, o0, arg3);
        return;
    }

    /** constructSet()Ljava/util/EnumSet; */
    public static Object constructSet(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.deser.std.EnumSetDeserializer) self)._enumType;
        o0 = ((api.com.fasterxml.jackson.databind.JavaType) o0).getRawClass();
        o0 = api.java.util.EnumSet.noneOf(o0);
        return o0;
    }

    /** _deserialize(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;Ljava/util/EnumSet;)Ljava/util/EnumSet; */
    public static Object _deserialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, iA2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).nextToken();
                        o1 = api.com.fasterxml.jackson.core.JsonToken.END_ARRAY;
                        if (o0 == o1) { block = 10; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 1:
                    try {
                        o1 = api.com.fasterxml.jackson.core.JsonToken.VALUE_NULL;
                        if (o0 != o1) { block = 6; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 2:
                    try {
                        i0 = ((api.com.fasterxml.jackson.databind.deser.std.EnumSetDeserializer) self)._skipNullValues;
                        if (i0 == 0) { block = 4; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 3:
                    try {
                        block = 0; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    try {
                        o0 = ((api.com.fasterxml.jackson.databind.deser.std.EnumSetDeserializer) self)._nullProvider;
                        o0 = ((api.com.fasterxml.jackson.databind.deser.NullValueProvider) o0).getNullValue(arg2);
                        o0 = bridge.Runtime.cast(o0, api.java.lang.Enum.class);
                        block = 7; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 5:
                    try {
                        arg1 = caughtError;
                        block = 11; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 6:
                    try {
                        o0 = ((api.com.fasterxml.jackson.databind.deser.std.EnumSetDeserializer) self)._enumDeserializer;
                        o0 = ((api.com.fasterxml.jackson.databind.JsonDeserializer) o0).deserialize(arg1, arg2);
                        o0 = bridge.Runtime.cast(o0, api.java.lang.Enum.class);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 7:
                    try {
                        if (o0 == null) { block = 0; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 8:
                    try {
                        ((api.java.util.AbstractCollection) arg3).add(o0);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 9:
                    block = 0; continue;
                case 10:
                    return arg3;
                case 11:
                    iA2 = ((api.java.util.AbstractCollection) arg3).size();
                    arg1 = api.com.fasterxml.jackson.databind.JsonMappingException.wrapWithPath(arg1, arg3, iA2);
                    throw (Throwable) arg1;
            }
        }
    }

    /** createContextual(Lcom/fasterxml/jackson/databind/DeserializationContext;Lcom/fasterxml/jackson/databind/BeanProperty;)Lcom/fasterxml/jackson/databind/JsonDeserializer; */
    public static Object createContextual(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.util.EnumSet.class;
                    o1 = api.com.fasterxml.jackson.annotation.JsonFormat$Feature.ACCEPT_SINGLE_VALUE_AS_ARRAY;
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self).findFormatFeature(arg1, arg2, o0, o1);
                    o1 = ((api.com.fasterxml.jackson.databind.deser.std.EnumSetDeserializer) self)._enumDeserializer;
                    if (o1 != null) { block = 2; continue; }
                case 1:
                    o1 = ((api.com.fasterxml.jackson.databind.deser.std.EnumSetDeserializer) self)._enumType;
                    o1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg1).findContextualValueDeserializer(o1, arg2);
                    block = 3; continue;
                case 2:
                    o2 = ((api.com.fasterxml.jackson.databind.deser.std.EnumSetDeserializer) self)._enumType;
                    o1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg1).handleSecondaryContextualization(o1, arg2, o2);
                case 3:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self).findContentNullProvider(arg1, arg2, o1);
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.std.EnumSetDeserializer) self).withResolved(o1, arg1, o0);
                    return arg1;
            }
        }
    }

    /** deserialize(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;)Ljava/lang/Object; */
    public static Object deserialize(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.databind.deser.std.EnumSetDeserializer) self).deserialize(arg1, arg2);
        return arg1;
    }

    /** deserialize(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object deserialize$2(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        arg3 = bridge.Runtime.cast(arg3, api.java.util.EnumSet.class);
        arg1 = ((api.com.fasterxml.jackson.databind.deser.std.EnumSetDeserializer) self).deserialize(arg1, arg2, arg3);
        return arg1;
    }

    /** deserialize(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;)Ljava/util/EnumSet; */
    public static Object deserialize$3(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.EnumSetDeserializer) self).constructSet();
                    i1 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).isExpectedStartArrayToken();
                    if (i1 != 0) { block = 2; continue; }
                case 1:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.std.EnumSetDeserializer) self).handleNonArray(arg1, arg2, o0);
                    return arg1;
                case 2:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.std.EnumSetDeserializer) self)._deserialize(arg1, arg2, o0);
                    return arg1;
            }
        }
    }

    /** deserialize(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;Ljava/util/EnumSet;)Ljava/util/EnumSet; */
    public static Object deserialize$4(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).isExpectedStartArrayToken();
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.std.EnumSetDeserializer) self).handleNonArray(arg1, arg2, arg3);
                    return arg1;
                case 2:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.std.EnumSetDeserializer) self)._deserialize(arg1, arg2, arg3);
                    return arg1;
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
        o0 = api.com.fasterxml.jackson.databind.util.AccessPattern.DYNAMIC;
        return o0;
    }

    /** getEmptyValue(Lcom/fasterxml/jackson/databind/DeserializationContext;)Ljava/lang/Object; */
    public static Object getEmptyValue(Object self, Object arg1) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.databind.deser.std.EnumSetDeserializer) self).constructSet();
        return arg1;
    }

    /** handleNonArray(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;Ljava/util/EnumSet;)Ljava/util/EnumSet; */
    public static Object handleNonArray(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, iA2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.EnumSetDeserializer) self)._unwrapSingle;
                    o1 = api.java.lang.Boolean.TRUE;
                    if (o0 == o1) { block = 5; continue; }
                case 1:
                    if (o0 != null) { block = 4; continue; }
                case 2:
                    o0 = api.com.fasterxml.jackson.databind.DeserializationFeature.ACCEPT_SINGLE_VALUE_AS_ARRAY;
                    i0 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).isEnabled$2(o0);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    arg3 = api.java.util.EnumSet.class;
                    arg1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).handleUnexpectedToken$2(arg3, arg1);
                    arg1 = bridge.Runtime.cast(arg1, api.java.util.EnumSet.class);
                    return arg1;
                case 5:
                    o0 = api.com.fasterxml.jackson.core.JsonToken.VALUE_NULL;
                    i0 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).hasToken(o0);
                    if (i0 == 0) { block = 7; continue; }
                case 6:
                    arg3 = ((api.com.fasterxml.jackson.databind.deser.std.EnumSetDeserializer) self)._enumType;
                    arg1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).handleUnexpectedToken(arg3, arg1);
                    arg1 = bridge.Runtime.cast(arg1, api.java.util.EnumSet.class);
                    return arg1;
                case 7:
                    try {
                        o0 = ((api.com.fasterxml.jackson.databind.deser.std.EnumSetDeserializer) self)._enumDeserializer;
                        arg1 = ((api.com.fasterxml.jackson.databind.JsonDeserializer) o0).deserialize(arg1, arg2);
                        arg1 = bridge.Runtime.cast(arg1, api.java.lang.Enum.class);
                        if (arg1 == null) { block = 11; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 8:
                    try {
                        ((api.java.util.AbstractCollection) arg3).add(arg1);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 9:
                    block = 11; continue;
                case 10:
                    arg1 = caughtError;
                    block = 12; continue;
                case 11:
                    return arg3;
                case 12:
                    iA2 = ((api.java.util.AbstractCollection) arg3).size();
                    arg1 = api.com.fasterxml.jackson.databind.JsonMappingException.wrapWithPath(arg1, arg3, iA2);
                    throw (Throwable) arg1;
            }
        }
    }

    /** isCachable()Z */
    public static int isCachable(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.EnumSetDeserializer) self)._enumType;
                    o0 = ((api.com.fasterxml.jackson.databind.JavaType) o0).getValueHandler();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    return i0;
                case 2:
                    i0 = 1;
                    return i0;
            }
        }
    }

    /** logicalType()Lcom/fasterxml/jackson/databind/type/LogicalType; */
    public static Object logicalType(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.databind.type.LogicalType.Collection;
        return o0;
    }

    /** supportsUpdate(Lcom/fasterxml/jackson/databind/DeserializationConfig;)Ljava/lang/Boolean; */
    public static Object supportsUpdate(Object self, Object arg1) throws Throwable {
        arg1 = api.java.lang.Boolean.TRUE;
        return arg1;
    }

    /** withDeserializer(Lcom/fasterxml/jackson/databind/JsonDeserializer;)Lcom/fasterxml/jackson/databind/deser/std/EnumSetDeserializer; */
    public static Object withDeserializer(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.EnumSetDeserializer) self)._enumDeserializer;
                    if (o0 != arg1) { block = 2; continue; }
                case 1:
                    return self;
                case 2:
                    o0 = api.com.fasterxml.jackson.databind.deser.std.EnumSetDeserializer.$allocate();
                    o1 = ((api.com.fasterxml.jackson.databind.deser.std.EnumSetDeserializer) self)._nullProvider;
                    o2 = ((api.com.fasterxml.jackson.databind.deser.std.EnumSetDeserializer) self)._unwrapSingle;
                    ((api.com.fasterxml.jackson.databind.deser.std.EnumSetDeserializer) o0).$init(self, arg1, o1, o2);
                    return o0;
            }
        }
    }

    /** withResolved(Lcom/fasterxml/jackson/databind/JsonDeserializer;Lcom/fasterxml/jackson/databind/deser/NullValueProvider;Ljava/lang/Boolean;)Lcom/fasterxml/jackson/databind/deser/std/EnumSetDeserializer; */
    public static Object withResolved(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.EnumSetDeserializer) self)._unwrapSingle;
                    i0 = api.java.util.Objects.$equals(o0, arg3);
                    if (i0 == 0) { block = 4; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.EnumSetDeserializer) self)._enumDeserializer;
                    if (o0 != arg1) { block = 4; continue; }
                case 2:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.EnumSetDeserializer) self)._nullProvider;
                    if (o0 != arg1) { block = 4; continue; }
                case 3:
                    return self;
                case 4:
                    o0 = api.com.fasterxml.jackson.databind.deser.std.EnumSetDeserializer.$allocate();
                    ((api.com.fasterxml.jackson.databind.deser.std.EnumSetDeserializer) o0).$init(self, arg1, arg2, arg3);
                    return o0;
            }
        }
    }

    /** withResolved(Lcom/fasterxml/jackson/databind/JsonDeserializer;Ljava/lang/Boolean;)Lcom/fasterxml/jackson/databind/deser/std/EnumSetDeserializer; */
    public static Object withResolved$2(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.deser.std.EnumSetDeserializer) self)._nullProvider;
        arg1 = ((api.com.fasterxml.jackson.databind.deser.std.EnumSetDeserializer) self).withResolved(arg1, o0, arg2);
        return arg1;
    }
}
