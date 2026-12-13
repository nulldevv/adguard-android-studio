package p000A;

import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import p234X3.JsonDeserializable;
import p234X3.JsonSerializable2;
import p291c4.DeserializedJsonView;
import p291c4.SerializedJsonView;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: A.c, reason: use source file name */
/* JADX INFO: compiled from: EventInfoProperties.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0019\u0018\u0000 '2\u00020\u0001:\u0001(Bc\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0014\u001a\u0004\b\u0018\u0010\u0016R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0014\u001a\u0004\b\u001a\u0010\u0016R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0014\u001a\u0004\b\u001c\u0010\u0016R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u0014\u001a\u0004\b\u001e\u0010\u0016R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u0014\u001a\u0004\b \u0010\u0016R\u0019\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b!\u0010\u0014\u001a\u0004\b\"\u0010\u0016R\u0019\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b#\u0010\u0014\u001a\u0004\b$\u0010\u0016R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b%\u0010\u0014\u001a\u0004\b&\u0010\u0016¨\u0006)"}, m34209d2 = {"LA/c;", "LX3/b;", "", "appLocale", "systemLocale", "licenseStatus", "subscriptionDuration", "theme", "retentionCohort", "experiment1", "experiment2", "experiment3", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "Lc4/b;", "view", "Le7/E;", "serialize", "(Lc4/b;)V", "e", "Ljava/lang/String;", "getAppLocale", "()Ljava/lang/String;", IntegerTokenConverter.CONVERTER_KEY, "getSystemLocale", "j", "getLicenseStatus", "k", "getSubscriptionDuration", "l", "getTheme", "m", "getRetentionCohort", "n", "getExperiment1", "o", "getExperiment2", "p", "getExperiment3", "q", "a", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class EventInfoProperties implements JsonSerializable2 {

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final String appLocale;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final String systemLocale;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final String licenseStatus;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public final String subscriptionDuration;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public final String theme;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public final String retentionCohort;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public final String experiment1;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public final String experiment2;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    public final String experiment3;

    /* JADX INFO: renamed from: A.c$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: EventInfoProperties.kt */
    @Metadata(m34208d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m34209d2 = {"LA/c$a;", "LX3/a;", "LA/c;", "<init>", "()V", "Lc4/a;", "view", "b", "(Lc4/a;)LA/c;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class Companion implements JsonDeserializable<EventInfoProperties> {
        public Companion() {
        }

        @Override // p234X3.JsonDeserializable
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public EventInfoProperties mo0a(DeserializedJsonView view) {
            Intrinsics3.m34267g(view, "view");
            String strMo13978p = view.mo13978p("app_locale");
            String str = strMo13978p == null ? "" : strMo13978p;
            String strMo13978p2 = view.mo13978p("system_locale");
            return new EventInfoProperties(str, strMo13978p2 == null ? "" : strMo13978p2, view.mo13978p("license_status"), view.mo13978p("subscription_duration"), view.mo13978p("theme"), view.mo13978p("retention_cohort"), view.mo13978p("experiment_1"), view.mo13978p("experiment_2"), view.mo13978p("experiment_3"));
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public EventInfoProperties(String appLocale, String systemLocale, String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        Intrinsics3.m34267g(appLocale, "appLocale");
        Intrinsics3.m34267g(systemLocale, "systemLocale");
        this.appLocale = appLocale;
        this.systemLocale = systemLocale;
        this.licenseStatus = str;
        this.subscriptionDuration = str2;
        this.theme = str3;
        this.retentionCohort = str4;
        this.experiment1 = str5;
        this.experiment2 = str6;
        this.experiment3 = str7;
    }

    @Override // p234X3.JsonSerializable2
    public void serialize(SerializedJsonView view) {
        Intrinsics3.m34267g(view, "view");
        view.mo13997e("app_locale", this.appLocale);
        view.mo13997e("system_locale", this.systemLocale);
        String str = this.licenseStatus;
        if (str != null) {
            view.mo13997e("license_status", str);
        }
        String str2 = this.subscriptionDuration;
        if (str2 != null) {
            view.mo13997e("subscription_duration", str2);
        }
        String str3 = this.theme;
        if (str3 != null) {
            view.mo13997e("theme", str3);
        }
        String str4 = this.retentionCohort;
        if (str4 != null) {
            view.mo13997e("retention_cohort", str4);
        }
        String str5 = this.experiment1;
        if (str5 != null) {
            view.mo13997e("experiment_1", str5);
        }
        String str6 = this.experiment2;
        if (str6 != null) {
            view.mo13997e("experiment_2", str6);
        }
        String str7 = this.experiment3;
        if (str7 != null) {
            view.mo13997e("experiment_3", str7);
        }
    }
}
