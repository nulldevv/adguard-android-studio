package p501u9;

/* JADX INFO: renamed from: u9.g1, reason: use source file name */
/* JADX INFO: compiled from: X25Record.java */
/* JADX INFO: loaded from: classes3.dex */
public class X25Record extends Record {

    /* JADX INFO: renamed from: m */
    public byte[] f40498m;

    @Override // p501u9.Record
    /* JADX INFO: renamed from: A */
    public void mo38480A(DNSOutput dNSOutput, Compression2 compression2, boolean z9) {
        dNSOutput.m38745h(this.f40498m);
    }

    @Override // p501u9.Record
    /* JADX INFO: renamed from: o */
    public Record mo38486o() {
        return new X25Record();
    }

    @Override // p501u9.Record
    /* JADX INFO: renamed from: y */
    public void mo38487y(DNSInput dNSInput) {
        this.f40498m = dNSInput.m38718g();
    }

    @Override // p501u9.Record
    /* JADX INFO: renamed from: z */
    public String mo38488z() {
        return Record.m38753c(this.f40498m, true);
    }
}
