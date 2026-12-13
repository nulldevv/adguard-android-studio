package androidx.startup;

import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import io.sentry.android.core.SentryLogcatAdapter;

/* JADX INFO: loaded from: classes.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY})
public final class StartupLogger {
    static final boolean DEBUG = false;
    private static final String TAG = "StartupLogger";

    private StartupLogger() {
    }

    /* JADX INFO: renamed from: e */
    public static void m15169e(@NonNull String str, @Nullable Throwable th) {
        SentryLogcatAdapter.m31126e(TAG, str, th);
    }

    /* JADX INFO: renamed from: i */
    public static void m15170i(@NonNull String str) {
        Log.i(TAG, str);
    }

    /* JADX INFO: renamed from: w */
    public static void m15171w(@NonNull String str) {
        SentryLogcatAdapter.m31127f(TAG, str);
    }
}
