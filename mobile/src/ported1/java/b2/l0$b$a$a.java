package b2;
import y3.k;
import y3.c;
import e7.n;
import e7.E;
import e.b;
import b2.l0;

/** RelatedToLoggingLevelExtensions.kt */
public final class l0$b$a$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function2 {
    public final android.app.Activity e;

    public l0$b$a$a(android.app.Activity activity) {
        super(2);
        this.e = activity;
    }

    public final void a(com.adguard.mobile.multikit.common.ui.view.construct.ConstructRTI view, com.adguard.android.storage.LogLevel logLevel) {
        kotlin.jvm.internal.p.g((Object) view, "view");
        kotlin.jvm.internal.p.g((Object) logLevel, "logLevel");
        n item = l0.a(logLevel);
        Object object = item.c();
        Number number = (Number) object;
        int value = number.intValue();
        view.setMiddleTitle(value);
        n item2 = l0.a(logLevel);
        Object object2 = item2.c();
        Number number2 = (Number) object2;
        int value2 = number2.intValue();
        view.setCompoundButtonTalkback(value2);
        com.adguard.android.storage.LogLevel logLevel2 = com.adguard.android.storage.LogLevel.Debug;
        if (logLevel != logLevel2) {
            n item3 = l0.a(logLevel);
            Object object3 = item3.d();
            Number number3 = (Number) object3;
            int value3 = number3.intValue();
            view.setMiddleSummary(value3);
            return;
        }
        android.app.Activity activity = this.e;
        int value4 = b.E;
        int value5 = c.a((android.content.Context) activity, value4);
        String text = c.c(value5, false);
        android.app.Activity activity2 = this.e;
        n item4 = l0.a(logLevel);
        Object object4 = item4.d();
        Number number4 = (Number) object4;
        int value6 = number4.intValue();
        Object[] array = new Object[] {text};
        CharSequence charSequence = k.a((android.content.Context) activity2, value6, array);
        view.setMiddleSummary(charSequence);
    }

    public Object invoke(Object object, Object object2) {
        com.adguard.mobile.multikit.common.ui.view.construct.ConstructRTI constructRTI = (com.adguard.mobile.multikit.common.ui.view.construct.ConstructRTI) object;
        com.adguard.android.storage.LogLevel logLevel = (com.adguard.android.storage.LogLevel) object2;
        this.a(constructRTI, logLevel);
        E item = E.a;
        return item;
    }
}
