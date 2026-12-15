package g;

import a5.h;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.view.View;
import e7.E;
import g5.k;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.r;

/** ViewExtensions.kt */
@kotlin.Metadata(
    d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n\u00a2\u0006\u0004\b\u0003\u0010\u0004"},
    d2 = {"Landroid/view/View;", "it", "Le7/E;", "a", "(Landroid/view/View;)V"},
    k = 3,
    mv = {1, 9, 0}
)
public final class t$a extends r implements Function1 {
    public final View e;
    public final int i;

    public t$a(View view, int number) {
        super(1);
        this.e = view;
        this.i = number;
    }

    public final void a(View it) {
        kotlin.jvm.internal.p.g(it, "it");

        try {
            k value = k.a;
            Context context = this.e.getContext();
            kotlin.jvm.internal.p.f(context, "getContext(...)");
            value.z(context);
        } catch (ActivityNotFoundException activityNotFoundException) {
            ((h)new h(this.e).r(this.i)).y();
        }
    }

    public Object invoke(Object value) {
        this.a((View)value);
        return E.a;
    }
}
