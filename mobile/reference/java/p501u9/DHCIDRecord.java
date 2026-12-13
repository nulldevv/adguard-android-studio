package p501u9;

import p523w9.base64;

/* JADX INFO: renamed from: u9.p, reason: use source file name */
/* JADX INFO: compiled from: DHCIDRecord.java */
/* JADX INFO: loaded from: classes3.dex */
public class DHCIDRecord extends Record {

    /* JADX INFO: renamed from: m */
    public byte[] f40564m;

    @Override // p501u9.Record
    /* JADX INFO: renamed from: A */
    public void mo38480A(DNSOutput dNSOutput, Compression2 compression2, boolean z9) {
        dNSOutput.m38743f(this.f40564m);
    }

    @Override // p501u9.Record
    /* JADX INFO: renamed from: o */
    public Record mo38486o() {
        return new DHCIDRecord();
    }

    @Override // p501u9.Record
    /* JADX INFO: renamed from: y */
    public void mo38487y(DNSInput dNSInput) {
        this.f40564m = dNSInput.m38716e();
    }

    @Override // p501u9.Record
    /* JADX INFO: renamed from: z */
    public String mo38488z() {
        return base64.m39722b(this.f40564m);
    }
}
