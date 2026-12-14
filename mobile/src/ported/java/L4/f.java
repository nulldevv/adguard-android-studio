package L4;

/** PopupPackager.kt */
public final class f {
    private f() {}

    public static final L4.b a(android.view.View view, int value, kotlin.jvm.functions.Function1 block) {
        kotlin.jvm.internal.p.g((Object) view, "view");
        kotlin.jvm.internal.p.g((Object) block, "block");
        L4.e item = new L4.e(view, value);
        block.invoke((Object) item);
        return item.d();
    }
}
