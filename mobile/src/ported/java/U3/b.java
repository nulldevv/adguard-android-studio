package U3;

/** ListPrinterPackager.kt */
public final class b {
    private b() {}

    public static final void a(kotlin.jvm.functions.Function1 print, kotlin.jvm.functions.Function1 block) {
        kotlin.jvm.internal.p.g((Object) print, "print");
        kotlin.jvm.internal.p.g((Object) block, "block");
        U3.a item = new U3.a(print);
        block.invoke((Object) item);
        ((U3.d) item).f();
    }
}
