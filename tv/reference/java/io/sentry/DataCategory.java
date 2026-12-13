package io.sentry;

import androidx.core.os.EnvironmentCompat;

/* JADX INFO: renamed from: io.sentry.i, reason: use source file name */
/* JADX INFO: compiled from: DataCategory.java */
/* JADX INFO: loaded from: classes2.dex */
public enum DataCategory {
    All("__all__"),
    Default("default"),
    Error("error"),
    Session("session"),
    Attachment("attachment"),
    Monitor("monitor"),
    Profile("profile"),
    MetricBucket("metric_bucket"),
    Transaction("transaction"),
    Replay("replay"),
    Span("span"),
    Security("security"),
    UserReport("user_report"),
    Unknown(EnvironmentCompat.MEDIA_UNKNOWN);

    private final String category;

    DataCategory(String str) {
        this.category = str;
    }

    public String getCategory() {
        return this.category;
    }
}
