package com.fasterxml.jackson.core.sym;

/* JADX INFO: loaded from: classes2.dex */
public final class Name2 extends Name {

    /* JADX INFO: renamed from: q1 */
    private final int f25922q1;

    /* JADX INFO: renamed from: q2 */
    private final int f25923q2;

    public Name2(String str, int i10, int i11, int i12) {
        super(str, i10);
        this.f25922q1 = i11;
        this.f25923q2 = i12;
    }

    @Override // com.fasterxml.jackson.core.sym.Name
    public boolean equals(int i10) {
        return false;
    }

    @Override // com.fasterxml.jackson.core.sym.Name
    public boolean equals(int i10, int i11, int i12) {
        return false;
    }

    @Override // com.fasterxml.jackson.core.sym.Name
    public boolean equals(int i10, int i11) {
        return i10 == this.f25922q1 && i11 == this.f25923q2;
    }

    @Override // com.fasterxml.jackson.core.sym.Name
    public boolean equals(int[] iArr, int i10) {
        return i10 == 2 && iArr[0] == this.f25922q1 && iArr[1] == this.f25923q2;
    }
}
