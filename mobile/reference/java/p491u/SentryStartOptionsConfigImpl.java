package p491u;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import io.sentry.android.core.SentryAndroidOptions;
import p484t3.SentryStartOptionsConfig;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: u.h, reason: use source file name */
/* JADX INFO: compiled from: SentryStartOptionsConfigImpl.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u000f\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R(\u0010\u000e\u001a\u0004\u0018\u00010\b2\b\u0010\t\u001a\u0004\u0018\u00010\b8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR(\u0010\u0010\u001a\u0004\u0018\u00010\b2\b\u0010\t\u001a\u0004\u0018\u00010\b8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b\u000f\u0010\u000b\"\u0004\b\u0006\u0010\rR(\u0010\u0013\u001a\u0004\u0018\u00010\b2\b\u0010\t\u001a\u0004\u0018\u00010\b8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b\u0011\u0010\u000b\"\u0004\b\u0012\u0010\rR$\u0010\u0019\u001a\u00020\u00142\u0006\u0010\t\u001a\u00020\u00148V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R$\u0010\u001c\u001a\u00020\u00142\u0006\u0010\t\u001a\u00020\u00148V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b\u001a\u0010\u0016\"\u0004\b\u001b\u0010\u0018R$\u0010\u001f\u001a\u00020\u00142\u0006\u0010\t\u001a\u00020\u00148V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b\u001d\u0010\u0016\"\u0004\b\u001e\u0010\u0018R$\u0010\"\u001a\u00020\u00142\u0006\u0010\t\u001a\u00020\u00148V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b \u0010\u0016\"\u0004\b!\u0010\u0018¨\u0006#"}, m34209d2 = {"Lu/h;", "Lt3/f;", "Lio/sentry/android/core/SentryAndroidOptions;", "options", "<init>", "(Lio/sentry/android/core/SentryAndroidOptions;)V", "a", "Lio/sentry/android/core/SentryAndroidOptions;", "", "value", "getDsnUrl", "()Ljava/lang/String;", "f", "(Ljava/lang/String;)V", "dsnUrl", "getReleaseName", "releaseName", "getEnvironment", DateTokenConverter.CONVERTER_KEY, "environment", "", "getAttachStackTrace", "()Z", "b", "(Z)V", "attachStackTrace", "getAttachThreads", "e", "attachThreads", "getEnableAutoSessionTracking", "c", "enableAutoSessionTracking", "getSendClientReports", "g", "sendClientReports", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class SentryStartOptionsConfigImpl implements SentryStartOptionsConfig {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final SentryAndroidOptions options;

    public SentryStartOptionsConfigImpl(SentryAndroidOptions options) {
        Intrinsics3.m34267g(options, "options");
        this.options = options;
    }

    @Override // p484t3.SentryStartOptionsConfig
    /* JADX INFO: renamed from: a */
    public void mo38086a(String str) {
        this.options.setRelease(str);
    }

    @Override // p484t3.SentryStartOptionsConfig
    /* JADX INFO: renamed from: b */
    public void mo38087b(boolean z9) {
        this.options.setAttachStacktrace(z9);
    }

    @Override // p484t3.SentryStartOptionsConfig
    /* JADX INFO: renamed from: c */
    public void mo38088c(boolean z9) {
        this.options.setEnableAutoSessionTracking(z9);
    }

    @Override // p484t3.SentryStartOptionsConfig
    /* JADX INFO: renamed from: d */
    public void mo38089d(String str) {
        this.options.setEnvironment(str);
    }

    @Override // p484t3.SentryStartOptionsConfig
    /* JADX INFO: renamed from: e */
    public void mo38090e(boolean z9) {
        this.options.setAttachThreads(z9);
    }

    @Override // p484t3.SentryStartOptionsConfig
    /* JADX INFO: renamed from: f */
    public void mo38091f(String str) {
        this.options.setDsn(str);
    }

    @Override // p484t3.SentryStartOptionsConfig
    /* JADX INFO: renamed from: g */
    public void mo38092g(boolean z9) {
        this.options.setSendClientReports(z9);
    }
}
