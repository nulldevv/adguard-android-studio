package X2;

/** TablePrinterPackager.kt */
public final class f {
    private f() {}

    public static final void a(java.util.List columns, kotlin.jvm.functions.Function1 print, kotlin.jvm.functions.Function1 block) {
        kotlin.jvm.internal.p.f((Object) columns, "columns");
        kotlin.jvm.internal.p.f((Object) print, "print");
        kotlin.jvm.internal.p.f((Object) block, "block");
        X2.e item = new X2.e(columns, print);
        block.invoke((Object) item);
        ((X2.d) item).f();
    }
}
