package N4;

/** UniversalViewHolder.kt */
public final class e0$b {
    public e0$b() {}

    public e0$b(kotlin.jvm.internal.h item) {
        this();
    }

    public static final android.view.View a(N4.e0$b item, android.view.ViewGroup viewGroup, int value) {
        return item.b(viewGroup, value);
    }

    public final android.view.View b(android.view.ViewGroup viewGroup, int value) {
        android.content.Context context = ((android.view.View) viewGroup).getContext();
        android.view.LayoutInflater layoutInflater = android.view.LayoutInflater.from(context);
        android.view.View view = layoutInflater.inflate(value, viewGroup, false);
        kotlin.jvm.internal.p.f((Object) view, "inflate(...)");
        return view;
    }
}
