package lowered.androidx.collection;

/** LongSparseArray.kt (androidx.collection.LongSparseArrayKt) */
public final class LongSparseArrayKt {

    /** contains(Landroidx/collection/LongSparseArray;J)Z */
    public static int contains(Object arg1, long arg2) throws Throwable {
        Object o0 = null;
        int iA0 = 0;
        o0 = "receiver$0";
        api.kotlin.jvm.internal.Intrinsics.h(arg1, o0);
        iA0 = ((api.androidx.collection.LongSparseArray) arg1).containsKey(arg2);
        return iA0;
    }

    /** forEach(Landroidx/collection/LongSparseArray;Lkotlin/jvm/functions/Function2;)V */
    public static void forEach(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0;
        long l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "receiver$0";
                    api.kotlin.jvm.internal.Intrinsics.h(arg1, o0);
                    o0 = "action";
                    api.kotlin.jvm.internal.Intrinsics.h(arg2, o0);
                    i0 = ((api.androidx.collection.LongSparseArray) arg1).size();
                    i1 = 0;
                    o1 = null;
                case 1:
                    if (i1 >= i0) { block = 3; continue; }
                case 2:
                    l2 = ((api.androidx.collection.LongSparseArray) arg1).keyAt(i1);
                    o2 = api.java.lang.Long.valueOf(l2);
                    o3 = ((api.androidx.collection.LongSparseArray) arg1).valueAt(i1);
                    ((api.kotlin.jvm.functions.Function2) arg2).invoke(o2, o3);
                    i1 = i1 + 1;
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }

    /** getOrDefault(Landroidx/collection/LongSparseArray;JLjava/lang/Object;)Ljava/lang/Object; */
    public static Object getOrDefault(Object arg1, long arg2, Object arg3) throws Throwable {
        Object o0 = null;
        o0 = "receiver$0";
        api.kotlin.jvm.internal.Intrinsics.h(arg1, o0);
        arg1 = ((api.androidx.collection.LongSparseArray) arg1).get(arg2, arg3);
        return arg1;
    }

    /** getOrElse(Landroidx/collection/LongSparseArray;JLt7/a;)Ljava/lang/Object; */
    public static Object getOrElse(Object arg1, long arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "receiver$0";
                    api.kotlin.jvm.internal.Intrinsics.h(arg1, o0);
                    o0 = "defaultValue";
                    api.kotlin.jvm.internal.Intrinsics.h(arg3, o0);
                    arg1 = ((api.androidx.collection.LongSparseArray) arg1).get(arg2);
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    arg1 = ((api.t7.Functions$a) arg3).invoke();
                case 3:
                    return arg1;
            }
        }
    }

    /** getSize(Landroidx/collection/LongSparseArray;)I */
    public static int getSize(Object arg1) throws Throwable {
        Object o0 = null;
        int iA0 = 0;
        o0 = "receiver$0";
        api.kotlin.jvm.internal.Intrinsics.h(arg1, o0);
        iA0 = ((api.androidx.collection.LongSparseArray) arg1).size();
        return iA0;
    }

    /** isNotEmpty(Landroidx/collection/LongSparseArray;)Z */
    public static int isNotEmpty(Object arg1) throws Throwable {
        Object o0 = null;
        int iA0 = 0;
        o0 = "receiver$0";
        api.kotlin.jvm.internal.Intrinsics.h(arg1, o0);
        iA0 = ((api.androidx.collection.LongSparseArray) arg1).isEmpty();
        iA0 = iA0 ^ 1;
        return iA0;
    }

    /** keyIterator(Landroidx/collection/LongSparseArray;)Lf7/J; */
    public static Object keyIterator(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "receiver$0";
        api.kotlin.jvm.internal.Intrinsics.h(arg1, o0);
        o0 = api.androidx.collection.LongSparseArrayKt$keyIterator$1.$allocate();
        ((api.androidx.collection.LongSparseArrayKt$keyIterator$1) o0).$init(arg1);
        return o0;
    }

    /** plus(Landroidx/collection/LongSparseArray;Landroidx/collection/LongSparseArray;)Landroidx/collection/LongSparseArray; */
    public static Object plus(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i1 = 0, i2 = 0;
        o0 = "receiver$0";
        api.kotlin.jvm.internal.Intrinsics.h(arg1, o0);
        o0 = "other";
        api.kotlin.jvm.internal.Intrinsics.h(arg2, o0);
        o0 = api.androidx.collection.LongSparseArray.$allocate();
        i1 = ((api.androidx.collection.LongSparseArray) arg1).size();
        i2 = ((api.androidx.collection.LongSparseArray) arg2).size();
        i1 = i1 + i2;
        ((api.androidx.collection.LongSparseArray) o0).$init(i1);
        ((api.androidx.collection.LongSparseArray) o0).putAll(arg1);
        ((api.androidx.collection.LongSparseArray) o0).putAll(arg2);
        return o0;
    }

    /** remove(Landroidx/collection/LongSparseArray;JLjava/lang/Object;)Z */
    public static int remove(Object arg1, long arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int iA0 = 0;
        o0 = "receiver$0";
        api.kotlin.jvm.internal.Intrinsics.h(arg1, o0);
        iA0 = ((api.androidx.collection.LongSparseArray) arg1).remove(arg2, arg3);
        return iA0;
    }

    /** set(Landroidx/collection/LongSparseArray;JLjava/lang/Object;)V */
    public static void set(Object arg1, long arg2, Object arg3) throws Throwable {
        Object o0 = null;
        o0 = "receiver$0";
        api.kotlin.jvm.internal.Intrinsics.h(arg1, o0);
        ((api.androidx.collection.LongSparseArray) arg1).put(arg2, arg3);
        return;
    }

    /** valueIterator(Landroidx/collection/LongSparseArray;)Ljava/util/Iterator; */
    public static Object valueIterator(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "receiver$0";
        api.kotlin.jvm.internal.Intrinsics.h(arg1, o0);
        o0 = api.androidx.collection.LongSparseArrayKt$valueIterator$1.$allocate();
        ((api.androidx.collection.LongSparseArrayKt$valueIterator$1) o0).$init(arg1);
        return o0;
    }
}
