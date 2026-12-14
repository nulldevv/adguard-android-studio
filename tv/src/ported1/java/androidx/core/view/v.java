package androidx.core.view;

/** R8$$SyntheticClass */
public final class v implements androidx.lifecycle.LifecycleEventObserver {
    public final androidx.core.view.MenuHostHelper e;
    public final androidx.core.view.MenuProvider i;

    public v(androidx.core.view.MenuHostHelper menuHostHelper, androidx.core.view.MenuProvider menuProvider) {
        this.e = menuHostHelper;
        this.i = menuProvider;
    }

    public final void onStateChanged(androidx.lifecycle.LifecycleOwner lifecycleOwner, androidx.lifecycle.Lifecycle$Event event) {
        androidx.core.view.MenuHostHelper menuHostHelper = this.e;
        androidx.core.view.MenuProvider menuProvider = this.i;
        androidx.core.view.MenuHostHelper.b(menuHostHelper, menuProvider, lifecycleOwner, event);
    }
}
