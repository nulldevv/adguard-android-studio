package lowered.androidx.core.util;

/** androidx.core.util.SparseBooleanArrayKt$keyIterator$1 */
public final class SparseBooleanArrayKt$keyIterator$1 {
    /** Landroid/util/SparseBooleanArray; */
    public Object $this_keyIterator;
    public int index;

    /** <init>(Landroid/util/SparseBooleanArray;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.androidx.core.util.SparseBooleanArrayKt$keyIterator$1) self).$this_keyIterator = arg1;
        ((api.n6.I) self).$init();
        return;
    }

    /** getIndex()I */
    public static int getIndex(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.core.util.SparseBooleanArrayKt$keyIterator$1) self).index;
        return i0;
    }

    /** hasNext()Z */
    public static int hasNext(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.core.util.SparseBooleanArrayKt$keyIterator$1) self).index;
                    o1 = ((api.androidx.core.util.SparseBooleanArrayKt$keyIterator$1) self).$this_keyIterator;
                    i1 = ((api.android.util.SparseBooleanArray) o1).size();
                    if (i0 >= i1) { block = 2; continue; }
                case 1:
                    i0 = 1;
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return i0;
            }
        }
    }

    /** nextInt()I */
    public static int nextInt(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        o0 = ((api.androidx.core.util.SparseBooleanArrayKt$keyIterator$1) self).$this_keyIterator;
        i1 = ((api.androidx.core.util.SparseBooleanArrayKt$keyIterator$1) self).index;
        i2 = i1 + 1;
        ((api.androidx.core.util.SparseBooleanArrayKt$keyIterator$1) self).index = i2;
        i0 = ((api.android.util.SparseBooleanArray) o0).keyAt(i1);
        return i0;
    }

    /** setIndex(I)V */
    public static void setIndex(Object self, int arg1) throws Throwable {
        ((api.androidx.core.util.SparseBooleanArrayKt$keyIterator$1) self).index = arg1;
        return;
    }
}
