package p292c5;

import p310d5.StoryViewerDataSource;
import p310d5.StoryViewerObserver;
import p321e5.StoryViewerConfig;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: c5.r, reason: use source file name */
/* JADX INFO: compiled from: StoryViewerIntegration.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\f\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0011\u001a\u0004\b\n\u0010\u0012¨\u0006\u0013"}, m34209d2 = {"Lc5/r;", "", "Ld5/c;", "dataSource", "Ld5/d;", "observer", "Le5/d;", "config", "<init>", "(Ld5/c;Ld5/d;Le5/d;)V", "a", "Ld5/c;", "b", "()Ld5/c;", "Ld5/d;", "c", "()Ld5/d;", "Le5/d;", "()Le5/d;", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class StoryViewerIntegration {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final StoryViewerDataSource dataSource;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final StoryViewerObserver observer;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final StoryViewerConfig config;

    public StoryViewerIntegration(StoryViewerDataSource dataSource, StoryViewerObserver storyViewerObserver, StoryViewerConfig config) {
        Intrinsics3.m34267g(dataSource, "dataSource");
        Intrinsics3.m34267g(config, "config");
        this.dataSource = dataSource;
        this.observer = storyViewerObserver;
        this.config = config;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final StoryViewerConfig getConfig() {
        return this.config;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final StoryViewerDataSource getDataSource() {
        return this.dataSource;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final StoryViewerObserver getObserver() {
        return this.observer;
    }

    public /* synthetic */ StoryViewerIntegration(StoryViewerDataSource storyViewerDataSource, StoryViewerObserver storyViewerObserver, StoryViewerConfig storyViewerConfig, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(storyViewerDataSource, (i10 & 2) != 0 ? null : storyViewerObserver, (i10 & 4) != 0 ? new StoryViewerConfig(0L, false, 3, null) : storyViewerConfig);
    }
}
