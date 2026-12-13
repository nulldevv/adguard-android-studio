package p501u9;

import java.util.ArrayList;

/* JADX INFO: renamed from: u9.e1, reason: use source file name */
/* JADX INFO: compiled from: WKSRecord.java */
/* JADX INFO: loaded from: classes3.dex */
public class WKSRecord extends Record {

    /* JADX INFO: renamed from: m */
    public byte[] f40494m;

    /* JADX INFO: renamed from: n */
    public int f40495n;

    /* JADX INFO: renamed from: o */
    public int[] f40496o;

    @Override // p501u9.Record
    /* JADX INFO: renamed from: A */
    public void mo38480A(DNSOutput dNSOutput, Compression2 compression2, boolean z9) {
        dNSOutput.m38743f(this.f40494m);
        dNSOutput.m38749l(this.f40495n);
        int[] iArr = this.f40496o;
        byte[] bArr = new byte[(iArr[iArr.length - 1] / 8) + 1];
        int i10 = 0;
        while (true) {
            int[] iArr2 = this.f40496o;
            if (i10 >= iArr2.length) {
                dNSOutput.m38743f(bArr);
                return;
            }
            int i11 = iArr2[i10];
            int i12 = i11 / 8;
            bArr[i12] = (byte) ((1 << (7 - (i11 % 8))) | bArr[i12]);
            i10++;
        }
    }

    @Override // p501u9.Record
    /* JADX INFO: renamed from: o */
    public Record mo38486o() {
        return new WKSRecord();
    }

    @Override // p501u9.Record
    /* JADX INFO: renamed from: y */
    public void mo38487y(DNSInput dNSInput) {
        this.f40494m = dNSInput.m38717f(4);
        this.f40495n = dNSInput.m38721j();
        byte[] bArrM38716e = dNSInput.m38716e();
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < bArrM38716e.length; i10++) {
            for (int i11 = 0; i11 < 8; i11++) {
                if ((bArrM38716e[i10] & 255 & (1 << (7 - i11))) != 0) {
                    arrayList.add(new Integer((i10 * 8) + i11));
                }
            }
        }
        this.f40496o = new int[arrayList.size()];
        for (int i12 = 0; i12 < arrayList.size(); i12++) {
            this.f40496o[i12] = ((Integer) arrayList.get(i12)).intValue();
        }
    }

    @Override // p501u9.Record
    /* JADX INFO: renamed from: z */
    public String mo38488z() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(Address.m38624c(this.f40494m));
        stringBuffer.append(" ");
        stringBuffer.append(this.f40495n);
        for (int i10 = 0; i10 < this.f40496o.length; i10++) {
            StringBuffer stringBuffer2 = new StringBuffer();
            stringBuffer2.append(" ");
            stringBuffer2.append(this.f40496o[i10]);
            stringBuffer.append(stringBuffer2.toString());
        }
        return stringBuffer.toString();
    }
}
