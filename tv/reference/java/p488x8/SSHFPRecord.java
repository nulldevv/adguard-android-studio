package p488x8;

import p508z8.base16;

/* JADX INFO: renamed from: x8.H0, reason: use source file name */
/* JADX INFO: compiled from: SSHFPRecord.java */
/* JADX INFO: loaded from: classes3.dex */
public class SSHFPRecord extends Record {

    /* JADX INFO: renamed from: m */
    public int f21444m;

    /* JADX INFO: renamed from: n */
    public int f21445n;

    /* JADX INFO: renamed from: o */
    public byte[] f21446o;

    @Override // p488x8.Record
    /* JADX INFO: renamed from: A */
    public void mo25792A(DNSOutput dNSOutput, Compression2 compression2, boolean z9) {
        dNSOutput.m26061l(this.f21444m);
        dNSOutput.m26061l(this.f21445n);
        dNSOutput.m26055f(this.f21446o);
    }

    @Override // p488x8.Record
    /* JADX INFO: renamed from: p */
    public Record mo25798p() {
        return new SSHFPRecord();
    }

    @Override // p488x8.Record
    /* JADX INFO: renamed from: y */
    public void mo25799y(DNSInput dNSInput) {
        this.f21444m = dNSInput.m26033j();
        this.f21445n = dNSInput.m26033j();
        this.f21446o = dNSInput.m26028e();
    }

    @Override // p488x8.Record
    /* JADX INFO: renamed from: z */
    public String mo25800z() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f21444m);
        stringBuffer.append(" ");
        stringBuffer.append(this.f21445n);
        stringBuffer.append(" ");
        stringBuffer.append(base16.m26408a(this.f21446o));
        return stringBuffer.toString();
    }
}
