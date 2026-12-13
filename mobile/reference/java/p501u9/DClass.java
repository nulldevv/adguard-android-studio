package p501u9;

/* JADX INFO: renamed from: u9.o, reason: use source file name */
/* JADX INFO: compiled from: DClass.java */
/* JADX INFO: loaded from: classes3.dex */
public final class DClass {

    /* JADX INFO: renamed from: a */
    public static Mnemonic f40563a;

    /* JADX INFO: renamed from: u9.o$a */
    /* JADX INFO: compiled from: DClass.java */
    public static class a extends Mnemonic {
        public a() {
            super("DClass", 2);
            m38601i("CLASS");
        }

        @Override // p501u9.Mnemonic
        /* JADX INFO: renamed from: d */
        public void mo38590d(int i10) {
            DClass.m38708a(i10);
        }
    }

    static {
        a aVar = new a();
        f40563a = aVar;
        aVar.m38594a(1, "IN");
        f40563a.m38594a(3, "CH");
        f40563a.m38595b(3, "CHAOS");
        f40563a.m38594a(4, "HS");
        f40563a.m38595b(4, "HESIOD");
        f40563a.m38594a(254, "NONE");
        f40563a.m38594a(255, "ANY");
    }

    /* JADX INFO: renamed from: a */
    public static void m38708a(int i10) {
        if (i10 < 0 || i10 > 65535) {
            throw new InvalidDClassException(i10);
        }
    }

    /* JADX INFO: renamed from: b */
    public static String m38709b(int i10) {
        return f40563a.m38597e(i10);
    }
}
