package androidx.navigation;

import android.util.TypedValue;
import kotlin.jvm.internal.h;
import kotlin.jvm.internal.p;
import org.xmlpull.v1.XmlPullParserException;

/** NavInflater.kt */
@kotlin.Metadata(
    d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002JE\u0010\f\u001a\u0006\u0012\u0002\b\u00030\r2\u0006\u0010\u000e\u001a\u00020\u000b2\f\u0010\u000f\u001a\b\u0012\u0002\b\u0003\u0018\u00010\r2\n\u0010\u0010\u001a\u0006\u0012\u0002\b\u00030\r2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0012\u001a\u00020\u0004H\u0000\u00a2\u0006\u0002\b\u0013R\u0010\u0010\u0003\u001a\u00020\u00048\u0006X\u0087T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0014"},
    d2 = {"Landroidx/navigation/NavInflater$Companion;", "", "()V", "APPLICATION_ID_PLACEHOLDER", "", "TAG_ACTION", "TAG_ARGUMENT", "TAG_DEEP_LINK", "TAG_INCLUDE", "sTmpValue", "Ljava/lang/ThreadLocal;", "Landroid/util/TypedValue;", "checkNavType", "Landroidx/navigation/NavType;", "value", "navType", "expectedNavType", "argType", "foundType", "checkNavType$navigation_runtime_release", "navigation-runtime_release"},
    k = 1,
    mv = {1, 8, 0},
    xi = 48
)
public final class NavInflater$Companion {
    private NavInflater$Companion() {
    }

    public NavInflater$Companion(h value) {
        this();
    }

    public final NavType checkNavType$navigation_runtime_release(TypedValue value, NavType navType, NavType expectedNavType, String argType, String foundType) throws org.xmlpull.v1.XmlPullParserException {
        p.g(value, "value");
        p.g(expectedNavType, "expectedNavType");
        p.g(foundType, "foundType");
        if (navType != null && navType != expectedNavType) {
            StringBuilder builder = new StringBuilder();
            builder.append("Type is ");
            builder.append(argType);
            builder.append(" but found ");
            builder.append(foundType);
            builder.append(": ");
            builder.append(value.data);
            throw new XmlPullParserException(builder.toString());
        } else {
            NavType navType2 = navType;
            if (navType == null) {
                navType2 = expectedNavType;
            }

            return navType2;
        }
    }
}
