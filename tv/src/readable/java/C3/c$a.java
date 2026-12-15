package C3;

import B3.f;
import B3.p;
import B6.a;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import kotlin.jvm.internal.r;

/** DefaultActInflater.kt */
@kotlin.Metadata(
    d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n\u00a2\u0006\u0004\b\u0001\u0010\u0002"},
    d2 = {"Landroid/view/View;", "a", "()Landroid/view/View;"},
    k = 3,
    mv = {1, 9, 0}
)
public final class c$a extends r implements a {
    public final c e;
    public final ViewGroup i;
    public final f j;

    public c$a(c value, ViewGroup viewGroup, f value2) {
        super(0);
        this.e = value;
        this.i = viewGroup;
        this.j = value2;
    }

    public final View a() {
        p value = c.f(this.e);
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
