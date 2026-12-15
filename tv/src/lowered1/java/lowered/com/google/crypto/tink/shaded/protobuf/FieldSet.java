package lowered.com.google.crypto.tink.shaded.protobuf;

/** FieldSet.java (com.google.crypto.tink.shaded.protobuf.u) */
public final class FieldSet {
    /** Lcom/google/crypto/tink/shaded/protobuf/u; */
    public static Object d;
    /** Lcom/google/crypto/tink/shaded/protobuf/k0; */
    public Object a;
    public boolean b;
    public boolean c;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        int i1 = 0;
        o0 = api.com.google.crypto.tink.shaded.protobuf.FieldSet.$allocate();
        i1 = 1;
        ((api.com.google.crypto.tink.shaded.protobuf.FieldSet) o0).$init(i1);
        api.com.google.crypto.tink.shaded.protobuf.FieldSet.d = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        ((api.java.lang.Object) self).$init();
        i0 = 16;
        o0 = api.com.google.crypto.tink.shaded.protobuf.SmallSortedMap.q(i0);
        ((api.com.google.crypto.tink.shaded.protobuf.FieldSet) self).a = o0;
        return;
    }

    /** <init>(Lcom/google/crypto/tink/shaded/protobuf/k0;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.com.google.crypto.tink.shaded.protobuf.FieldSet) self).a = arg1;
        ((api.com.google.crypto.tink.shaded.protobuf.FieldSet) self).t();
        return;
    }

    /** <init>(Z)V */
    public static void initialize$3(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        arg1 = 0;
        oA1 = null;
        oA1 = api.com.google.crypto.tink.shaded.protobuf.SmallSortedMap.q(arg1);
        ((api.com.google.crypto.tink.shaded.protobuf.FieldSet) self).$init(oA1);
        ((api.com.google.crypto.tink.shaded.protobuf.FieldSet) self).t();
        return;
    }

    /** c(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object c(Object arg1) throws Throwable {
        Object o0 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof byte[] ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, byte[].class);
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    o0 = new byte[i0];
                    i1 = java.lang.reflect.Array.getLength(arg1);
                    i2 = 0;
                    o2 = null;
                    api.java.lang.System.arraycopy(arg1, i2, o0, i2, i1);
                    return o0;
                case 2:
                    return arg1;
            }
        }
    }

    /** d(Lcom/google/crypto/tink/shaded/protobuf/u0$b;ILjava/lang/Object;)I */
    public static int d(Object arg1, int arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg2 = api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream.T(arg2);
                    o0 = api.com.google.crypto.tink.shaded.protobuf.WireFormat$b.GROUP;
                    if (arg1 != o0) { block = 2; continue; }
                case 1:
                    arg2 = arg2 * 2;
                case 2:
                    iA0 = api.com.google.crypto.tink.shaded.protobuf.FieldSet.e(arg1, arg3);
                    arg2 = arg2 + iA0;
                    return arg2;
            }
        }
    }

    /** e(Lcom/google/crypto/tink/shaded/protobuf/u0$b;Ljava/lang/Object;)I */
    public static int e(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int iA0 = 0;
        long lA0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.google.crypto.tink.shaded.protobuf.FieldSet$a.b;
                    iA0 = ((api.java.lang.Enum) arg1).ordinal();
                    iA0 = ((int[]) o0)[iA0];
                    switch (iA0) {
                        case 1: block = 27; continue;
                        case 2: block = 26; continue;
                        case 3: block = 25; continue;
                        case 4: block = 24; continue;
                        case 5: block = 23; continue;
                        case 6: block = 22; continue;
                        case 7: block = 21; continue;
                        case 8: block = 20; continue;
                        case 9: block = 19; continue;
                        case 10: block = 16; continue;
                        case 11: block = 13; continue;
                        case 12: block = 10; continue;
                        case 13: block = 9; continue;
                        case 14: block = 8; continue;
                        case 15: block = 7; continue;
                        case 16: block = 6; continue;
                        case 17: block = 5; continue;
                        case 18: block = 2; continue;
                    }
                case 1:
                    arg1 = api.java.lang.RuntimeException.$allocate();
                    arg2 = "There is no way to get here, but the compiler thinks otherwise.";
                    ((api.java.lang.RuntimeException) arg1).$init(arg2);
                    throw (Throwable) arg1;
                case 2:
                    iA0 = (arg2 instanceof api.com.google.crypto.tink.shaded.protobuf.Internal$c ? 1 : 0);
                    if (iA0 == 0) { block = 4; continue; }
                case 3:
                    arg2 = bridge.Runtime.cast(arg2, api.com.google.crypto.tink.shaded.protobuf.Internal$c.class);
                    iA0 = ((api.com.google.crypto.tink.shaded.protobuf.Internal$c) arg2).getNumber();
                    iA0 = api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream.l(iA0);
                    return iA0;
                case 4:
                    arg2 = bridge.Runtime.cast(arg2, api.java.lang.Integer.class);
                    iA0 = ((api.java.lang.Integer) arg2).intValue();
                    iA0 = api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream.l(iA0);
                    return iA0;
                case 5:
                    arg2 = bridge.Runtime.cast(arg2, api.java.lang.Long.class);
                    lA0 = ((api.java.lang.Long) arg2).longValue();
                    iA0 = api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream.Q(lA0);
                    return iA0;
                case 6:
                    arg2 = bridge.Runtime.cast(arg2, api.java.lang.Integer.class);
                    iA0 = ((api.java.lang.Integer) arg2).intValue();
                    iA0 = api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream.O(iA0);
                    return iA0;
                case 7:
                    arg2 = bridge.Runtime.cast(arg2, api.java.lang.Long.class);
                    lA0 = ((api.java.lang.Long) arg2).longValue();
                    iA0 = api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream.M(lA0);
                    return iA0;
                case 8:
                    arg2 = bridge.Runtime.cast(arg2, api.java.lang.Integer.class);
                    iA0 = ((api.java.lang.Integer) arg2).intValue();
                    iA0 = api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream.K(iA0);
                    return iA0;
                case 9:
                    arg2 = bridge.Runtime.cast(arg2, api.java.lang.Integer.class);
                    iA0 = ((api.java.lang.Integer) arg2).intValue();
                    iA0 = api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream.V(iA0);
                    return iA0;
                case 10:
                    iA0 = (arg2 instanceof api.com.google.crypto.tink.shaded.protobuf.ByteString ? 1 : 0);
                    if (iA0 == 0) { block = 12; continue; }
                case 11:
                    arg2 = bridge.Runtime.cast(arg2, api.com.google.crypto.tink.shaded.protobuf.ByteString.class);
                    iA0 = api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream.h(arg2);
                    return iA0;
                case 12:
                    arg2 = bridge.Runtime.cast(arg2, byte[].class);
                    iA0 = api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream.f(arg2);
                    return iA0;
                case 13:
                    iA0 = (arg2 instanceof api.com.google.crypto.tink.shaded.protobuf.ByteString ? 1 : 0);
                    if (iA0 == 0) { block = 15; continue; }
                case 14:
                    arg2 = bridge.Runtime.cast(arg2, api.com.google.crypto.tink.shaded.protobuf.ByteString.class);
                    iA0 = api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream.h(arg2);
                    return iA0;
                case 15:
                    arg2 = bridge.Runtime.cast(arg2, api.java.lang.String.class);
                    iA0 = api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream.S(arg2);
                    return iA0;
                case 16:
                    iA0 = (arg2 instanceof api.com.google.crypto.tink.shaded.protobuf.LazyField ? 1 : 0);
                    if (iA0 == 0) { block = 18; continue; }
                case 17:
                    arg2 = bridge.Runtime.cast(arg2, api.com.google.crypto.tink.shaded.protobuf.LazyField.class);
                    iA0 = api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream.B(arg2);
                    return iA0;
                case 18:
                    arg2 = bridge.Runtime.cast(arg2, api.com.google.crypto.tink.shaded.protobuf.MessageLite.class);
                    iA0 = api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream.G(arg2);
                    return iA0;
                case 19:
                    arg2 = bridge.Runtime.cast(arg2, api.com.google.crypto.tink.shaded.protobuf.MessageLite.class);
                    iA0 = api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream.t(arg2);
                    return iA0;
                case 20:
                    arg2 = bridge.Runtime.cast(arg2, api.java.lang.Boolean.class);
                    iA0 = ((api.java.lang.Boolean) arg2).booleanValue();
                    iA0 = api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream.e(iA0);
                    return iA0;
                case 21:
                    arg2 = bridge.Runtime.cast(arg2, api.java.lang.Integer.class);
                    iA0 = ((api.java.lang.Integer) arg2).intValue();
                    iA0 = api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream.n(iA0);
                    return iA0;
                case 22:
                    arg2 = bridge.Runtime.cast(arg2, api.java.lang.Long.class);
                    lA0 = ((api.java.lang.Long) arg2).longValue();
                    iA0 = api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream.p(lA0);
                    return iA0;
                case 23:
                    arg2 = bridge.Runtime.cast(arg2, api.java.lang.Integer.class);
                    iA0 = ((api.java.lang.Integer) arg2).intValue();
                    iA0 = api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream.w(iA0);
                    return iA0;
                case 24:
                    arg2 = bridge.Runtime.cast(arg2, api.java.lang.Long.class);
                    lA0 = ((api.java.lang.Long) arg2).longValue();
                    iA0 = api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream.X(lA0);
                    return iA0;
                case 25:
                    arg2 = bridge.Runtime.cast(arg2, api.java.lang.Long.class);
                    lA0 = ((api.java.lang.Long) arg2).longValue();
                    iA0 = api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream.y(lA0);
                    return iA0;
                case 26:
                    arg2 = bridge.Runtime.cast(arg2, api.java.lang.Float.class);
                    iA0 = Float.floatToRawIntBits(((api.java.lang.Float) arg2).floatValue());
                    iA0 = api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream.r(Float.intBitsToFloat(iA0));
                    return iA0;
                case 27:
                    arg2 = bridge.Runtime.cast(arg2, api.java.lang.Double.class);
                    lA0 = Double.doubleToRawLongBits(((api.java.lang.Double) arg2).doubleValue());
                    iA0 = api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream.j(Double.longBitsToDouble(lA0));
                    return iA0;
            }
        }
    }

    /** f(Lcom/google/crypto/tink/shaded/protobuf/u$b;Ljava/lang/Object;)I */
    public static int f(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o2 = null;
        int i1 = 0, i2 = 0, iA0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.crypto.tink.shaded.protobuf.FieldSet$b) arg1).a();
                    i1 = ((api.com.google.crypto.tink.shaded.protobuf.FieldSet$b) arg1).getNumber();
                    i2 = ((api.com.google.crypto.tink.shaded.protobuf.FieldSet$b) arg1).isRepeated();
                    if (i2 == 0) { block = 10; continue; }
                case 1:
                    iA0 = ((api.com.google.crypto.tink.shaded.protobuf.FieldSet$b) arg1).isPacked();
                    i2 = 0;
                    o2 = null;
                    if (iA0 == 0) { block = 6; continue; }
                case 2:
                    arg2 = bridge.Runtime.cast(arg2, api.java.util.List.class);
                    arg1 = ((api.java.util.List) arg2).iterator();
                case 3:
                    iA1 = ((api.java.util.Iterator) arg1).hasNext();
                    if (iA1 == 0) { block = 5; continue; }
                case 4:
                    arg2 = ((api.java.util.Iterator) arg1).next();
                    iA1 = api.com.google.crypto.tink.shaded.protobuf.FieldSet.e(o0, arg2);
                    i2 = i2 + iA1;
                    block = 3; continue;
                case 5:
                    iA0 = api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream.T(i1);
                    iA0 = iA0 + i2;
                    iA1 = api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream.V(i2);
                    iA0 = iA0 + iA1;
                    return iA0;
                case 6:
                    arg2 = bridge.Runtime.cast(arg2, api.java.util.List.class);
                    arg1 = ((api.java.util.List) arg2).iterator();
                case 7:
                    iA1 = ((api.java.util.Iterator) arg1).hasNext();
                    if (iA1 == 0) { block = 9; continue; }
                case 8:
                    arg2 = ((api.java.util.Iterator) arg1).next();
                    iA1 = api.com.google.crypto.tink.shaded.protobuf.FieldSet.d(o0, i1, arg2);
                    i2 = i2 + iA1;
                    block = 7; continue;
                case 9:
                    return i2;
                case 10:
                    iA0 = api.com.google.crypto.tink.shaded.protobuf.FieldSet.d(o0, i1, arg2);
                    return iA0;
            }
        }
    }

    /** h()Lcom/google/crypto/tink/shaded/protobuf/u; */
    public static Object h() throws Throwable {
        Object o0 = null;
        o0 = api.com.google.crypto.tink.shaded.protobuf.FieldSet.d;
        return o0;
    }

    /** p(Ljava/util/Map$Entry;)Z */
    public static int p(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.java.util.Map$Entry) arg1).getKey();
                    o0 = bridge.Runtime.cast(o0, api.com.google.crypto.tink.shaded.protobuf.FieldSet$b.class);
                    o1 = ((api.com.google.crypto.tink.shaded.protobuf.FieldSet$b) o0).b();
                    o2 = api.com.google.crypto.tink.shaded.protobuf.WireFormat$c.MESSAGE;
                    if (o1 != o2) { block = 7; continue; }
                case 1:
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.FieldSet$b) o0).isRepeated();
                    if (i0 == 0) { block = 6; continue; }
                case 2:
                    arg1 = ((api.java.util.Map$Entry) arg1).getValue();
                    arg1 = bridge.Runtime.cast(arg1, api.java.util.List.class);
                    arg1 = ((api.java.util.List) arg1).iterator();
                case 3:
                    i0 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i0 == 0) { block = 7; continue; }
                case 4:
                    o0 = ((api.java.util.Iterator) arg1).next();
                    i0 = api.com.google.crypto.tink.shaded.protobuf.FieldSet.q(o0);
                    if (i0 != 0) { block = 3; continue; }
                case 5:
                    iA0 = 0;
                    arg1 = null;
                    return iA0;
                case 6:
                    arg1 = ((api.java.util.Map$Entry) arg1).getValue();
                    iA0 = api.com.google.crypto.tink.shaded.protobuf.FieldSet.q(arg1);
                    return iA0;
                case 7:
                    iA0 = 1;
                    return iA0;
            }
        }
    }

    /** q(Ljava/lang/Object;)Z */
    public static int q(Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.com.google.crypto.tink.shaded.protobuf.MessageLiteOrBuilder ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.com.google.crypto.tink.shaded.protobuf.MessageLiteOrBuilder.class);
                    iA0 = ((api.com.google.crypto.tink.shaded.protobuf.MessageLiteOrBuilder) arg1).isInitialized();
                    return iA0;
                case 2:
                    iA0 = (arg1 instanceof api.com.google.crypto.tink.shaded.protobuf.LazyField ? 1 : 0);
                    if (iA0 == 0) { block = 4; continue; }
                case 3:
                    iA0 = 1;
                    return iA0;
                case 4:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    o0 = "Wrong object type used with protocol message reflection.";
                    ((api.java.lang.IllegalArgumentException) arg1).$init(o0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** r(Lcom/google/crypto/tink/shaded/protobuf/u0$b;Ljava/lang/Object;)Z */
    public static int r(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    api.com.google.crypto.tink.shaded.protobuf.Internal.a(arg2);
                    o0 = api.com.google.crypto.tink.shaded.protobuf.FieldSet$a.a;
                    arg1 = ((api.com.google.crypto.tink.shaded.protobuf.WireFormat$b) arg1).getJavaType();
                    iA0 = ((api.java.lang.Enum) arg1).ordinal();
                    iA0 = ((int[]) o0)[iA0];
                    i0 = 1;
                    i1 = 0;
                    o1 = null;
                    switch (iA0) {
                        case 1: block = 22; continue;
                        case 2: block = 21; continue;
                        case 3: block = 20; continue;
                        case 4: block = 19; continue;
                        case 5: block = 18; continue;
                        case 6: block = 17; continue;
                        case 7: block = 12; continue;
                        case 8: block = 7; continue;
                        case 9: block = 2; continue;
                    }
                case 1:
                    return i1;
                case 2:
                    iA0 = (arg2 instanceof api.com.google.crypto.tink.shaded.protobuf.MessageLite ? 1 : 0);
                    if (iA0 != 0) { block = 6; continue; }
                case 3:
                    iA0 = (arg2 instanceof api.com.google.crypto.tink.shaded.protobuf.LazyField ? 1 : 0);
                    if (iA0 == 0) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    i0 = i1;
                case 6:
                    return i0;
                case 7:
                    iA0 = (arg2 instanceof api.java.lang.Integer ? 1 : 0);
                    if (iA0 != 0) { block = 11; continue; }
                case 8:
                    iA0 = (arg2 instanceof api.com.google.crypto.tink.shaded.protobuf.Internal$c ? 1 : 0);
                    if (iA0 == 0) { block = 10; continue; }
                case 9:
                    block = 11; continue;
                case 10:
                    i0 = i1;
                case 11:
                    return i0;
                case 12:
                    iA0 = (arg2 instanceof api.com.google.crypto.tink.shaded.protobuf.ByteString ? 1 : 0);
                    if (iA0 != 0) { block = 16; continue; }
                case 13:
                    iA0 = (arg2 instanceof byte[] ? 1 : 0);
                    if (iA0 == 0) { block = 15; continue; }
                case 14:
                    block = 16; continue;
                case 15:
                    i0 = i1;
                case 16:
                    return i0;
                case 17:
                    iA0 = (arg2 instanceof api.java.lang.String ? 1 : 0);
                    return iA0;
                case 18:
                    iA0 = (arg2 instanceof api.java.lang.Boolean ? 1 : 0);
                    return iA0;
                case 19:
                    iA0 = (arg2 instanceof api.java.lang.Double ? 1 : 0);
                    return iA0;
                case 20:
                    iA0 = (arg2 instanceof api.java.lang.Float ? 1 : 0);
                    return iA0;
                case 21:
                    iA0 = (arg2 instanceof api.java.lang.Long ? 1 : 0);
                    return iA0;
                case 22:
                    iA0 = (arg2 instanceof api.java.lang.Integer ? 1 : 0);
                    return iA0;
            }
        }
    }

    /** w()Lcom/google/crypto/tink/shaded/protobuf/u; */
    public static Object w() throws Throwable {
        Object o0 = null;
        o0 = api.com.google.crypto.tink.shaded.protobuf.FieldSet.$allocate();
        ((api.com.google.crypto.tink.shaded.protobuf.FieldSet) o0).$init();
        return o0;
    }

    /** a(Lcom/google/crypto/tink/shaded/protobuf/u$b;Ljava/lang/Object;)V */
    public static void a(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.FieldSet$b) arg1).isRepeated();
                    if (i0 == 0) { block = 5; continue; }
                case 1:
                    ((api.com.google.crypto.tink.shaded.protobuf.FieldSet) self).y(arg1, arg2);
                    o0 = ((api.com.google.crypto.tink.shaded.protobuf.FieldSet) self).i(arg1);
                    if (o0 != null) { block = 3; continue; }
                case 2:
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    o1 = ((api.com.google.crypto.tink.shaded.protobuf.FieldSet) self).a;
                    ((api.com.google.crypto.tink.shaded.protobuf.SmallSortedMap) o1).r(arg1, o0);
                    block = 4; continue;
                case 3:
                    o0 = bridge.Runtime.cast(o0, api.java.util.List.class);
                case 4:
                    ((api.java.util.List) o0).add(arg2);
                    return;
                case 5:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    arg2 = "addRepeatedField() can only be called on repeated fields.";
                    ((api.java.lang.IllegalArgumentException) arg1).$init(arg2);
                    throw (Throwable) arg1;
            }
        }
    }

    /** b()Lcom/google/crypto/tink/shaded/protobuf/u; */
    public static Object b(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.google.crypto.tink.shaded.protobuf.FieldSet.w();
                    i1 = 0;
                    o1 = null;
                case 1:
                    o2 = ((api.com.google.crypto.tink.shaded.protobuf.FieldSet) self).a;
                    i2 = ((api.com.google.crypto.tink.shaded.protobuf.SmallSortedMap) o2).k();
                    if (i1 >= i2) { block = 3; continue; }
                case 2:
                    o2 = ((api.com.google.crypto.tink.shaded.protobuf.FieldSet) self).a;
                    o2 = ((api.com.google.crypto.tink.shaded.protobuf.SmallSortedMap) o2).j(i1);
                    o3 = ((api.java.util.Map$Entry) o2).getKey();
                    o3 = bridge.Runtime.cast(o3, api.com.google.crypto.tink.shaded.protobuf.FieldSet$b.class);
                    o2 = ((api.java.util.Map$Entry) o2).getValue();
                    ((api.com.google.crypto.tink.shaded.protobuf.FieldSet) o0).x(o3, o2);
                    i1 = i1 + 1;
                    block = 1; continue;
                case 3:
                    o1 = ((api.com.google.crypto.tink.shaded.protobuf.FieldSet) self).a;
                    o1 = ((api.com.google.crypto.tink.shaded.protobuf.SmallSortedMap) o1).m();
                    o1 = ((api.java.lang.Iterable) o1).iterator();
                case 4:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 6; continue; }
                case 5:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o2 = bridge.Runtime.cast(o2, api.java.util.Map$Entry.class);
                    o3 = ((api.java.util.Map$Entry) o2).getKey();
                    o3 = bridge.Runtime.cast(o3, api.com.google.crypto.tink.shaded.protobuf.FieldSet$b.class);
                    o2 = ((api.java.util.Map$Entry) o2).getValue();
                    ((api.com.google.crypto.tink.shaded.protobuf.FieldSet) o0).x(o3, o2);
                    block = 4; continue;
                case 6:
                    i1 = ((api.com.google.crypto.tink.shaded.protobuf.FieldSet) self).c;
                    ((api.com.google.crypto.tink.shaded.protobuf.FieldSet) o0).c = i1;
                    return o0;
            }
        }
    }

    /** clone()Ljava/lang/Object; */
    public static Object $clone(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.crypto.tink.shaded.protobuf.FieldSet) self).b();
        return o0;
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (self != arg1) { block = 2; continue; }
                case 1:
                    iA1 = 1;
                    return iA1;
                case 2:
                    i0 = (arg1 instanceof api.com.google.crypto.tink.shaded.protobuf.FieldSet ? 1 : 0);
                    if (i0 != 0) { block = 4; continue; }
                case 3:
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
                case 4:
                    arg1 = bridge.Runtime.cast(arg1, api.com.google.crypto.tink.shaded.protobuf.FieldSet.class);
                    o0 = ((api.com.google.crypto.tink.shaded.protobuf.FieldSet) self).a;
                    arg1 = ((api.com.google.crypto.tink.shaded.protobuf.FieldSet) arg1).a;
                    iA1 = ((api.com.google.crypto.tink.shaded.protobuf.SmallSortedMap) o0).$equals(arg1);
                    return iA1;
            }
        }
    }

    /** g()Ljava/util/Iterator; */
    public static Object g(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.FieldSet) self).c;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = api.com.google.crypto.tink.shaded.protobuf.LazyField$c.$allocate();
                    o1 = ((api.com.google.crypto.tink.shaded.protobuf.FieldSet) self).a;
                    o1 = ((api.com.google.crypto.tink.shaded.protobuf.SmallSortedMap) o1).h();
                    o1 = ((api.java.util.Set) o1).iterator();
                    ((api.com.google.crypto.tink.shaded.protobuf.LazyField$c) o0).$init(o1);
                    return o0;
                case 2:
                    o0 = ((api.com.google.crypto.tink.shaded.protobuf.FieldSet) self).a;
                    o0 = ((api.com.google.crypto.tink.shaded.protobuf.SmallSortedMap) o0).h();
                    o0 = ((api.java.util.Set) o0).iterator();
                    return o0;
            }
        }
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.com.google.crypto.tink.shaded.protobuf.FieldSet) self).a;
        i0 = ((api.com.google.crypto.tink.shaded.protobuf.SmallSortedMap) o0).$hashCode();
        return i0;
    }

    /** i(Lcom/google/crypto/tink/shaded/protobuf/u$b;)Ljava/lang/Object; */
    public static Object i(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.crypto.tink.shaded.protobuf.FieldSet) self).a;
                    arg1 = ((api.com.google.crypto.tink.shaded.protobuf.SmallSortedMap) o0).get(arg1);
                    i0 = (arg1 instanceof api.com.google.crypto.tink.shaded.protobuf.LazyField ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.com.google.crypto.tink.shaded.protobuf.LazyField.class);
                    arg1 = ((api.com.google.crypto.tink.shaded.protobuf.LazyField) arg1).f();
                case 2:
                    return arg1;
            }
        }
    }

    /** j()I */
    public static int j(Object self) throws Throwable {
        Object o0 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    i1 = i0;
                case 1:
                    o2 = ((api.com.google.crypto.tink.shaded.protobuf.FieldSet) self).a;
                    i2 = ((api.com.google.crypto.tink.shaded.protobuf.SmallSortedMap) o2).k();
                    if (i0 >= i2) { block = 3; continue; }
                case 2:
                    o2 = ((api.com.google.crypto.tink.shaded.protobuf.FieldSet) self).a;
                    o2 = ((api.com.google.crypto.tink.shaded.protobuf.SmallSortedMap) o2).j(i0);
                    i2 = ((api.com.google.crypto.tink.shaded.protobuf.FieldSet) self).k(o2);
                    i1 = i1 + i2;
                    i0 = i0 + 1;
                    block = 1; continue;
                case 3:
                    o0 = ((api.com.google.crypto.tink.shaded.protobuf.FieldSet) self).a;
                    o0 = ((api.com.google.crypto.tink.shaded.protobuf.SmallSortedMap) o0).m();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 4:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 6; continue; }
                case 5:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o2 = bridge.Runtime.cast(o2, api.java.util.Map$Entry.class);
                    i2 = ((api.com.google.crypto.tink.shaded.protobuf.FieldSet) self).k(o2);
                    i1 = i1 + i2;
                    block = 4; continue;
                case 6:
                    return i1;
            }
        }
    }

    /** k(Ljava/util/Map$Entry;)I */
    public static int k(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.java.util.Map$Entry) arg1).getKey();
                    o0 = bridge.Runtime.cast(o0, api.com.google.crypto.tink.shaded.protobuf.FieldSet$b.class);
                    o1 = ((api.java.util.Map$Entry) arg1).getValue();
                    o2 = ((api.com.google.crypto.tink.shaded.protobuf.FieldSet$b) o0).b();
                    o3 = api.com.google.crypto.tink.shaded.protobuf.WireFormat$c.MESSAGE;
                    if (o2 != o3) { block = 6; continue; }
                case 1:
                    i2 = ((api.com.google.crypto.tink.shaded.protobuf.FieldSet$b) o0).isRepeated();
                    if (i2 != 0) { block = 6; continue; }
                case 2:
                    i2 = ((api.com.google.crypto.tink.shaded.protobuf.FieldSet$b) o0).isPacked();
                    if (i2 != 0) { block = 6; continue; }
                case 3:
                    i0 = (o1 instanceof api.com.google.crypto.tink.shaded.protobuf.LazyField ? 1 : 0);
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    arg1 = ((api.java.util.Map$Entry) arg1).getKey();
                    arg1 = bridge.Runtime.cast(arg1, api.com.google.crypto.tink.shaded.protobuf.FieldSet$b.class);
                    iA1 = ((api.com.google.crypto.tink.shaded.protobuf.FieldSet$b) arg1).getNumber();
                    o1 = bridge.Runtime.cast(o1, api.com.google.crypto.tink.shaded.protobuf.LazyField.class);
                    iA1 = api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream.z(iA1, o1);
                    return iA1;
                case 5:
                    arg1 = ((api.java.util.Map$Entry) arg1).getKey();
                    arg1 = bridge.Runtime.cast(arg1, api.com.google.crypto.tink.shaded.protobuf.FieldSet$b.class);
                    iA1 = ((api.com.google.crypto.tink.shaded.protobuf.FieldSet$b) arg1).getNumber();
                    o1 = bridge.Runtime.cast(o1, api.com.google.crypto.tink.shaded.protobuf.MessageLite.class);
                    iA1 = api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream.D(iA1, o1);
                    return iA1;
                case 6:
                    iA1 = api.com.google.crypto.tink.shaded.protobuf.FieldSet.f(o0, o1);
                    return iA1;
            }
        }
    }

    /** l()I */
    public static int l(Object self) throws Throwable {
        Object o0 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    i1 = i0;
                case 1:
                    o2 = ((api.com.google.crypto.tink.shaded.protobuf.FieldSet) self).a;
                    i2 = ((api.com.google.crypto.tink.shaded.protobuf.SmallSortedMap) o2).k();
                    if (i0 >= i2) { block = 3; continue; }
                case 2:
                    o2 = ((api.com.google.crypto.tink.shaded.protobuf.FieldSet) self).a;
                    o2 = ((api.com.google.crypto.tink.shaded.protobuf.SmallSortedMap) o2).j(i0);
                    o3 = ((api.java.util.Map$Entry) o2).getKey();
                    o3 = bridge.Runtime.cast(o3, api.com.google.crypto.tink.shaded.protobuf.FieldSet$b.class);
                    o2 = ((api.java.util.Map$Entry) o2).getValue();
                    i2 = api.com.google.crypto.tink.shaded.protobuf.FieldSet.f(o3, o2);
                    i1 = i1 + i2;
                    i0 = i0 + 1;
                    block = 1; continue;
                case 3:
                    o0 = ((api.com.google.crypto.tink.shaded.protobuf.FieldSet) self).a;
                    o0 = ((api.com.google.crypto.tink.shaded.protobuf.SmallSortedMap) o0).m();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 4:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 6; continue; }
                case 5:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o2 = bridge.Runtime.cast(o2, api.java.util.Map$Entry.class);
                    o3 = ((api.java.util.Map$Entry) o2).getKey();
                    o3 = bridge.Runtime.cast(o3, api.com.google.crypto.tink.shaded.protobuf.FieldSet$b.class);
                    o2 = ((api.java.util.Map$Entry) o2).getValue();
                    i2 = api.com.google.crypto.tink.shaded.protobuf.FieldSet.f(o3, o2);
                    i1 = i1 + i2;
                    block = 4; continue;
                case 6:
                    return i1;
            }
        }
    }

    /** m()Z */
    public static int m(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.com.google.crypto.tink.shaded.protobuf.FieldSet) self).a;
        i0 = ((api.java.util.AbstractMap) o0).isEmpty();
        return i0;
    }

    /** n()Z */
    public static int n(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.crypto.tink.shaded.protobuf.FieldSet) self).b;
        return i0;
    }

    /** o()Z */
    public static int o(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    i1 = i0;
                case 1:
                    o2 = ((api.com.google.crypto.tink.shaded.protobuf.FieldSet) self).a;
                    i2 = ((api.com.google.crypto.tink.shaded.protobuf.SmallSortedMap) o2).k();
                    if (i1 >= i2) { block = 5; continue; }
                case 2:
                    o2 = ((api.com.google.crypto.tink.shaded.protobuf.FieldSet) self).a;
                    o2 = ((api.com.google.crypto.tink.shaded.protobuf.SmallSortedMap) o2).j(i1);
                    i2 = api.com.google.crypto.tink.shaded.protobuf.FieldSet.p(o2);
                    if (i2 != 0) { block = 4; continue; }
                case 3:
                    return i0;
                case 4:
                    i1 = i1 + 1;
                    block = 1; continue;
                case 5:
                    o1 = ((api.com.google.crypto.tink.shaded.protobuf.FieldSet) self).a;
                    o1 = ((api.com.google.crypto.tink.shaded.protobuf.SmallSortedMap) o1).m();
                    o1 = ((api.java.lang.Iterable) o1).iterator();
                case 6:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 9; continue; }
                case 7:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o2 = bridge.Runtime.cast(o2, api.java.util.Map$Entry.class);
                    i2 = api.com.google.crypto.tink.shaded.protobuf.FieldSet.p(o2);
                    if (i2 != 0) { block = 6; continue; }
                case 8:
                    return i0;
                case 9:
                    i0 = 1;
                    return i0;
            }
        }
    }

    /** s()Ljava/util/Iterator; */
    public static Object s(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.FieldSet) self).c;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = api.com.google.crypto.tink.shaded.protobuf.LazyField$c.$allocate();
                    o1 = ((api.com.google.crypto.tink.shaded.protobuf.FieldSet) self).a;
                    o1 = ((api.com.google.crypto.tink.shaded.protobuf.SmallSortedMap) o1).entrySet();
                    o1 = ((api.java.util.Set) o1).iterator();
                    ((api.com.google.crypto.tink.shaded.protobuf.LazyField$c) o0).$init(o1);
                    return o0;
                case 2:
                    o0 = ((api.com.google.crypto.tink.shaded.protobuf.FieldSet) self).a;
                    o0 = ((api.com.google.crypto.tink.shaded.protobuf.SmallSortedMap) o0).entrySet();
                    o0 = ((api.java.util.Set) o0).iterator();
                    return o0;
            }
        }
    }

    /** t()V */
    public static void t(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.FieldSet) self).b;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    o1 = ((api.com.google.crypto.tink.shaded.protobuf.FieldSet) self).a;
                    i1 = ((api.com.google.crypto.tink.shaded.protobuf.SmallSortedMap) o1).k();
                    if (i0 >= i1) { block = 7; continue; }
                case 4:
                    o1 = ((api.com.google.crypto.tink.shaded.protobuf.FieldSet) self).a;
                    o1 = ((api.com.google.crypto.tink.shaded.protobuf.SmallSortedMap) o1).j(i0);
                    o2 = ((api.java.util.Map$Entry) o1).getValue();
                    i2 = (o2 instanceof api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite ? 1 : 0);
                    if (i2 == 0) { block = 6; continue; }
                case 5:
                    o1 = ((api.java.util.Map$Entry) o1).getValue();
                    o1 = bridge.Runtime.cast(o1, api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.class);
                    ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite) o1).F();
                case 6:
                    i0 = i0 + 1;
                    block = 3; continue;
                case 7:
                    o0 = ((api.com.google.crypto.tink.shaded.protobuf.FieldSet) self).a;
                    ((api.com.google.crypto.tink.shaded.protobuf.SmallSortedMap) o0).p();
                    i0 = 1;
                    ((api.com.google.crypto.tink.shaded.protobuf.FieldSet) self).b = i0;
                    return;
            }
        }
    }

    /** u(Lcom/google/crypto/tink/shaded/protobuf/u;)V */
    public static void u(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                case 1:
                    o1 = ((api.com.google.crypto.tink.shaded.protobuf.FieldSet) arg1).a;
                    i1 = ((api.com.google.crypto.tink.shaded.protobuf.SmallSortedMap) o1).k();
                    if (i0 >= i1) { block = 3; continue; }
                case 2:
                    o1 = ((api.com.google.crypto.tink.shaded.protobuf.FieldSet) arg1).a;
                    o1 = ((api.com.google.crypto.tink.shaded.protobuf.SmallSortedMap) o1).j(i0);
                    ((api.com.google.crypto.tink.shaded.protobuf.FieldSet) self).v(o1);
                    i0 = i0 + 1;
                    block = 1; continue;
                case 3:
                    arg1 = ((api.com.google.crypto.tink.shaded.protobuf.FieldSet) arg1).a;
                    arg1 = ((api.com.google.crypto.tink.shaded.protobuf.SmallSortedMap) arg1).m();
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 4:
                    i0 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    o0 = ((api.java.util.Iterator) arg1).next();
                    o0 = bridge.Runtime.cast(o0, api.java.util.Map$Entry.class);
                    ((api.com.google.crypto.tink.shaded.protobuf.FieldSet) self).v(o0);
                    block = 4; continue;
                case 6:
                    return;
            }
        }
    }

    /** v(Ljava/util/Map$Entry;)V */
    public static void v(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.java.util.Map$Entry) arg1).getKey();
                    o0 = bridge.Runtime.cast(o0, api.com.google.crypto.tink.shaded.protobuf.FieldSet$b.class);
                    arg1 = ((api.java.util.Map$Entry) arg1).getValue();
                    i1 = (arg1 instanceof api.com.google.crypto.tink.shaded.protobuf.LazyField ? 1 : 0);
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.com.google.crypto.tink.shaded.protobuf.LazyField.class);
                    arg1 = ((api.com.google.crypto.tink.shaded.protobuf.LazyField) arg1).f();
                case 2:
                    i1 = ((api.com.google.crypto.tink.shaded.protobuf.FieldSet$b) o0).isRepeated();
                    if (i1 == 0) { block = 9; continue; }
                case 3:
                    o1 = ((api.com.google.crypto.tink.shaded.protobuf.FieldSet) self).i(o0);
                    if (o1 != null) { block = 5; continue; }
                case 4:
                    o1 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o1).$init();
                case 5:
                    arg1 = bridge.Runtime.cast(arg1, api.java.util.List.class);
                    arg1 = ((api.java.util.List) arg1).iterator();
                case 6:
                    i2 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i2 == 0) { block = 8; continue; }
                case 7:
                    o2 = ((api.java.util.Iterator) arg1).next();
                    o3 = o1;
                    o3 = bridge.Runtime.cast(o3, api.java.util.List.class);
                    o2 = api.com.google.crypto.tink.shaded.protobuf.FieldSet.c(o2);
                    ((api.java.util.List) o3).add(o2);
                    block = 6; continue;
                case 8:
                    arg1 = ((api.com.google.crypto.tink.shaded.protobuf.FieldSet) self).a;
                    ((api.com.google.crypto.tink.shaded.protobuf.SmallSortedMap) arg1).r(o0, o1);
                    block = 14; continue;
                case 9:
                    o1 = ((api.com.google.crypto.tink.shaded.protobuf.FieldSet$b) o0).b();
                    o2 = api.com.google.crypto.tink.shaded.protobuf.WireFormat$c.MESSAGE;
                    if (o1 != o2) { block = 13; continue; }
                case 10:
                    o1 = ((api.com.google.crypto.tink.shaded.protobuf.FieldSet) self).i(o0);
                    if (o1 != null) { block = 12; continue; }
                case 11:
                    o1 = ((api.com.google.crypto.tink.shaded.protobuf.FieldSet) self).a;
                    arg1 = api.com.google.crypto.tink.shaded.protobuf.FieldSet.c(arg1);
                    ((api.com.google.crypto.tink.shaded.protobuf.SmallSortedMap) o1).r(o0, arg1);
                    block = 14; continue;
                case 12:
                    o1 = bridge.Runtime.cast(o1, api.com.google.crypto.tink.shaded.protobuf.MessageLite.class);
                    o1 = ((api.com.google.crypto.tink.shaded.protobuf.MessageLite) o1).b();
                    arg1 = bridge.Runtime.cast(arg1, api.com.google.crypto.tink.shaded.protobuf.MessageLite.class);
                    arg1 = ((api.com.google.crypto.tink.shaded.protobuf.FieldSet$b) o0).h(o1, arg1);
                    arg1 = ((api.com.google.crypto.tink.shaded.protobuf.MessageLite$a) arg1).build();
                    o1 = ((api.com.google.crypto.tink.shaded.protobuf.FieldSet) self).a;
                    ((api.com.google.crypto.tink.shaded.protobuf.SmallSortedMap) o1).r(o0, arg1);
                    block = 14; continue;
                case 13:
                    o1 = ((api.com.google.crypto.tink.shaded.protobuf.FieldSet) self).a;
                    arg1 = api.com.google.crypto.tink.shaded.protobuf.FieldSet.c(arg1);
                    ((api.com.google.crypto.tink.shaded.protobuf.SmallSortedMap) o1).r(o0, arg1);
                case 14:
                    return;
            }
        }
    }

    /** x(Lcom/google/crypto/tink/shaded/protobuf/u$b;Ljava/lang/Object;)V */
    public static void x(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.FieldSet$b) arg1).isRepeated();
                    if (i0 == 0) { block = 7; continue; }
                case 1:
                    i0 = (arg2 instanceof api.java.util.List ? 1 : 0);
                    if (i0 == 0) { block = 6; continue; }
                case 2:
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    arg2 = bridge.Runtime.cast(arg2, api.java.util.List.class);
                    ((api.java.util.List) o0).addAll(arg2);
                    arg2 = ((api.java.util.List) o0).iterator();
                case 3:
                    i1 = ((api.java.util.Iterator) arg2).hasNext();
                    if (i1 == 0) { block = 5; continue; }
                case 4:
                    o1 = ((api.java.util.Iterator) arg2).next();
                    ((api.com.google.crypto.tink.shaded.protobuf.FieldSet) self).y(arg1, o1);
                    block = 3; continue;
                case 5:
                    arg2 = o0;
                    block = 8; continue;
                case 6:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    arg2 = "Wrong object type used with protocol message reflection.";
                    ((api.java.lang.IllegalArgumentException) arg1).$init(arg2);
                    throw (Throwable) arg1;
                case 7:
                    ((api.com.google.crypto.tink.shaded.protobuf.FieldSet) self).y(arg1, arg2);
                case 8:
                    i0 = (arg2 instanceof api.com.google.crypto.tink.shaded.protobuf.LazyField ? 1 : 0);
                    if (i0 == 0) { block = 10; continue; }
                case 9:
                    i0 = 1;
                    ((api.com.google.crypto.tink.shaded.protobuf.FieldSet) self).c = i0;
                case 10:
                    o0 = ((api.com.google.crypto.tink.shaded.protobuf.FieldSet) self).a;
                    ((api.com.google.crypto.tink.shaded.protobuf.SmallSortedMap) o0).r(arg1, arg2);
                    return;
            }
        }
    }

    /** y(Lcom/google/crypto/tink/shaded/protobuf/u$b;Ljava/lang/Object;)V */
    public static void y(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.crypto.tink.shaded.protobuf.FieldSet$b) arg1).a();
                    i0 = api.com.google.crypto.tink.shaded.protobuf.FieldSet.r(o0, arg2);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = api.java.lang.IllegalArgumentException.$allocate();
                    i1 = ((api.com.google.crypto.tink.shaded.protobuf.FieldSet$b) arg1).getNumber();
                    o1 = api.java.lang.Integer.valueOf(i1);
                    arg1 = ((api.com.google.crypto.tink.shaded.protobuf.FieldSet$b) arg1).a();
                    arg1 = ((api.com.google.crypto.tink.shaded.protobuf.WireFormat$b) arg1).getJavaType();
                    arg2 = ((api.java.lang.Object) arg2).$getClass();
                    arg2 = ((api.java.lang.Class) arg2).getName();
                    arg1 = new api.java.lang.Object[] {(api.java.lang.Object) o1, (api.java.lang.Object) arg1, (api.java.lang.Object) arg2};
                    arg2 = "Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n";
                    arg1 = api.java.lang.String.format(arg2, arg1);
                    ((api.java.lang.IllegalArgumentException) o0).$init(arg1);
                    throw (Throwable) o0;
            }
        }
    }
}
