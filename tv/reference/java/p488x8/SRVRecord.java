package p488x8;

/* JADX INFO: renamed from: x8.G0, reason: use source file name */
/* JADX INFO: compiled from: SRVRecord.java */
/* JADX INFO: loaded from: classes3.dex */
public class SRVRecord extends Record {

    /* JADX INFO: renamed from: m */
    public int f21440m;

    /* JADX INFO: renamed from: n */
    public int f21441n;

    /* JADX INFO: renamed from: o */
    public int f21442o;

    /* JADX INFO: renamed from: p */
    public Name3 f21443p;

    @Override // p488x8.Record
    /* JADX INFO: renamed from: A */
    public void mo25792A(DNSOutput dNSOutput, Compression2 compression2, boolean z9) {
        dNSOutput.m26058i(this.f21440m);
        dNSOutput.m26058i(this.f21441n);
        dNSOutput.m26058i(this.f21442o);
        this.f21443p.m25962A(dNSOutput, null, z9);
    }

    @Override // p488x8.Record
    /* JADX INFO: renamed from: k */
    public Name3 mo25826k() {
        return this.f21443p;
    }

    @Override // p488x8.Record
    /* JADX INFO: renamed from: p */
    public Record mo25798p() {
        return new SRVRecord();
    }

    @Override // p488x8.Record
    /* JADX INFO: renamed from: y */
    public void mo25799y(DNSInput dNSInput) {
        this.f21440m = dNSInput.m26031h();
        this.f21441n = dNSInput.m26031h();
        this.f21442o = dNSInput.m26031h();
        this.f21443p = new Name3(dNSInput);
    }

    @Override // p488x8.Record
    /* JADX INFO: renamed from: z */
    public String mo25800z() {
        StringBuffer stringBuffer = new StringBuffer();
        StringBuffer stringBuffer2 = new StringBuffer();
        stringBuffer2.append(this.f21440m);
        stringBuffer2.append(" ");
        stringBuffer.append(stringBuffer2.toString());
        StringBuffer stringBuffer3 = new StringBuffer();
        stringBuffer3.append(this.f21441n);
        stringBuffer3.append(" ");
        stringBuffer.append(stringBuffer3.toString());
        StringBuffer stringBuffer4 = new StringBuffer();
        stringBuffer4.append(this.f21442o);
        stringBuffer4.append(" ");
        stringBuffer.append(stringBuffer4.toString());
        stringBuffer.append(this.f21443p);
        return stringBuffer.toString();
    }
}
