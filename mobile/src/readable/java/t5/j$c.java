package t5;

import android.view.View;
import android.view.View.AccessibilityDelegate;
import android.view.accessibility.AccessibilityNodeInfo;
import kotlin.jvm.internal.p;

/** DivSwitchWrapper.kt */
@kotlin.Metadata(
    d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016\u00a2\u0006\u0004\b\u0007\u0010\b\u00a8\u0006\t"},
    d2 = {"t5/j$c", "Landroid/view/View$AccessibilityDelegate;", "Landroid/view/View;", "host", "Landroid/view/accessibility/AccessibilityNodeInfo;", "info", "Le7/E;", "onInitializeAccessibilityNodeInfo", "(Landroid/view/View;Landroid/view/accessibility/AccessibilityNodeInfo;)V", "common_release"},
    k = 1,
    mv = {1, 9, 0}
)
public final class j$c extends AccessibilityDelegate {
    public final j a;

    public j$c(j value) {
        this.a = value;
    }

    public void onInitializeAccessibilityNodeInfo(View host, AccessibilityNodeInfo info) {
        p.g(host, "host");
        p.g(info, "info");
        super.onInitializeAccessibilityNodeInfo(host, info);
        j value = this.a;
        info.setClassName("android.widget.Switch");
        info.setCheckable(true);
        info.setChecked(value.isChecked());
        info.setText(value.d());
    }
}
