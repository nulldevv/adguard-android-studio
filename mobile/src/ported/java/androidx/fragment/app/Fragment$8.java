package androidx.fragment.app;

/** Fragment.java */
class Fragment$8 implements androidx.arch.core.util.Function {
    final androidx.fragment.app.Fragment this$0;
    final androidx.activity.result.ActivityResultRegistry val$registry;

    public Fragment$8(androidx.fragment.app.Fragment fragment, androidx.activity.result.ActivityResultRegistry activityResultRegistry) {
        this.this$0 = fragment;
        this.val$registry = activityResultRegistry;
    }

    public androidx.activity.result.ActivityResultRegistry apply(Void item) {
        return this.val$registry;
    }

    public Object apply(Object object) {
        Void item = (Void) object;
        androidx.activity.result.ActivityResultRegistry activityResultRegistry = this.apply(item);
        return activityResultRegistry;
    }
}
