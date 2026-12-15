package y3;

import android.content.Context;
import kotlin.jvm.internal.p;

/** ApplicationExtensions.kt */
@kotlin.Metadata(
    d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0004\"\u0017\u0010\u0003\u001a\u0004\u0018\u00010\u0000*\u00020\u00008F\u00a2\u0006\u0006\u001a\u0004\b\u0001\u0010\u0002\u00a8\u0006\u0004"},
    d2 = {"Landroid/content/Context;", "a", "(Landroid/content/Context;)Landroid/content/Context;", "applicationContextOrNull", "common_release"},
    k = 2,
    mv = {1, 9, 0}
)
public final class a {
    private a() {}

    public static final Context a(Context applicationContext) {
        p.g(applicationContext, "<this>");

        try {
            applicationContext = applicationContext.getApplicationContext();
        } catch (Exception error) {
            applicationContext = null;
        }

        return applicationContext;
    }
}
