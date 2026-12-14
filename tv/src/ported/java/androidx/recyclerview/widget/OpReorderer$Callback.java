package androidx.recyclerview.widget;

/** OpReorderer.java */
interface OpReorderer$Callback {
    androidx.recyclerview.widget.AdapterHelper$UpdateOp obtainUpdateOp(int value, int value2, int value3, Object object);

    void recycleUpdateOp(androidx.recyclerview.widget.AdapterHelper$UpdateOp updateOp);
}
