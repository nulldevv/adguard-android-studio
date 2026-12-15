package androidx.recyclerview.widget;

import android.database.Observable;
import androidx.recyclerview.widget.RecyclerView$AdapterDataObserver;

/** RecyclerView.java */
class RecyclerView$AdapterDataObservable extends Observable {
    public RecyclerView$AdapterDataObservable() {
    }

    public boolean hasObservers() {
        return super.mObservers.isEmpty() ^ true;
    }

    public void notifyChanged() {
        for (int index = super.mObservers.size() - 1; index >= 0; index--) {
            ((RecyclerView$AdapterDataObserver)super.mObservers.get(index)).onChanged();
        }
    }

    public void notifyItemMoved(int number, int number2) {
        for (int index = super.mObservers.size() - 1; index >= 0; index--) {
            ((RecyclerView$AdapterDataObserver)super.mObservers.get(index)).onItemRangeMoved(number, number2, 1);
        }
    }

    public void notifyItemRangeChanged(int number, int number2) {
        this.notifyItemRangeChanged(number, number2, null);
    }

    public void notifyItemRangeChanged(int number, int number2, Object value) {
        for (int index = super.mObservers.size() - 1; index >= 0; index--) {
            ((RecyclerView$AdapterDataObserver)super.mObservers.get(index)).onItemRangeChanged(number, number2, value);
        }
    }

    public void notifyItemRangeInserted(int number, int number2) {
        for (int index = super.mObservers.size() - 1; index >= 0; index--) {
            ((RecyclerView$AdapterDataObserver)super.mObservers.get(index)).onItemRangeInserted(number, number2);
        }
    }

    public void notifyItemRangeRemoved(int number, int number2) {
        for (int index = super.mObservers.size() - 1; index >= 0; index--) {
            ((RecyclerView$AdapterDataObserver)super.mObservers.get(index)).onItemRangeRemoved(number, number2);
        }
    }
}
