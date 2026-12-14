package o2;
import o2.z0;
import o2.d$a;
import m.b;
import C4.c;

/** AutomationSettingActions.kt */
public final class d {
    public static final o2.d a;

    static {
        o2.d item = new o2.d();
        a = item;
    }

    public d() {}

    public static final String a(o2.d item, String text, int value, kotlin.jvm.functions.Function1 function1) {
        return item.b(text, value, function1);
    }

    public final String b(String text, int value, kotlin.jvm.functions.Function1 function1) {
        if (text == null) {
            return null;
        }
        int value2 = text.length();
        if (value2 >= value) {
            return text;
        }
        Integer integer = Integer.valueOf(value);
        function1.invoke((Object) integer);
        return null;
    }

    public final void c(z0 host, b automationManager, String currentPinCode, android.view.View sourceView) {
        kotlin.jvm.internal.p.g((Object) host, "host");
        kotlin.jvm.internal.p.g((Object) automationManager, "automationManager");
        kotlin.jvm.internal.p.g((Object) currentPinCode, "currentPinCode");
        kotlin.jvm.internal.p.g((Object) sourceView, "sourceView");
        android.app.Activity activity = host.k();
        if (activity != null) {
            d$a item = new d$a(currentPinCode, host, activity, automationManager);
            c.b(activity, "Set up a password for Automation", (y4.f) null, sourceView, (kotlin.jvm.functions.Function1) item, 4, (Object) null);
            return;
        }
    }
}
