package p488x8;

/* JADX INFO: renamed from: x8.W, reason: use source file name */
/* JADX INFO: compiled from: MXRecord.java */
/* JADX INFO: loaded from: classes3.dex */
public class MXRecord extends U16NameBase {
    @Override // p488x8.U16NameBase, p488x8.Record
    /* JADX INFO: renamed from: A */
    public void mo25792A(DNSOutput dNSOutput, Compression2 compression2, boolean z9) {
        dNSOutput.m26058i(this.f21554m);
        this.f21555n.m25962A(dNSOutput, compression2, z9);
    }

    @Override // p488x8.Record
    /* JADX INFO: renamed from: k */
    public Name3 mo25826k() {
        return m25917I();
    }

    @Override // p488x8.Record
    /* JADX INFO: renamed from: p */
    public Record mo25798p() {
        return new MXRecord();
    }
}
