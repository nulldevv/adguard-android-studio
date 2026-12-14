package androidx.navigation;

/** R8$$SyntheticClass */
public final class b implements android.view.View.OnClickListener {
    public final androidx.navigation.NavDirections e;

    public b(androidx.navigation.NavDirections navDirections) {
        this.e = navDirections;
    }

    public final void onClick(android.view.View view) {
        androidx.navigation.NavDirections navDirections = this.e;
        androidx.navigation.Navigation.a(navDirections, view);
    }
}
