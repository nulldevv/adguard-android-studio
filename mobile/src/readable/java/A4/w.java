package A4;

import android.content.Context;
import android.view.LayoutInflater;

/** LayoutInflaterHolder.kt */
@kotlin.Metadata(
    d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\b\u0007\u0010\bR\u0016\u0010\n\u001a\u00020\u00068\u0002@\u0002X\u0082.\u00a2\u0006\u0006\n\u0004\b\u0007\u0010\t\u00a8\u0006\u000b"},
    d2 = {"LA4/w;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Landroid/view/LayoutInflater;", "a", "(Landroid/content/Context;)Landroid/view/LayoutInflater;", "Landroid/view/LayoutInflater;", "layoutInflater", "common_release"},
    k = 1,
    mv = {1, 9, 0}
)
public final class w {
    public LayoutInflater a;

    public final LayoutInflater a(Context context) {
        kotlin.jvm.internal.p.g(context, "context");
        LayoutInflater layoutInflater = this.a;
        LayoutInflater layoutInflater2;
        if (layoutInflater == null) {
            layoutInflater2 = LayoutInflater.from(context);
            kotlin.jvm.internal.p.d(layoutInflater2);
            this.a = layoutInflater2;
            kotlin.jvm.internal.p.f(layoutInflater2, "also(...)");
        } else {
            Object value = null;
            LayoutInflater layoutInflater3 = layoutInflater;
            if (layoutInflater == null) {
                kotlin.jvm.internal.p.x("layoutInflater");
                layoutInflater3 = null;
            }

            if (!kotlin.jvm.internal.p.b(layoutInflater3.getContext(), context)) {
                layoutInflater3 = this.a;
                if (layoutInflater3 == null) {
                    kotlin.jvm.internal.p.x("layoutInflater");
                    layoutInflater3 = (LayoutInflater)value;
                }

                layoutInflater2 = layoutInflater3.cloneInContext(context);
                kotlin.jvm.internal.p.f(layoutInflater2, "cloneInContext(...)");
            } else {
                layoutInflater3 = this.a;
                layoutInflater2 = layoutInflater3;
                if (layoutInflater3 == null) {
                    kotlin.jvm.internal.p.x("layoutInflater");
                    layoutInflater2 = null;
                }
            }
        }

        return layoutInflater2;
    }
}
