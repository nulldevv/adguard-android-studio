package p501u9;

/* JADX INFO: renamed from: u9.G, reason: use source file name */
/* JADX INFO: compiled from: ISDNRecord.java */
/* JADX INFO: loaded from: classes3.dex */
public class ISDNRecord extends Record {

    /* JADX INFO: renamed from: m */
    public byte[] f40346m;

    /* JADX INFO: renamed from: n */
    public byte[] f40347n;

    @Override // p501u9.Record
    /* JADX INFO: renamed from: A */
    public void mo38480A(DNSOutput dNSOutput, Compression2 compression2, boolean z9) {
        dNSOutput.m38745h(this.f40346m);
        byte[] bArr = this.f40347n;
        if (bArr != null) {
            dNSOutput.m38745h(bArr);
        }
    }

    @Override // p501u9.Record
    /* JADX INFO: renamed from: o */
    public Record mo38486o() {
        return new ISDNRecord();
    }

    @Override // p501u9.Record
    /* JADX INFO: renamed from: y */
    public void mo38487y(DNSInput dNSInput) {
        this.f40346m = dNSInput.m38718g();
        if (dNSInput.m38722k() > 0) {
            this.f40347n = dNSInput.m38718g();
        }
    }

    @Override // p501u9.Record
    /* JADX INFO: renamed from: z */
    public String mo38488z() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(Record.m38753c(this.f40346m, true));
        if (this.f40347n != null) {
            stringBuffer.append(" ");
            stringBuffer.append(Record.m38753c(this.f40347n, true));
        }
        return stringBuffer.toString();
    }
}
