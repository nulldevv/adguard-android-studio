package com.fasterxml.jackson.core.sym;

/* JADX INFO: loaded from: classes2.dex */
public final class Name1 extends Name {
    private static final Name1 EMPTY = new Name1("", 0, 0);

    /* JADX INFO: renamed from: q */
    private final int f11534q;

    public Name1(String str, int i9, int i10) {
        super(str, i9);
        this.f11534q = i10;
    }

    public static Name1 getEmptyName() {
        return EMPTY;
    }

    @Override // com.fasterxml.jackson.core.sym.Name
    public boolean equals(int i9, int i10, int i11) {
        return false;
    }

    @Override // com.fasterxml.jackson.core.sym.Name
    public boolean equals(int i9) {
        return i9 == this.f11534q;
    }

    @Override // com.fasterxml.jackson.core.sym.Name
    public boolean equals(int i9, int i10) {
        return i9 == this.f11534q && i10 == 0;
    }

    @Override // com.fasterxml.jackson.core.sym.Name
    public boolean equals(int[] iArr, int i9) {
        return i9 == 1 && iArr[0] == this.f11534q;
    }
}
