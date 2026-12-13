package p488x8;

import p508z8.base16;

/* JADX INFO: renamed from: x8.Q0, reason: use source file name */
/* JADX INFO: compiled from: TLSARecord.java */
/* JADX INFO: loaded from: classes3.dex */
public class TLSARecord extends Record {

    /* JADX INFO: renamed from: m */
    public int f21515m;

    /* JADX INFO: renamed from: n */
    public int f21516n;

    /* JADX INFO: renamed from: o */
    public int f21517o;

    /* JADX INFO: renamed from: p */
    public byte[] f21518p;

    @Override // p488x8.Record
    /* JADX INFO: renamed from: A */
    public void mo25792A(DNSOutput dNSOutput, Compression2 compression2, boolean z9) {
        dNSOutput.m26061l(this.f21515m);
        dNSOutput.m26061l(this.f21516n);
        dNSOutput.m26061l(this.f21517o);
        dNSOutput.m26055f(this.f21518p);
    }

    @Override // p488x8.Record
    /* JADX INFO: renamed from: p */
    public Record mo25798p() {
        return new TLSARecord();
    }

    @Override // p488x8.Record
    /* JADX INFO: renamed from: y */
    public void mo25799y(DNSInput dNSInput) {
        this.f21515m = dNSInput.m26033j();
        this.f21516n = dNSInput.m26033j();
        this.f21517o = dNSInput.m26033j();
        this.f21518p = dNSInput.m26028e();
    }

    @Override // p488x8.Record
    /* JADX INFO: renamed from: z */
    public String mo25800z() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f21515m);
        stringBuffer.append(" ");
        stringBuffer.append(this.f21516n);
        stringBuffer.append(" ");
        stringBuffer.append(this.f21517o);
        stringBuffer.append(" ");
        stringBuffer.append(base16.m26408a(this.f21518p));
        return stringBuffer.toString();
    }
}
