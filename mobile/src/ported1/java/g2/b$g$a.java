package g2;
import y4.b;
import g2.u;
import e7.E;
import e.f;
import D4.s;
import D4.i;

/** RelatedToPrivateBrowserDialogsExtensions.kt */
public final class b$g$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final android.graphics.drawable.Drawable e;

    public b$g$a(android.graphics.drawable.Drawable drawable) {
        super(1);
        this.e = drawable;
    }

    public static void a(android.graphics.drawable.Drawable drawable, android.view.View view, b item) {
        g2.b$g$a.c(drawable, view, item);
    }

    private static final void c(android.graphics.drawable.Drawable drawable, android.view.View view, b item) {
        kotlin.jvm.internal.p.g((Object) view, "view");
        kotlin.jvm.internal.p.g((Object) item, "<anonymous parameter 1>");
        int value = f.V5;
        android.view.View view2 = view.findViewById(value);
        android.widget.ImageView imageView = (android.widget.ImageView) view2;
        if (imageView == null) {
            return;
        }
        imageView.setImageDrawable(drawable);
    }

    public final void b(s item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$preview");
        android.graphics.drawable.Drawable drawable = this.e;
        u item2 = new u(drawable);
        item.a((i) item2);
    }

    public Object invoke(Object object) {
        s item = (s) object;
        this.b(item);
        E item2 = E.a;
        return item2;
    }
}
