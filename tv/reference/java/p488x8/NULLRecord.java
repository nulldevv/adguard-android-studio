package p488x8;

/* JADX INFO: renamed from: x8.h0, reason: use source file name */
/* JADX INFO: compiled from: NULLRecord.java */
/* JADX INFO: loaded from: classes3.dex */
public class NULLRecord extends Record {

    /* JADX INFO: renamed from: m */
    public byte[] f21595m;

    @Override // p488x8.Record
    /* JADX INFO: renamed from: A */
    public void mo25792A(DNSOutput dNSOutput, Compression2 compression2, boolean z9) {
        dNSOutput.m26055f(this.f21595m);
    }

    @Override // p488x8.Record
    /* JADX INFO: renamed from: p */
    public Record mo25798p() {
        return new NULLRecord();
    }

    @Override // p488x8.Record
    /* JADX INFO: renamed from: y */
    public void mo25799y(DNSInput dNSInput) {
        this.f21595m = dNSInput.m26028e();
    }

    @Override // p488x8.Record
    /* JADX INFO: renamed from: z */
    public String mo25800z() {
        return Record.m26064H(this.f21595m);
    }
}
