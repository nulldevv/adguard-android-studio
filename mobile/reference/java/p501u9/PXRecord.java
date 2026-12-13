package p501u9;

/* JADX INFO: renamed from: u9.p0, reason: use source file name */
/* JADX INFO: compiled from: PXRecord.java */
/* JADX INFO: loaded from: classes3.dex */
public class PXRecord extends Record {

    /* JADX INFO: renamed from: m */
    public int f40565m;

    /* JADX INFO: renamed from: n */
    public Name3 f40566n;

    /* JADX INFO: renamed from: o */
    public Name3 f40567o;

    @Override // p501u9.Record
    /* JADX INFO: renamed from: A */
    public void mo38480A(DNSOutput dNSOutput, Compression2 compression2, boolean z9) {
        dNSOutput.m38746i(this.f40565m);
        this.f40566n.m38650A(dNSOutput, null, z9);
        this.f40567o.m38650A(dNSOutput, null, z9);
    }

    @Override // p501u9.Record
    /* JADX INFO: renamed from: o */
    public Record mo38486o() {
        return new PXRecord();
    }

    @Override // p501u9.Record
    /* JADX INFO: renamed from: y */
    public void mo38487y(DNSInput dNSInput) {
        this.f40565m = dNSInput.m38719h();
        this.f40566n = new Name3(dNSInput);
        this.f40567o = new Name3(dNSInput);
    }

    @Override // p501u9.Record
    /* JADX INFO: renamed from: z */
    public String mo38488z() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f40565m);
        stringBuffer.append(" ");
        stringBuffer.append(this.f40566n);
        stringBuffer.append(" ");
        stringBuffer.append(this.f40567o);
        return stringBuffer.toString();
    }
}
