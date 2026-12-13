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

/* JADX INFO: loaded from: classes2.dex */
public final class ScreenshotEventProcessor implements EventProcessor {

    /* JADX INFO: renamed from: e */
    public final SentryAndroidOptions f14543e;

    /* JADX INFO: renamed from: i */
    public final BuildInfoProvider f14544i;

    /* JADX INFO: renamed from: j */
    public final Debouncer f14545j = new Debouncer(AndroidCurrentDateProvider.m16810b(), 2000, 3);

    public ScreenshotEventProcessor(SentryAndroidOptions sentryAndroidOptions, BuildInfoProvider buildInfoProvider) {
        this.f14543e = (SentryAndroidOptions) Objects.m18574c(sentryAndroidOptions, "SentryAndroidOptions is required");
        this.f14544i = (BuildInfoProvider) Objects.m18574c(buildInfoProvider, "BuildInfoProvider is required");
        if (sentryAndroidOptions.isAttachScreenshot()) {
            IntegrationUtils.m18558a("Screenshot");
        }
    }

    @Override // io.sentry.EventProcessor
    /* JADX INFO: renamed from: i */
    public SentryEvent mo16564i(SentryEvent sentryEvent, Hint hint) {
        byte[] bArrM16841f;
        if (!sentryEvent.m16425y0()) {
            return sentryEvent;
        }
        if (!this.f14543e.isAttachScreenshot()) {
            this.f14543e.getLogger().mo15857c(SentryLevel.DEBUG, "attachScreenshot is disabled.", new Object[0]);
            return sentryEvent;
        }
        Activity activityM16665b = CurrentActivityHolder.m16663c().m16665b();
        if (activityM16665b != null && !HintUtils.m18545i(hint)) {
            boolean zM16821a = this.f14545j.m16821a();
            this.f14543e.getBeforeScreenshotCaptureCallback();
            if (zM16821a || (bArrM16841f = ScreenshotUtils.m16841f(activityM16665b, this.f14543e.getMainThreadChecker(), this.f14543e.getLogger(), this.f14544i)) == null) {
                return sentryEvent;
            }
            hint.m15880m(Attachment.m17348a(bArrM16841f));
            hint.m15878k("android:activity", activityM16665b);
        }
        return sentryEvent;
    }

    @Override // io.sentry.EventProcessor
    /* JADX INFO: renamed from: m */
    public SentryTransaction mo16568m(SentryTransaction sentryTransaction, Hint hint) {
        return sentryTransaction;
    }
}
