package lowered.androidx.core.util;

/** LongSparseArray.kt (androidx.core.util.LongSparseArrayKt) */
public final class LongSparseArrayKt {

    /** contains(Landroid/util/LongSparseArray;J)Z */
    public static int contains(Object arg1, long arg2) throws Throwable {
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA0 = ((api.android.util.LongSparseArray) arg1).indexOfKey(arg2);
                    if (iA0 < 0) { block = 2; continue; }
                case 1:
                    iA0 = 1;
                    block = 3; continue;
                case 2:
                    iA0 = 0;
                    arg1 = null;
                case 3:
                    return iA0;
            }
        }
    }

    /** containsKey(Landroid/util/LongSparseArray;J)Z */
    public static int containsKey(Object arg1, long arg2) throws Throwable {
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA0 = ((api.android.util.LongSparseArray) arg1).indexOfKey(arg2);
                    if (iA0 < 0) { block = 2; continue; }
                case 1:
                    iA0 = 1;
                    block = 3; continue;
                case 2:
                    iA0 = 0;
                    arg1 = null;
                case 3:
                    return iA0;
            }
        }
    }

    /** containsValue(Landroid/util/LongSparseArray;Ljava/lang/Object;)Z */
    public static int containsValue(Object arg1, Object arg2) throws Throwable {
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA0 = ((api.android.util.LongSparseArray) arg1).indexOfValue(arg2);
                    if (iA0 < 0) { block = 2; continue; }
                case 1:
                    iA0 = 1;
                    block = 3; continue;
                case 2:
                    iA0 = 0;
                    arg1 = null;
                case 3:
                    return iA0;
            }
        }
    }

    /** forEach(Landroid/util/LongSparseArray;Lkotlin/jvm/functions/Function2;)V */
    public static void forEach(Object arg1, Object arg2) throws Throwable {
        Object o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0;
        long l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.android.util.LongSparseArray) arg1).size();
                    i1 = 0;
                    o1 = null;
                case 1:
                    if (i1 >= i0) { block = 3; continue; }
                case 2:
                    l2 = ((api.android.util.LongSparseArray) arg1).keyAt(i1);
                    o2 = api.java.lang.Long.valueOf(l2);
                    o3 = ((api.android.util.LongSparseArray) arg1).valueAt(i1);
                    ((api.kotlin.jvm.functions.Function2) arg2).invoke(o2, o3);
                    i1 = i1 + 1;
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }

    /** getOrDefault(Landroid/util/LongSparseArray;JLjava/lang/Object;)Ljava/lang/Object; */
    public static Object getOrDefault(Object arg1, long arg2, Object arg3) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.android.util.LongSparseArray) arg1).get(arg2);
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    arg3 = arg1;
                case 3:
                    return arg3;
            }
        }
    }

    /** getOrElse(Landroid/util/LongSparseArray;JLt7/a;)Ljava/lang/Object; */
    public static Object getOrElse(Object arg1, long arg2, Object arg3) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.android.util.LongSparseArray) arg1).get(arg2);
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    arg1 = ((api.t7.Functions$a) arg3).invoke();
                case 2:
                    return arg1;
            }
        }
    }

    /** getSize(Landroid/util/LongSparseArray;)I */
    public static int getSize(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.android.util.LongSparseArray) arg1).size();
        return iA0;
    }

    /** isEmpty(Landroid/util/LongSparseArray;)Z */
    public static int isEmpty(Object arg1) throws Throwable {
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA0 = ((api.android.util.LongSparseArray) arg1).size();
                    if (iA0 != 0) { block = 2; continue; }
                case 1:
                    iA0 = 1;
                    block = 3; continue;
                case 2:
                    iA0 = 0;
                    arg1 = null;
                case 3:
                    return iA0;
            }
        }
    }

    /** isNotEmpty(Landroid/util/LongSparseArray;)Z */
    public static int isNotEmpty(Object arg1) throws Throwable {
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA0 = ((api.android.util.LongSparseArray) arg1).size();
                    if (iA0 == 0) { block = 2; continue; }
                case 1:
                    iA0 = 1;
                    block = 3; continue;
                case 2:
                    iA0 = 0;
                    arg1 = null;
                case 3:
                    return iA0;
            }
        }
    }

    /** keyIterator(Landroid/util/LongSparseArray;)Lf7/J; */
    public static Object keyIterator(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.core.util.LongSparseArrayKt$keyIterator$1.$allocate();
        ((api.androidx.core.util.LongSparseArrayKt$keyIterator$1) o0).$init(arg1);
        return o0;
    }

    /** plus(Landroid/util/LongSparseArray;Landroid/util/LongSparseArray;)Landroid/util/LongSparseArray; */
    public static Object plus(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i1 = 0, i2 = 0;
        o0 = api.android.util.LongSparseArray.$allocate();
        i1 = ((api.android.util.LongSparseArray) arg1).size();
        i2 = ((api.android.util.LongSparseArray) arg2).size();
        i1 = i1 + i2;
        ((api.android.util.LongSparseArray) o0).$init(i1);
        api.androidx.core.util.LongSparseArrayKt.putAll(o0, arg1);
        api.androidx.core.util.LongSparseArrayKt.putAll(o0, arg2);
        return o0;
    }

    /** putAll(Landroid/util/LongSparseArray;Landroid/util/LongSparseArray;)V */
    public static void putAll(Object arg1, Object arg2) throws Throwable {
        Object o1 = null, o4 = null;
        int i0 = 0, i1 = 0;
        long l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.android.util.LongSparseArray) arg2).size();
                    i1 = 0;
                    o1 = null;
                case 1:
                    if (i1 >= i0) { block = 3; continue; }
                case 2:
                    l2 = ((api.android.util.LongSparseArray) arg2).keyAt(i1);
                    o4 = ((api.android.util.LongSparseArray) arg2).valueAt(i1);
                    ((api.android.util.LongSparseArray) arg1).put(l2, o4);
                    i1 = i1 + 1;
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }

    /** remove(Landroid/util/LongSparseArray;JLjava/lang/Object;)Z */
    public static int remove(Object arg1, long arg2, Object arg3) throws Throwable {
        Object oA2 = null;
        int iA0 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA1 = ((api.android.util.LongSparseArray) arg1).indexOfKey(arg2);
                    if (iA1 < 0) { block = 3; continue; }
                case 1:
                    oA2 = ((api.android.util.LongSparseArray) arg1).valueAt(iA1);
                    iA2 = api.kotlin.jvm.internal.Intrinsics.b(arg3, oA2);
                    if (iA2 == 0) { block = 3; continue; }
                case 2:
                    ((api.android.util.LongSparseArray) arg1).removeAt(iA1);
                    iA0 = 1;
                    return iA0;
                case 3:
                    iA0 = 0;
                    arg1 = null;
                    return iA0;
            }
        }
    }

    /** set(Landroid/util/LongSparseArray;JLjava/lang/Object;)V */
    public static void set(Object arg1, long arg2, Object arg3) throws Throwable {
        ((api.android.util.LongSparseArray) arg1).put(arg2, arg3);
        return;
    }

    /** valueIterator(Landroid/util/LongSparseArray;)Ljava/util/Iterator; */
    public static Object valueIterator(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.core.util.LongSparseArrayKt$valueIterator$1.$allocate();
        ((api.androidx.core.util.LongSparseArrayKt$valueIterator$1) o0).$init(arg1);
        return o0;
    }
}
