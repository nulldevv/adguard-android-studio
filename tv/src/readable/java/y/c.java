package y;

import a3.b;
import kotlin.jvm.internal.p;
import y.c$a;

/** EventInfoProperties.kt */
@kotlin.Metadata(
    d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0019\u0018\u0000 '2\u00020\u0001:\u0001(Bc\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0002\u00a2\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0016\u00a2\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006\u00a2\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0004\u001a\u00020\u00028\u0006\u00a2\u0006\f\n\u0004\b\u0017\u0010\u0014\u001a\u0004\b\u0018\u0010\u0016R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006\u00a2\u0006\f\n\u0004\b\u0019\u0010\u0014\u001a\u0004\b\u001a\u0010\u0016R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006\u00a2\u0006\f\n\u0004\b\u001b\u0010\u0014\u001a\u0004\b\u001c\u0010\u0016R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006\u00a2\u0006\f\n\u0004\b\u001d\u0010\u0014\u001a\u0004\b\u001e\u0010\u0016R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006\u00a2\u0006\f\n\u0004\b\u001f\u0010\u0014\u001a\u0004\b \u0010\u0016R\u0019\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006\u00a2\u0006\f\n\u0004\b!\u0010\u0014\u001a\u0004\b\"\u0010\u0016R\u0019\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006\u00a2\u0006\f\n\u0004\b#\u0010\u0014\u001a\u0004\b$\u0010\u0016R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0006\u00a2\u0006\f\n\u0004\b%\u0010\u0014\u001a\u0004\b&\u0010\u0016\u00a8\u0006)"},
    d2 = {"Ly/c;", "La3/b;", "", "appLocale", "systemLocale", "licenseStatus", "subscriptionDuration", "theme", "retentionCohort", "experiment1", "experiment2", "experiment3", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "Lf3/b;", "view", "Lm6/E;", "serialize", "(Lf3/b;)V", "appLocale", "Ljava/lang/String;", "getAppLocale", "()Ljava/lang/String;", "systemLocale", "getSystemLocale", "licenseStatus", "getLicenseStatus", "subscriptionDuration", "getSubscriptionDuration", "theme", "getTheme", "retentionCohort", "getRetentionCohort", "experiment1", "getExperiment1", "experiment2", "getExperiment2", "experiment3", "getExperiment3", "q", "a", "base_tvRelease"},
    k = 1,
    mv = {1, 9, 0}
)
public final class c implements b {
    public static final c$a q = new c$a(null);
    public final String appLocale;
    public final String systemLocale;
    public final String licenseStatus;
    public final String subscriptionDuration;
    public final String theme;
    public final String retentionCohort;
    public final String experiment1;
    public final String experiment2;
    public final String experiment3;

    public c(String appLocale, String systemLocale, String licenseStatus, String subscriptionDuration, String theme, String retentionCohort, String experiment1, String experiment2, String experiment3) {
        kotlin.jvm.internal.p.f(appLocale, "appLocale");
        kotlin.jvm.internal.p.f(systemLocale, "systemLocale");
        this.appLocale = appLocale;
        this.systemLocale = systemLocale;
        this.licenseStatus = licenseStatus;
        this.subscriptionDuration = subscriptionDuration;
        this.theme = theme;
        this.retentionCohort = retentionCohort;
        this.experiment1 = experiment1;
        this.experiment2 = experiment2;
        this.experiment3 = experiment3;
    }

    public void serialize(f3.b view) {
        kotlin.jvm.internal.p.f(view, "view");
        view.b("app_locale", this.appLocale);
        view.b("system_locale", this.systemLocale);
        String licenseStatus = this.licenseStatus;
        if (licenseStatus != null) {
            view.b("license_status", licenseStatus);
        }

        licenseStatus = this.subscriptionDuration;
        if (licenseStatus != null) {
            view.b("subscription_duration", licenseStatus);
        }

        licenseStatus = this.theme;
        if (licenseStatus != null) {
            view.b("theme", licenseStatus);
        }

        licenseStatus = this.retentionCohort;
        if (licenseStatus != null) {
            view.b("retention_cohort", licenseStatus);
        }

        licenseStatus = this.experiment1;
        if (licenseStatus != null) {
            view.b("experiment_1", licenseStatus);
        }

        licenseStatus = this.experiment2;
        if (licenseStatus != null) {
            view.b("experiment_2", licenseStatus);
        }

        licenseStatus = this.experiment3;
        if (licenseStatus != null) {
            view.b("experiment_3", licenseStatus);
        }
    }
}
