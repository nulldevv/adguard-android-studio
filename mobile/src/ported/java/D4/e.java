package D4;

/** Buttons.kt */
public final class e {
    public final int a;
    public int b;
    public final int c;
    public i5.d d;
    public i5.d e;
    public y4.d$b f;
    public D4.o g;
    public D4.n h;

    public e(android.content.Context context, int value, int value2, int value3) {
        kotlin.jvm.internal.p.g((Object) context, "context");
        this.a = value;
        this.b = value2;
        this.c = value3;
        i5.d item = new i5.d(context);
        this.d = item;
        i5.d item2 = new i5.d(context);
        this.e = item2;
        D4.d item3 = new D4.d();
        this.f = item3;
        D4.o item4 = D4.o.End;
        this.g = item4;
        D4.n$a item5 = D4.n$a.a;
        this.h = item5;
    }

    public static void a(y4.b item, D4.j item2) {
        D4.e.f(item, item2);
    }

    public static final void f(y4.b item, D4.j item2) {
        kotlin.jvm.internal.p.g((Object) item, "<anonymous parameter 0>");
        kotlin.jvm.internal.p.g((Object) item2, "<anonymous parameter 1>");
    }

    public final D4.c b() {
        i5.d item = this.d;
        i5.d item2 = this.e;
        y4.d$b item3 = this.f;
        int value = this.a;
        int value2 = this.b;
        D4.o item4 = this.g;
        int value3 = this.c;
        D4.n item5 = this.h;
        D4.c item6 = new D4.c(item, item2, item3, value, value2, item4, value3, item5);
        return item6;
    }

    public final i5.d c() {
        return this.e;
    }

    public final i5.d d() {
        return this.d;
    }

    public final void e(y4.d$b lambda) {
        kotlin.jvm.internal.p.g((Object) lambda, "lambda");
        this.f = lambda;
    }
}
