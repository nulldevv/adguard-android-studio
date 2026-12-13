package p488x8;

import androidx.core.internal.view.SupportMenu;

/* JADX INFO: renamed from: x8.u0, reason: use source file name */
/* JADX INFO: compiled from: Rcode.java */
/* JADX INFO: loaded from: classes3.dex */
public final class Rcode {

    /* JADX INFO: renamed from: a */
    public static Mnemonic f21677a = new Mnemonic("DNS Rcode", 2);

    /* JADX INFO: renamed from: b */
    public static Mnemonic f21678b = new Mnemonic("TSIG rcode", 2);

    static {
        f21677a.m25911g(4095);
        f21677a.m25913i("RESERVED");
        f21677a.m25912h(true);
        f21677a.m25906a(0, "NOERROR");
        f21677a.m25906a(1, "FORMERR");
        f21677a.m25906a(2, "SERVFAIL");
        f21677a.m25906a(3, "NXDOMAIN");
        f21677a.m25906a(4, "NOTIMP");
        f21677a.m25907b(4, "NOTIMPL");
        f21677a.m25906a(5, "REFUSED");
        f21677a.m25906a(6, "YXDOMAIN");
        f21677a.m25906a(7, "YXRRSET");
        f21677a.m25906a(8, "NXRRSET");
        f21677a.m25906a(9, "NOTAUTH");
        f21677a.m25906a(10, "NOTZONE");
        f21677a.m25906a(16, "BADVERS");
        f21678b.m25911g(SupportMenu.USER_MASK);
        f21678b.m25913i("RESERVED");
        f21678b.m25912h(true);
        f21678b.m25908c(f21677a);
        f21678b.m25906a(16, "BADSIG");
        f21678b.m25906a(17, "BADKEY");
        f21678b.m25906a(18, "BADTIME");
        f21678b.m25906a(19, "BADMODE");
    }

    /* JADX INFO: renamed from: a */
    public static String m26062a(int i9) {
        return f21678b.m25909e(i9);
    }

    /* JADX INFO: renamed from: b */
    public static String m26063b(int i9) {
        return f21677a.m25909e(i9);
    }
}
