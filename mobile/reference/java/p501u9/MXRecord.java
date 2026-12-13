package p501u9;

/* JADX INFO: renamed from: u9.W, reason: use source file name */
/* JADX INFO: compiled from: MXRecord.java */
/* JADX INFO: loaded from: classes3.dex */
public class MXRecord extends U16NameBase {
    @Override // p501u9.U16NameBase, p501u9.Record
    /* JADX INFO: renamed from: A */
    public void mo38480A(DNSOutput dNSOutput, Compression2 compression2, boolean z9) {
        dNSOutput.m38746i(this.f40462m);
        this.f40463n.m38650A(dNSOutput, compression2, z9);
    }

    @Override // p501u9.Record
    /* JADX INFO: renamed from: k */
    public Name3 mo38514k() {
        return m38605I();
    }

    @Override // p501u9.Record
    /* JADX INFO: renamed from: o */
    public Record mo38486o() {
        return new MXRecord();
    }
}
