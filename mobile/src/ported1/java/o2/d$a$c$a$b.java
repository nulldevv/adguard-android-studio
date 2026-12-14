package o2;
import e7.E;
import e.l;

/** AutomationSettingActions.kt */
public final class d$a$c$a$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final kotlin.jvm.internal.G e;
    public final android.app.Activity i;

    public d$a$c$a$b(kotlin.jvm.internal.G item, android.app.Activity activity) {
        super(1);
        this.e = item;
        this.i = activity;
    }

    public final void a(int value) {
        kotlin.jvm.internal.G item = this.e;
        Object object = item.e;
        com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT constructLEIT = (com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) object;
        if (constructLEIT == null) {
            return;
        }
        android.app.Activity activity = this.i;
        int value2 = l.qj;
        Integer integer = Integer.valueOf(4);
        Object[] array = new Object[] {integer};
        String text = ((android.content.Context) activity).getString(value2, array);
        kotlin.jvm.internal.p.f((Object) text, "getString(...)");
        constructLEIT.z((CharSequence) text, 1);
    }

    public Object invoke(Object object) {
        Number number = (Number) object;
        int value = number.intValue();
        this.a(value);
        E item = E.a;
        return item;
    }
}
