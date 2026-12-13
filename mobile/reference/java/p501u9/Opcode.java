package p501u9;

/* JADX INFO: renamed from: u9.m0, reason: use source file name */
/* JADX INFO: compiled from: Opcode.java */
/* JADX INFO: loaded from: classes3.dex */
public final class Opcode {

    /* JADX INFO: renamed from: a */
    public static Mnemonic f40556a;

    static {
        Mnemonic mnemonic = new Mnemonic("DNS Opcode", 2);
        f40556a = mnemonic;
        mnemonic.m38599g(15);
        f40556a.m38601i("RESERVED");
        f40556a.m38600h(true);
        f40556a.m38594a(0, "QUERY");
        f40556a.m38594a(1, "IQUERY");
        f40556a.m38594a(2, "STATUS");
        f40556a.m38594a(4, "NOTIFY");
        f40556a.m38594a(5, "UPDATE");
    }

    /* JADX INFO: renamed from: a */
    public static String m38701a(int i10) {
        return f40556a.m38597e(i10);
    }
}
