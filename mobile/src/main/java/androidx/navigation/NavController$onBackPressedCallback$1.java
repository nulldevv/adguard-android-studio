package androidx.navigation;

import androidx.activity.OnBackPressedCallback;

/** NavController.kt */
@kotlin.Metadata(
    d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016\u00a2\u0006\u0004\b\u0003\u0010\u0004\u00a8\u0006\u0005"},
    d2 = {"androidx/navigation/NavController$onBackPressedCallback$1", "Landroidx/activity/OnBackPressedCallback;", "Le7/E;", "handleOnBackPressed", "()V", "navigation-runtime_release"},
    k = 1,
    mv = {1, 8, 0}
)
public final class NavController$onBackPressedCallback$1 extends OnBackPressedCallback {
    final NavController this$0;

    public NavController$onBackPressedCallback$1(NavController this$0) {
        super(false);
        this.this$0 = this$0;
    }

    public void handleOnBackPressed() {
        this.this$0.popBackStack();
    }
}
