package p292c5;

import androidx.p562lifecycle.ViewModel;
import com.adguard.mobile.multikit.common.p300ui.stories.DefaultStoriesPlayer;
import p310d5.StoryViewerCloseReason;
import p321e5.StoryViewerConfig;
import p488t7.InterfaceC10177a;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: c5.s, reason: use source file name */
/* JADX INFO: compiled from: StoryViewerViewModel.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\f\u0010\rR\u0017\u0010\u0012\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000f\u0010\u0011R\u0017\u0010\u0017\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\u0016¨\u0006\u0018"}, m34209d2 = {"Lc5/s;", "Landroidx/lifecycle/ViewModel;", "Lc5/r;", "integration", "Lc5/o;", "scheduler", "Lkotlin/Function0;", "", "timeProvider", "<init>", "(Lc5/r;Lc5/o;Lt7/a;)V", "Le7/E;", "onCleared", "()V", "Le5/d;", "a", "Le5/d;", "()Le5/d;", "config", "Lc5/h;", "b", "Lc5/h;", "()Lc5/h;", "player", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class StoryViewerViewModel extends ViewModel {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final StoryViewerConfig config;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final StoriesPlayer player;

    public StoryViewerViewModel(StoryViewerIntegration integration, StoryPlaybackScheduler scheduler, InterfaceC10177a<Long> timeProvider) {
        Intrinsics3.m34267g(integration, "integration");
        Intrinsics3.m34267g(scheduler, "scheduler");
        Intrinsics3.m34267g(timeProvider, "timeProvider");
        this.config = integration.getConfig();
        this.player = new DefaultStoriesPlayer(integration.getDataSource(), integration.getObserver(), integration.getConfig(), scheduler, timeProvider);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final StoryViewerConfig getConfig() {
        return this.config;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final StoriesPlayer getPlayer() {
        return this.player;
    }

    @Override // androidx.p562lifecycle.ViewModel
    public void onCleared() {
        this.player.mo16182i(StoryViewerCloseReason.HostRequest);
    }
}
