package C4;

/** AbstractDialogPackager.kt */
public abstract class a {
    public static final C4.a$b s;
    public static final C3.n t;
    public static final e7.g u;
    public final android.app.Activity a;
    public final m3.e b;
    public final y4.e c;
    public final String d;
    public final kotlin.reflect.KClass e;
    public final I4.d f;
    public final y4.g g;
    public final y4.f h;
    public final Integer i;
    public i5.d j;
    public C4.f k;
    public boolean l;
    public y4.d$c m;
    public y4.d$f n;
    public y4.d$a o;
    public y4.d$e p;
    public boolean q;
    public boolean r;

    static {
        C4.a$b item = new C4.a$b((kotlin.jvm.internal.h) null);
        s = item;
        C3.q item2 = C3.q.a;
        Class type = C4.a.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.H.b(type);
        C3.n item3 = item2.b(kClass);
        t = item3;
        C4.a$a item4 = C4.a$a.e;
        e7.g item5 = e7.h.b((t7.a) item4);
        u = item5;
    }

    public a(android.app.Activity activity, m3.e bus, y4.e dialogLaunchGuard, String name, kotlin.reflect.KClass eventClass, I4.d configEvent, y4.g dialogType, y4.f themeStrategy, Integer integer) {
        kotlin.jvm.internal.p.g((Object) activity, "activity");
        kotlin.jvm.internal.p.g((Object) bus, "bus");
        kotlin.jvm.internal.p.g((Object) dialogLaunchGuard, "dialogLaunchGuard");
        kotlin.jvm.internal.p.g((Object) name, "name");
        kotlin.jvm.internal.p.g((Object) eventClass, "eventClass");
        kotlin.jvm.internal.p.g((Object) configEvent, "configEvent");
        kotlin.jvm.internal.p.g((Object) dialogType, "dialogType");
        kotlin.jvm.internal.p.g((Object) themeStrategy, "themeStrategy");
        this.a = activity;
        this.b = bus;
        this.c = dialogLaunchGuard;
        this.d = name;
        this.e = eventClass;
        this.f = configEvent;
        this.g = dialogType;
        this.h = themeStrategy;
        this.i = integer;
        i5.d item = new i5.d((android.content.Context) activity);
        this.j = item;
        C4.f item2 = new C4.f((android.content.Context) activity);
        this.k = item2;
        this.l = true;
        int value = i3.b.P;
        android.content.Context context = y3.l.c((android.content.Context) activity, value);
        int value2 = i3.b.Q;
        android.content.Context context2 = com.adguard.mobile.multikit.common.ui.extension.e.e(context, (android.content.Context) activity, value2);
        int value3 = i3.b.w0;
        boolean flag = y3.b.b(context2, value3, false, 2, (Object) null);
        this.q = flag;
    }

    public static final I4.d a(C4.a item) {
        return item.f;
    }

    public static final y4.g b(C4.a item) {
        return item.g;
    }

    public static final kotlin.reflect.KClass c(C4.a item) {
        return item.e;
    }

    public static final C3.n d() {
        return C4.a.t;
    }

    public static final String e(C4.a item) {
        return item.d;
    }

    public static final e7.g f() {
        return C4.a.u;
    }

    public static final Integer g(C4.a item) {
        return item.i;
    }

    public static final y4.f h(C4.a item) {
        return item.h;
    }

    public abstract C4.j i();

    public final android.app.Activity j() {
        return this.a;
    }

    public final m3.e k() {
        return this.b;
    }

    public final boolean l() {
        return this.l;
    }

    public final y4.e m() {
        return this.c;
    }

    public final boolean n() {
        return this.r;
    }

    public final C4.f o() {
        return this.k;
    }

    public final y4.d$a p() {
        return this.o;
    }

    public final y4.d$c q() {
        return this.m;
    }

    public final y4.d$d r() {
        return null;
    }

    public final y4.d$e s() {
        return this.p;
    }

    public final y4.d$f t() {
        return this.n;
    }

    public final boolean u() {
        return this.q;
    }

    public final i5.d v() {
        return this.j;
    }

    public final void w(y4.d$c listener) {
        kotlin.jvm.internal.p.g((Object) listener, "listener");
        this.m = listener;
    }

    public final void x(y4.d$f listener) {
        kotlin.jvm.internal.p.g((Object) listener, "listener");
        this.n = listener;
    }

    public final y4.d y() {
        y4.c item = new y4.c();
        C4.a$b item2 = C4.a.s;
        m3.L item3 = C4.a$b.a(item2);
        C4.a$c item4 = new C4.a$c(this, item);
        ((m3.P) item3).d((t7.a) item4);
        return item;
    }
}
