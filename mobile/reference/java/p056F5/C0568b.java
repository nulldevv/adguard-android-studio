package p056F5;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import androidx.core.app.LocaleManagerCompat;
import androidx.core.os.LocaleListCompat;
import ch.qos.logback.core.CoreConstants;
import java.util.Locale;
import p323e7.Tuples;
import p528x3.StringExtensions3;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: F5.b */
/* JADX INFO: compiled from: DefaultLocaleConnector.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\bJ\u0011\u0010\u000b\u001a\u00020\u0006*\u00020\n¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\r¨\u0006\u000e"}, m34209d2 = {"LF5/b;", "LF5/a;", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "<init>", "(Landroid/content/Context;)V", "LF5/e;", "a", "()LF5/e;", "b", "Ljava/util/Locale;", "e", "(Ljava/util/Locale;)LF5/e;", "Landroid/content/Context;", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class C0568b extends BaseLocaleConnector {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final Context context;

    public C0568b(Context context) {
        Intrinsics3.m34267g(context, "context");
        this.context = context;
    }

    @Override // p056F5.LocaleConnector
    /* JADX INFO: renamed from: a */
    public LocaleInfo mo3179a() {
        Locale locale;
        LocaleListCompat applicationLocales = LocaleManagerCompat.getApplicationLocales(this.context);
        if (!(!applicationLocales.isEmpty())) {
            applicationLocales = null;
        }
        if (applicationLocales != null && (locale = applicationLocales.get(0)) != null) {
            return m3181e(locale);
        }
        Locale locale2 = Locale.getDefault();
        Intrinsics3.m34266f(locale2, "getDefault(...)");
        return m3181e(locale2);
    }

    @Override // p056F5.LocaleConnector
    /* JADX INFO: renamed from: b */
    public LocaleInfo mo3180b() {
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
        Intrinsics3.m34264d(locale);
        return m3181e(locale);
    }

    /* JADX INFO: renamed from: e */
    public final LocaleInfo m3181e(Locale locale) {
        String lowerCase;
        Intrinsics3.m34267g(locale, "<this>");
        String strM39840d = StringExtensions3.m39840d(locale.getLanguage());
        String upperCase = null;
        if (strM39840d != null) {
            lowerCase = strM39840d.toLowerCase(Locale.ROOT);
            Intrinsics3.m34266f(lowerCase, "toLowerCase(...)");
        } else {
            lowerCase = null;
        }
        String strM39840d2 = StringExtensions3.m39840d(locale.getScript());
        String strM39838b = strM39840d2 != null ? StringExtensions3.m39838b(strM39840d2) : null;
        String strM39840d3 = StringExtensions3.m39840d(locale.getCountry());
        if (strM39840d3 != null) {
            upperCase = strM39840d3.toUpperCase(Locale.ROOT);
            Intrinsics3.m34266f(upperCase, "toUpperCase(...)");
        }
        Tuples<String, String> tuplesM3178d = m3178d(lowerCase, strM39838b, upperCase);
        return new LocaleInfo(tuplesM3178d.m27664a(), tuplesM3178d.m27665b(), new C0569c(locale));
    }
}
