package p435s5;

/* JADX INFO: renamed from: s5.b, reason: use source file name */
/* JADX INFO: compiled from: GenericGFPoly.java */
/* JADX INFO: loaded from: classes2.dex */
public final class GenericGFPoly {

    /* JADX INFO: renamed from: a */
    public final GenericGF f20234a;

    /* JADX INFO: renamed from: b */
    public final int[] f20235b;

    public GenericGFPoly(GenericGF genericGF, int[] iArr) {
        if (iArr.length == 0) {
            throw new IllegalArgumentException();
        }
        this.f20234a = genericGF;
        int length = iArr.length;
        int i9 = 1;
        if (length <= 1 || iArr[0] != 0) {
            this.f20235b = iArr;
            return;
        }
        while (i9 < length && iArr[i9] == 0) {
            i9++;
        }
        if (i9 == length) {
            this.f20235b = new int[]{0};
            return;
        }
        int[] iArr2 = new int[length - i9];
        this.f20235b = iArr2;
        System.arraycopy(iArr, i9, iArr2, 0, iArr2.length);
    }

    /* JADX INFO: renamed from: a */
    public GenericGFPoly m23899a(GenericGFPoly genericGFPoly) {
        if (!this.f20234a.equals(genericGFPoly.f20234a)) {
            throw new IllegalArgumentException("GenericGFPolys do not have same GenericGF field");
        }
        if (m23904f()) {
            return genericGFPoly;
        }
        if (genericGFPoly.m23904f()) {
            return this;
        }
        int[] iArr = this.f20235b;
        int[] iArr2 = genericGFPoly.f20235b;
        if (iArr.length <= iArr2.length) {
            iArr = iArr2;
            iArr2 = iArr;
        }
        int[] iArr3 = new int[iArr.length];
        int length = iArr.length - iArr2.length;
        System.arraycopy(iArr, 0, iArr3, 0, length);
        for (int i9 = length; i9 < iArr.length; i9++) {
            iArr3[i9] = GenericGF.m23891a(iArr2[i9 - length], iArr[i9]);
        }
        return new GenericGFPoly(this.f20234a, iArr3);
    }

    /* JADX INFO: renamed from: b */
    public GenericGFPoly[] m23900b(GenericGFPoly genericGFPoly) {
        if (!this.f20234a.equals(genericGFPoly.f20234a)) {
            throw new IllegalArgumentException("GenericGFPolys do not have same GenericGF field");
        }
        if (genericGFPoly.m23904f()) {
            throw new IllegalArgumentException("Divide by 0");
        }
        GenericGFPoly genericGFPolyM23895e = this.f20234a.m23895e();
        int iM23896f = this.f20234a.m23896f(genericGFPoly.m23901c(genericGFPoly.m23903e()));
        GenericGFPoly genericGFPolyM23899a = this;
        while (genericGFPolyM23899a.m23903e() >= genericGFPoly.m23903e() && !genericGFPolyM23899a.m23904f()) {
            int iM23903e = genericGFPolyM23899a.m23903e() - genericGFPoly.m23903e();
            int iM23898h = this.f20234a.m23898h(genericGFPolyM23899a.m23901c(genericGFPolyM23899a.m23903e()), iM23896f);
            GenericGFPoly genericGFPolyM23906h = genericGFPoly.m23906h(iM23903e, iM23898h);
            genericGFPolyM23895e = genericGFPolyM23895e.m23899a(this.f20234a.m23892b(iM23903e, iM23898h));
            genericGFPolyM23899a = genericGFPolyM23899a.m23899a(genericGFPolyM23906h);
        }
        return new GenericGFPoly[]{genericGFPolyM23895e, genericGFPolyM23899a};
    }

    /* JADX INFO: renamed from: c */
    public int m23901c(int i9) {
        int[] iArr = this.f20235b;
        return iArr[(iArr.length - 1) - i9];
    }

    /* JADX INFO: renamed from: d */
    public int[] m23902d() {
        return this.f20235b;
    }

    /* JADX INFO: renamed from: e */
    public int m23903e() {
        return this.f20235b.length - 1;
    }

    /* JADX INFO: renamed from: f */
    public boolean m23904f() {
        return this.f20235b[0] == 0;
    }

    /* JADX INFO: renamed from: g */
    public GenericGFPoly m23905g(GenericGFPoly genericGFPoly) {
        if (!this.f20234a.equals(genericGFPoly.f20234a)) {
            throw new IllegalArgumentException("GenericGFPolys do not have same GenericGF field");
        }
        if (m23904f() || genericGFPoly.m23904f()) {
            return this.f20234a.m23895e();
        }
        int[] iArr = this.f20235b;
        int length = iArr.length;
        int[] iArr2 = genericGFPoly.f20235b;
        int length2 = iArr2.length;
        int[] iArr3 = new int[(length + length2) - 1];
        for (int i9 = 0; i9 < length; i9++) {
            int i10 = iArr[i9];
            for (int i11 = 0; i11 < length2; i11++) {
                int i12 = i9 + i11;
                iArr3[i12] = GenericGF.m23891a(iArr3[i12], this.f20234a.m23898h(i10, iArr2[i11]));
            }
        }
        return new GenericGFPoly(this.f20234a, iArr3);
    }

    /* JADX INFO: renamed from: h */
    public GenericGFPoly m23906h(int i9, int i10) {
        if (i9 < 0) {
            throw new IllegalArgumentException();
        }
        if (i10 == 0) {
            return this.f20234a.m23895e();
        }
        int length = this.f20235b.length;
        int[] iArr = new int[i9 + length];
        for (int i11 = 0; i11 < length; i11++) {
            iArr[i11] = this.f20234a.m23898h(this.f20235b[i11], i10);
        }
        return new GenericGFPoly(this.f20234a, iArr);
    }

    public String toString() {
        if (m23904f()) {
            return "0";
        }
        StringBuilder sb = new StringBuilder(m23903e() * 8);
        for (int iM23903e = m23903e(); iM23903e >= 0; iM23903e--) {
            int iM23901c = m23901c(iM23903e);
            if (iM23901c != 0) {
                if (iM23901c < 0) {
                    if (iM23903e == m23903e()) {
                        sb.append("-");
                    } else {
                        sb.append(" - ");
                    }
                    iM23901c = -iM23901c;
                } else if (sb.length() > 0) {
                    sb.append(" + ");
                }
                if (iM23903e == 0 || iM23901c != 1) {
                    int iM23897g = this.f20234a.m23897g(iM23901c);
                    if (iM23897g == 0) {
                        sb.append('1');
                    } else if (iM23897g == 1) {
                        sb.append('a');
                    } else {
                        sb.append("a^");
                        sb.append(iM23897g);
                    }
                }
                if (iM23903e != 0) {
                    if (iM23903e == 1) {
                        sb.append('x');
                    } else {
                        sb.append("x^");
                        sb.append(iM23903e);
                    }
                }
            }
        }
        return sb.toString();
    }
}
