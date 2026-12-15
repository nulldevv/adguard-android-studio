package o2;

import D4.s;
import android.view.View;
import com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT;
import e7.E;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.G;
import kotlin.jvm.internal.p;
import kotlin.jvm.internal.r;
import y4.b;

/** AutomationSettingActions.kt */
@kotlin.Metadata(
    d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n\u00a2\u0006\u0004\b\u0003\u0010\u0004"},
    d2 = {"LD4/s;", "Ly4/b;", "Le7/E;", "b", "(LD4/s;)V"},
    k = 3,
    mv = {1, 9, 0}
)
public final class d$a$b extends r implements Function1 {
    public final G e;
    public final String i;

    public d$a$b(G value, String text) {
        super(1);
        this.e = value;
        this.i = text;
    }

    public static void a(G value, String text, View view, b value2) {
        c(value, text, view, value2);
    }

    public static final void c(G value, String text, View view, b value2) {
        p.g(value, "$input");
        p.g(text, "$currentPinCode");
        p.g(view, "view");
        p.g(value2, "<anonymous parameter 1>");
        boolean flag = view instanceof ConstructLEIT;
        ConstructLEIT constructLEIT = null;
        ConstructLEIT constructLEIT2;
        if (flag) {
            constructLEIT2 = (ConstructLEIT)view;
        } else {
            constructLEIT2 = null;
        }

        if (constructLEIT2 != null) {
            constructLEIT2.setText(text);
            constructLEIT = constructLEIT2;
        }

        value.e = constructLEIT;
    }

    public final void b(s value) {
        p.g(value, "$this$customView");
        value.a(new e(this.e, this.i));
    }

    public Object invoke(Object value) {
        this.b((s)value);
        return E.a;
    }
}
