package androidx.constraintlayout.core;

import androidx.constraintlayout.core.Pools$Pool;

/** Pools.java */
class Pools$SimplePool implements Pools$Pool {
    private final Object[] mPool;
    private int mPoolSize;

    public Pools$SimplePool(int number) {
        if (number > 0) {
            this.mPool = new Object[number];
        } else {
            throw new IllegalArgumentException("The max pool size must be > 0");
        }
    }

    private boolean isInPool(Object value) {
        for (int index = 0; index < this.mPoolSize; index++) {
            if (this.mPool[index] == value) {
                return true;
            }
        }

        return false;
    }

    public Object acquire() {
        int mPoolSize = this.mPoolSize;
        if (mPoolSize > 0) {
            int number = mPoolSize - 1;
            Object[] mPool = this.mPool;
            Object value = mPool[number];
            mPool[number] = null;
            this.mPoolSize = mPoolSize - 1;
            return value;
        } else {
            return null;
        }
    }

    public boolean release(Object value) {
        int mPoolSize = this.mPoolSize;
        Object[] mPool = this.mPool;
        if (mPoolSize < mPool.length) {
            mPool[mPoolSize] = value;
            this.mPoolSize = mPoolSize + 1;
            return true;
        } else {
            return false;
        }
    }

    public void releaseAll(Object[] items, int number) {
        int number2 = number;
        if (number > items.length) {
            number2 = items.length;
        }

        for (int index = 0; index < number2; index++) {
            Object value = items[index];
            int mPoolSize = this.mPoolSize;
            Object[] mPool = this.mPool;
            if (mPoolSize < mPool.length) {
                mPool[mPoolSize] = value;
                this.mPoolSize = mPoolSize + 1;
            }
        }
    }
}
