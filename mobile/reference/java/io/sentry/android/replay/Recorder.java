package io.sentry.android.replay;

import java.io.Closeable;
import p568kotlin.Metadata;

/* JADX INFO: renamed from: io.sentry.android.replay.f, reason: use source file name */
/* JADX INFO: compiled from: Recorder.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0004H&¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0004H&¢\u0006\u0004\b\t\u0010\bJ\u000f\u0010\n\u001a\u00020\u0004H&¢\u0006\u0004\b\n\u0010\b¨\u0006\u000b"}, m34209d2 = {"Lio/sentry/android/replay/f;", "Ljava/io/Closeable;", "Lio/sentry/android/replay/s;", "recorderConfig", "Le7/E;", "n0", "(Lio/sentry/android/replay/s;)V", "c", "()V", "a", "stop", "sentry-android-replay_release"}, m34210k = 1, m34211mv = {1, 8, 0})
public interface Recorder extends Closeable {
    /* JADX INFO: renamed from: a */
    void mo31309a();

    /* JADX INFO: renamed from: c */
    void mo31310c();

    /* JADX INFO: renamed from: n0 */
    void mo31311n0(ScreenshotRecorderConfig recorderConfig);

    void stop();
}
