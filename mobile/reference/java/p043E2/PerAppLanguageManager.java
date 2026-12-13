package p043E2;

import android.content.Context;
import androidx.core.app.LocaleManagerCompat;
import ch.qos.logback.core.CoreConstants;
import java.util.Set;
import p032D1.Configurations;
import p056F5.PerAppLanguageManager2;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: E2.b, reason: use source file name */
/* JADX INFO: compiled from: PerAppLanguageManager.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\t\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\fR \u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000e0\r8\u0014X\u0094\u0004¢\u0006\f\n\u0004\b\t\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, m34209d2 = {"LE2/b;", "LF5/h;", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "LD1/a;", "configurations", "<init>", "(Landroid/content/Context;LD1/a;)V", "", "g", "()Z", "f", "Landroid/content/Context;", "", "", "Ljava/util/Set;", "c", "()Ljava/util/Set;", "supportedLanguageCodes", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class PerAppLanguageManager extends PerAppLanguageManager2 {

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final Context context;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public final Set<String> supportedLanguageCodes;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PerAppLanguageManager(Context context, Configurations configurations) {
        super(context);
        Intrinsics3.m34267g(context, "context");
        Intrinsics3.m34267g(configurations, "configurations");
        this.context = context;
        this.supportedLanguageCodes = configurations.mo1606q().keySet();
    }

    @Override // p056F5.PerAppLanguageManager2
    /* JADX INFO: renamed from: c */
    public Set<String> mo2864c() {
        return this.supportedLanguageCodes;
    }

    /* JADX INFO: renamed from: g */
    public final boolean m2865g() {
        return !LocaleManagerCompat.getApplicationLocales(this.context).isEmpty();
    }
}
