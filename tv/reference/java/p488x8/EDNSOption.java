package p488x8;

import androidx.core.internal.view.SupportMenu;
import java.util.Arrays;

/* JADX INFO: renamed from: x8.w, reason: use source file name */
/* JADX INFO: compiled from: EDNSOption.java */
/* JADX INFO: loaded from: classes3.dex */
public abstract class EDNSOption {

    /* JADX INFO: renamed from: a */
    public final int f21688a;

    /* JADX INFO: renamed from: x8.w$a */
    /* JADX INFO: compiled from: EDNSOption.java */
    public static class a {

        /* JADX INFO: renamed from: a */
        public static Mnemonic f21689a;

        static {
            Mnemonic mnemonic = new Mnemonic("EDNS Option Codes", 2);
            f21689a = mnemonic;
            mnemonic.m25911g(SupportMenu.USER_MASK);
            f21689a.m25913i("CODE");
            f21689a.m25912h(true);
            f21689a.m25906a(3, "NSID");
            f21689a.m25906a(8, "CLIENT_SUBNET");
        }

        /* JADX INFO: renamed from: a */
        public static String m26091a(int i9) {
            return f21689a.m25909e(i9);
        }
    }

    public EDNSOption(int i9) {
        this.f21688a = Record.m26067f("code", i9);
    }

    /* JADX INFO: renamed from: a */
    public static EDNSOption m26088a(DNSInput dNSInput) throws WireParseException {
        EDNSOption nSIDOption;
        int iM26031h = dNSInput.m26031h();
        int iM26031h2 = dNSInput.m26031h();
        if (dNSInput.m26034k() < iM26031h2) {
            throw new WireParseException("truncated option");
        }
        int iM26039p = dNSInput.m26039p();
        dNSInput.m26040q(iM26031h2);
        if (iM26031h != 3) {
            nSIDOption = iM26031h != 8 ? new GenericEDNSOption(iM26031h) : new ClientSubnetOption();
        } else {
            nSIDOption = new NSIDOption();
        }
        nSIDOption.mo25803c(dNSInput);
        dNSInput.m26037n(iM26039p);
        return nSIDOption;
    }

    /* JADX INFO: renamed from: b */
    public byte[] m26089b() {
        DNSOutput dNSOutput = new DNSOutput();
        mo25805e(dNSOutput);
        return dNSOutput.m26054e();
    }

    /* JADX INFO: renamed from: c */
    public abstract void mo25803c(DNSInput dNSInput);

    /* JADX INFO: renamed from: d */
    public abstract String mo25804d();

    /* JADX INFO: renamed from: e */
    public abstract void mo25805e(DNSOutput dNSOutput);

    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof EDNSOption)) {
            return false;
        }
        EDNSOption eDNSOption = (EDNSOption) obj;
        if (this.f21688a != eDNSOption.f21688a) {
            return false;
        }
        return Arrays.equals(m26089b(), eDNSOption.m26089b());
    }

    /* JADX INFO: renamed from: f */
    public void m26090f(DNSOutput dNSOutput) {
        dNSOutput.m26058i(this.f21688a);
        int iM26051b = dNSOutput.m26051b();
        dNSOutput.m26058i(0);
        mo25805e(dNSOutput);
        dNSOutput.m26059j((dNSOutput.m26051b() - iM26051b) - 2, iM26051b);
    }

    public int hashCode() {
        int i9 = 0;
        for (byte b9 : m26089b()) {
            i9 += (i9 << 3) + (b9 & 255);
        }
        return i9;
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("{");
        stringBuffer.append(a.m26091a(this.f21688a));
        stringBuffer.append(": ");
        stringBuffer.append(mo25804d());
        stringBuffer.append("}");
        return stringBuffer.toString();
    }
}
