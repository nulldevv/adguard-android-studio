package p229Z3;

import androidx.p516lifecycle.ViewModel;
import p016B6.InterfaceC0107a;
import p239a4.StoryViewerCloseReason;
import p253b4.StoryViewerConfig;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: Z3.o, reason: use source file name */
/* JADX INFO: compiled from: StoryViewerViewModel.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\f\u0010\rR\u0017\u0010\u0013\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0019\u001a\u00020\u00148\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u001a"}, m19802d2 = {"LZ3/o;", "Landroidx/lifecycle/ViewModel;", "LZ3/n;", "integration", "LZ3/j;", "scheduler", "Lkotlin/Function0;", "", "timeProvider", "<init>", "(LZ3/n;LZ3/j;LB6/a;)V", "Lm6/E;", "onCleared", "()V", "Lb4/b;", "a", "Lb4/b;", "getConfig", "()Lb4/b;", "config", "LZ3/g;", "b", "LZ3/g;", "getPlayer", "()LZ3/g;", "player", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class StoryViewerViewModel extends ViewModel {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final StoryViewerConfig config;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final StoriesPlayer player;

    public StoryViewerViewModel(StoryViewerIntegration integration, StoryPlaybackScheduler scheduler, InterfaceC0107a<Long> timeProvider) {
        Intrinsics.m19859f(integration, "integration");
        Intrinsics.m19859f(scheduler, "scheduler");
        Intrinsics.m19859f(timeProvider, "timeProvider");
        this.config = integration.getConfig();
        integration.m8448b();
        integration.m8449c();
        this.player = new DefaultStoriesPlayer(null, null, integration.getConfig(), scheduler, timeProvider);
    }

    @Override // androidx.p516lifecycle.ViewModel
    public void onCleared() {
        this.player.mo8436a(StoryViewerCloseReason.HostRequest);
    }
}
