package x4;

/** LabelHandler.kt */
public class d {
    public final android.content.Context a;
    public final x4.a b;
    public final x4.c c;
    public final x4.b d;

    public d(android.content.Context context) {
        kotlin.jvm.internal.p.g((Object) context, "context");
        this.a = context;
        x4.a item = new x4.a(context);
        this.b = item;
        x4.c item2 = new x4.c(context);
        this.c = item2;
        x4.b item3 = new x4.b(context);
        this.d = item3;
    }

    public final x4.a a() {
        return this.b;
    }

    public final x4.b b() {
        return this.d;
    }

    public final x4.c c() {
        return this.c;
    }

    public final void d(kotlin.jvm.functions.Function1 block) {
        kotlin.jvm.internal.p.g((Object) block, "block");
        x4.c item = this.c;
        block.invoke((Object) item);
    }
}
