package lowered.s7;

/** FieldSet.java (s7.h) */
public final class FieldSet {
    /** Ls7/h; */
    public static Object d;
    /** Ls7/v; */
    public Object a;
    public boolean b;
    public boolean c;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        int i1 = 0;
        o0 = api.s7.FieldSet.$allocate();
        i1 = 1;
        ((api.s7.FieldSet) o0).$init(i1);
        api.s7.FieldSet.d = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        ((api.java.lang.Object) self).$init();
        i0 = 0;
        o0 = null;
        ((api.s7.FieldSet) self).c = i0;
        i0 = 16;
        o0 = api.s7.SmallSortedMap.n(i0);
        ((api.s7.FieldSet) self).a = o0;
        return;
    }

    /** <init>(Z)V */
    public static void initialize$2(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        ((api.java.lang.Object) self).$init();
        arg1 = 0;
        oA1 = null;
        ((api.s7.FieldSet) self).c = arg1;
        oA1 = api.s7.SmallSortedMap.n(arg1);
        ((api.s7.FieldSet) self).a = oA1;
        ((api.s7.FieldSet) self).q();
        return;
    }

    /** d(Ls7/z$b;ILjava/lang/Object;)I */
    public static int d(Object arg1, int arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg2 = api.s7.CodedOutputStream.D(arg2);
                    o0 = api.s7.WireFormat$b.GROUP;
                    if (arg1 != o0) { block = 2; continue; }
                case 1:
                    arg2 = arg2 * 2;
                case 2:
                    iA0 = api.s7.FieldSet.e(arg1, arg3);
                    arg2 = arg2 + iA0;
                    return arg2;
            }
        }
    }

    /** e(Ls7/z$b;Ljava/lang/Object;)I */
    public static int e(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int iA0 = 0;
        long lA0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.s7.FieldSet$a.b;
                    iA0 = ((api.java.lang.Enum) arg1).ordinal();
                    iA0 = ((int[]) o0)[iA0];
                    switch (iA0) {
                        case 1: block = 25; continue;
                        case 2: block = 24; continue;
                        case 3: block = 23; continue;
                        case 4: block = 22; continue;
                        case 5: block = 21; continue;
                        case 6: block = 20; continue;
                        case 7: block = 19; continue;
                        case 8: block = 18; continue;
                        case 9: block = 17; continue;
                        case 10: block = 14; continue;
                        case 11: block = 13; continue;
                        case 12: block = 12; continue;
                        case 13: block = 11; continue;
                        case 14: block = 10; continue;
                        case 15: block = 9; continue;
                        case 16: block = 8; continue;
                        case 17: block = 5; continue;
                        case 18: block = 2; continue;
                    }
                case 1:
                    arg1 = api.java.lang.RuntimeException.$allocate();
                    arg2 = "There is no way to get here, but the compiler thinks otherwise.";
                    ((api.java.lang.RuntimeException) arg1).$init(arg2);
                    throw (Throwable) arg1;
                case 2:
                    iA0 = (arg2 instanceof api.s7.Internal$a ? 1 : 0);
                    if (iA0 == 0) { block = 4; continue; }
                case 3:
                    arg2 = bridge.Runtime.cast(arg2, api.s7.Internal$a.class);
                    iA0 = ((api.s7.Internal$a) arg2).getNumber();
                    iA0 = api.s7.CodedOutputStream.i(iA0);
                    return iA0;
                case 4:
                    arg2 = bridge.Runtime.cast(arg2, api.java.lang.Integer.class);
                    iA0 = ((api.java.lang.Integer) arg2).intValue();
                    iA0 = api.s7.CodedOutputStream.i(iA0);
                    return iA0;
                case 5:
                    iA0 = (arg2 instanceof api.s7.LazyField ? 1 : 0);
                    if (iA0 == 0) { block = 7; continue; }
                case 6:
                    arg2 = bridge.Runtime.cast(arg2, api.s7.LazyField.class);
                    iA0 = api.s7.CodedOutputStream.r(arg2);
                    return iA0;
                case 7:
                    arg2 = bridge.Runtime.cast(arg2, api.s7.MessageLite.class);
                    iA0 = api.s7.CodedOutputStream.t(arg2);
                    return iA0;
                case 8:
                    arg2 = bridge.Runtime.cast(arg2, api.s7.MessageLite.class);
                    iA0 = api.s7.CodedOutputStream.n(arg2);
                    return iA0;
                case 9:
                    arg2 = bridge.Runtime.cast(arg2, api.java.lang.Long.class);
                    lA0 = ((api.java.lang.Long) arg2).longValue();
                    iA0 = api.s7.CodedOutputStream.B(lA0);
                    return iA0;
                case 10:
                    arg2 = bridge.Runtime.cast(arg2, api.java.lang.Integer.class);
                    iA0 = ((api.java.lang.Integer) arg2).intValue();
                    iA0 = api.s7.CodedOutputStream.z(iA0);
                    return iA0;
                case 11:
                    arg2 = bridge.Runtime.cast(arg2, api.java.lang.Long.class);
                    lA0 = ((api.java.lang.Long) arg2).longValue();
                    iA0 = api.s7.CodedOutputStream.y(lA0);
                    return iA0;
                case 12:
                    arg2 = bridge.Runtime.cast(arg2, api.java.lang.Integer.class);
                    iA0 = ((api.java.lang.Integer) arg2).intValue();
                    iA0 = api.s7.CodedOutputStream.x(iA0);
                    return iA0;
                case 13:
                    arg2 = bridge.Runtime.cast(arg2, api.java.lang.Integer.class);
                    iA0 = ((api.java.lang.Integer) arg2).intValue();
                    iA0 = api.s7.CodedOutputStream.E(iA0);
                    return iA0;
                case 14:
                    iA0 = (arg2 instanceof api.s7.ByteString ? 1 : 0);
                    if (iA0 == 0) { block = 16; continue; }
                case 15:
                    arg2 = bridge.Runtime.cast(arg2, api.s7.ByteString.class);
                    iA0 = api.s7.CodedOutputStream.e(arg2);
                    return iA0;
                case 16:
                    arg2 = bridge.Runtime.cast(arg2, byte[].class);
                    iA0 = api.s7.CodedOutputStream.c(arg2);
                    return iA0;
                case 17:
                    arg2 = bridge.Runtime.cast(arg2, api.java.lang.String.class);
                    iA0 = api.s7.CodedOutputStream.C(arg2);
                    return iA0;
                case 18:
                    arg2 = bridge.Runtime.cast(arg2, api.java.lang.Boolean.class);
                    iA0 = ((api.java.lang.Boolean) arg2).booleanValue();
                    iA0 = api.s7.CodedOutputStream.b(iA0);
                    return iA0;
                case 19:
                    arg2 = bridge.Runtime.cast(arg2, api.java.lang.Integer.class);
                    iA0 = ((api.java.lang.Integer) arg2).intValue();
                    iA0 = api.s7.CodedOutputStream.j(iA0);
                    return iA0;
                case 20:
                    arg2 = bridge.Runtime.cast(arg2, api.java.lang.Long.class);
                    lA0 = ((api.java.lang.Long) arg2).longValue();
                    iA0 = api.s7.CodedOutputStream.k(lA0);
                    return iA0;
                case 21:
                    arg2 = bridge.Runtime.cast(arg2, api.java.lang.Integer.class);
                    iA0 = ((api.java.lang.Integer) arg2).intValue();
                    iA0 = api.s7.CodedOutputStream.p(iA0);
                    return iA0;
                case 22:
                    arg2 = bridge.Runtime.cast(arg2, api.java.lang.Long.class);
                    lA0 = ((api.java.lang.Long) arg2).longValue();
                    iA0 = api.s7.CodedOutputStream.F(lA0);
                    return iA0;
                case 23:
                    arg2 = bridge.Runtime.cast(arg2, api.java.lang.Long.class);
                    lA0 = ((api.java.lang.Long) arg2).longValue();
                    iA0 = api.s7.CodedOutputStream.q(lA0);
                    return iA0;
                case 24:
                    arg2 = bridge.Runtime.cast(arg2, api.java.lang.Float.class);
                    iA0 = Float.floatToRawIntBits(((api.java.lang.Float) arg2).floatValue());
                    iA0 = api.s7.CodedOutputStream.m(Float.intBitsToFloat(iA0));
                    return iA0;
                case 25:
                    arg2 = bridge.Runtime.cast(arg2, api.java.lang.Double.class);
                    lA0 = Double.doubleToRawLongBits(((api.java.lang.Double) arg2).doubleValue());
                    iA0 = api.s7.CodedOutputStream.g(Double.longBitsToDouble(lA0));
                    return iA0;
            }
        }
    }

    /** f(Ls7/h$b;Ljava/lang/Object;)I */
    public static int f(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o2 = null;
        int i1 = 0, i2 = 0, iA0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.s7.FieldSet$b) arg1).a();
                    i1 = ((api.s7.FieldSet$b) arg1).getNumber();
                    i2 = ((api.s7.FieldSet$b) arg1).isRepeated();
                    if (i2 == 0) { block = 10; continue; }
                case 1:
                    iA0 = ((api.s7.FieldSet$b) arg1).isPacked();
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
                    iA1 = api.s7.FieldSet.e(o0, arg2);
                    i2 = i2 + iA1;
                    block = 3; continue;
                case 5:
                    iA0 = api.s7.CodedOutputStream.D(i1);
                    iA0 = iA0 + i2;
                    iA1 = api.s7.CodedOutputStream.v(i2);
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
                    iA1 = api.s7.FieldSet.d(o0, i1, arg2);
                    i2 = i2 + iA1;
                    block = 7; continue;
                case 9:
                    return i2;
                case 10:
                    iA0 = api.s7.FieldSet.d(o0, i1, arg2);
                    return iA0;
            }
        }
    }

    /** g()Ls7/h; */
    public static Object g() throws Throwable {
        Object o0 = null;
        o0 = api.s7.FieldSet.d;
        return o0;
    }

    /** l(Ls7/z$b;Z)I */
    public static int l(Object arg1, int arg2) throws Throwable {
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 == 0) { block = 2; continue; }
                case 1:
                    iA0 = 2;
                    return iA0;
                case 2:
                    iA0 = ((api.s7.WireFormat$b) arg1).getWireType();
                    return iA0;
            }
        }
    }

    /** t()Ls7/h; */
    public static Object t() throws Throwable {
        Object o0 = null;
        o0 = api.s7.FieldSet.$allocate();
        ((api.s7.FieldSet) o0).$init();
        return o0;
    }

    /** u(Ls7/e;Ls7/z$b;Z)Ljava/lang/Object; */
    public static Object u(Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null;
        int iA0 = 0, iA1 = 0;
        long lA0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.s7.FieldSet$a.b;
                    iA1 = ((api.java.lang.Enum) arg2).ordinal();
                    iA1 = ((int[]) o0)[iA1];
                    switch (iA1) {
                        case 1: block = 21; continue;
                        case 2: block = 20; continue;
                        case 3: block = 19; continue;
                        case 4: block = 18; continue;
                        case 5: block = 17; continue;
                        case 6: block = 16; continue;
                        case 7: block = 15; continue;
                        case 8: block = 14; continue;
                        case 9: block = 11; continue;
                        case 10: block = 10; continue;
                        case 11: block = 9; continue;
                        case 12: block = 8; continue;
                        case 13: block = 7; continue;
                        case 14: block = 6; continue;
                        case 15: block = 5; continue;
                        case 16: block = 4; continue;
                        case 17: block = 3; continue;
                        case 18: block = 2; continue;
                    }
                case 1:
                    arg1 = api.java.lang.RuntimeException.$allocate();
                    arg2 = "There is no way to get here, but the compiler thinks otherwise.";
                    ((api.java.lang.RuntimeException) arg1).$init(arg2);
                    throw (Throwable) arg1;
                case 2:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    arg2 = "readPrimitiveField() cannot handle enums.";
                    ((api.java.lang.IllegalArgumentException) arg1).$init(arg2);
                    throw (Throwable) arg1;
                case 3:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    arg2 = "readPrimitiveField() cannot handle embedded messages.";
                    ((api.java.lang.IllegalArgumentException) arg1).$init(arg2);
                    throw (Throwable) arg1;
                case 4:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    arg2 = "readPrimitiveField() cannot handle nested groups.";
                    ((api.java.lang.IllegalArgumentException) arg1).$init(arg2);
                    throw (Throwable) arg1;
                case 5:
                    lA0 = ((api.s7.CodedInputStream) arg1).H();
                    arg1 = api.java.lang.Long.valueOf(lA0);
                    return arg1;
                case 6:
                    iA0 = ((api.s7.CodedInputStream) arg1).G();
                    arg1 = api.java.lang.Integer.valueOf(iA0);
                    return arg1;
                case 7:
                    lA0 = ((api.s7.CodedInputStream) arg1).F();
                    arg1 = api.java.lang.Long.valueOf(lA0);
                    return arg1;
                case 8:
                    iA0 = ((api.s7.CodedInputStream) arg1).E();
                    arg1 = api.java.lang.Integer.valueOf(iA0);
                    return arg1;
                case 9:
                    iA0 = ((api.s7.CodedInputStream) arg1).L();
                    arg1 = api.java.lang.Integer.valueOf(iA0);
                    return arg1;
                case 10:
                    arg1 = ((api.s7.CodedInputStream) arg1).l();
                    return arg1;
                case 11:
                    if (arg3 == 0) { block = 13; continue; }
                case 12:
                    arg1 = ((api.s7.CodedInputStream) arg1).J();
                    return arg1;
                case 13:
                    arg1 = ((api.s7.CodedInputStream) arg1).I();
                    return arg1;
                case 14:
                    iA0 = ((api.s7.CodedInputStream) arg1).k();
                    arg1 = api.java.lang.Boolean.valueOf(iA0);
                    return arg1;
                case 15:
                    iA0 = ((api.s7.CodedInputStream) arg1).o();
                    arg1 = api.java.lang.Integer.valueOf(iA0);
                    return arg1;
                case 16:
                    lA0 = ((api.s7.CodedInputStream) arg1).p();
                    arg1 = api.java.lang.Long.valueOf(lA0);
                    return arg1;
                case 17:
                    iA0 = ((api.s7.CodedInputStream) arg1).s();
                    arg1 = api.java.lang.Integer.valueOf(iA0);
                    return arg1;
                case 18:
                    lA0 = ((api.s7.CodedInputStream) arg1).M();
                    arg1 = api.java.lang.Long.valueOf(lA0);
                    return arg1;
                case 19:
                    lA0 = ((api.s7.CodedInputStream) arg1).t();
                    arg1 = api.java.lang.Long.valueOf(lA0);
                    return arg1;
                case 20:
                    iA0 = Float.floatToRawIntBits(((api.s7.CodedInputStream) arg1).q());
                    arg1 = api.java.lang.Float.valueOf(Float.intBitsToFloat(iA0));
                    return arg1;
                case 21:
                    lA0 = Double.doubleToRawLongBits(((api.s7.CodedInputStream) arg1).m());
                    arg1 = api.java.lang.Double.valueOf(Double.longBitsToDouble(lA0));
                    return arg1;
            }
        }
    }

    /** w(Ls7/z$b;Ljava/lang/Object;)V */
    public static void w(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.java.lang.Object) arg2).$getClass();
                    o0 = api.s7.FieldSet$a.a;
                    arg1 = ((api.s7.WireFormat$b) arg1).getJavaType();
                    iA0 = ((api.java.lang.Enum) arg1).ordinal();
                    iA0 = ((int[]) o0)[iA0];
                    switch (iA0) {
                        case 1: block = 16; continue;
                        case 2: block = 15; continue;
                        case 3: block = 14; continue;
                        case 4: block = 13; continue;
                        case 5: block = 12; continue;
                        case 6: block = 11; continue;
                        case 7: block = 8; continue;
                        case 8: block = 5; continue;
                        case 9: block = 2; continue;
                    }
                case 1:
                    block = 19; continue;
                case 2:
                    iA0 = (arg2 instanceof api.s7.MessageLite ? 1 : 0);
                    if (iA0 != 0) { block = 18; continue; }
                case 3:
                    iA0 = (arg2 instanceof api.s7.LazyField ? 1 : 0);
                    if (iA0 == 0) { block = 19; continue; }
                case 4:
                    block = 18; continue;
                case 5:
                    iA0 = (arg2 instanceof api.java.lang.Integer ? 1 : 0);
                    if (iA0 != 0) { block = 18; continue; }
                case 6:
                    iA0 = (arg2 instanceof api.s7.Internal$a ? 1 : 0);
                    if (iA0 == 0) { block = 19; continue; }
                case 7:
                    block = 18; continue;
                case 8:
                    iA0 = (arg2 instanceof api.s7.ByteString ? 1 : 0);
                    if (iA0 != 0) { block = 18; continue; }
                case 9:
                    iA0 = (arg2 instanceof byte[] ? 1 : 0);
                    if (iA0 == 0) { block = 19; continue; }
                case 10:
                    block = 18; continue;
                case 11:
                    iA0 = (arg2 instanceof api.java.lang.String ? 1 : 0);
                    block = 17; continue;
                case 12:
                    iA0 = (arg2 instanceof api.java.lang.Boolean ? 1 : 0);
                    block = 17; continue;
                case 13:
                    iA0 = (arg2 instanceof api.java.lang.Double ? 1 : 0);
                    block = 17; continue;
                case 14:
                    iA0 = (arg2 instanceof api.java.lang.Float ? 1 : 0);
                    block = 17; continue;
                case 15:
                    iA0 = (arg2 instanceof api.java.lang.Long ? 1 : 0);
                    block = 17; continue;
                case 16:
                    iA0 = (arg2 instanceof api.java.lang.Integer ? 1 : 0);
                case 17:
                    if (iA0 == 0) { block = 19; continue; }
                case 18:
                    return;
                case 19:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    arg2 = "Wrong object type used with protocol message reflection.";
                    ((api.java.lang.IllegalArgumentException) arg1).$init(arg2);
                    throw (Throwable) arg1;
            }
        }
    }

    /** x(Ls7/f;Ls7/z$b;ILjava/lang/Object;)V */
    public static void x(Object arg1, Object arg2, int arg3, Object arg4) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.s7.WireFormat$b.GROUP;
                    if (arg2 != o0) { block = 2; continue; }
                case 1:
                    arg4 = bridge.Runtime.cast(arg4, api.s7.MessageLite.class);
                    ((api.s7.CodedOutputStream) arg1).Y(arg3, arg4);
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                    i0 = api.s7.FieldSet.l(arg2, i0);
                    ((api.s7.CodedOutputStream) arg1).w0(arg3, i0);
                    api.s7.FieldSet.y(arg1, arg2, arg4);
                case 3:
                    return;
            }
        }
    }

    /** y(Ls7/f;Ls7/z$b;Ljava/lang/Object;)V */
    public static void y(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        long lA1 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.s7.FieldSet$a.b;
                    iA1 = ((api.java.lang.Enum) arg2).ordinal();
                    iA1 = ((int[]) o0)[iA1];
                    switch (iA1) {
                        case 1: block = 23; continue;
                        case 2: block = 22; continue;
                        case 3: block = 21; continue;
                        case 4: block = 20; continue;
                        case 5: block = 19; continue;
                        case 6: block = 18; continue;
                        case 7: block = 17; continue;
                        case 8: block = 16; continue;
                        case 9: block = 15; continue;
                        case 10: block = 12; continue;
                        case 11: block = 11; continue;
                        case 12: block = 10; continue;
                        case 13: block = 9; continue;
                        case 14: block = 8; continue;
                        case 15: block = 7; continue;
                        case 16: block = 6; continue;
                        case 17: block = 5; continue;
                        case 18: block = 2; continue;
                    }
                case 1:
                    block = 24; continue;
                case 2:
                    iA1 = (arg3 instanceof api.s7.Internal$a ? 1 : 0);
                    if (iA1 == 0) { block = 4; continue; }
                case 3:
                    arg3 = bridge.Runtime.cast(arg3, api.s7.Internal$a.class);
                    iA1 = ((api.s7.Internal$a) arg3).getNumber();
                    ((api.s7.CodedOutputStream) arg1).T(iA1);
                    block = 24; continue;
                case 4:
                    arg3 = bridge.Runtime.cast(arg3, api.java.lang.Integer.class);
                    iA1 = ((api.java.lang.Integer) arg3).intValue();
                    ((api.s7.CodedOutputStream) arg1).T(iA1);
                    block = 24; continue;
                case 5:
                    arg3 = bridge.Runtime.cast(arg3, api.s7.MessageLite.class);
                    ((api.s7.CodedOutputStream) arg1).e0(arg3);
                    block = 24; continue;
                case 6:
                    arg3 = bridge.Runtime.cast(arg3, api.s7.MessageLite.class);
                    ((api.s7.CodedOutputStream) arg1).Z(arg3);
                    block = 24; continue;
                case 7:
                    arg3 = bridge.Runtime.cast(arg3, api.java.lang.Long.class);
                    lA1 = ((api.java.lang.Long) arg3).longValue();
                    ((api.s7.CodedOutputStream) arg1).u0(lA1);
                    block = 24; continue;
                case 8:
                    arg3 = bridge.Runtime.cast(arg3, api.java.lang.Integer.class);
                    iA1 = ((api.java.lang.Integer) arg3).intValue();
                    ((api.s7.CodedOutputStream) arg1).s0(iA1);
                    block = 24; continue;
                case 9:
                    arg3 = bridge.Runtime.cast(arg3, api.java.lang.Long.class);
                    lA1 = ((api.java.lang.Long) arg3).longValue();
                    ((api.s7.CodedOutputStream) arg1).r0(lA1);
                    block = 24; continue;
                case 10:
                    arg3 = bridge.Runtime.cast(arg3, api.java.lang.Integer.class);
                    iA1 = ((api.java.lang.Integer) arg3).intValue();
                    ((api.s7.CodedOutputStream) arg1).q0(iA1);
                    block = 24; continue;
                case 11:
                    arg3 = bridge.Runtime.cast(arg3, api.java.lang.Integer.class);
                    iA1 = ((api.java.lang.Integer) arg3).intValue();
                    ((api.s7.CodedOutputStream) arg1).y0(iA1);
                    block = 24; continue;
                case 12:
                    iA1 = (arg3 instanceof api.s7.ByteString ? 1 : 0);
                    if (iA1 == 0) { block = 14; continue; }
                case 13:
                    arg3 = bridge.Runtime.cast(arg3, api.s7.ByteString.class);
                    ((api.s7.CodedOutputStream) arg1).P(arg3);
                    block = 24; continue;
                case 14:
                    arg3 = bridge.Runtime.cast(arg3, byte[].class);
                    ((api.s7.CodedOutputStream) arg1).N(arg3);
                    block = 24; continue;
                case 15:
                    arg3 = bridge.Runtime.cast(arg3, api.java.lang.String.class);
                    ((api.s7.CodedOutputStream) arg1).v0(arg3);
                    block = 24; continue;
                case 16:
                    arg3 = bridge.Runtime.cast(arg3, api.java.lang.Boolean.class);
                    iA1 = ((api.java.lang.Boolean) arg3).booleanValue();
                    ((api.s7.CodedOutputStream) arg1).M(iA1);
                    block = 24; continue;
                case 17:
                    arg3 = bridge.Runtime.cast(arg3, api.java.lang.Integer.class);
                    iA1 = ((api.java.lang.Integer) arg3).intValue();
                    ((api.s7.CodedOutputStream) arg1).U(iA1);
                    block = 24; continue;
                case 18:
                    arg3 = bridge.Runtime.cast(arg3, api.java.lang.Long.class);
                    lA1 = ((api.java.lang.Long) arg3).longValue();
                    ((api.s7.CodedOutputStream) arg1).V(lA1);
                    block = 24; continue;
                case 19:
                    arg3 = bridge.Runtime.cast(arg3, api.java.lang.Integer.class);
                    iA1 = ((api.java.lang.Integer) arg3).intValue();
                    ((api.s7.CodedOutputStream) arg1).b0(iA1);
                    block = 24; continue;
                case 20:
                    arg3 = bridge.Runtime.cast(arg3, api.java.lang.Long.class);
                    lA1 = ((api.java.lang.Long) arg3).longValue();
                    ((api.s7.CodedOutputStream) arg1).z0(lA1);
                    block = 24; continue;
                case 21:
                    arg3 = bridge.Runtime.cast(arg3, api.java.lang.Long.class);
                    lA1 = ((api.java.lang.Long) arg3).longValue();
                    ((api.s7.CodedOutputStream) arg1).c0(lA1);
                    block = 24; continue;
                case 22:
                    arg3 = bridge.Runtime.cast(arg3, api.java.lang.Float.class);
                    iA1 = Float.floatToRawIntBits(((api.java.lang.Float) arg3).floatValue());
                    ((api.s7.CodedOutputStream) arg1).X(Float.intBitsToFloat(iA1));
                    block = 24; continue;
                case 23:
                    arg3 = bridge.Runtime.cast(arg3, api.java.lang.Double.class);
                    lA1 = Double.doubleToRawLongBits(((api.java.lang.Double) arg3).doubleValue());
                    ((api.s7.CodedOutputStream) arg1).R(Double.longBitsToDouble(lA1));
                case 24:
                    return;
            }
        }
    }

    /** z(Ls7/h$b;Ljava/lang/Object;Ls7/f;)V */
    public static void z(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0, iA0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.s7.FieldSet$b) arg1).a();
                    i1 = ((api.s7.FieldSet$b) arg1).getNumber();
                    i2 = ((api.s7.FieldSet$b) arg1).isRepeated();
                    if (i2 == 0) { block = 11; continue; }
                case 1:
                    arg2 = bridge.Runtime.cast(arg2, api.java.util.List.class);
                    iA0 = ((api.s7.FieldSet$b) arg1).isPacked();
                    if (iA0 == 0) { block = 8; continue; }
                case 2:
                    iA0 = 2;
                    ((api.s7.CodedOutputStream) arg3).w0(i1, iA0);
                    arg1 = ((api.java.util.List) arg2).iterator();
                    i1 = 0;
                    o1 = null;
                case 3:
                    i2 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i2 == 0) { block = 5; continue; }
                case 4:
                    o2 = ((api.java.util.Iterator) arg1).next();
                    i2 = api.s7.FieldSet.e(o0, o2);
                    i1 = i1 + i2;
                    block = 3; continue;
                case 5:
                    ((api.s7.CodedOutputStream) arg3).o0(i1);
                    arg1 = ((api.java.util.List) arg2).iterator();
                case 6:
                    iA1 = ((api.java.util.Iterator) arg1).hasNext();
                    if (iA1 == 0) { block = 14; continue; }
                case 7:
                    arg2 = ((api.java.util.Iterator) arg1).next();
                    api.s7.FieldSet.y(arg3, o0, arg2);
                    block = 6; continue;
                case 8:
                    arg1 = ((api.java.util.List) arg2).iterator();
                case 9:
                    iA1 = ((api.java.util.Iterator) arg1).hasNext();
                    if (iA1 == 0) { block = 14; continue; }
                case 10:
                    arg2 = ((api.java.util.Iterator) arg1).next();
                    api.s7.FieldSet.x(arg3, o0, i1, arg2);
                    block = 9; continue;
                case 11:
                    iA0 = (arg2 instanceof api.s7.LazyField ? 1 : 0);
                    if (iA0 == 0) { block = 13; continue; }
                case 12:
                    arg2 = bridge.Runtime.cast(arg2, api.s7.LazyField.class);
                    arg1 = ((api.s7.LazyField) arg2).e();
                    api.s7.FieldSet.x(arg3, o0, i1, arg1);
                    block = 14; continue;
                case 13:
                    api.s7.FieldSet.x(arg3, o0, i1, arg2);
                case 14:
                    return;
            }
        }
    }

    /** a(Ls7/h$b;Ljava/lang/Object;)V */
    public static void a(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.s7.FieldSet$b) arg1).isRepeated();
                    if (i0 == 0) { block = 5; continue; }
                case 1:
                    o0 = ((api.s7.FieldSet$b) arg1).a();
                    api.s7.FieldSet.w(o0, arg2);
                    o0 = ((api.s7.FieldSet) self).h(arg1);
                    if (o0 != null) { block = 3; continue; }
                case 2:
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    o1 = ((api.s7.FieldSet) self).a;
                    ((api.s7.SmallSortedMap) o1).o(arg1, o0);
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

    /** b()Ls7/h; */
    public static Object b(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.s7.FieldSet.t();
                    i1 = 0;
                    o1 = null;
                case 1:
                    o2 = ((api.s7.FieldSet) self).a;
                    i2 = ((api.s7.SmallSortedMap) o2).i();
                    if (i1 >= i2) { block = 3; continue; }
                case 2:
                    o2 = ((api.s7.FieldSet) self).a;
                    o2 = ((api.s7.SmallSortedMap) o2).h(i1);
                    o3 = ((api.java.util.Map$Entry) o2).getKey();
                    o3 = bridge.Runtime.cast(o3, api.s7.FieldSet$b.class);
                    o2 = ((api.java.util.Map$Entry) o2).getValue();
                    ((api.s7.FieldSet) o0).v(o3, o2);
                    i1 = i1 + 1;
                    block = 1; continue;
                case 3:
                    o1 = ((api.s7.FieldSet) self).a;
                    o1 = ((api.s7.SmallSortedMap) o1).j();
                    o1 = ((api.java.lang.Iterable) o1).iterator();
                case 4:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 6; continue; }
                case 5:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o2 = bridge.Runtime.cast(o2, api.java.util.Map$Entry.class);
                    o3 = ((api.java.util.Map$Entry) o2).getKey();
                    o3 = bridge.Runtime.cast(o3, api.s7.FieldSet$b.class);
                    o2 = ((api.java.util.Map$Entry) o2).getValue();
                    ((api.s7.FieldSet) o0).v(o3, o2);
                    block = 4; continue;
                case 6:
                    i1 = ((api.s7.FieldSet) self).c;
                    ((api.s7.FieldSet) o0).c = i1;
                    return o0;
            }
        }
    }

    /** c(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object c(Object self, Object arg1) throws Throwable {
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

    /** clone()Ljava/lang/Object; */
    public static Object $clone(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.s7.FieldSet) self).b();
        return o0;
    }

    /** h(Ls7/h$b;)Ljava/lang/Object; */
    public static Object h(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.s7.FieldSet) self).a;
                    arg1 = ((api.s7.SmallSortedMap) o0).get(arg1);
                    i0 = (arg1 instanceof api.s7.LazyField ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.s7.LazyField.class);
                    arg1 = ((api.s7.LazyField) arg1).e();
                case 2:
                    return arg1;
            }
        }
    }

    /** i(Ls7/h$b;I)Ljava/lang/Object; */
    public static Object i(Object self, Object arg1, int arg2) throws Throwable {
        Object oA2 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.s7.FieldSet$b) arg1).isRepeated();
                    if (i0 == 0) { block = 4; continue; }
                case 1:
                    arg1 = ((api.s7.FieldSet) self).h(arg1);
                    if (arg1 == null) { block = 3; continue; }
                case 2:
                    arg1 = bridge.Runtime.cast(arg1, api.java.util.List.class);
                    arg1 = ((api.java.util.List) arg1).get(arg2);
                    return arg1;
                case 3:
                    arg1 = api.java.lang.IndexOutOfBoundsException.$allocate();
                    ((api.java.lang.IndexOutOfBoundsException) arg1).$init();
                    throw (Throwable) arg1;
                case 4:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    oA2 = "getRepeatedField() can only be called on repeated fields.";
                    ((api.java.lang.IllegalArgumentException) arg1).$init(oA2);
                    throw (Throwable) arg1;
            }
        }
    }

    /** j(Ls7/h$b;)I */
    public static int j(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.s7.FieldSet$b) arg1).isRepeated();
                    if (i0 == 0) { block = 4; continue; }
                case 1:
                    arg1 = ((api.s7.FieldSet) self).h(arg1);
                    if (arg1 != null) { block = 3; continue; }
                case 2:
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
                case 3:
                    arg1 = bridge.Runtime.cast(arg1, api.java.util.List.class);
                    iA1 = ((api.java.util.List) arg1).size();
                    return iA1;
                case 4:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    o0 = "getRepeatedField() can only be called on repeated fields.";
                    ((api.java.lang.IllegalArgumentException) arg1).$init(o0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** k()I */
    public static int k(Object self) throws Throwable {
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
                    o2 = ((api.s7.FieldSet) self).a;
                    i2 = ((api.s7.SmallSortedMap) o2).i();
                    if (i0 >= i2) { block = 3; continue; }
                case 2:
                    o2 = ((api.s7.FieldSet) self).a;
                    o2 = ((api.s7.SmallSortedMap) o2).h(i0);
                    o3 = ((api.java.util.Map$Entry) o2).getKey();
                    o3 = bridge.Runtime.cast(o3, api.s7.FieldSet$b.class);
                    o2 = ((api.java.util.Map$Entry) o2).getValue();
                    i2 = api.s7.FieldSet.f(o3, o2);
                    i1 = i1 + i2;
                    i0 = i0 + 1;
                    block = 1; continue;
                case 3:
                    o0 = ((api.s7.FieldSet) self).a;
                    o0 = ((api.s7.SmallSortedMap) o0).j();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 4:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 6; continue; }
                case 5:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o2 = bridge.Runtime.cast(o2, api.java.util.Map$Entry.class);
                    o3 = ((api.java.util.Map$Entry) o2).getKey();
                    o3 = bridge.Runtime.cast(o3, api.s7.FieldSet$b.class);
                    o2 = ((api.java.util.Map$Entry) o2).getValue();
                    i2 = api.s7.FieldSet.f(o3, o2);
                    i1 = i1 + i2;
                    block = 4; continue;
                case 6:
                    return i1;
            }
        }
    }

    /** m(Ls7/h$b;)Z */
    public static int m(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.s7.FieldSet$b) arg1).isRepeated();
                    if (i0 != 0) { block = 5; continue; }
                case 1:
                    o0 = ((api.s7.FieldSet) self).a;
                    arg1 = ((api.s7.SmallSortedMap) o0).get(arg1);
                    if (arg1 == null) { block = 3; continue; }
                case 2:
                    iA1 = 1;
                    block = 4; continue;
                case 3:
                    iA1 = 0;
                    arg1 = null;
                case 4:
                    return iA1;
                case 5:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    o0 = "hasField() can only be called on non-repeated fields.";
                    ((api.java.lang.IllegalArgumentException) arg1).$init(o0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** n()Z */
    public static int n(Object self) throws Throwable {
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
                    o2 = ((api.s7.FieldSet) self).a;
                    i2 = ((api.s7.SmallSortedMap) o2).i();
                    if (i1 >= i2) { block = 5; continue; }
                case 2:
                    o2 = ((api.s7.FieldSet) self).a;
                    o2 = ((api.s7.SmallSortedMap) o2).h(i1);
                    i2 = ((api.s7.FieldSet) self).o(o2);
                    if (i2 != 0) { block = 4; continue; }
                case 3:
                    return i0;
                case 4:
                    i1 = i1 + 1;
                    block = 1; continue;
                case 5:
                    o1 = ((api.s7.FieldSet) self).a;
                    o1 = ((api.s7.SmallSortedMap) o1).j();
                    o1 = ((api.java.lang.Iterable) o1).iterator();
                case 6:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 9; continue; }
                case 7:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o2 = bridge.Runtime.cast(o2, api.java.util.Map$Entry.class);
                    i2 = ((api.s7.FieldSet) self).o(o2);
                    if (i2 != 0) { block = 6; continue; }
                case 8:
                    return i0;
                case 9:
                    i0 = 1;
                    return i0;
            }
        }
    }

    /** o(Ljava/util/Map$Entry;)Z */
    public static int o(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.java.util.Map$Entry) arg1).getKey();
                    o0 = bridge.Runtime.cast(o0, api.s7.FieldSet$b.class);
                    o1 = ((api.s7.FieldSet$b) o0).b();
                    o2 = api.s7.WireFormat$c.MESSAGE;
                    i3 = 1;
                    if (o1 != o2) { block = 12; continue; }
                case 1:
                    i0 = ((api.s7.FieldSet$b) o0).isRepeated();
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 6; continue; }
                case 2:
                    arg1 = ((api.java.util.Map$Entry) arg1).getValue();
                    arg1 = bridge.Runtime.cast(arg1, api.java.util.List.class);
                    arg1 = ((api.java.util.List) arg1).iterator();
                case 3:
                    i0 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i0 == 0) { block = 12; continue; }
                case 4:
                    o0 = ((api.java.util.Iterator) arg1).next();
                    o0 = bridge.Runtime.cast(o0, api.s7.MessageLite.class);
                    i0 = ((api.s7.MessageLiteOrBuilder) o0).isInitialized();
                    if (i0 != 0) { block = 3; continue; }
                case 5:
                    return i1;
                case 6:
                    arg1 = ((api.java.util.Map$Entry) arg1).getValue();
                    i0 = (arg1 instanceof api.s7.MessageLite ? 1 : 0);
                    if (i0 == 0) { block = 9; continue; }
                case 7:
                    arg1 = bridge.Runtime.cast(arg1, api.s7.MessageLite.class);
                    iA1 = ((api.s7.MessageLiteOrBuilder) arg1).isInitialized();
                    if (iA1 != 0) { block = 12; continue; }
                case 8:
                    return i1;
                case 9:
                    iA1 = (arg1 instanceof api.s7.LazyField ? 1 : 0);
                    if (iA1 == 0) { block = 11; continue; }
                case 10:
                    return i3;
                case 11:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    o0 = "Wrong object type used with protocol message reflection.";
                    ((api.java.lang.IllegalArgumentException) arg1).$init(o0);
                    throw (Throwable) arg1;
                case 12:
                    return i3;
            }
        }
    }

    /** p()Ljava/util/Iterator; */
    public static Object p(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.s7.FieldSet) self).c;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = api.s7.LazyField$c.$allocate();
                    o1 = ((api.s7.FieldSet) self).a;
                    o1 = ((api.s7.SmallSortedMap) o1).entrySet();
                    o1 = ((api.java.util.Set) o1).iterator();
                    ((api.s7.LazyField$c) o0).$init(o1);
                    return o0;
                case 2:
                    o0 = ((api.s7.FieldSet) self).a;
                    o0 = ((api.s7.SmallSortedMap) o0).entrySet();
                    o0 = ((api.java.util.Set) o0).iterator();
                    return o0;
            }
        }
    }

    /** q()V */
    public static void q(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.s7.FieldSet) self).b;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = ((api.s7.FieldSet) self).a;
                    ((api.s7.SmallSortedMap) o0).m();
                    i0 = 1;
                    ((api.s7.FieldSet) self).b = i0;
                    return;
            }
        }
    }

    /** r(Ls7/h;)V */
    public static void r(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                case 1:
                    o1 = ((api.s7.FieldSet) arg1).a;
                    i1 = ((api.s7.SmallSortedMap) o1).i();
                    if (i0 >= i1) { block = 3; continue; }
                case 2:
                    o1 = ((api.s7.FieldSet) arg1).a;
                    o1 = ((api.s7.SmallSortedMap) o1).h(i0);
                    ((api.s7.FieldSet) self).s(o1);
                    i0 = i0 + 1;
                    block = 1; continue;
                case 3:
                    arg1 = ((api.s7.FieldSet) arg1).a;
                    arg1 = ((api.s7.SmallSortedMap) arg1).j();
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 4:
                    i0 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    o0 = ((api.java.util.Iterator) arg1).next();
                    o0 = bridge.Runtime.cast(o0, api.java.util.Map$Entry.class);
                    ((api.s7.FieldSet) self).s(o0);
                    block = 4; continue;
                case 6:
                    return;
            }
        }
    }

    /** s(Ljava/util/Map$Entry;)V */
    public static void s(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.java.util.Map$Entry) arg1).getKey();
                    o0 = bridge.Runtime.cast(o0, api.s7.FieldSet$b.class);
                    arg1 = ((api.java.util.Map$Entry) arg1).getValue();
                    i1 = (arg1 instanceof api.s7.LazyField ? 1 : 0);
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.s7.LazyField.class);
                    arg1 = ((api.s7.LazyField) arg1).e();
                case 2:
                    i1 = ((api.s7.FieldSet$b) o0).isRepeated();
                    if (i1 == 0) { block = 9; continue; }
                case 3:
                    o1 = ((api.s7.FieldSet) self).h(o0);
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
                    o2 = ((api.s7.FieldSet) self).c(o2);
                    ((api.java.util.List) o3).add(o2);
                    block = 6; continue;
                case 8:
                    arg1 = ((api.s7.FieldSet) self).a;
                    ((api.s7.SmallSortedMap) arg1).o(o0, o1);
                    block = 14; continue;
                case 9:
                    o1 = ((api.s7.FieldSet$b) o0).b();
                    o2 = api.s7.WireFormat$c.MESSAGE;
                    if (o1 != o2) { block = 13; continue; }
                case 10:
                    o1 = ((api.s7.FieldSet) self).h(o0);
                    if (o1 != null) { block = 12; continue; }
                case 11:
                    o1 = ((api.s7.FieldSet) self).a;
                    arg1 = ((api.s7.FieldSet) self).c(arg1);
                    ((api.s7.SmallSortedMap) o1).o(o0, arg1);
                    block = 14; continue;
                case 12:
                    o1 = bridge.Runtime.cast(o1, api.s7.MessageLite.class);
                    o1 = ((api.s7.MessageLite) o1).b();
                    arg1 = bridge.Runtime.cast(arg1, api.s7.MessageLite.class);
                    arg1 = ((api.s7.FieldSet$b) o0).c(o1, arg1);
                    arg1 = ((api.s7.MessageLite$a) arg1).build();
                    o1 = ((api.s7.FieldSet) self).a;
                    ((api.s7.SmallSortedMap) o1).o(o0, arg1);
                    block = 14; continue;
                case 13:
                    o1 = ((api.s7.FieldSet) self).a;
                    arg1 = ((api.s7.FieldSet) self).c(arg1);
                    ((api.s7.SmallSortedMap) o1).o(o0, arg1);
                case 14:
                    return;
            }
        }
    }

    /** v(Ls7/h$b;Ljava/lang/Object;)V */
    public static void v(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.s7.FieldSet$b) arg1).isRepeated();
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
                    o2 = ((api.s7.FieldSet$b) arg1).a();
                    api.s7.FieldSet.w(o2, o1);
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
                    o0 = ((api.s7.FieldSet$b) arg1).a();
                    api.s7.FieldSet.w(o0, arg2);
                case 8:
                    i0 = (arg2 instanceof api.s7.LazyField ? 1 : 0);
                    if (i0 == 0) { block = 10; continue; }
                case 9:
                    i0 = 1;
                    ((api.s7.FieldSet) self).c = i0;
                case 10:
                    o0 = ((api.s7.FieldSet) self).a;
                    ((api.s7.SmallSortedMap) o0).o(arg1, arg2);
                    return;
            }
        }
    }
}
