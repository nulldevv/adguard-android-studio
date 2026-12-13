package p488x8;

/* JADX INFO: renamed from: x8.m0, reason: use source file name */
/* JADX INFO: compiled from: Opcode.java */
/* JADX INFO: loaded from: classes3.dex */
public final class Opcode {

    /* JADX INFO: renamed from: a */
    public static Mnemonic f21648a;

    static {
        Mnemonic mnemonic = new Mnemonic("DNS Opcode", 2);
        f21648a = mnemonic;
        mnemonic.m25911g(15);
        f21648a.m25913i("RESERVED");
        f21648a.m25912h(true);
        f21648a.m25906a(0, "QUERY");
        f21648a.m25906a(1, "IQUERY");
        f21648a.m25906a(2, "STATUS");
        f21648a.m25906a(4, "NOTIFY");
        f21648a.m25906a(5, "UPDATE");
    }

    /* JADX INFO: renamed from: a */
    public static String m26013a(int i9) {
        return f21648a.m25909e(i9);
    }
}
