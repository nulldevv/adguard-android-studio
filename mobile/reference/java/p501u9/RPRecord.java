package p501u9;

/* JADX INFO: renamed from: u9.q0, reason: use source file name */
/* JADX INFO: compiled from: RPRecord.java */
/* JADX INFO: loaded from: classes3.dex */
public class RPRecord extends Record {

    /* JADX INFO: renamed from: m */
    public Name3 f40572m;

    /* JADX INFO: renamed from: n */
    public Name3 f40573n;

    @Override // p501u9.Record
    /* JADX INFO: renamed from: A */
    public void mo38480A(DNSOutput dNSOutput, Compression2 compression2, boolean z9) {
        this.f40572m.m38650A(dNSOutput, null, z9);
        this.f40573n.m38650A(dNSOutput, null, z9);
    }

    @Override // p501u9.Record
    /* JADX INFO: renamed from: o */
    public Record mo38486o() {
        return new RPRecord();
    }

    @Override // p501u9.Record
    /* JADX INFO: renamed from: y */
    public void mo38487y(DNSInput dNSInput) {
        this.f40572m = new Name3(dNSInput);
        this.f40573n = new Name3(dNSInput);
    }

    @Override // p501u9.Record
    /* JADX INFO: renamed from: z */
    public String mo38488z() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f40572m);
        stringBuffer.append(" ");
        stringBuffer.append(this.f40573n);
        return stringBuffer.toString();
    }
}
