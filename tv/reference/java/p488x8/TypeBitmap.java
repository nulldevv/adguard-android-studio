package p488x8;

import java.io.Serializable;
import java.util.Iterator;
import java.util.TreeSet;

/* JADX INFO: renamed from: x8.Y0, reason: use source file name */
/* JADX INFO: compiled from: TypeBitmap.java */
/* JADX INFO: loaded from: classes3.dex */
public final class TypeBitmap implements Serializable {

    /* JADX INFO: renamed from: e */
    public TreeSet f21547e;

    public TypeBitmap() {
        this.f21547e = new TreeSet();
    }

    /* JADX INFO: renamed from: b */
    public static void m25914b(DNSOutput dNSOutput, TreeSet treeSet, int i9) {
        int iIntValue = ((((Integer) treeSet.last()).intValue() & 255) / 8) + 1;
        int[] iArr = new int[iIntValue];
        dNSOutput.m26061l(i9);
        dNSOutput.m26061l(iIntValue);
        Iterator it = treeSet.iterator();
        while (it.hasNext()) {
            int iIntValue2 = ((Integer) it.next()).intValue();
            int i10 = (iIntValue2 & 255) / 8;
            iArr[i10] = (1 << (7 - (iIntValue2 % 8))) | iArr[i10];
        }
        for (int i11 = 0; i11 < iIntValue; i11++) {
            dNSOutput.m26061l(iArr[i11]);
        }
    }

    /* JADX INFO: renamed from: a */
    public boolean m25915a() {
        return this.f21547e.isEmpty();
    }

    /* JADX INFO: renamed from: c */
    public void m25916c(DNSOutput dNSOutput) {
        if (this.f21547e.size() == 0) {
            return;
        }
        TreeSet treeSet = new TreeSet();
        Iterator it = this.f21547e.iterator();
        int i9 = -1;
        while (it.hasNext()) {
            int iIntValue = ((Integer) it.next()).intValue();
            int i10 = iIntValue >> 8;
            if (i10 != i9) {
                if (treeSet.size() > 0) {
                    m25914b(dNSOutput, treeSet, i9);
                    treeSet.clear();
                }
                i9 = i10;
            }
            treeSet.add(new Integer(iIntValue));
        }
        m25914b(dNSOutput, treeSet, i9);
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        Iterator it = this.f21547e.iterator();
        while (it.hasNext()) {
            stringBuffer.append(Type2.m25901d(((Integer) it.next()).intValue()));
            if (it.hasNext()) {
                stringBuffer.append(' ');
            }
        }
        return stringBuffer.toString();
    }

    public TypeBitmap(DNSInput dNSInput) throws WireParseException {
        this();
        while (dNSInput.m26034k() > 0) {
            if (dNSInput.m26034k() >= 2) {
                int iM26033j = dNSInput.m26033j();
                if (iM26033j >= -1) {
                    int iM26033j2 = dNSInput.m26033j();
                    if (iM26033j2 > dNSInput.m26034k()) {
                        throw new WireParseException("invalid bitmap");
                    }
                    for (int i9 = 0; i9 < iM26033j2; i9++) {
                        int iM26033j3 = dNSInput.m26033j();
                        if (iM26033j3 != 0) {
                            for (int i10 = 0; i10 < 8; i10++) {
                                if (((1 << (7 - i10)) & iM26033j3) != 0) {
                                    this.f21547e.add(Mnemonic.m25905j((iM26033j * 256) + (i9 * 8) + i10));
                                }
                            }
                        }
                    }
                } else {
                    throw new WireParseException("invalid ordering");
                }
            } else {
                throw new WireParseException("invalid bitmap descriptor");
            }
        }
    }
}
