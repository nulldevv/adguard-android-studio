package p501u9;

import androidx.core.internal.view.SupportMenu;

/* JADX INFO: renamed from: u9.u0, reason: use source file name */
/* JADX INFO: compiled from: Rcode.java */
/* JADX INFO: loaded from: classes3.dex */
public final class Rcode {

    /* JADX INFO: renamed from: a */
    public static Mnemonic f40585a = new Mnemonic("DNS Rcode", 2);

    /* JADX INFO: renamed from: b */
    public static Mnemonic f40586b = new Mnemonic("TSIG rcode", 2);

    static {
        f40585a.m38599g(4095);
        f40585a.m38601i("RESERVED");
        f40585a.m38600h(true);
        f40585a.m38594a(0, "NOERROR");
        f40585a.m38594a(1, "FORMERR");
        f40585a.m38594a(2, "SERVFAIL");
        f40585a.m38594a(3, "NXDOMAIN");
        f40585a.m38594a(4, "NOTIMP");
        f40585a.m38595b(4, "NOTIMPL");
        f40585a.m38594a(5, "REFUSED");
        f40585a.m38594a(6, "YXDOMAIN");
        f40585a.m38594a(7, "YXRRSET");
        f40585a.m38594a(8, "NXRRSET");
        f40585a.m38594a(9, "NOTAUTH");
        f40585a.m38594a(10, "NOTZONE");
        f40585a.m38594a(16, "BADVERS");
        f40586b.m38599g(SupportMenu.USER_MASK);
        f40586b.m38601i("RESERVED");
        f40586b.m38600h(true);
        f40586b.m38596c(f40585a);
        f40586b.m38594a(16, "BADSIG");
        f40586b.m38594a(17, "BADKEY");
        f40586b.m38594a(18, "BADTIME");
        f40586b.m38594a(19, "BADMODE");
    }

    /* JADX INFO: renamed from: a */
    public static String m38750a(int i10) {
        return f40586b.m38597e(i10);
    }

    /* JADX INFO: renamed from: b */
    public static String m38751b(int i10) {
        return f40585a.m38597e(i10);
    }
}
