package lowered.androidx.core.util;

/** SparseBooleanArray.kt (androidx.core.util.SparseBooleanArrayKt) */
public final class SparseBooleanArrayKt {

    /** contains(Landroid/util/SparseBooleanArray;I)Z */
    public static int contains(Object arg1, int arg2) throws Throwable {
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA0 = ((api.android.util.SparseBooleanArray) arg1).indexOfKey(arg2);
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

    /** containsKey(Landroid/util/SparseBooleanArray;I)Z */
    public static int containsKey(Object arg1, int arg2) throws Throwable {
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA0 = ((api.android.util.SparseBooleanArray) arg1).indexOfKey(arg2);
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

    /** containsValue(Landroid/util/SparseBooleanArray;Z)Z */
    public static int containsValue(Object arg1, int arg2) throws Throwable {
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA0 = ((api.android.util.SparseBooleanArray) arg1).indexOfValue(arg2);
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

    /** forEach(Landroid/util/SparseBooleanArray;Lkotlin/jvm/functions/Function2;)V */
    public static void forEach(Object arg1, Object arg2) throws Throwable {
        Object o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.android.util.SparseBooleanArray) arg1).size();
                    i1 = 0;
                    o1 = null;
                case 1:
                    if (i1 >= i0) { block = 3; continue; }
                case 2:
                    i2 = ((api.android.util.SparseBooleanArray) arg1).keyAt(i1);
                    o2 = api.java.lang.Integer.valueOf(i2);
                    i3 = ((api.android.util.SparseBooleanArray) arg1).valueAt(i1);
                    o3 = api.java.lang.Boolean.valueOf(i3);
                    ((api.kotlin.jvm.functions.Function2) arg2).invoke(o2, o3);
                    i1 = i1 + 1;
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }

    /** getOrDefault(Landroid/util/SparseBooleanArray;IZ)Z */
    public static int getOrDefault(Object arg1, int arg2, int arg3) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.android.util.SparseBooleanArray) arg1).get(arg2, arg3);
        return iA0;
    }

    /** getOrElse(Landroid/util/SparseBooleanArray;ILB6/a;)Z */
    public static int getOrElse(Object arg1, int arg2, Object arg3) throws Throwable {
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg2 = ((api.android.util.SparseBooleanArray) arg1).indexOfKey(arg2);
                    if (arg2 < 0) { block = 2; continue; }
                case 1:
                    iA0 = ((api.android.util.SparseBooleanArray) arg1).valueAt(arg2);
                    block = 3; continue;
                case 2:
                    arg1 = ((api.B6.Functions$a) arg3).invoke();
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.Boolean.class);
                    iA0 = ((api.java.lang.Boolean) arg1).booleanValue();
                case 3:
                    return iA0;
            }
        }
    }

    /** getSize(Landroid/util/SparseBooleanArray;)I */
    public static int getSize(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.android.util.SparseBooleanArray) arg1).size();
        return iA0;
    }

    /** isEmpty(Landroid/util/SparseBooleanArray;)Z */
    public static int isEmpty(Object arg1) throws Throwable {
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA0 = ((api.android.util.SparseBooleanArray) arg1).size();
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

    /** isNotEmpty(Landroid/util/SparseBooleanArray;)Z */
    public static int isNotEmpty(Object arg1) throws Throwable {
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA0 = ((api.android.util.SparseBooleanArray) arg1).size();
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

    /** keyIterator(Landroid/util/SparseBooleanArray;)Ln6/I; */
    public static Object keyIterator(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.core.util.SparseBooleanArrayKt$keyIterator$1.$allocate();
        ((api.androidx.core.util.SparseBooleanArrayKt$keyIterator$1) o0).$init(arg1);
        return o0;
    }

    /** plus(Landroid/util/SparseBooleanArray;Landroid/util/SparseBooleanArray;)Landroid/util/SparseBooleanArray; */
    public static Object plus(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i1 = 0, i2 = 0;
        o0 = api.android.util.SparseBooleanArray.$allocate();
        i1 = ((api.android.util.SparseBooleanArray) arg1).size();
        i2 = ((api.android.util.SparseBooleanArray) arg2).size();
        i1 = i1 + i2;
        ((api.android.util.SparseBooleanArray) o0).$init(i1);
        api.androidx.core.util.SparseBooleanArrayKt.putAll(o0, arg1);
        api.androidx.core.util.SparseBooleanArrayKt.putAll(o0, arg2);
        return o0;
    }

    /** putAll(Landroid/util/SparseBooleanArray;Landroid/util/SparseBooleanArray;)V */
    public static void putAll(Object arg1, Object arg2) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.android.util.SparseBooleanArray) arg2).size();
                    i1 = 0;
                    o1 = null;
                case 1:
                    if (i1 >= i0) { block = 3; continue; }
                case 2:
                    i2 = ((api.android.util.SparseBooleanArray) arg2).keyAt(i1);
                    i3 = ((api.android.util.SparseBooleanArray) arg2).valueAt(i1);
                    ((api.android.util.SparseBooleanArray) arg1).put(i2, i3);
                    i1 = i1 + 1;
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }

    /** remove(Landroid/util/SparseBooleanArray;IZ)Z */
    public static int remove(Object arg1, int arg2, int arg3) throws Throwable {
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.android.util.SparseBooleanArray) arg1).indexOfKey(arg2);
                    if (i0 < 0) { block = 3; continue; }
                case 1:
                    i0 = ((api.android.util.SparseBooleanArray) arg1).valueAt(i0);
                    if (arg3 != i0) { block = 3; continue; }
                case 2:
                    ((api.android.util.SparseBooleanArray) arg1).delete(arg2);
                    iA0 = 1;
                    return iA0;
                case 3:
                    iA0 = 0;
                    arg1 = null;
                    return iA0;
            }
        }
    }

    /** set(Landroid/util/SparseBooleanArray;IZ)V */
    public static void set(Object arg1, int arg2, int arg3) throws Throwable {
        ((api.android.util.SparseBooleanArray) arg1).put(arg2, arg3);
        return;
    }

    /** valueIterator(Landroid/util/SparseBooleanArray;)Ln6/o; */
    public static Object valueIterator(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.core.util.SparseBooleanArrayKt$valueIterator$1.$allocate();
        ((api.androidx.core.util.SparseBooleanArrayKt$valueIterator$1) o0).$init(arg1);
        return o0;
    }
}
