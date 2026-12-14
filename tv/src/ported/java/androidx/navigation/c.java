package androidx.navigation;

/** R8$$SyntheticClass */
public final class c implements android.view.View.OnClickListener {
    public final int e;
    public final android.os.Bundle i;

    public c(int value, android.os.Bundle bundle) {
        this.e = value;
        this.i = bundle;
    }

    public final void onClick(android.view.View view) {
        int value = this.e;
        android.os.Bundle bundle = this.i;
        androidx.navigation.Navigation.b(value, bundle, view);
    }
}
