package lowered.com.fasterxml.jackson.databind.deser.std;

/** EnumDeserializer.java (com.fasterxml.jackson.databind.deser.std.EnumDeserializer) */
public final class EnumDeserializer {
    public static final long serialVersionUID = 1L;
    /** Ljava/lang/Boolean; */
    public Object _caseInsensitive;
    /** Ljava/lang/Enum; */
    public Object _enumDefaultValue;
    /** [Ljava/lang/Object; */
    public Object[] _enumsByIndex;
    /** Lcom/fasterxml/jackson/databind/util/CompactStringObjectMap; */
    public Object _lookupByName;
    /** Lcom/fasterxml/jackson/databind/util/CompactStringObjectMap; */
    public Object _lookupByToString;

    /** <init>(Lcom/fasterxml/jackson/databind/deser/std/EnumDeserializer;Ljava/lang/Boolean;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        ((api.com.fasterxml.jackson.databind.deser.std.StdScalarDeserializer) self).$init$2(arg1);
        o0 = ((api.com.fasterxml.jackson.databind.deser.std.EnumDeserializer) arg1)._lookupByName;
        ((api.com.fasterxml.jackson.databind.deser.std.EnumDeserializer) self)._lookupByName = o0;
        o0 = ((api.com.fasterxml.jackson.databind.deser.std.EnumDeserializer) arg1)._enumsByIndex;
        ((api.com.fasterxml.jackson.databind.deser.std.EnumDeserializer) self)._enumsByIndex = o0;
        arg1 = ((api.com.fasterxml.jackson.databind.deser.std.EnumDeserializer) arg1)._enumDefaultValue;
        ((api.com.fasterxml.jackson.databind.deser.std.EnumDeserializer) self)._enumDefaultValue = arg1;
        ((api.com.fasterxml.jackson.databind.deser.std.EnumDeserializer) self)._caseInsensitive = arg2;
        return;
    }

    /** <init>(Lcom/fasterxml/jackson/databind/util/EnumResolver;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.com.fasterxml.jackson.databind.deser.std.EnumDeserializer) self).$init(arg1, o0);
        return;
    }

    /** <init>(Lcom/fasterxml/jackson/databind/util/EnumResolver;Ljava/lang/Boolean;)V */
    public static void initialize$3(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.util.EnumResolver) arg1).getEnumClass();
        ((api.com.fasterxml.jackson.databind.deser.std.StdScalarDeserializer) self).$init(o0);
        o0 = ((api.com.fasterxml.jackson.databind.util.EnumResolver) arg1).constructLookup();
        ((api.com.fasterxml.jackson.databind.deser.std.EnumDeserializer) self)._lookupByName = o0;
        o0 = ((api.com.fasterxml.jackson.databind.util.EnumResolver) arg1).getRawEnums();
        ((api.com.fasterxml.jackson.databind.deser.std.EnumDeserializer) self)._enumsByIndex = o0;
        arg1 = ((api.com.fasterxml.jackson.databind.util.EnumResolver) arg1).getDefaultValue();
        ((api.com.fasterxml.jackson.databind.deser.std.EnumDeserializer) self)._enumDefaultValue = arg1;
        ((api.com.fasterxml.jackson.databind.deser.std.EnumDeserializer) self)._caseInsensitive = arg2;
        return;
    }

    /** _deserializeAltString(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;Lcom/fasterxml/jackson/databind/util/CompactStringObjectMap;Ljava/lang/String;)Ljava/lang/Object; */
    public static Object _deserializeAltString(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0, iA3 = 0, iA4 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.java.lang.String) arg4).trim();
                    i0 = ((api.java.lang.String) arg1).isEmpty();
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 8; continue; }
                case 1:
                    iA1 = ((api.java.lang.String) arg4).isEmpty();
                    if (iA1 == 0) { block = 3; continue; }
                case 2:
                    o4 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self)._findCoercionFromEmptyString(arg2);
                    o5 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self).handledType();
                    o7 = "empty String (\"\")";
                    o2 = self;
                    o3 = arg2;
                    o6 = arg4;
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) o2)._checkCoercionFail(o3, o4, o5, o6, o7);
                    block = 4; continue;
                case 3:
                    o4 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self)._findCoercionFromBlankString(arg2);
                    o5 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self).handledType();
                    o7 = "blank String (all whitespace)";
                    o2 = self;
                    o3 = arg2;
                    o6 = arg4;
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) o2)._checkCoercionFail(o3, o4, o5, o6, o7);
                case 4:
                    arg3 = api.com.fasterxml.jackson.databind.deser.std.EnumDeserializer$1.$SwitchMap$com$fasterxml$jackson$databind$cfg$CoercionAction;
                    iA1 = ((api.java.lang.Enum) arg1).ordinal();
                    iA1 = ((int[]) arg3)[iA1];
                    iA3 = 2;
                    if (iA1 == iA3) { block = 7; continue; }
                case 5:
                    iA3 = 3;
                    if (iA1 == iA3) { block = 7; continue; }
                case 6:
                    return o1;
                case 7:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.std.EnumDeserializer) self).getEmptyValue(arg2);
                    return arg1;
                case 8:
                    arg4 = api.java.lang.Boolean.TRUE;
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.EnumDeserializer) self)._caseInsensitive;
                    iA4 = ((api.java.lang.Boolean) arg4).$equals(o0);
                    if (iA4 == 0) { block = 11; continue; }
                case 9:
                    arg4 = ((api.com.fasterxml.jackson.databind.util.CompactStringObjectMap) arg3).findCaseInsensitive(arg1);
                    if (arg4 == null) { block = 20; continue; }
                case 10:
                    return arg4;
                case 11:
                    arg4 = api.com.fasterxml.jackson.databind.DeserializationFeature.FAIL_ON_NUMBERS_FOR_ENUMS;
                    iA4 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).isEnabled$2(arg4);
                    if (iA4 != 0) { block = 20; continue; }
                case 12:
                    iA4 = 0;
                    arg4 = null;
                    i0 = ((api.java.lang.String) arg1).charAt(iA4);
                    i2 = 48;
                    if (i0 < i2) { block = 20; continue; }
                case 13:
                    i2 = 57;
                    if (i0 > i2) { block = 20; continue; }
                case 14:
                    try {
                        i0 = api.java.lang.Integer.parseInt(arg1);
                        o2 = api.com.fasterxml.jackson.databind.MapperFeature.ALLOW_COERCION_OF_SCALARS;
                        i2 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).isEnabled(o2);
                        if (i2 != 0) { block = 16; continue; }
                    } catch (caught.api.java.lang.NumberFormatException error) {
                        caughtError = error;
                        block = 20; continue;
                    }
                case 15:
                    try {
                        o0 = ((api.com.fasterxml.jackson.databind.deser.std.EnumDeserializer) self)._enumClass();
                        o2 = "value looks like quoted Enum index, but `MapperFeature.ALLOW_COERCION_OF_SCALARS` prevents use";
                        arg4 = new api.java.lang.Object[iA4];
                        arg1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).handleWeirdStringValue(o0, arg1, o2, arg4);
                        return arg1;
                    } catch (caught.api.java.lang.NumberFormatException error) {
                        caughtError = error;
                        block = 20; continue;
                    }
                case 16:
                    try {
                        if (i0 < 0) { block = 20; continue; }
                    } catch (caught.api.java.lang.NumberFormatException error) {
                        caughtError = error;
                        block = 20; continue;
                    }
                case 17:
                    try {
                        arg4 = ((api.com.fasterxml.jackson.databind.deser.std.EnumDeserializer) self)._enumsByIndex;
                        i2 = java.lang.reflect.Array.getLength(arg4);
                        if (i0 >= i2) { block = 20; continue; }
                    } catch (caught.api.java.lang.NumberFormatException error) {
                        caughtError = error;
                        block = 20; continue;
                    }
                case 18:
                    try {
                        arg1 = ((Object[]) arg4)[i0];
                    } catch (caught.api.java.lang.NumberFormatException error) {
                        caughtError = error;
                        block = 20; continue;
                    }
                case 19:
                    return arg1;
                case 20:
                    arg4 = ((api.com.fasterxml.jackson.databind.deser.std.EnumDeserializer) self)._enumDefaultValue;
                    if (arg4 == null) { block = 23; continue; }
                case 21:
                    arg4 = api.com.fasterxml.jackson.databind.DeserializationFeature.READ_UNKNOWN_ENUM_VALUES_USING_DEFAULT_VALUE;
                    iA4 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).isEnabled$2(arg4);
                    if (iA4 == 0) { block = 23; continue; }
                case 22:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.std.EnumDeserializer) self)._enumDefaultValue;
                    return arg1;
                case 23:
                    arg4 = api.com.fasterxml.jackson.databind.DeserializationFeature.READ_UNKNOWN_ENUM_VALUES_AS_NULL;
                    iA4 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).isEnabled$2(arg4);
                    if (iA4 != 0) { block = 25; continue; }
                case 24:
                    arg4 = ((api.com.fasterxml.jackson.databind.deser.std.EnumDeserializer) self)._enumClass();
                    arg3 = ((api.com.fasterxml.jackson.databind.util.CompactStringObjectMap) arg3).keys();
                    arg3 = new api.java.lang.Object[] {(api.java.lang.Object) arg3};
                    o0 = "not one of the values accepted for Enum class: %s";
                    arg1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).handleWeirdStringValue(arg4, arg1, o0, arg3);
                    return arg1;
                case 25:
                    return o1;
            }
        }
    }

    /** deserializerForCreator(Lcom/fasterxml/jackson/databind/DeserializationConfig;Ljava/lang/Class;Lcom/fasterxml/jackson/databind/introspect/AnnotatedMethod;)Lcom/fasterxml/jackson/databind/JsonDeserializer; */
    public static Object deserializerForCreator(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        arg1 = api.com.fasterxml.jackson.databind.deser.std.EnumDeserializer.deserializerForCreator(arg1, arg2, arg3, o0, o0);
        return arg1;
    }

    /** deserializerForCreator(Lcom/fasterxml/jackson/databind/DeserializationConfig;Ljava/lang/Class;Lcom/fasterxml/jackson/databind/introspect/AnnotatedMethod;Lcom/fasterxml/jackson/databind/deser/ValueInstantiator;[Lcom/fasterxml/jackson/databind/deser/SettableBeanProperty;)Lcom/fasterxml/jackson/databind/JsonDeserializer; */
    public static Object deserializerForCreator$2(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) arg1).canOverrideAccessModifiers();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedMethod) arg3).getMember();
                    o1 = api.com.fasterxml.jackson.databind.MapperFeature.OVERRIDE_PUBLIC_ACCESS_MODIFIERS;
                    iA0 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) arg1).isEnabled(o1);
                    api.com.fasterxml.jackson.databind.util.ClassUtil.checkAndFixAccess(o0, iA0);
                case 2:
                    arg1 = api.com.fasterxml.jackson.databind.deser.std.FactoryBasedEnumDeserializer.$allocate();
                    i0 = 0;
                    o0 = null;
                    o4 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedMethod) arg3).getParameterType(i0);
                    o1 = arg1;
                    o2 = arg2;
                    o3 = arg3;
                    o5 = arg4;
                    o6 = arg5;
                    ((api.com.fasterxml.jackson.databind.deser.std.FactoryBasedEnumDeserializer) o1).$init(o2, o3, o4, o5, o6);
                    return arg1;
            }
        }
    }

    /** deserializerForNoArgsCreator(Lcom/fasterxml/jackson/databind/DeserializationConfig;Ljava/lang/Class;Lcom/fasterxml/jackson/databind/introspect/AnnotatedMethod;)Lcom/fasterxml/jackson/databind/JsonDeserializer; */
    public static Object deserializerForNoArgsCreator(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) arg1).canOverrideAccessModifiers();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedMethod) arg3).getMember();
                    o1 = api.com.fasterxml.jackson.databind.MapperFeature.OVERRIDE_PUBLIC_ACCESS_MODIFIERS;
                    iA0 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) arg1).isEnabled(o1);
                    api.com.fasterxml.jackson.databind.util.ClassUtil.checkAndFixAccess(o0, iA0);
                case 2:
                    arg1 = api.com.fasterxml.jackson.databind.deser.std.FactoryBasedEnumDeserializer.$allocate();
                    ((api.com.fasterxml.jackson.databind.deser.std.FactoryBasedEnumDeserializer) arg1).$init(arg2, arg3);
                    return arg1;
            }
        }
    }

    /** _deserializeOther(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;)Ljava/lang/Object; */
    public static Object _deserializeOther(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.fasterxml.jackson.core.JsonToken.START_ARRAY;
                    i0 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).hasToken(o0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self)._deserializeFromArray(arg1, arg2);
                    return arg1;
                case 2:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.EnumDeserializer) self)._enumClass();
                    arg1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).handleUnexpectedToken$2(o0, arg1);
                    return arg1;
            }
        }
    }

    /** _enumClass()Ljava/lang/Class; */
    public static Object _enumClass(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self).handledType();
        return o0;
    }

    /** _fromInteger(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;I)Ljava/lang/Object; */
    public static Object _fromInteger(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, oA3 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.std.EnumDeserializer) self).logicalType();
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self).handledType();
                    o1 = api.com.fasterxml.jackson.databind.cfg.CoercionInputShape.Integer;
                    arg1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).findCoercionAction(arg1, o0, o1);
                    o0 = api.com.fasterxml.jackson.databind.cfg.CoercionAction.Fail;
                    if (arg1 != o0) { block = 4; continue; }
                case 1:
                    o0 = api.com.fasterxml.jackson.databind.DeserializationFeature.FAIL_ON_NUMBERS_FOR_ENUMS;
                    i0 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).isEnabled$2(o0);
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.std.EnumDeserializer) self)._enumClass();
                    oA3 = api.java.lang.Integer.valueOf(arg3);
                    i0 = 0;
                    o0 = null;
                    o0 = new api.java.lang.Object[i0];
                    o1 = "not allowed to deserialize Enum value out of number: disable DeserializationConfig.DeserializationFeature.FAIL_ON_NUMBERS_FOR_ENUMS to allow";
                    arg1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).handleWeirdNumberValue(arg1, oA3, o1, o0);
                    return arg1;
                case 3:
                    o5 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self).handledType();
                    o6 = api.java.lang.Integer.valueOf(arg3);
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "Integer value (";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append(arg3);
                    o1 = ")";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o7 = ((api.java.lang.StringBuilder) o0).$toString();
                    o2 = self;
                    o3 = arg2;
                    o4 = arg1;
                    ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) o2)._checkCoercionFail(o3, o4, o5, o6, o7);
                case 4:
                    o0 = api.com.fasterxml.jackson.databind.deser.std.EnumDeserializer$1.$SwitchMap$com$fasterxml$jackson$databind$cfg$CoercionAction;
                    iA1 = ((api.java.lang.Enum) arg1).ordinal();
                    iA1 = ((int[]) o0)[iA1];
                    i0 = 0;
                    o0 = null;
                    i1 = 1;
                    if (iA1 == i1) { block = 16; continue; }
                case 5:
                    i2 = 2;
                    if (iA1 == i2) { block = 15; continue; }
                case 6:
                    if (arg3 < 0) { block = 9; continue; }
                case 7:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.std.EnumDeserializer) self)._enumsByIndex;
                    i2 = java.lang.reflect.Array.getLength(arg1);
                    if (arg3 >= i2) { block = 9; continue; }
                case 8:
                    arg1 = ((Object[]) arg1)[arg3];
                    return arg1;
                case 9:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.std.EnumDeserializer) self)._enumDefaultValue;
                    if (arg1 == null) { block = 12; continue; }
                case 10:
                    arg1 = api.com.fasterxml.jackson.databind.DeserializationFeature.READ_UNKNOWN_ENUM_VALUES_USING_DEFAULT_VALUE;
                    iA1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).isEnabled$2(arg1);
                    if (iA1 == 0) { block = 12; continue; }
                case 11:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.std.EnumDeserializer) self)._enumDefaultValue;
                    return arg1;
                case 12:
                    arg1 = api.com.fasterxml.jackson.databind.DeserializationFeature.READ_UNKNOWN_ENUM_VALUES_AS_NULL;
                    iA1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).isEnabled$2(arg1);
                    if (iA1 != 0) { block = 14; continue; }
                case 13:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.std.EnumDeserializer) self)._enumClass();
                    oA3 = api.java.lang.Integer.valueOf(arg3);
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.EnumDeserializer) self)._enumsByIndex;
                    i0 = java.lang.reflect.Array.getLength(o0);
                    i0 = i0 - i1;
                    o0 = api.java.lang.Integer.valueOf(i0);
                    o0 = new api.java.lang.Object[] {(api.java.lang.Object) o0};
                    o1 = "index value outside legal index range [0..%s]";
                    arg1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).handleWeirdNumberValue(arg1, oA3, o1, o0);
                    return arg1;
                case 14:
                    return o0;
                case 15:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.std.EnumDeserializer) self).getEmptyValue(arg2);
                    return arg1;
                case 16:
                    return o0;
            }
        }
    }

    /** _fromString(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;Ljava/lang/String;)Ljava/lang/Object; */
    public static Object _fromString(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.fasterxml.jackson.databind.DeserializationFeature.READ_ENUMS_USING_TO_STRING;
                    i0 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).isEnabled$2(o0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.EnumDeserializer) self)._getToStringLookup(arg2);
                    block = 3; continue;
                case 2:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.EnumDeserializer) self)._lookupByName;
                case 3:
                    o1 = ((api.com.fasterxml.jackson.databind.util.CompactStringObjectMap) o0).find(arg3);
                    if (o1 != null) { block = 9; continue; }
                case 4:
                    o1 = ((api.java.lang.String) arg3).trim();
                    if (o1 == arg3) { block = 8; continue; }
                case 5:
                    arg3 = ((api.com.fasterxml.jackson.databind.util.CompactStringObjectMap) o0).find(o1);
                    if (arg3 != null) { block = 7; continue; }
                case 6:
                    block = 8; continue;
                case 7:
                    o1 = arg3;
                    block = 9; continue;
                case 8:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.std.EnumDeserializer) self)._deserializeAltString(arg1, arg2, o0, o1);
                    return arg1;
                case 9:
                    return o1;
            }
        }
    }

    /** _getToStringLookup(Lcom/fasterxml/jackson/databind/DeserializationContext;)Lcom/fasterxml/jackson/databind/util/CompactStringObjectMap; */
    public static Object _getToStringLookup(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.EnumDeserializer) self)._lookupByToString;
                    if (o0 != null) { block = 7; continue; }
                case 1:
                    bridge.Runtime.lock(self);
                case 2:
                    try {
                        arg1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg1).getConfig();
                        o0 = ((api.com.fasterxml.jackson.databind.deser.std.EnumDeserializer) self)._enumClass();
                        arg1 = api.com.fasterxml.jackson.databind.util.EnumResolver.constructUsingToString(arg1, o0);
                        o0 = ((api.com.fasterxml.jackson.databind.util.EnumResolver) arg1).constructLookup();
                        bridge.Runtime.unlock(self);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    ((api.com.fasterxml.jackson.databind.deser.std.EnumDeserializer) self)._lookupByToString = o0;
                    block = 7; continue;
                case 4:
                    arg1 = caughtError;
                case 5:
                    try {
                        bridge.Runtime.unlock(self);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 6:
                    throw (Throwable) arg1;
                case 7:
                    return o0;
            }
        }
    }

    /** createContextual(Lcom/fasterxml/jackson/databind/DeserializationContext;Lcom/fasterxml/jackson/databind/BeanProperty;)Lcom/fasterxml/jackson/databind/JsonDeserializer; */
    public static Object createContextual(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self).handledType();
                    o1 = api.com.fasterxml.jackson.annotation.JsonFormat$Feature.ACCEPT_CASE_INSENSITIVE_PROPERTIES;
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self).findFormatFeature(arg1, arg2, o0, o1);
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.std.EnumDeserializer) self)._caseInsensitive;
                case 2:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.std.EnumDeserializer) self).withResolved(arg1);
                    return arg1;
            }
        }
    }

    /** deserialize(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;)Ljava/lang/Object; */
    public static Object deserialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.fasterxml.jackson.core.JsonToken.VALUE_STRING;
                    i0 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).hasToken(o0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).getText();
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.std.EnumDeserializer) self)._fromString(arg1, arg2, o0);
                    return arg1;
                case 2:
                    o0 = api.com.fasterxml.jackson.core.JsonToken.VALUE_NUMBER_INT;
                    i0 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).hasToken(o0);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    i0 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).getIntValue();
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.std.EnumDeserializer) self)._fromInteger(arg1, arg2, i0);
                    return arg1;
                case 4:
                    i0 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).isExpectedStartObjectToken();
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self)._valueClass;
                    o0 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).extractScalarFromObject(arg1, self, o0);
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.std.EnumDeserializer) self)._fromString(arg1, arg2, o0);
                    return arg1;
                case 6:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.std.EnumDeserializer) self)._deserializeOther(arg1, arg2);
                    return arg1;
            }
        }
    }

    /** getEmptyValue(Lcom/fasterxml/jackson/databind/DeserializationContext;)Ljava/lang/Object; */
    public static Object getEmptyValue(Object self, Object arg1) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.databind.deser.std.EnumDeserializer) self)._enumDefaultValue;
        return arg1;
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
        o0 = api.com.fasterxml.jackson.databind.type.LogicalType.Enum;
        return o0;
    }

    /** withResolved(Ljava/lang/Boolean;)Lcom/fasterxml/jackson/databind/deser/std/EnumDeserializer; */
    public static Object withResolved(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.EnumDeserializer) self)._caseInsensitive;
                    i0 = api.java.util.Objects.$equals(o0, arg1);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return self;
                case 2:
                    o0 = api.com.fasterxml.jackson.databind.deser.std.EnumDeserializer.$allocate();
                    ((api.com.fasterxml.jackson.databind.deser.std.EnumDeserializer) o0).$init$2(self, arg1);
                    return o0;
            }
        }
    }
}
