package p501u9;

/* JADX INFO: renamed from: u9.c1, reason: use source file name */
/* JADX INFO: compiled from: UNKRecord.java */
/* JADX INFO: loaded from: classes3.dex */
public class UNKRecord extends Record {

    /* JADX INFO: renamed from: m */
    public byte[] f40476m;

    @Override // p501u9.Record
    /* JADX INFO: renamed from: A */
    public void mo38480A(DNSOutput dNSOutput, Compression2 compression2, boolean z9) {
        dNSOutput.m38743f(this.f40476m);
    }

    @Override // p501u9.Record
    /* JADX INFO: renamed from: o */
    public Record mo38486o() {
        return new UNKRecord();
    }

    @Override // p501u9.Record
    /* JADX INFO: renamed from: y */
    public void mo38487y(DNSInput dNSInput) {
        this.f40476m = dNSInput.m38716e();
    }

    @Override // p501u9.Record
    /* JADX INFO: renamed from: z */
    public String mo38488z() {
        return Record.m38752H(this.f40476m);
    }
}
