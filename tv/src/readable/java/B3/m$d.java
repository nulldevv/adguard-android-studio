package B3;

import B6.a;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;

/** DefaultDialogInflater.kt */
@kotlin.Metadata(
    d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n\u00a2\u0006\u0004\b\u0001\u0010\u0002"},
    d2 = {"Landroid/view/View;", "a", "()Landroid/view/View;"},
    k = 3,
    mv = {1, 9, 0}
)
public final class m$d extends kotlin.jvm.internal.r implements a {
    public final m e;
    public final ViewGroup i;
    public final l j;

    public m$d(m value, ViewGroup viewGroup, l value2) {
        super(0);
        this.e = value;
        this.i = viewGroup;
        this.j = value2;
    }

    public final View a() {
        p value = m.q(this.e);
        Context context = this.i.getContext();
        kotlin.jvm.internal.p.e(context, "getContext(...)");
        value.a(context);
        this.j.c();
        throw null;
    }

    public Object invoke() {
        return this.a();
    }
}
