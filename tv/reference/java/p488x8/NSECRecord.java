package p488x8;

/* JADX INFO: renamed from: x8.e0, reason: use source file name */
/* JADX INFO: compiled from: NSECRecord.java */
/* JADX INFO: loaded from: classes3.dex */
public class NSECRecord extends Record {

    /* JADX INFO: renamed from: m */
    public Name3 f21584m;

    /* JADX INFO: renamed from: n */
    public TypeBitmap f21585n;

    @Override // p488x8.Record
    /* JADX INFO: renamed from: A */
    public void mo25792A(DNSOutput dNSOutput, Compression2 compression2, boolean z9) {
        this.f21584m.m25962A(dNSOutput, null, false);
        this.f21585n.m25916c(dNSOutput);
    }

    @Override // p488x8.Record
    /* JADX INFO: renamed from: p */
    public Record mo25798p() {
        return new NSECRecord();
    }

    @Override // p488x8.Record
    /* JADX INFO: renamed from: y */
    public void mo25799y(DNSInput dNSInput) {
        this.f21584m = new Name3(dNSInput);
        this.f21585n = new TypeBitmap(dNSInput);
    }

    @Override // p488x8.Record
    /* JADX INFO: renamed from: z */
    public String mo25800z() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f21584m);
        if (!this.f21585n.m25915a()) {
            stringBuffer.append(' ');
            stringBuffer.append(this.f21585n.toString());
        }
        return stringBuffer.toString();
    }
}
