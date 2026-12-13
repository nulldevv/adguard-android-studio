package p488x8;

/* JADX INFO: renamed from: x8.d1, reason: use source file name */
/* JADX INFO: compiled from: URIRecord.java */
/* JADX INFO: loaded from: classes3.dex */
public class URIRecord extends Record {

    /* JADX INFO: renamed from: m */
    public int f21576m;

    /* JADX INFO: renamed from: n */
    public int f21577n;

    /* JADX INFO: renamed from: o */
    public byte[] f21578o = new byte[0];

    @Override // p488x8.Record
    /* JADX INFO: renamed from: A */
    public void mo25792A(DNSOutput dNSOutput, Compression2 compression2, boolean z9) {
        dNSOutput.m26058i(this.f21576m);
        dNSOutput.m26058i(this.f21577n);
        dNSOutput.m26057h(this.f21578o);
    }

    @Override // p488x8.Record
    /* JADX INFO: renamed from: p */
    public Record mo25798p() {
        return new URIRecord();
    }

    @Override // p488x8.Record
    /* JADX INFO: renamed from: y */
    public void mo25799y(DNSInput dNSInput) {
        this.f21576m = dNSInput.m26031h();
        this.f21577n = dNSInput.m26031h();
        this.f21578o = dNSInput.m26030g();
    }

    @Override // p488x8.Record
    /* JADX INFO: renamed from: z */
    public String mo25800z() {
        StringBuffer stringBuffer = new StringBuffer();
        StringBuffer stringBuffer2 = new StringBuffer();
        stringBuffer2.append(this.f21576m);
        stringBuffer2.append(" ");
        stringBuffer.append(stringBuffer2.toString());
        StringBuffer stringBuffer3 = new StringBuffer();
        stringBuffer3.append(this.f21577n);
        stringBuffer3.append(" ");
        stringBuffer.append(stringBuffer3.toString());
        stringBuffer.append(Record.m26065d(this.f21578o, true));
        return stringBuffer.toString();
    }
}
