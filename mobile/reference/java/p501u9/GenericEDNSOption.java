package p501u9;

import p523w9.base16;

/* JADX INFO: renamed from: u9.C, reason: use source file name */
/* JADX INFO: compiled from: GenericEDNSOption.java */
/* JADX INFO: loaded from: classes3.dex */
public class GenericEDNSOption extends EDNSOption {

    /* JADX INFO: renamed from: b */
    public byte[] f40318b;

    public GenericEDNSOption(int i10) {
        super(i10);
    }

    @Override // p501u9.EDNSOption
    /* JADX INFO: renamed from: c */
    public void mo38491c(DNSInput dNSInput) {
        this.f40318b = dNSInput.m38716e();
    }

    @Override // p501u9.EDNSOption
    /* JADX INFO: renamed from: d */
    public String mo38492d() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("<");
        stringBuffer.append(base16.m39718a(this.f40318b));
        stringBuffer.append(">");
        return stringBuffer.toString();
    }

    @Override // p501u9.EDNSOption
    /* JADX INFO: renamed from: e */
    public void mo38493e(DNSOutput dNSOutput) {
        dNSOutput.m38743f(this.f40318b);
    }
}
