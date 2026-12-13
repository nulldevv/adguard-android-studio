package p501u9;

/* JADX INFO: renamed from: u9.N0, reason: use source file name */
/* JADX INFO: compiled from: SingleNameBase.java */
/* JADX INFO: loaded from: classes3.dex */
public abstract class SingleNameBase extends Record {

    /* JADX INFO: renamed from: m */
    public Name3 f40385m;

    @Override // p501u9.Record
    /* JADX INFO: renamed from: A */
    public void mo38480A(DNSOutput dNSOutput, Compression2 compression2, boolean z9) {
        this.f40385m.m38650A(dNSOutput, null, z9);
    }

    /* JADX INFO: renamed from: I */
    public Name3 m38545I() {
        return this.f40385m;
    }

    @Override // p501u9.Record
    /* JADX INFO: renamed from: y */
    public void mo38487y(DNSInput dNSInput) {
        this.f40385m = new Name3(dNSInput);
    }

    @Override // p501u9.Record
    /* JADX INFO: renamed from: z */
    public String mo38488z() {
        return this.f40385m.toString();
    }
}
