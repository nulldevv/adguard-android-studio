package androidx.transition;

/** TransitionValuesMaps.java */
class TransitionValuesMaps {
    final android.util.SparseArray mIdValues;
    final androidx.collection.LongSparseArray mItemIdValues;
    final androidx.collection.ArrayMap mNameValues;
    final androidx.collection.ArrayMap mViewValues;

    public TransitionValuesMaps() {
        androidx.collection.ArrayMap arrayMap = new androidx.collection.ArrayMap();
        this.mViewValues = arrayMap;
        android.util.SparseArray sparseArray = new android.util.SparseArray();
        this.mIdValues = sparseArray;
        androidx.collection.LongSparseArray longSparseArray = new androidx.collection.LongSparseArray();
        this.mItemIdValues = longSparseArray;
        androidx.collection.ArrayMap arrayMap2 = new androidx.collection.ArrayMap();
        this.mNameValues = arrayMap2;
    }
}
