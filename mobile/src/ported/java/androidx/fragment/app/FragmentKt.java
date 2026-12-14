package androidx.fragment.app;

/** Fragment.kt */
public final class FragmentKt {
    private FragmentKt() {}

    public static void a(kotlin.jvm.functions.Function2 function2, String text, android.os.Bundle bundle) {
        androidx.fragment.app.FragmentKt.setFragmentResultListener$lambda$0(function2, text, bundle);
    }

    public static final void clearFragmentResult(androidx.fragment.app.Fragment fragment, String requestKey) {
        kotlin.jvm.internal.p.g((Object) fragment, "<this>");
        kotlin.jvm.internal.p.g((Object) requestKey, "requestKey");
        androidx.fragment.app.FragmentManager fragmentManager = fragment.getParentFragmentManager();
        fragmentManager.clearFragmentResult(requestKey);
    }

    public static final void clearFragmentResultListener(androidx.fragment.app.Fragment fragment, String requestKey) {
        kotlin.jvm.internal.p.g((Object) fragment, "<this>");
        kotlin.jvm.internal.p.g((Object) requestKey, "requestKey");
        androidx.fragment.app.FragmentManager fragmentManager = fragment.getParentFragmentManager();
        fragmentManager.clearFragmentResultListener(requestKey);
    }

    public static final void setFragmentResult(androidx.fragment.app.Fragment fragment, String requestKey, android.os.Bundle result) {
        kotlin.jvm.internal.p.g((Object) fragment, "<this>");
        kotlin.jvm.internal.p.g((Object) requestKey, "requestKey");
        kotlin.jvm.internal.p.g((Object) result, "result");
        androidx.fragment.app.FragmentManager fragmentManager = fragment.getParentFragmentManager();
        fragmentManager.setFragmentResult(requestKey, result);
    }

    public static final void setFragmentResultListener(androidx.fragment.app.Fragment fragment, String requestKey, kotlin.jvm.functions.Function2 listener) {
        kotlin.jvm.internal.p.g((Object) fragment, "<this>");
        kotlin.jvm.internal.p.g((Object) requestKey, "requestKey");
        kotlin.jvm.internal.p.g((Object) listener, "listener");
        androidx.fragment.app.FragmentManager fragmentManager = fragment.getParentFragmentManager();
        androidx.fragment.app.n item = new androidx.fragment.app.n(listener);
        fragmentManager.setFragmentResultListener(requestKey, (androidx.lifecycle.LifecycleOwner) fragment, (androidx.fragment.app.FragmentResultListener) item);
    }

    private static final void setFragmentResultListener$lambda$0(kotlin.jvm.functions.Function2 function2, String p0, android.os.Bundle p1) {
        kotlin.jvm.internal.p.g((Object) function2, "$tmp0");
        kotlin.jvm.internal.p.g((Object) p0, "p0");
        kotlin.jvm.internal.p.g((Object) p1, "p1");
        function2.invoke((Object) p0, (Object) p1);
    }
}
