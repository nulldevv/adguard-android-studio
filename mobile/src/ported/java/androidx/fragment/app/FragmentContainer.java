package androidx.fragment.app;

/** FragmentContainer.java */
public abstract class FragmentContainer {
    public FragmentContainer() {}

    public androidx.fragment.app.Fragment instantiate(android.content.Context context, String text, android.os.Bundle bundle) {
        return androidx.fragment.app.Fragment.instantiate(context, text, bundle);
    }

    public abstract android.view.View onFindViewById(int value);

    public abstract boolean onHasView();
}
