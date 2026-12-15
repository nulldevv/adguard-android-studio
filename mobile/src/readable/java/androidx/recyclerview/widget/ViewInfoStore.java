package androidx.recyclerview.widget;

import androidx.collection.LongSparseArray;
import androidx.collection.SimpleArrayMap;
import androidx.recyclerview.widget.RecyclerView$ViewHolder;
import androidx.recyclerview.widget.RecyclerView$ItemAnimator$ItemHolderInfo;
import androidx.recyclerview.widget.ViewInfoStore$InfoRecord;
import androidx.recyclerview.widget.ViewInfoStore$ProcessCallback;

class ViewInfoStore {
    private static final boolean DEBUG = false;
    final SimpleArrayMap mLayoutHolderMap = new SimpleArrayMap();
    final LongSparseArray mOldChangedHolders = new LongSparseArray();

    public ViewInfoStore() {
    }

    private RecyclerView$ItemAnimator$ItemHolderInfo popFromLayoutStep(RecyclerView$ViewHolder viewHolder, int number) {
        int number2 = this.mLayoutHolderMap.indexOfKey(viewHolder);
        if (number2 < 0) {
            return null;
        } else {
            ViewInfoStore$InfoRecord infoRecord = (ViewInfoStore$InfoRecord)this.mLayoutHolderMap.valueAt(number2);
            if (infoRecord != null) {
                int number3 = infoRecord.flags;
                if ((number3 & number) != 0) {
                    number3 = ~number & number3;
                    infoRecord.flags = number3;
                    RecyclerView$ItemAnimator$ItemHolderInfo itemHolderInfo;
                    if (number == 4) {
                        itemHolderInfo = infoRecord.preInfo;
                    } else {
                        if (number != 8) {
                            throw new IllegalArgumentException("Must provide flag PRE or POST");
                        }

                        itemHolderInfo = infoRecord.postInfo;
                    }

                    if ((number3 & 12) == 0) {
                        this.mLayoutHolderMap.removeAt(number2);
                        ViewInfoStore$InfoRecord.recycle(infoRecord);
                    }

                    return itemHolderInfo;
                }
            }

            return null;
        }
    }

    public void addToAppearedInPreLayoutHolders(RecyclerView$ViewHolder viewHolder, RecyclerView$ItemAnimator$ItemHolderInfo itemHolderInfo) {
        ViewInfoStore$InfoRecord infoRecord = (ViewInfoStore$InfoRecord)this.mLayoutHolderMap.get(viewHolder);
        ViewInfoStore$InfoRecord infoRecord2 = infoRecord;
        if (infoRecord == null) {
            infoRecord2 = ViewInfoStore$InfoRecord.obtain();
            this.mLayoutHolderMap.put(viewHolder, infoRecord2);
        }

        infoRecord2.flags |= 2;
        infoRecord2.preInfo = itemHolderInfo;
    }

    public void addToDisappearedInLayout(RecyclerView$ViewHolder viewHolder) {
        ViewInfoStore$InfoRecord infoRecord = (ViewInfoStore$InfoRecord)this.mLayoutHolderMap.get(viewHolder);
        ViewInfoStore$InfoRecord infoRecord2 = infoRecord;
        if (infoRecord == null) {
            infoRecord2 = ViewInfoStore$InfoRecord.obtain();
            this.mLayoutHolderMap.put(viewHolder, infoRecord2);
        }

        infoRecord2.flags |= 1;
    }

    public void addToOldChangeHolders(long number, RecyclerView$ViewHolder viewHolder) {
        this.mOldChangedHolders.put(number, viewHolder);
    }

    public void addToPostLayout(RecyclerView$ViewHolder viewHolder, RecyclerView$ItemAnimator$ItemHolderInfo itemHolderInfo) {
        ViewInfoStore$InfoRecord infoRecord = (ViewInfoStore$InfoRecord)this.mLayoutHolderMap.get(viewHolder);
        ViewInfoStore$InfoRecord infoRecord2 = infoRecord;
        if (infoRecord == null) {
            infoRecord2 = ViewInfoStore$InfoRecord.obtain();
            this.mLayoutHolderMap.put(viewHolder, infoRecord2);
        }

        infoRecord2.postInfo = itemHolderInfo;
        infoRecord2.flags |= 8;
    }

