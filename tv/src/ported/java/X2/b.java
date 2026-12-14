package X2;

/** ListPrinterPackager.kt */
public final class b {
    private b() {}

    public static final void a(kotlin.jvm.functions.Function1 print, kotlin.jvm.functions.Function1 block) {
        kotlin.jvm.internal.p.f((Object) print, "print");
        kotlin.jvm.internal.p.f((Object) block, "block");
        X2.a item = new X2.a(print);
        block.invoke((Object) item);
        ((X2.d) item).f();
    }
}
