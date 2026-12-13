package p501u9;

/* JADX INFO: renamed from: u9.d1, reason: use source file name */
/* JADX INFO: compiled from: URIRecord.java */
/* JADX INFO: loaded from: classes3.dex */
public class URIRecord extends Record {

    /* JADX INFO: renamed from: m */
    public int f40484m;

    /* JADX INFO: renamed from: n */
    public int f40485n;

    /* JADX INFO: renamed from: o */
    public byte[] f40486o = new byte[0];

    @Override // p501u9.Record
    /* JADX INFO: renamed from: A */
    public void mo38480A(DNSOutput dNSOutput, Compression2 compression2, boolean z9) {
        dNSOutput.m38746i(this.f40484m);
        dNSOutput.m38746i(this.f40485n);
        dNSOutput.m38745h(this.f40486o);
    }

    @Override // p501u9.Record
    /* JADX INFO: renamed from: o */
    public Record mo38486o() {
        return new URIRecord();
    }

    @Override // p501u9.Record
    /* JADX INFO: renamed from: y */
    public void mo38487y(DNSInput dNSInput) {
        this.f40484m = dNSInput.m38719h();
        this.f40485n = dNSInput.m38719h();
        this.f40486o = dNSInput.m38718g();
    }

    @Override // p501u9.Record
    /* JADX INFO: renamed from: z */
    public String mo38488z() {
        StringBuffer stringBuffer = new StringBuffer();
        StringBuffer stringBuffer2 = new StringBuffer();
        stringBuffer2.append(this.f40484m);
        stringBuffer2.append(" ");
        stringBuffer.append(stringBuffer2.toString());
        StringBuffer stringBuffer3 = new StringBuffer();
        stringBuffer3.append(this.f40485n);
        stringBuffer3.append(" ");
        stringBuffer.append(stringBuffer3.toString());
        stringBuffer.append(Record.m38753c(this.f40486o, true));
        return stringBuffer.toString();
    }
}