    public void addToPreLayout(RecyclerView$ViewHolder viewHolder, RecyclerView$ItemAnimator$ItemHolderInfo itemHolderInfo) {
        ViewInfoStore$InfoRecord infoRecord = (ViewInfoStore$InfoRecord)this.mLayoutHolderMap.get(viewHolder);
        ViewInfoStore$InfoRecord infoRecord2 = infoRecord;
        if (infoRecord == null) {
            infoRecord2 = ViewInfoStore$InfoRecord.obtain();
            this.mLayoutHolderMap.put(viewHolder, infoRecord2);
        }

        infoRecord2.preInfo = itemHolderInfo;
        infoRecord2.flags |= 4;
    }

    public void clear() {
        this.mLayoutHolderMap.clear();
        this.mOldChangedHolders.clear();
    }

    public RecyclerView$ViewHolder getFromOldChangeHolders(long number) {
        return (RecyclerView$ViewHolder)this.mOldChangedHolders.get(number);
    }

    public boolean isDisappearing(RecyclerView$ViewHolder viewHolder) {
        ViewInfoStore$InfoRecord infoRecord = (ViewInfoStore$InfoRecord)this.mLayoutHolderMap.get(viewHolder);
        if (infoRecord != null) {
            int number = infoRecord.flags;
            boolean flag = true;
            if ((number & 1) != 0) {
                return flag;
            }
        }

        return false;
    }

    public boolean isInPreLayout(RecyclerView$ViewHolder viewHolder) {
        ViewInfoStore$InfoRecord infoRecord = (ViewInfoStore$InfoRecord)this.mLayoutHolderMap.get(viewHolder);
        boolean flag = infoRecord != null && (infoRecord.flags & 4) != 0;

        return flag;
    }

    public void onDetach() {
        ViewInfoStore$InfoRecord.drainCache();
    }

    public void onViewDetached(RecyclerView$ViewHolder viewHolder) {
        this.removeFromDisappearedInLayout(viewHolder);
    }

    public RecyclerView$ItemAnimator$ItemHolderInfo popFromPostLayout(RecyclerView$ViewHolder viewHolder) {
        return this.popFromLayoutStep(viewHolder, 8);
    }

    public RecyclerView$ItemAnimator$ItemHolderInfo popFromPreLayout(RecyclerView$ViewHolder viewHolder) {
        return this.popFromLayoutStep(viewHolder, 4);
    }

    public void process(ViewInfoStore$ProcessCallback processCallback) {
        for (int index = this.mLayoutHolderMap.size() - 1; index >= 0; index--) {
            RecyclerView$ViewHolder viewHolder = (RecyclerView$ViewHolder)this.mLayoutHolderMap.keyAt(index);
            ViewInfoStore$InfoRecord infoRecord = (ViewInfoStore$InfoRecord)this.mLayoutHolderMap.removeAt(index);
            int number = infoRecord.flags;
            if ((number & 3) == 3) {
                processCallback.unused(viewHolder);
            } else if ((number & 1) != 0) {
                RecyclerView$ItemAnimator$ItemHolderInfo itemHolderInfo = infoRecord.preInfo;
                if (itemHolderInfo == null) {
                    processCallback.unused(viewHolder);
                } else {
                    processCallback.processDisappeared(viewHolder, itemHolderInfo, infoRecord.postInfo);
                }
            } else if ((number & 14) == 14) {
                processCallback.processAppeared(viewHolder, infoRecord.preInfo, infoRecord.postInfo);
            } else if ((number & 12) == 12) {
                processCallback.processPersistent(viewHolder, infoRecord.preInfo, infoRecord.postInfo);
            } else if ((number & 4) != 0) {
                processCallback.processDisappeared(viewHolder, infoRecord.preInfo, null);
            } else if ((number & 8) != 0) {
                processCallback.processAppeared(viewHolder, infoRecord.preInfo, infoRecord.postInfo);
            }

            ViewInfoStore$InfoRecord.recycle(infoRecord);
        }
    }

    public void removeFromDisappearedInLayout(RecyclerView$ViewHolder viewHolder) {
        ViewInfoStore$InfoRecord infoRecord = (ViewInfoStore$InfoRecord)this.mLayoutHolderMap.get(viewHolder);
        if (infoRecord != null) {
            infoRecord.flags &= -2;
        }
    }

    public void removeViewHolder(RecyclerView$ViewHolder viewHolder) {
        for (int index = this.mOldChangedHolders.size() - 1; index >= 0; index--) {
            if (viewHolder == this.mOldChangedHolders.valueAt(index)) {
                this.mOldChangedHolders.removeAt(index);
                break;
            }
        }

        ViewInfoStore$InfoRecord infoRecord = (ViewInfoStore$InfoRecord)this.mLayoutHolderMap.remove(viewHolder);
        if (infoRecord != null) {
            ViewInfoStore$InfoRecord.recycle(infoRecord);
        }
    }
}
