package M4;

/** PopupRecyclerPackager.kt */
public final class f {
    private f() {}

    public static final M4.d a(android.view.View view, kotlin.jvm.functions.Function1 block) {
        kotlin.jvm.internal.p.g((Object) view, "view");
        kotlin.jvm.internal.p.g((Object) block, "block");
        M4.e item = new M4.e(view);
        block.invoke((Object) item);
        return item.i();
    }
}
