package androidx.arch.core.internal;

/** SafeIterableMap.java */
abstract class SafeIterableMap$ListIterator extends androidx.arch.core.internal.SafeIterableMap$SupportRemove implements java.util.Iterator {
    androidx.arch.core.internal.SafeIterableMap$Entry mExpectedEnd;
    androidx.arch.core.internal.SafeIterableMap$Entry mNext;

    public SafeIterableMap$ListIterator(androidx.arch.core.internal.SafeIterableMap$Entry entry, androidx.arch.core.internal.SafeIterableMap$Entry entry2) {
        super();
        this.mExpectedEnd = entry2;
        this.mNext = entry;
    }

    private androidx.arch.core.internal.SafeIterableMap$Entry nextNode() {
        androidx.arch.core.internal.SafeIterableMap$Entry entry = this.mNext;
        androidx.arch.core.internal.SafeIterableMap$Entry entry2 = this.mExpectedEnd;
        if (entry == entry2) {
            return null;
        }
        if (entry2 != null) {
            return this.forward(entry);
        }
        return null;
    }

    public abstract androidx.arch.core.internal.SafeIterableMap$Entry backward(androidx.arch.core.internal.SafeIterableMap$Entry entry);

    public abstract androidx.arch.core.internal.SafeIterableMap$Entry forward(androidx.arch.core.internal.SafeIterableMap$Entry entry);

    public boolean hasNext() {
        androidx.arch.core.internal.SafeIterableMap$Entry entry = this.mNext;
        if (entry == null) {
            return false;
        }
        return true;
    }

    public Object next() {
        java.util.Map.Entry entry = this.nextTyped();
        return entry;
    }

    public java.util.Map.Entry nextTyped() {
        androidx.arch.core.internal.SafeIterableMap$Entry entry = this.mNext;
        androidx.arch.core.internal.SafeIterableMap$Entry entry2 = this.nextNode();
        this.mNext = entry2;
        return entry;
    }

    public void supportRemove(androidx.arch.core.internal.SafeIterableMap$Entry entry) {
        androidx.arch.core.internal.SafeIterableMap$Entry entry2 = this.mExpectedEnd;
        if (entry2 != entry) {
            androidx.arch.core.internal.SafeIterableMap$Entry entry3 = this.mExpectedEnd;
            if (entry3 != entry) {
                androidx.arch.core.internal.SafeIterableMap$Entry entry4 = this.mNext;
                if (entry4 != entry) {
                    return;
                }
                androidx.arch.core.internal.SafeIterableMap$Entry entry5 = this.nextNode();
                this.mNext = entry5;
                return;
            }
            androidx.arch.core.internal.SafeIterableMap$Entry entry6 = this.backward(entry3);
            this.mExpectedEnd = entry6;
            androidx.arch.core.internal.SafeIterableMap$Entry entry7 = this.mNext;
            if (entry7 != entry) {
                return;
            }
            androidx.arch.core.internal.SafeIterableMap$Entry entry8 = this.nextNode();
            this.mNext = entry8;
            return;
        }
        androidx.arch.core.internal.SafeIterableMap$Entry entry9 = this.mNext;
        if (entry != entry9) {
            androidx.arch.core.internal.SafeIterableMap$Entry entry10 = this.mExpectedEnd;
            if (entry10 != entry) {
                androidx.arch.core.internal.SafeIterableMap$Entry entry11 = this.mNext;
                if (entry11 != entry) {
                    return;
                }
                androidx.arch.core.internal.SafeIterableMap$Entry entry12 = this.nextNode();
                this.mNext = entry12;
                return;
            }
            androidx.arch.core.internal.SafeIterableMap$Entry entry13 = this.backward(entry10);
            this.mExpectedEnd = entry13;
            androidx.arch.core.internal.SafeIterableMap$Entry entry14 = this.mNext;
            if (entry14 != entry) {
                return;
            }
            androidx.arch.core.internal.SafeIterableMap$Entry entry15 = this.nextNode();
            this.mNext = entry15;
            return;
        }
        this.mNext = null;
        this.mExpectedEnd = null;
        androidx.arch.core.internal.SafeIterableMap$Entry entry16 = this.mExpectedEnd;
        if (entry16 != entry) {
            androidx.arch.core.internal.SafeIterableMap$Entry entry17 = this.mNext;
            if (entry17 != entry) {
                return;
            }
            androidx.arch.core.internal.SafeIterableMap$Entry entry18 = this.nextNode();
            this.mNext = entry18;
            return;
        }
        androidx.arch.core.internal.SafeIterableMap$Entry entry19 = this.backward(entry16);
        this.mExpectedEnd = entry19;
        androidx.arch.core.internal.SafeIterableMap$Entry entry20 = this.mNext;
        if (entry20 != entry) {
            return;
        }
        androidx.arch.core.internal.SafeIterableMap$Entry entry21 = this.nextNode();
        this.mNext = entry21;
    }
}
