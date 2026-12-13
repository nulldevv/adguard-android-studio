package p160R6;

import androidx.core.os.EnvironmentCompat;
import java.util.Map;
import p386n6.MapsJVM;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: R6.n0, reason: use source file name */
/* JADX INFO: compiled from: Visibilities.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class Visibilities {

    /* JADX INFO: renamed from: a */
    public static final Visibilities f5107a = new Visibilities();

    /* JADX INFO: renamed from: b */
    public static final Map<Visibility2, Integer> f5108b;

    /* JADX INFO: renamed from: c */
    public static final h f5109c;

    /* JADX INFO: renamed from: R6.n0$a */
    /* JADX INFO: compiled from: Visibilities.kt */
    public static final class a extends Visibility2 {

        /* JADX INFO: renamed from: c */
        public static final a f5110c = new a();

        public a() {
            super("inherited", false);
        }
    }

    /* JADX INFO: renamed from: R6.n0$b */
    /* JADX INFO: compiled from: Visibilities.kt */
    public static final class b extends Visibility2 {

        /* JADX INFO: renamed from: c */
        public static final b f5111c = new b();

        public b() {
            super("internal", false);
        }
    }

    /* JADX INFO: renamed from: R6.n0$c */
    /* JADX INFO: compiled from: Visibilities.kt */
    public static final class c extends Visibility2 {

        /* JADX INFO: renamed from: c */
        public static final c f5112c = new c();

        public c() {
            super("invisible_fake", false);
        }
    }

    /* JADX INFO: renamed from: R6.n0$d */
    /* JADX INFO: compiled from: Visibilities.kt */
    public static final class d extends Visibility2 {

        /* JADX INFO: renamed from: c */
        public static final d f5113c = new d();

        public d() {
            super("local", false);
        }
    }

    /* JADX INFO: renamed from: R6.n0$e */
    /* JADX INFO: compiled from: Visibilities.kt */
    public static final class e extends Visibility2 {

        /* JADX INFO: renamed from: c */
        public static final e f5114c = new e();

        public e() {
            super("private", false);
        }
    }

    /* JADX INFO: renamed from: R6.n0$f */
    /* JADX INFO: compiled from: Visibilities.kt */
    public static final class f extends Visibility2 {

        /* JADX INFO: renamed from: c */
        public static final f f5115c = new f();

        public f() {
            super("private_to_this", false);
        }

        @Override // p160R6.Visibility2
        /* JADX INFO: renamed from: b */
        public String mo5821b() {
            return "private/*private to this*/";
        }
    }

    /* JADX INFO: renamed from: R6.n0$g */
    /* JADX INFO: compiled from: Visibilities.kt */
    public static final class g extends Visibility2 {

        /* JADX INFO: renamed from: c */
        public static final g f5116c = new g();

        public g() {
            super("protected", true);
        }
    }

    /* JADX INFO: renamed from: R6.n0$h */
    /* JADX INFO: compiled from: Visibilities.kt */
    public static final class h extends Visibility2 {

        /* JADX INFO: renamed from: c */
        public static final h f5117c = new h();

        public h() {
            super("public", true);
        }
    }

    /* JADX INFO: renamed from: R6.n0$i */
    /* JADX INFO: compiled from: Visibilities.kt */
    public static final class i extends Visibility2 {

        /* JADX INFO: renamed from: c */
        public static final i f5118c = new i();

        public i() {
            super(EnvironmentCompat.MEDIA_UNKNOWN, false);
        }
    }

    static {
        Map mapM21981c = MapsJVM.m21981c();
        mapM21981c.put(f.f5115c, 0);
        mapM21981c.put(e.f5114c, 0);
        mapM21981c.put(b.f5111c, 1);
        mapM21981c.put(g.f5116c, 1);
        h hVar = h.f5117c;
        mapM21981c.put(hVar, 2);
        f5108b = MapsJVM.m21980b(mapM21981c);
        f5109c = hVar;
    }

    /* JADX INFO: renamed from: a */
    public final Integer m5819a(Visibility2 first, Visibility2 second) {
        Intrinsics.m19859f(first, "first");
        Intrinsics.m19859f(second, "second");
        if (first == second) {
            return 0;
        }
        Map<Visibility2, Integer> map = f5108b;
        Integer num = map.get(first);
        Integer num2 = map.get(second);
        if (num == null || num2 == null || Intrinsics.m19854a(num, num2)) {
            return null;
        }
        return Integer.valueOf(num.intValue() - num2.intValue());
    }

    /* JADX INFO: renamed from: b */
    public final boolean m5820b(Visibility2 visibility) {
        Intrinsics.m19859f(visibility, "visibility");
        return visibility == e.f5114c || visibility == f.f5115c;
    }
}
