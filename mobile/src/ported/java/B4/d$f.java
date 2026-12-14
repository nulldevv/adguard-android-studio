package B4;

/** DefaultActInflater.kt */
public final class d$f extends kotlin.jvm.internal.r implements t7.a {
    public final B4.d e;
    public final android.view.ViewGroup i;
    public final A4.c j;

    public d$f(B4.d item, android.view.ViewGroup viewGroup, A4.c item2) {
        super(0);
        this.e = item;
        this.i = viewGroup;
        this.j = item2;
    }

    public final android.view.View a() {
        B4.d item = this.e;
        A4.w item2 = B4.d.g(item);
        android.view.ViewGroup viewGroup = this.i;
        android.content.Context context = ((android.view.View) viewGroup).getContext();
        kotlin.jvm.internal.p.f((Object) context, "getContext(...)");
        android.view.LayoutInflater layoutInflater = item2.a(context);
        A4.c item3 = this.j;
        E4.d item4 = item3.d();
        int value = item4.b();
        android.view.ViewGroup viewGroup2 = this.i;
        android.view.View view = layoutInflater.inflate(value, viewGroup2, false);
        kotlin.jvm.internal.p.f((Object) view, "inflate(...)");
        return view;
    }

    public Object invoke() {
        android.view.View view = this.a();
        return view;
    }
}
