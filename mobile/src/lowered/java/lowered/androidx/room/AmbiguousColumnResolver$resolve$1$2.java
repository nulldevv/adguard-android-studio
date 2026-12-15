package lowered.androidx.room;

/** AmbiguousColumnResolver.kt (androidx.room.AmbiguousColumnResolver$resolve$1$2) */
public final class AmbiguousColumnResolver$resolve$1$2 {
    public int $mappingIndex;
    /** Ljava/util/List; */
    public Object $mappingMatches;

    /** <init>(Ljava/util/List;I)V */
    public static void initialize(Object self, Object arg1, int arg2) throws Throwable {
        int iA1 = 0;
        ((api.androidx.room.AmbiguousColumnResolver$resolve$1$2) self).$mappingMatches = arg1;
        ((api.androidx.room.AmbiguousColumnResolver$resolve$1$2) self).$mappingIndex = arg2;
        iA1 = 1;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.java.util.List.class);
        ((api.androidx.room.AmbiguousColumnResolver$resolve$1$2) self).invoke(arg1);
        arg1 = api.e7.Unit.a;
        return arg1;
    }

    /** invoke(Ljava/util/List;)V */
    public static void invoke$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "indices";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = ((api.java.lang.Iterable) arg1).iterator();
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 12; continue; }
                case 1:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.java.lang.Number.class);
                    i1 = ((api.java.lang.Number) o1).intValue();
                case 2:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 5; continue; }
                case 3:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o2 = bridge.Runtime.cast(o2, api.java.lang.Number.class);
                    i2 = ((api.java.lang.Number) o2).intValue();
                    if (i1 <= i2) { block = 2; continue; }
                case 4:
                    i1 = i2;
                    block = 2; continue;
                case 5:
                    o0 = ((api.java.lang.Iterable) arg1).iterator();
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 11; continue; }
                case 6:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o2 = bridge.Runtime.cast(o2, api.java.lang.Number.class);
                    i2 = ((api.java.lang.Number) o2).intValue();
                case 7:
                    i3 = ((api.java.util.Iterator) o0).hasNext();
                    if (i3 == 0) { block = 10; continue; }
                case 8:
                    o3 = ((api.java.util.Iterator) o0).next();
                    o3 = bridge.Runtime.cast(o3, api.java.lang.Number.class);
                    i3 = ((api.java.lang.Number) o3).intValue();
                    if (i2 >= i3) { block = 7; continue; }
                case 9:
                    i2 = i3;
                    block = 7; continue;
                case 10:
                    o0 = ((api.androidx.room.AmbiguousColumnResolver$resolve$1$2) self).$mappingMatches;
                    i3 = ((api.androidx.room.AmbiguousColumnResolver$resolve$1$2) self).$mappingIndex;
                    o0 = ((api.java.util.List) o0).get(i3);
                    o0 = bridge.Runtime.cast(o0, api.java.util.List.class);
                    o3 = api.androidx.room.AmbiguousColumnResolver$Match.$allocate();
                    o4 = api.z7.PrimitiveRanges$h.$allocate();
                    ((api.z7.PrimitiveRanges$h) o4).$init(i1, i2);
                    ((api.androidx.room.AmbiguousColumnResolver$Match) o3).$init(o4, arg1);
                    ((api.java.util.List) o0).add(o3);
                    return;
                case 11:
                    arg1 = api.java.util.NoSuchElementException.$allocate();
                    ((api.java.util.NoSuchElementException) arg1).$init();
                    throw (Throwable) arg1;
                case 12:
                    arg1 = api.java.util.NoSuchElementException.$allocate();
                    ((api.java.util.NoSuchElementException) arg1).$init();
                    throw (Throwable) arg1;
            }
        }
    }
}
