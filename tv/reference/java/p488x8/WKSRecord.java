package p488x8;

import java.util.ArrayList;

/* JADX INFO: renamed from: x8.e1, reason: use source file name */
/* JADX INFO: compiled from: WKSRecord.java */
/* JADX INFO: loaded from: classes3.dex */
public class WKSRecord extends Record {

    /* JADX INFO: renamed from: m */
    public byte[] f21586m;

    /* JADX INFO: renamed from: n */
    public int f21587n;

    /* JADX INFO: renamed from: o */
    public int[] f21588o;

    @Override // p488x8.Record
    /* JADX INFO: renamed from: A */
    public void mo25792A(DNSOutput dNSOutput, Compression2 compression2, boolean z9) {
        dNSOutput.m26055f(this.f21586m);
        dNSOutput.m26061l(this.f21587n);
        int[] iArr = this.f21588o;
        byte[] bArr = new byte[(iArr[iArr.length - 1] / 8) + 1];
        int i9 = 0;
        while (true) {
            int[] iArr2 = this.f21588o;
            if (i9 >= iArr2.length) {
                dNSOutput.m26055f(bArr);
                return;
            }
            int i10 = iArr2[i9];
            int i11 = i10 / 8;
            bArr[i11] = (byte) ((1 << (7 - (i10 % 8))) | bArr[i11]);
            i9++;
        }
    }

    @Override // p488x8.Record
    /* JADX INFO: renamed from: p */
    public Record mo25798p() {
        return new WKSRecord();
    }

    @Override // p488x8.Record
    /* JADX INFO: renamed from: y */
    public void mo25799y(DNSInput dNSInput) {
        this.f21586m = dNSInput.m26029f(4);
        this.f21587n = dNSInput.m26033j();
        byte[] bArrM26028e = dNSInput.m26028e();
        ArrayList arrayList = new ArrayList();
        for (int i9 = 0; i9 < bArrM26028e.length; i9++) {
            for (int i10 = 0; i10 < 8; i10++) {
                if ((bArrM26028e[i9] & 255 & (1 << (7 - i10))) != 0) {
                    arrayList.add(new Integer((i9 * 8) + i10));
                }
            }
        }
        this.f21588o = new int[arrayList.size()];
        for (int i11 = 0; i11 < arrayList.size(); i11++) {
            this.f21588o[i11] = ((Integer) arrayList.get(i11)).intValue();
        }
    }

    @Override // p488x8.Record
    /* JADX INFO: renamed from: z */
    public String mo25800z() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(Address.m25936c(this.f21586m));
        stringBuffer.append(" ");
        stringBuffer.append(this.f21587n);
        for (int i9 = 0; i9 < this.f21588o.length; i9++) {
            StringBuffer stringBuffer2 = new StringBuffer();
            stringBuffer2.append(" ");
            stringBuffer2.append(this.f21588o[i9]);
            stringBuffer.append(stringBuffer2.toString());
        }
        return stringBuffer.toString();
    }
}
