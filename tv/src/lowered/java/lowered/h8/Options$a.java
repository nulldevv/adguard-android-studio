package lowered.h8;

/** Options.kt (h8.j$a) */
public final class Options$a {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** <init>(Lkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        ((api.h8.Options$a) self).$init();
        return;
    }

    /** b(Lh8/j$a;JLh8/b;ILjava/util/List;IILjava/util/List;ILjava/lang/Object;)V */
    public static void b(Object arg1, long arg2, Object arg3, int arg4, Object arg5, int arg6, int arg7, Object arg8, int arg9, Object arg10) throws Throwable {
        Object o1 = null, o2 = null, o5 = null, o7 = null, o10 = null;
        int i0 = 0, i1 = 0, i6 = 0, i8 = 0, i9 = 0;
        long l0 = 0L, l3 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = arg9 & 1;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    l0 = 0L;
                    l3 = l0;
                    block = 3; continue;
                case 2:
                    l3 = arg2;
                case 3:
                    i0 = arg9 & 4;
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    i6 = i1;
                    block = 6; continue;
                case 5:
                    i6 = arg4;
                case 6:
                    i0 = arg9 & 16;
                    if (i0 == 0) { block = 8; continue; }
                case 7:
                    i8 = i1;
                    block = 9; continue;
                case 8:
                    i8 = arg6;
                case 9:
                    i0 = arg9 & 32;
                    if (i0 == 0) { block = 11; continue; }
                case 10:
                    i0 = ((api.java.util.List) arg5).size();
                    i9 = i0;
                    block = 12; continue;
                case 11:
                    i9 = arg7;
                case 12:
                    o2 = arg1;
                    o5 = arg3;
                    o7 = arg5;
                    o10 = arg8;
                    ((api.h8.Options$a) o2).a(l3, o5, i6, o7, i8, i9, o10);
                    return;
            }
        }
    }

    /** a(JLh8/b;ILjava/util/List;IILjava/util/List;)V */
    public static void a(Object self, long nodeOffset, Object node, int byteStringOffset, Object byteStrings, int fromIndex, int toIndex, Object indexes) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o14 = null, o15 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i11 = 0, i13 = 0, i15 = 0, i18 = 0;
        long l0 = 0L, l1 = 0L, l2 = 0L, l3 = 0L, l7 = 0L, l16 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o9 = self;
                    o10 = node;
                    i11 = byteStringOffset;
                    o12 = byteStrings;
                    i0 = fromIndex;
                    i13 = toIndex;
                    o14 = indexes;
                    o1 = "Failed requirement.";
                    if (i0 >= i13) { block = 48; continue; }
                case 1:
                    i2 = i0;
                case 2:
                    if (i2 >= i13) { block = 6; continue; }
                case 3:
                    o3 = ((api.java.util.List) o12).get(i2);
                    o3 = bridge.Runtime.cast(o3, api.h8.ByteString.class);
                    i3 = ((api.h8.ByteString) o3).getSize();
                    if (i3 < i11) { block = 5; continue; }
                case 4:
                    i2 = i2 + 1;
                    block = 2; continue;
                case 5:
                    o0 = api.java.lang.IllegalArgumentException.$allocate();
                    o1 = ((api.java.lang.Object) o1).$toString();
                    ((api.java.lang.IllegalArgumentException) o0).$init(o1);
                    throw (Throwable) o0;
                case 6:
                    o1 = ((api.java.util.List) byteStrings).get(fromIndex);
                    o1 = bridge.Runtime.cast(o1, api.h8.ByteString.class);
                    i2 = i13 + -1;
                    o2 = ((api.java.util.List) o12).get(i2);
                    o2 = bridge.Runtime.cast(o2, api.h8.ByteString.class);
                    i3 = ((api.h8.ByteString) o1).getSize();
                    i15 = -1;
                    if (i11 != i3) { block = 8; continue; }
                case 7:
                    o1 = ((api.java.util.List) o14).get(i0);
                    o1 = bridge.Runtime.cast(o1, api.java.lang.Number.class);
                    i1 = ((api.java.lang.Number) o1).intValue();
                    i0 = i0 + 1;
                    o3 = ((api.java.util.List) o12).get(i0);
                    o3 = bridge.Runtime.cast(o3, api.h8.ByteString.class);
                    i6 = i0;
                    i0 = i1;
                    o1 = o3;
                    block = 9; continue;
                case 8:
                    i6 = i0;
                    i0 = i15;
                case 9:
                    i3 = ((api.h8.ByteString) o1).g(i11);
                    i4 = ((api.h8.ByteString) o2).g(i11);
                    i5 = 2;
                    if (i3 == i4) { block = 35; continue; }
                case 10:
                    i1 = i6 + 1;
                    i2 = 1;
                case 11:
                    if (i1 >= i13) { block = 15; continue; }
                case 12:
                    i3 = i1 + -1;
                    o3 = ((api.java.util.List) o12).get(i3);
                    o3 = bridge.Runtime.cast(o3, api.h8.ByteString.class);
                    i3 = ((api.h8.ByteString) o3).g(i11);
                    o4 = ((api.java.util.List) o12).get(i1);
                    o4 = bridge.Runtime.cast(o4, api.h8.ByteString.class);
                    i4 = ((api.h8.ByteString) o4).g(i11);
                    if (i3 == i4) { block = 14; continue; }
                case 13:
                    i2 = i2 + 1;
                case 14:
                    i1 = i1 + 1;
                    block = 11; continue;
                case 15:
                    l3 = ((api.h8.Options$a) o9).getIntCount(o10);
                    l3 = nodeOffset + l3;
                    l7 = (long) i5;
                    l3 = l3 + l7;
                    i1 = i2 * 2;
                    l7 = (long) i1;
                    l16 = l3 + l7;
                    ((api.h8.Buffer) o10).Y0(i2);
                    ((api.h8.Buffer) o10).Y0(i0);
                    i0 = i6;
                case 16:
                    if (i0 >= i13) { block = 21; continue; }
                case 17:
                    o1 = ((api.java.util.List) o12).get(i0);
                    o1 = bridge.Runtime.cast(o1, api.h8.ByteString.class);
                    i1 = ((api.h8.ByteString) o1).g(i11);
                    if (i0 == i6) { block = 19; continue; }
                case 18:
                    i2 = i0 + -1;
                    o2 = ((api.java.util.List) o12).get(i2);
                    o2 = bridge.Runtime.cast(o2, api.h8.ByteString.class);
                    i2 = ((api.h8.ByteString) o2).g(i11);
                    if (i1 == i2) { block = 20; continue; }
                case 19:
                    i1 = i1 & 255;
                    ((api.h8.Buffer) o10).Y0(i1);
                case 20:
                    i0 = i0 + 1;
                    block = 16; continue;
                case 21:
                    o8 = api.h8.Buffer.$allocate();
                    ((api.h8.Buffer) o8).$init();
                case 22:
                    if (i6 >= i13) { block = 34; continue; }
                case 23:
                    o0 = ((api.java.util.List) o12).get(i6);
                    o0 = bridge.Runtime.cast(o0, api.h8.ByteString.class);
                    i0 = ((api.h8.ByteString) o0).g(i11);
                    i1 = i6 + 1;
                    i2 = i1;
                case 24:
                    if (i2 >= i13) { block = 28; continue; }
                case 25:
                    o3 = ((api.java.util.List) o12).get(i2);
                    o3 = bridge.Runtime.cast(o3, api.h8.ByteString.class);
                    i3 = ((api.h8.ByteString) o3).g(i11);
                    if (i0 == i3) { block = 27; continue; }
                case 26:
                    i7 = i2;
                    block = 29; continue;
                case 27:
                    i2 = i2 + 1;
                    block = 24; continue;
                case 28:
                    i7 = i13;
                case 29:
                    if (i1 != i7) { block = 32; continue; }
                case 30:
                    i0 = i11 + 1;
                    o1 = ((api.java.util.List) o12).get(i6);
                    o1 = bridge.Runtime.cast(o1, api.h8.ByteString.class);
                    i1 = ((api.h8.ByteString) o1).getSize();
                    if (i0 != i1) { block = 32; continue; }
                case 31:
                    o0 = ((api.java.util.List) o14).get(i6);
                    o0 = bridge.Runtime.cast(o0, api.java.lang.Number.class);
                    i0 = ((api.java.lang.Number) o0).intValue();
                    ((api.h8.Buffer) o10).Y0(i0);
                    i18 = i7;
                    o15 = o8;
                    block = 33; continue;
                case 32:
                    l0 = ((api.h8.Options$a) o9).getIntCount(o8);
                    l0 = l16 + l0;
                    i0 = (int) l0;
                    i0 = i0 * i15;
                    ((api.h8.Buffer) o10).Y0(i0);
                    i4 = i11 + 1;
                    o0 = self;
                    l1 = l16;
                    o3 = o8;
                    o5 = byteStrings;
                    i18 = i7;
                    o15 = o8;
                    o8 = indexes;
                    ((api.h8.Options$a) o0).a(l1, o3, i4, o5, i6, i7, o8);
                case 33:
                    o8 = o15;
                    i6 = i18;
                    i15 = -1;
                    block = 22; continue;
                case 34:
                    o15 = o8;
                    ((api.h8.Buffer) o10).C(o15);
                    block = 47; continue;
                case 35:
                    i3 = ((api.h8.ByteString) o1).getSize();
                    i4 = ((api.h8.ByteString) o2).getSize();
                    i3 = api.java.lang.Math.min(i3, i4);
                    i4 = 0;
                    o4 = null;
                    i7 = i11;
                case 36:
                    if (i7 >= i3) { block = 39; continue; }
                case 37:
                    i8 = ((api.h8.ByteString) o1).g(i7);
                    i15 = ((api.h8.ByteString) o2).g(i7);
                    if (i8 != i15) { block = 39; continue; }
                case 38:
                    i4 = i4 + 1;
                    i7 = i7 + 1;
                    block = 36; continue;
                case 39:
                    l2 = ((api.h8.Options$a) o9).getIntCount(o10);
                    l2 = nodeOffset + l2;
                    l7 = (long) i5;
                    l2 = l2 + l7;
                    l7 = (long) i4;
                    l2 = l2 + l7;
                    l7 = 1L;
                    l2 = l2 + l7;
                    i5 = -i4;
                    ((api.h8.Buffer) o10).Y0(i5);
                    ((api.h8.Buffer) o10).Y0(i0);
                    i4 = i4 + i11;
                case 40:
                    if (i11 >= i4) { block = 42; continue; }
                case 41:
                    i0 = ((api.h8.ByteString) o1).g(i11);
                    i0 = i0 & 255;
                    ((api.h8.Buffer) o10).Y0(i0);
                    i11 = i11 + 1;
                    block = 40; continue;
                case 42:
                    i0 = i6 + 1;
                    if (i0 != i13) { block = 46; continue; }
                case 43:
                    o0 = ((api.java.util.List) o12).get(i6);
                    o0 = bridge.Runtime.cast(o0, api.h8.ByteString.class);
                    i0 = ((api.h8.ByteString) o0).getSize();
                    if (i4 != i0) { block = 45; continue; }
                case 44:
                    o0 = ((api.java.util.List) o14).get(i6);
                    o0 = bridge.Runtime.cast(o0, api.java.lang.Number.class);
                    i0 = ((api.java.lang.Number) o0).intValue();
                    ((api.h8.Buffer) o10).Y0(i0);
                    block = 47; continue;
                case 45:
                    o0 = api.java.lang.IllegalStateException.$allocate();
                    o1 = "Check failed.";
                    o1 = ((api.java.lang.Object) o1).$toString();
                    ((api.java.lang.IllegalStateException) o0).$init(o1);
                    throw (Throwable) o0;
                case 46:
                    o11 = api.h8.Buffer.$allocate();
                    ((api.h8.Buffer) o11).$init();
                    l0 = ((api.h8.Options$a) o9).getIntCount(o11);
                    l0 = l0 + l2;
                    i0 = (int) l0;
                    i1 = -1;
                    i0 = i0 * i1;
                    ((api.h8.Buffer) o10).Y0(i0);
                    o0 = self;
                    l1 = l2;
                    o3 = o11;
                    o5 = byteStrings;
                    i7 = toIndex;
                    o8 = indexes;
                    ((api.h8.Options$a) o0).a(l1, o3, i4, o5, i6, i7, o8);
                    ((api.h8.Buffer) o10).C(o11);
                case 47:
                    return;
                case 48:
                    o0 = api.java.lang.IllegalArgumentException.$allocate();
                    o1 = ((api.java.lang.Object) o1).$toString();
                    ((api.java.lang.IllegalArgumentException) o0).$init(o1);
                    throw (Throwable) o0;
            }
        }
    }

    /** c(Lh8/b;)J */
    public static long getIntCount(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        long l0 = 0L, l2 = 0L;
        l0 = ((api.h8.Buffer) arg1).getSize();
        iA1 = 4;
        l2 = (long) iA1;
        l0 = l0 / l2;
        return l0;
    }

    /** d([Lh8/e;)Lh8/j; */
    public static Object d(Object self, Object byteStrings) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o15 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, i14 = 0, i15 = 0;
        long l5 = 0L, l6 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = byteStrings;
                    o1 = "byteStrings";
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
                    i1 = java.lang.reflect.Array.getLength(o0);
                    i2 = 0;
                    o2 = null;
                    i3 = -1;
                    i4 = 0;
                    o4 = null;
                    if (i1 != 0) { block = 2; continue; }
                case 1:
                    o0 = api.h8.Options.$allocate();
                    o1 = new api.h8.ByteString[i4];
                    o3 = new int[] {i4, i3};
                    ((api.h8.Options) o0).$init(o1, o3, o2);
                    return o0;
                case 2:
                    o1 = api.n6.i.D0(byteStrings);
                    api.n6.q.A(o1);
                    o5 = api.java.util.ArrayList.$allocate();
                    i6 = java.lang.reflect.Array.getLength(o0);
                    ((api.java.util.ArrayList) o5).$init(i6);
                    i6 = java.lang.reflect.Array.getLength(o0);
                    i7 = i4;
                case 3:
                    if (i7 >= i6) { block = 5; continue; }
                case 4:
                    o8 = ((Object[]) o0)[i7];
                    o8 = api.java.lang.Integer.valueOf(i3);
                    ((api.java.util.Collection) o5).add(o8);
                    i7 = i7 + 1;
                    block = 3; continue;
                case 5:
                    o3 = new api.java.lang.Integer[i4];
                    o3 = ((api.java.util.Collection) o5).toArray(o3);
                    o3 = bridge.Runtime.cast(o3, api.java.lang.Integer[].class);
                    i5 = java.lang.reflect.Array.getLength(o3);
                    o3 = api.java.util.Arrays.copyOf$2(o3, i5);
                    o13 = api.n6.q.s(o3);
                    i3 = java.lang.reflect.Array.getLength(o0);
                    i11 = i4;
                    i12 = i11;
                case 6:
                    if (i11 >= i3) { block = 8; continue; }
                case 7:
                    o6 = ((Object[]) o0)[i11];
                    i14 = i12 + 1;
                    i9 = 6;
                    i10 = 0;
                    o10 = null;
                    i7 = 0;
                    o7 = null;
                    i8 = 0;
                    o8 = null;
                    o5 = o1;
                    i5 = api.n6.q.l(o5, o6, i7, i8, i9, o10);
                    o6 = api.java.lang.Integer.valueOf(i12);
                    ((api.java.util.List) o13).set(i5, o6);
                    i11 = i11 + 1;
                    i12 = i14;
                    block = 6; continue;
                case 8:
                    o3 = ((api.java.util.List) o1).get(i4);
                    o3 = bridge.Runtime.cast(o3, api.h8.ByteString.class);
                    i3 = ((api.h8.ByteString) o3).getSize();
                    if (i3 <= 0) { block = 24; continue; }
                case 9:
                    i3 = i4;
                case 10:
                    i5 = ((api.java.util.List) o1).size();
                    if (i3 >= i5) { block = 20; continue; }
                case 11:
                    o5 = ((api.java.util.List) o1).get(i3);
                    o5 = bridge.Runtime.cast(o5, api.h8.ByteString.class);
                    i6 = i3 + 1;
                    i7 = i6;
                case 12:
                    i8 = ((api.java.util.List) o1).size();
                    if (i7 >= i8) { block = 19; continue; }
                case 13:
                    o8 = ((api.java.util.List) o1).get(i7);
                    o8 = bridge.Runtime.cast(o8, api.h8.ByteString.class);
                    i9 = ((api.h8.ByteString) o8).v(o5);
                    if (i9 == 0) { block = 19; continue; }
                case 14:
                    i9 = ((api.h8.ByteString) o8).getSize();
                    i10 = ((api.h8.ByteString) o5).getSize();
                    if (i9 == i10) { block = 18; continue; }
                case 15:
                    o8 = ((api.java.util.List) o13).get(i7);
                    o8 = bridge.Runtime.cast(o8, api.java.lang.Number.class);
                    i8 = ((api.java.lang.Number) o8).intValue();
                    o9 = ((api.java.util.List) o13).get(i3);
                    o9 = bridge.Runtime.cast(o9, api.java.lang.Number.class);
                    i9 = ((api.java.lang.Number) o9).intValue();
                    if (i8 <= i9) { block = 17; continue; }
                case 16:
                    ((api.java.util.List) o1).remove(i7);
                    ((api.java.util.List) o13).remove(i7);
                    block = 12; continue;
                case 17:
                    i7 = i7 + 1;
                    block = 12; continue;
                case 18:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "duplicate option: ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append$2(o8);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    o1 = api.java.lang.IllegalArgumentException.$allocate();
                    o0 = ((api.java.lang.Object) o0).$toString();
                    ((api.java.lang.IllegalArgumentException) o1).$init(o0);
                    throw (Throwable) o1;
                case 19:
                    i3 = i6;
                    block = 10; continue;
                case 20:
                    o3 = api.h8.Buffer.$allocate();
                    ((api.h8.Buffer) o3).$init();
                    i14 = 53;
                    i15 = 0;
                    o15 = null;
                    l6 = 0L;
                    i9 = 0;
                    o9 = null;
                    i11 = 0;
                    o11 = null;
                    i12 = 0;
                    o12 = null;
                    o5 = self;
                    o8 = o3;
                    o10 = o1;
                    api.h8.Options$a.b(o5, l6, o8, i9, o10, i11, i12, o13, i14, o15);
                    o1 = self;
                    l5 = ((api.h8.Options$a) o1).getIntCount(o3);
                    i5 = (int) l5;
                    o5 = new int[i5];
                case 21:
                    i6 = ((api.h8.Buffer) o3).G();
                    if (i6 != 0) { block = 23; continue; }
                case 22:
                    i6 = i4 + 1;
                    i7 = ((api.h8.Buffer) o3).L0();
                    ((int[]) o5)[i4] = i7;
                    i4 = i6;
                    block = 21; continue;
                case 23:
                    o3 = api.h8.Options.$allocate();
                    i4 = java.lang.reflect.Array.getLength(o0);
                    o0 = api.java.util.Arrays.copyOf$2(o0, i4);
                    o4 = "copyOf(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(o0, o4);
                    o0 = bridge.Runtime.cast(o0, api.h8.ByteString[].class);
                    ((api.h8.Options) o3).$init(o0, o5, o2);
                    return o3;
                case 24:
                    o1 = self;
                    o0 = api.java.lang.IllegalArgumentException.$allocate();
                    o2 = "the empty byte string is not a supported option";
                    o2 = ((api.java.lang.Object) o2).$toString();
                    ((api.java.lang.IllegalArgumentException) o0).$init(o2);
                    throw (Throwable) o0;
            }
        }
    }
}
