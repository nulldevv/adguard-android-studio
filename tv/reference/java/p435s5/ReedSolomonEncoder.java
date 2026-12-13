package p435s5;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: s5.c, reason: use source file name */
/* JADX INFO: compiled from: ReedSolomonEncoder.java */
/* JADX INFO: loaded from: classes2.dex */
public final class ReedSolomonEncoder {

    /* JADX INFO: renamed from: a */
    public final GenericGF f20236a;

    /* JADX INFO: renamed from: b */
    public final List<GenericGFPoly> f20237b;

    public ReedSolomonEncoder(GenericGF genericGF) {
        this.f20236a = genericGF;
        ArrayList arrayList = new ArrayList();
        this.f20237b = arrayList;
        arrayList.add(new GenericGFPoly(genericGF, new int[]{1}));
    }

    /* JADX INFO: renamed from: a */
    public final GenericGFPoly m23907a(int i9) {
        if (i9 >= this.f20237b.size()) {
            List<GenericGFPoly> list = this.f20237b;
            GenericGFPoly genericGFPolyM23905g = list.get(list.size() - 1);
            for (int size = this.f20237b.size(); size <= i9; size++) {
                GenericGF genericGF = this.f20236a;
                genericGFPolyM23905g = genericGFPolyM23905g.m23905g(new GenericGFPoly(genericGF, new int[]{1, genericGF.m23893c((size - 1) + genericGF.m23894d())}));
                this.f20237b.add(genericGFPolyM23905g);
            }
        }
        return this.f20237b.get(i9);
    }

    /* JADX INFO: renamed from: b */
    public void m23908b(int[] iArr, int i9) {
        if (i9 == 0) {
            throw new IllegalArgumentException("No error correction bytes");
        }
        int length = iArr.length - i9;
        if (length <= 0) {
            throw new IllegalArgumentException("No data bytes provided");
        }
        GenericGFPoly genericGFPolyM23907a = m23907a(i9);
        int[] iArr2 = new int[length];
        System.arraycopy(iArr, 0, iArr2, 0, length);
        int[] iArrM23902d = new GenericGFPoly(this.f20236a, iArr2).m23906h(i9, 1).m23900b(genericGFPolyM23907a)[1].m23902d();
        int length2 = i9 - iArrM23902d.length;
        for (int i10 = 0; i10 < length2; i10++) {
            iArr[length + i10] = 0;
        }
        System.arraycopy(iArrM23902d, 0, iArr, length + length2, iArrM23902d.length);
    }
}
