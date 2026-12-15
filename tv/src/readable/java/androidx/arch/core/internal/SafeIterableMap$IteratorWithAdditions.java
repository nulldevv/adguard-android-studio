package androidx.arch.core.internal;

import androidx.arch.core.internal.SafeIterableMap$Entry;
import androidx.arch.core.internal.SafeIterableMap$SupportRemove;
import java.util.Iterator;

/** SafeIterableMap.java */
public class SafeIterableMap$IteratorWithAdditions extends SafeIterableMap$SupportRemove implements Iterator {
    private boolean mBeforeStart;
    private SafeIterableMap$Entry mCurrent;
    final SafeIterableMap this$0;

    public SafeIterableMap$IteratorWithAdditions(SafeIterableMap this$0) {
        this.this$0 = this$0;
        this.mBeforeStart = true;
    }

    public boolean hasNext() {
        boolean mBeforeStart = this.mBeforeStart;
        boolean flag = false;
        boolean flag2 = false;
        if (mBeforeStart) {
            if (this.this$0.mStart != null) {
                flag2 = true;
            }

            return flag2;
        } else {
            SafeIterableMap$Entry mCurrent = this.mCurrent;
            flag2 = flag;
            if (mCurrent != null) {
                flag2 = flag;
                if (mCurrent.mNext != null) {
                    flag2 = true;
                }
            }

            return flag2;
        }
    }

    public java.util.Map.Entry next() {
        if (this.mBeforeStart) {
            this.mBeforeStart = false;
            this.mCurrent = this.this$0.mStart;
        } else {
            SafeIterableMap$Entry mCurrent = this.mCurrent;
            if (mCurrent != null) {
                mCurrent = mCurrent.mNext;
            } else {
                mCurrent = null;
            }

            this.mCurrent = mCurrent;
        }

        return this.mCurrent;
    }

    public void supportRemove(SafeIterableMap$Entry mCurrent) {
        SafeIterableMap$Entry mCurrent2 = this.mCurrent;
        if (mCurrent == mCurrent2) {
            mCurrent = mCurrent2.mPrevious;
            this.mCurrent = mCurrent;
            boolean flag = mCurrent == null;

            this.mBeforeStart = flag;
        }
    }
}
