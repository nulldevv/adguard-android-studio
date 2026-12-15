package b2;

import D4.e;
import D4.j;
import a5.h;
import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.view.View;
import e.l;
import e7.E;
import g5.k;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.r;
import y4.b;

/** RelatedToImportExportSettingsExtensions.kt */
@kotlin.Metadata(
    d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n\u00a2\u0006\u0004\b\u0002\u0010\u0003"},
    d2 = {"LD4/e;", "Le7/E;", "b", "(LD4/e;)V"},
    k = 3,
    mv = {1, 9, 0}
)
public final class x$h$b$a extends r implements Function1 {
    public final Activity e;
    public final View i;

    public x$h$b$a(Activity activity, View view) {
        super(1);
        this.e = activity;
        this.i = view;
    }

    public static void a(Activity activity, View view, b value, j value2) {
        c(activity, view, value, value2);
    }

    public static final void c(Activity activity, View view, b dialog, j value) {
        kotlin.jvm.internal.p.g(activity, "$activity");
        kotlin.jvm.internal.p.g(view, "$view");
        kotlin.jvm.internal.p.g(dialog, "dialog");
        kotlin.jvm.internal.p.g(value, "<anonymous parameter 1>");

        try {
            k.a.z(activity);
        } catch (ActivityNotFoundException activityNotFoundException) {
            ((h)new h(view).r(l.nk)).y();
        }

        dialog.dismiss();
    }

    public final void b(e value) {
        kotlin.jvm.internal.p.g(value, "$this$positive");
        value.d().h(l.Nj);
        value.e(new j0(this.e, this.i));
    }

    public Object invoke(Object value) {
        this.b((e)value);
        return E.a;
    }
}
