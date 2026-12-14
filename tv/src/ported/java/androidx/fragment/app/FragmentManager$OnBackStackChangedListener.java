package androidx.fragment.app;

/** FragmentManager.java */
public interface FragmentManager$OnBackStackChangedListener {
    default void onBackStackChangeCommitted(androidx.fragment.app.Fragment fragment, boolean flag) {

    }

    default void onBackStackChangeStarted(androidx.fragment.app.Fragment fragment, boolean flag) {

    }

    void onBackStackChanged();
}
