package A4;

/** DefaultDialogInflater.kt */
public final class t$h extends kotlin.jvm.internal.r implements t7.a {
    public final A4.t e;
    public final android.view.ViewGroup i;
    public final A4.l j;

    public t$h(A4.t item, android.view.ViewGroup viewGroup, A4.l item2) {
        super(0);
        this.e = item;
        this.i = viewGroup;
        this.j = item2;
    }

    public final android.view.View a() {
        A4.t item = this.e;
        A4.w item2 = A4.t.z(item);
        android.view.ViewGroup viewGroup = this.i;
        android.content.Context context = ((android.view.View) viewGroup).getContext();
        kotlin.jvm.internal.p.f((Object) context, "getContext(...)");
        android.view.LayoutInflater layoutInflater = item2.a(context);
        A4.l item3 = this.j;
        D4.r item4 = item3.d();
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
