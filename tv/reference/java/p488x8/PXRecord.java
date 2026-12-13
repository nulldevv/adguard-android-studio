package p488x8;

/* JADX INFO: renamed from: x8.p0, reason: use source file name */
/* JADX INFO: compiled from: PXRecord.java */
/* JADX INFO: loaded from: classes3.dex */
public class PXRecord extends Record {

    /* JADX INFO: renamed from: m */
    public int f21657m;

    /* JADX INFO: renamed from: n */
    public Name3 f21658n;

    /* JADX INFO: renamed from: o */
    public Name3 f21659o;

    @Override // p488x8.Record
    /* JADX INFO: renamed from: A */
    public void mo25792A(DNSOutput dNSOutput, Compression2 compression2, boolean z9) {
        dNSOutput.m26058i(this.f21657m);
        this.f21658n.m25962A(dNSOutput, null, z9);
        this.f21659o.m25962A(dNSOutput, null, z9);
    }

    @Override // p488x8.Record
    /* JADX INFO: renamed from: p */
    public Record mo25798p() {
        return new PXRecord();
    }

    @Override // p488x8.Record
    /* JADX INFO: renamed from: y */
    public void mo25799y(DNSInput dNSInput) {
        this.f21657m = dNSInput.m26031h();
        this.f21658n = new Name3(dNSInput);
        this.f21659o = new Name3(dNSInput);
    }

    @Override // p488x8.Record
    /* JADX INFO: renamed from: z */
    public String mo25800z() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f21657m);
        stringBuffer.append(" ");
        stringBuffer.append(this.f21658n);
        stringBuffer.append(" ");
        stringBuffer.append(this.f21659o);
        return stringBuffer.toString();
    }
}
