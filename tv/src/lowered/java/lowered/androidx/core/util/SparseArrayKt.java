package lowered.androidx.core.util;

/** SparseArray.kt (androidx.core.util.SparseArrayKt) */
public final class SparseArrayKt {

    /** contains(Landroid/util/SparseArray;I)Z */
    public static int contains(Object arg1, int arg2) throws Throwable {
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA0 = ((api.android.util.SparseArray) arg1).indexOfKey(arg2);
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

    /** containsKey(Landroid/util/SparseArray;I)Z */
    public static int containsKey(Object arg1, int arg2) throws Throwable {
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA0 = ((api.android.util.SparseArray) arg1).indexOfKey(arg2);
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

    /** containsValue(Landroid/util/SparseArray;Ljava/lang/Object;)Z */
    public static int containsValue(Object arg1, Object arg2) throws Throwable {
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA0 = ((api.android.util.SparseArray) arg1).indexOfValue(arg2);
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

    /** forEach(Landroid/util/SparseArray;Lkotlin/jvm/functions/Function2;)V */
    public static void forEach(Object arg1, Object arg2) throws Throwable {
        Object o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.android.util.SparseArray) arg1).size();
                    i1 = 0;
                    o1 = null;
                case 1:
                    if (i1 >= i0) { block = 3; continue; }
                case 2:
                    i2 = ((api.android.util.SparseArray) arg1).keyAt(i1);
                    o2 = api.java.lang.Integer.valueOf(i2);
                    o3 = ((api.android.util.SparseArray) arg1).valueAt(i1);
                    ((api.kotlin.jvm.functions.Function2) arg2).invoke(o2, o3);
                    i1 = i1 + 1;
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }

    /** getOrDefault(Landroid/util/SparseArray;ILjava/lang/Object;)Ljava/lang/Object; */
    public static Object getOrDefault(Object arg1, int arg2, Object arg3) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.android.util.SparseArray) arg1).get(arg2);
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

    /** getOrElse(Landroid/util/SparseArray;ILB6/a;)Ljava/lang/Object; */
    public static Object getOrElse(Object arg1, int arg2, Object arg3) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.android.util.SparseArray) arg1).get(arg2);
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    arg1 = ((api.B6.Functions$a) arg3).invoke();
                case 2:
                    return arg1;
            }
        }
    }

    /** getSize(Landroid/util/SparseArray;)I */
    public static int getSize(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.android.util.SparseArray) arg1).size();
        return iA0;
    }

    /** isEmpty(Landroid/util/SparseArray;)Z */
    public static int isEmpty(Object arg1) throws Throwable {
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA0 = ((api.android.util.SparseArray) arg1).size();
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

    /** isNotEmpty(Landroid/util/SparseArray;)Z */
    public static int isNotEmpty(Object arg1) throws Throwable {
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA0 = ((api.android.util.SparseArray) arg1).size();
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

    /** keyIterator(Landroid/util/SparseArray;)Ln6/I; */
    public static Object keyIterator(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.core.util.SparseArrayKt$keyIterator$1.$allocate();
        ((api.androidx.core.util.SparseArrayKt$keyIterator$1) o0).$init(arg1);
        return o0;
    }

    /** plus(Landroid/util/SparseArray;Landroid/util/SparseArray;)Landroid/util/SparseArray; */
    public static Object plus(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i1 = 0, i2 = 0;
        o0 = api.android.util.SparseArray.$allocate();
        i1 = ((api.android.util.SparseArray) arg1).size();
        i2 = ((api.android.util.SparseArray) arg2).size();
        i1 = i1 + i2;
        ((api.android.util.SparseArray) o0).$init(i1);
        api.androidx.core.util.SparseArrayKt.putAll(o0, arg1);
        api.androidx.core.util.SparseArrayKt.putAll(o0, arg2);
        return o0;
    }

    /** putAll(Landroid/util/SparseArray;Landroid/util/SparseArray;)V */
    public static void putAll(Object arg1, Object arg2) throws Throwable {
        Object o1 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.android.util.SparseArray) arg2).size();
                    i1 = 0;
                    o1 = null;
                case 1:
                    if (i1 >= i0) { block = 3; continue; }
                case 2:
                    i2 = ((api.android.util.SparseArray) arg2).keyAt(i1);
                    o3 = ((api.android.util.SparseArray) arg2).valueAt(i1);
                    ((api.android.util.SparseArray) arg1).put(i2, o3);
                    i1 = i1 + 1;
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }

    /** remove(Landroid/util/SparseArray;ILjava/lang/Object;)Z */
    public static int remove(Object arg1, int arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int iA0 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg2 = ((api.android.util.SparseArray) arg1).indexOfKey(arg2);
                    if (arg2 < 0) { block = 3; continue; }
                case 1:
                    o0 = ((api.android.util.SparseArray) arg1).valueAt(arg2);
                    iA2 = api.kotlin.jvm.internal.Intrinsics.a(arg3, o0);
                    if (iA2 == 0) { block = 3; continue; }
                case 2:
                    ((api.android.util.SparseArray) arg1).removeAt(arg2);
                    iA0 = 1;
                    return iA0;
                case 3:
                    iA0 = 0;
                    arg1 = null;
                    return iA0;
            }
        }
    }

    /** set(Landroid/util/SparseArray;ILjava/lang/Object;)V */
    public static void set(Object arg1, int arg2, Object arg3) throws Throwable {
        ((api.android.util.SparseArray) arg1).put(arg2, arg3);
        return;
    }

    /** valueIterator(Landroid/util/SparseArray;)Ljava/util/Iterator; */
    public static Object valueIterator(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.core.util.SparseArrayKt$valueIterator$1.$allocate();
        ((api.androidx.core.util.SparseArrayKt$valueIterator$1) o0).$init(arg1);
        return o0;
    }
}
