package p501u9;

import java.util.BitSet;

/* JADX INFO: renamed from: u9.i0, reason: use source file name */
/* JADX INFO: compiled from: NXTRecord.java */
/* JADX INFO: loaded from: classes3.dex */
public class NXTRecord extends Record {

    /* JADX INFO: renamed from: m */
    public Name3 f40504m;

    /* JADX INFO: renamed from: n */
    public BitSet f40505n;

    @Override // p501u9.Record
    /* JADX INFO: renamed from: A */
    public void mo38480A(DNSOutput dNSOutput, Compression2 compression2, boolean z9) {
        this.f40504m.m38650A(dNSOutput, null, z9);
        int length = this.f40505n.length();
        int i10 = 0;
        for (int i11 = 0; i11 < length; i11++) {
            i10 |= this.f40505n.get(i11) ? 1 << (7 - (i11 % 8)) : 0;
            if (i11 % 8 == 7 || i11 == length - 1) {
                dNSOutput.m38749l(i10);
                i10 = 0;
            }
        }
    }

    @Override // p501u9.Record
    /* JADX INFO: renamed from: o */
    public Record mo38486o() {
        return new NXTRecord();
    }

    @Override // p501u9.Record
    /* JADX INFO: renamed from: y */
    public void mo38487y(DNSInput dNSInput) throws WireParseException {
        this.f40504m = new Name3(dNSInput);
        this.f40505n = new BitSet();
        int iM38722k = dNSInput.m38722k();
        for (int i10 = 0; i10 < iM38722k; i10++) {
            int iM38721j = dNSInput.m38721j();
            for (int i11 = 0; i11 < 8; i11++) {
                if (((1 << (7 - i11)) & iM38721j) != 0) {
                    this.f40505n.set((i10 * 8) + i11);
                }
            }
        }
    }

    @Override // p501u9.Record
    /* JADX INFO: renamed from: z */
    public String mo38488z() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f40504m);
        int length = this.f40505n.length();
        for (short s10 = 0; s10 < length; s10 = (short) (s10 + 1)) {
            if (this.f40505n.get(s10)) {
                stringBuffer.append(" ");
                stringBuffer.append(Type2.m38589d(s10));
            }
        }
        return stringBuffer.toString();
    }
}
