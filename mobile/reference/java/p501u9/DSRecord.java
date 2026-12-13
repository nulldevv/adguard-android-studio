package p501u9;

import p523w9.base16;

/* JADX INFO: renamed from: u9.v, reason: use source file name */
/* JADX INFO: compiled from: DSRecord.java */
/* JADX INFO: loaded from: classes3.dex */
public class DSRecord extends Record {

    /* JADX INFO: renamed from: m */
    public int f40587m;

    /* JADX INFO: renamed from: n */
    public int f40588n;

    /* JADX INFO: renamed from: o */
    public int f40589o;

    /* JADX INFO: renamed from: p */
    public byte[] f40590p;

    @Override // p501u9.Record
    /* JADX INFO: renamed from: A */
    public void mo38480A(DNSOutput dNSOutput, Compression2 compression2, boolean z9) {
        dNSOutput.m38746i(this.f40587m);
        dNSOutput.m38749l(this.f40588n);
        dNSOutput.m38749l(this.f40589o);
        byte[] bArr = this.f40590p;
        if (bArr != null) {
            dNSOutput.m38743f(bArr);
        }
    }

    @Override // p501u9.Record
    /* JADX INFO: renamed from: o */
    public Record mo38486o() {
        return new DSRecord();
    }

    @Override // p501u9.Record
    /* JADX INFO: renamed from: y */
    public void mo38487y(DNSInput dNSInput) {
        this.f40587m = dNSInput.m38719h();
        this.f40588n = dNSInput.m38721j();
        this.f40589o = dNSInput.m38721j();
        this.f40590p = dNSInput.m38716e();
    }

    @Override // p501u9.Record
    /* JADX INFO: renamed from: z */
    public String mo38488z() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f40587m);
        stringBuffer.append(" ");
        stringBuffer.append(this.f40588n);
        stringBuffer.append(" ");
        stringBuffer.append(this.f40589o);
        if (this.f40590p != null) {
            stringBuffer.append(" ");
            stringBuffer.append(base16.m39718a(this.f40590p));
        }
        return stringBuffer.toString();
    }
}
