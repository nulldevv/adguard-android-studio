package io.sentry.android.core;

import android.app.Activity;
import io.sentry.Attachment;
import io.sentry.EventProcessor;
import io.sentry.Hint;
import io.sentry.SentryEvent;
import io.sentry.SentryLevel;
import io.sentry.android.core.internal.util.AndroidCurrentDateProvider;
import io.sentry.android.core.internal.util.Debouncer;
import io.sentry.android.core.internal.util.ScreenshotUtils;
import io.sentry.protocol.SentryTransaction;
import io.sentry.util.HintUtils;
import io.sentry.util.IntegrationUtils;
import io.sentry.util.Objects;

/* JADX INFO: loaded from: classes3.dex */
public final class ScreenshotEventProcessor implements EventProcessor {

    /* JADX INFO: renamed from: e */
    public final SentryAndroidOptions f34395e;

    /* JADX INFO: renamed from: i */
    public final BuildInfoProvider f34396i;

    /* JADX INFO: renamed from: j */
    public final Debouncer f34397j = new Debouncer(AndroidCurrentDateProvider.m30990b(), 2000, 3);

    public ScreenshotEventProcessor(SentryAndroidOptions sentryAndroidOptions, BuildInfoProvider buildInfoProvider) {
        this.f34395e = (SentryAndroidOptions) Objects.m32754c(sentryAndroidOptions, "SentryAndroidOptions is required");
        this.f34396i = (BuildInfoProvider) Objects.m32754c(buildInfoProvider, "BuildInfoProvider is required");
        if (sentryAndroidOptions.isAttachScreenshot()) {
            IntegrationUtils.m32738a("Screenshot");
        }
    }

    @Override // io.sentry.EventProcessor
    /* JADX INFO: renamed from: i */
    public SentryEvent mo30744i(SentryEvent sentryEvent, Hint hint) {
        byte[] bArrM31021f;
        if (!sentryEvent.m30605y0()) {
            return sentryEvent;
        }
        if (!this.f34395e.isAttachScreenshot()) {
            this.f34395e.getLogger().mo30037c(SentryLevel.DEBUG, "attachScreenshot is disabled.", new Object[0]);
            return sentryEvent;
        }
        Activity activityM30845b = CurrentActivityHolder.m30843c().m30845b();
        if (activityM30845b != null && !HintUtils.m32725i(hint)) {
            boolean zM31001a = this.f34397j.m31001a();
            this.f34395e.getBeforeScreenshotCaptureCallback();
            if (zM31001a || (bArrM31021f = ScreenshotUtils.m31021f(activityM30845b, this.f34395e.getMainThreadChecker(), this.f34395e.getLogger(), this.f34396i)) == null) {
                return sentryEvent;
            }
            hint.m30060m(Attachment.m31528a(bArrM31021f));
            hint.m30058k("android:activity", activityM30845b);
        }
        return sentryEvent;
    }

    @Override // io.sentry.EventProcessor
    /* JADX INFO: renamed from: n */
    public SentryTransaction mo30749n(SentryTransaction sentryTransaction, Hint hint) {
        return sentryTransaction;
    }
}
