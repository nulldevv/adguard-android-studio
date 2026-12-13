package p098J7;

import androidx.core.os.EnvironmentCompat;
import java.util.Map;
import p334f7.MapsJVM;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: J7.n0, reason: use source file name */
/* JADX INFO: compiled from: Visibilities.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class Visibilities {

    /* JADX INFO: renamed from: a */
    public static final Visibilities f5870a = new Visibilities();

    /* JADX INFO: renamed from: b */
    public static final Map<Visibility2, Integer> f5871b;

    /* JADX INFO: renamed from: c */
    public static final h f5872c;

    /* JADX INFO: renamed from: J7.n0$a */
    /* JADX INFO: compiled from: Visibilities.kt */
    public static final class a extends Visibility2 {

        /* JADX INFO: renamed from: c */
        public static final a f5873c = new a();

        public a() {
            super("inherited", false);
        }
    }

    /* JADX INFO: renamed from: J7.n0$b */
    /* JADX INFO: compiled from: Visibilities.kt */
    public static final class b extends Visibility2 {

        /* JADX INFO: renamed from: c */
        public static final b f5874c = new b();

        public b() {
            super("internal", false);
        }
    }

    /* JADX INFO: renamed from: J7.n0$c */
    /* JADX INFO: compiled from: Visibilities.kt */
    public static final class c extends Visibility2 {

        /* JADX INFO: renamed from: c */
        public static final c f5875c = new c();

        public c() {
            super("invisible_fake", false);
        }
    }

    /* JADX INFO: renamed from: J7.n0$d */
    /* JADX INFO: compiled from: Visibilities.kt */
    public static final class d extends Visibility2 {

        /* JADX INFO: renamed from: c */
        public static final d f5876c = new d();

        public d() {
            super("local", false);
        }
    }

    /* JADX INFO: renamed from: J7.n0$e */
    /* JADX INFO: compiled from: Visibilities.kt */
    public static final class e extends Visibility2 {

        /* JADX INFO: renamed from: c */
        public static final e f5877c = new e();

        public e() {
            super("private", false);
        }
    }

    /* JADX INFO: renamed from: J7.n0$f */
    /* JADX INFO: compiled from: Visibilities.kt */
    public static final class f extends Visibility2 {

        /* JADX INFO: renamed from: c */
        public static final f f5878c = new f();

        public f() {
            super("private_to_this", false);
        }

        @Override // p098J7.Visibility2
        /* JADX INFO: renamed from: b */
        public String mo6942b() {
            return "private/*private to this*/";
        }
    }

    /* JADX INFO: renamed from: J7.n0$g */
    /* JADX INFO: compiled from: Visibilities.kt */
    public static final class g extends Visibility2 {

        /* JADX INFO: renamed from: c */
        public static final g f5879c = new g();

        public g() {
            super("protected", true);
        }
    }

    /* JADX INFO: renamed from: J7.n0$h */
    /* JADX INFO: compiled from: Visibilities.kt */
    public static final class h extends Visibility2 {

        /* JADX INFO: renamed from: c */
        public static final h f5880c = new h();

        public h() {
            super("public", true);
        }
    }

    /* JADX INFO: renamed from: J7.n0$i */
    /* JADX INFO: compiled from: Visibilities.kt */
    public static final class i extends Visibility2 {

        /* JADX INFO: renamed from: c */
        public static final i f5881c = new i();

        public i() {
            super(EnvironmentCompat.MEDIA_UNKNOWN, false);
        }
    }

    static {
        Map mapM28273c = MapsJVM.m28273c();
        mapM28273c.put(f.f5878c, 0);
        mapM28273c.put(e.f5877c, 0);
        mapM28273c.put(b.f5874c, 1);
        mapM28273c.put(g.f5879c, 1);
        h hVar = h.f5880c;
        mapM28273c.put(hVar, 2);
        f5871b = MapsJVM.m28272b(mapM28273c);
        f5872c = hVar;
    }

    /* JADX INFO: renamed from: a */
    public final Integer m6940a(Visibility2 first, Visibility2 second) {
        Intrinsics3.m34267g(first, "first");
        Intrinsics3.m34267g(second, "second");
        if (first == second) {
            return 0;
        }
        Map<Visibility2, Integer> map = f5871b;
        Integer num = map.get(first);
        Integer num2 = map.get(second);
        if (num == null || num2 == null || Intrinsics3.m34262b(num, num2)) {
            return null;
        }
        return Integer.valueOf(num.intValue() - num2.intValue());
    }

    /* JADX INFO: renamed from: b */
    public final boolean m6941b(Visibility2 visibility) {
        Intrinsics3.m34267g(visibility, "visibility");
        return visibility == e.f5877c || visibility == f.f5878c;
    }
}
