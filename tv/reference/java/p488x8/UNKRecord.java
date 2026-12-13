package p488x8;

/* JADX INFO: renamed from: x8.c1, reason: use source file name */
/* JADX INFO: compiled from: UNKRecord.java */
/* JADX INFO: loaded from: classes3.dex */
public class UNKRecord extends Record {

    /* JADX INFO: renamed from: m */
    public byte[] f21568m;

    @Override // p488x8.Record
    /* JADX INFO: renamed from: A */
    public void mo25792A(DNSOutput dNSOutput, Compression2 compression2, boolean z9) {
        dNSOutput.m26055f(this.f21568m);
    }

    @Override // p488x8.Record
    /* JADX INFO: renamed from: p */
    public Record mo25798p() {
        return new UNKRecord();
    }

    @Override // p488x8.Record
    /* JADX INFO: renamed from: y */
    public void mo25799y(DNSInput dNSInput) {
        this.f21568m = dNSInput.m26028e();
    }

    @Override // p488x8.Record
    /* JADX INFO: renamed from: z */
    public String mo25800z() {
        return Record.m26064H(this.f21568m);
    }
}
