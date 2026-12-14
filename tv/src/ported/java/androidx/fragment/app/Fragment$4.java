package androidx.fragment.app;

/** Fragment.java */
class Fragment$4 implements Runnable {
    final androidx.fragment.app.Fragment this$0;
    final androidx.fragment.app.SpecialEffectsController val$controller;

    public Fragment$4(androidx.fragment.app.Fragment fragment, androidx.fragment.app.SpecialEffectsController specialEffectsController) {
        this.this$0 = fragment;
        this.val$controller = specialEffectsController;
    }

    public void run() {
        androidx.fragment.app.SpecialEffectsController specialEffectsController = this.val$controller;
        specialEffectsController.executePendingOperations();
    }
}
