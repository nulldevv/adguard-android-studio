package p501u9;

/* JADX INFO: renamed from: u9.E0, reason: use source file name */
/* JADX INFO: compiled from: SOARecord.java */
/* JADX INFO: loaded from: classes3.dex */
public class SOARecord extends Record {

    /* JADX INFO: renamed from: m */
    public Name3 f40334m;

    /* JADX INFO: renamed from: n */
    public Name3 f40335n;

    /* JADX INFO: renamed from: o */
    public long f40336o;

    /* JADX INFO: renamed from: p */
    public long f40337p;

    /* JADX INFO: renamed from: q */
    public long f40338q;

    /* JADX INFO: renamed from: r */
    public long f40339r;

    /* JADX INFO: renamed from: s */
    public long f40340s;

    public SOARecord() {
    }

    @Override // p501u9.Record
    /* JADX INFO: renamed from: A */
    public void mo38480A(DNSOutput dNSOutput, Compression2 compression2, boolean z9) {
        this.f40334m.m38650A(dNSOutput, compression2, z9);
        this.f40335n.m38650A(dNSOutput, compression2, z9);
        dNSOutput.m38748k(this.f40336o);
        dNSOutput.m38748k(this.f40337p);
        dNSOutput.m38748k(this.f40338q);
        dNSOutput.m38748k(this.f40339r);
        dNSOutput.m38748k(this.f40340s);
    }

    /* JADX INFO: renamed from: I */
    public long m38512I() {
        return this.f40340s;
    }

    /* JADX INFO: renamed from: J */
    public long m38513J() {
        return this.f40336o;
    }

    @Override // p501u9.Record
    /* JADX INFO: renamed from: o */
    public Record mo38486o() {
        return new SOARecord();
    }

    @Override // p501u9.Record
    /* JADX INFO: renamed from: y */
    public void mo38487y(DNSInput dNSInput) {
        this.f40334m = new Name3(dNSInput);
        this.f40335n = new Name3(dNSInput);
        this.f40336o = dNSInput.m38720i();
        this.f40337p = dNSInput.m38720i();
        this.f40338q = dNSInput.m38720i();
        this.f40339r = dNSInput.m38720i();
        this.f40340s = dNSInput.m38720i();
    }

    @Override // p501u9.Record
    /* JADX INFO: renamed from: z */
    public String mo38488z() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f40334m);
        stringBuffer.append(" ");
        stringBuffer.append(this.f40335n);
        if (Options2.m38704a("multiline")) {
            stringBuffer.append(" (\n\t\t\t\t\t");
            stringBuffer.append(this.f40336o);
            stringBuffer.append("\t; serial\n\t\t\t\t\t");
            stringBuffer.append(this.f40337p);
            stringBuffer.append("\t; refresh\n\t\t\t\t\t");
            stringBuffer.append(this.f40338q);
            stringBuffer.append("\t; retry\n\t\t\t\t\t");
            stringBuffer.append(this.f40339r);
            stringBuffer.append("\t; expire\n\t\t\t\t\t");
            stringBuffer.append(this.f40340s);
            stringBuffer.append(" )\t; minimum");
        } else {
            stringBuffer.append(" ");
            stringBuffer.append(this.f40336o);
            stringBuffer.append(" ");
            stringBuffer.append(this.f40337p);
            stringBuffer.append(" ");
            stringBuffer.append(this.f40338q);
            stringBuffer.append(" ");
            stringBuffer.append(this.f40339r);
            stringBuffer.append(" ");
            stringBuffer.append(this.f40340s);
        }
        return stringBuffer.toString();
    }

    public SOARecord(Name3 name3, int i10, long j10, Name3 name4, Name3 name5, long j11, long j12, long j13, long j14, long j15) {
        super(name3, 6, i10, j10);
        this.f40334m = Record.m38754d("host", name4);
        this.f40335n = Record.m38754d("admin", name5);
        this.f40336o = Record.m38756f("serial", j11);
        this.f40337p = Record.m38756f("refresh", j12);
        this.f40338q = Record.m38756f("retry", j13);
        this.f40339r = Record.m38756f("expire", j14);
        this.f40340s = Record.m38756f("minimum", j15);
    }
}
