package f2;

/** R8$$SyntheticClass */
public final class O implements android.view.View.OnClickListener {
    public final M4.e e;
    public final f2.L i;
    public final androidx.fragment.app.FragmentActivity j;
    public final String k;

    public O(M4.e item, f2.L item2, androidx.fragment.app.FragmentActivity fragmentActivity, String text) {
        this.e = item;
        this.i = item2;
        this.j = fragmentActivity;
        this.k = text;
    }

    public final void onClick(android.view.View view) {
        M4.e item = this.e;
        f2.L item2 = this.i;
        androidx.fragment.app.FragmentActivity fragmentActivity = this.j;
        String text = this.k;
        f2.L$c$a$c.a(item, item2, fragmentActivity, text, view);
    }
}
