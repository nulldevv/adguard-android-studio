package E4;

/** ActButtons.kt */
public final class i {
    public final int a;
    public final int b;
    public final int c;
    public i5.d d;
    public i5.d e;
    public y4.d$b f;
    public D4.o g;
    public D4.n h;

    public i(android.content.Context context, int value, int value2, int value3) {
        kotlin.jvm.internal.p.g((Object) context, "context");
        this.a = value;
        this.b = value2;
        this.c = value3;
        i5.d item = new i5.d(context);
        this.d = item;
        i5.d item2 = new i5.d(context);
        this.e = item2;
        E4.h item3 = new E4.h();
        this.f = item3;
        D4.o item4 = D4.o.End;
        this.g = item4;
        D4.n$a item5 = D4.n$a.a;
        this.h = item5;
    }

    public static void a(y4.p item, D4.j item2) {
        E4.i.e(item, item2);
    }

    public static final void e(y4.p item, D4.j item2) {
        kotlin.jvm.internal.p.g((Object) item, "<anonymous parameter 0>");
        kotlin.jvm.internal.p.g((Object) item2, "<anonymous parameter 1>");
    }

    public final E4.g b() {
        i5.d item = this.d;
        i5.d item2 = this.e;
        y4.d$b item3 = this.f;
        int value = this.a;
        int value2 = this.b;
        D4.o item4 = this.g;
        int value3 = this.c;
        D4.n item5 = this.h;
        E4.g item6 = new E4.g(item, item2, item3, value, value2, item4, value3, item5);
        return item6;
    }

    public final i5.d c() {
        return this.d;
    }

    public final void d(y4.d$b lambda) {
        kotlin.jvm.internal.p.g((Object) lambda, "lambda");
        this.f = lambda;
    }

    public final void f(D4.n item) {
        kotlin.jvm.internal.p.g((Object) item, "<set-?>");
        this.h = item;
    }
}
