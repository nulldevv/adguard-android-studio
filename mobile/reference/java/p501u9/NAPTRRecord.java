package p501u9;

/* JADX INFO: renamed from: u9.Z, reason: use source file name */
/* JADX INFO: compiled from: NAPTRRecord.java */
/* JADX INFO: loaded from: classes3.dex */
public class NAPTRRecord extends Record {

    /* JADX INFO: renamed from: m */
    public int f40456m;

    /* JADX INFO: renamed from: n */
    public int f40457n;

    /* JADX INFO: renamed from: o */
    public byte[] f40458o;

    /* JADX INFO: renamed from: p */
    public byte[] f40459p;

    /* JADX INFO: renamed from: q */
    public byte[] f40460q;

    /* JADX INFO: renamed from: r */
    public Name3 f40461r;

    @Override // p501u9.Record
    /* JADX INFO: renamed from: A */
    public void mo38480A(DNSOutput dNSOutput, Compression2 compression2, boolean z9) {
        dNSOutput.m38746i(this.f40456m);
        dNSOutput.m38746i(this.f40457n);
        dNSOutput.m38745h(this.f40458o);
        dNSOutput.m38745h(this.f40459p);
        dNSOutput.m38745h(this.f40460q);
        this.f40461r.m38650A(dNSOutput, null, z9);
    }

    @Override // p501u9.Record
    /* JADX INFO: renamed from: k */
    public Name3 mo38514k() {
        return this.f40461r;
    }

    @Override // p501u9.Record
    /* JADX INFO: renamed from: o */
    public Record mo38486o() {
        return new NAPTRRecord();
    }

    @Override // p501u9.Record
    /* JADX INFO: renamed from: y */
    public void mo38487y(DNSInput dNSInput) {
        this.f40456m = dNSInput.m38719h();
        this.f40457n = dNSInput.m38719h();
        this.f40458o = dNSInput.m38718g();
        this.f40459p = dNSInput.m38718g();
        this.f40460q = dNSInput.m38718g();
        this.f40461r = new Name3(dNSInput);
    }

    @Override // p501u9.Record
    /* JADX INFO: renamed from: z */
    public String mo38488z() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f40456m);
        stringBuffer.append(" ");
        stringBuffer.append(this.f40457n);
        stringBuffer.append(" ");
        stringBuffer.append(Record.m38753c(this.f40458o, true));
        stringBuffer.append(" ");
        stringBuffer.append(Record.m38753c(this.f40459p, true));
        stringBuffer.append(" ");
        stringBuffer.append(Record.m38753c(this.f40460q, true));
        stringBuffer.append(" ");
        stringBuffer.append(this.f40461r);
        return stringBuffer.toString();
    }
}
