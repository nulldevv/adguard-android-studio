package androidx.fragment.app;

/** Fragment.java */
class Fragment$7 implements androidx.arch.core.util.Function {
    final androidx.fragment.app.Fragment this$0;

    public Fragment$7(androidx.fragment.app.Fragment fragment) {
        this.this$0 = fragment;
    }

    public androidx.activity.result.ActivityResultRegistry apply(Void item) {
        androidx.fragment.app.Fragment fragment = this.this$0;
        androidx.fragment.app.FragmentHostCallback fragmentHostCallback = fragment.mHost;
        boolean flag = fragmentHostCallback instanceof androidx.activity.result.ActivityResultRegistryOwner;
        if (!flag) {
            androidx.fragment.app.FragmentActivity fragmentActivity = fragment.requireActivity();
            return ((androidx.activity.ComponentActivity) fragmentActivity).getActivityResultRegistry();
        }
        androidx.activity.result.ActivityResultRegistryOwner activityResultRegistryOwner = (androidx.activity.result.ActivityResultRegistryOwner) fragmentHostCallback;
        return activityResultRegistryOwner.getActivityResultRegistry();
    }

    public Object apply(Object object) {
        Void item = (Void) object;
        androidx.activity.result.ActivityResultRegistry activityResultRegistry = this.apply(item);
        return activityResultRegistry;
    }
}
