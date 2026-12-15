package lowered.androidx.collection;

/** SparseArray.kt (androidx.collection.SparseArrayKt) */
public final class SparseArrayKt {

    /** contains(Landroidx/collection/SparseArrayCompat;I)Z */
    public static int contains(Object arg1, int arg2) throws Throwable {
        Object o0 = null;
        int iA0 = 0;
        o0 = "receiver$0";
        api.kotlin.jvm.internal.Intrinsics.h(arg1, o0);
        iA0 = ((api.androidx.collection.SparseArrayCompat) arg1).containsKey(arg2);
        return iA0;
    }

    /** forEach(Landroidx/collection/SparseArrayCompat;Lkotlin/jvm/functions/Function2;)V */
    public static void forEach(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "receiver$0";
                    api.kotlin.jvm.internal.Intrinsics.h(arg1, o0);
                    o0 = "action";
                    api.kotlin.jvm.internal.Intrinsics.h(arg2, o0);
                    i0 = ((api.androidx.collection.SparseArrayCompat) arg1).size();
                    i1 = 0;
                    o1 = null;
                case 1:
                    if (i1 >= i0) { block = 3; continue; }
                case 2:
                    i2 = ((api.androidx.collection.SparseArrayCompat) arg1).keyAt(i1);
                    o2 = api.java.lang.Integer.valueOf(i2);
                    o3 = ((api.androidx.collection.SparseArrayCompat) arg1).valueAt(i1);
                    ((api.kotlin.jvm.functions.Function2) arg2).invoke(o2, o3);
                    i1 = i1 + 1;
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }

    /** getOrDefault(Landroidx/collection/SparseArrayCompat;ILjava/lang/Object;)Ljava/lang/Object; */
    public static Object getOrDefault(Object arg1, int arg2, Object arg3) throws Throwable {
        Object o0 = null;
        o0 = "receiver$0";
        api.kotlin.jvm.internal.Intrinsics.h(arg1, o0);
        arg1 = ((api.androidx.collection.SparseArrayCompat) arg1).get(arg2, arg3);
        return arg1;
    }

    /** getOrElse(Landroidx/collection/SparseArrayCompat;ILt7/a;)Ljava/lang/Object; */
    public static Object getOrElse(Object arg1, int arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "receiver$0";
                    api.kotlin.jvm.internal.Intrinsics.h(arg1, o0);
                    o0 = "defaultValue";
                    api.kotlin.jvm.internal.Intrinsics.h(arg3, o0);
                    arg1 = ((api.androidx.collection.SparseArrayCompat) arg1).get(arg2);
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

    /** getSize(Landroidx/collection/SparseArrayCompat;)I */
    public static int getSize(Object arg1) throws Throwable {
        Object o0 = null;
        int iA0 = 0;
        o0 = "receiver$0";
        api.kotlin.jvm.internal.Intrinsics.h(arg1, o0);
        iA0 = ((api.androidx.collection.SparseArrayCompat) arg1).size();
        return iA0;
    }

    /** isNotEmpty(Landroidx/collection/SparseArrayCompat;)Z */
    public static int isNotEmpty(Object arg1) throws Throwable {
        Object o0 = null;
        int iA0 = 0;
        o0 = "receiver$0";
        api.kotlin.jvm.internal.Intrinsics.h(arg1, o0);
        iA0 = ((api.androidx.collection.SparseArrayCompat) arg1).isEmpty();
        iA0 = iA0 ^ 1;
        return iA0;
    }

    /** keyIterator(Landroidx/collection/SparseArrayCompat;)Lf7/I; */
    public static Object keyIterator(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "receiver$0";
        api.kotlin.jvm.internal.Intrinsics.h(arg1, o0);
        o0 = api.androidx.collection.SparseArrayKt$keyIterator$1.$allocate();
        ((api.androidx.collection.SparseArrayKt$keyIterator$1) o0).$init(arg1);
        return o0;
    }

    /** plus(Landroidx/collection/SparseArrayCompat;Landroidx/collection/SparseArrayCompat;)Landroidx/collection/SparseArrayCompat; */
    public static Object plus(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i1 = 0, i2 = 0;
        o0 = "receiver$0";
        api.kotlin.jvm.internal.Intrinsics.h(arg1, o0);
        o0 = "other";
        api.kotlin.jvm.internal.Intrinsics.h(arg2, o0);
        o0 = api.androidx.collection.SparseArrayCompat.$allocate();
        i1 = ((api.androidx.collection.SparseArrayCompat) arg1).size();
        i2 = ((api.androidx.collection.SparseArrayCompat) arg2).size();
        i1 = i1 + i2;
        ((api.androidx.collection.SparseArrayCompat) o0).$init(i1);
        ((api.androidx.collection.SparseArrayCompat) o0).putAll(arg1);
        ((api.androidx.collection.SparseArrayCompat) o0).putAll(arg2);
        return o0;
    }

    /** remove(Landroidx/collection/SparseArrayCompat;ILjava/lang/Object;)Z */
    public static int remove(Object arg1, int arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int iA0 = 0;
        o0 = "receiver$0";
        api.kotlin.jvm.internal.Intrinsics.h(arg1, o0);
        iA0 = ((api.androidx.collection.SparseArrayCompat) arg1).remove(arg2, arg3);
        return iA0;
    }

    /** set(Landroidx/collection/SparseArrayCompat;ILjava/lang/Object;)V */
    public static void set(Object arg1, int arg2, Object arg3) throws Throwable {
        Object o0 = null;
        o0 = "receiver$0";
        api.kotlin.jvm.internal.Intrinsics.h(arg1, o0);
        ((api.androidx.collection.SparseArrayCompat) arg1).put(arg2, arg3);
        return;
    }

    /** valueIterator(Landroidx/collection/SparseArrayCompat;)Ljava/util/Iterator; */
    public static Object valueIterator(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "receiver$0";
        api.kotlin.jvm.internal.Intrinsics.h(arg1, o0);
        o0 = api.androidx.collection.SparseArrayKt$valueIterator$1.$allocate();
        ((api.androidx.collection.SparseArrayKt$valueIterator$1) o0).$init(arg1);
        return o0;
    }
}
