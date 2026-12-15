package lowered.androidx.room;

/** AmbiguousColumnResolver.kt (androidx.room.AmbiguousColumnResolver) */
public final class AmbiguousColumnResolver {
    /** Landroidx/room/AmbiguousColumnResolver; */
    public static Object INSTANCE;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.androidx.room.AmbiguousColumnResolver.$allocate();
        ((api.androidx.room.AmbiguousColumnResolver) o0).$init();
        api.androidx.room.AmbiguousColumnResolver.INSTANCE = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** dfs(Ljava/util/List;Ljava/util/List;ILkotlin/jvm/functions/Function1;)V */
    public static void dfs(Object self, Object content, Object current, int depth, Object arg4) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.util.List) content).size();
                    if (depth != i0) { block = 2; continue; }
                case 1:
                    content = api.n6.q.Z0(current);
                    ((api.kotlin.jvm.functions.Function1) arg4).invoke(content);
                    return;
                case 2:
                    o0 = ((api.java.util.List) content).get(depth);
                    o0 = bridge.Runtime.cast(o0, api.java.lang.Iterable.class);
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 3:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 5; continue; }
                case 4:
                    o1 = ((api.java.util.Iterator) o0).next();
                    ((api.java.util.List) current).add(o1);
                    o1 = api.androidx.room.AmbiguousColumnResolver.INSTANCE;
                    i2 = depth + 1;
                    ((api.androidx.room.AmbiguousColumnResolver) o1).dfs(content, current, i2, arg4);
                    api.n6.q.L(current);
                    block = 3; continue;
                case 5:
                    return;
            }
        }
    }

    /** dfs$default(Landroidx/room/AmbiguousColumnResolver;Ljava/util/List;Ljava/util/List;ILkotlin/jvm/functions/Function1;ILjava/lang/Object;)V */
    public static void dfs$default(Object arg1, Object arg2, Object arg3, int arg4, Object arg5, int arg6, Object arg7) throws Throwable {
        Object oA3 = null;
        int iA6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA6 = arg6 & 2;
                    if (iA6 == 0) { block = 2; continue; }
                case 1:
                    arg3 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) arg3).$init();
                case 2:
                    arg6 = arg6 & 4;
                    if (arg6 == 0) { block = 4; continue; }
                case 3:
                    arg4 = 0;
                    oA3 = null;
                case 4:
                    ((api.androidx.room.AmbiguousColumnResolver) arg1).dfs(arg2, arg3, arg4, arg5);
                    return;
            }
        }
    }

    /** rabinKarpSearch(Ljava/util/List;[Ljava/lang/String;LB6/o;)V */
    public static void rabinKarpSearch(Object self, Object content, Object pattern, Object onHashMatch) throws Throwable {
        Object o0 = null, o1 = null, o4 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = java.lang.reflect.Array.getLength(pattern);
                    i1 = 0;
                    o1 = null;
                    i2 = i1;
                    i3 = i2;
                case 1:
                    if (i2 >= i0) { block = 3; continue; }
                case 2:
                    o4 = ((Object[]) pattern)[i2];
                    i4 = ((api.java.lang.String) o4).$hashCode();
                    i3 = i3 + i4;
                    i2 = i2 + 1;
                    block = 1; continue;
                case 3:
                    iA2 = java.lang.reflect.Array.getLength(pattern);
                    o0 = ((api.java.util.List) content).subList(i1, iA2);
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                    i2 = i1;
                case 4:
                    i4 = ((api.java.util.Iterator) o0).hasNext();
                    if (i4 == 0) { block = 6; continue; }
                case 5:
                    o4 = ((api.java.util.Iterator) o0).next();
                    o4 = bridge.Runtime.cast(o4, api.androidx.room.AmbiguousColumnResolver$ResultColumn.class);
                    o4 = ((api.androidx.room.AmbiguousColumnResolver$ResultColumn) o4).getName();
                    i4 = ((api.java.lang.String) o4).$hashCode();
                    i2 = i2 + i4;
                    block = 4; continue;
                case 6:
                    if (i3 != i2) { block = 8; continue; }
                case 7:
                    o0 = api.java.lang.Integer.valueOf(i1);
                    o4 = api.java.lang.Integer.valueOf(iA2);
                    o5 = ((api.java.util.List) content).subList(i1, iA2);
                    ((api.B6.Functions$o) onHashMatch).invoke(o0, o4, o5);
                case 8:
                    i0 = i1 + 1;
                    i4 = iA2 + 1;
                    i5 = ((api.java.util.List) content).size();
                    if (i4 <= i5) { block = 10; continue; }
                case 9:
                    return;
                case 10:
                    o1 = ((api.java.util.List) content).get(i1);
                    o1 = bridge.Runtime.cast(o1, api.androidx.room.AmbiguousColumnResolver$ResultColumn.class);
                    o1 = ((api.androidx.room.AmbiguousColumnResolver$ResultColumn) o1).getName();
                    i1 = ((api.java.lang.String) o1).$hashCode();
                    i2 = i2 - i1;
                    pattern = ((api.java.util.List) content).get(iA2);
                    pattern = bridge.Runtime.cast(pattern, api.androidx.room.AmbiguousColumnResolver$ResultColumn.class);
                    pattern = ((api.androidx.room.AmbiguousColumnResolver$ResultColumn) pattern).getName();
                    iA2 = ((api.java.lang.String) pattern).$hashCode();
                    i2 = i2 + iA2;
                    i1 = i0;
                    iA2 = i4;
                    block = 6; continue;
            }
        }
    }

    /** resolve([Ljava/lang/String;[[Ljava/lang/String;)[[I */
    public static Object resolve(Object resultColumns, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null, o17 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i13 = 0, i14 = 0, i16 = 0, i17 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = resultColumns;
                    o1 = arg2;
                    o2 = "resultColumns";
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o2);
                    o2 = "mappings";
                    api.kotlin.jvm.internal.Intrinsics.f(o1, o2);
                    i2 = java.lang.reflect.Array.getLength(o0);
                    i3 = 0;
                    o3 = null;
                    i4 = i3;
                case 1:
                    o5 = "this as java.lang.String).toLowerCase(locale)";
                    o6 = "US";
                    i7 = 1;
                    if (i4 >= i2) { block = 6; continue; }
                case 2:
                    o8 = ((Object[]) o0)[i4];
                    i9 = ((api.java.lang.String) o8).charAt(i3);
                    i10 = 96;
                    if (i9 != i10) { block = 5; continue; }
                case 3:
                    i9 = ((api.java.lang.String) o8).length();
                    i9 = i9 - i7;
                    i9 = ((api.java.lang.String) o8).charAt(i9);
                    if (i9 != i10) { block = 5; continue; }
                case 4:
                    i9 = ((api.java.lang.String) o8).length();
                    i9 = i9 - i7;
                    o8 = ((api.java.lang.String) o8).substring(i7, i9);
                    o7 = "this as java.lang.String\u2026ing(startIndex, endIndex)";
                    api.kotlin.jvm.internal.Intrinsics.e(o8, o7);
                case 5:
                    o7 = api.java.util.Locale.US;
                    api.kotlin.jvm.internal.Intrinsics.e(o7, o6);
                    o6 = ((api.java.lang.String) o8).toLowerCase(o7);
                    api.kotlin.jvm.internal.Intrinsics.e(o6, o5);
                    ((Object[]) o0)[i4] = o6;
                    i4 = i4 + 1;
                    block = 1; continue;
                case 6:
                    i2 = java.lang.reflect.Array.getLength(o1);
                    i4 = i3;
                case 7:
                    if (i4 >= i2) { block = 12; continue; }
                case 8:
                    o8 = ((Object[]) o1)[i4];
                    i8 = java.lang.reflect.Array.getLength(o8);
                    i9 = i3;
                case 9:
                    if (i9 >= i8) { block = 11; continue; }
                case 10:
                    o10 = ((Object[]) o1)[i4];
                    o11 = ((Object[]) o10)[i9];
                    o12 = api.java.util.Locale.US;
                    api.kotlin.jvm.internal.Intrinsics.e(o12, o6);
                    o11 = ((api.java.lang.String) o11).toLowerCase(o12);
                    api.kotlin.jvm.internal.Intrinsics.e(o11, o5);
                    ((Object[]) o10)[i9] = o11;
                    i9 = i9 + 1;
                    block = 9; continue;
                case 11:
                    i4 = i4 + 1;
                    block = 7; continue;
                case 12:
                    o2 = api.n6.V.b();
                    i4 = java.lang.reflect.Array.getLength(o1);
                    i5 = i3;
                case 13:
                    if (i5 >= i4) { block = 15; continue; }
                case 14:
                    o6 = ((Object[]) o1)[i5];
                    api.n6.q.D(o2, o6);
                    i5 = i5 + 1;
                    block = 13; continue;
                case 15:
                    o2 = api.n6.V.a(o2);
                    o4 = api.n6.q.c();
                    i5 = java.lang.reflect.Array.getLength(o0);
                    i6 = i3;
                    i8 = i6;
                case 16:
                    if (i6 >= i5) { block = 20; continue; }
                case 17:
                    o9 = ((Object[]) o0)[i6];
                    i10 = i8 + 1;
                    i11 = ((api.java.util.Set) o2).contains(o9);
                    if (i11 == 0) { block = 19; continue; }
                case 18:
                    o11 = api.androidx.room.AmbiguousColumnResolver$ResultColumn.$allocate();
                    ((api.androidx.room.AmbiguousColumnResolver$ResultColumn) o11).$init(o9, i8);
                    ((api.java.util.List) o4).add(o11);
                case 19:
                    i6 = i6 + 1;
                    i8 = i10;
                    block = 16; continue;
                case 20:
                    o0 = api.n6.q.a(o4);
                    i2 = java.lang.reflect.Array.getLength(o1);
                    o9 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o9).$init(i2);
                    i4 = i3;
                case 21:
                    if (i4 >= i2) { block = 23; continue; }
                case 22:
                    o5 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o5).$init();
                    ((api.java.util.ArrayList) o9).add(o5);
                    i4 = i4 + 1;
                    block = 21; continue;
                case 23:
                    i2 = java.lang.reflect.Array.getLength(o1);
                    i4 = i3;
                    i5 = i4;
                case 24:
                    if (i4 >= i2) { block = 38; continue; }
                case 25:
                    o6 = ((Object[]) o1)[i4];
                    i8 = i5 + 1;
                    o10 = api.androidx.room.AmbiguousColumnResolver.INSTANCE;
                    o11 = api.androidx.room.AmbiguousColumnResolver$resolve$1$1.$allocate();
                    ((api.androidx.room.AmbiguousColumnResolver$resolve$1$1) o11).$init(o6, o9, i5);
                    ((api.androidx.room.AmbiguousColumnResolver) o10).rabinKarpSearch(o0, o6, o11);
                    o10 = ((api.java.util.List) o9).get(i5);
                    o10 = bridge.Runtime.cast(o10, api.java.util.List.class);
                    i10 = ((api.java.util.List) o10).isEmpty();
                    if (i10 == 0) { block = 37; continue; }
                case 26:
                    o12 = api.java.util.ArrayList.$allocate();
                    i10 = java.lang.reflect.Array.getLength(o6);
                    ((api.java.util.ArrayList) o12).$init(i10);
                    i10 = java.lang.reflect.Array.getLength(o6);
                    i11 = i3;
                case 27:
                    if (i11 >= i10) { block = 36; continue; }
                case 28:
                    o13 = ((Object[]) o6)[i11];
                    o14 = api.n6.q.c();
                    o15 = ((api.java.lang.Iterable) o0).iterator();
                case 29:
                    i16 = ((api.java.util.Iterator) o15).hasNext();
                    if (i16 == 0) { block = 33; continue; }
                case 30:
                    o16 = ((api.java.util.Iterator) o15).next();
                    o16 = bridge.Runtime.cast(o16, api.androidx.room.AmbiguousColumnResolver$ResultColumn.class);
                    o3 = ((api.androidx.room.AmbiguousColumnResolver$ResultColumn) o16).getName();
                    i3 = api.kotlin.jvm.internal.Intrinsics.a(o13, o3);
                    if (i3 == 0) { block = 32; continue; }
                case 31:
                    i3 = ((api.androidx.room.AmbiguousColumnResolver$ResultColumn) o16).getIndex();
                    o3 = api.java.lang.Integer.valueOf(i3);
                    ((api.java.util.List) o14).add(o3);
                case 32:
                    i3 = 0;
                    o3 = null;
                    block = 29; continue;
                case 33:
                    o3 = api.n6.q.a(o14);
                    i14 = ((api.java.util.Collection) o3).isEmpty();
                    i14 = i14 ^ i7;
                    if (i14 == 0) { block = 35; continue; }
                case 34:
                    ((api.java.util.Collection) o12).add(o3);
                    i11 = i11 + 1;
                    i3 = 0;
                    o3 = null;
                    block = 27; continue;
                case 35:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "Column ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append(o13);
                    o1 = " not found in result";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    o1 = api.java.lang.IllegalStateException.$allocate();
                    o0 = ((api.java.lang.Object) o0).$toString();
                    ((api.java.lang.IllegalStateException) o1).$init(o0);
                    throw (Throwable) o1;
                case 36:
                    o11 = api.androidx.room.AmbiguousColumnResolver.INSTANCE;
                    o15 = api.androidx.room.AmbiguousColumnResolver$resolve$1$2.$allocate();
                    ((api.androidx.room.AmbiguousColumnResolver$resolve$1$2) o15).$init(o9, i5);
                    i16 = 6;
                    i17 = 0;
                    o17 = null;
                    i13 = 0;
                    o13 = null;
                    i14 = 0;
                    o14 = null;
                    api.androidx.room.AmbiguousColumnResolver.dfs$default(o11, o12, o13, i14, o15, i16, o17);
                case 37:
                    i4 = i4 + 1;
                    i5 = i8;
                    i3 = 0;
                    o3 = null;
                    block = 24; continue;
                case 38:
                    i0 = ((api.java.util.Collection) o9).isEmpty();
                    if (i0 == 0) { block = 40; continue; }
                case 39:
                    block = 45; continue;
                case 40:
                    o0 = ((api.java.lang.Iterable) o9).iterator();
                case 41:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 45; continue; }
                case 42:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.java.util.List.class);
                    i1 = ((api.java.util.Collection) o1).isEmpty();
                    i1 = i1 ^ i7;
                    if (i1 == 0) { block = 44; continue; }
                case 43:
                    block = 41; continue;
                case 44:
                    o0 = api.java.lang.IllegalStateException.$allocate();
                    o1 = "Failed to find matches for all mappings";
                    o1 = ((api.java.lang.Object) o1).$toString();
                    ((api.java.lang.IllegalStateException) o0).$init(o1);
                    throw (Throwable) o0;
                case 45:
                    o0 = api.kotlin.jvm.internal.Ref$F.$allocate();
                    ((api.kotlin.jvm.internal.Ref$F) o0).$init();
                    o1 = api.androidx.room.AmbiguousColumnResolver$Solution.Companion;
                    o1 = ((api.androidx.room.AmbiguousColumnResolver$Solution$Companion) o1).getNO_SOLUTION();
                    ((api.kotlin.jvm.internal.Ref$F) o0).e = o1;
                    o8 = api.androidx.room.AmbiguousColumnResolver.INSTANCE;
                    o12 = api.androidx.room.AmbiguousColumnResolver$resolve$4.$allocate();
                    ((api.androidx.room.AmbiguousColumnResolver$resolve$4) o12).$init(o0);
                    i13 = 6;
                    i14 = 0;
                    o14 = null;
                    i10 = 0;
                    o10 = null;
                    i11 = 0;
                    o11 = null;
                    api.androidx.room.AmbiguousColumnResolver.dfs$default(o8, o9, o10, i11, o12, i13, o14);
                    o0 = ((api.kotlin.jvm.internal.Ref$F) o0).e;
                    o0 = bridge.Runtime.cast(o0, api.androidx.room.AmbiguousColumnResolver$Solution.class);
                    o0 = ((api.androidx.room.AmbiguousColumnResolver$Solution) o0).getMatches();
                    o1 = api.java.util.ArrayList.$allocate();
                    i2 = 10;
                    i2 = api.n6.q.x(o0, i2);
                    ((api.java.util.ArrayList) o1).$init(i2);
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 46:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 48; continue; }
                case 47:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o2 = bridge.Runtime.cast(o2, api.androidx.room.AmbiguousColumnResolver$Match.class);
                    o2 = ((api.androidx.room.AmbiguousColumnResolver$Match) o2).getResultIndices();
                    o2 = api.n6.q.Y0(o2);
                    ((api.java.util.Collection) o1).add(o2);
                    block = 46; continue;
                case 48:
                    i2 = 0;
                    o2 = null;
                    o0 = new int[i2][];
                    o0 = ((api.java.util.Collection) o1).toArray(o0);
                    o1 = "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>";
                    api.kotlin.jvm.internal.Intrinsics.d(o0, o1);
                    o0 = bridge.Runtime.cast(o0, int[][].class);
                    return o0;
            }
        }
    }
}
