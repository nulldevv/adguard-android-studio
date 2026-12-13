package com.fasterxml.jackson.core.sym;

/* JADX INFO: loaded from: classes2.dex */
public final class Name2 extends Name {

    /* JADX INFO: renamed from: q1 */
    private final int f11535q1;

    /* JADX INFO: renamed from: q2 */
    private final int f11536q2;

    public Name2(String str, int i9, int i10, int i11) {
        super(str, i9);
        this.f11535q1 = i10;
        this.f11536q2 = i11;
    }

    @Override // com.fasterxml.jackson.core.sym.Name
    public boolean equals(int i9) {
        return false;
    }

    @Override // com.fasterxml.jackson.core.sym.Name
    public boolean equals(int i9, int i10, int i11) {
        return false;
    }

    @Override // com.fasterxml.jackson.core.sym.Name
    public boolean equals(int i9, int i10) {
        return i9 == this.f11535q1 && i10 == this.f11536q2;
    }

    @Override // com.fasterxml.jackson.core.sym.Name
    public boolean equals(int[] iArr, int i9) {
        return i9 == 2 && iArr[0] == this.f11535q1 && iArr[1] == this.f11536q2;
    }
}
