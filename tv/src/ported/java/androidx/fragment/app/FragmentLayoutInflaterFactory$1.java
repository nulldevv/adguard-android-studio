package androidx.fragment.app;

/** FragmentLayoutInflaterFactory.java */
class FragmentLayoutInflaterFactory$1 implements android.view.View.OnAttachStateChangeListener {
    final androidx.fragment.app.FragmentLayoutInflaterFactory this$0;
    final androidx.fragment.app.FragmentStateManager val$fragmentStateManager;

    public FragmentLayoutInflaterFactory$1(androidx.fragment.app.FragmentLayoutInflaterFactory fragmentLayoutInflaterFactory, androidx.fragment.app.FragmentStateManager fragmentStateManager) {
        this.this$0 = fragmentLayoutInflaterFactory;
        this.val$fragmentStateManager = fragmentStateManager;
    }

    public void onViewAttachedToWindow(android.view.View view) {
        androidx.fragment.app.FragmentStateManager fragmentStateManager = this.val$fragmentStateManager;
        androidx.fragment.app.Fragment fragment = fragmentStateManager.getFragment();
        androidx.fragment.app.FragmentStateManager fragmentStateManager2 = this.val$fragmentStateManager;
        fragmentStateManager2.moveToExpectedState();
        android.view.View view2 = fragment.mView;
        android.view.ViewParent viewParent = view2.getParent();
        android.view.ViewGroup viewGroup = (android.view.ViewGroup) viewParent;
        androidx.fragment.app.FragmentLayoutInflaterFactory fragmentLayoutInflaterFactory = this.this$0;
        androidx.fragment.app.FragmentManager fragmentManager = fragmentLayoutInflaterFactory.mFragmentManager;
        androidx.fragment.app.SpecialEffectsController specialEffectsController = androidx.fragment.app.SpecialEffectsController.getOrCreateController(viewGroup, fragmentManager);
        specialEffectsController.forceCompleteAllOperations();
    }

    public void onViewDetachedFromWindow(android.view.View view) {

    }
}
