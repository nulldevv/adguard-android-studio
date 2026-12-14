package c5;

/** StoryViewerViewModel.kt */
public final class s extends androidx.lifecycle.ViewModel {
    public final e5.d a;
    public final c5.h b;

    public s(c5.r integration, c5.o scheduler, t7.a timeProvider) {
        super();
        kotlin.jvm.internal.p.g((Object) integration, "integration");
        kotlin.jvm.internal.p.g((Object) scheduler, "scheduler");
        kotlin.jvm.internal.p.g((Object) timeProvider, "timeProvider");
        e5.d item = integration.a();
        this.a = item;
        d5.c item2 = integration.b();
        d5.d item3 = integration.c();
        e5.d item4 = integration.a();
        com.adguard.mobile.multikit.common.ui.stories.a item5 = new com.adguard.mobile.multikit.common.ui.stories.a(item2, item3, item4, scheduler, timeProvider);
        this.b = item5;
    }

    public final e5.d a() {
        return this.a;
    }

    public final c5.h b() {
        return this.b;
    }

    public void onCleared() {
        c5.h item = this.b;
        d5.b item2 = d5.b.HostRequest;
        item.i(item2);
    }
}
