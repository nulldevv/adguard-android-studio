package androidx.recyclerview.widget;

/** AdapterHelper.java */
interface AdapterHelper$Callback {
    androidx.recyclerview.widget.RecyclerView$ViewHolder findViewHolder(int value);

    void markViewHoldersUpdated(int value, int value2, Object object);

    void offsetPositionsForAdd(int value, int value2);

    void offsetPositionsForMove(int value, int value2);

    void offsetPositionsForRemovingInvisible(int value, int value2);

    void offsetPositionsForRemovingLaidOutOrNewView(int value, int value2);

    void onDispatchFirstPass(androidx.recyclerview.widget.AdapterHelper$UpdateOp updateOp);

    void onDispatchSecondPass(androidx.recyclerview.widget.AdapterHelper$UpdateOp updateOp);
}
