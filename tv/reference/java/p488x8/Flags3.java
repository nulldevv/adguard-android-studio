package p488x8;

/* JADX INFO: renamed from: x8.z, reason: use source file name */
/* JADX INFO: compiled from: Flags.java */
/* JADX INFO: loaded from: classes3.dex */
public final class Flags3 {

    /* JADX INFO: renamed from: a */
    public static Mnemonic f21708a;

    static {
        Mnemonic mnemonic = new Mnemonic("DNS Header Flag", 3);
        f21708a = mnemonic;
        mnemonic.m25911g(15);
        f21708a.m25913i("FLAG");
        f21708a.m25912h(true);
        f21708a.m25906a(0, "qr");
        f21708a.m25906a(5, "aa");
        f21708a.m25906a(6, "tc");
        f21708a.m25906a(7, "rd");
        f21708a.m25906a(8, "ra");
        f21708a.m25906a(10, "ad");
        f21708a.m25906a(11, "cd");
    }

    /* JADX INFO: renamed from: a */
    public static boolean m26102a(int i9) {
        f21708a.mo25902d(i9);
        return (i9 < 1 || i9 > 4) && i9 < 12;
    }

    /* JADX INFO: renamed from: b */
    public static String m26103b(int i9) {
        return f21708a.m25909e(i9);
    }
}
