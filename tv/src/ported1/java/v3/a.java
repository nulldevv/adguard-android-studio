package v3;

/** RoutingActivity.kt */
public abstract class a extends Q3.d {
    public final kotlin.jvm.functions.Function1 q;
    public final m6.g r;
    public final p2.b s;
    public final m6.g t;
    public final boolean u;

    public a(String threadName, kotlin.jvm.functions.Function1 layoutIdLambda) {
        super();
        kotlin.jvm.internal.p.f((Object) threadName, "threadName");
        kotlin.jvm.internal.p.f((Object) layoutIdLambda, "layoutIdLambda");
        this.q = layoutIdLambda;
        v3.a$b item = new v3.a$b(threadName);
        m6.g item2 = m6.h.a((B6.a) item);
        this.r = item2;
        Boolean item3 = Boolean.FALSE;
        p2.b item4 = new p2.b((Object) item3);
        this.s = item4;
        v3.a$c item5 = new v3.a$c(this);
        m6.g item6 = m6.h.a((B6.a) item5);
        this.t = item6;
        this.u = true;
    }

    public static final p2.b A(v3.a item) {
        return item.s;
    }

    public boolean B() {
        return this.u;
    }

    public final p2.K C() {
        m6.g item = this.r;
        Object object = item.getValue();
        return (p2.K) object;
    }

    public abstract void D();

    public abstract void E();

    public abstract void F();

    public void k(android.os.Bundle bundle) {
        super.k(bundle);
        n2.a item = n2.a.a;
        boolean flag = item.h();
        if (!flag) {
            kotlin.jvm.functions.Function1 function1 = this.q;
            Object object = function1.invoke((Object) this);
            Number number = (Number) object;
            int value = number.intValue();
            this.setContentView(value);
            p2.K item2 = this.C();
            v3.a$a item3 = new v3.a$a(this);
            ((p2.O) item2).a((B6.a) item3);
            return;
        }
        boolean flag2 = this.B();
        if (!flag2) {
            kotlin.jvm.functions.Function1 function12 = this.q;
            Object object2 = function12.invoke((Object) this);
            Number number2 = (Number) object2;
            int value2 = number2.intValue();
            this.setContentView(value2);
            p2.K item4 = this.C();
            v3.a$a item5 = new v3.a$a(this);
            ((p2.O) item4).a((B6.a) item5);
            return;
        }
        c4.i item6 = this.x();
        item6.c();
        p2.K item7 = this.C();
        v3.a$a item8 = new v3.a$a(this);
        ((p2.O) item7).a((B6.a) item8);
    }

    public void onCreate(android.os.Bundle bundle) {
        n2.a item = n2.a.a;
        boolean flag = item.h();
        if (!flag) {
            this.E();
            super.onCreate(bundle);
            return;
        }
        boolean flag2 = this.B();
        if (!flag2) {
            this.E();
            super.onCreate(bundle);
            return;
        }
        androidx.core.splashscreen.SplashScreen$Companion companion = androidx.core.splashscreen.SplashScreen.Companion;
        companion.installSplashScreen((android.app.Activity) this);
        this.E();
        super.onCreate(bundle);
    }

    public final c4.i x() {
        m6.g item = this.t;
        Object object = item.getValue();
        return (c4.i) object;
    }
}
