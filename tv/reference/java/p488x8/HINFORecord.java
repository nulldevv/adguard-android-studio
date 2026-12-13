package p488x8;

/* JADX INFO: renamed from: x8.D, reason: use source file name */
/* JADX INFO: compiled from: HINFORecord.java */
/* JADX INFO: loaded from: classes3.dex */
public class HINFORecord extends Record {

    /* JADX INFO: renamed from: m */
    public byte[] f21420m;

    /* JADX INFO: renamed from: n */
    public byte[] f21421n;

    @Override // p488x8.Record
    /* JADX INFO: renamed from: A */
    public void mo25792A(DNSOutput dNSOutput, Compression2 compression2, boolean z9) {
        dNSOutput.m26057h(this.f21420m);
        dNSOutput.m26057h(this.f21421n);
    }

    @Override // p488x8.Record
    /* JADX INFO: renamed from: p */
    public Record mo25798p() {
        return new HINFORecord();
    }

    @Override // p488x8.Record
    /* JADX INFO: renamed from: y */
    public void mo25799y(DNSInput dNSInput) {
        this.f21420m = dNSInput.m26030g();
        this.f21421n = dNSInput.m26030g();
    }

    @Override // p488x8.Record
    /* JADX INFO: renamed from: z */
    public String mo25800z() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(Record.m26065d(this.f21420m, true));
        stringBuffer.append(" ");
        stringBuffer.append(Record.m26065d(this.f21421n, true));
        return stringBuffer.toString();
    }
}
