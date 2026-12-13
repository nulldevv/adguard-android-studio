package p488x8;

/* JADX INFO: renamed from: x8.G, reason: use source file name */
/* JADX INFO: compiled from: ISDNRecord.java */
/* JADX INFO: loaded from: classes3.dex */
public class ISDNRecord extends Record {

    /* JADX INFO: renamed from: m */
    public byte[] f21438m;

    /* JADX INFO: renamed from: n */
    public byte[] f21439n;

    @Override // p488x8.Record
    /* JADX INFO: renamed from: A */
    public void mo25792A(DNSOutput dNSOutput, Compression2 compression2, boolean z9) {
        dNSOutput.m26057h(this.f21438m);
        byte[] bArr = this.f21439n;
        if (bArr != null) {
            dNSOutput.m26057h(bArr);
        }
    }

    @Override // p488x8.Record
    /* JADX INFO: renamed from: p */
    public Record mo25798p() {
        return new ISDNRecord();
    }

    @Override // p488x8.Record
    /* JADX INFO: renamed from: y */
    public void mo25799y(DNSInput dNSInput) {
        this.f21438m = dNSInput.m26030g();
        if (dNSInput.m26034k() > 0) {
            this.f21439n = dNSInput.m26030g();
        }
    }

    @Override // p488x8.Record
    /* JADX INFO: renamed from: z */
    public String mo25800z() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(Record.m26065d(this.f21438m, true));
        if (this.f21439n != null) {
            stringBuffer.append(" ");
            stringBuffer.append(Record.m26065d(this.f21439n, true));
        }
        return stringBuffer.toString();
    }
}
