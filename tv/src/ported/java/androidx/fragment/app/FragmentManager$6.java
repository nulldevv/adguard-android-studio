package androidx.fragment.app;

/** FragmentManager.java */
class FragmentManager$6 implements androidx.lifecycle.LifecycleEventObserver {
    final androidx.fragment.app.FragmentManager this$0;
    final androidx.lifecycle.Lifecycle val$lifecycle;
    final androidx.fragment.app.FragmentResultListener val$listener;
    final String val$requestKey;

    public FragmentManager$6(androidx.fragment.app.FragmentManager fragmentManager, String text, androidx.fragment.app.FragmentResultListener fragmentResultListener, androidx.lifecycle.Lifecycle lifecycle) {
        this.this$0 = fragmentManager;
        this.val$requestKey = text;
        this.val$listener = fragmentResultListener;
        this.val$lifecycle = lifecycle;
    }

    public void onStateChanged(androidx.lifecycle.LifecycleOwner lifecycleOwner, androidx.lifecycle.Lifecycle$Event event) {
        androidx.lifecycle.Lifecycle$Event event2 = androidx.lifecycle.Lifecycle$Event.ON_START;
        if (event != event2) {
            androidx.lifecycle.Lifecycle$Event event3 = androidx.lifecycle.Lifecycle$Event.ON_DESTROY;
            if (event != event3) {
                return;
            }
            androidx.lifecycle.Lifecycle lifecycle = this.val$lifecycle;
            lifecycle.removeObserver((androidx.lifecycle.LifecycleObserver) this);
            androidx.fragment.app.FragmentManager fragmentManager = this.this$0;
            java.util.Map map = androidx.fragment.app.FragmentManager.access$100(fragmentManager);
            String text = this.val$requestKey;
            map.remove((Object) text);
            return;
        }
        androidx.fragment.app.FragmentManager fragmentManager2 = this.this$0;
        java.util.Map map2 = androidx.fragment.app.FragmentManager.access$000(fragmentManager2);
        String text2 = this.val$requestKey;
        Object object = map2.get((Object) text2);
        android.os.Bundle bundle = (android.os.Bundle) object;
        if (bundle == null) {
            androidx.lifecycle.Lifecycle$Event event4 = androidx.lifecycle.Lifecycle$Event.ON_DESTROY;
            if (event != event4) {
                return;
            }
            androidx.lifecycle.Lifecycle lifecycle2 = this.val$lifecycle;
            lifecycle2.removeObserver((androidx.lifecycle.LifecycleObserver) this);
            androidx.fragment.app.FragmentManager fragmentManager3 = this.this$0;
            java.util.Map map3 = androidx.fragment.app.FragmentManager.access$100(fragmentManager3);
            String text3 = this.val$requestKey;
            map3.remove((Object) text3);
            return;
        }
        androidx.fragment.app.FragmentResultListener fragmentResultListener = this.val$listener;
        String text4 = this.val$requestKey;
        fragmentResultListener.onFragmentResult(text4, bundle);
        androidx.fragment.app.FragmentManager fragmentManager4 = this.this$0;
        String text5 = this.val$requestKey;
        fragmentManager4.clearFragmentResult(text5);
        androidx.lifecycle.Lifecycle$Event event5 = androidx.lifecycle.Lifecycle$Event.ON_DESTROY;
        if (event != event5) {
            return;
        }
        androidx.lifecycle.Lifecycle lifecycle3 = this.val$lifecycle;
        lifecycle3.removeObserver((androidx.lifecycle.LifecycleObserver) this);
        androidx.fragment.app.FragmentManager fragmentManager5 = this.this$0;
        java.util.Map map4 = androidx.fragment.app.FragmentManager.access$100(fragmentManager5);
        String text6 = this.val$requestKey;
        map4.remove((Object) text6);
    }
}
