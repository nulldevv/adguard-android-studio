package p488x8;

import p508z8.base16;

/* JADX INFO: renamed from: x8.v, reason: use source file name */
/* JADX INFO: compiled from: DSRecord.java */
/* JADX INFO: loaded from: classes3.dex */
public class DSRecord extends Record {

    /* JADX INFO: renamed from: m */
    public int f21679m;

    /* JADX INFO: renamed from: n */
    public int f21680n;

    /* JADX INFO: renamed from: o */
    public int f21681o;

    /* JADX INFO: renamed from: p */
    public byte[] f21682p;

    @Override // p488x8.Record
    /* JADX INFO: renamed from: A */
    public void mo25792A(DNSOutput dNSOutput, Compression2 compression2, boolean z9) {
        dNSOutput.m26058i(this.f21679m);
        dNSOutput.m26061l(this.f21680n);
        dNSOutput.m26061l(this.f21681o);
        byte[] bArr = this.f21682p;
        if (bArr != null) {
            dNSOutput.m26055f(bArr);
        }
    }

    @Override // p488x8.Record
    /* JADX INFO: renamed from: p */
    public Record mo25798p() {
        return new DSRecord();
    }

    @Override // p488x8.Record
    /* JADX INFO: renamed from: y */
    public void mo25799y(DNSInput dNSInput) {
        this.f21679m = dNSInput.m26031h();
        this.f21680n = dNSInput.m26033j();
        this.f21681o = dNSInput.m26033j();
        this.f21682p = dNSInput.m26028e();
    }

    @Override // p488x8.Record
    /* JADX INFO: renamed from: z */
    public String mo25800z() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f21679m);
        stringBuffer.append(" ");
        stringBuffer.append(this.f21680n);
        stringBuffer.append(" ");
        stringBuffer.append(this.f21681o);
        if (this.f21682p != null) {
            stringBuffer.append(" ");
            stringBuffer.append(base16.m26408a(this.f21682p));
        }
        return stringBuffer.toString();
    }
}
