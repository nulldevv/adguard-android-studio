package lowered.androidx.room;

/** AmbiguousColumnResolver.kt (androidx.room.AmbiguousColumnResolver$resolve$1$1) */
public final class AmbiguousColumnResolver$resolve$1$1 {
    /** [Ljava/lang/String; */
    public String[] $mapping;
    public int $mappingIndex;
    /** Ljava/util/List; */
    public Object $mappingMatches;

    /** <init>([Ljava/lang/String;Ljava/util/List;I)V */
    public static void initialize(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        int iA1 = 0;
        ((api.androidx.room.AmbiguousColumnResolver$resolve$1$1) self).$mapping = arg1;
        ((api.androidx.room.AmbiguousColumnResolver$resolve$1$1) self).$mappingMatches = arg2;
        ((api.androidx.room.AmbiguousColumnResolver$resolve$1$1) self).$mappingIndex = arg3;
        iA1 = 3;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        int iA1 = 0, iA2 = 0;
        arg1 = bridge.Runtime.cast(arg1, api.java.lang.Number.class);
        iA1 = ((api.java.lang.Number) arg1).intValue();
        arg2 = bridge.Runtime.cast(arg2, api.java.lang.Number.class);
        iA2 = ((api.java.lang.Number) arg2).intValue();
        arg3 = bridge.Runtime.cast(arg3, api.java.util.List.class);
        ((api.androidx.room.AmbiguousColumnResolver$resolve$1$1) self).invoke(iA1, iA2, arg3);
        arg1 = api.e7.Unit.a;
        return arg1;
    }

    /** invoke(IILjava/util/List;)V */
    public static void invoke$2(Object self, int arg1, int arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i0 = 0, i2 = 0, i3 = 0, i4 = 0, i6 = 0, i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "resultColumnsSublist";
                    api.kotlin.jvm.internal.Intrinsics.g(arg3, o0);
                    o0 = ((api.androidx.room.AmbiguousColumnResolver$resolve$1$1) self).$mapping;
                    o1 = api.java.util.ArrayList.$allocate();
                    i2 = java.lang.reflect.Array.getLength(o0);
                    ((api.java.util.ArrayList) o1).$init(i2);
                    i2 = java.lang.reflect.Array.getLength(o0);
                    i3 = 0;
                    o3 = null;
                case 1:
                    if (i3 >= i2) { block = 10; continue; }
                case 2:
                    o4 = ((Object[]) o0)[i3];
                    o5 = ((api.java.lang.Iterable) arg3).iterator();
                case 3:
                    i6 = ((api.java.util.Iterator) o5).hasNext();
                    if (i6 == 0) { block = 6; continue; }
                case 4:
                    o6 = ((api.java.util.Iterator) o5).next();
                    o7 = o6;
                    o7 = bridge.Runtime.cast(o7, api.androidx.room.AmbiguousColumnResolver$ResultColumn.class);
                    o7 = ((api.androidx.room.AmbiguousColumnResolver$ResultColumn) o7).component1();
                    i7 = api.kotlin.jvm.internal.Intrinsics.b(o4, o7);
                    if (i7 == 0) { block = 3; continue; }
                case 5:
                    block = 7; continue;
                case 6:
                    i6 = 0;
                    o6 = null;
                case 7:
                    o6 = bridge.Runtime.cast(o6, api.androidx.room.AmbiguousColumnResolver$ResultColumn.class);
                    if (o6 == null) { block = 9; continue; }
                case 8:
                    i4 = ((api.androidx.room.AmbiguousColumnResolver$ResultColumn) o6).getIndex();
                    o4 = api.java.lang.Integer.valueOf(i4);
                    ((api.java.util.Collection) o1).add(o4);
                    i3 = i3 + 1;
                    block = 1; continue;
                case 9:
                    return;
                case 10:
                    arg3 = ((api.androidx.room.AmbiguousColumnResolver$resolve$1$1) self).$mappingMatches;
                    i0 = ((api.androidx.room.AmbiguousColumnResolver$resolve$1$1) self).$mappingIndex;
                    arg3 = ((api.java.util.List) arg3).get(i0);
                    arg3 = bridge.Runtime.cast(arg3, api.java.util.List.class);
                    o0 = api.androidx.room.AmbiguousColumnResolver$Match.$allocate();
                    o2 = api.z7.PrimitiveRanges$h.$allocate();
                    arg2 = arg2 + -1;
                    ((api.z7.PrimitiveRanges$h) o2).$init(arg1, arg2);
                    ((api.androidx.room.AmbiguousColumnResolver$Match) o0).$init(o2, o1);
                    ((api.java.util.List) arg3).add(o0);
                    return;
            }
        }
    }
}
