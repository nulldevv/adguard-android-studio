package p501u9;

/* JADX INFO: renamed from: u9.B, reason: use source file name */
/* JADX INFO: compiled from: GPOSRecord.java */
/* JADX INFO: loaded from: classes3.dex */
public class GPOSRecord extends Record {

    /* JADX INFO: renamed from: m */
    public byte[] f40313m;

    /* JADX INFO: renamed from: n */
    public byte[] f40314n;

    /* JADX INFO: renamed from: o */
    public byte[] f40315o;

    @Override // p501u9.Record
    /* JADX INFO: renamed from: A */
    public void mo38480A(DNSOutput dNSOutput, Compression2 compression2, boolean z9) {
        dNSOutput.m38745h(this.f40314n);
        dNSOutput.m38745h(this.f40313m);
        dNSOutput.m38745h(this.f40315o);
    }

    /* JADX INFO: renamed from: I */
    public double m38481I() {
        return Double.parseDouble(m38482J());
    }

    /* JADX INFO: renamed from: J */
    public String m38482J() {
        return Record.m38753c(this.f40313m, false);
    }

    /* JADX INFO: renamed from: K */
    public double m38483K() {
        return Double.parseDouble(m38484L());
    }

    /* JADX INFO: renamed from: L */
    public String m38484L() {
        return Record.m38753c(this.f40314n, false);
    }

    /* JADX INFO: renamed from: M */
    public final void m38485M(double d10, double d11) {
        if (d10 < -90.0d || d10 > 90.0d) {
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("illegal longitude ");
            stringBuffer.append(d10);
            throw new IllegalArgumentException(stringBuffer.toString());
        }
        if (d11 < -180.0d || d11 > 180.0d) {
            StringBuffer stringBuffer2 = new StringBuffer();
            stringBuffer2.append("illegal latitude ");
            stringBuffer2.append(d11);
            throw new IllegalArgumentException(stringBuffer2.toString());
        }
    }

    @Override // p501u9.Record
    /* JADX INFO: renamed from: o */
    public Record mo38486o() {
        return new GPOSRecord();
    }

    @Override // p501u9.Record
    /* JADX INFO: renamed from: y */
    public void mo38487y(DNSInput dNSInput) throws WireParseException {
        this.f40314n = dNSInput.m38718g();
        this.f40313m = dNSInput.m38718g();
        this.f40315o = dNSInput.m38718g();
        try {
            m38485M(m38483K(), m38481I());
        } catch (IllegalArgumentException e10) {
            throw new WireParseException(e10.getMessage());
        }
    }

    @Override // p501u9.Record
    /* JADX INFO: renamed from: z */
    public String mo38488z() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(Record.m38753c(this.f40314n, true));
        stringBuffer.append(" ");
        stringBuffer.append(Record.m38753c(this.f40313m, true));
        stringBuffer.append(" ");
        stringBuffer.append(Record.m38753c(this.f40315o, true));
        return stringBuffer.toString();
    }
}
