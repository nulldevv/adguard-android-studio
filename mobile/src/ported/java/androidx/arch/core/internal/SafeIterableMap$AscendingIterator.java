package androidx.arch.core.internal;

/** SafeIterableMap.java */
class SafeIterableMap$AscendingIterator extends androidx.arch.core.internal.SafeIterableMap$ListIterator {
    public SafeIterableMap$AscendingIterator(androidx.arch.core.internal.SafeIterableMap$Entry entry, androidx.arch.core.internal.SafeIterableMap$Entry entry2) {
        super(entry, entry2);
    }

    public androidx.arch.core.internal.SafeIterableMap$Entry backward(androidx.arch.core.internal.SafeIterableMap$Entry entry) {
        return entry.mPrevious;
    }

    public androidx.arch.core.internal.SafeIterableMap$Entry forward(androidx.arch.core.internal.SafeIterableMap$Entry entry) {
        return entry.mNext;
    }
}
