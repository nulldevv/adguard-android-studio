package p472s2;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.p562lifecycle.LifecycleOwner;
import p094J3.EventRefPage;
import p126M5.TelemetryViewModel;
import p255Z4.NavigationFragment;
import p315e.C7991g;
import p407m3.Bus;
import p544z.EventRefererPage;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: s2.y, reason: use source file name */
/* JADX INFO: compiled from: WatchVideosAdFreeStoryFragment.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J+\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\f\u0010\rR\u001a\u0010\u0013\u001a\u00020\u000e8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0014"}, m34209d2 = {"Ls2/y;", "LZ4/k;", "Ls2/t;", "<init>", "()V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "Lz/e;", "j", "Lz/e;", "w", "()Lz/e;", "page", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class WatchVideosAdFreeStoryFragment extends NavigationFragment implements StoryPage {

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final EventRefererPage page = EventRefererPage.WatchVideosAdFreeStory;

    @Override // com.adguard.mobile.multikit.common.telemetry.TelemetryTrackingAssistant
    /* JADX INFO: renamed from: b */
    public void mo9432b(LifecycleOwner lifecycleOwner, Bus bus, EventRefPage eventRefPage) {
        StoryPage.a.m37933c(this, lifecycleOwner, bus, eventRefPage);
    }

    @Override // com.adguard.mobile.multikit.common.telemetry.TelemetryTrackingAssistant
    /* JADX INFO: renamed from: c */
    public EventRefPage mo9433c() {
        return StoryPage.a.m37931a(this);
    }

    @Override // com.adguard.mobile.multikit.common.telemetry.TelemetryTrackingAssistant
    /* JADX INFO: renamed from: i */
    public void mo9434i(TelemetryViewModel telemetryViewModel, EventRefPage eventRefPage) {
        StoryPage.a.m37932b(this, telemetryViewModel, eventRefPage);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics3.m34267g(inflater, "inflater");
        View viewInflate = inflater.inflate(C7991g.f28423s2, container, false);
        Intrinsics3.m34266f(viewInflate, "inflate(...)");
        return viewInflate;
    }

    @Override // p472s2.StoryPage
    /* JADX INFO: renamed from: w, reason: from getter and merged with bridge method [inline-methods] */
    public EventRefererPage mo37895d() {
        return this.page;
    }
}
