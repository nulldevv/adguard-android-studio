package p501u9;

import java.io.Serializable;
import java.util.Iterator;
import java.util.TreeSet;

/* JADX INFO: renamed from: u9.Y0, reason: use source file name */
/* JADX INFO: compiled from: TypeBitmap.java */
/* JADX INFO: loaded from: classes3.dex */
public final class TypeBitmap implements Serializable {

    /* JADX INFO: renamed from: e */
    public TreeSet f40455e;

    public TypeBitmap() {
        this.f40455e = new TreeSet();
    }

    /* JADX INFO: renamed from: b */
    public static void m38602b(DNSOutput dNSOutput, TreeSet treeSet, int i10) {
        int iIntValue = ((((Integer) treeSet.last()).intValue() & 255) / 8) + 1;
        int[] iArr = new int[iIntValue];
        dNSOutput.m38749l(i10);
        dNSOutput.m38749l(iIntValue);
        Iterator it = treeSet.iterator();
        while (it.hasNext()) {
            int iIntValue2 = ((Integer) it.next()).intValue();
            int i11 = (iIntValue2 & 255) / 8;
            iArr[i11] = (1 << (7 - (iIntValue2 % 8))) | iArr[i11];
        }
        for (int i12 = 0; i12 < iIntValue; i12++) {
            dNSOutput.m38749l(iArr[i12]);
        }
    }

    /* JADX INFO: renamed from: a */
    public boolean m38603a() {
        return this.f40455e.isEmpty();
    }

    /* JADX INFO: renamed from: c */
    public void m38604c(DNSOutput dNSOutput) {
        if (this.f40455e.size() == 0) {
            return;
        }
        TreeSet treeSet = new TreeSet();
        Iterator it = this.f40455e.iterator();
        int i10 = -1;
        while (it.hasNext()) {
            int iIntValue = ((Integer) it.next()).intValue();
            int i11 = iIntValue >> 8;
            if (i11 != i10) {
                if (treeSet.size() > 0) {
                    m38602b(dNSOutput, treeSet, i10);
                    treeSet.clear();
                }
                i10 = i11;
            }
            treeSet.add(new Integer(iIntValue));
        }
        m38602b(dNSOutput, treeSet, i10);
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        Iterator it = this.f40455e.iterator();
        while (it.hasNext()) {
            stringBuffer.append(Type2.m38589d(((Integer) it.next()).intValue()));
            if (it.hasNext()) {
                stringBuffer.append(' ');
            }
        }
        return stringBuffer.toString();
    }

    public TypeBitmap(DNSInput dNSInput) throws WireParseException {
        this();
        while (dNSInput.m38722k() > 0) {
            if (dNSInput.m38722k() >= 2) {
                int iM38721j = dNSInput.m38721j();
                if (iM38721j >= -1) {
                    int iM38721j2 = dNSInput.m38721j();
                    if (iM38721j2 > dNSInput.m38722k()) {
                        throw new WireParseException("invalid bitmap");
                    }
                    for (int i10 = 0; i10 < iM38721j2; i10++) {
                        int iM38721j3 = dNSInput.m38721j();
                        if (iM38721j3 != 0) {
                            for (int i11 = 0; i11 < 8; i11++) {
                                if (((1 << (7 - i11)) & iM38721j3) != 0) {
                                    this.f40455e.add(Mnemonic.m38593j((iM38721j * 256) + (i10 * 8) + i11));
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
