package w4;

/** ChartHandler.kt */
public class a {
    public final java.util.Collection a;
    public final android.content.Context b;
    public i5.b c;
    public Integer d;
    public Boolean e;
    public i5.b f;

    public a(java.util.Collection points, android.content.Context context) {
        kotlin.jvm.internal.p.g((Object) points, "points");
        kotlin.jvm.internal.p.g((Object) context, "context");
        this.a = points;
        this.b = context;
        i5.b item = new i5.b(context);
        this.c = item;
        i5.b item2 = new i5.b(context);
        this.f = item2;
    }

    public final Integer a() {
        return this.d;
    }

    public final android.content.Context b() {
        return this.b;
    }

    public final java.util.Collection c() {
        return this.a;
    }

    public final Boolean d() {
        return this.e;
    }

    public final i5.b e() {
        return this.f;
    }

    public final i5.b f() {
        return this.c;
    }

    public final void g(Integer integer) {
        this.d = integer;
    }
}
