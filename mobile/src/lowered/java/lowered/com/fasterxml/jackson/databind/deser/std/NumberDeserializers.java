package lowered.com.fasterxml.jackson.databind.deser.std;

/** com.fasterxml.jackson.databind.deser.std.NumberDeserializers */
public final class NumberDeserializers {
    /** Ljava/util/HashSet; */
    public static Object _classNames;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.util.HashSet.$allocate();
                    ((api.java.util.HashSet) o0).$init();
                    api.com.fasterxml.jackson.databind.deser.std.NumberDeserializers._classNames = o0;
                    o10 = api.java.math.BigDecimal.class;
                    o11 = api.java.math.BigInteger.class;
                    o1 = api.java.lang.Boolean.class;
                    o2 = api.java.lang.Byte.class;
                    o3 = api.java.lang.Short.class;
                    o4 = api.java.lang.Character.class;
                    o5 = api.java.lang.Integer.class;
                    o6 = api.java.lang.Long.class;
                    o7 = api.java.lang.Float.class;
                    o8 = api.java.lang.Double.class;
                    o9 = api.java.lang.Number.class;
                    o0 = new api.java.lang.Class[] {(api.java.lang.Class) o1, (api.java.lang.Class) o2, (api.java.lang.Class) o3, (api.java.lang.Class) o4, (api.java.lang.Class) o5, (api.java.lang.Class) o6, (api.java.lang.Class) o7, (api.java.lang.Class) o8, (api.java.lang.Class) o9, (api.java.lang.Class) o10, (api.java.lang.Class) o11};
                    i1 = 0;
                    o1 = null;
                case 1:
                    i2 = 11;
                    if (i1 >= i2) { block = 3; continue; }
                case 2:
                    o2 = ((Object[]) o0)[i1];
                    o3 = api.com.fasterxml.jackson.databind.deser.std.NumberDeserializers._classNames;
                    o2 = ((api.java.lang.Class) o2).getName();
                    ((api.java.util.HashSet) o3).add(o2);
                    i1 = i1 + 1;
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** find(Ljava/lang/Class;Ljava/lang/String;)Lcom/fasterxml/jackson/databind/JsonDeserializer; */
    public static Object find(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, iA0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.lang.Class) arg1).isPrimitive();
                    if (i0 == 0) { block = 19; continue; }
                case 1:
                    arg2 = api.java.lang.Integer.TYPE;
                    if (arg1 != arg2) { block = 3; continue; }
                case 2:
                    arg1 = api.com.fasterxml.jackson.databind.deser.std.NumberDeserializers$IntegerDeserializer.primitiveInstance;
                    return arg1;
                case 3:
                    arg2 = api.java.lang.Boolean.TYPE;
                    if (arg1 != arg2) { block = 5; continue; }
                case 4:
                    arg1 = api.com.fasterxml.jackson.databind.deser.std.NumberDeserializers$BooleanDeserializer.primitiveInstance;
                    return arg1;
                case 5:
                    arg2 = api.java.lang.Long.TYPE;
                    if (arg1 != arg2) { block = 7; continue; }
                case 6:
                    arg1 = api.com.fasterxml.jackson.databind.deser.std.NumberDeserializers$LongDeserializer.primitiveInstance;
                    return arg1;
                case 7:
                    arg2 = api.java.lang.Double.TYPE;
                    if (arg1 != arg2) { block = 9; continue; }
                case 8:
                    arg1 = api.com.fasterxml.jackson.databind.deser.std.NumberDeserializers$DoubleDeserializer.primitiveInstance;
                    return arg1;
                case 9:
                    arg2 = api.java.lang.Character.TYPE;
                    if (arg1 != arg2) { block = 11; continue; }
                case 10:
                    arg1 = api.com.fasterxml.jackson.databind.deser.std.NumberDeserializers$CharacterDeserializer.primitiveInstance;
                    return arg1;
                case 11:
                    arg2 = api.java.lang.Byte.TYPE;
                    if (arg1 != arg2) { block = 13; continue; }
                case 12:
                    arg1 = api.com.fasterxml.jackson.databind.deser.std.NumberDeserializers$ByteDeserializer.primitiveInstance;
                    return arg1;
                case 13:
                    arg2 = api.java.lang.Short.TYPE;
                    if (arg1 != arg2) { block = 15; continue; }
                case 14:
                    arg1 = api.com.fasterxml.jackson.databind.deser.std.NumberDeserializers$ShortDeserializer.primitiveInstance;
                    return arg1;
                case 15:
                    arg2 = api.java.lang.Float.TYPE;
                    if (arg1 != arg2) { block = 17; continue; }
                case 16:
                    arg1 = api.com.fasterxml.jackson.databind.deser.std.NumberDeserializers$FloatDeserializer.primitiveInstance;
                    return arg1;
                case 17:
                    arg2 = api.java.lang.Void.TYPE;
                    if (arg1 != arg2) { block = 42; continue; }
                case 18:
                    arg1 = api.com.fasterxml.jackson.databind.deser.std.NullifyingDeserializer.instance;
                    return arg1;
                case 19:
                    o0 = api.com.fasterxml.jackson.databind.deser.std.NumberDeserializers._classNames;
                    iA1 = ((api.java.util.HashSet) o0).contains(arg2);
                    if (iA1 == 0) { block = 43; continue; }
                case 20:
                    arg2 = api.java.lang.Integer.class;
                    if (arg1 != arg2) { block = 22; continue; }
                case 21:
                    arg1 = api.com.fasterxml.jackson.databind.deser.std.NumberDeserializers$IntegerDeserializer.wrapperInstance;
                    return arg1;
                case 22:
                    arg2 = api.java.lang.Boolean.class;
                    if (arg1 != arg2) { block = 24; continue; }
                case 23:
                    arg1 = api.com.fasterxml.jackson.databind.deser.std.NumberDeserializers$BooleanDeserializer.wrapperInstance;
                    return arg1;
                case 24:
                    arg2 = api.java.lang.Long.class;
                    if (arg1 != arg2) { block = 26; continue; }
                case 25:
                    arg1 = api.com.fasterxml.jackson.databind.deser.std.NumberDeserializers$LongDeserializer.wrapperInstance;
                    return arg1;
                case 26:
                    arg2 = api.java.lang.Double.class;
                    if (arg1 != arg2) { block = 28; continue; }
                case 27:
                    arg1 = api.com.fasterxml.jackson.databind.deser.std.NumberDeserializers$DoubleDeserializer.wrapperInstance;
                    return arg1;
                case 28:
                    arg2 = api.java.lang.Character.class;
                    if (arg1 != arg2) { block = 30; continue; }
                case 29:
                    arg1 = api.com.fasterxml.jackson.databind.deser.std.NumberDeserializers$CharacterDeserializer.wrapperInstance;
                    return arg1;
                case 30:
                    arg2 = api.java.lang.Byte.class;
                    if (arg1 != arg2) { block = 32; continue; }
                case 31:
                    arg1 = api.com.fasterxml.jackson.databind.deser.std.NumberDeserializers$ByteDeserializer.wrapperInstance;
                    return arg1;
                case 32:
                    arg2 = api.java.lang.Short.class;
                    if (arg1 != arg2) { block = 34; continue; }
                case 33:
                    arg1 = api.com.fasterxml.jackson.databind.deser.std.NumberDeserializers$ShortDeserializer.wrapperInstance;
                    return arg1;
                case 34:
                    arg2 = api.java.lang.Float.class;
                    if (arg1 != arg2) { block = 36; continue; }
                case 35:
                    arg1 = api.com.fasterxml.jackson.databind.deser.std.NumberDeserializers$FloatDeserializer.wrapperInstance;
                    return arg1;
                case 36:
                    arg2 = api.java.lang.Number.class;
                    if (arg1 != arg2) { block = 38; continue; }
                case 37:
                    arg1 = api.com.fasterxml.jackson.databind.deser.std.NumberDeserializers$NumberDeserializer.instance;
                    return arg1;
                case 38:
                    arg2 = api.java.math.BigDecimal.class;
                    if (arg1 != arg2) { block = 40; continue; }
                case 39:
                    arg1 = api.com.fasterxml.jackson.databind.deser.std.NumberDeserializers$BigDecimalDeserializer.instance;
                    return arg1;
                case 40:
                    arg2 = api.java.math.BigInteger.class;
                    if (arg1 != arg2) { block = 42; continue; }
                case 41:
                    arg1 = api.com.fasterxml.jackson.databind.deser.std.NumberDeserializers$BigIntegerDeserializer.instance;
                    return arg1;
                case 42:
                    arg2 = api.java.lang.IllegalArgumentException.$allocate();
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "Internal error: can\'t find deserializer for ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    arg1 = ((api.java.lang.Class) arg1).getName();
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.java.lang.IllegalArgumentException) arg2).$init(arg1);
                    throw (Throwable) arg2;
                case 43:
                    iA0 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }
}
