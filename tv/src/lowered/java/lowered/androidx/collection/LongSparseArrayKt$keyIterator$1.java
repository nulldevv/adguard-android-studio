package lowered.androidx.collection;

/** androidx.collection.LongSparseArrayKt$keyIterator$1 */
public final class LongSparseArrayKt$keyIterator$1 {
    /** Landroidx/collection/LongSparseArray; */
    public Object $this_keyIterator;
    public int index;

    /** <init>(Landroidx/collection/LongSparseArray;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.androidx.collection.LongSparseArrayKt$keyIterator$1) self).$this_keyIterator = arg1;
        ((api.n6.J) self).$init();
        return;
    }

    /** getIndex()I */
    public static int getIndex(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.collection.LongSparseArrayKt$keyIterator$1) self).index;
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
                    i0 = ((api.androidx.collection.LongSparseArrayKt$keyIterator$1) self).index;
                    o1 = ((api.androidx.collection.LongSparseArrayKt$keyIterator$1) self).$this_keyIterator;
                    i1 = ((api.androidx.collection.LongSparseArray) o1).size();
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

    /** nextLong()J */
    public static long nextLong(Object self) throws Throwable {
        Object o0 = null;
        int i1 = 0, i2 = 0;
        long l0 = 0L;
        o0 = ((api.androidx.collection.LongSparseArrayKt$keyIterator$1) self).$this_keyIterator;
        i1 = ((api.androidx.collection.LongSparseArrayKt$keyIterator$1) self).index;
        i2 = i1 + 1;
        ((api.androidx.collection.LongSparseArrayKt$keyIterator$1) self).index = i2;
        l0 = ((api.androidx.collection.LongSparseArray) o0).keyAt(i1);
        return l0;
    }

    /** setIndex(I)V */
    public static void setIndex(Object self, int arg1) throws Throwable {
        ((api.androidx.collection.LongSparseArrayKt$keyIterator$1) self).index = arg1;
        return;
    }
}
