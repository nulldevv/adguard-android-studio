package p488x8;

import p508z8.base16;

/* JADX INFO: renamed from: x8.C, reason: use source file name */
/* JADX INFO: compiled from: GenericEDNSOption.java */
/* JADX INFO: loaded from: classes3.dex */
public class GenericEDNSOption extends EDNSOption {

    /* JADX INFO: renamed from: b */
    public byte[] f21410b;

    public GenericEDNSOption(int i9) {
        super(i9);
    }

    @Override // p488x8.EDNSOption
    /* JADX INFO: renamed from: c */
    public void mo25803c(DNSInput dNSInput) {
        this.f21410b = dNSInput.m26028e();
    }

    @Override // p488x8.EDNSOption
    /* JADX INFO: renamed from: d */
    public String mo25804d() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("<");
        stringBuffer.append(base16.m26408a(this.f21410b));
        stringBuffer.append(">");
        return stringBuffer.toString();
    }

    @Override // p488x8.EDNSOption
    /* JADX INFO: renamed from: e */
    public void mo25805e(DNSOutput dNSOutput) {
        dNSOutput.m26055f(this.f21410b);
    }
}
