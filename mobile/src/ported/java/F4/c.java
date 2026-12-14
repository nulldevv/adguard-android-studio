package F4;

/** DefaultActPackager.kt */
public class c extends F4.a {
    public final android.content.Context c;
    public final y4.a d;
    public i5.d e;
    public C4.f f;
    public E4.b g;
    public E4.d h;
    public E4.d i;

    public c(int value, String name, android.content.Context context) {
        super(value, name);
        kotlin.jvm.internal.p.g((Object) name, "name");
        kotlin.jvm.internal.p.g((Object) context, "context");
        this.c = context;
        y4.a item = y4.a.Default;
        this.d = item;
        i5.d item2 = new i5.d(context);
        this.e = item2;
        C4.f item3 = new C4.f(context);
        this.f = item3;
        E4.b item4 = new E4.b(context);
        this.g = item4;
    }

    public y4.a c() {
        return this.d;
    }

    public final void d(kotlin.jvm.functions.Function1 block) {
        kotlin.jvm.internal.p.g((Object) block, "block");
        android.content.Context context = this.c;
        E4.b item = new E4.b(context);
        block.invoke((Object) item);
        this.g = item;
    }

    public final void e(int value, kotlin.jvm.functions.Function1 function1) {
        E4.e item = new E4.e(value);
        if (function1 == null) {
            E4.d item2 = item.b();
            this.i = item2;
            return;
        }
        function1.invoke((Object) item);
        E4.d item3 = item.b();
        this.i = item3;
    }

    public final E4.b f() {
        return this.g;
    }

    public final E4.d g() {
        return this.i;
    }

    public final C4.f h() {
        return this.f;
    }

    public final E4.d i() {
        return this.h;
    }

    public final i5.d j() {
        return this.e;
    }

    public final void k(int value) {
        E4.e item = new E4.e(value);
        E4.d item2 = item.b();
        this.h = item2;
    }

    public final void l(int value, kotlin.jvm.functions.Function1 function1) {
        E4.e item = new E4.e(value);
        if (function1 == null) {
            E4.d item2 = item.b();
            this.h = item2;
            return;
        }
        function1.invoke((Object) item);
        E4.d item3 = item.b();
        this.h = item3;
    }
}
