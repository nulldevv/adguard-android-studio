package androidx.fragment.app;

/** FragmentManager.java */
class FragmentManager$4 implements androidx.fragment.app.SpecialEffectsControllerFactory {
    final androidx.fragment.app.FragmentManager this$0;

    public FragmentManager$4(androidx.fragment.app.FragmentManager fragmentManager) {
        this.this$0 = fragmentManager;
    }

    public androidx.fragment.app.SpecialEffectsController createController(android.view.ViewGroup viewGroup) {
        androidx.fragment.app.DefaultSpecialEffectsController defaultSpecialEffectsController = new androidx.fragment.app.DefaultSpecialEffectsController(viewGroup);
        return defaultSpecialEffectsController;
    }
}
