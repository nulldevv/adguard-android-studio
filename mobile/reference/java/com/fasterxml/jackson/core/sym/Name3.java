package com.fasterxml.jackson.core.sym;

/* JADX INFO: loaded from: classes2.dex */
public final class Name3 extends Name {

    /* JADX INFO: renamed from: q1 */
    private final int f25924q1;

    /* JADX INFO: renamed from: q2 */
    private final int f25925q2;

    /* JADX INFO: renamed from: q3 */
    private final int f25926q3;

    public Name3(String str, int i10, int i11, int i12, int i13) {
        super(str, i10);
        this.f25924q1 = i11;
        this.f25925q2 = i12;
        this.f25926q3 = i13;
    }

    @Override // com.fasterxml.jackson.core.sym.Name
    public boolean equals(int i10) {
        return false;
    }

    @Override // com.fasterxml.jackson.core.sym.Name
    public boolean equals(int i10, int i11) {
        return false;
    }

    @Override // com.fasterxml.jackson.core.sym.Name
    public boolean equals(int i10, int i11, int i12) {
        return this.f25924q1 == i10 && this.f25925q2 == i11 && this.f25926q3 == i12;
    }

    @Override // com.fasterxml.jackson.core.sym.Name
    public boolean equals(int[] iArr, int i10) {
        return i10 == 3 && iArr[0] == this.f25924q1 && iArr[1] == this.f25925q2 && iArr[2] == this.f25926q3;
    }
}
