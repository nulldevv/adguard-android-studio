package p501u9;

import p523w9.base16;

/* JADX INFO: renamed from: u9.H0, reason: use source file name */
/* JADX INFO: compiled from: SSHFPRecord.java */
/* JADX INFO: loaded from: classes3.dex */
public class SSHFPRecord extends Record {

    /* JADX INFO: renamed from: m */
    public int f40352m;

    /* JADX INFO: renamed from: n */
    public int f40353n;

    /* JADX INFO: renamed from: o */
    public byte[] f40354o;

    @Override // p501u9.Record
    /* JADX INFO: renamed from: A */
    public void mo38480A(DNSOutput dNSOutput, Compression2 compression2, boolean z9) {
        dNSOutput.m38749l(this.f40352m);
        dNSOutput.m38749l(this.f40353n);
        dNSOutput.m38743f(this.f40354o);
    }

    @Override // p501u9.Record
    /* JADX INFO: renamed from: o */
    public Record mo38486o() {
        return new SSHFPRecord();
    }

    @Override // p501u9.Record
    /* JADX INFO: renamed from: y */
    public void mo38487y(DNSInput dNSInput) {
        this.f40352m = dNSInput.m38721j();
        this.f40353n = dNSInput.m38721j();
        this.f40354o = dNSInput.m38716e();
    }

    @Override // p501u9.Record
    /* JADX INFO: renamed from: z */
    public String mo38488z() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f40352m);
        stringBuffer.append(" ");
        stringBuffer.append(this.f40353n);
        stringBuffer.append(" ");
        stringBuffer.append(base16.m39718a(this.f40354o));
        return stringBuffer.toString();
    }
}
