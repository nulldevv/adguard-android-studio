package p501u9;

/* JADX INFO: renamed from: u9.z, reason: use source file name */
/* JADX INFO: compiled from: Flags.java */
/* JADX INFO: loaded from: classes3.dex */
public final class Flags3 {

    /* JADX INFO: renamed from: a */
    public static Mnemonic f40616a;

    static {
        Mnemonic mnemonic = new Mnemonic("DNS Header Flag", 3);
        f40616a = mnemonic;
        mnemonic.m38599g(15);
        f40616a.m38601i("FLAG");
        f40616a.m38600h(true);
        f40616a.m38594a(0, "qr");
        f40616a.m38594a(5, "aa");
        f40616a.m38594a(6, "tc");
        f40616a.m38594a(7, "rd");
        f40616a.m38594a(8, "ra");
        f40616a.m38594a(10, "ad");
        f40616a.m38594a(11, "cd");
    }

    /* JADX INFO: renamed from: a */
    public static boolean m38790a(int i10) {
        f40616a.mo38590d(i10);
        return (i10 < 1 || i10 > 4) && i10 < 12;
    }

    /* JADX INFO: renamed from: b */
    public static String m38791b(int i10) {
        return f40616a.m38597e(i10);
    }
}
