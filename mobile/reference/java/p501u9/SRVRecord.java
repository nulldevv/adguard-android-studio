package p501u9;

/* JADX INFO: renamed from: u9.G0, reason: use source file name */
/* JADX INFO: compiled from: SRVRecord.java */
/* JADX INFO: loaded from: classes3.dex */
public class SRVRecord extends Record {

    /* JADX INFO: renamed from: m */
    public int f40348m;

    /* JADX INFO: renamed from: n */
    public int f40349n;

    /* JADX INFO: renamed from: o */
    public int f40350o;

    /* JADX INFO: renamed from: p */
    public Name3 f40351p;

    @Override // p501u9.Record
    /* JADX INFO: renamed from: A */
    public void mo38480A(DNSOutput dNSOutput, Compression2 compression2, boolean z9) {
        dNSOutput.m38746i(this.f40348m);
        dNSOutput.m38746i(this.f40349n);
        dNSOutput.m38746i(this.f40350o);
        this.f40351p.m38650A(dNSOutput, null, z9);
    }

    @Override // p501u9.Record
    /* JADX INFO: renamed from: k */
    public Name3 mo38514k() {
        return this.f40351p;
    }

    @Override // p501u9.Record
    /* JADX INFO: renamed from: o */
    public Record mo38486o() {
        return new SRVRecord();
    }

    @Override // p501u9.Record
    /* JADX INFO: renamed from: y */
    public void mo38487y(DNSInput dNSInput) {
        this.f40348m = dNSInput.m38719h();
        this.f40349n = dNSInput.m38719h();
        this.f40350o = dNSInput.m38719h();
        this.f40351p = new Name3(dNSInput);
    }

    @Override // p501u9.Record
    /* JADX INFO: renamed from: z */
    public String mo38488z() {
        StringBuffer stringBuffer = new StringBuffer();
        StringBuffer stringBuffer2 = new StringBuffer();
        stringBuffer2.append(this.f40348m);
        stringBuffer2.append(" ");
        stringBuffer.append(stringBuffer2.toString());
        StringBuffer stringBuffer3 = new StringBuffer();
        stringBuffer3.append(this.f40349n);
        stringBuffer3.append(" ");
        stringBuffer.append(stringBuffer3.toString());
        StringBuffer stringBuffer4 = new StringBuffer();
        stringBuffer4.append(this.f40350o);
        stringBuffer4.append(" ");
        stringBuffer.append(stringBuffer4.toString());
        stringBuffer.append(this.f40351p);
        return stringBuffer.toString();
    }
}
