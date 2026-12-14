package g3;

/** R8$$SyntheticClass */
public final class b implements android.view.View.OnClickListener {
    public final String e;
    public final g3.d i;

    public b(String text, g3.d item) {
        this.e = text;
        this.i = item;
    }

    public final void onClick(android.view.View view) {
        String text = this.e;
        g3.d item = this.i;
        g3.d.r(text, item, view);
    }
}
