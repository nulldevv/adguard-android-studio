package lowered.androidx.core.util;

/** androidx.core.util.SparseIntArrayKt */
public final class SparseIntArrayKt {

    /** contains(Landroid/util/SparseIntArray;I)Z */
    public static int contains(Object arg1, int arg2) throws Throwable {
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA0 = ((api.android.util.SparseIntArray) arg1).indexOfKey(arg2);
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

    /** containsKey(Landroid/util/SparseIntArray;I)Z */
    public static int containsKey(Object arg1, int arg2) throws Throwable {
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA0 = ((api.android.util.SparseIntArray) arg1).indexOfKey(arg2);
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

    /** containsValue(Landroid/util/SparseIntArray;I)Z */
    public static int containsValue(Object arg1, int arg2) throws Throwable {
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA0 = ((api.android.util.SparseIntArray) arg1).indexOfValue(arg2);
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

    /** forEach(Landroid/util/SparseIntArray;Lkotlin/jvm/functions/Function2;)V */
    public static void forEach(Object arg1, Object arg2) throws Throwable {
        Object o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.android.util.SparseIntArray) arg1).size();
                    i1 = 0;
                    o1 = null;
                case 1:
                    if (i1 >= i0) { block = 3; continue; }
                case 2:
                    i2 = ((api.android.util.SparseIntArray) arg1).keyAt(i1);
                    o2 = api.java.lang.Integer.valueOf(i2);
                    i3 = ((api.android.util.SparseIntArray) arg1).valueAt(i1);
                    o3 = api.java.lang.Integer.valueOf(i3);
                    ((api.kotlin.jvm.functions.Function2) arg2).invoke(o2, o3);
                    i1 = i1 + 1;
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }

    /** getOrDefault(Landroid/util/SparseIntArray;II)I */
    public static int getOrDefault(Object arg1, int arg2, int arg3) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.android.util.SparseIntArray) arg1).get(arg2, arg3);
        return iA0;
    }

    /** getOrElse(Landroid/util/SparseIntArray;ILB6/a;)I */
    public static int getOrElse(Object arg1, int arg2, Object arg3) throws Throwable {
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg2 = ((api.android.util.SparseIntArray) arg1).indexOfKey(arg2);
                    if (arg2 < 0) { block = 2; continue; }
                case 1:
                    iA0 = ((api.android.util.SparseIntArray) arg1).valueAt(arg2);
                    block = 3; continue;
                case 2:
                    arg1 = ((api.B6.a) arg3).invoke();
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.Number.class);
                    iA0 = ((api.java.lang.Number) arg1).intValue();
                case 3:
                    return iA0;
            }
        }
    }

    /** getSize(Landroid/util/SparseIntArray;)I */
    public static int getSize(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.android.util.SparseIntArray) arg1).size();
        return iA0;
    }

    /** isEmpty(Landroid/util/SparseIntArray;)Z */
    public static int isEmpty(Object arg1) throws Throwable {
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA0 = ((api.android.util.SparseIntArray) arg1).size();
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

    /** isNotEmpty(Landroid/util/SparseIntArray;)Z */
    public static int isNotEmpty(Object arg1) throws Throwable {
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA0 = ((api.android.util.SparseIntArray) arg1).size();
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

    /** keyIterator(Landroid/util/SparseIntArray;)Ln6/I; */
    public static Object keyIterator(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.core.util.SparseIntArrayKt$keyIterator$1.$allocate();
        ((api.androidx.core.util.SparseIntArrayKt$keyIterator$1) o0).$init(arg1);
        return o0;
    }

    /** plus(Landroid/util/SparseIntArray;Landroid/util/SparseIntArray;)Landroid/util/SparseIntArray; */
    public static Object plus(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i1 = 0, i2 = 0;
        o0 = api.android.util.SparseIntArray.$allocate();
        i1 = ((api.android.util.SparseIntArray) arg1).size();
        i2 = ((api.android.util.SparseIntArray) arg2).size();
        i1 = i1 + i2;
        ((api.android.util.SparseIntArray) o0).$init(i1);
        api.androidx.core.util.SparseIntArrayKt.putAll(o0, arg1);
        api.androidx.core.util.SparseIntArrayKt.putAll(o0, arg2);
        return o0;
    }

    /** putAll(Landroid/util/SparseIntArray;Landroid/util/SparseIntArray;)V */
    public static void putAll(Object arg1, Object arg2) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.android.util.SparseIntArray) arg2).size();
                    i1 = 0;
                    o1 = null;
                case 1:
                    if (i1 >= i0) { block = 3; continue; }
                case 2:
                    i2 = ((api.android.util.SparseIntArray) arg2).keyAt(i1);
                    i3 = ((api.android.util.SparseIntArray) arg2).valueAt(i1);
                    ((api.android.util.SparseIntArray) arg1).put(i2, i3);
                    i1 = i1 + 1;
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }

    /** remove(Landroid/util/SparseIntArray;II)Z */
    public static int remove(Object arg1, int arg2, int arg3) throws Throwable {
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg2 = ((api.android.util.SparseIntArray) arg1).indexOfKey(arg2);
                    if (arg2 < 0) { block = 3; continue; }
                case 1:
                    i0 = ((api.android.util.SparseIntArray) arg1).valueAt(arg2);
                    if (arg3 != i0) { block = 3; continue; }
                case 2:
                    ((api.android.util.SparseIntArray) arg1).removeAt(arg2);
                    iA0 = 1;
                    return iA0;
                case 3:
                    iA0 = 0;
                    arg1 = null;
                    return iA0;
            }
        }
    }

    /** set(Landroid/util/SparseIntArray;II)V */
    public static void set(Object arg1, int arg2, int arg3) throws Throwable {
        ((api.android.util.SparseIntArray) arg1).put(arg2, arg3);
        return;
    }

    /** valueIterator(Landroid/util/SparseIntArray;)Ln6/I; */
    public static Object valueIterator(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.core.util.SparseIntArrayKt$valueIterator$1.$allocate();
        ((api.androidx.core.util.SparseIntArrayKt$valueIterator$1) o0).$init(arg1);
        return o0;
    }
}
