package p488x8;

/* JADX INFO: renamed from: x8.o, reason: use source file name */
/* JADX INFO: compiled from: DClass.java */
/* JADX INFO: loaded from: classes3.dex */
public final class DClass {

    /* JADX INFO: renamed from: a */
    public static Mnemonic f21655a;

    /* JADX INFO: renamed from: x8.o$a */
    /* JADX INFO: compiled from: DClass.java */
    public static class a extends Mnemonic {
        public a() {
            super("DClass", 2);
            m25913i("CLASS");
        }

        @Override // p488x8.Mnemonic
        /* JADX INFO: renamed from: d */
        public void mo25902d(int i9) {
            DClass.m26020a(i9);
        }
    }

    static {
        a aVar = new a();
        f21655a = aVar;
        aVar.m25906a(1, "IN");
        f21655a.m25906a(3, "CH");
        f21655a.m25907b(3, "CHAOS");
        f21655a.m25906a(4, "HS");
        f21655a.m25907b(4, "HESIOD");
        f21655a.m25906a(254, "NONE");
        f21655a.m25906a(255, "ANY");
    }

    /* JADX INFO: renamed from: a */
    public static void m26020a(int i9) {
        if (i9 < 0 || i9 > 65535) {
            throw new InvalidDClassException(i9);
        }
    }

    /* JADX INFO: renamed from: b */
    public static String m26021b(int i9) {
        return f21655a.m25909e(i9);
    }
}
