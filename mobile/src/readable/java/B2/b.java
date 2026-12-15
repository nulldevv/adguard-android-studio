package B2;

import C4.c;
import android.app.Activity;
import android.view.View;
import e.l;
import kotlin.jvm.internal.p;
import y4.d;

/** RelatedToUsageAccessExtensions.kt */
@kotlin.Metadata(
    d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\u001aU\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00052\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u00a2\u0006\u0004\b\u000e\u0010\u000f\u001a[\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\r0\f*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u00102\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\n0\t2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u00a2\u0006\u0004\b\u0014\u0010\u0015\u00a8\u0006\u0016"},
    d2 = {"LB2/a;", "Landroid/app/Activity;", "activity", "Landroid/view/View;", "sourceView", "", "title", "message", "textPositiveButton", "Lkotlin/Function0;", "Le7/E;", "onDismissAction", "Ly4/d;", "Ly4/b;", "a", "(LB2/a;Landroid/app/Activity;Landroid/view/View;IIILt7/a;)Ly4/d;", "", "privacyUrl", "navigationFallbackBehavior", "onShow", "c", "(LB2/a;Landroid/app/Activity;Landroid/view/View;Ljava/lang/String;Lt7/a;Lt7/a;Lt7/a;)Ly4/d;", "base_mobileRelease"},
    k = 2,
    mv = {1, 9, 0}
)
public final class b {
    private b() {}

    public static final d a(a value, Activity activity, View sourceView, int number, int number2, int number3, t7.a onDismissAction) {
        p.g(value, "<this>");
        p.g(activity, "activity");
        p.g(sourceView, "sourceView");
        p.g(onDismissAction, "onDismissAction");
        return c.b(activity, "Failed to access app usage settings", null, sourceView, new B2.b$b(number, number2, number3, onDismissAction), 4, null);
    }

    public static d b(a value, Activity activity, View view, int number, int number2, int number3, t7.a value2, int number4, Object value3) {
        if ((number4 & 4) != 0) {
            number = l.TE;
        }

        if ((number4 & 8) != 0) {
            number2 = l.SE;
        }

        if ((number4 & 16) != 0) {
            number3 = l.RE;
        }

        if ((number4 & 32) != 0) {
            value2 = B2.b$a.e;
        }

        return a(value, activity, view, number, number2, number3, (t7.a)value2);
    }

    public static final d c(a value, Activity activity, View sourceView, String privacyUrl, t7.a navigationFallbackBehavior, t7.a onShow, t7.a onDismissAction) {
        p.g(value, "<this>");
        p.g(activity, "activity");
        p.g(sourceView, "sourceView");
        p.g(privacyUrl, "privacyUrl");
        p.g(navigationFallbackBehavior, "navigationFallbackBehavior");
        p.g(onShow, "onShow");
        p.g(onDismissAction, "onDismissAction");
        return c.b(activity, "Usage access permission firewall dialog", null, sourceView, new B2.b$d(privacyUrl, activity, navigationFallbackBehavior, onShow, onDismissAction), 4, null);
    }

    public static d d(a value, Activity activity, View view, String text, t7.a value2, t7.a value3, t7.a value4, int number, Object value5) {
        if ((number & 32) != 0) {
            value4 = B2.b$c.e;
        }

        return c(value, activity, view, text, value2, value3, (t7.a)value4);
    }
}
