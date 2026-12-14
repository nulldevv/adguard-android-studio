package Z3;

/** StoryViewerViewModel.kt */
public final class o extends androidx.lifecycle.ViewModel {
    public final b4.b a;
    public final Z3.g b;

    public o(Z3.n integration, Z3.j scheduler, B6.a timeProvider) {
        super();
        kotlin.jvm.internal.p.f((Object) integration, "integration");
        kotlin.jvm.internal.p.f((Object) scheduler, "scheduler");
        kotlin.jvm.internal.p.f((Object) timeProvider, "timeProvider");
        b4.b item = integration.a();
        this.a = item;
        integration.b();
        integration.c();
        b4.b item2 = integration.a();
        Z3.a item3 = new Z3.a((a4.b) null, (a4.c) null, item2, scheduler, timeProvider);
        this.b = item3;
    }

    public void onCleared() {
        Z3.g item = this.b;
        a4.a item2 = a4.a.HostRequest;
        item.a(item2);
    }
}
