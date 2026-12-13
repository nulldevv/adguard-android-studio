package p488x8;

/* JADX INFO: renamed from: x8.E0, reason: use source file name */
/* JADX INFO: compiled from: SOARecord.java */
/* JADX INFO: loaded from: classes3.dex */
public class SOARecord extends Record {

    /* JADX INFO: renamed from: m */
    public Name3 f21426m;

    /* JADX INFO: renamed from: n */
    public Name3 f21427n;

    /* JADX INFO: renamed from: o */
    public long f21428o;

    /* JADX INFO: renamed from: p */
    public long f21429p;

    /* JADX INFO: renamed from: q */
    public long f21430q;

    /* JADX INFO: renamed from: r */
    public long f21431r;

    /* JADX INFO: renamed from: s */
    public long f21432s;

    public SOARecord() {
    }

    @Override // p488x8.Record
    /* JADX INFO: renamed from: A */
    public void mo25792A(DNSOutput dNSOutput, Compression2 compression2, boolean z9) {
        this.f21426m.m25962A(dNSOutput, compression2, z9);
        this.f21427n.m25962A(dNSOutput, compression2, z9);
        dNSOutput.m26060k(this.f21428o);
        dNSOutput.m26060k(this.f21429p);
        dNSOutput.m26060k(this.f21430q);
        dNSOutput.m26060k(this.f21431r);
        dNSOutput.m26060k(this.f21432s);
    }

    /* JADX INFO: renamed from: I */
    public long m25824I() {
        return this.f21432s;
    }

    /* JADX INFO: renamed from: J */
    public long m25825J() {
        return this.f21428o;
    }

    @Override // p488x8.Record
    /* JADX INFO: renamed from: p */
    public Record mo25798p() {
        return new SOARecord();
    }

    @Override // p488x8.Record
    /* JADX INFO: renamed from: y */
    public void mo25799y(DNSInput dNSInput) {
        this.f21426m = new Name3(dNSInput);
        this.f21427n = new Name3(dNSInput);
        this.f21428o = dNSInput.m26032i();
        this.f21429p = dNSInput.m26032i();
        this.f21430q = dNSInput.m26032i();
        this.f21431r = dNSInput.m26032i();
        this.f21432s = dNSInput.m26032i();
    }

    @Override // p488x8.Record
    /* JADX INFO: renamed from: z */
    public String mo25800z() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f21426m);
        stringBuffer.append(" ");
        stringBuffer.append(this.f21427n);
        if (Options2.m26016a("multiline")) {
            stringBuffer.append(" (\n\t\t\t\t\t");
            stringBuffer.append(this.f21428o);
            stringBuffer.append("\t; serial\n\t\t\t\t\t");
            stringBuffer.append(this.f21429p);
            stringBuffer.append("\t; refresh\n\t\t\t\t\t");
            stringBuffer.append(this.f21430q);
            stringBuffer.append("\t; retry\n\t\t\t\t\t");
            stringBuffer.append(this.f21431r);
            stringBuffer.append("\t; expire\n\t\t\t\t\t");
            stringBuffer.append(this.f21432s);
            stringBuffer.append(" )\t; minimum");
        } else {
            stringBuffer.append(" ");
            stringBuffer.append(this.f21428o);
            stringBuffer.append(" ");
            stringBuffer.append(this.f21429p);
            stringBuffer.append(" ");
            stringBuffer.append(this.f21430q);
            stringBuffer.append(" ");
            stringBuffer.append(this.f21431r);
            stringBuffer.append(" ");
            stringBuffer.append(this.f21432s);
        }
        return stringBuffer.toString();
    }

    public SOARecord(Name3 name3, int i9, long j9, Name3 name4, Name3 name5, long j10, long j11, long j12, long j13, long j14) {
        super(name3, 6, i9, j9);
        this.f21426m = Record.m26066e("host", name4);
        this.f21427n = Record.m26066e("admin", name5);
        this.f21428o = Record.m26068g("serial", j10);
        this.f21429p = Record.m26068g("refresh", j11);
        this.f21430q = Record.m26068g("retry", j12);
        this.f21431r = Record.m26068g("expire", j13);
        this.f21432s = Record.m26068g("minimum", j14);
    }
}
