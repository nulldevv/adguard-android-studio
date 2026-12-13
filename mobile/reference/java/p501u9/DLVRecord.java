package p501u9;

import p523w9.base16;

/* JADX INFO: renamed from: u9.q, reason: use source file name */
/* JADX INFO: compiled from: DLVRecord.java */
/* JADX INFO: loaded from: classes3.dex */
public class DLVRecord extends Record {

    /* JADX INFO: renamed from: m */
    public int f40568m;

    /* JADX INFO: renamed from: n */
    public int f40569n;

    /* JADX INFO: renamed from: o */
    public int f40570o;

    /* JADX INFO: renamed from: p */
    public byte[] f40571p;

    @Override // p501u9.Record
    /* JADX INFO: renamed from: A */
    public void mo38480A(DNSOutput dNSOutput, Compression2 compression2, boolean z9) {
        dNSOutput.m38746i(this.f40568m);
        dNSOutput.m38749l(this.f40569n);
        dNSOutput.m38749l(this.f40570o);
        byte[] bArr = this.f40571p;
        if (bArr != null) {
            dNSOutput.m38743f(bArr);
        }
    }

    @Override // p501u9.Record
    /* JADX INFO: renamed from: o */
    public Record mo38486o() {
        return new DLVRecord();
    }

    @Override // p501u9.Record
    /* JADX INFO: renamed from: y */
    public void mo38487y(DNSInput dNSInput) {
        this.f40568m = dNSInput.m38719h();
        this.f40569n = dNSInput.m38721j();
        this.f40570o = dNSInput.m38721j();
        this.f40571p = dNSInput.m38716e();
    }

    @Override // p501u9.Record
    /* JADX INFO: renamed from: z */
    public String mo38488z() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f40568m);
        stringBuffer.append(" ");
        stringBuffer.append(this.f40569n);
        stringBuffer.append(" ");
        stringBuffer.append(this.f40570o);
        if (this.f40571p != null) {
            stringBuffer.append(" ");
            stringBuffer.append(base16.m39718a(this.f40571p));
        }
        return stringBuffer.toString();
    }
}
