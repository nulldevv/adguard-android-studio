package lowered.com.google.crypto.tink.shaded.protobuf;

/** MessageLiteToString.java (com.google.crypto.tink.shaded.protobuf.U) */
public final class MessageLiteToString {
    /** [C */
    public static char[] a;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        i0 = 80;
        o0 = new char[i0];
        api.com.google.crypto.tink.shaded.protobuf.MessageLiteToString.a = o0;
        i1 = 32;
        api.java.util.Arrays.fill$3(o0, i1);
        return;
    }

    /** a(ILjava/lang/StringBuilder;)V */
    public static void a(int arg1, Object arg2) throws Throwable {
        Object o0 = null, o2 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 <= 0) { block = 5; continue; }
                case 1:
                    o0 = api.com.google.crypto.tink.shaded.protobuf.MessageLiteToString.a;
                    i1 = java.lang.reflect.Array.getLength(o0);
                    if (arg1 <= i1) { block = 3; continue; }
                case 2:
                    i1 = java.lang.reflect.Array.getLength(o0);
                    block = 4; continue;
                case 3:
                    i1 = arg1;
                case 4:
                    i2 = 0;
                    o2 = null;
                    ((api.java.lang.StringBuilder) arg2).append$2(o0, i2, i1);
                    arg1 = arg1 - i1;
                    block = 0; continue;
                case 5:
                    return;
            }
        }
    }

    /** b(Ljava/lang/Object;)Z */
    public static int b(Object arg1) throws Throwable {
        Object o0 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA0 = 0;
        long l3 = 0L, l5 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.java.lang.Boolean ? 1 : 0);
                    i1 = 1;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.Boolean.class);
                    iA0 = ((api.java.lang.Boolean) arg1).booleanValue();
                    iA0 = iA0 ^ i1;
                    return iA0;
                case 2:
                    i0 = (arg1 instanceof api.java.lang.Integer ? 1 : 0);
                    i2 = 0;
                    o2 = null;
                    if (i0 == 0) { block = 7; continue; }
                case 3:
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.Integer.class);
                    iA0 = ((api.java.lang.Integer) arg1).intValue();
                    if (iA0 != 0) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    i1 = i2;
                case 6:
                    return i1;
                case 7:
                    i0 = (arg1 instanceof api.java.lang.Float ? 1 : 0);
                    if (i0 == 0) { block = 12; continue; }
                case 8:
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.Float.class);
                    iA0 = Float.floatToRawIntBits(((api.java.lang.Float) arg1).floatValue());
                    iA0 = api.java.lang.Float.floatToRawIntBits(Float.intBitsToFloat(iA0));
                    if (iA0 != 0) { block = 10; continue; }
                case 9:
                    block = 11; continue;
                case 10:
                    i1 = i2;
                case 11:
                    return i1;
                case 12:
                    i0 = (arg1 instanceof api.java.lang.Double ? 1 : 0);
                    if (i0 == 0) { block = 17; continue; }
                case 13:
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.Double.class);
                    l3 = Double.doubleToRawLongBits(((api.java.lang.Double) arg1).doubleValue());
                    l3 = api.java.lang.Double.doubleToRawLongBits(Double.longBitsToDouble(l3));
                    l5 = 0L;
                    iA0 = Long.compare(l3, l5);
                    if (iA0 != 0) { block = 15; continue; }
                case 14:
                    block = 16; continue;
                case 15:
                    i1 = i2;
                case 16:
                    return i1;
                case 17:
                    i0 = (arg1 instanceof api.java.lang.String ? 1 : 0);
                    if (i0 == 0) { block = 19; continue; }
                case 18:
                    o0 = "";
                    iA0 = ((api.java.lang.Object) arg1).$equals(o0);
                    return iA0;
                case 19:
                    i0 = (arg1 instanceof api.com.google.crypto.tink.shaded.protobuf.ByteString ? 1 : 0);
                    if (i0 == 0) { block = 21; continue; }
                case 20:
                    o0 = api.com.google.crypto.tink.shaded.protobuf.ByteString.i;
                    iA0 = ((api.java.lang.Object) arg1).$equals(o0);
                    return iA0;
                case 21:
                    i0 = (arg1 instanceof api.com.google.crypto.tink.shaded.protobuf.MessageLite ? 1 : 0);
                    if (i0 == 0) { block = 26; continue; }
                case 22:
                    o0 = arg1;
                    o0 = bridge.Runtime.cast(o0, api.com.google.crypto.tink.shaded.protobuf.MessageLite.class);
                    o0 = ((api.com.google.crypto.tink.shaded.protobuf.MessageLiteOrBuilder) o0).a();
                    if (arg1 != o0) { block = 24; continue; }
                case 23:
                    block = 25; continue;
                case 24:
                    i1 = i2;
                case 25:
                    return i1;
                case 26:
                    i0 = (arg1 instanceof api.java.lang.Enum ? 1 : 0);
                    if (i0 == 0) { block = 31; continue; }
                case 27:
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.Enum.class);
                    iA0 = ((api.java.lang.Enum) arg1).ordinal();
                    if (iA0 != 0) { block = 29; continue; }
                case 28:
                    block = 30; continue;
                case 29:
                    i1 = i2;
                case 30:
                    return i1;
                case 31:
                    return i2;
            }
        }
    }

    /** c(Ljava/lang/String;)Ljava/lang/String; */
    public static Object c(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.lang.String) arg1).isEmpty();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return arg1;
                case 2:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    i1 = 0;
                    o1 = null;
                    i1 = ((api.java.lang.String) arg1).charAt(i1);
                    i1 = api.java.lang.Character.toLowerCase(i1);
                    ((api.java.lang.StringBuilder) o0).append$3(i1);
                    i1 = 1;
                case 3:
                    i2 = ((api.java.lang.String) arg1).length();
                    if (i1 >= i2) { block = 7; continue; }
                case 4:
                    i2 = ((api.java.lang.String) arg1).charAt(i1);
                    i3 = api.java.lang.Character.isUpperCase(i2);
                    if (i3 == 0) { block = 6; continue; }
                case 5:
                    o3 = "_";
                    ((api.java.lang.StringBuilder) o0).append(o3);
                case 6:
                    i2 = api.java.lang.Character.toLowerCase(i2);
                    ((api.java.lang.StringBuilder) o0).append$3(i2);
                    i1 = i1 + 1;
                    block = 3; continue;
                case 7:
                    arg1 = ((api.java.lang.StringBuilder) o0).$toString();
                    return arg1;
            }
        }
    }

    /** d(Ljava/lang/StringBuilder;ILjava/lang/String;Ljava/lang/Object;)V */
    public static void d(Object arg1, int arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, oA1 = null;
        int i0 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg4 instanceof api.java.util.List ? 1 : 0);
                    if (i0 == 0) { block = 5; continue; }
                case 1:
                    arg4 = bridge.Runtime.cast(arg4, api.java.util.List.class);
                    arg4 = ((api.java.util.List) arg4).iterator();
                case 2:
                    i0 = ((api.java.util.Iterator) arg4).hasNext();
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    o0 = ((api.java.util.Iterator) arg4).next();
                    api.com.google.crypto.tink.shaded.protobuf.MessageLiteToString.d(arg1, arg2, arg3, o0);
                    block = 2; continue;
                case 4:
                    return;
                case 5:
                    i0 = (arg4 instanceof api.java.util.Map ? 1 : 0);
                    if (i0 == 0) { block = 10; continue; }
                case 6:
                    arg4 = bridge.Runtime.cast(arg4, api.java.util.Map.class);
                    arg4 = ((api.java.util.Map) arg4).entrySet();
                    arg4 = ((api.java.util.Set) arg4).iterator();
                case 7:
                    i0 = ((api.java.util.Iterator) arg4).hasNext();
                    if (i0 == 0) { block = 9; continue; }
                case 8:
                    o0 = ((api.java.util.Iterator) arg4).next();
                    o0 = bridge.Runtime.cast(o0, api.java.util.Map$Entry.class);
                    api.com.google.crypto.tink.shaded.protobuf.MessageLiteToString.d(arg1, arg2, arg3, o0);
                    block = 7; continue;
                case 9:
                    return;
                case 10:
                    i0 = 10;
                    ((api.java.lang.StringBuilder) arg1).append$3(i0);
                    api.com.google.crypto.tink.shaded.protobuf.MessageLiteToString.a(arg2, arg1);
                    arg3 = api.com.google.crypto.tink.shaded.protobuf.MessageLiteToString.c(arg3);
                    ((api.java.lang.StringBuilder) arg1).append(arg3);
                    iA2 = (arg4 instanceof api.java.lang.String ? 1 : 0);
                    i0 = 34;
                    o1 = ": \"";
                    if (iA2 == 0) { block = 12; continue; }
                case 11:
                    ((api.java.lang.StringBuilder) arg1).append(o1);
                    arg4 = bridge.Runtime.cast(arg4, api.java.lang.String.class);
                    oA1 = api.com.google.crypto.tink.shaded.protobuf.TextFormatEscaper.c(arg4);
                    ((api.java.lang.StringBuilder) arg1).append(oA1);
                    ((api.java.lang.StringBuilder) arg1).append$3(i0);
                    block = 19; continue;
                case 12:
                    iA2 = (arg4 instanceof api.com.google.crypto.tink.shaded.protobuf.ByteString ? 1 : 0);
                    if (iA2 == 0) { block = 14; continue; }
                case 13:
                    ((api.java.lang.StringBuilder) arg1).append(o1);
                    arg4 = bridge.Runtime.cast(arg4, api.com.google.crypto.tink.shaded.protobuf.ByteString.class);
                    oA1 = api.com.google.crypto.tink.shaded.protobuf.TextFormatEscaper.a(arg4);
                    ((api.java.lang.StringBuilder) arg1).append(oA1);
                    ((api.java.lang.StringBuilder) arg1).append$3(i0);
                    block = 19; continue;
                case 14:
                    iA2 = (arg4 instanceof api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite ? 1 : 0);
                    o0 = "}";
                    o1 = "\n";
                    o2 = " {";
                    if (iA2 == 0) { block = 16; continue; }
                case 15:
                    ((api.java.lang.StringBuilder) arg1).append(o2);
                    arg4 = bridge.Runtime.cast(arg4, api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.class);
                    iA2 = arg2 + 2;
                    api.com.google.crypto.tink.shaded.protobuf.MessageLiteToString.e(arg4, arg1, iA2);
                    ((api.java.lang.StringBuilder) arg1).append(o1);
                    api.com.google.crypto.tink.shaded.protobuf.MessageLiteToString.a(arg2, arg1);
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    block = 19; continue;
                case 16:
                    iA2 = (arg4 instanceof api.java.util.Map$Entry ? 1 : 0);
                    if (iA2 == 0) { block = 18; continue; }
                case 17:
                    ((api.java.lang.StringBuilder) arg1).append(o2);
                    arg4 = bridge.Runtime.cast(arg4, api.java.util.Map$Entry.class);
                    iA2 = arg2 + 2;
                    o2 = ((api.java.util.Map$Entry) arg4).getKey();
                    o3 = "key";
                    api.com.google.crypto.tink.shaded.protobuf.MessageLiteToString.d(arg1, iA2, o3, o2);
                    o2 = "value";
                    arg4 = ((api.java.util.Map$Entry) arg4).getValue();
                    api.com.google.crypto.tink.shaded.protobuf.MessageLiteToString.d(arg1, iA2, o2, arg4);
                    ((api.java.lang.StringBuilder) arg1).append(o1);
                    api.com.google.crypto.tink.shaded.protobuf.MessageLiteToString.a(arg2, arg1);
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    block = 19; continue;
                case 18:
                    oA1 = ": ";
                    ((api.java.lang.StringBuilder) arg1).append(oA1);
                    ((api.java.lang.StringBuilder) arg1).append$2(arg4);
                case 19:
                    return;
            }
        }
    }

    /** e(Lcom/google/crypto/tink/shaded/protobuf/S;Ljava/lang/StringBuilder;I)V */
    public static void e(Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null;
        int i2 = 0, i3 = 0, i4 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0, i14 = 0, i15 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = arg1;
                    o1 = arg2;
                    i2 = arg3;
                    o3 = api.java.util.HashSet.$allocate();
                    ((api.java.util.HashSet) o3).$init();
                    o4 = api.java.util.HashMap.$allocate();
                    ((api.java.util.HashMap) o4).$init();
                    o5 = api.java.util.TreeMap.$allocate();
                    ((api.java.util.TreeMap) o5).$init();
                    o6 = ((api.java.lang.Object) arg1).$getClass();
                    o6 = ((api.java.lang.Class) o6).getDeclaredMethods();
                    i7 = java.lang.reflect.Array.getLength(o6);
                    i8 = 0;
                    o8 = null;
                    i9 = i8;
                case 1:
                    o10 = "get";
                    o11 = "has";
                    o12 = "set";
                    i13 = 3;
                    if (i9 >= i7) { block = 17; continue; }
                case 2:
                    o14 = ((Object[]) o6)[i9];
                    i15 = ((api.java.lang.reflect.Method) o14).getModifiers();
                    i15 = api.java.lang.reflect.Modifier.isStatic(i15);
                    if (i15 == 0) { block = 4; continue; }
                case 3:
                    block = 16; continue;
                case 4:
                    o15 = ((api.java.lang.reflect.Method) o14).getName();
                    i15 = ((api.java.lang.String) o15).length();
                    if (i15 >= i13) { block = 6; continue; }
                case 5:
                    block = 16; continue;
                case 6:
                    o13 = ((api.java.lang.reflect.Method) o14).getName();
                    i12 = ((api.java.lang.String) o13).startsWith(o12);
                    if (i12 == 0) { block = 8; continue; }
                case 7:
                    o10 = ((api.java.lang.reflect.Method) o14).getName();
                    ((api.java.util.Set) o3).add(o10);
                    block = 16; continue;
                case 8:
                    i12 = ((api.java.lang.reflect.Method) o14).getModifiers();
                    i12 = api.java.lang.reflect.Modifier.isPublic(i12);
                    if (i12 != 0) { block = 10; continue; }
                case 9:
                    block = 16; continue;
                case 10:
                    o12 = ((api.java.lang.reflect.Method) o14).getParameterTypes();
                    i12 = java.lang.reflect.Array.getLength(o12);
                    if (i12 == 0) { block = 12; continue; }
                case 11:
                    block = 16; continue;
                case 12:
                    o12 = ((api.java.lang.reflect.Method) o14).getName();
                    i11 = ((api.java.lang.String) o12).startsWith(o11);
                    if (i11 == 0) { block = 14; continue; }
                case 13:
                    o10 = ((api.java.lang.reflect.Method) o14).getName();
                    ((api.java.util.Map) o4).put(o10, o14);
                    block = 16; continue;
                case 14:
                    o11 = ((api.java.lang.reflect.Method) o14).getName();
                    i10 = ((api.java.lang.String) o11).startsWith(o10);
                    if (i10 == 0) { block = 16; continue; }
                case 15:
                    o10 = ((api.java.lang.reflect.Method) o14).getName();
                    ((api.java.util.Map) o5).put(o10, o14);
                case 16:
                    i9 = i9 + 1;
                    block = 1; continue;
                case 17:
                    o6 = ((api.java.util.Map) o5).entrySet();
                    o6 = ((api.java.util.Set) o6).iterator();
                case 18:
                    i7 = ((api.java.util.Iterator) o6).hasNext();
                    if (i7 == 0) { block = 44; continue; }
                case 19:
                    o7 = ((api.java.util.Iterator) o6).next();
                    o7 = bridge.Runtime.cast(o7, api.java.util.Map$Entry.class);
                    o9 = ((api.java.util.Map$Entry) o7).getKey();
                    o9 = bridge.Runtime.cast(o9, api.java.lang.String.class);
                    o9 = ((api.java.lang.String) o9).substring(i13);
                    o14 = "List";
                    i15 = ((api.java.lang.String) o9).endsWith(o14);
                    if (i15 == 0) { block = 25; continue; }
                case 20:
                    o15 = "OrBuilderList";
                    i15 = ((api.java.lang.String) o9).endsWith(o15);
                    if (i15 != 0) { block = 25; continue; }
                case 21:
                    i14 = ((api.java.lang.String) o9).$equals(o14);
                    if (i14 != 0) { block = 25; continue; }
                case 22:
                    o14 = ((api.java.util.Map$Entry) o7).getValue();
                    o14 = bridge.Runtime.cast(o14, api.java.lang.reflect.Method.class);
                    if (o14 == null) { block = 25; continue; }
                case 23:
                    o15 = ((api.java.lang.reflect.Method) o14).getReturnType();
                    o13 = api.java.util.List.class;
                    i13 = ((api.java.lang.Object) o15).$equals(o13);
                    if (i13 == 0) { block = 25; continue; }
                case 24:
                    i7 = ((api.java.lang.String) o9).length();
                    i7 = i7 + -4;
                    o7 = ((api.java.lang.String) o9).substring(i8, i7);
                    o9 = new api.java.lang.Object[i8];
                    o9 = api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.C(o14, o0, o9);
                    api.com.google.crypto.tink.shaded.protobuf.MessageLiteToString.d(o1, i2, o7, o9);
                    i13 = 3;
                    block = 18; continue;
                case 25:
                    o13 = "Map";
                    i14 = ((api.java.lang.String) o9).endsWith(o13);
                    if (i14 == 0) { block = 33; continue; }
                case 26:
                    i13 = ((api.java.lang.String) o9).$equals(o13);
                    if (i13 != 0) { block = 33; continue; }
                case 27:
                    o13 = ((api.java.util.Map$Entry) o7).getValue();
                    o13 = bridge.Runtime.cast(o13, api.java.lang.reflect.Method.class);
                    if (o13 == null) { block = 33; continue; }
                case 28:
                    o14 = ((api.java.lang.reflect.Method) o13).getReturnType();
                    o15 = api.java.util.Map.class;
                    i14 = ((api.java.lang.Object) o14).$equals(o15);
                    if (i14 == 0) { block = 33; continue; }
                case 29:
                    o14 = api.java.lang.Deprecated.class;
                    i14 = ((api.java.lang.reflect.AccessibleObject) o13).isAnnotationPresent(o14);
                    if (i14 != 0) { block = 33; continue; }
                case 30:
                    i14 = ((api.java.lang.reflect.Method) o13).getModifiers();
                    i14 = api.java.lang.reflect.Modifier.isPublic(i14);
                    if (i14 == 0) { block = 33; continue; }
                case 31:
                    i7 = ((api.java.lang.String) o9).length();
                    i14 = 3;
                    i7 = i7 - i14;
                    o7 = ((api.java.lang.String) o9).substring(i8, i7);
                    o9 = new api.java.lang.Object[i8];
                    o9 = api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.C(o13, o0, o9);
                    api.com.google.crypto.tink.shaded.protobuf.MessageLiteToString.d(o1, i2, o7, o9);
                case 32:
                    i13 = i14;
                    block = 18; continue;
                case 33:
                    i14 = 3;
                    o13 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o13).$init();
                    ((api.java.lang.StringBuilder) o13).append(o12);
                    ((api.java.lang.StringBuilder) o13).append(o9);
                    o13 = ((api.java.lang.StringBuilder) o13).$toString();
                    i13 = ((api.java.util.Set) o3).contains(o13);
                    if (i13 != 0) { block = 35; continue; }
                case 34:
                    block = 32; continue;
                case 35:
                    o13 = "Bytes";
                    i13 = ((api.java.lang.String) o9).endsWith(o13);
                    if (i13 == 0) { block = 38; continue; }
                case 36:
                    o13 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o13).$init();
                    ((api.java.lang.StringBuilder) o13).append(o10);
                    i15 = ((api.java.lang.String) o9).length();
                    i15 = i15 + -5;
                    o15 = ((api.java.lang.String) o9).substring(i8, i15);
                    ((api.java.lang.StringBuilder) o13).append(o15);
                    o13 = ((api.java.lang.StringBuilder) o13).$toString();
                    i13 = ((api.java.util.Map) o5).containsKey(o13);
                    if (i13 == 0) { block = 38; continue; }
                case 37:
                    block = 34; continue;
                case 38:
                    o7 = ((api.java.util.Map$Entry) o7).getValue();
                    o7 = bridge.Runtime.cast(o7, api.java.lang.reflect.Method.class);
                    o13 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o13).$init();
                    ((api.java.lang.StringBuilder) o13).append(o11);
                    ((api.java.lang.StringBuilder) o13).append(o9);
                    o13 = ((api.java.lang.StringBuilder) o13).$toString();
                    o13 = ((api.java.util.Map) o4).get(o13);
                    o13 = bridge.Runtime.cast(o13, api.java.lang.reflect.Method.class);
                    if (o7 == null) { block = 32; continue; }
                case 39:
                    o15 = new api.java.lang.Object[i8];
                    o7 = api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.C(o7, o0, o15);
                    if (o13 != null) { block = 42; continue; }
                case 40:
                    i13 = api.com.google.crypto.tink.shaded.protobuf.MessageLiteToString.b(o7);
                    if (i13 != 0) { block = 32; continue; }
                case 41:
                    block = 43; continue;
                case 42:
                    o15 = new api.java.lang.Object[i8];
                    o13 = api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.C(o13, o0, o15);
                    o13 = bridge.Runtime.cast(o13, api.java.lang.Boolean.class);
                    i13 = ((api.java.lang.Boolean) o13).booleanValue();
                    if (i13 == 0) { block = 32; continue; }
                case 43:
                    api.com.google.crypto.tink.shaded.protobuf.MessageLiteToString.d(o1, i2, o9, o7);
                    block = 32; continue;
                case 44:
                    i3 = (o0 instanceof api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite$c ? 1 : 0);
                    if (i3 == 0) { block = 48; continue; }
                case 45:
                    o3 = o0;
                    o3 = bridge.Runtime.cast(o3, api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite$c.class);
                    o3 = ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite$c) o3).extensions;
                    o3 = ((api.com.google.crypto.tink.shaded.protobuf.FieldSet) o3).s();
                case 46:
                    i4 = ((api.java.util.Iterator) o3).hasNext();
                    if (i4 == 0) { block = 48; continue; }
                case 47:
                    o4 = ((api.java.util.Iterator) o3).next();
                    o4 = bridge.Runtime.cast(o4, api.java.util.Map$Entry.class);
                    o5 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o5).$init();
                    o6 = "[";
                    ((api.java.lang.StringBuilder) o5).append(o6);
                    o6 = ((api.java.util.Map$Entry) o4).getKey();
                    o6 = bridge.Runtime.cast(o6, api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite$d.class);
                    i6 = ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite$d) o6).getNumber();
                    ((api.java.lang.StringBuilder) o5).append(i6);
                    o6 = "]";
                    ((api.java.lang.StringBuilder) o5).append(o6);
                    o5 = ((api.java.lang.StringBuilder) o5).$toString();
                    o4 = ((api.java.util.Map$Entry) o4).getValue();
                    api.com.google.crypto.tink.shaded.protobuf.MessageLiteToString.d(o1, i2, o5, o4);
                    block = 46; continue;
                case 48:
                    o0 = bridge.Runtime.cast(o0, api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.class);
                    o0 = ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite) o0).unknownFields;
                    if (o0 == null) { block = 50; continue; }
                case 49:
                    ((api.com.google.crypto.tink.shaded.protobuf.UnknownFieldSetLite) o0).m(o1, i2);
                case 50:
                    return;
            }
        }
    }

    /** f(Lcom/google/crypto/tink/shaded/protobuf/S;Ljava/lang/String;)Ljava/lang/String; */
    public static Object f(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int iA1 = 0;
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        o1 = "# ";
        ((api.java.lang.StringBuilder) o0).append(o1);
        ((api.java.lang.StringBuilder) o0).append(arg2);
        iA1 = 0;
        arg2 = null;
        api.com.google.crypto.tink.shaded.protobuf.MessageLiteToString.e(arg1, o0, iA1);
        arg1 = ((api.java.lang.StringBuilder) o0).$toString();
        return arg1;
    }
}
