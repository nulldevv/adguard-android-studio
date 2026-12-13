package p126M5;

import p094J3.EventEntity2;
import p094J3.EventName;
import p094J3.EventPageView2;
import p094J3.EventRefPage;
import p094J3.EventsManager;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: M5.a, reason: use source file name */
/* JADX INFO: compiled from: TelemetryViewModel.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0016\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u000e\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0010¨\u0006\u0011"}, m34209d2 = {"LM5/a;", "LM5/c;", "LJ3/t;", "eventsManager", "<init>", "(LJ3/t;)V", "LJ3/g;", "eventName", "LJ3/k;", "refPage", "Le7/E;", "a", "(LJ3/g;LJ3/k;)V", "page", "b", "(LJ3/k;LJ3/k;)V", "LJ3/t;", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public class TelemetryViewModel extends C1230c {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final EventsManager eventsManager;

    public TelemetryViewModel(EventsManager eventsManager) {
        Intrinsics3.m34267g(eventsManager, "eventsManager");
        this.eventsManager = eventsManager;
    }

    /* JADX INFO: renamed from: a */
    public final void m7880a(EventName eventName, EventRefPage refPage) {
        Intrinsics3.m34267g(eventName, "eventName");
        this.eventsManager.mo6794c(new EventEntity2(eventName.getEventName(), refPage != null ? refPage.getTitle() : null));
    }

    /* JADX INFO: renamed from: b */
    public final void m7881b(EventRefPage page, EventRefPage refPage) {
        Intrinsics3.m34267g(page, "page");
        this.eventsManager.mo6793b(new EventPageView2(page.getTitle(), refPage != null ? refPage.getTitle() : null));
    }
}
