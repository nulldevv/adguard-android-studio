package p488x8;

import java.util.BitSet;

/* JADX INFO: renamed from: x8.i0, reason: use source file name */
/* JADX INFO: compiled from: NXTRecord.java */
/* JADX INFO: loaded from: classes3.dex */
public class NXTRecord extends Record {

    /* JADX INFO: renamed from: m */
    public Name3 f21596m;

    /* JADX INFO: renamed from: n */
    public BitSet f21597n;

    @Override // p488x8.Record
    /* JADX INFO: renamed from: A */
    public void mo25792A(DNSOutput dNSOutput, Compression2 compression2, boolean z9) {
        this.f21596m.m25962A(dNSOutput, null, z9);
        int length = this.f21597n.length();
        int i9 = 0;
        for (int i10 = 0; i10 < length; i10++) {
            i9 |= this.f21597n.get(i10) ? 1 << (7 - (i10 % 8)) : 0;
            if (i10 % 8 == 7 || i10 == length - 1) {
                dNSOutput.m26061l(i9);
                i9 = 0;
            }
        }
    }

    @Override // p488x8.Record
    /* JADX INFO: renamed from: p */
    public Record mo25798p() {
        return new NXTRecord();
    }

    @Override // p488x8.Record
    /* JADX INFO: renamed from: y */
    public void mo25799y(DNSInput dNSInput) throws WireParseException {
        this.f21596m = new Name3(dNSInput);
        this.f21597n = new BitSet();
        int iM26034k = dNSInput.m26034k();
        for (int i9 = 0; i9 < iM26034k; i9++) {
            int iM26033j = dNSInput.m26033j();
            for (int i10 = 0; i10 < 8; i10++) {
                if (((1 << (7 - i10)) & iM26033j) != 0) {
                    this.f21597n.set((i9 * 8) + i10);
                }
            }
        }
    }

    @Override // p488x8.Record
    /* JADX INFO: renamed from: z */
    public String mo25800z() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f21596m);
        int length = this.f21597n.length();
        for (short s9 = 0; s9 < length; s9 = (short) (s9 + 1)) {
            if (this.f21597n.get(s9)) {
                stringBuffer.append(" ");
                stringBuffer.append(Type2.m25901d(s9));
            }
        }
        return stringBuffer.toString();
    }
}
