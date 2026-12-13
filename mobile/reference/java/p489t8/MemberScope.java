package p489t8;

/* JADX INFO: renamed from: t8.c, reason: use source file name */
/* JADX INFO: compiled from: MemberScope.kt */
/* JADX INFO: loaded from: classes3.dex */
public abstract class MemberScope {

    /* JADX INFO: renamed from: t8.c$a */
    /* JADX INFO: compiled from: MemberScope.kt */
    public static final class a extends MemberScope {

        /* JADX INFO: renamed from: a */
        public static final a f40009a = new a();

        /* JADX INFO: renamed from: b */
        public static final int f40010b;

        static {
            MemberScope2.a aVar = MemberScope2.f40012c;
            f40010b = (~(aVar.m38208i() | aVar.m38203d())) & aVar.m38201b();
        }

        @Override // p489t8.MemberScope
        /* JADX INFO: renamed from: a */
        public int mo38185a() {
            return f40010b;
        }
    }

    /* JADX INFO: renamed from: t8.c$b */
    /* JADX INFO: compiled from: MemberScope.kt */
    public static final class b extends MemberScope {

        /* JADX INFO: renamed from: a */
        public static final b f40011a = new b();

        @Override // p489t8.MemberScope
        /* JADX INFO: renamed from: a */
        public int mo38185a() {
            return 0;
        }
    }

    /* JADX INFO: renamed from: a */
    public abstract int mo38185a();

    public String toString() {
        return getClass().getSimpleName();
    }
}
