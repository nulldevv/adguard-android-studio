package p501u9;

/* JADX INFO: renamed from: u9.D, reason: use source file name */
/* JADX INFO: compiled from: HINFORecord.java */
/* JADX INFO: loaded from: classes3.dex */
public class HINFORecord extends Record {

    /* JADX INFO: renamed from: m */
    public byte[] f40328m;

    /* JADX INFO: renamed from: n */
    public byte[] f40329n;

    @Override // p501u9.Record
    /* JADX INFO: renamed from: A */
    public void mo38480A(DNSOutput dNSOutput, Compression2 compression2, boolean z9) {
        dNSOutput.m38745h(this.f40328m);
        dNSOutput.m38745h(this.f40329n);
    }

    @Override // p501u9.Record
    /* JADX INFO: renamed from: o */
    public Record mo38486o() {
        return new HINFORecord();
    }

    @Override // p501u9.Record
    /* JADX INFO: renamed from: y */
    public void mo38487y(DNSInput dNSInput) {
        this.f40328m = dNSInput.m38718g();
        this.f40329n = dNSInput.m38718g();
    }

    @Override // p501u9.Record
    /* JADX INFO: renamed from: z */
    public String mo38488z() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(Record.m38753c(this.f40328m, true));
        stringBuffer.append(" ");
        stringBuffer.append(Record.m38753c(this.f40329n, true));
        return stringBuffer.toString();
    }
}
