package p501u9;

/* JADX INFO: renamed from: u9.e0, reason: use source file name */
/* JADX INFO: compiled from: NSECRecord.java */
/* JADX INFO: loaded from: classes3.dex */
public class NSECRecord extends Record {

    /* JADX INFO: renamed from: m */
    public Name3 f40492m;

    /* JADX INFO: renamed from: n */
    public TypeBitmap f40493n;

    @Override // p501u9.Record
    /* JADX INFO: renamed from: A */
    public void mo38480A(DNSOutput dNSOutput, Compression2 compression2, boolean z9) {
        this.f40492m.m38650A(dNSOutput, null, false);
        this.f40493n.m38604c(dNSOutput);
    }

    @Override // p501u9.Record
    /* JADX INFO: renamed from: o */
    public Record mo38486o() {
        return new NSECRecord();
    }

    @Override // p501u9.Record
    /* JADX INFO: renamed from: y */
    public void mo38487y(DNSInput dNSInput) {
        this.f40492m = new Name3(dNSInput);
        this.f40493n = new TypeBitmap(dNSInput);
    }

    @Override // p501u9.Record
    /* JADX INFO: renamed from: z */
    public String mo38488z() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f40492m);
        if (!this.f40493n.m38603a()) {
            stringBuffer.append(' ');
            stringBuffer.append(this.f40493n.toString());
        }
        return stringBuffer.toString();
    }
}
