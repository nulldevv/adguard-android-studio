package p488x8;

/* JADX INFO: renamed from: x8.q0, reason: use source file name */
/* JADX INFO: compiled from: RPRecord.java */
/* JADX INFO: loaded from: classes3.dex */
public class RPRecord extends Record {

    /* JADX INFO: renamed from: m */
    public Name3 f21664m;

    /* JADX INFO: renamed from: n */
    public Name3 f21665n;

    @Override // p488x8.Record
    /* JADX INFO: renamed from: A */
    public void mo25792A(DNSOutput dNSOutput, Compression2 compression2, boolean z9) {
        this.f21664m.m25962A(dNSOutput, null, z9);
        this.f21665n.m25962A(dNSOutput, null, z9);
    }

    @Override // p488x8.Record
    /* JADX INFO: renamed from: p */
    public Record mo25798p() {
        return new RPRecord();
    }

    @Override // p488x8.Record
    /* JADX INFO: renamed from: y */
    public void mo25799y(DNSInput dNSInput) {
        this.f21664m = new Name3(dNSInput);
        this.f21665n = new Name3(dNSInput);
    }

    @Override // p488x8.Record
    /* JADX INFO: renamed from: z */
    public String mo25800z() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f21664m);
        stringBuffer.append(" ");
        stringBuffer.append(this.f21665n);
        return stringBuffer.toString();
    }
}
