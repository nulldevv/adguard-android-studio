package com.fasterxml.jackson.core.sym;

/* JADX INFO: loaded from: classes2.dex */
public abstract class Name {
    protected final int _hashCode;
    protected final String _name;

    public Name(String str, int i9) {
        this._name = str;
        this._hashCode = i9;
    }

    public abstract boolean equals(int i9);

    public abstract boolean equals(int i9, int i10);

    public abstract boolean equals(int i9, int i10, int i11);

    public boolean equals(Object obj) {
        return obj == this;
    }

    public abstract boolean equals(int[] iArr, int i9);

    public String getName() {
        return this._name;
    }

    public final int hashCode() {
        return this._hashCode;
    }

    public String toString() {
        return this._name;
    }
}
