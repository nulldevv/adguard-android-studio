package p488x8;

/* JADX INFO: renamed from: x8.Z0, reason: use source file name */
/* JADX INFO: compiled from: U16NameBase.java */
/* JADX INFO: loaded from: classes3.dex */
public abstract class U16NameBase extends Record {

    /* JADX INFO: renamed from: m */
    public int f21554m;

    /* JADX INFO: renamed from: n */
    public Name3 f21555n;

    @Override // p488x8.Record
    /* JADX INFO: renamed from: A */
    public void mo25792A(DNSOutput dNSOutput, Compression2 compression2, boolean z9) {
        dNSOutput.m26058i(this.f21554m);
        this.f21555n.m25962A(dNSOutput, null, z9);
    }

    /* JADX INFO: renamed from: I */
    public Name3 m25917I() {
        return this.f21555n;
    }

    @Override // p488x8.Record
    /* JADX INFO: renamed from: y */
    public void mo25799y(DNSInput dNSInput) {
        this.f21554m = dNSInput.m26031h();
        this.f21555n = new Name3(dNSInput);
    }

    @Override // p488x8.Record
    /* JADX INFO: renamed from: z */
    public String mo25800z() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f21554m);
        stringBuffer.append(" ");
        stringBuffer.append(this.f21555n);
        return stringBuffer.toString();
    }
}
