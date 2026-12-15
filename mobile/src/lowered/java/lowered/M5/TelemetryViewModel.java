package lowered.M5;

/** TelemetryViewModel.kt (M5.a) */
public final class TelemetryViewModel {
    /** LJ3/t; */
    public Object eventsManager;

    /** <init>(LJ3/t;)V */
    public static void initialize(Object self, Object eventsManager) throws Throwable {
        Object o0 = null;
        o0 = "eventsManager";
        api.kotlin.jvm.internal.Intrinsics.g(eventsManager, o0);
        ((api.M5.ViewModel) self).$init();
        ((api.M5.TelemetryViewModel) self).eventsManager = eventsManager;
        return;
    }

    /** a(LJ3/g;LJ3/k;)V */
    public static void a(Object self, Object eventName, Object refPage) throws Throwable {
        Object o0 = null, o1 = null;
        int iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "eventName";
                    api.kotlin.jvm.internal.Intrinsics.g(eventName, o0);
                    o0 = ((api.M5.TelemetryViewModel) self).eventsManager;
                    o1 = api.J3.EventEntity.$allocate();
                    eventName = ((api.J3.EventName) eventName).getTitle();
                    if (refPage == null) { block = 2; continue; }
                case 1:
                    refPage = ((api.J3.EventRefPage) refPage).getTitle();
                    block = 3; continue;
                case 2:
                    iA2 = 0;
                    refPage = null;
                case 3:
                    ((api.J3.EventEntity) o1).$init(eventName, refPage);
                    ((api.J3.EventsManager) o0).c(o1);
                    return;
            }
        }
    }

    /** b(LJ3/k;LJ3/k;)V */
    public static void b(Object self, Object page, Object refPage) throws Throwable {
        Object o0 = null, o1 = null;
        int iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "page";
                    api.kotlin.jvm.internal.Intrinsics.g(page, o0);
                    o0 = ((api.M5.TelemetryViewModel) self).eventsManager;
                    o1 = api.J3.EventPageView.$allocate();
                    page = ((api.J3.EventRefPage) page).getTitle();
                    if (refPage == null) { block = 2; continue; }
                case 1:
                    refPage = ((api.J3.EventRefPage) refPage).getTitle();
                    block = 3; continue;
                case 2:
                    iA2 = 0;
                    refPage = null;
                case 3:
                    ((api.J3.EventPageView) o1).$init(page, refPage);
                    ((api.J3.EventsManager) o0).b(o1);
                    return;
            }
        }
    }
}
