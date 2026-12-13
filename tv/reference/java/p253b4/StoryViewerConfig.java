package p253b4;

import android.os.Build;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: renamed from: b4.b, reason: use source file name and from toString */
/* JADX INFO: compiled from: StoryViewerConfig.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000e\b\u0086\b\u0018\u0000 \u00182\u00020\u0001:\u0001\u0011B\u001b\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u000f\u001a\u00020\u00042\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, m19802d2 = {"Lb4/b;", "", "", "pageDurationMs", "", "hostDecorFitsSystemWindows", "<init>", "(JZ)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "J", "()J", "b", "Z", "getHostDecorFitsSystemWindows", "()Z", "c", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public final /* data */ class StoryViewerConfig {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public final long pageDurationMs;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public final boolean hostDecorFitsSystemWindows;

    public StoryViewerConfig() {
        this(0L, false, 3, null);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final long getPageDurationMs() {
        return this.pageDurationMs;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof StoryViewerConfig)) {
            return false;
        }
        StoryViewerConfig storyViewerConfig = (StoryViewerConfig) other;
        return this.pageDurationMs == storyViewerConfig.pageDurationMs && this.hostDecorFitsSystemWindows == storyViewerConfig.hostDecorFitsSystemWindows;
    }

    public int hashCode() {
        return (Long.hashCode(this.pageDurationMs) * 31) + Boolean.hashCode(this.hostDecorFitsSystemWindows);
    }

    public String toString() {
        return "StoryViewerConfig(pageDurationMs=" + this.pageDurationMs + ", hostDecorFitsSystemWindows=" + this.hostDecorFitsSystemWindows + ")";
    }

    public StoryViewerConfig(long j9, boolean z9) {
        this.pageDurationMs = j9;
        this.hostDecorFitsSystemWindows = z9;
    }

    public /* synthetic */ StoryViewerConfig(long j9, boolean z9, int i9, DefaultConstructorMarker defaultConstructorMarker) {
        this((i9 & 1) != 0 ? 15000L : j9, (i9 & 2) != 0 ? Build.VERSION.SDK_INT < 35 : z9);
    }
}
