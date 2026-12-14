package L3;

/** UniversalViewHolder.kt */
public final class v$b {
    public v$b() {}

    public v$b(kotlin.jvm.internal.h item) {
        this();
    }

    public static final android.view.View a(L3.v$b item, android.view.ViewGroup viewGroup, int value) {
        return item.b(viewGroup, value);
    }

    public final android.view.View b(android.view.ViewGroup viewGroup, int value) {
        android.content.Context context = ((android.view.View) viewGroup).getContext();
        android.view.LayoutInflater layoutInflater = android.view.LayoutInflater.from(context);
        android.view.View view = layoutInflater.inflate(value, viewGroup, false);
        kotlin.jvm.internal.p.e((Object) view, "inflate(...)");
        return view;
    }
}
