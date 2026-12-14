package androidx.fragment.app;

/** FragmentManager.java */
class FragmentManager$8 implements androidx.activity.result.ActivityResultCallback {
    final androidx.fragment.app.FragmentManager this$0;

    public FragmentManager$8(androidx.fragment.app.FragmentManager fragmentManager) {
        this.this$0 = fragmentManager;
    }

    public void onActivityResult(androidx.activity.result.ActivityResult activityResult) {
        androidx.fragment.app.FragmentManager fragmentManager = this.this$0;
        java.util.ArrayDeque arrayDeque = fragmentManager.mLaunchedFragments;
        Object object = arrayDeque.pollLast();
        androidx.fragment.app.FragmentManager$LaunchedFragmentInfo launchedFragmentInfo = (androidx.fragment.app.FragmentManager$LaunchedFragmentInfo) object;
        if (launchedFragmentInfo != null) {
            String text = launchedFragmentInfo.mWho;
            int value = launchedFragmentInfo.mRequestCode;
            androidx.fragment.app.FragmentManager fragmentManager2 = this.this$0;
            androidx.fragment.app.FragmentStore fragmentStore = androidx.fragment.app.FragmentManager.access$200(fragmentManager2);
            androidx.fragment.app.Fragment fragment = fragmentStore.findFragmentByWho(text);
            if (fragment != null) {
                int value2 = activityResult.getResultCode();
                android.content.Intent intent = activityResult.getData();
                fragment.onActivityResult(value, value2, intent);
                return;
            }
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Activity result delivered for unknown Fragment ");
            stringBuilder.append(text);
            String text2 = stringBuilder.toString();
            io.sentry.android.core.w0.f("FragmentManager", text2);
            return;
        }
        StringBuilder stringBuilder2 = new StringBuilder();
        stringBuilder2.append("No Activities were started for result for ");
        stringBuilder2.append((Object) this);
        String text3 = stringBuilder2.toString();
        io.sentry.android.core.w0.f("FragmentManager", text3);
    }

    public void onActivityResult(Object object) {
        androidx.activity.result.ActivityResult activityResult = (androidx.activity.result.ActivityResult) object;
        this.onActivityResult(activityResult);
    }
}
