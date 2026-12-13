package p488x8;

import p508z8.base64;

/* JADX INFO: renamed from: x8.p, reason: use source file name */
/* JADX INFO: compiled from: DHCIDRecord.java */
/* JADX INFO: loaded from: classes3.dex */
public class DHCIDRecord extends Record {

    /* JADX INFO: renamed from: m */
    public byte[] f21656m;

    @Override // p488x8.Record
    /* JADX INFO: renamed from: A */
    public void mo25792A(DNSOutput dNSOutput, Compression2 compression2, boolean z9) {
        dNSOutput.m26055f(this.f21656m);
    }

    @Override // p488x8.Record
    /* JADX INFO: renamed from: p */
    public Record mo25798p() {
        return new DHCIDRecord();
    }

    @Override // p488x8.Record
    /* JADX INFO: renamed from: y */
    public void mo25799y(DNSInput dNSInput) {
        this.f21656m = dNSInput.m26028e();
    }

    @Override // p488x8.Record
    /* JADX INFO: renamed from: z */
    public String mo25800z() {
        return base64.m26412b(this.f21656m);
    }
}
