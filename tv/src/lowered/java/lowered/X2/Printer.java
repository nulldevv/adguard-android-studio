package lowered.X2;

/** Printer.kt (X2.c) */
public final class Printer {
    /** LX2/c$a; */
    public static Object f;
    public String title;
    /** LX2/c$d; */
    public Object titleGravity;
    /** LX2/c$c; */
    public Object table;
    public int columnStartOffset;
    public int columnEndOffset;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.X2.Printer$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.X2.Printer$a) o0).$init(o1);
        api.X2.Printer.f = o0;
        return;
    }

    /** <init>(Ljava/lang/String;LX2/c$d;LX2/c$c;II)V */
    public static void initialize(Object self, Object title, Object titleGravity, Object table, int columnStartOffset, int columnEndOffset) throws Throwable {
        Object o0 = null;
        o0 = "titleGravity";
        api.kotlin.jvm.internal.Intrinsics.f(titleGravity, o0);
        o0 = "table";
        api.kotlin.jvm.internal.Intrinsics.f(table, o0);
        ((api.java.lang.Object) self).$init();
        ((api.X2.Printer) self).title = title;
        ((api.X2.Printer) self).titleGravity = titleGravity;
        ((api.X2.Printer) self).table = table;
        ((api.X2.Printer) self).columnStartOffset = columnStartOffset;
        ((api.X2.Printer) self).columnEndOffset = columnEndOffset;
        return;
    }

    /** c(LX2/c;ICILjava/lang/Object;)Ljava/lang/String; */
    public static Object c(Object arg1, int arg2, int arg3, int arg4, Object arg5) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg4 = arg4 & 2;
                    if (arg4 == 0) { block = 2; continue; }
                case 1:
                    arg3 = 8211;
                case 2:
                    arg1 = ((api.X2.Printer) arg1).b(arg2, arg3);
                    return arg1;
            }
        }
    }

    /** a()I */
    public static int a(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.X2.Printer) self).table;
                    o0 = ((api.X2.Printer$c) o0).b();
                    o1 = api.java.util.ArrayList.$allocate();
                    i2 = ((api.java.util.Map) o0).size();
                    ((api.java.util.ArrayList) o1).$init(i2);
                    o0 = ((api.java.util.Map) o0).entrySet();
                    o0 = ((api.java.util.Set) o0).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 3; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o2 = bridge.Runtime.cast(o2, api.java.util.Map$Entry.class);
                    o2 = ((api.java.util.Map$Entry) o2).getValue();
                    o2 = bridge.Runtime.cast(o2, api.java.lang.Number.class);
                    i2 = ((api.java.lang.Number) o2).intValue();
                    o2 = api.java.lang.Integer.valueOf(i2);
                    ((api.java.util.Collection) o1).add(o2);
                    block = 1; continue;
                case 3:
                    i0 = api.n6.q.T0(o1);
                    o1 = ((api.X2.Printer) self).table;
                    o1 = ((api.X2.Printer$c) o1).a();
                    i2 = ((api.java.util.Collection) o1).isEmpty();
                    i2 = i2 ^ 1;
                    if (i2 == 0) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    i1 = 0;
                    o1 = null;
                case 6:
                    i2 = 0;
                    o2 = null;
                    if (o1 == null) { block = 8; continue; }
                case 7:
                    i1 = ((api.java.util.List) o1).size();
                    i1 = i1 + -1;
                    block = 9; continue;
                case 8:
                    i1 = i2;
                case 9:
                    i0 = i0 + i1;
                    o1 = ((api.X2.Printer) self).title;
                    if (o1 == null) { block = 11; continue; }
                case 10:
                    i2 = ((api.java.lang.String) o1).length();
                case 11:
                    i1 = ((api.X2.Printer) self).columnStartOffset;
                    i2 = i2 + i1;
                    i1 = ((api.X2.Printer) self).columnEndOffset;
                    i2 = i2 + i1;
                    i0 = api.java.lang.Math.max(i0, i2);
                    return i0;
            }
        }
    }

    /** b(IC)Ljava/lang/String; */
    public static Object b(Object self, int size, int border) throws Throwable {
        Object o0 = null, o2 = null, oA1 = null, oA2 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    i1 = 43;
                    ((api.java.lang.StringBuilder) o0).append$2(i1);
                    i2 = 0;
                    o2 = null;
                case 1:
                    if (i2 >= size) { block = 3; continue; }
                case 2:
                    ((api.java.lang.StringBuilder) o0).append$2(border);
                    i2 = i2 + 1;
                    block = 1; continue;
                case 3:
                    ((api.java.lang.StringBuilder) o0).append$2(i1);
                    oA1 = ((api.java.lang.StringBuilder) o0).$toString();
                    oA2 = "toString(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(oA1, oA2);
                    return oA1;
            }
        }
    }

    /** d(ILjava/lang/String;LX2/c$d;I)Ljava/lang/String; */
    public static Object d(Object self, int width, Object text, Object gravity, int columnStartOffset) throws Throwable {
        Object o0 = null, oA1 = null;
        int i1 = 0;
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        i1 = 124;
        ((api.java.lang.StringBuilder) o0).append$2(i1);
        oA1 = ((api.X2.Printer) self).g(width, text, gravity, columnStartOffset);
        ((api.java.lang.StringBuilder) o0).append(oA1);
        ((api.java.lang.StringBuilder) o0).append$2(i1);
        oA1 = ((api.java.lang.StringBuilder) o0).$toString();
        text = "toString(...)";
        api.kotlin.jvm.internal.Intrinsics.e(oA1, text);
        return oA1;
    }

    /** e(ILjava/util/List;)Ljava/lang/String; */
    public static Object e(Object self, int width, Object rows) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, oA1 = null;
        int i1 = 0, i3 = 0, i4 = 0, i5 = 0, i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    i1 = 124;
                    ((api.java.lang.StringBuilder) o0).append$2(i1);
                    o2 = ((api.java.util.Collection) rows).iterator();
                    i3 = 0;
                    o3 = null;
                case 1:
                    i4 = ((api.java.util.Iterator) o2).hasNext();
                    if (i4 == 0) { block = 6; continue; }
                case 2:
                    o4 = ((api.java.util.Iterator) o2).next();
                    o4 = bridge.Runtime.cast(o4, api.m6.Tuples$n.class);
                    i5 = ((api.java.util.List) rows).size();
                    i5 = i5 + -1;
                    if (i3 == i5) { block = 4; continue; }
                case 3:
                    o5 = ((api.m6.Tuples$n) o4).d();
                    o5 = bridge.Runtime.cast(o5, api.java.lang.Number.class);
                    i5 = ((api.java.lang.Number) o5).intValue();
                    block = 5; continue;
                case 4:
                    i5 = ((api.java.lang.StringBuilder) o0).length();
                    i5 = width - i5;
                    i5 = i5 + 1;
                case 5:
                    o4 = ((api.m6.Tuples$n) o4).c();
                    o4 = bridge.Runtime.cast(o4, api.java.lang.String.class);
                    o6 = api.X2.Printer$d.Start;
                    i7 = ((api.X2.Printer) self).columnStartOffset;
                    o4 = ((api.X2.Printer) self).g(i5, o4, o6, i7);
                    ((api.java.lang.StringBuilder) o0).append(o4);
                    ((api.java.lang.StringBuilder) o0).append$2(i1);
                    i3 = i3 + 1;
                    block = 1; continue;
                case 6:
                    oA1 = ((api.java.lang.StringBuilder) o0).$toString();
                    rows = "toString(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(oA1, rows);
                    return oA1;
            }
        }
    }

    /** f()Ljava/lang/String; */
    public static Object f(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null;
        int i1 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0, i14 = 0, i15 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    i1 = ((api.X2.Printer) self).a();
                    o2 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o2).$init();
                    o3 = "\n";
                    ((api.java.util.ArrayList) o2).add(o3);
                    i3 = 61;
                    o4 = ((api.X2.Printer) o0).b(i1, i3);
                    ((api.java.util.ArrayList) o2).add(o4);
                    o4 = ((api.X2.Printer) o0).title;
                    i5 = 0;
                    o5 = null;
                    i6 = 2;
                    i7 = 0;
                    o7 = null;
                    if (o4 == null) { block = 5; continue; }
                case 1:
                    o8 = ((api.X2.Printer) o0).titleGravity;
                    o9 = api.X2.Printer$d.Center;
                    if (o8 != o9) { block = 3; continue; }
                case 2:
                    i9 = i7;
                    block = 4; continue;
                case 3:
                    i9 = ((api.X2.Printer) o0).columnStartOffset;
                case 4:
                    o4 = ((api.X2.Printer) o0).d(i1, o4, o8, i9);
                    ((api.java.util.ArrayList) o2).add(o4);
                    o4 = ((api.X2.Printer) o0).table;
                    o4 = ((api.X2.Printer$c) o4).c();
                    api.n6.q.o0(o4);
                    o4 = api.X2.Printer.c(o0, i1, i7, i6, o5);
                    ((api.java.util.ArrayList) o2).add(o4);
                case 5:
                    o4 = ((api.X2.Printer) o0).table;
                    o4 = ((api.X2.Printer$c) o4).a();
                    o4 = api.A2.CollectionExtensions.b(o4);
                    o4 = bridge.Runtime.cast(o4, api.java.util.List.class);
                    i8 = -1;
                    i9 = 10;
                    if (o4 == null) { block = 15; continue; }
                case 6:
                    o4 = ((api.X2.Printer) o0).table;
                    o4 = ((api.X2.Printer$c) o4).a();
                    o10 = api.java.util.ArrayList.$allocate();
                    i11 = api.n6.q.x(o4, i9);
                    ((api.java.util.ArrayList) o10).$init(i11);
                    o4 = ((api.java.lang.Iterable) o4).iterator();
                    i11 = i7;
                case 7:
                    i12 = ((api.java.util.Iterator) o4).hasNext();
                    if (i12 == 0) { block = 14; continue; }
                case 8:
                    o12 = ((api.java.util.Iterator) o4).next();
                    i13 = i11 + 1;
                    if (i11 >= 0) { block = 10; continue; }
                case 9:
                    api.n6.q.w();
                case 10:
                    o12 = bridge.Runtime.cast(o12, api.java.lang.String.class);
                    o14 = ((api.X2.Printer) o0).table;
                    o14 = ((api.X2.Printer$c) o14).b();
                    o11 = api.java.lang.Integer.valueOf(i11);
                    o11 = ((api.java.util.Map) o14).get(o11);
                    o11 = bridge.Runtime.cast(o11, api.java.lang.Integer.class);
                    if (o11 == null) { block = 12; continue; }
                case 11:
                    i11 = ((api.java.lang.Integer) o11).intValue();
                    block = 13; continue;
                case 12:
                    i11 = i8;
                case 13:
                    o11 = api.java.lang.Integer.valueOf(i11);
                    o11 = api.m6.Tuples$t.a(o12, o11);
                    ((api.java.util.Collection) o10).add(o11);
                    i11 = i13;
                    block = 7; continue;
                case 14:
                    o4 = ((api.X2.Printer) o0).e(i1, o10);
                    ((api.java.util.ArrayList) o2).add(o4);
                    o4 = ((api.X2.Printer) o0).table;
                    o4 = ((api.X2.Printer$c) o4).c();
                    api.n6.q.o0(o4);
                    o4 = api.X2.Printer.c(o0, i1, i7, i6, o5);
                    ((api.java.util.ArrayList) o2).add(o4);
                case 15:
                    o4 = ((api.X2.Printer) o0).table;
                    o4 = ((api.X2.Printer$c) o4).c();
                    o4 = api.A2.CollectionExtensions.b(o4);
                    o4 = bridge.Runtime.cast(o4, api.java.util.List.class);
                    if (o4 == null) { block = 31; continue; }
                case 16:
                    o4 = ((api.java.util.Collection) o4).iterator();
                    i10 = i7;
                case 17:
                    i11 = ((api.java.util.Iterator) o4).hasNext();
                    if (i11 == 0) { block = 31; continue; }
                case 18:
                    o11 = ((api.java.util.Iterator) o4).next();
                    o11 = bridge.Runtime.cast(o11, api.X2.Printer$b.class);
                    i12 = (o11 instanceof api.X2.Printer$b$a ? 1 : 0);
                    if (i12 == 0) { block = 30; continue; }
                case 19:
                    o12 = ((api.X2.Printer) o0).table;
                    o12 = ((api.X2.Printer$c) o12).c();
                    i13 = i10 + -1;
                    api.A2.ListExtensions.a(o12, i13);
                    if (i10 == 0) { block = 21; continue; }
                case 20:
                    o12 = api.X2.Printer.c(o0, i1, i7, i6, o5);
                    ((api.java.util.ArrayList) o2).add(o12);
                case 21:
                    o11 = bridge.Runtime.cast(o11, api.X2.Printer$b$a.class);
                    o11 = ((api.X2.Printer$b$a) o11).a();
                    o12 = api.java.util.ArrayList.$allocate();
                    i13 = api.n6.q.x(o11, i9);
                    ((api.java.util.ArrayList) o12).$init(i13);
                    o11 = ((api.java.lang.Iterable) o11).iterator();
                    i13 = i7;
                case 22:
                    i14 = ((api.java.util.Iterator) o11).hasNext();
                    if (i14 == 0) { block = 29; continue; }
                case 23:
                    o14 = ((api.java.util.Iterator) o11).next();
                    i15 = i13 + 1;
                    if (i13 >= 0) { block = 25; continue; }
                case 24:
                    api.n6.q.w();
                case 25:
                    o14 = bridge.Runtime.cast(o14, api.java.lang.String.class);
                    o5 = ((api.X2.Printer) o0).table;
                    o5 = ((api.X2.Printer$c) o5).b();
                    o13 = api.java.lang.Integer.valueOf(i13);
                    o5 = ((api.java.util.Map) o5).get(o13);
                    o5 = bridge.Runtime.cast(o5, api.java.lang.Integer.class);
                    if (o5 == null) { block = 27; continue; }
                case 26:
                    i5 = ((api.java.lang.Integer) o5).intValue();
                    block = 28; continue;
                case 27:
                    i5 = i8;
                case 28:
                    o5 = api.java.lang.Integer.valueOf(i5);
                    o5 = api.m6.Tuples$t.a(o14, o5);
                    ((api.java.util.Collection) o12).add(o5);
                    i13 = i15;
                    i5 = 0;
                    o5 = null;
                    block = 22; continue;
                case 29:
                    o5 = ((api.X2.Printer) o0).e(i1, o12);
                    ((api.java.util.ArrayList) o2).add(o5);
                case 30:
                    i10 = i10 + 1;
                    i5 = 0;
                    o5 = null;
                    block = 17; continue;
                case 31:
                    o4 = ((api.X2.Printer) o0).table;
                    o4 = ((api.X2.Printer$c) o4).c();
                    api.n6.q.z0(o4);
                    o1 = ((api.X2.Printer) o0).b(i1, i3);
                    ((api.java.util.ArrayList) o2).add(o1);
                    i9 = 62;
                    i10 = 0;
                    o10 = null;
                    o3 = "\n";
                    i4 = 0;
                    o4 = null;
                    i5 = 0;
                    o5 = null;
                    i6 = 0;
                    o6 = null;
                    i7 = 0;
                    o7 = null;
                    i8 = 0;
                    o8 = null;
                    o1 = api.n6.q.v0(o2, o3, o4, o5, i6, o7, o8, i9, o10);
                    return o1;
            }
        }
    }

    /** g(ILjava/lang/String;LX2/c$d;I)Ljava/lang/String; */
    public static Object g(Object self, int width, Object text, Object gravity, int columnStartOffset) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA1 = null;
        int i1 = 0, i2 = 0, i3 = 0, iA2 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = api.X2.Printer$e.a;
                    iA3 = ((api.java.lang.Enum) gravity).ordinal();
                    iA3 = ((int[]) o1)[iA3];
                    i1 = 32;
                    i2 = 0;
                    o2 = null;
                    i3 = 1;
                    if (iA3 == i3) { block = 11; continue; }
                case 1:
                    columnStartOffset = 2;
                    if (iA3 == columnStartOffset) { block = 3; continue; }
                case 2:
                    block = 17; continue;
                case 3:
                    iA3 = ((api.java.lang.String) text).length();
                    width = width - iA3;
                    iA3 = width / 2;
                    width = width % columnStartOffset;
                    if (width != 0) { block = 5; continue; }
                case 4:
                    i3 = i2;
                case 5:
                    i3 = i3 + iA3;
                    width = i2;
                case 6:
                    if (width >= iA3) { block = 8; continue; }
                case 7:
                    ((api.java.lang.StringBuilder) o0).append$2(i1);
                    width = width + 1;
                    block = 6; continue;
                case 8:
                    ((api.java.lang.StringBuilder) o0).append(text);
                case 9:
                    if (i2 >= i3) { block = 17; continue; }
                case 10:
                    ((api.java.lang.StringBuilder) o0).append$2(i1);
                    i2 = i2 + 1;
                    block = 9; continue;
                case 11:
                    iA3 = i2;
                case 12:
                    if (iA3 >= columnStartOffset) { block = 14; continue; }
                case 13:
                    ((api.java.lang.StringBuilder) o0).append$2(i1);
                    iA3 = iA3 + 1;
                    block = 12; continue;
                case 14:
                    ((api.java.lang.StringBuilder) o0).append(text);
                    iA2 = ((api.java.lang.String) text).length();
                    width = width - iA2;
                    width = width - columnStartOffset;
                case 15:
                    if (i2 >= width) { block = 17; continue; }
                case 16:
                    ((api.java.lang.StringBuilder) o0).append$2(i1);
                    i2 = i2 + 1;
                    block = 15; continue;
                case 17:
                    oA1 = ((api.java.lang.StringBuilder) o0).$toString();
                    text = "toString(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(oA1, text);
                    return oA1;
            }
        }
    }
}
