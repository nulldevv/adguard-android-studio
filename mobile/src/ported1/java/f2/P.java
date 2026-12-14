package f2;

/** R8$$SyntheticClass */
public final class P implements android.view.View.OnClickListener {
    public final M4.e e;
    public final androidx.fragment.app.FragmentActivity i;
    public final android.view.View j;
    public final String k;

    public P(M4.e item, androidx.fragment.app.FragmentActivity fragmentActivity, android.view.View view, String text) {
        this.e = item;
        this.i = fragmentActivity;
        this.j = view;
        this.k = text;
    }

    public final void onClick(android.view.View view) {
        M4.e item = this.e;
        androidx.fragment.app.FragmentActivity fragmentActivity = this.i;
        android.view.View view2 = this.j;
        String text = this.k;
        f2.L$c$a$d.a(item, fragmentActivity, view2, text, view);
    }
}
