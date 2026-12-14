package W1;

/** R8$$SyntheticClass */
public final class b implements android.view.View.OnLongClickListener {
    public final com.adguard.android.ui.fragment.preferences.AboutAppFragment e;
    public final String i;
    public final String j;

    public b(com.adguard.android.ui.fragment.preferences.AboutAppFragment aboutAppFragment, String text, String text2) {
        this.e = aboutAppFragment;
        this.i = text;
        this.j = text2;
    }

    public final boolean onLongClick(android.view.View view) {
        com.adguard.android.ui.fragment.preferences.AboutAppFragment aboutAppFragment = this.e;
        String text = this.i;
        String text2 = this.j;
        return com.adguard.android.ui.fragment.preferences.AboutAppFragment$a$a.b(aboutAppFragment, text, text2, view);
    }
}
