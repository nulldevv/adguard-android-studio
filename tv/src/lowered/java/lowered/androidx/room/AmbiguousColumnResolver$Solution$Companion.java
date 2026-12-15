package lowered.androidx.room;

/** AmbiguousColumnResolver.kt (androidx.room.AmbiguousColumnResolver$Solution$Companion) */
public final class AmbiguousColumnResolver$Solution$Companion {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** <init>(Lkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        ((api.androidx.room.AmbiguousColumnResolver$Solution$Companion) self).$init();
        return;
    }

    /** build(Ljava/util/List;)Landroidx/room/AmbiguousColumnResolver$Solution; */
    public static Object build(Object self, Object matches) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o5 = null, o6 = null, o8 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "matches";
                    api.kotlin.jvm.internal.Intrinsics.f(matches, o0);
                    o0 = ((api.java.lang.Iterable) matches).iterator();
                    i1 = 0;
                    o1 = null;
                    i2 = i1;
                case 1:
                    i3 = ((api.java.util.Iterator) o0).hasNext();
                    i4 = 1;
                    if (i3 == 0) { block = 3; continue; }
                case 2:
                    o3 = ((api.java.util.Iterator) o0).next();
                    o3 = bridge.Runtime.cast(o3, api.androidx.room.AmbiguousColumnResolver$Match.class);
                    o5 = ((api.androidx.room.AmbiguousColumnResolver$Match) o3).getResultRange();
                    i5 = ((api.H6.Progressions$f) o5).getLast();
                    o6 = ((api.androidx.room.AmbiguousColumnResolver$Match) o3).getResultRange();
                    i6 = ((api.H6.Progressions$f) o6).getFirst();
                    i5 = i5 - i6;
                    i5 = i5 + i4;
                    o3 = ((api.androidx.room.AmbiguousColumnResolver$Match) o3).getResultIndices();
                    i3 = ((api.java.util.List) o3).size();
                    i5 = i5 - i3;
                    i2 = i2 + i5;
                    block = 1; continue;
                case 3:
                    o0 = ((api.java.lang.Iterable) matches).iterator();
                    i3 = ((api.java.util.Iterator) o0).hasNext();
                    if (i3 == 0) { block = 28; continue; }
                case 4:
                    o3 = ((api.java.util.Iterator) o0).next();
                    o3 = bridge.Runtime.cast(o3, api.androidx.room.AmbiguousColumnResolver$Match.class);
                    o3 = ((api.androidx.room.AmbiguousColumnResolver$Match) o3).getResultRange();
                    i3 = ((api.H6.Progressions$f) o3).getFirst();
                case 5:
                    i5 = ((api.java.util.Iterator) o0).hasNext();
                    if (i5 == 0) { block = 8; continue; }
                case 6:
                    o5 = ((api.java.util.Iterator) o0).next();
                    o5 = bridge.Runtime.cast(o5, api.androidx.room.AmbiguousColumnResolver$Match.class);
                    o5 = ((api.androidx.room.AmbiguousColumnResolver$Match) o5).getResultRange();
                    i5 = ((api.H6.Progressions$f) o5).getFirst();
                    if (i3 <= i5) { block = 5; continue; }
                case 7:
                    i3 = i5;
                    block = 5; continue;
                case 8:
                    o0 = ((api.java.lang.Iterable) matches).iterator();
                    i5 = ((api.java.util.Iterator) o0).hasNext();
                    if (i5 == 0) { block = 27; continue; }
                case 9:
                    o5 = ((api.java.util.Iterator) o0).next();
                    o5 = bridge.Runtime.cast(o5, api.androidx.room.AmbiguousColumnResolver$Match.class);
                    o5 = ((api.androidx.room.AmbiguousColumnResolver$Match) o5).getResultRange();
                    i5 = ((api.H6.Progressions$f) o5).getLast();
                case 10:
                    i6 = ((api.java.util.Iterator) o0).hasNext();
                    if (i6 == 0) { block = 13; continue; }
                case 11:
                    o6 = ((api.java.util.Iterator) o0).next();
                    o6 = bridge.Runtime.cast(o6, api.androidx.room.AmbiguousColumnResolver$Match.class);
                    o6 = ((api.androidx.room.AmbiguousColumnResolver$Match) o6).getResultRange();
                    i6 = ((api.H6.Progressions$f) o6).getLast();
                    if (i5 >= i6) { block = 10; continue; }
                case 12:
                    i5 = i6;
                    block = 10; continue;
                case 13:
                    o0 = api.H6.PrimitiveRanges$h.$allocate();
                    ((api.H6.PrimitiveRanges$h) o0).$init(i3, i5);
                    i3 = (o0 instanceof api.java.util.Collection ? 1 : 0);
                    if (i3 == 0) { block = 16; continue; }
                case 14:
                    o3 = o0;
                    o3 = bridge.Runtime.cast(o3, api.java.util.Collection.class);
                    i3 = ((api.java.util.Collection) o3).isEmpty();
                    if (i3 == 0) { block = 16; continue; }
                case 15:
                    block = 26; continue;
                case 16:
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                    i3 = i1;
                case 17:
                    i5 = ((api.java.util.Iterator) o0).hasNext();
                    if (i5 == 0) { block = 25; continue; }
                case 18:
                    o5 = o0;
                    o5 = bridge.Runtime.cast(o5, api.n6.PrimitiveIterators$I.class);
                    i5 = ((api.n6.PrimitiveIterators$I) o5).nextInt();
                    o6 = ((api.java.lang.Iterable) matches).iterator();
                    i7 = i1;
                case 19:
                    i8 = ((api.java.util.Iterator) o6).hasNext();
                    if (i8 == 0) { block = 17; continue; }
                case 20:
                    o8 = ((api.java.util.Iterator) o6).next();
                    o8 = bridge.Runtime.cast(o8, api.androidx.room.AmbiguousColumnResolver$Match.class);
                    o8 = ((api.androidx.room.AmbiguousColumnResolver$Match) o8).getResultRange();
                    i8 = ((api.H6.PrimitiveRanges$h) o8).h(i5);
                    if (i8 == 0) { block = 22; continue; }
                case 21:
                    i7 = i7 + 1;
                case 22:
                    if (i7 <= i4) { block = 19; continue; }
                case 23:
                    i3 = i3 + 1;
                    if (i3 >= 0) { block = 17; continue; }
                case 24:
                    api.n6.q.v();
                    block = 17; continue;
                case 25:
                    i1 = i3;
                case 26:
                    o0 = api.androidx.room.AmbiguousColumnResolver$Solution.$allocate();
                    ((api.androidx.room.AmbiguousColumnResolver$Solution) o0).$init(matches, i2, i1);
                    return o0;
                case 27:
                    matches = api.java.util.NoSuchElementException.$allocate();
                    ((api.java.util.NoSuchElementException) matches).$init();
                    throw (Throwable) matches;
                case 28:
                    matches = api.java.util.NoSuchElementException.$allocate();
                    ((api.java.util.NoSuchElementException) matches).$init();
                    throw (Throwable) matches;
            }
        }
    }

    /** getNO_SOLUTION()Landroidx/room/AmbiguousColumnResolver$Solution; */
    public static Object getNO_SOLUTION(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.room.AmbiguousColumnResolver$Solution.access$getNO_SOLUTION$cp();
        return o0;
    }
}
