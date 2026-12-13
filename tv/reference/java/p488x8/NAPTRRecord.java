package p488x8;

/* JADX INFO: renamed from: x8.Z, reason: use source file name */
/* JADX INFO: compiled from: NAPTRRecord.java */
/* JADX INFO: loaded from: classes3.dex */
public class NAPTRRecord extends Record {

    /* JADX INFO: renamed from: m */
    public int f21548m;

    /* JADX INFO: renamed from: n */
    public int f21549n;

    /* JADX INFO: renamed from: o */
    public byte[] f21550o;

    /* JADX INFO: renamed from: p */
    public byte[] f21551p;

    /* JADX INFO: renamed from: q */
    public byte[] f21552q;

    /* JADX INFO: renamed from: r */
    public Name3 f21553r;

    @Override // p488x8.Record
    /* JADX INFO: renamed from: A */
    public void mo25792A(DNSOutput dNSOutput, Compression2 compression2, boolean z9) {
        dNSOutput.m26058i(this.f21548m);
        dNSOutput.m26058i(this.f21549n);
        dNSOutput.m26057h(this.f21550o);
        dNSOutput.m26057h(this.f21551p);
        dNSOutput.m26057h(this.f21552q);
        this.f21553r.m25962A(dNSOutput, null, z9);
    }

    @Override // p488x8.Record
    /* JADX INFO: renamed from: k */
    public Name3 mo25826k() {
        return this.f21553r;
    }

    @Override // p488x8.Record
    /* JADX INFO: renamed from: p */
    public Record mo25798p() {
        return new NAPTRRecord();
    }

    @Override // p488x8.Record
    /* JADX INFO: renamed from: y */
    public void mo25799y(DNSInput dNSInput) {
        this.f21548m = dNSInput.m26031h();
        this.f21549n = dNSInput.m26031h();
        this.f21550o = dNSInput.m26030g();
        this.f21551p = dNSInput.m26030g();
        this.f21552q = dNSInput.m26030g();
        this.f21553r = new Name3(dNSInput);
    }

    @Override // p488x8.Record
    /* JADX INFO: renamed from: z */
    public String mo25800z() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f21548m);
        stringBuffer.append(" ");
        stringBuffer.append(this.f21549n);
        stringBuffer.append(" ");
        stringBuffer.append(Record.m26065d(this.f21550o, true));
        stringBuffer.append(" ");
        stringBuffer.append(Record.m26065d(this.f21551p, true));
        stringBuffer.append(" ");
        stringBuffer.append(Record.m26065d(this.f21552q, true));
        stringBuffer.append(" ");
        stringBuffer.append(this.f21553r);
        return stringBuffer.toString();
    }
}
