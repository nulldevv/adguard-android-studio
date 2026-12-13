package p501u9;

import androidx.core.internal.view.SupportMenu;
import java.util.Arrays;

/* JADX INFO: renamed from: u9.w, reason: use source file name */
/* JADX INFO: compiled from: EDNSOption.java */
/* JADX INFO: loaded from: classes3.dex */
public abstract class EDNSOption {

    /* JADX INFO: renamed from: a */
    public final int f40596a;

    /* JADX INFO: renamed from: u9.w$a */
    /* JADX INFO: compiled from: EDNSOption.java */
    public static class a {

        /* JADX INFO: renamed from: a */
        public static Mnemonic f40597a;

        static {
            Mnemonic mnemonic = new Mnemonic("EDNS Option Codes", 2);
            f40597a = mnemonic;
            mnemonic.m38599g(SupportMenu.USER_MASK);
            f40597a.m38601i("CODE");
            f40597a.m38600h(true);
            f40597a.m38594a(3, "NSID");
            f40597a.m38594a(8, "CLIENT_SUBNET");
        }

        /* JADX INFO: renamed from: a */
        public static String m38779a(int i10) {
            return f40597a.m38597e(i10);
        }
    }

    public EDNSOption(int i10) {
        this.f40596a = Record.m38755e("code", i10);
    }

    /* JADX INFO: renamed from: a */
    public static EDNSOption m38776a(DNSInput dNSInput) throws WireParseException {
        EDNSOption nSIDOption;
        int iM38719h = dNSInput.m38719h();
        int iM38719h2 = dNSInput.m38719h();
        if (dNSInput.m38722k() < iM38719h2) {
            throw new WireParseException("truncated option");
        }
        int iM38727p = dNSInput.m38727p();
        dNSInput.m38728q(iM38719h2);
        if (iM38719h != 3) {
            nSIDOption = iM38719h != 8 ? new GenericEDNSOption(iM38719h) : new ClientSubnetOption();
        } else {
            nSIDOption = new NSIDOption();
        }
        nSIDOption.mo38491c(dNSInput);
        dNSInput.m38725n(iM38727p);
        return nSIDOption;
    }

    /* JADX INFO: renamed from: b */
    public byte[] m38777b() {
        DNSOutput dNSOutput = new DNSOutput();
        mo38493e(dNSOutput);
        return dNSOutput.m38742e();
    }

    /* JADX INFO: renamed from: c */
    public abstract void mo38491c(DNSInput dNSInput);

    /* JADX INFO: renamed from: d */
    public abstract String mo38492d();

    /* JADX INFO: renamed from: e */
    public abstract void mo38493e(DNSOutput dNSOutput);

    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof EDNSOption)) {
            return false;
        }
        EDNSOption eDNSOption = (EDNSOption) obj;
        if (this.f40596a != eDNSOption.f40596a) {
            return false;
        }
        return Arrays.equals(m38777b(), eDNSOption.m38777b());
    }

    /* JADX INFO: renamed from: f */
    public void m38778f(DNSOutput dNSOutput) {
        dNSOutput.m38746i(this.f40596a);
        int iM38739b = dNSOutput.m38739b();
        dNSOutput.m38746i(0);
        mo38493e(dNSOutput);
        dNSOutput.m38747j((dNSOutput.m38739b() - iM38739b) - 2, iM38739b);
    }

    public int hashCode() {
        int i10 = 0;
        for (byte b10 : m38777b()) {
            i10 += (i10 << 3) + (b10 & 255);
        }
        return i10;
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("{");
        stringBuffer.append(a.m38779a(this.f40596a));
        stringBuffer.append(": ");
        stringBuffer.append(mo38492d());
        stringBuffer.append("}");
        return stringBuffer.toString();
    }
}
