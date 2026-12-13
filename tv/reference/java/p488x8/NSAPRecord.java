package p488x8;

import p508z8.base16;

/* JADX INFO: renamed from: x8.a0, reason: use source file name */
/* JADX INFO: compiled from: NSAPRecord.java */
/* JADX INFO: loaded from: classes3.dex */
public class NSAPRecord extends Record {

    /* JADX INFO: renamed from: m */
    public byte[] f21559m;

    @Override // p488x8.Record
    /* JADX INFO: renamed from: A */
    public void mo25792A(DNSOutput dNSOutput, Compression2 compression2, boolean z9) {
        dNSOutput.m26055f(this.f21559m);
    }

    @Override // p488x8.Record
    /* JADX INFO: renamed from: p */
    public Record mo25798p() {
        return new NSAPRecord();
    }

    @Override // p488x8.Record
    /* JADX INFO: renamed from: y */
    public void mo25799y(DNSInput dNSInput) {
        this.f21559m = dNSInput.m26028e();
    }

    @Override // p488x8.Record
    /* JADX INFO: renamed from: z */
    public String mo25800z() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("0x");
        stringBuffer.append(base16.m26408a(this.f21559m));
        return stringBuffer.toString();
    }
}
