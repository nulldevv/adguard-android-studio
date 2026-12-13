package p501u9;

/* JADX INFO: renamed from: u9.Z0, reason: use source file name */
/* JADX INFO: compiled from: U16NameBase.java */
/* JADX INFO: loaded from: classes3.dex */
public abstract class U16NameBase extends Record {

    /* JADX INFO: renamed from: m */
    public int f40462m;

    /* JADX INFO: renamed from: n */
    public Name3 f40463n;

    @Override // p501u9.Record
    /* JADX INFO: renamed from: A */
    public void mo38480A(DNSOutput dNSOutput, Compression2 compression2, boolean z9) {
        dNSOutput.m38746i(this.f40462m);
        this.f40463n.m38650A(dNSOutput, null, z9);
    }

    /* JADX INFO: renamed from: I */
    public Name3 m38605I() {
        return this.f40463n;
    }

    @Override // p501u9.Record
    /* JADX INFO: renamed from: y */
    public void mo38487y(DNSInput dNSInput) {
        this.f40462m = dNSInput.m38719h();
        this.f40463n = new Name3(dNSInput);
    }

    @Override // p501u9.Record
    /* JADX INFO: renamed from: z */
    public String mo38488z() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f40462m);
        stringBuffer.append(" ");
        stringBuffer.append(this.f40463n);
        return stringBuffer.toString();
    }
}
