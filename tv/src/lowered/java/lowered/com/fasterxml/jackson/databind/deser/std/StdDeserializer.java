package lowered.com.fasterxml.jackson.databind.deser.std;

/** StdDeserializer.java (com.fasterxml.jackson.databind.deser.std.StdDeserializer) */
public final class StdDeserializer {
    public static final int F_MASK_ACCEPT_ARRAYS = 0;
    public static final int F_MASK_INT_COERCIONS = 0;
    public static final long serialVersionUID = 1L;
    /** Ljava/lang/Class; */
    public Object _valueClass;
    /** Lcom/fasterxml/jackson/databind/JavaType; */
    public Object _valueType;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        o0 = api.com.fasterxml.jackson.databind.DeserializationFeature.USE_BIG_INTEGER_FOR_INTS;
        i0 = ((api.com.fasterxml.jackson.databind.DeserializationFeature) o0).getMask();
        o1 = api.com.fasterxml.jackson.databind.DeserializationFeature.USE_LONG_FOR_INTS;
        i1 = ((api.com.fasterxml.jackson.databind.DeserializationFeature) o1).getMask();
        i0 = i0 | i1;
        api.com.fasterxml.jackson.databind.deser.std.StdDeserializer.F_MASK_INT_COERCIONS = i0;
        o0 = api.com.fasterxml.jackson.databind.DeserializationFeature.UNWRAP_SINGLE_VALUE_ARRAYS;
        i0 = ((api.com.fasterxml.jackson.databind.DeserializationFeature) o0).getMask();
        o1 = api.com.fasterxml.jackson.databind.DeserializationFeature.ACCEPT_EMPTY_ARRAY_AS_NULL_OBJECT;
        i1 = ((api.com.fasterxml.jackson.databind.DeserializationFeature) o1).getMask();
        i0 = i0 | i1;
        api.com.fasterxml.jackson.databind.deser.std.StdDeserializer.F_MASK_ACCEPT_ARRAYS = i0;
        return;
    }

    /** <init>(Lcom/fasterxml/jackson/databind/JavaType;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.com.fasterxml.jackson.databind.JsonDeserializer) self).$init();
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    o0 = api.java.lang.Object.class;
                    block = 3; continue;
                case 2:
                    o0 = ((api.com.fasterxml.jackson.databind.JavaType) arg1).getRawClass();
                case 3:
                    ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self)._valueClass = o0;
                    ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self)._valueType = arg1;
                    return;
            }
        }
    }

    /** <init>(Lcom/fasterxml/jackson/databind/deser/std/StdDeserializer;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        ((api.com.fasterxml.jackson.databind.JsonDeserializer) self).$init();
        o0 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) arg1)._valueClass;
        ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self)._valueClass = o0;
        arg1 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) arg1)._valueType;
        ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self)._valueType = arg1;
        return;
    }

    /** <init>(Ljava/lang/Class;)V */
    public static void initialize$3(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.com.fasterxml.jackson.databind.JsonDeserializer) self).$init();
        ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self)._valueClass = arg1;
        iA1 = 0;
        arg1 = null;
        ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self)._valueType = arg1;
        return;
    }

    /** _isBlank(Ljava/lang/String;)Z */
    public static int _isBlank(Object arg1) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.lang.String) arg1).length();
                    i1 = 0;
                    o1 = null;
                    i2 = i1;
                case 1:
                    if (i2 >= i0) { block = 5; continue; }
                case 2:
                    i3 = ((api.java.lang.String) arg1).charAt(i2);
                    i4 = 32;
                    if (i3 <= i4) { block = 4; continue; }
                case 3:
                    return i1;
                case 4:
                    i2 = i2 + 1;
                    block = 1; continue;
                case 5:
                    iA0 = 1;
                    return iA0;
            }
        }
    }

    /** _neitherNull(Ljava/lang/Object;Ljava/lang/Object;)Z */
    public static int _neitherNull(Object arg1, Object arg2) throws Throwable {
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 3; continue; }
                case 1:
                    if (arg2 == null) { block = 3; continue; }
                case 2:
                    iA0 = 1;
                    block = 4; continue;
                case 3:
                    iA0 = 0;
                    arg1 = null;
                case 4:
                    return iA0;
            }
        }
    }

    /** _parseDouble(Ljava/lang/String;)D */
    public static double _parseDouble(Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "2.2250738585072012e-308";
                    i0 = ((api.java.lang.String) o0).$equals(arg1);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    l0 = 4503599627370496L;
                    return Double.longBitsToDouble(l0);
                case 2:
                    l0 = Double.doubleToRawLongBits(api.java.lang.Double.parseDouble(arg1));
                    return Double.longBitsToDouble(l0);
            }
        }
    }

    /** _byteOverflow(I)Z */
    public static int _byteOverflow(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = -128;
                    if (arg1 < i0) { block = 4; continue; }
                case 1:
                    i0 = 255;
                    if (arg1 <= i0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    arg1 = 0;
                    oA1 = null;
                    block = 5; continue;
                case 4:
                    arg1 = 1;
                case 5:
                    return arg1;
            }
        }
    }

    /** _checkCoercionFail(Lcom/fasterxml/jackson/databind/DeserializationContext;Lcom/fasterxml/jackson/databind/cfg/CoercionAction;Ljava/lang/Class;Ljava/lang/Object;Ljava/lang/String;)Lcom/fasterxml/jackson/databind/cfg/CoercionAction; */
    public static Object _checkCoercionFail(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.fasterxml.jackson.databind.cfg.CoercionAction.Fail;
                    if (arg2 != o0) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self)._coercedTypeDesc();
                    o6 = new api.java.lang.Object[] {(api.java.lang.Object) arg5, (api.java.lang.Object) o0};
                    o5 = "Cannot coerce %s to %s (but could if coercion was enabled using `CoercionConfig`)";
                    o1 = arg1;
                    o2 = self;
                    o3 = arg3;
                    o4 = arg4;
                    ((api.com.fasterxml.jackson.databind.DeserializationContext) o1).reportBadCoercion(o2, o3, o4, o5, o6);
                case 2:
                    return arg2;
            }
        }
    }

    /** _checkDoubleSpecialValue(Ljava/lang/String;)Ljava/lang/Double; */
    public static Object _checkDoubleSpecialValue(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.lang.String) arg1).isEmpty();
                    if (i0 != 0) { block = 11; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    i0 = ((api.java.lang.String) arg1).charAt(i0);
                    i1 = 45;
                    if (i0 == i1) { block = 9; continue; }
                case 2:
                    i1 = 73;
                    if (i0 == i1) { block = 7; continue; }
                case 3:
                    i1 = 78;
                    if (i0 == i1) { block = 5; continue; }
                case 4:
                    block = 11; continue;
                case 5:
                    iA1 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self)._isNaN(arg1);
                    if (iA1 == 0) { block = 11; continue; }
                case 6:
                    l0 = 9221120237041090560L;
                    arg1 = api.java.lang.Double.valueOf(Double.longBitsToDouble(l0));
                    return arg1;
                case 7:
                    iA1 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self)._isPosInf(arg1);
                    if (iA1 == 0) { block = 11; continue; }
                case 8:
                    l0 = 9218868437227405312L;
                    arg1 = api.java.lang.Double.valueOf(Double.longBitsToDouble(l0));
                    return arg1;
                case 9:
                    iA1 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self)._isNegInf(arg1);
                    if (iA1 == 0) { block = 11; continue; }
                case 10:
                    l0 = -4503599627370496L;
                    arg1 = api.java.lang.Double.valueOf(Double.longBitsToDouble(l0));
                    return arg1;
                case 11:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** _checkFloatSpecialValue(Ljava/lang/String;)Ljava/lang/Float; */
    public static Object _checkFloatSpecialValue(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.lang.String) arg1).isEmpty();
                    if (i0 != 0) { block = 11; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    i0 = ((api.java.lang.String) arg1).charAt(i0);
                    i1 = 45;
                    if (i0 == i1) { block = 9; continue; }
                case 2:
                    i1 = 73;
                    if (i0 == i1) { block = 7; continue; }
                case 3:
                    i1 = 78;
                    if (i0 == i1) { block = 5; continue; }
                case 4:
                    block = 11; continue;
                case 5:
                    iA1 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self)._isNaN(arg1);
                    if (iA1 == 0) { block = 11; continue; }
                case 6:
                    iA1 = 0x7fc00000;
                    arg1 = api.java.lang.Float.valueOf(Float.intBitsToFloat(iA1));
                    return arg1;
                case 7:
                    iA1 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self)._isPosInf(arg1);
                    if (iA1 == 0) { block = 11; continue; }
                case 8:
                    iA1 = 0x7f800000;
                    arg1 = api.java.lang.Float.valueOf(Float.intBitsToFloat(iA1));
                    return arg1;
                case 9:
                    iA1 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self)._isNegInf(arg1);
                    if (iA1 == 0) { block = 11; continue; }
                case 10:
                    iA1 = -8388608;
                    arg1 = api.java.lang.Float.valueOf(Float.intBitsToFloat(iA1));
                    return arg1;
                case 11:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** _checkFloatToIntCoercion(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;Ljava/lang/Class;)Lcom/fasterxml/jackson/databind/cfg/CoercionAction; */
    public static Object _checkFloatToIntCoercion(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.fasterxml.jackson.databind.type.LogicalType.Integer;
                    o1 = api.com.fasterxml.jackson.databind.cfg.CoercionInputShape.Float;
                    o4 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).findCoercionAction(o0, arg3, o1);
                    o0 = api.com.fasterxml.jackson.databind.cfg.CoercionAction.Fail;
                    if (o4 != o0) { block = 2; continue; }
                case 1:
                    o6 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).getNumberValue();
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "Floating-point value (";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    arg1 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).getText();
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    arg1 = ")";
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    o7 = ((api.java.lang.StringBuilder) o0).$toString();
                    o2 = self;
                    o3 = arg2;
                    o5 = arg3;
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) o2)._checkCoercionFail(o3, o4, o5, o6, o7);
                    return arg1;
                case 2:
                    return o4;
            }
        }
    }

    /** _checkFromStringCoercion(Lcom/fasterxml/jackson/databind/DeserializationContext;Ljava/lang/String;)Lcom/fasterxml/jackson/databind/cfg/CoercionAction; */
    public static Object _checkFromStringCoercion(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.com.fasterxml.jackson.databind.JsonDeserializer) self).logicalType();
        o1 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self).handledType();
        arg1 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self)._checkFromStringCoercion(arg1, arg2, o0, o1);
        return arg1;
    }

    /** _checkFromStringCoercion(Lcom/fasterxml/jackson/databind/DeserializationContext;Ljava/lang/String;Lcom/fasterxml/jackson/databind/type/LogicalType;Ljava/lang/Class;)Lcom/fasterxml/jackson/databind/cfg/CoercionAction; */
    public static Object _checkFromStringCoercion$2(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.lang.String) arg2).isEmpty();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = api.com.fasterxml.jackson.databind.cfg.CoercionInputShape.EmptyString;
                    o3 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg1).findCoercionAction(arg3, arg4, o0);
                    o6 = "empty String (\"\")";
                    o1 = self;
                    o2 = arg1;
                    o4 = arg4;
                    o5 = arg2;
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) o1)._checkCoercionFail(o2, o3, o4, o5, o6);
                    return arg1;
                case 2:
                    i0 = api.com.fasterxml.jackson.databind.deser.std.StdDeserializer._isBlank(arg2);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    o0 = api.com.fasterxml.jackson.databind.cfg.CoercionAction.Fail;
                    o3 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg1).findCoercionFromBlankString(arg3, arg4, o0);
                    o6 = "blank String (all whitespace)";
                    o1 = self;
                    o2 = arg1;
                    o4 = arg4;
                    o5 = arg2;
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) o1)._checkCoercionFail(o2, o3, o4, o5, o6);
                    return arg1;
                case 4:
                    o0 = api.com.fasterxml.jackson.databind.cfg.CoercionInputShape.String;
                    arg3 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg1).findCoercionAction(arg3, arg4, o0);
                    arg4 = api.com.fasterxml.jackson.databind.cfg.CoercionAction.Fail;
                    if (arg3 != arg4) { block = 6; continue; }
                case 5:
                    arg4 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self)._coercedTypeDesc();
                    arg2 = new api.java.lang.Object[] {(api.java.lang.Object) arg2, (api.java.lang.Object) arg4};
                    arg4 = "Cannot coerce String value (\"%s\") to %s (but might if coercion using `CoercionConfig` was enabled)";
                    ((api.com.fasterxml.jackson.databind.DeserializationContext) arg1).reportInputMismatch$4(self, arg4, arg2);
                case 6:
                    return arg3;
            }
        }
    }

    /** _checkTextualNull(Lcom/fasterxml/jackson/databind/DeserializationContext;Ljava/lang/String;)Z */
    public static int _checkTextualNull(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA2 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self)._hasTextualNull(arg2);
                    if (iA2 == 0) { block = 4; continue; }
                case 1:
                    arg2 = api.com.fasterxml.jackson.databind.MapperFeature.ALLOW_COERCION_OF_SCALARS;
                    i0 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg1).isEnabled(arg2);
                    i1 = 1;
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    o0 = "String \"null\"";
                    ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self)._reportFailedNullCoerce(arg1, i1, arg2, o0);
                case 3:
                    return i1;
                case 4:
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
            }
        }
    }

    /** _coerceBooleanFromInt(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;Ljava/lang/Class;)Ljava/lang/Boolean; */
    public static Object _coerceBooleanFromInt(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.fasterxml.jackson.databind.type.LogicalType.Boolean;
                    o1 = api.com.fasterxml.jackson.databind.cfg.CoercionInputShape.Integer;
                    o4 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).findCoercionAction(o0, arg3, o1);
                    o0 = api.com.fasterxml.jackson.databind.deser.std.StdDeserializer$1.$SwitchMap$com$fasterxml$jackson$databind$cfg$CoercionAction;
                    i1 = ((api.java.lang.Enum) o4).ordinal();
                    i0 = ((int[]) o0)[i1];
                    i1 = 1;
                    if (i0 == i1) { block = 11; continue; }
                case 1:
                    i2 = 2;
                    if (i0 == i2) { block = 10; continue; }
                case 2:
                    i2 = 4;
                    if (i0 == i2) { block = 9; continue; }
                case 3:
                    arg2 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).getNumberType();
                    arg3 = api.com.fasterxml.jackson.core.JsonParser$NumberType.INT;
                    if (arg2 != arg3) { block = 8; continue; }
                case 4:
                    iA1 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).getIntValue();
                    if (iA1 == 0) { block = 6; continue; }
                case 5:
                    block = 7; continue;
                case 6:
                    i1 = 0;
                    o1 = null;
                case 7:
                    arg1 = api.java.lang.Boolean.valueOf(i1);
                    return arg1;
                case 8:
                    arg2 = "0";
                    arg1 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).getText();
                    iA1 = ((api.java.lang.String) arg2).$equals(arg1);
                    iA1 = iA1 ^ i1;
                    arg1 = api.java.lang.Boolean.valueOf(iA1);
                    return arg1;
                case 9:
                    o6 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).getNumberValue();
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "Integer value (";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    arg1 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).getText();
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    arg1 = ")";
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    o7 = ((api.java.lang.StringBuilder) o0).$toString();
                    o2 = self;
                    o3 = arg2;
                    o5 = arg3;
                    ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) o2)._checkCoercionFail(o3, o4, o5, o6, o7);
                    arg1 = api.java.lang.Boolean.FALSE;
                    return arg1;
                case 10:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
                case 11:
                    arg1 = api.java.lang.Boolean.FALSE;
                    return arg1;
            }
        }
    }

    /** _coerceEmptyString(Lcom/fasterxml/jackson/databind/DeserializationContext;Z)Ljava/lang/Object; */
    public static Object _coerceEmptyString(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, oA2 = null;
        int i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.fasterxml.jackson.databind.MapperFeature.ALLOW_COERCION_OF_SCALARS;
                    i1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg1).isEnabled(o0);
                    if (i1 != 0) { block = 2; continue; }
                case 1:
                    arg2 = 1;
                    block = 5; continue;
                case 2:
                    if (arg2 == 0) { block = 6; continue; }
                case 3:
                    o0 = api.com.fasterxml.jackson.databind.DeserializationFeature.FAIL_ON_NULL_FOR_PRIMITIVES;
                    arg2 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg1).isEnabled$2(o0);
                    if (arg2 == 0) { block = 6; continue; }
                case 4:
                    arg2 = 0;
                    oA2 = null;
                case 5:
                    o1 = "empty String (\"\")";
                    ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self)._reportFailedNullCoerce(arg1, arg2, o0, o1);
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
                case 6:
                    arg1 = ((api.com.fasterxml.jackson.databind.JsonDeserializer) self).getNullValue(arg1);
                    return arg1;
            }
        }
    }

    /** _coerceIntegral(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;)Ljava/lang/Object; */
    public static Object _coerceIntegral(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA2 = 0;
        long lA1 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA2 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).getDeserializationFeatures();
                    o0 = api.com.fasterxml.jackson.databind.DeserializationFeature.USE_BIG_INTEGER_FOR_INTS;
                    i0 = ((api.com.fasterxml.jackson.databind.DeserializationFeature) o0).enabledIn(iA2);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).getBigIntegerValue();
                    return arg1;
                case 2:
                    o0 = api.com.fasterxml.jackson.databind.DeserializationFeature.USE_LONG_FOR_INTS;
                    iA2 = ((api.com.fasterxml.jackson.databind.DeserializationFeature) o0).enabledIn(iA2);
                    if (iA2 == 0) { block = 4; continue; }
                case 3:
                    lA1 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).getLongValue();
                    arg1 = api.java.lang.Long.valueOf(lA1);
                    return arg1;
                case 4:
                    arg1 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).getNumberValue();
                    return arg1;
            }
        }
    }

    /** _coerceNullToken(Lcom/fasterxml/jackson/databind/DeserializationContext;Z)Ljava/lang/Object; */
    public static Object _coerceNullToken(Object self, Object arg1, int arg2) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 == 0) { block = 2; continue; }
                case 1:
                    ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self)._verifyNullForPrimitive(arg1);
                case 2:
                    arg1 = ((api.com.fasterxml.jackson.databind.JsonDeserializer) self).getNullValue(arg1);
                    return arg1;
            }
        }
    }

    /** _coerceTextualNull(Lcom/fasterxml/jackson/databind/DeserializationContext;Z)Ljava/lang/Object; */
    public static Object _coerceTextualNull(Object self, Object arg1, int arg2) throws Throwable {
        Object o1 = null, oA2 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    oA2 = api.com.fasterxml.jackson.databind.MapperFeature.ALLOW_COERCION_OF_SCALARS;
                    i0 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg1).isEnabled(oA2);
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    i0 = 1;
                    o1 = "String \"null\"";
                    ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self)._reportFailedNullCoerce(arg1, i0, oA2, o1);
                case 2:
                    arg1 = ((api.com.fasterxml.jackson.databind.JsonDeserializer) self).getNullValue(arg1);
                    return arg1;
            }
        }
    }

    /** _coercedTypeDesc()Ljava/lang/String; */
    public static Object _coercedTypeDesc(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self).getValueType();
                    i1 = 1;
                    i2 = 0;
                    o2 = null;
                    if (o0 == null) { block = 7; continue; }
                case 1:
                    i3 = ((api.com.fasterxml.jackson.databind.JavaType) o0).isPrimitive();
                    if (i3 != 0) { block = 7; continue; }
                case 2:
                    i3 = ((api.com.fasterxml.jackson.databind.JavaType) o0).isContainerType();
                    if (i3 != 0) { block = 6; continue; }
                case 3:
                    i3 = ((api.com.fasterxml.jackson.core.type.ResolvedType) o0).isReferenceType();
                    if (i3 == 0) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    i1 = i2;
                case 6:
                    o0 = api.com.fasterxml.jackson.databind.util.ClassUtil.getTypeDescription(o0);
                    block = 13; continue;
                case 7:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self).handledType();
                    i3 = ((api.java.lang.Class) o0).isArray();
                    if (i3 != 0) { block = 12; continue; }
                case 8:
                    o3 = api.java.util.Collection.class;
                    i3 = ((api.java.lang.Class) o3).isAssignableFrom(o0);
                    if (i3 != 0) { block = 12; continue; }
                case 9:
                    o3 = api.java.util.Map.class;
                    i3 = ((api.java.lang.Class) o3).isAssignableFrom(o0);
                    if (i3 == 0) { block = 11; continue; }
                case 10:
                    block = 12; continue;
                case 11:
                    i1 = i2;
                case 12:
                    o0 = api.com.fasterxml.jackson.databind.util.ClassUtil.getClassDescription(o0);
                case 13:
                    if (i1 == 0) { block = 15; continue; }
                case 14:
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "element of ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    o0 = ((api.java.lang.StringBuilder) o1).$toString();
                    return o0;
                case 15:
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    o0 = " value";
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    o0 = ((api.java.lang.StringBuilder) o1).$toString();
                    return o0;
            }
        }
    }

    /** _deserializeFromArray(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;)Ljava/lang/Object; */
    public static Object _deserializeFromArray(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null;
        int i0 = 0, i1 = 0, i8 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self)._findCoercionFromEmptyArray(arg2);
                    o1 = api.com.fasterxml.jackson.databind.DeserializationFeature.UNWRAP_SINGLE_VALUE_ARRAYS;
                    i1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).isEnabled$2(o1);
                    if (i1 != 0) { block = 2; continue; }
                case 1:
                    o2 = api.com.fasterxml.jackson.databind.cfg.CoercionAction.Fail;
                    if (o0 == o2) { block = 13; continue; }
                case 2:
                    o2 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).nextToken();
                    o3 = api.com.fasterxml.jackson.core.JsonToken.END_ARRAY;
                    if (o2 != o3) { block = 9; continue; }
                case 3:
                    o1 = api.com.fasterxml.jackson.databind.deser.std.StdDeserializer$1.$SwitchMap$com$fasterxml$jackson$databind$cfg$CoercionAction;
                    i0 = ((api.java.lang.Enum) o0).ordinal();
                    i0 = ((int[]) o1)[i0];
                    i1 = 1;
                    if (i0 == i1) { block = 8; continue; }
                case 4:
                    i1 = 2;
                    if (i0 == i1) { block = 7; continue; }
                case 5:
                    i1 = 3;
                    if (i0 == i1) { block = 7; continue; }
                case 6:
                    block = 13; continue;
                case 7:
                    arg1 = ((api.com.fasterxml.jackson.databind.JsonDeserializer) self).getNullValue(arg2);
                    return arg1;
                case 8:
                    arg1 = ((api.com.fasterxml.jackson.databind.JsonDeserializer) self).getEmptyValue(arg2);
                    return arg1;
                case 9:
                    if (i1 == 0) { block = 13; continue; }
                case 10:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self)._deserializeWrappedValue(arg1, arg2);
                    o1 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).nextToken();
                    if (o1 == o3) { block = 12; continue; }
                case 11:
                    ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self).handleMissingEndArrayForSingle(arg1, arg2);
                case 12:
                    return o0;
                case 13:
                    o5 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self).getValueType(arg2);
                    o6 = api.com.fasterxml.jackson.core.JsonToken.START_ARRAY;
                    i0 = 0;
                    o0 = null;
                    o9 = new api.java.lang.Object[i0];
                    i8 = 0;
                    o8 = null;
                    o4 = arg2;
                    o7 = arg1;
                    arg1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) o4).handleUnexpectedToken(o5, o6, o7, o8, o9);
                    return arg1;
            }
        }
    }

    /** _deserializeFromEmpty(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;)Ljava/lang/Object; */
    public static Object _deserializeFromEmpty(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.fasterxml.jackson.core.JsonToken.START_ARRAY;
                    i0 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).hasToken(o0);
                    if (i0 == 0) { block = 5; continue; }
                case 1:
                    o0 = api.com.fasterxml.jackson.databind.DeserializationFeature.ACCEPT_EMPTY_ARRAY_AS_NULL_OBJECT;
                    i0 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).isEnabled$2(o0);
                    if (i0 == 0) { block = 5; continue; }
                case 2:
                    o0 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).nextToken();
                    o1 = api.com.fasterxml.jackson.core.JsonToken.END_ARRAY;
                    if (o0 != o1) { block = 4; continue; }
                case 3:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
                case 4:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self).getValueType(arg2);
                    arg1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).handleUnexpectedToken(o0, arg1);
                    return arg1;
                case 5:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self).getValueType(arg2);
                    arg1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).handleUnexpectedToken(o0, arg1);
                    return arg1;
            }
        }
    }

    /** _deserializeFromEmptyString(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;Lcom/fasterxml/jackson/databind/cfg/CoercionAction;Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Object; */
    public static Object _deserializeFromEmptyString(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int iA1 = 0, iA5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = api.com.fasterxml.jackson.databind.deser.std.StdDeserializer$1.$SwitchMap$com$fasterxml$jackson$databind$cfg$CoercionAction;
                    iA5 = ((api.java.lang.Enum) arg3).ordinal();
                    iA1 = ((int[]) arg1)[iA5];
                    iA5 = 1;
                    if (iA1 == iA5) { block = 5; continue; }
                case 1:
                    iA5 = 4;
                    if (iA1 == iA5) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    o4 = "";
                    o5 = "empty String (\"\")";
                    o0 = self;
                    o1 = arg2;
                    o2 = arg3;
                    o3 = arg4;
                    ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) o0)._checkCoercionFail(o1, o2, o3, o4, o5);
                case 4:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
                case 5:
                    arg1 = ((api.com.fasterxml.jackson.databind.JsonDeserializer) self).getEmptyValue(arg2);
                    return arg1;
            }
        }
    }

    /** _deserializeFromString(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;)Ljava/lang/Object; */
    public static Object _deserializeFromString(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null;
        int i1 = 0, iA1 = 0;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o2 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self).getValueInstantiator();
                    o7 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self).handledType();
                    o0 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).getValueAsString();
                    if (o2 == null) { block = 3; continue; }
                case 1:
                    i1 = ((api.com.fasterxml.jackson.databind.deser.ValueInstantiator) o2).canCreateFromString();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.ValueInstantiator) o2).createFromString(arg2, o0);
                    return arg1;
                case 3:
                    i1 = ((api.java.lang.String) o0).isEmpty();
                    if (i1 == 0) { block = 5; continue; }
                case 4:
                    o0 = ((api.com.fasterxml.jackson.databind.JsonDeserializer) self).logicalType();
                    o1 = api.com.fasterxml.jackson.databind.cfg.CoercionInputShape.EmptyString;
                    o6 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).findCoercionAction(o0, o7, o1);
                    o8 = "empty String (\"\")";
                    o3 = self;
                    o4 = arg1;
                    o5 = arg2;
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) o3)._deserializeFromEmptyString(o4, o5, o6, o7, o8);
                    return arg1;
                case 5:
                    i1 = api.com.fasterxml.jackson.databind.deser.std.StdDeserializer._isBlank(o0);
                    if (i1 == 0) { block = 7; continue; }
                case 6:
                    o0 = ((api.com.fasterxml.jackson.databind.JsonDeserializer) self).logicalType();
                    o1 = api.com.fasterxml.jackson.databind.cfg.CoercionAction.Fail;
                    o6 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).findCoercionFromBlankString(o0, o7, o1);
                    o8 = "blank String (all whitespace)";
                    o3 = self;
                    o4 = arg1;
                    o5 = arg2;
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) o3)._deserializeFromEmptyString(o4, o5, o6, o7, o8);
                    return arg1;
                case 7:
                    if (o2 == null) { block = 20; continue; }
                case 8:
                    o0 = ((api.java.lang.String) o0).trim();
                    iA1 = ((api.com.fasterxml.jackson.databind.deser.ValueInstantiator) o2).canCreateFromInt();
                    if (iA1 == 0) { block = 11; continue; }
                case 9:
                    arg1 = api.com.fasterxml.jackson.databind.type.LogicalType.Integer;
                    o1 = api.java.lang.Integer.class;
                    o3 = api.com.fasterxml.jackson.databind.cfg.CoercionInputShape.String;
                    arg1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).findCoercionAction(arg1, o1, o3);
                    o1 = api.com.fasterxml.jackson.databind.cfg.CoercionAction.TryConvert;
                    if (arg1 != o1) { block = 11; continue; }
                case 10:
                    iA1 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self)._parseIntPrimitive$2(arg2, o0);
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.ValueInstantiator) o2).createFromInt(arg2, iA1);
                    return arg1;
                case 11:
                    iA1 = ((api.com.fasterxml.jackson.databind.deser.ValueInstantiator) o2).canCreateFromLong();
                    if (iA1 == 0) { block = 14; continue; }
                case 12:
                    arg1 = api.com.fasterxml.jackson.databind.type.LogicalType.Integer;
                    o1 = api.java.lang.Long.class;
                    o3 = api.com.fasterxml.jackson.databind.cfg.CoercionInputShape.String;
                    arg1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).findCoercionAction(arg1, o1, o3);
                    o1 = api.com.fasterxml.jackson.databind.cfg.CoercionAction.TryConvert;
                    if (arg1 != o1) { block = 14; continue; }
                case 13:
                    l0 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self)._parseLongPrimitive$2(arg2, o0);
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.ValueInstantiator) o2).createFromLong(arg2, l0);
                    return arg1;
                case 14:
                    iA1 = ((api.com.fasterxml.jackson.databind.deser.ValueInstantiator) o2).canCreateFromBoolean();
                    if (iA1 == 0) { block = 20; continue; }
                case 15:
                    arg1 = api.com.fasterxml.jackson.databind.type.LogicalType.Boolean;
                    o1 = api.java.lang.Boolean.class;
                    o3 = api.com.fasterxml.jackson.databind.cfg.CoercionInputShape.String;
                    arg1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).findCoercionAction(arg1, o1, o3);
                    o1 = api.com.fasterxml.jackson.databind.cfg.CoercionAction.TryConvert;
                    if (arg1 != o1) { block = 20; continue; }
                case 16:
                    arg1 = ((api.java.lang.String) o0).trim();
                    o1 = "true";
                    i1 = ((api.java.lang.String) o1).$equals(arg1);
                    if (i1 == 0) { block = 18; continue; }
                case 17:
                    iA1 = 1;
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.ValueInstantiator) o2).createFromBoolean(arg2, iA1);
                    return arg1;
                case 18:
                    o1 = "false";
                    iA1 = ((api.java.lang.String) o1).$equals(arg1);
                    if (iA1 == 0) { block = 20; continue; }
                case 19:
                    iA1 = 0;
                    arg1 = null;
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.ValueInstantiator) o2).createFromBoolean(arg2, iA1);
                    return arg1;
                case 20:
                    o3 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).getParser();
                    o4 = "no String-argument constructor/factory method to deserialize from String value (\'%s\')";
                    o5 = new api.java.lang.Object[] {(api.java.lang.Object) o0};
                    o0 = arg2;
                    o1 = o7;
                    arg1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) o0).handleMissingInstantiator(o1, o2, o3, o4, o5);
                    return arg1;
            }
        }
    }

    /** _deserializeWrappedValue(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;)Ljava/lang/Object; */
    public static Object _deserializeWrappedValue(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.fasterxml.jackson.core.JsonToken.START_ARRAY;
                    i1 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).hasToken(o0);
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    o1 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self)._valueClass;
                    o1 = api.com.fasterxml.jackson.databind.util.ClassUtil.nameOf(o1);
                    o2 = "DeserializationFeature.UNWRAP_SINGLE_VALUE_ARRAYS";
                    o0 = new api.java.lang.Object[] {(api.java.lang.Object) o1, (api.java.lang.Object) o0, (api.java.lang.Object) o2};
                    o1 = "Cannot deserialize instance of %s out of %s token: nested Arrays not allowed with %s";
                    o6 = api.java.lang.String.format(o1, o0);
                    o3 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self).getValueType(arg2);
                    o4 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).currentToken();
                    i0 = 0;
                    o0 = null;
                    o7 = new api.java.lang.Object[i0];
                    o2 = arg2;
                    o5 = arg1;
                    arg1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) o2).handleUnexpectedToken(o3, o4, o5, o6, o7);
                    return arg1;
                case 2:
                    arg1 = ((api.com.fasterxml.jackson.databind.JsonDeserializer) self).deserialize(arg1, arg2);
                    return arg1;
            }
        }
    }

    /** _failDoubleToIntCoercion(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;Ljava/lang/String;)V */
    public static void _failDoubleToIntCoercion(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self).handledType();
        arg1 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).getValueAsString();
        arg1 = new api.java.lang.Object[] {(api.java.lang.Object) arg1, (api.java.lang.Object) arg3};
        arg3 = "Cannot coerce a floating-point value (\'%s\') into %s (enable `DeserializationFeature.ACCEPT_FLOAT_AS_INT` to allow)";
        ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).reportInputMismatch(o0, arg3, arg1);
        return;
    }

    /** _findCoercionFromBlankString(Lcom/fasterxml/jackson/databind/DeserializationContext;)Lcom/fasterxml/jackson/databind/cfg/CoercionAction; */
    public static Object _findCoercionFromBlankString(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.com.fasterxml.jackson.databind.JsonDeserializer) self).logicalType();
        o1 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self).handledType();
        o2 = api.com.fasterxml.jackson.databind.cfg.CoercionAction.Fail;
        arg1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg1).findCoercionFromBlankString(o0, o1, o2);
        return arg1;
    }

    /** _findCoercionFromEmptyArray(Lcom/fasterxml/jackson/databind/DeserializationContext;)Lcom/fasterxml/jackson/databind/cfg/CoercionAction; */
    public static Object _findCoercionFromEmptyArray(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.com.fasterxml.jackson.databind.JsonDeserializer) self).logicalType();
        o1 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self).handledType();
        o2 = api.com.fasterxml.jackson.databind.cfg.CoercionInputShape.EmptyArray;
        arg1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg1).findCoercionAction(o0, o1, o2);
        return arg1;
    }

    /** _findCoercionFromEmptyString(Lcom/fasterxml/jackson/databind/DeserializationContext;)Lcom/fasterxml/jackson/databind/cfg/CoercionAction; */
    public static Object _findCoercionFromEmptyString(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.com.fasterxml.jackson.databind.JsonDeserializer) self).logicalType();
        o1 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self).handledType();
        o2 = api.com.fasterxml.jackson.databind.cfg.CoercionInputShape.EmptyString;
        arg1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg1).findCoercionAction(o0, o1, o2);
        return arg1;
    }

    /** _findNullProvider(Lcom/fasterxml/jackson/databind/DeserializationContext;Lcom/fasterxml/jackson/databind/BeanProperty;Lcom/fasterxml/jackson/annotation/Nulls;Lcom/fasterxml/jackson/databind/JsonDeserializer;)Lcom/fasterxml/jackson/databind/deser/NullValueProvider; */
    public static Object _findNullProvider(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.fasterxml.jackson.annotation.Nulls.FAIL;
                    if (arg3 != o0) { block = 4; continue; }
                case 1:
                    if (arg2 != null) { block = 3; continue; }
                case 2:
                    arg2 = ((api.com.fasterxml.jackson.databind.JsonDeserializer) arg4).handledType();
                    arg1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg1).constructType(arg2);
                    arg1 = api.com.fasterxml.jackson.databind.deser.impl.NullsFailProvider.constructForRootValue(arg1);
                    return arg1;
                case 3:
                    arg1 = api.com.fasterxml.jackson.databind.deser.impl.NullsFailProvider.constructForProperty(arg2);
                    return arg1;
                case 4:
                    o0 = api.com.fasterxml.jackson.annotation.Nulls.AS_EMPTY;
                    i1 = 0;
                    o1 = null;
                    if (arg3 != o0) { block = 15; continue; }
                case 5:
                    if (arg4 != null) { block = 7; continue; }
                case 6:
                    return o1;
                case 7:
                    iA3 = (arg4 instanceof api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase ? 1 : 0);
                    if (iA3 == 0) { block = 10; continue; }
                case 8:
                    arg3 = arg4;
                    arg3 = bridge.Runtime.cast(arg3, api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase.class);
                    arg3 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) arg3).getValueInstantiator();
                    iA3 = ((api.com.fasterxml.jackson.databind.deser.ValueInstantiator) arg3).canCreateUsingDefault();
                    if (iA3 != 0) { block = 10; continue; }
                case 9:
                    arg2 = ((api.com.fasterxml.jackson.databind.BeanProperty) arg2).getType();
                    arg3 = "Cannot create empty instance of %s, no default Creator";
                    o0 = new api.java.lang.Object[] {(api.java.lang.Object) arg2};
                    arg3 = api.java.lang.String.format(arg3, o0);
                    ((api.com.fasterxml.jackson.databind.DeserializationContext) arg1).reportBadDefinition(arg2, arg3);
                case 10:
                    arg2 = ((api.com.fasterxml.jackson.databind.JsonDeserializer) arg4).getEmptyAccessPattern();
                    arg3 = api.com.fasterxml.jackson.databind.util.AccessPattern.ALWAYS_NULL;
                    if (arg2 != arg3) { block = 12; continue; }
                case 11:
                    arg1 = api.com.fasterxml.jackson.databind.deser.impl.NullsConstantProvider.nuller();
                    return arg1;
                case 12:
                    arg3 = api.com.fasterxml.jackson.databind.util.AccessPattern.CONSTANT;
                    if (arg2 != arg3) { block = 14; continue; }
                case 13:
                    arg1 = ((api.com.fasterxml.jackson.databind.JsonDeserializer) arg4).getEmptyValue(arg1);
                    arg1 = api.com.fasterxml.jackson.databind.deser.impl.NullsConstantProvider.forValue(arg1);
                    return arg1;
                case 14:
                    arg1 = api.com.fasterxml.jackson.databind.deser.impl.NullsAsEmptyProvider.$allocate();
                    ((api.com.fasterxml.jackson.databind.deser.impl.NullsAsEmptyProvider) arg1).$init(arg4);
                    return arg1;
                case 15:
                    arg1 = api.com.fasterxml.jackson.annotation.Nulls.SKIP;
                    if (arg3 != arg1) { block = 17; continue; }
                case 16:
                    arg1 = api.com.fasterxml.jackson.databind.deser.impl.NullsConstantProvider.skipper();
                    return arg1;
                case 17:
                    return o1;
            }
        }
    }

    /** _hasTextualNull(Ljava/lang/String;)Z */
    public static int _hasTextualNull(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = "null";
        iA1 = ((api.java.lang.String) o0).$equals(arg1);
        return iA1;
    }

    /** _intOverflow(J)Z */
    public static int _intOverflow(Object self, long arg1) throws Throwable {
        Object oA1 = null;
        int i0 = 0, iA1 = 0;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    l0 = -2147483648L;
                    i0 = Long.compare(arg1, l0);
                    if (i0 < 0) { block = 4; continue; }
                case 1:
                    l0 = 2147483647L;
                    iA1 = Long.compare(arg1, l0);
                    if (iA1 <= 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    iA1 = 0;
                    oA1 = null;
                    block = 5; continue;
                case 4:
                    iA1 = 1;
                case 5:
                    return iA1;
            }
        }
    }

    /** _isEmptyOrTextualNull(Ljava/lang/String;)Z */
    public static int _isEmptyOrTextualNull(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.lang.String) arg1).isEmpty();
                    if (i0 != 0) { block = 4; continue; }
                case 1:
                    o0 = "null";
                    iA1 = ((api.java.lang.String) o0).$equals(arg1);
                    if (iA1 == 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    iA1 = 0;
                    arg1 = null;
                    block = 5; continue;
                case 4:
                    iA1 = 1;
                case 5:
                    return iA1;
            }
        }
    }

    /** _isFalse(Ljava/lang/String;)Z */
    public static int _isFalse(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    i1 = ((api.java.lang.String) arg1).charAt(i0);
                    i2 = 102;
                    if (i1 != i2) { block = 2; continue; }
                case 1:
                    o0 = "false";
                    iA1 = ((api.java.lang.String) o0).$equals(arg1);
                    return iA1;
                case 2:
                    i2 = 70;
                    if (i1 != i2) { block = 6; continue; }
                case 3:
                    o1 = "FALSE";
                    i1 = ((api.java.lang.String) o1).$equals(arg1);
                    if (i1 != 0) { block = 5; continue; }
                case 4:
                    o1 = "False";
                    iA1 = ((api.java.lang.String) o1).$equals(arg1);
                    if (iA1 == 0) { block = 6; continue; }
                case 5:
                    i0 = 1;
                case 6:
                    return i0;
            }
        }
    }

    /** _isIntNumber(Ljava/lang/String;)Z */
    public static int _isIntNumber(Object self, Object arg1) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.lang.String) arg1).length();
                    i1 = 0;
                    o1 = null;
                    if (i0 <= 0) { block = 15; continue; }
                case 1:
                    i2 = ((api.java.lang.String) arg1).charAt(i1);
                    i3 = 45;
                    i4 = 1;
                    if (i2 == i3) { block = 5; continue; }
                case 2:
                    i3 = 43;
                    if (i2 != i3) { block = 4; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    i2 = i1;
                    block = 8; continue;
                case 5:
                    if (i0 != i4) { block = 7; continue; }
                case 6:
                    return i1;
                case 7:
                    i2 = i4;
                case 8:
                    if (i2 >= i0) { block = 14; continue; }
                case 9:
                    i3 = ((api.java.lang.String) arg1).charAt(i2);
                    i5 = 57;
                    if (i3 > i5) { block = 13; continue; }
                case 10:
                    i5 = 48;
                    if (i3 >= i5) { block = 12; continue; }
                case 11:
                    block = 13; continue;
                case 12:
                    i2 = i2 + 1;
                    block = 8; continue;
                case 13:
                    return i1;
                case 14:
                    return i4;
                case 15:
                    return i1;
            }
        }
    }

    /** _isNaN(Ljava/lang/String;)Z */
    public static int _isNaN(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = "NaN";
        iA1 = ((api.java.lang.String) o0).$equals(arg1);
        return iA1;
    }

    /** _isNegInf(Ljava/lang/String;)Z */
    public static int _isNegInf(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "-Infinity";
                    i0 = ((api.java.lang.String) o0).$equals(arg1);
                    if (i0 != 0) { block = 4; continue; }
                case 1:
                    o0 = "-INF";
                    iA1 = ((api.java.lang.String) o0).$equals(arg1);
                    if (iA1 == 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    iA1 = 0;
                    arg1 = null;
                    block = 5; continue;
                case 4:
                    iA1 = 1;
                case 5:
                    return iA1;
            }
        }
    }

    /** _isPosInf(Ljava/lang/String;)Z */
    public static int _isPosInf(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "Infinity";
                    i0 = ((api.java.lang.String) o0).$equals(arg1);
                    if (i0 != 0) { block = 4; continue; }
                case 1:
                    o0 = "INF";
                    iA1 = ((api.java.lang.String) o0).$equals(arg1);
                    if (iA1 == 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    iA1 = 0;
                    arg1 = null;
                    block = 5; continue;
                case 4:
                    iA1 = 1;
                case 5:
                    return iA1;
            }
        }
    }

    /** _isTrue(Ljava/lang/String;)Z */
    public static int _isTrue(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    i1 = ((api.java.lang.String) arg1).charAt(i0);
                    i2 = 116;
                    if (i1 != i2) { block = 2; continue; }
                case 1:
                    o0 = "true";
                    iA1 = ((api.java.lang.String) o0).$equals(arg1);
                    return iA1;
                case 2:
                    i2 = 84;
                    if (i1 != i2) { block = 6; continue; }
                case 3:
                    o1 = "TRUE";
                    i1 = ((api.java.lang.String) o1).$equals(arg1);
                    if (i1 != 0) { block = 5; continue; }
                case 4:
                    o1 = "True";
                    iA1 = ((api.java.lang.String) o1).$equals(arg1);
                    if (iA1 == 0) { block = 6; continue; }
                case 5:
                    i0 = 1;
                case 6:
                    return i0;
            }
        }
    }

    /** _nonNullNumber(Ljava/lang/Number;)Ljava/lang/Number; */
    public static Object _nonNullNumber(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg1 = null;
                    arg1 = api.java.lang.Integer.valueOf(iA1);
                case 2:
                    return arg1;
            }
        }
    }

    /** _parseBoolean(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;Ljava/lang/Class;)Ljava/lang/Boolean; */
    public static Object _parseBoolean(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).currentTokenId();
                    i1 = 1;
                    i2 = 0;
                    o2 = null;
                    if (i0 == i1) { block = 12; continue; }
                case 1:
                    i1 = 3;
                    if (i0 == i1) { block = 11; continue; }
                case 2:
                    i1 = 6;
                    if (i0 == i1) { block = 10; continue; }
                case 3:
                    i1 = 7;
                    if (i0 == i1) { block = 9; continue; }
                case 4:
                    switch (i0) {
                        case 9: block = 8; continue;
                        case 10: block = 7; continue;
                        case 11: block = 6; continue;
                    }
                case 5:
                    arg1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).handleUnexpectedToken$2(arg3, arg1);
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.Boolean.class);
                    return arg1;
                case 6:
                    return o2;
                case 7:
                    arg1 = api.java.lang.Boolean.FALSE;
                    return arg1;
                case 8:
                    arg1 = api.java.lang.Boolean.TRUE;
                    return arg1;
                case 9:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self)._coerceBooleanFromInt(arg1, arg2, arg3);
                    return arg1;
                case 10:
                    arg1 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).getText();
                    block = 13; continue;
                case 11:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self)._deserializeFromArray(arg1, arg2);
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.Boolean.class);
                    return arg1;
                case 12:
                    arg1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).extractScalarFromObject(arg1, self, arg3);
                case 13:
                    o0 = api.com.fasterxml.jackson.databind.type.LogicalType.Boolean;
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self)._checkFromStringCoercion(arg2, arg1, o0, arg3);
                    o1 = api.com.fasterxml.jackson.databind.cfg.CoercionAction.AsNull;
                    if (o0 != o1) { block = 15; continue; }
                case 14:
                    return o2;
                case 15:
                    o1 = api.com.fasterxml.jackson.databind.cfg.CoercionAction.AsEmpty;
                    if (o0 != o1) { block = 17; continue; }
                case 16:
                    arg1 = api.java.lang.Boolean.FALSE;
                    return arg1;
                case 17:
                    arg1 = ((api.java.lang.String) arg1).trim();
                    i0 = ((api.java.lang.String) arg1).length();
                    i1 = 4;
                    if (i0 != i1) { block = 20; continue; }
                case 18:
                    i0 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self)._isTrue(arg1);
                    if (i0 == 0) { block = 23; continue; }
                case 19:
                    arg1 = api.java.lang.Boolean.TRUE;
                    return arg1;
                case 20:
                    i1 = 5;
                    if (i0 != i1) { block = 23; continue; }
                case 21:
                    i0 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self)._isFalse(arg1);
                    if (i0 == 0) { block = 23; continue; }
                case 22:
                    arg1 = api.java.lang.Boolean.FALSE;
                    return arg1;
                case 23:
                    i0 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self)._checkTextualNull(arg2, arg1);
                    if (i0 == 0) { block = 25; continue; }
                case 24:
                    return o2;
                case 25:
                    i0 = 0;
                    o0 = null;
                    o0 = new api.java.lang.Object[i0];
                    o1 = "only \"true\" or \"false\" recognized";
                    arg1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).handleWeirdStringValue(arg3, arg1, o1, o0);
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.Boolean.class);
                    return arg1;
            }
        }
    }

    /** _parseBooleanFromInt(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;)Z */
    public static int _parseBooleanFromInt(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self)._verifyNumberForScalarCoercion(arg2, arg1);
        arg2 = "0";
        arg1 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).getText();
        iA1 = ((api.java.lang.String) arg2).$equals(arg1);
        iA1 = iA1 ^ 1;
        return iA1;
    }

    /** _parseBooleanPrimitive(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;)Z */
    public static int _parseBooleanPrimitive(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).currentTokenId();
                    i1 = 1;
                    i2 = 0;
                    o2 = null;
                    if (i0 == i1) { block = 14; continue; }
                case 1:
                    i3 = 3;
                    if (i0 == i3) { block = 11; continue; }
                case 2:
                    i3 = 6;
                    if (i0 == i3) { block = 10; continue; }
                case 3:
                    i3 = 7;
                    if (i0 == i3) { block = 9; continue; }
                case 4:
                    switch (i0) {
                        case 9: block = 8; continue;
                        case 10: block = 7; continue;
                        case 11: block = 6; continue;
                    }
                case 5:
                    block = 13; continue;
                case 6:
                    ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self)._verifyNullForPrimitive(arg2);
                case 7:
                    return i2;
                case 8:
                    return i1;
                case 9:
                    o0 = api.java.lang.Boolean.TRUE;
                    o1 = api.java.lang.Boolean.TYPE;
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self)._coerceBooleanFromInt(arg1, arg2, o1);
                    iA1 = ((api.java.lang.Boolean) o0).$equals(arg1);
                    return iA1;
                case 10:
                    arg1 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).getText();
                    block = 15; continue;
                case 11:
                    o0 = api.com.fasterxml.jackson.databind.DeserializationFeature.UNWRAP_SINGLE_VALUE_ARRAYS;
                    i0 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).isEnabled$2(o0);
                    if (i0 == 0) { block = 13; continue; }
                case 12:
                    ((api.com.fasterxml.jackson.core.JsonParser) arg1).nextToken();
                    i0 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self)._parseBooleanPrimitive(arg1, arg2);
                    ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self)._verifyEndArrayForSingle(arg1, arg2);
                    return i0;
                case 13:
                    o0 = api.java.lang.Boolean.TYPE;
                    arg1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).handleUnexpectedToken$2(o0, arg1);
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.Boolean.class);
                    iA1 = ((api.java.lang.Boolean) arg1).booleanValue();
                    return iA1;
                case 14:
                    o0 = api.java.lang.Boolean.TYPE;
                    arg1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).extractScalarFromObject(arg1, self, o0);
                case 15:
                    o0 = api.com.fasterxml.jackson.databind.type.LogicalType.Boolean;
                    o3 = api.java.lang.Boolean.TYPE;
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self)._checkFromStringCoercion(arg2, arg1, o0, o3);
                    o4 = api.com.fasterxml.jackson.databind.cfg.CoercionAction.AsNull;
                    if (o0 != o4) { block = 17; continue; }
                case 16:
                    ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self)._verifyNullForPrimitive(arg2);
                    return i2;
                case 17:
                    o4 = api.com.fasterxml.jackson.databind.cfg.CoercionAction.AsEmpty;
                    if (o0 != o4) { block = 19; continue; }
                case 18:
                    return i2;
                case 19:
                    arg1 = ((api.java.lang.String) arg1).trim();
                    i0 = ((api.java.lang.String) arg1).length();
                    i4 = 4;
                    if (i0 != i4) { block = 22; continue; }
                case 20:
                    i0 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self)._isTrue(arg1);
                    if (i0 == 0) { block = 25; continue; }
                case 21:
                    return i1;
                case 22:
                    i1 = 5;
                    if (i0 != i1) { block = 25; continue; }
                case 23:
                    i0 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self)._isFalse(arg1);
                    if (i0 == 0) { block = 25; continue; }
                case 24:
                    return i2;
                case 25:
                    i0 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self)._hasTextualNull(arg1);
                    if (i0 == 0) { block = 27; continue; }
                case 26:
                    ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self)._verifyNullForPrimitiveCoercion(arg2, arg1);
                    return i2;
                case 27:
                    o0 = "only \"true\"/\"True\"/\"TRUE\" or \"false\"/\"False\"/\"FALSE\" recognized";
                    o1 = new api.java.lang.Object[i2];
                    arg1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).handleWeirdStringValue(o3, arg1, o0, o1);
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.Boolean.class);
                    arg2 = api.java.lang.Boolean.TRUE;
                    iA1 = ((api.java.lang.Boolean) arg2).$equals(arg1);
                    return iA1;
            }
        }
    }

    /** _parseBooleanPrimitive(Lcom/fasterxml/jackson/databind/DeserializationContext;Lcom/fasterxml/jackson/core/JsonParser;Ljava/lang/Class;)Z */
    public static int _parseBooleanPrimitive$2(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        int iA1 = 0;
        iA1 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self)._parseBooleanPrimitive(arg2, arg1);
        return iA1;
    }

    /** _parseBytePrimitive(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;)B */
    public static int _parseBytePrimitive(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).currentTokenId();
                    i1 = 1;
                    i2 = 0;
                    o2 = null;
                    if (i0 == i1) { block = 18; continue; }
                case 1:
                    i1 = 3;
                    if (i0 == i1) { block = 15; continue; }
                case 2:
                    i1 = 11;
                    if (i0 == i1) { block = 14; continue; }
                case 3:
                    i1 = 6;
                    if (i0 == i1) { block = 13; continue; }
                case 4:
                    i1 = 7;
                    if (i0 == i1) { block = 12; continue; }
                case 5:
                    i1 = 8;
                    if (i0 == i1) { block = 7; continue; }
                case 6:
                    block = 17; continue;
                case 7:
                    o0 = api.java.lang.Byte.TYPE;
                    arg2 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self)._checkFloatToIntCoercion(arg1, arg2, o0);
                    o0 = api.com.fasterxml.jackson.databind.cfg.CoercionAction.AsNull;
                    if (arg2 != o0) { block = 9; continue; }
                case 8:
                    return i2;
                case 9:
                    o0 = api.com.fasterxml.jackson.databind.cfg.CoercionAction.AsEmpty;
                    if (arg2 != o0) { block = 11; continue; }
                case 10:
                    return i2;
                case 11:
                    iA1 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).getByteValue();
                    return iA1;
                case 12:
                    iA1 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).getByteValue();
                    return iA1;
                case 13:
                    arg1 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).getText();
                    block = 19; continue;
                case 14:
                    ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self)._verifyNullForPrimitive(arg2);
                    return i2;
                case 15:
                    o0 = api.com.fasterxml.jackson.databind.DeserializationFeature.UNWRAP_SINGLE_VALUE_ARRAYS;
                    i0 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).isEnabled$2(o0);
                    if (i0 == 0) { block = 17; continue; }
                case 16:
                    ((api.com.fasterxml.jackson.core.JsonParser) arg1).nextToken();
                    i0 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self)._parseBytePrimitive(arg1, arg2);
                    ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self)._verifyEndArrayForSingle(arg1, arg2);
                    return i0;
                case 17:
                    o0 = api.java.lang.Byte.TYPE;
                    o0 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).constructType(o0);
                    arg1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).handleUnexpectedToken(o0, arg1);
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.Byte.class);
                    iA1 = ((api.java.lang.Byte) arg1).byteValue();
                    return iA1;
                case 18:
                    o0 = api.java.lang.Byte.TYPE;
                    arg1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).extractScalarFromObject(arg1, self, o0);
                case 19:
                    o0 = api.com.fasterxml.jackson.databind.type.LogicalType.Integer;
                    o1 = api.java.lang.Byte.TYPE;
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self)._checkFromStringCoercion(arg2, arg1, o0, o1);
                    o1 = api.com.fasterxml.jackson.databind.cfg.CoercionAction.AsNull;
                    if (o0 != o1) { block = 21; continue; }
                case 20:
                    return i2;
                case 21:
                    o1 = api.com.fasterxml.jackson.databind.cfg.CoercionAction.AsEmpty;
                    if (o0 != o1) { block = 23; continue; }
                case 22:
                    return i2;
                case 23:
                    arg1 = ((api.java.lang.String) arg1).trim();
                    i0 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self)._hasTextualNull(arg1);
                    if (i0 == 0) { block = 25; continue; }
                case 24:
                    ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self)._verifyNullForPrimitiveCoercion(arg2, arg1);
                    return i2;
                case 25:
                    try {
                        i0 = api.com.fasterxml.jackson.core.io.NumberInput.parseInt(arg1);
                    } catch (caught.api.java.lang.IllegalArgumentException error) {
                        caughtError = error;
                        block = 29; continue;
                    }
                case 26:
                    i1 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self)._byteOverflow(i0);
                    if (i1 == 0) { block = 28; continue; }
                case 27:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self)._valueClass;
                    o1 = "overflow, value cannot be represented as 8-bit value";
                    o2 = new api.java.lang.Object[i2];
                    arg1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).handleWeirdStringValue(o0, arg1, o1, o2);
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.Byte.class);
                    iA1 = ((api.java.lang.Byte) arg1).byteValue();
                    return iA1;
                case 28:
                    iA1 = (byte) i0;
                    return iA1;
                case 29:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self)._valueClass;
                    o1 = "not a valid `byte` value";
                    o2 = new api.java.lang.Object[i2];
                    arg1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).handleWeirdStringValue(o0, arg1, o1, o2);
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.Byte.class);
                    iA1 = ((api.java.lang.Byte) arg1).byteValue();
                    return iA1;
            }
        }
    }

    /** _parseDate(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;)Ljava/util/Date; */
    public static Object _parseDate(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        long lA1 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).currentTokenId();
                    i1 = 1;
                    if (i0 == i1) { block = 13; continue; }
                case 1:
                    i1 = 3;
                    if (i0 == i1) { block = 12; continue; }
                case 2:
                    i1 = 11;
                    if (i0 == i1) { block = 11; continue; }
                case 3:
                    i1 = 6;
                    if (i0 == i1) { block = 10; continue; }
                case 4:
                    i1 = 7;
                    if (i0 == i1) { block = 6; continue; }
                case 5:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self)._valueClass;
                    arg1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).handleUnexpectedToken$2(o0, arg1);
                    arg1 = bridge.Runtime.cast(arg1, api.java.util.Date.class);
                    return arg1;
                case 6:
                    try {
                        lA1 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).getLongValue();
                    } catch (caught.api.com.fasterxml.jackson.core.JsonParseException error) {
                        caughtError = error;
                        block = 8; continue;
                    } catch (caught.api.com.fasterxml.jackson.core.exc.InputCoercionException error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 7:
                    block = 9; continue;
                case 8:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self)._valueClass;
                    arg1 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).getNumberValue();
                    i1 = 0;
                    o1 = null;
                    o1 = new api.java.lang.Object[i1];
                    o2 = "not a valid 64-bit `long` for creating `java.util.Date`";
                    arg1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).handleWeirdNumberValue(o0, arg1, o2, o1);
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.Number.class);
                    lA1 = ((api.java.lang.Number) arg1).longValue();
                case 9:
                    o0 = api.java.util.Date.$allocate();
                    ((api.java.util.Date) o0).$init(lA1);
                    return o0;
                case 10:
                    arg1 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).getText();
                    block = 14; continue;
                case 11:
                    arg1 = ((api.com.fasterxml.jackson.databind.JsonDeserializer) self).getNullValue(arg2);
                    arg1 = bridge.Runtime.cast(arg1, api.java.util.Date.class);
                    return arg1;
                case 12:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self)._parseDateFromArray(arg1, arg2);
                    return arg1;
                case 13:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self)._valueClass;
                    arg1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).extractScalarFromObject(arg1, self, o0);
                case 14:
                    arg1 = ((api.java.lang.String) arg1).trim();
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self)._parseDate(arg1, arg2);
                    return arg1;
            }
        }
    }

    /** _parseDate(Ljava/lang/String;Lcom/fasterxml/jackson/databind/DeserializationContext;)Ljava/util/Date; */
    public static Object _parseDate$2(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        long l1 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        i0 = ((api.java.lang.String) arg1).isEmpty();
                        i1 = 0;
                        o1 = null;
                        if (i0 == 0) { block = 5; continue; }
                    } catch (caught.api.java.lang.IllegalArgumentException error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 1:
                    try {
                        o0 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self)._checkFromStringCoercion(arg2, arg1);
                        o2 = api.com.fasterxml.jackson.databind.deser.std.StdDeserializer$1.$SwitchMap$com$fasterxml$jackson$databind$cfg$CoercionAction;
                        i0 = ((api.java.lang.Enum) o0).ordinal();
                        i0 = ((int[]) o2)[i0];
                        i2 = 1;
                        if (i0 == i2) { block = 3; continue; }
                    } catch (caught.api.java.lang.IllegalArgumentException error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 2:
                    try {
                        return o1;
                    } catch (caught.api.java.lang.IllegalArgumentException error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    try {
                        o0 = api.java.util.Date.$allocate();
                        l1 = 0L;
                        ((api.java.util.Date) o0).$init(l1);
                        return o0;
                    } catch (caught.api.java.lang.IllegalArgumentException error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 4:
                    try {
                        o0 = caughtError;
                        block = 9; continue;
                    } catch (caught.api.java.lang.IllegalArgumentException error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 5:
                    try {
                        i0 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self)._hasTextualNull(arg1);
                        if (i0 == 0) { block = 7; continue; }
                    } catch (caught.api.java.lang.IllegalArgumentException error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 6:
                    try {
                        return o1;
                    } catch (caught.api.java.lang.IllegalArgumentException error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 7:
                    try {
                        arg1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).parseDate(arg1);
                    } catch (caught.api.java.lang.IllegalArgumentException error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 8:
                    return arg1;
                case 9:
                    o1 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self)._valueClass;
                    o0 = api.com.fasterxml.jackson.databind.util.ClassUtil.exceptionMessage(o0);
                    o0 = new api.java.lang.Object[] {(api.java.lang.Object) o0};
                    o2 = "not a valid representation (error: %s)";
                    arg1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).handleWeirdStringValue(o1, arg1, o2, o0);
                    arg1 = bridge.Runtime.cast(arg1, api.java.util.Date.class);
                    return arg1;
            }
        }
    }

    /** _parseDateFromArray(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;)Ljava/util/Date; */
    public static Object _parseDateFromArray(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i0 = 0, i1 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self)._findCoercionFromEmptyArray(arg2);
                    o1 = api.com.fasterxml.jackson.databind.DeserializationFeature.UNWRAP_SINGLE_VALUE_ARRAYS;
                    i1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).isEnabled$2(o1);
                    if (i1 != 0) { block = 2; continue; }
                case 1:
                    o2 = api.com.fasterxml.jackson.databind.cfg.CoercionAction.Fail;
                    if (o0 == o2) { block = 11; continue; }
                case 2:
                    o2 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).nextToken();
                    o3 = api.com.fasterxml.jackson.core.JsonToken.END_ARRAY;
                    if (o2 != o3) { block = 9; continue; }
                case 3:
                    o1 = api.com.fasterxml.jackson.databind.deser.std.StdDeserializer$1.$SwitchMap$com$fasterxml$jackson$databind$cfg$CoercionAction;
                    i0 = ((api.java.lang.Enum) o0).ordinal();
                    i0 = ((int[]) o1)[i0];
                    i1 = 1;
                    if (i0 == i1) { block = 8; continue; }
                case 4:
                    i1 = 2;
                    if (i0 == i1) { block = 7; continue; }
                case 5:
                    i1 = 3;
                    if (i0 == i1) { block = 7; continue; }
                case 6:
                    block = 11; continue;
                case 7:
                    arg1 = ((api.com.fasterxml.jackson.databind.JsonDeserializer) self).getNullValue(arg2);
                    arg1 = bridge.Runtime.cast(arg1, api.java.util.Date.class);
                    return arg1;
                case 8:
                    arg1 = ((api.com.fasterxml.jackson.databind.JsonDeserializer) self).getEmptyValue(arg2);
                    arg1 = bridge.Runtime.cast(arg1, api.java.util.Date.class);
                    return arg1;
                case 9:
                    if (i1 == 0) { block = 11; continue; }
                case 10:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self)._parseDate$2(arg1, arg2);
                    ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self)._verifyEndArrayForSingle(arg1, arg2);
                    return o0;
                case 11:
                    o2 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self)._valueClass;
                    o3 = api.com.fasterxml.jackson.core.JsonToken.START_ARRAY;
                    i0 = 0;
                    o0 = null;
                    o6 = new api.java.lang.Object[i0];
                    i5 = 0;
                    o5 = null;
                    o1 = arg2;
                    o4 = arg1;
                    arg1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) o1).handleUnexpectedToken$2(o2, o3, o4, o5, o6);
                    arg1 = bridge.Runtime.cast(arg1, api.java.util.Date.class);
                    return arg1;
            }
        }
    }

    /** _parseDoublePrimitive(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;)D */
    public static double _parseDoublePrimitive(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        long l0 = 0L, l2 = 0L, lA1 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).currentTokenId();
                    i1 = 1;
                    l2 = 0L;
                    if (i0 == i1) { block = 13; continue; }
                case 1:
                    i1 = 3;
                    if (i0 == i1) { block = 10; continue; }
                case 2:
                    i1 = 11;
                    if (i0 == i1) { block = 9; continue; }
                case 3:
                    i1 = 6;
                    if (i0 == i1) { block = 8; continue; }
                case 4:
                    i1 = 7;
                    if (i0 == i1) { block = 7; continue; }
                case 5:
                    i1 = 8;
                    if (i0 == i1) { block = 7; continue; }
                case 6:
                    block = 12; continue;
                case 7:
                    lA1 = Double.doubleToRawLongBits(((api.com.fasterxml.jackson.core.JsonParser) arg1).getDoubleValue());
                    return Double.longBitsToDouble(lA1);
                case 8:
                    arg1 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).getText();
                    block = 14; continue;
                case 9:
                    ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self)._verifyNullForPrimitive(arg2);
                    return Double.longBitsToDouble(l2);
                case 10:
                    o0 = api.com.fasterxml.jackson.databind.DeserializationFeature.UNWRAP_SINGLE_VALUE_ARRAYS;
                    i0 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).isEnabled$2(o0);
                    if (i0 == 0) { block = 12; continue; }
                case 11:
                    ((api.com.fasterxml.jackson.core.JsonParser) arg1).nextToken();
                    l0 = Double.doubleToRawLongBits(((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self)._parseDoublePrimitive(arg1, arg2));
                    ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self)._verifyEndArrayForSingle(arg1, arg2);
                    return Double.longBitsToDouble(l0);
                case 12:
                    o0 = api.java.lang.Double.TYPE;
                    arg1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).handleUnexpectedToken$2(o0, arg1);
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.Number.class);
                    lA1 = Double.doubleToRawLongBits(((api.java.lang.Number) arg1).doubleValue());
                    return Double.longBitsToDouble(lA1);
                case 13:
                    o0 = api.java.lang.Double.TYPE;
                    arg1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).extractScalarFromObject(arg1, self, o0);
                case 14:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self)._checkDoubleSpecialValue(arg1);
                    if (o0 == null) { block = 16; continue; }
                case 15:
                    lA1 = Double.doubleToRawLongBits(((api.java.lang.Double) o0).doubleValue());
                    return Double.longBitsToDouble(lA1);
                case 16:
                    o0 = api.com.fasterxml.jackson.databind.type.LogicalType.Integer;
                    o1 = api.java.lang.Double.TYPE;
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self)._checkFromStringCoercion(arg2, arg1, o0, o1);
                    o1 = api.com.fasterxml.jackson.databind.cfg.CoercionAction.AsNull;
                    if (o0 != o1) { block = 18; continue; }
                case 17:
                    return Double.longBitsToDouble(l2);
                case 18:
                    o1 = api.com.fasterxml.jackson.databind.cfg.CoercionAction.AsEmpty;
                    if (o0 != o1) { block = 20; continue; }
                case 19:
                    return Double.longBitsToDouble(l2);
                case 20:
                    arg1 = ((api.java.lang.String) arg1).trim();
                    i0 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self)._hasTextualNull(arg1);
                    if (i0 == 0) { block = 22; continue; }
                case 21:
                    ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self)._verifyNullForPrimitiveCoercion(arg2, arg1);
                    return Double.longBitsToDouble(l2);
                case 22:
                    lA1 = Double.doubleToRawLongBits(((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self)._parseDoublePrimitive$2(arg2, arg1));
                    return Double.longBitsToDouble(lA1);
            }
        }
    }

    /** _parseDoublePrimitive(Lcom/fasterxml/jackson/databind/DeserializationContext;Ljava/lang/String;)D */
    public static double _parseDoublePrimitive$2(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        long lA1 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        lA1 = Double.doubleToRawLongBits(api.com.fasterxml.jackson.databind.deser.std.StdDeserializer._parseDouble(arg2));
                    } catch (caught.api.java.lang.IllegalArgumentException error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    return Double.longBitsToDouble(lA1);
                case 2:
                    o0 = api.java.lang.Double.TYPE;
                    i1 = 0;
                    o1 = null;
                    o1 = new api.java.lang.Object[i1];
                    o2 = "not a valid `double` value (as String to convert)";
                    arg1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg1).handleWeirdStringValue(o0, arg2, o2, o1);
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.Number.class);
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self)._nonNullNumber(arg1);
                    lA1 = Double.doubleToRawLongBits(((api.java.lang.Number) arg1).doubleValue());
                    return Double.longBitsToDouble(lA1);
            }
        }
    }

    /** _parseFloatPrimitive(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;)F */
    public static float _parseFloatPrimitive(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).currentTokenId();
                    i1 = 1;
                    i2 = 0;
                    o2 = null;
                    if (i0 == i1) { block = 13; continue; }
                case 1:
                    i1 = 3;
                    if (i0 == i1) { block = 10; continue; }
                case 2:
                    i1 = 11;
                    if (i0 == i1) { block = 9; continue; }
                case 3:
                    i1 = 6;
                    if (i0 == i1) { block = 8; continue; }
                case 4:
                    i1 = 7;
                    if (i0 == i1) { block = 7; continue; }
                case 5:
                    i1 = 8;
                    if (i0 == i1) { block = 7; continue; }
                case 6:
                    block = 12; continue;
                case 7:
                    iA1 = Float.floatToRawIntBits(((api.com.fasterxml.jackson.core.JsonParser) arg1).getFloatValue());
                    return Float.intBitsToFloat(iA1);
                case 8:
                    arg1 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).getText();
                    block = 14; continue;
                case 9:
                    ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self)._verifyNullForPrimitive(arg2);
                    return Float.intBitsToFloat(i2);
                case 10:
                    o0 = api.com.fasterxml.jackson.databind.DeserializationFeature.UNWRAP_SINGLE_VALUE_ARRAYS;
                    i0 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).isEnabled$2(o0);
                    if (i0 == 0) { block = 12; continue; }
                case 11:
                    ((api.com.fasterxml.jackson.core.JsonParser) arg1).nextToken();
                    i0 = Float.floatToRawIntBits(((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self)._parseFloatPrimitive(arg1, arg2));
                    ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self)._verifyEndArrayForSingle(arg1, arg2);
                    return Float.intBitsToFloat(i0);
                case 12:
                    o0 = api.java.lang.Float.TYPE;
                    arg1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).handleUnexpectedToken$2(o0, arg1);
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.Number.class);
                    iA1 = Float.floatToRawIntBits(((api.java.lang.Number) arg1).floatValue());
                    return Float.intBitsToFloat(iA1);
                case 13:
                    o0 = api.java.lang.Float.TYPE;
                    arg1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).extractScalarFromObject(arg1, self, o0);
                case 14:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self)._checkFloatSpecialValue(arg1);
                    if (o0 == null) { block = 16; continue; }
                case 15:
                    iA1 = Float.floatToRawIntBits(((api.java.lang.Float) o0).floatValue());
                    return Float.intBitsToFloat(iA1);
                case 16:
                    o0 = api.com.fasterxml.jackson.databind.type.LogicalType.Integer;
                    o1 = api.java.lang.Float.TYPE;
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self)._checkFromStringCoercion(arg2, arg1, o0, o1);
                    o1 = api.com.fasterxml.jackson.databind.cfg.CoercionAction.AsNull;
                    if (o0 != o1) { block = 18; continue; }
                case 17:
                    return Float.intBitsToFloat(i2);
                case 18:
                    o1 = api.com.fasterxml.jackson.databind.cfg.CoercionAction.AsEmpty;
                    if (o0 != o1) { block = 20; continue; }
                case 19:
                    return Float.intBitsToFloat(i2);
                case 20:
                    arg1 = ((api.java.lang.String) arg1).trim();
                    i0 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self)._hasTextualNull(arg1);
                    if (i0 == 0) { block = 22; continue; }
                case 21:
                    ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self)._verifyNullForPrimitiveCoercion(arg2, arg1);
                    return Float.intBitsToFloat(i2);
                case 22:
                    iA1 = Float.floatToRawIntBits(((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self)._parseFloatPrimitive$2(arg2, arg1));
                    return Float.intBitsToFloat(iA1);
            }
        }
    }

    /** _parseFloatPrimitive(Lcom/fasterxml/jackson/databind/DeserializationContext;Ljava/lang/String;)F */
    public static float _parseFloatPrimitive$2(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        iA1 = Float.floatToRawIntBits(api.java.lang.Float.parseFloat(arg2));
                    } catch (caught.api.java.lang.IllegalArgumentException error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    return Float.intBitsToFloat(iA1);
                case 2:
                    o0 = api.java.lang.Float.TYPE;
                    i1 = 0;
                    o1 = null;
                    o1 = new api.java.lang.Object[i1];
                    o2 = "not a valid `float` value";
                    arg1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg1).handleWeirdStringValue(o0, arg2, o2, o1);
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.Number.class);
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self)._nonNullNumber(arg1);
                    iA1 = Float.floatToRawIntBits(((api.java.lang.Number) arg1).floatValue());
                    return Float.intBitsToFloat(iA1);
            }
        }
    }

    /** _parseIntPrimitive(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;)I */
    public static int _parseIntPrimitive(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).currentTokenId();
                    i1 = 1;
                    i2 = 0;
                    o2 = null;
                    if (i0 == i1) { block = 18; continue; }
                case 1:
                    i1 = 3;
                    if (i0 == i1) { block = 15; continue; }
                case 2:
                    i1 = 11;
                    if (i0 == i1) { block = 14; continue; }
                case 3:
                    i1 = 6;
                    if (i0 == i1) { block = 13; continue; }
                case 4:
                    i1 = 7;
                    if (i0 == i1) { block = 12; continue; }
                case 5:
                    i1 = 8;
                    if (i0 == i1) { block = 7; continue; }
                case 6:
                    block = 17; continue;
                case 7:
                    o0 = api.java.lang.Integer.TYPE;
                    arg2 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self)._checkFloatToIntCoercion(arg1, arg2, o0);
                    o0 = api.com.fasterxml.jackson.databind.cfg.CoercionAction.AsNull;
                    if (arg2 != o0) { block = 9; continue; }
                case 8:
                    return i2;
                case 9:
                    o0 = api.com.fasterxml.jackson.databind.cfg.CoercionAction.AsEmpty;
                    if (arg2 != o0) { block = 11; continue; }
                case 10:
                    return i2;
                case 11:
                    iA1 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).getValueAsInt();
                    return iA1;
                case 12:
                    iA1 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).getIntValue();
                    return iA1;
                case 13:
                    arg1 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).getText();
                    block = 19; continue;
                case 14:
                    ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self)._verifyNullForPrimitive(arg2);
                    return i2;
                case 15:
                    o0 = api.com.fasterxml.jackson.databind.DeserializationFeature.UNWRAP_SINGLE_VALUE_ARRAYS;
                    i0 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).isEnabled$2(o0);
                    if (i0 == 0) { block = 17; continue; }
                case 16:
                    ((api.com.fasterxml.jackson.core.JsonParser) arg1).nextToken();
                    i0 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self)._parseIntPrimitive(arg1, arg2);
                    ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self)._verifyEndArrayForSingle(arg1, arg2);
                    return i0;
                case 17:
                    o0 = api.java.lang.Integer.TYPE;
                    arg1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).handleUnexpectedToken$2(o0, arg1);
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.Number.class);
                    iA1 = ((api.java.lang.Number) arg1).intValue();
                    return iA1;
                case 18:
                    o0 = api.java.lang.Integer.TYPE;
                    arg1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).extractScalarFromObject(arg1, self, o0);
                case 19:
                    o0 = api.com.fasterxml.jackson.databind.type.LogicalType.Integer;
                    o1 = api.java.lang.Integer.TYPE;
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self)._checkFromStringCoercion(arg2, arg1, o0, o1);
                    o1 = api.com.fasterxml.jackson.databind.cfg.CoercionAction.AsNull;
                    if (o0 != o1) { block = 21; continue; }
                case 20:
                    return i2;
                case 21:
                    o1 = api.com.fasterxml.jackson.databind.cfg.CoercionAction.AsEmpty;
                    if (o0 != o1) { block = 23; continue; }
                case 22:
                    return i2;
                case 23:
                    arg1 = ((api.java.lang.String) arg1).trim();
                    i0 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self)._hasTextualNull(arg1);
                    if (i0 == 0) { block = 25; continue; }
                case 24:
                    ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self)._verifyNullForPrimitiveCoercion(arg2, arg1);
                    return i2;
                case 25:
                    iA1 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self)._parseIntPrimitive$2(arg2, arg1);
                    return iA1;
            }
        }
    }

    /** _parseIntPrimitive(Lcom/fasterxml/jackson/databind/DeserializationContext;Ljava/lang/String;)I */
    public static int _parseIntPrimitive$2(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        long l0 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        i0 = ((api.java.lang.String) arg2).length();
                        i1 = 9;
                        if (i0 <= i1) { block = 4; continue; }
                    } catch (caught.api.java.lang.IllegalArgumentException error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 1:
                    try {
                        l0 = api.java.lang.Long.parseLong(arg2);
                        i2 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self)._intOverflow(l0);
                        if (i2 == 0) { block = 3; continue; }
                    } catch (caught.api.java.lang.IllegalArgumentException error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 2:
                    try {
                        o0 = api.java.lang.Integer.TYPE;
                        o1 = "Overflow: numeric value (%s) out of range of int (%d -%d)";
                        i2 = -2147483648;
                        o2 = api.java.lang.Integer.valueOf(i2);
                        i3 = 0x7fffffff;
                        o3 = api.java.lang.Integer.valueOf(i3);
                        o2 = new api.java.lang.Object[] {(api.java.lang.Object) arg2, (api.java.lang.Object) o2, (api.java.lang.Object) o3};
                        o0 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg1).handleWeirdStringValue(o0, arg2, o1, o2);
                        o0 = bridge.Runtime.cast(o0, api.java.lang.Number.class);
                        o0 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self)._nonNullNumber(o0);
                        iA1 = ((api.java.lang.Number) o0).intValue();
                        return iA1;
                    } catch (caught.api.java.lang.IllegalArgumentException error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 3:
                    try {
                        iA1 = (int) l0;
                        return iA1;
                    } catch (caught.api.java.lang.IllegalArgumentException error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 4:
                    try {
                        iA1 = api.com.fasterxml.jackson.core.io.NumberInput.parseInt(arg2);
                    } catch (caught.api.java.lang.IllegalArgumentException error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 5:
                    return iA1;
                case 6:
                    o0 = api.java.lang.Integer.TYPE;
                    i1 = 0;
                    o1 = null;
                    o1 = new api.java.lang.Object[i1];
                    o2 = "not a valid `int` value";
                    arg1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg1).handleWeirdStringValue(o0, arg2, o2, o1);
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.Number.class);
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self)._nonNullNumber(arg1);
                    iA1 = ((api.java.lang.Number) arg1).intValue();
                    return iA1;
            }
        }
    }

    /** _parseInteger(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;Ljava/lang/Class;)Ljava/lang/Integer; */
    public static Object _parseInteger(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA1 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).currentTokenId();
                    i1 = 1;
                    if (i0 == i1) { block = 16; continue; }
                case 1:
                    i1 = 3;
                    if (i0 == i1) { block = 15; continue; }
                case 2:
                    i1 = 11;
                    if (i0 == i1) { block = 14; continue; }
                case 3:
                    i1 = 6;
                    if (i0 == i1) { block = 13; continue; }
                case 4:
                    i1 = 7;
                    if (i0 == i1) { block = 12; continue; }
                case 5:
                    i1 = 8;
                    if (i0 == i1) { block = 7; continue; }
                case 6:
                    arg3 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self).getValueType(arg2);
                    arg1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).handleUnexpectedToken(arg3, arg1);
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.Integer.class);
                    return arg1;
                case 7:
                    arg3 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self)._checkFloatToIntCoercion(arg1, arg2, arg3);
                    o0 = api.com.fasterxml.jackson.databind.cfg.CoercionAction.AsNull;
                    if (arg3 != o0) { block = 9; continue; }
                case 8:
                    arg1 = ((api.com.fasterxml.jackson.databind.JsonDeserializer) self).getNullValue(arg2);
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.Integer.class);
                    return arg1;
                case 9:
                    o0 = api.com.fasterxml.jackson.databind.cfg.CoercionAction.AsEmpty;
                    if (arg3 != o0) { block = 11; continue; }
                case 10:
                    arg1 = ((api.com.fasterxml.jackson.databind.JsonDeserializer) self).getEmptyValue(arg2);
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.Integer.class);
                    return arg1;
                case 11:
                    iA1 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).getValueAsInt();
                    arg1 = api.java.lang.Integer.valueOf(iA1);
                    return arg1;
                case 12:
                    iA1 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).getIntValue();
                    arg1 = api.java.lang.Integer.valueOf(iA1);
                    return arg1;
                case 13:
                    arg1 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).getText();
                    block = 17; continue;
                case 14:
                    arg1 = ((api.com.fasterxml.jackson.databind.JsonDeserializer) self).getNullValue(arg2);
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.Integer.class);
                    return arg1;
                case 15:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self)._deserializeFromArray(arg1, arg2);
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.Integer.class);
                    return arg1;
                case 16:
                    arg1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).extractScalarFromObject(arg1, self, arg3);
                case 17:
                    arg3 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self)._checkFromStringCoercion(arg2, arg1);
                    o0 = api.com.fasterxml.jackson.databind.cfg.CoercionAction.AsNull;
                    if (arg3 != o0) { block = 19; continue; }
                case 18:
                    arg1 = ((api.com.fasterxml.jackson.databind.JsonDeserializer) self).getNullValue(arg2);
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.Integer.class);
                    return arg1;
                case 19:
                    o0 = api.com.fasterxml.jackson.databind.cfg.CoercionAction.AsEmpty;
                    if (arg3 != o0) { block = 21; continue; }
                case 20:
                    arg1 = ((api.com.fasterxml.jackson.databind.JsonDeserializer) self).getEmptyValue(arg2);
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.Integer.class);
                    return arg1;
                case 21:
                    arg1 = ((api.java.lang.String) arg1).trim();
                    iA3 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self)._checkTextualNull(arg2, arg1);
                    if (iA3 == 0) { block = 23; continue; }
                case 22:
                    arg1 = ((api.com.fasterxml.jackson.databind.JsonDeserializer) self).getNullValue(arg2);
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.Integer.class);
                    return arg1;
                case 23:
                    iA1 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self)._parseIntPrimitive$2(arg2, arg1);
                    arg1 = api.java.lang.Integer.valueOf(iA1);
                    return arg1;
            }
        }
    }

    /** _parseLong(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;Ljava/lang/Class;)Ljava/lang/Long; */
    public static Object _parseLong(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA3 = 0;
        long lA1 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).currentTokenId();
                    i1 = 1;
                    if (i0 == i1) { block = 16; continue; }
                case 1:
                    i1 = 3;
                    if (i0 == i1) { block = 15; continue; }
                case 2:
                    i1 = 11;
                    if (i0 == i1) { block = 14; continue; }
                case 3:
                    i1 = 6;
                    if (i0 == i1) { block = 13; continue; }
                case 4:
                    i1 = 7;
                    if (i0 == i1) { block = 12; continue; }
                case 5:
                    i1 = 8;
                    if (i0 == i1) { block = 7; continue; }
                case 6:
                    arg3 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self).getValueType(arg2);
                    arg1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).handleUnexpectedToken(arg3, arg1);
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.Long.class);
                    return arg1;
                case 7:
                    arg3 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self)._checkFloatToIntCoercion(arg1, arg2, arg3);
                    o0 = api.com.fasterxml.jackson.databind.cfg.CoercionAction.AsNull;
                    if (arg3 != o0) { block = 9; continue; }
                case 8:
                    arg1 = ((api.com.fasterxml.jackson.databind.JsonDeserializer) self).getNullValue(arg2);
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.Long.class);
                    return arg1;
                case 9:
                    o0 = api.com.fasterxml.jackson.databind.cfg.CoercionAction.AsEmpty;
                    if (arg3 != o0) { block = 11; continue; }
                case 10:
                    arg1 = ((api.com.fasterxml.jackson.databind.JsonDeserializer) self).getEmptyValue(arg2);
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.Long.class);
                    return arg1;
                case 11:
                    lA1 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).getValueAsLong();
                    arg1 = api.java.lang.Long.valueOf(lA1);
                    return arg1;
                case 12:
                    lA1 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).getLongValue();
                    arg1 = api.java.lang.Long.valueOf(lA1);
                    return arg1;
                case 13:
                    arg1 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).getText();
                    block = 17; continue;
                case 14:
                    arg1 = ((api.com.fasterxml.jackson.databind.JsonDeserializer) self).getNullValue(arg2);
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.Long.class);
                    return arg1;
                case 15:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self)._deserializeFromArray(arg1, arg2);
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.Long.class);
                    return arg1;
                case 16:
                    arg1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).extractScalarFromObject(arg1, self, arg3);
                case 17:
                    arg3 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self)._checkFromStringCoercion(arg2, arg1);
                    o0 = api.com.fasterxml.jackson.databind.cfg.CoercionAction.AsNull;
                    if (arg3 != o0) { block = 19; continue; }
                case 18:
                    arg1 = ((api.com.fasterxml.jackson.databind.JsonDeserializer) self).getNullValue(arg2);
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.Long.class);
                    return arg1;
                case 19:
                    o0 = api.com.fasterxml.jackson.databind.cfg.CoercionAction.AsEmpty;
                    if (arg3 != o0) { block = 21; continue; }
                case 20:
                    arg1 = ((api.com.fasterxml.jackson.databind.JsonDeserializer) self).getEmptyValue(arg2);
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.Long.class);
                    return arg1;
                case 21:
                    arg1 = ((api.java.lang.String) arg1).trim();
                    iA3 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self)._checkTextualNull(arg2, arg1);
                    if (iA3 == 0) { block = 23; continue; }
                case 22:
                    arg1 = ((api.com.fasterxml.jackson.databind.JsonDeserializer) self).getNullValue(arg2);
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.Long.class);
                    return arg1;
                case 23:
                    lA1 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self)._parseLongPrimitive$2(arg2, arg1);
                    arg1 = api.java.lang.Long.valueOf(lA1);
                    return arg1;
            }
        }
    }

    /** _parseLongPrimitive(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;)J */
    public static long _parseLongPrimitive(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        long l0 = 0L, l2 = 0L, lA1 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).currentTokenId();
                    i1 = 1;
                    l2 = 0L;
                    if (i0 == i1) { block = 18; continue; }
                case 1:
                    i1 = 3;
                    if (i0 == i1) { block = 15; continue; }
                case 2:
                    i1 = 11;
                    if (i0 == i1) { block = 14; continue; }
                case 3:
                    i1 = 6;
                    if (i0 == i1) { block = 13; continue; }
                case 4:
                    i1 = 7;
                    if (i0 == i1) { block = 12; continue; }
                case 5:
                    i1 = 8;
                    if (i0 == i1) { block = 7; continue; }
                case 6:
                    block = 17; continue;
                case 7:
                    o0 = api.java.lang.Long.TYPE;
                    arg2 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self)._checkFloatToIntCoercion(arg1, arg2, o0);
                    o0 = api.com.fasterxml.jackson.databind.cfg.CoercionAction.AsNull;
                    if (arg2 != o0) { block = 9; continue; }
                case 8:
                    return l2;
                case 9:
                    o0 = api.com.fasterxml.jackson.databind.cfg.CoercionAction.AsEmpty;
                    if (arg2 != o0) { block = 11; continue; }
                case 10:
                    return l2;
                case 11:
                    lA1 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).getValueAsLong();
                    return lA1;
                case 12:
                    lA1 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).getLongValue();
                    return lA1;
                case 13:
                    arg1 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).getText();
                    block = 19; continue;
                case 14:
                    ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self)._verifyNullForPrimitive(arg2);
                    return l2;
                case 15:
                    o0 = api.com.fasterxml.jackson.databind.DeserializationFeature.UNWRAP_SINGLE_VALUE_ARRAYS;
                    i0 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).isEnabled$2(o0);
                    if (i0 == 0) { block = 17; continue; }
                case 16:
                    ((api.com.fasterxml.jackson.core.JsonParser) arg1).nextToken();
                    l0 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self)._parseLongPrimitive(arg1, arg2);
                    ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self)._verifyEndArrayForSingle(arg1, arg2);
                    return l0;
                case 17:
                    o0 = api.java.lang.Long.TYPE;
                    arg1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).handleUnexpectedToken$2(o0, arg1);
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.Number.class);
                    lA1 = ((api.java.lang.Number) arg1).longValue();
                    return lA1;
                case 18:
                    o0 = api.java.lang.Long.TYPE;
                    arg1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).extractScalarFromObject(arg1, self, o0);
                case 19:
                    o0 = api.com.fasterxml.jackson.databind.type.LogicalType.Integer;
                    o1 = api.java.lang.Long.TYPE;
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self)._checkFromStringCoercion(arg2, arg1, o0, o1);
                    o1 = api.com.fasterxml.jackson.databind.cfg.CoercionAction.AsNull;
                    if (o0 != o1) { block = 21; continue; }
                case 20:
                    return l2;
                case 21:
                    o1 = api.com.fasterxml.jackson.databind.cfg.CoercionAction.AsEmpty;
                    if (o0 != o1) { block = 23; continue; }
                case 22:
                    return l2;
                case 23:
                    arg1 = ((api.java.lang.String) arg1).trim();
                    i0 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self)._hasTextualNull(arg1);
                    if (i0 == 0) { block = 25; continue; }
                case 24:
                    ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self)._verifyNullForPrimitiveCoercion(arg2, arg1);
                    return l2;
                case 25:
                    lA1 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self)._parseLongPrimitive$2(arg2, arg1);
                    return lA1;
            }
        }
    }

    /** _parseLongPrimitive(Lcom/fasterxml/jackson/databind/DeserializationContext;Ljava/lang/String;)J */
    public static long _parseLongPrimitive$2(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        long lA1 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        lA1 = api.com.fasterxml.jackson.core.io.NumberInput.parseLong(arg2);
                    } catch (caught.api.java.lang.IllegalArgumentException error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    return lA1;
                case 2:
                    o0 = api.java.lang.Long.TYPE;
                    i1 = 0;
                    o1 = null;
                    o1 = new api.java.lang.Object[i1];
                    o2 = "not a valid `long` value";
                    arg1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg1).handleWeirdStringValue(o0, arg2, o2, o1);
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.Number.class);
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self)._nonNullNumber(arg1);
                    lA1 = ((api.java.lang.Number) arg1).longValue();
                    return lA1;
            }
        }
    }

    /** _parseShortPrimitive(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;)S */
    public static int _parseShortPrimitive(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).currentTokenId();
                    i1 = 1;
                    i2 = 0;
                    o2 = null;
                    if (i0 == i1) { block = 18; continue; }
                case 1:
                    i1 = 3;
                    if (i0 == i1) { block = 15; continue; }
                case 2:
                    i1 = 11;
                    if (i0 == i1) { block = 14; continue; }
                case 3:
                    i1 = 6;
                    if (i0 == i1) { block = 13; continue; }
                case 4:
                    i1 = 7;
                    if (i0 == i1) { block = 12; continue; }
                case 5:
                    i1 = 8;
                    if (i0 == i1) { block = 7; continue; }
                case 6:
                    block = 17; continue;
                case 7:
                    o0 = api.java.lang.Short.TYPE;
                    arg2 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self)._checkFloatToIntCoercion(arg1, arg2, o0);
                    o0 = api.com.fasterxml.jackson.databind.cfg.CoercionAction.AsNull;
                    if (arg2 != o0) { block = 9; continue; }
                case 8:
                    return i2;
                case 9:
                    o0 = api.com.fasterxml.jackson.databind.cfg.CoercionAction.AsEmpty;
                    if (arg2 != o0) { block = 11; continue; }
                case 10:
                    return i2;
                case 11:
                    iA1 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).getShortValue();
                    return iA1;
                case 12:
                    iA1 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).getShortValue();
                    return iA1;
                case 13:
                    arg1 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).getText();
                    block = 19; continue;
                case 14:
                    ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self)._verifyNullForPrimitive(arg2);
                    return i2;
                case 15:
                    o0 = api.com.fasterxml.jackson.databind.DeserializationFeature.UNWRAP_SINGLE_VALUE_ARRAYS;
                    i0 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).isEnabled$2(o0);
                    if (i0 == 0) { block = 17; continue; }
                case 16:
                    ((api.com.fasterxml.jackson.core.JsonParser) arg1).nextToken();
                    i0 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self)._parseShortPrimitive(arg1, arg2);
                    ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self)._verifyEndArrayForSingle(arg1, arg2);
                    return i0;
                case 17:
                    o0 = api.java.lang.Short.TYPE;
                    o0 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).constructType(o0);
                    arg1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).handleUnexpectedToken(o0, arg1);
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.Short.class);
                    iA1 = ((api.java.lang.Short) arg1).shortValue();
                    return iA1;
                case 18:
                    o0 = api.java.lang.Short.TYPE;
                    arg1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).extractScalarFromObject(arg1, self, o0);
                case 19:
                    o0 = api.com.fasterxml.jackson.databind.type.LogicalType.Integer;
                    o1 = api.java.lang.Short.TYPE;
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self)._checkFromStringCoercion(arg2, arg1, o0, o1);
                    o3 = api.com.fasterxml.jackson.databind.cfg.CoercionAction.AsNull;
                    if (o0 != o3) { block = 21; continue; }
                case 20:
                    return i2;
                case 21:
                    o3 = api.com.fasterxml.jackson.databind.cfg.CoercionAction.AsEmpty;
                    if (o0 != o3) { block = 23; continue; }
                case 22:
                    return i2;
                case 23:
                    arg1 = ((api.java.lang.String) arg1).trim();
                    i0 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self)._hasTextualNull(arg1);
                    if (i0 == 0) { block = 25; continue; }
                case 24:
                    ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self)._verifyNullForPrimitiveCoercion(arg2, arg1);
                    return i2;
                case 25:
                    try {
                        i0 = api.com.fasterxml.jackson.core.io.NumberInput.parseInt(arg1);
                    } catch (caught.api.java.lang.IllegalArgumentException error) {
                        caughtError = error;
                        block = 29; continue;
                    }
                case 26:
                    i3 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self)._shortOverflow(i0);
                    if (i3 == 0) { block = 28; continue; }
                case 27:
                    o0 = "overflow, value cannot be represented as 16-bit value";
                    o2 = new api.java.lang.Object[i2];
                    arg1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).handleWeirdStringValue(o1, arg1, o0, o2);
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.Short.class);
                    iA1 = ((api.java.lang.Short) arg1).shortValue();
                    return iA1;
                case 28:
                    iA1 = (short) i0;
                    return iA1;
                case 29:
                    o0 = api.java.lang.Short.TYPE;
                    o1 = "not a valid `short` value";
                    o2 = new api.java.lang.Object[i2];
                    arg1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).handleWeirdStringValue(o0, arg1, o1, o2);
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.Short.class);
                    iA1 = ((api.java.lang.Short) arg1).shortValue();
                    return iA1;
            }
        }
    }

    /** _parseString(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;)Ljava/lang/String; */
    public static Object _parseString(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.fasterxml.jackson.core.JsonToken.VALUE_STRING;
                    i0 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).hasToken(o0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).getText();
                    return arg1;
                case 2:
                    o0 = api.com.fasterxml.jackson.core.JsonToken.VALUE_EMBEDDED_OBJECT;
                    i0 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).hasToken(o0);
                    if (i0 == 0) { block = 8; continue; }
                case 3:
                    arg1 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).getEmbeddedObject();
                    i0 = (arg1 instanceof byte[] ? 1 : 0);
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    arg2 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).getBase64Variant();
                    arg1 = bridge.Runtime.cast(arg1, byte[].class);
                    i0 = 0;
                    o0 = null;
                    arg1 = ((api.com.fasterxml.jackson.core.Base64Variant) arg2).encode(arg1, i0);
                    return arg1;
                case 5:
                    if (arg1 != null) { block = 7; continue; }
                case 6:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
                case 7:
                    arg1 = ((api.java.lang.Object) arg1).$toString();
                    return arg1;
                case 8:
                    o0 = api.com.fasterxml.jackson.core.JsonToken.START_OBJECT;
                    i0 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).hasToken(o0);
                    if (i0 == 0) { block = 10; continue; }
                case 9:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self)._valueClass;
                    arg1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).extractScalarFromObject(arg1, self, o0);
                    return arg1;
                case 10:
                    o0 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).getValueAsString();
                    if (o0 == null) { block = 12; continue; }
                case 11:
                    return o0;
                case 12:
                    o0 = api.java.lang.String.class;
                    arg1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).handleUnexpectedToken$2(o0, arg1);
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.String.class);
                    return arg1;
            }
        }
    }

    /** _reportFailedNullCoerce(Lcom/fasterxml/jackson/databind/DeserializationContext;ZLjava/lang/Enum;Ljava/lang/String;)V */
    public static void _reportFailedNullCoerce(Object self, Object arg1, int arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, oA2 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 == 0) { block = 2; continue; }
                case 1:
                    oA2 = "enable";
                    block = 3; continue;
                case 2:
                    oA2 = "disable";
                case 3:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self)._coercedTypeDesc();
                    o1 = ((api.java.lang.Enum) arg3).getDeclaringClass();
                    o1 = ((api.java.lang.Class) o1).getSimpleName();
                    arg3 = ((api.java.lang.Enum) arg3).name();
                    oA2 = new api.java.lang.Object[] {(api.java.lang.Object) arg4, (api.java.lang.Object) o0, (api.java.lang.Object) oA2, (api.java.lang.Object) o1, (api.java.lang.Object) arg3};
                    arg3 = "Cannot coerce %s to Null value as %s (%s `%s.%s` to allow)";
                    ((api.com.fasterxml.jackson.databind.DeserializationContext) arg1).reportInputMismatch$4(self, arg3, oA2);
                    return;
            }
        }
    }

    /** _shortOverflow(I)Z */
    public static int _shortOverflow(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = -32768;
                    if (arg1 < i0) { block = 4; continue; }
                case 1:
                    i0 = 32767;
                    if (arg1 <= i0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    arg1 = 0;
                    oA1 = null;
                    block = 5; continue;
                case 4:
                    arg1 = 1;
                case 5:
                    return arg1;
            }
        }
    }

    /** _verifyEndArrayForSingle(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;)V */
    public static void _verifyEndArrayForSingle(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).nextToken();
                    o1 = api.com.fasterxml.jackson.core.JsonToken.END_ARRAY;
                    if (o0 == o1) { block = 2; continue; }
                case 1:
                    ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self).handleMissingEndArrayForSingle(arg1, arg2);
                case 2:
                    return;
            }
        }
    }

    /** _verifyNullForPrimitive(Lcom/fasterxml/jackson/databind/DeserializationContext;)V */
    public static void _verifyNullForPrimitive(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.fasterxml.jackson.databind.DeserializationFeature.FAIL_ON_NULL_FOR_PRIMITIVES;
                    i0 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg1).isEnabled$2(o0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self)._coercedTypeDesc();
                    o0 = new api.java.lang.Object[] {(api.java.lang.Object) o0};
                    o1 = "Cannot coerce `null` to %s (disable `DeserializationFeature.FAIL_ON_NULL_FOR_PRIMITIVES` to allow)";
                    ((api.com.fasterxml.jackson.databind.DeserializationContext) arg1).reportInputMismatch$4(self, o1, o0);
                case 2:
                    return;
            }
        }
    }

    /** _verifyNullForPrimitiveCoercion(Lcom/fasterxml/jackson/databind/DeserializationContext;Ljava/lang/String;)V */
    public static void _verifyNullForPrimitiveCoercion(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.fasterxml.jackson.databind.MapperFeature.ALLOW_COERCION_OF_SCALARS;
                    i1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg1).isEnabled(o0);
                    if (i1 != 0) { block = 2; continue; }
                case 1:
                    i1 = 1;
                    block = 4; continue;
                case 2:
                    o0 = api.com.fasterxml.jackson.databind.DeserializationFeature.FAIL_ON_NULL_FOR_PRIMITIVES;
                    i1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg1).isEnabled$2(o0);
                    if (i1 == 0) { block = 8; continue; }
                case 3:
                    i1 = 0;
                    o1 = null;
                case 4:
                    i2 = ((api.java.lang.String) arg2).isEmpty();
                    if (i2 == 0) { block = 6; continue; }
                case 5:
                    arg2 = "empty String (\"\")";
                    block = 7; continue;
                case 6:
                    o2 = "String \"%s\"";
                    arg2 = new api.java.lang.Object[] {(api.java.lang.Object) arg2};
                    arg2 = api.java.lang.String.format(o2, arg2);
                case 7:
                    ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self)._reportFailedNullCoerce(arg1, i1, o0, arg2);
                case 8:
                    return;
            }
        }
    }

    /** _verifyNullForScalarCoercion(Lcom/fasterxml/jackson/databind/DeserializationContext;Ljava/lang/String;)V */
    public static void _verifyNullForScalarCoercion(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.fasterxml.jackson.databind.MapperFeature.ALLOW_COERCION_OF_SCALARS;
                    i1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg1).isEnabled(o0);
                    if (i1 != 0) { block = 5; continue; }
                case 1:
                    i1 = ((api.java.lang.String) arg2).isEmpty();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    arg2 = "empty String (\"\")";
                    block = 4; continue;
                case 3:
                    o1 = "String \"%s\"";
                    arg2 = new api.java.lang.Object[] {(api.java.lang.Object) arg2};
                    arg2 = api.java.lang.String.format(o1, arg2);
                case 4:
                    i1 = 1;
                    ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self)._reportFailedNullCoerce(arg1, i1, o0, arg2);
                case 5:
                    return;
            }
        }
    }

    /** _verifyNumberForScalarCoercion(Lcom/fasterxml/jackson/databind/DeserializationContext;Lcom/fasterxml/jackson/core/JsonParser;)V */
    public static void _verifyNumberForScalarCoercion(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.fasterxml.jackson.databind.MapperFeature.ALLOW_COERCION_OF_SCALARS;
                    i1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg1).isEnabled(o0);
                    if (i1 != 0) { block = 2; continue; }
                case 1:
                    arg2 = ((api.com.fasterxml.jackson.core.JsonParser) arg2).getText();
                    o1 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self)._coercedTypeDesc();
                    o2 = ((api.java.lang.Enum) o0).getDeclaringClass();
                    o2 = ((api.java.lang.Class) o2).getSimpleName();
                    o0 = ((api.java.lang.Enum) o0).name();
                    arg2 = new api.java.lang.Object[] {(api.java.lang.Object) arg2, (api.java.lang.Object) o1, (api.java.lang.Object) o2, (api.java.lang.Object) o0};
                    o0 = "Cannot coerce Number (%s) to %s (enable `%s.%s` to allow)";
                    ((api.com.fasterxml.jackson.databind.DeserializationContext) arg1).reportInputMismatch$4(self, o0, arg2);
                case 2:
                    return;
            }
        }
    }

    /** _verifyStringForScalarCoercion(Lcom/fasterxml/jackson/databind/DeserializationContext;Ljava/lang/String;)V */
    public static void _verifyStringForScalarCoercion(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.fasterxml.jackson.databind.MapperFeature.ALLOW_COERCION_OF_SCALARS;
                    i1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg1).isEnabled(o0);
                    if (i1 != 0) { block = 2; continue; }
                case 1:
                    o1 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self)._coercedTypeDesc();
                    o2 = ((api.java.lang.Enum) o0).getDeclaringClass();
                    o2 = ((api.java.lang.Class) o2).getSimpleName();
                    o0 = ((api.java.lang.Enum) o0).name();
                    arg2 = new api.java.lang.Object[] {(api.java.lang.Object) arg2, (api.java.lang.Object) o1, (api.java.lang.Object) o2, (api.java.lang.Object) o0};
                    o0 = "Cannot coerce String \"%s\" to %s (enable `%s.%s` to allow)";
                    ((api.com.fasterxml.jackson.databind.DeserializationContext) arg1).reportInputMismatch$4(self, o0, arg2);
                case 2:
                    return;
            }
        }
    }

    /** deserializeWithType(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;Lcom/fasterxml/jackson/databind/jsontype/TypeDeserializer;)Ljava/lang/Object; */
    public static Object deserializeWithType(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.databind.jsontype.TypeDeserializer) arg3).deserializeTypedFromAny(arg1, arg2);
        return arg1;
    }

    /** findContentNullProvider(Lcom/fasterxml/jackson/databind/DeserializationContext;Lcom/fasterxml/jackson/databind/BeanProperty;Lcom/fasterxml/jackson/databind/JsonDeserializer;)Lcom/fasterxml/jackson/databind/deser/NullValueProvider; */
    public static Object findContentNullProvider(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self).findContentNullStyle(arg1, arg2);
                    o1 = api.com.fasterxml.jackson.annotation.Nulls.SKIP;
                    if (o0 != o1) { block = 2; continue; }
                case 1:
                    arg1 = api.com.fasterxml.jackson.databind.deser.impl.NullsConstantProvider.skipper();
                    return arg1;
                case 2:
                    o1 = api.com.fasterxml.jackson.annotation.Nulls.FAIL;
                    if (o0 != o1) { block = 8; continue; }
                case 3:
                    if (arg2 != null) { block = 7; continue; }
                case 4:
                    arg2 = ((api.com.fasterxml.jackson.databind.JsonDeserializer) arg3).handledType();
                    arg1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg1).constructType(arg2);
                    iA2 = ((api.com.fasterxml.jackson.databind.JavaType) arg1).isContainerType();
                    if (iA2 == 0) { block = 6; continue; }
                case 5:
                    arg1 = ((api.com.fasterxml.jackson.databind.JavaType) arg1).getContentType();
                case 6:
                    arg1 = api.com.fasterxml.jackson.databind.deser.impl.NullsFailProvider.constructForRootValue(arg1);
                    return arg1;
                case 7:
                    arg1 = ((api.com.fasterxml.jackson.databind.BeanProperty) arg2).getType();
                    arg1 = ((api.com.fasterxml.jackson.databind.JavaType) arg1).getContentType();
                    arg1 = api.com.fasterxml.jackson.databind.deser.impl.NullsFailProvider.constructForProperty(arg2, arg1);
                    return arg1;
                case 8:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self)._findNullProvider(arg1, arg2, o0, arg3);
                    if (arg1 == null) { block = 10; continue; }
                case 9:
                    return arg1;
                case 10:
                    return arg3;
            }
        }
    }

    /** findContentNullStyle(Lcom/fasterxml/jackson/databind/DeserializationContext;Lcom/fasterxml/jackson/databind/BeanProperty;)Lcom/fasterxml/jackson/annotation/Nulls; */
    public static Object findContentNullStyle(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 == null) { block = 2; continue; }
                case 1:
                    arg1 = ((api.com.fasterxml.jackson.databind.BeanProperty) arg2).getMetadata();
                    arg1 = ((api.com.fasterxml.jackson.databind.PropertyMetadata) arg1).getContentNulls();
                    return arg1;
                case 2:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** findConvertingContentDeserializer(Lcom/fasterxml/jackson/databind/DeserializationContext;Lcom/fasterxml/jackson/databind/BeanProperty;Lcom/fasterxml/jackson/databind/JsonDeserializer;)Lcom/fasterxml/jackson/databind/JsonDeserializer; */
    public static Object findConvertingContentDeserializer(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg1).getAnnotationIntrospector();
                    i1 = api.com.fasterxml.jackson.databind.deser.std.StdDeserializer._neitherNull(o0, arg2);
                    if (i1 == 0) { block = 6; continue; }
                case 1:
                    o1 = ((api.com.fasterxml.jackson.databind.BeanProperty) arg2).getMember();
                    if (o1 == null) { block = 6; continue; }
                case 2:
                    o0 = ((api.com.fasterxml.jackson.databind.AnnotationIntrospector) o0).findDeserializationContentConverter(o1);
                    if (o0 == null) { block = 6; continue; }
                case 3:
                    o1 = ((api.com.fasterxml.jackson.databind.BeanProperty) arg2).getMember();
                    o0 = ((api.com.fasterxml.jackson.databind.DatabindContext) arg1).converterInstance(o1, o0);
                    o1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg1).getTypeFactory();
                    o1 = ((api.com.fasterxml.jackson.databind.util.Converter) o0).getInputType(o1);
                    if (arg3 != null) { block = 5; continue; }
                case 4:
                    arg3 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg1).findContextualValueDeserializer(o1, arg2);
                case 5:
                    arg1 = api.com.fasterxml.jackson.databind.deser.std.StdDelegatingDeserializer.$allocate();
                    ((api.com.fasterxml.jackson.databind.deser.std.StdDelegatingDeserializer) arg1).$init(o0, o1, arg3);
                    return arg1;
                case 6:
                    return arg3;
            }
        }
    }

    /** findDeserializer(Lcom/fasterxml/jackson/databind/DeserializationContext;Lcom/fasterxml/jackson/databind/JavaType;Lcom/fasterxml/jackson/databind/BeanProperty;)Lcom/fasterxml/jackson/databind/JsonDeserializer; */
    public static Object findDeserializer(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg1).findContextualValueDeserializer(arg2, arg3);
        return arg1;
    }

    /** findFormatFeature(Lcom/fasterxml/jackson/databind/DeserializationContext;Lcom/fasterxml/jackson/databind/BeanProperty;Ljava/lang/Class;Lcom/fasterxml/jackson/annotation/JsonFormat$Feature;)Ljava/lang/Boolean; */
    public static Object findFormatFeature(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self).findFormatOverrides(arg1, arg2, arg3);
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    arg1 = ((api.com.fasterxml.jackson.annotation.JsonFormat$Value) arg1).getFeature(arg4);
                    return arg1;
                case 2:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** findFormatOverrides(Lcom/fasterxml/jackson/databind/DeserializationContext;Lcom/fasterxml/jackson/databind/BeanProperty;Ljava/lang/Class;)Lcom/fasterxml/jackson/annotation/JsonFormat$Value; */
    public static Object findFormatOverrides(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 == null) { block = 2; continue; }
                case 1:
                    arg1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg1).getConfig();
                    arg1 = ((api.com.fasterxml.jackson.databind.BeanProperty) arg2).findPropertyFormat(arg1, arg3);
                    return arg1;
                case 2:
                    arg1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg1).getDefaultPropertyFormat(arg3);
                    return arg1;
            }
        }
    }

    /** findValueNullProvider(Lcom/fasterxml/jackson/databind/DeserializationContext;Lcom/fasterxml/jackson/databind/deser/SettableBeanProperty;Lcom/fasterxml/jackson/databind/PropertyMetadata;)Lcom/fasterxml/jackson/databind/deser/NullValueProvider; */
    public static Object findValueNullProvider(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 == null) { block = 2; continue; }
                case 1:
                    arg3 = ((api.com.fasterxml.jackson.databind.PropertyMetadata) arg3).getValueNulls();
                    o0 = ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) arg2).getValueDeserializer();
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self)._findNullProvider(arg1, arg2, arg3, o0);
                    return arg1;
                case 2:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** getValueClass()Ljava/lang/Class; */
    public static Object getValueClass(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self)._valueClass;
        return o0;
    }

    /** getValueInstantiator()Lcom/fasterxml/jackson/databind/deser/ValueInstantiator; */
    public static Object getValueInstantiator(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return o0;
    }

    /** getValueType()Lcom/fasterxml/jackson/databind/JavaType; */
    public static Object getValueType(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self)._valueType;
        return o0;
    }

    /** getValueType(Lcom/fasterxml/jackson/databind/DeserializationContext;)Lcom/fasterxml/jackson/databind/JavaType; */
    public static Object getValueType$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self)._valueType;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    return o0;
                case 2:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self)._valueClass;
                    arg1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg1).constructType(o0);
                    return arg1;
            }
        }
    }

    /** handleMissingEndArrayForSingle(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;)V */
    public static void handleMissingEndArrayForSingle(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        arg1 = api.com.fasterxml.jackson.core.JsonToken.END_ARRAY;
        o0 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self).handledType();
        o0 = ((api.java.lang.Class) o0).getName();
        o0 = new api.java.lang.Object[] {(api.java.lang.Object) o0};
        o1 = "Attempted to unwrap \'%s\' value from an array (with `DeserializationFeature.UNWRAP_SINGLE_VALUE_ARRAYS`) but it contains more than one value";
        ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).reportWrongTokenException(self, arg1, o1, o0);
        return;
    }

    /** handleUnknownProperty(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;Ljava/lang/Object;Ljava/lang/String;)V */
    public static void handleUnknownProperty(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        int iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg3 != null) { block = 2; continue; }
                case 1:
                    arg3 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self).handledType();
                case 2:
                    iA2 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).handleUnknownProperty(arg1, self, arg3, arg4);
                    if (iA2 == 0) { block = 4; continue; }
                case 3:
                    return;
                case 4:
                    ((api.com.fasterxml.jackson.core.JsonParser) arg1).skipChildren();
                    return;
            }
        }
    }

    /** handledType()Ljava/lang/Class; */
    public static Object handledType(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self)._valueClass;
        return o0;
    }

    /** isDefaultDeserializer(Lcom/fasterxml/jackson/databind/JsonDeserializer;)Z */
    public static int isDefaultDeserializer(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        iA1 = api.com.fasterxml.jackson.databind.util.ClassUtil.isJacksonStdImpl(arg1);
        return iA1;
    }

    /** isDefaultKeyDeserializer(Lcom/fasterxml/jackson/databind/KeyDeserializer;)Z */
    public static int isDefaultKeyDeserializer(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        iA1 = api.com.fasterxml.jackson.databind.util.ClassUtil.isJacksonStdImpl(arg1);
        return iA1;
    }
}
