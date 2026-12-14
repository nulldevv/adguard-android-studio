package androidx.core.view;

/** R8$$SyntheticClass */
public final class u implements androidx.lifecycle.LifecycleEventObserver {
    public final androidx.core.view.MenuHostHelper e;
    public final androidx.lifecycle.Lifecycle$State i;
    public final androidx.core.view.MenuProvider j;

    public u(androidx.core.view.MenuHostHelper menuHostHelper, androidx.lifecycle.Lifecycle$State state, androidx.core.view.MenuProvider menuProvider) {
        this.e = menuHostHelper;
        this.i = state;
        this.j = menuProvider;
    }

    public final void onStateChanged(androidx.lifecycle.LifecycleOwner lifecycleOwner, androidx.lifecycle.Lifecycle$Event event) {
        androidx.core.view.MenuHostHelper menuHostHelper = this.e;
        androidx.lifecycle.Lifecycle$State state = this.i;
        androidx.core.view.MenuProvider menuProvider = this.j;
        androidx.core.view.MenuHostHelper.a(menuHostHelper, state, menuProvider, lifecycleOwner, event);
    }
}
