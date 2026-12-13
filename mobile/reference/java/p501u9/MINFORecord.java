package p501u9;

/* JADX INFO: renamed from: u9.U, reason: use source file name */
/* JADX INFO: compiled from: MINFORecord.java */
/* JADX INFO: loaded from: classes3.dex */
public class MINFORecord extends Record {

    /* JADX INFO: renamed from: m */
    public Name3 f40434m;

    /* JADX INFO: renamed from: n */
    public Name3 f40435n;

    @Override // p501u9.Record
    /* JADX INFO: renamed from: A */
    public void mo38480A(DNSOutput dNSOutput, Compression2 compression2, boolean z9) {
        this.f40434m.m38650A(dNSOutput, null, z9);
        this.f40435n.m38650A(dNSOutput, null, z9);
    }

    @Override // p501u9.Record
    /* JADX INFO: renamed from: o */
    public Record mo38486o() {
        return new MINFORecord();
    }

    @Override // p501u9.Record
    /* JADX INFO: renamed from: y */
    public void mo38487y(DNSInput dNSInput) {
        this.f40434m = new Name3(dNSInput);
        this.f40435n = new Name3(dNSInput);
    }

    @Override // p501u9.Record
    /* JADX INFO: renamed from: z */
    public String mo38488z() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f40434m);
        stringBuffer.append(" ");
        stringBuffer.append(this.f40435n);
        return stringBuffer.toString();
    }
}
