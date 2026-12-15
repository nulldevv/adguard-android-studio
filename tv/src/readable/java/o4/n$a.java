package o4;

import android.os.Bundle;
import android.view.View;
import android.view.ViewParent;
import android.view.View.AccessibilityDelegate;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.accessibility.AccessibilityNodeInfo.AccessibilityAction;
import kotlin.jvm.internal.p;

/** SwitchWrapper.kt */
@kotlin.Metadata(
    d1 = {"\u00001\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016\u00a2\u0006\u0004\b\u0007\u0010\bJ)\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016\u00a2\u0006\u0004\b\u000e\u0010\u000f\u00a8\u0006\u0010"},
    d2 = {"o4/n$a", "Landroid/view/View$AccessibilityDelegate;", "Landroid/view/View;", "host", "Landroid/view/accessibility/AccessibilityNodeInfo;", "info", "Lm6/E;", "onInitializeAccessibilityNodeInfo", "(Landroid/view/View;Landroid/view/accessibility/AccessibilityNodeInfo;)V", "", "action", "Landroid/os/Bundle;", "args", "", "performAccessibilityAction", "(Landroid/view/View;ILandroid/os/Bundle;)Z", "common_release"},
    k = 1,
    mv = {1, 9, 0}
)
public final class n$a extends AccessibilityDelegate {
    public void onInitializeAccessibilityNodeInfo(View host, AccessibilityNodeInfo info) {
        p.f(host, "host");
        p.f(info, "info");
        super.onInitializeAccessibilityNodeInfo(host, info);
        info.addAction(AccessibilityAction.ACTION_CLICK);
    }

    public boolean performAccessibilityAction(View host, int action, Bundle args) {
        p.f(host, "host");
        if (action == 16) {
            ViewParent parent = host.getParent();
            if (parent instanceof View) {
                host = (View)parent;
            } else {
                host = null;
            }

            if (host != null) {
                host.performClick();
            }

            return true;
        } else {
            return super.performAccessibilityAction(host, action, args);
        }
    }
}
