package p488x8;

import p508z8.base16;

/* JADX INFO: renamed from: x8.q, reason: use source file name */
/* JADX INFO: compiled from: DLVRecord.java */
/* JADX INFO: loaded from: classes3.dex */
public class DLVRecord extends Record {

    /* JADX INFO: renamed from: m */
    public int f21660m;

    /* JADX INFO: renamed from: n */
    public int f21661n;

    /* JADX INFO: renamed from: o */
    public int f21662o;

    /* JADX INFO: renamed from: p */
    public byte[] f21663p;

    @Override // p488x8.Record
    /* JADX INFO: renamed from: A */
    public void mo25792A(DNSOutput dNSOutput, Compression2 compression2, boolean z9) {
        dNSOutput.m26058i(this.f21660m);
        dNSOutput.m26061l(this.f21661n);
        dNSOutput.m26061l(this.f21662o);
        byte[] bArr = this.f21663p;
        if (bArr != null) {
            dNSOutput.m26055f(bArr);
        }
    }

    @Override // p488x8.Record
    /* JADX INFO: renamed from: p */
    public Record mo25798p() {
        return new DLVRecord();
    }

    @Override // p488x8.Record
    /* JADX INFO: renamed from: y */
    public void mo25799y(DNSInput dNSInput) {
        this.f21660m = dNSInput.m26031h();
        this.f21661n = dNSInput.m26033j();
        this.f21662o = dNSInput.m26033j();
        this.f21663p = dNSInput.m26028e();
    }

    @Override // p488x8.Record
    /* JADX INFO: renamed from: z */
    public String mo25800z() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f21660m);
        stringBuffer.append(" ");
        stringBuffer.append(this.f21661n);
        stringBuffer.append(" ");
        stringBuffer.append(this.f21662o);
        if (this.f21663p != null) {
            stringBuffer.append(" ");
            stringBuffer.append(base16.m26408a(this.f21663p));
        }
        return stringBuffer.toString();
    }
}
