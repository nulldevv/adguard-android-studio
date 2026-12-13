package p501u9;

import p523w9.base16;

/* JADX INFO: renamed from: u9.Q0, reason: use source file name */
/* JADX INFO: compiled from: TLSARecord.java */
/* JADX INFO: loaded from: classes3.dex */
public class TLSARecord extends Record {

    /* JADX INFO: renamed from: m */
    public int f40423m;

    /* JADX INFO: renamed from: n */
    public int f40424n;

    /* JADX INFO: renamed from: o */
    public int f40425o;

    /* JADX INFO: renamed from: p */
    public byte[] f40426p;

    @Override // p501u9.Record
    /* JADX INFO: renamed from: A */
    public void mo38480A(DNSOutput dNSOutput, Compression2 compression2, boolean z9) {
        dNSOutput.m38749l(this.f40423m);
        dNSOutput.m38749l(this.f40424n);
        dNSOutput.m38749l(this.f40425o);
        dNSOutput.m38743f(this.f40426p);
    }

    @Override // p501u9.Record
    /* JADX INFO: renamed from: o */
    public Record mo38486o() {
        return new TLSARecord();
    }

    @Override // p501u9.Record
    /* JADX INFO: renamed from: y */
    public void mo38487y(DNSInput dNSInput) {
        this.f40423m = dNSInput.m38721j();
        this.f40424n = dNSInput.m38721j();
        this.f40425o = dNSInput.m38721j();
        this.f40426p = dNSInput.m38716e();
    }

    @Override // p501u9.Record
    /* JADX INFO: renamed from: z */
    public String mo38488z() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f40423m);
        stringBuffer.append(" ");
        stringBuffer.append(this.f40424n);
        stringBuffer.append(" ");
        stringBuffer.append(this.f40425o);
        stringBuffer.append(" ");
        stringBuffer.append(base16.m39718a(this.f40426p));
        return stringBuffer.toString();
    }
}
