package com.fasterxml.jackson.core.sym;

/* JADX INFO: loaded from: classes2.dex */
public final class Name3 extends Name {

    /* JADX INFO: renamed from: q1 */
    private final int f11537q1;

    /* JADX INFO: renamed from: q2 */
    private final int f11538q2;

    /* JADX INFO: renamed from: q3 */
    private final int f11539q3;

    public Name3(String str, int i9, int i10, int i11, int i12) {
        super(str, i9);
        this.f11537q1 = i10;
        this.f11538q2 = i11;
        this.f11539q3 = i12;
    }

    @Override // com.fasterxml.jackson.core.sym.Name
    public boolean equals(int i9) {
        return false;
    }

    @Override // com.fasterxml.jackson.core.sym.Name
    public boolean equals(int i9, int i10) {
        return false;
    }

    @Override // com.fasterxml.jackson.core.sym.Name
    public boolean equals(int i9, int i10, int i11) {
        return this.f11537q1 == i9 && this.f11538q2 == i10 && this.f11539q3 == i11;
    }

    @Override // com.fasterxml.jackson.core.sym.Name
    public boolean equals(int[] iArr, int i9) {
        return i9 == 3 && iArr[0] == this.f11537q1 && iArr[1] == this.f11538q2 && iArr[2] == this.f11539q3;
    }
}
