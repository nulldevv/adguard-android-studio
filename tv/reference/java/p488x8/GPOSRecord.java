package p488x8;

/* JADX INFO: renamed from: x8.B, reason: use source file name */
/* JADX INFO: compiled from: GPOSRecord.java */
/* JADX INFO: loaded from: classes3.dex */
public class GPOSRecord extends Record {

    /* JADX INFO: renamed from: m */
    public byte[] f21405m;

    /* JADX INFO: renamed from: n */
    public byte[] f21406n;

    /* JADX INFO: renamed from: o */
    public byte[] f21407o;

    @Override // p488x8.Record
    /* JADX INFO: renamed from: A */
    public void mo25792A(DNSOutput dNSOutput, Compression2 compression2, boolean z9) {
        dNSOutput.m26057h(this.f21406n);
        dNSOutput.m26057h(this.f21405m);
        dNSOutput.m26057h(this.f21407o);
    }

    /* JADX INFO: renamed from: I */
    public double m25793I() {
        return Double.parseDouble(m25794J());
    }

    /* JADX INFO: renamed from: J */
    public String m25794J() {
        return Record.m26065d(this.f21405m, false);
    }

    /* JADX INFO: renamed from: K */
    public double m25795K() {
        return Double.parseDouble(m25796L());
    }

    /* JADX INFO: renamed from: L */
    public String m25796L() {
        return Record.m26065d(this.f21406n, false);
    }

    /* JADX INFO: renamed from: M */
    public final void m25797M(double d9, double d10) {
        if (d9 < -90.0d || d9 > 90.0d) {
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("illegal longitude ");
            stringBuffer.append(d9);
            throw new IllegalArgumentException(stringBuffer.toString());
        }
        if (d10 < -180.0d || d10 > 180.0d) {
            StringBuffer stringBuffer2 = new StringBuffer();
            stringBuffer2.append("illegal latitude ");
            stringBuffer2.append(d10);
            throw new IllegalArgumentException(stringBuffer2.toString());
        }
    }

    @Override // p488x8.Record
    /* JADX INFO: renamed from: p */
    public Record mo25798p() {
        return new GPOSRecord();
    }

    @Override // p488x8.Record
    /* JADX INFO: renamed from: y */
    public void mo25799y(DNSInput dNSInput) throws WireParseException {
        this.f21406n = dNSInput.m26030g();
        this.f21405m = dNSInput.m26030g();
        this.f21407o = dNSInput.m26030g();
        try {
            m25797M(m25795K(), m25793I());
        } catch (IllegalArgumentException e9) {
            throw new WireParseException(e9.getMessage());
        }
    }

    @Override // p488x8.Record
    /* JADX INFO: renamed from: z */
    public String mo25800z() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(Record.m26065d(this.f21406n, true));
        stringBuffer.append(" ");
        stringBuffer.append(Record.m26065d(this.f21405m, true));
        stringBuffer.append(" ");
        stringBuffer.append(Record.m26065d(this.f21407o, true));
        return stringBuffer.toString();
    }
}
