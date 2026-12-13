package p501u9;

import p523w9.base16;

/* JADX INFO: renamed from: u9.a0, reason: use source file name */
/* JADX INFO: compiled from: NSAPRecord.java */
/* JADX INFO: loaded from: classes3.dex */
public class NSAPRecord extends Record {

    /* JADX INFO: renamed from: m */
    public byte[] f40467m;

    @Override // p501u9.Record
    /* JADX INFO: renamed from: A */
    public void mo38480A(DNSOutput dNSOutput, Compression2 compression2, boolean z9) {
        dNSOutput.m38743f(this.f40467m);
    }

    @Override // p501u9.Record
    /* JADX INFO: renamed from: o */
    public Record mo38486o() {
        return new NSAPRecord();
    }

    @Override // p501u9.Record
    /* JADX INFO: renamed from: y */
    public void mo38487y(DNSInput dNSInput) {
        this.f40467m = dNSInput.m38716e();
    }

    @Override // p501u9.Record
    /* JADX INFO: renamed from: z */
    public String mo38488z() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("0x");
        stringBuffer.append(base16.m39718a(this.f40467m));
        return stringBuffer.toString();
    }
}
