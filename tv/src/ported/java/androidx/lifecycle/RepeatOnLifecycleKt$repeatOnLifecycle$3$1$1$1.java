package androidx.lifecycle;

/** RepeatOnLifecycle.kt */
final class RepeatOnLifecycleKt$repeatOnLifecycle$3$1$1$1 implements androidx.lifecycle.LifecycleEventObserver {
    final X7.G $$this$coroutineScope;
    final kotlin.jvm.functions.Function2 $block;
    final androidx.lifecycle.Lifecycle$Event $cancelWorkEvent;
    final X7.l $cont;
    final kotlin.jvm.internal.F $launchedJob;
    final g8.a $mutex;
    final androidx.lifecycle.Lifecycle$Event $startWorkEvent;

    public RepeatOnLifecycleKt$repeatOnLifecycle$3$1$1$1(androidx.lifecycle.Lifecycle$Event event, kotlin.jvm.internal.F item, X7.G item2, androidx.lifecycle.Lifecycle$Event event2, X7.l item3, g8.a item4, kotlin.jvm.functions.Function2 function2) {
        this.$startWorkEvent = event;
        this.$launchedJob = item;
        this.$$this$coroutineScope = item2;
        this.$cancelWorkEvent = event2;
        this.$cont = item3;
        this.$mutex = item4;
        this.$block = function2;
    }

    public final void onStateChanged(androidx.lifecycle.LifecycleOwner lifecycleOwner, androidx.lifecycle.Lifecycle$Event event) {
        kotlin.jvm.internal.p.f((Object) lifecycleOwner, "<anonymous parameter 0>");
        kotlin.jvm.internal.p.f((Object) event, "event");
        androidx.lifecycle.Lifecycle$Event event2 = this.$startWorkEvent;
        if (event != event2) {
            androidx.lifecycle.Lifecycle$Event event3 = this.$cancelWorkEvent;
            if (event != event3) {
                androidx.lifecycle.Lifecycle$Event event4 = androidx.lifecycle.Lifecycle$Event.ON_DESTROY;
                if (event != event4) {
                    return;
                }
                X7.l item = this.$cont;
                m6.o$a item2 = m6.o.e;
                m6.E item3 = m6.E.a;
                Object object = m6.o.a((Object) item3);
                ((r6.d) item).resumeWith(object);
                return;
            }
            kotlin.jvm.internal.F item4 = this.$launchedJob;
            Object object2 = item4.e;
            X7.n0 item5 = (X7.n0) object2;
            if (item5 == null) {
                kotlin.jvm.internal.F item6 = this.$launchedJob;
                item6.e = null;
                androidx.lifecycle.Lifecycle$Event event5 = androidx.lifecycle.Lifecycle$Event.ON_DESTROY;
                if (event != event5) {
                    return;
                }
                X7.l item7 = this.$cont;
                m6.o$a item8 = m6.o.e;
                m6.E item9 = m6.E.a;
                Object object3 = m6.o.a((Object) item9);
                ((r6.d) item7).resumeWith(object3);
                return;
            }
            X7.n0$a.a(item5, (java.util.concurrent.CancellationException) null, 1, (Object) null);
            kotlin.jvm.internal.F item10 = this.$launchedJob;
            item10.e = null;
            androidx.lifecycle.Lifecycle$Event event6 = androidx.lifecycle.Lifecycle$Event.ON_DESTROY;
            if (event != event6) {
                return;
            }
            X7.l item11 = this.$cont;
            m6.o$a item12 = m6.o.e;
            m6.E item13 = m6.E.a;
            Object object4 = m6.o.a((Object) item13);
            ((r6.d) item11).resumeWith(object4);
            return;
        }
        kotlin.jvm.internal.F item14 = this.$launchedJob;
        X7.G item15 = this.$$this$coroutineScope;
        g8.a item16 = this.$mutex;
        kotlin.jvm.functions.Function2 function2 = this.$block;
        androidx.lifecycle.RepeatOnLifecycleKt$repeatOnLifecycle$3$1$1$1$1 item17 = new androidx.lifecycle.RepeatOnLifecycleKt$repeatOnLifecycle$3$1$1$1$1(item16, function2, (r6.d) null);
        X7.n0 item18 = X7.g.b(item15, (r6.g) null, (X7.I) null, (kotlin.jvm.functions.Function2) item17, 3, (Object) null);
        item14.e = item18;
    }
}
