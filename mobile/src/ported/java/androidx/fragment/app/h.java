package androidx.fragment.app;

/** R8$$SyntheticClass */
public final class h implements Runnable {
    public final androidx.fragment.app.DefaultSpecialEffectsController e;
    public final android.view.View i;
    public final androidx.fragment.app.DefaultSpecialEffectsController$AnimationInfo j;

    public h(androidx.fragment.app.DefaultSpecialEffectsController defaultSpecialEffectsController, android.view.View view, androidx.fragment.app.DefaultSpecialEffectsController$AnimationInfo animationInfo) {
        this.e = defaultSpecialEffectsController;
        this.i = view;
        this.j = animationInfo;
    }

    public final void run() {
        androidx.fragment.app.DefaultSpecialEffectsController defaultSpecialEffectsController = this.e;
        android.view.View view = this.i;
        androidx.fragment.app.DefaultSpecialEffectsController$AnimationInfo animationInfo = this.j;
        androidx.fragment.app.DefaultSpecialEffectsController$startAnimations$3.a(defaultSpecialEffectsController, view, animationInfo);
    }
}
