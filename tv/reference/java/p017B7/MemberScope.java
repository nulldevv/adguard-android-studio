package p017B7;

/* JADX INFO: renamed from: B7.c, reason: use source file name */
/* JADX INFO: compiled from: MemberScope.kt */
/* JADX INFO: loaded from: classes3.dex */
public abstract class MemberScope {

    /* JADX INFO: renamed from: B7.c$a */
    /* JADX INFO: compiled from: MemberScope.kt */
    public static final class a extends MemberScope {

        /* JADX INFO: renamed from: a */
        public static final a f292a = new a();

        /* JADX INFO: renamed from: b */
        public static final int f293b;

        static {
            MemberScope2.a aVar = MemberScope2.f295c;
            f293b = (~(aVar.m417i() | aVar.m412d())) & aVar.m410b();
        }

        @Override // p017B7.MemberScope
        /* JADX INFO: renamed from: a */
        public int mo394a() {
            return f293b;
        }
    }

    /* JADX INFO: renamed from: B7.c$b */
    /* JADX INFO: compiled from: MemberScope.kt */
    public static final class b extends MemberScope {

        /* JADX INFO: renamed from: a */
        public static final b f294a = new b();

        @Override // p017B7.MemberScope
        /* JADX INFO: renamed from: a */
        public int mo394a() {
            return 0;
        }
    }

    /* JADX INFO: renamed from: a */
    public abstract int mo394a();

    public String toString() {
        return getClass().getSimpleName();
    }
}
