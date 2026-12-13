package p014B4;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import androidx.core.app.LocaleManagerCompat;
import androidx.core.os.LocaleListCompat;
import ch.qos.logback.core.CoreConstants;
import java.util.Locale;
import p003A2.StringExtensions;
import p376m6.Tuples;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: B4.b */
/* JADX INFO: compiled from: DefaultLocaleConnector.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\bJ\u0011\u0010\u000b\u001a\u00020\u0006*\u00020\n¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\r¨\u0006\u000e"}, m19802d2 = {"LB4/b;", "LB4/a;", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "<init>", "(Landroid/content/Context;)V", "LB4/e;", "a", "()LB4/e;", "b", "Ljava/util/Locale;", "e", "(Ljava/util/Locale;)LB4/e;", "Landroid/content/Context;", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class C0098b extends BaseLocaleConnector {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final Context context;

    public C0098b(Context context) {
        Intrinsics.m19859f(context, "context");
        this.context = context;
    }

    @Override // p014B4.LocaleConnector
    /* JADX INFO: renamed from: a */
    public LocaleInfo mo362a() {
        Locale locale;
        LocaleListCompat applicationLocales = LocaleManagerCompat.getApplicationLocales(this.context);
        if (!(!applicationLocales.isEmpty())) {
            applicationLocales = null;
        }
        if (applicationLocales != null && (locale = applicationLocales.get(0)) != null) {
            return m364e(locale);
        }
        Locale locale2 = Locale.getDefault();
        Intrinsics.m19858e(locale2, "getDefault(...)");
        return m364e(locale2);
    }

    @Override // p014B4.LocaleConnector
    /* JADX INFO: renamed from: b */
    public LocaleInfo mo363b() {
        Locale locale;
        LocaleListCompat systemLocales = LocaleManagerCompat.getSystemLocales(this.context);
        if (!(!systemLocales.isEmpty())) {
            systemLocales = null;
        }
        if (systemLocales == null || (locale = systemLocales.get(0)) == null) {
            Configuration configuration = Resources.getSystem().getConfiguration();
            Locale locale2 = configuration.getLocales().get(0);
            locale = locale2 == null ? configuration.locale : locale2;
        }
        Intrinsics.m19856c(locale);
        return m364e(locale);
    }

    /* JADX INFO: renamed from: e */
    public final LocaleInfo m364e(Locale locale) {
        String lowerCase;
        Intrinsics.m19859f(locale, "<this>");
        String strM109d = StringExtensions.m109d(locale.getLanguage());
        String upperCase = null;
        if (strM109d != null) {
            lowerCase = strM109d.toLowerCase(Locale.ROOT);
            Intrinsics.m19858e(lowerCase, "toLowerCase(...)");
        } else {
            lowerCase = null;
        }
        String strM109d2 = StringExtensions.m109d(locale.getScript());
        String strM107b = strM109d2 != null ? StringExtensions.m107b(strM109d2) : null;
        String strM109d3 = StringExtensions.m109d(locale.getCountry());
        if (strM109d3 != null) {
            upperCase = strM109d3.toUpperCase(Locale.ROOT);
            Intrinsics.m19858e(upperCase, "toUpperCase(...)");
        }
        Tuples<String, String> tuplesM361d = m361d(lowerCase, strM107b, upperCase);
        return new LocaleInfo(tuplesM361d.m21608a(), tuplesM361d.m21609b(), new C0099c(locale));
    }
}
