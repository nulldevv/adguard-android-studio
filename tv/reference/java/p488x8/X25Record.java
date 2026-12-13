package p488x8;

/* JADX INFO: renamed from: x8.g1, reason: use source file name */
/* JADX INFO: compiled from: X25Record.java */
/* JADX INFO: loaded from: classes3.dex */
public class X25Record extends Record {

    /* JADX INFO: renamed from: m */
    public byte[] f21590m;

    @Override // p488x8.Record
    /* JADX INFO: renamed from: A */
    public void mo25792A(DNSOutput dNSOutput, Compression2 compression2, boolean z9) {
        dNSOutput.m26057h(this.f21590m);
    }

    @Override // p488x8.Record
    /* JADX INFO: renamed from: p */
    public Record mo25798p() {
        return new X25Record();
    }

    @Override // p488x8.Record
    /* JADX INFO: renamed from: y */
    public void mo25799y(DNSInput dNSInput) {
        this.f21590m = dNSInput.m26030g();
    }

    @Override // p488x8.Record
    /* JADX INFO: renamed from: z */
    public String mo25800z() {
        return Record.m26065d(this.f21590m, true);
    }
}
