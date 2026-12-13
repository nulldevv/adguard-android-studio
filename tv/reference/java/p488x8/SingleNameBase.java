package p488x8;

/* JADX INFO: renamed from: x8.N0, reason: use source file name */
/* JADX INFO: compiled from: SingleNameBase.java */
/* JADX INFO: loaded from: classes3.dex */
public abstract class SingleNameBase extends Record {

    /* JADX INFO: renamed from: m */
    public Name3 f21477m;

    @Override // p488x8.Record
    /* JADX INFO: renamed from: A */
    public void mo25792A(DNSOutput dNSOutput, Compression2 compression2, boolean z9) {
        this.f21477m.m25962A(dNSOutput, null, z9);
    }

    /* JADX INFO: renamed from: I */
    public Name3 m25857I() {
        return this.f21477m;
    }

    @Override // p488x8.Record
    /* JADX INFO: renamed from: y */
    public void mo25799y(DNSInput dNSInput) {
        this.f21477m = new Name3(dNSInput);
    }

    @Override // p488x8.Record
    /* JADX INFO: renamed from: z */
    public String mo25800z() {
        return this.f21477m.toString();
    }
}
