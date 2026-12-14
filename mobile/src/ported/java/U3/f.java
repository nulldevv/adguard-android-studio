package U3;

/** TablePrinterPackager.kt */
public final class f {
    private f() {}

    public static final void a(java.util.List columns, kotlin.jvm.functions.Function1 print, kotlin.jvm.functions.Function1 block) {
        kotlin.jvm.internal.p.g((Object) columns, "columns");
        kotlin.jvm.internal.p.g((Object) print, "print");
        kotlin.jvm.internal.p.g((Object) block, "block");
        U3.e item = new U3.e(columns, print);
        block.invoke((Object) item);
        ((U3.d) item).f();
    }
}
