package f2;

import E4.e;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.ImageView;
import e.f;
import e7.E;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.G;
import kotlin.jvm.internal.r;
import y4.p;

/** TabFragment.kt */
@kotlin.Metadata(
    d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n\u00a2\u0006\u0004\b\u0002\u0010\u0003"},
    d2 = {"LE4/e;", "Le7/E;", "b", "(LE4/e;)V"},
    k = 3,
    mv = {1, 9, 0}
)
public final class L$x$c$a extends r implements Function1 {
    public final G e;
    public final Drawable i;

    public L$x$c$a(G value, Drawable drawable) {
        super(1);
        this.e = value;
        this.i = drawable;
    }

    public static void a(G value, Drawable drawable, View view, p value2) {
        c(value, drawable, view, value2);
    }

    public static final void c(G value, Drawable drawable, View view, p value2) {
        kotlin.jvm.internal.p.g(value, "$iconView");
        kotlin.jvm.internal.p.g(view, "view");
        kotlin.jvm.internal.p.g(value2, "<anonymous parameter 1>");
        view = view.findViewById(f.V5);
        value.e = view;
        ImageView imageView = (ImageView)view;
        if (imageView != null) {
            imageView.setImageDrawable(drawable);
        }
    }

    public final void b(e value) {
        kotlin.jvm.internal.p.g(value, "$this$preview");
        value.a(new b0(this.e, this.i));
    }

    public Object invoke(Object value) {
        this.b((e)value);
        return E.a;
    }
}
