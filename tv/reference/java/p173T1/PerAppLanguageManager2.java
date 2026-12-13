package p173T1;

import android.content.Context;
import androidx.core.app.LocaleManagerCompat;
import ch.qos.logback.core.CoreConstants;
import java.util.Set;
import p014B4.PerAppLanguageManager;
import p431s1.Configurations;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: T1.a, reason: use source file name */
/* JADX INFO: compiled from: PerAppLanguageManager.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\t\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\fR \u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000e0\r8\u0014X\u0094\u0004¢\u0006\f\n\u0004\b\t\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, m19802d2 = {"LT1/a;", "LB4/h;", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "Ls1/a;", "configurations", "<init>", "(Landroid/content/Context;Ls1/a;)V", "", "g", "()Z", "f", "Landroid/content/Context;", "", "", "Ljava/util/Set;", "c", "()Ljava/util/Set;", "supportedLanguageCodes", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class PerAppLanguageManager2 extends PerAppLanguageManager {

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final Context context;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public final Set<String> supportedLanguageCodes;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PerAppLanguageManager2(Context context, Configurations configurations) {
        super(context);
        Intrinsics.m19859f(context, "context");
        Intrinsics.m19859f(configurations, "configurations");
        this.context = context;
        this.supportedLanguageCodes = configurations.mo15048m().keySet();
    }

    @Override // p014B4.PerAppLanguageManager
    /* JADX INFO: renamed from: c */
    public Set<String> mo376c() {
        return this.supportedLanguageCodes;
    }

    /* JADX INFO: renamed from: g */
    public final boolean m6219g() {
        return !LocaleManagerCompat.getApplicationLocales(this.context).isEmpty();
    }
}
