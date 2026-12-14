package androidx.lifecycle;

/** RepeatOnLifecycle.kt */
final class RepeatOnLifecycleKt$repeatOnLifecycle$3$1$1$1 implements androidx.lifecycle.LifecycleEventObserver {
    final P8.G $$this$coroutineScope;
    final kotlin.jvm.functions.Function2 $block;
    final androidx.lifecycle.Lifecycle$Event $cancelWorkEvent;
    final P8.l $cont;
    final kotlin.jvm.internal.G $launchedJob;
    final Y8.a $mutex;
    final androidx.lifecycle.Lifecycle$Event $startWorkEvent;

    public RepeatOnLifecycleKt$repeatOnLifecycle$3$1$1$1(androidx.lifecycle.Lifecycle$Event event, kotlin.jvm.internal.G item, P8.G item2, androidx.lifecycle.Lifecycle$Event event2, P8.l item3, Y8.a item4, kotlin.jvm.functions.Function2 function2) {
        this.$startWorkEvent = event;
        this.$launchedJob = item;
        this.$$this$coroutineScope = item2;
        this.$cancelWorkEvent = event2;
        this.$cont = item3;
        this.$mutex = item4;
        this.$block = function2;
    }

    public final void onStateChanged(androidx.lifecycle.LifecycleOwner lifecycleOwner, androidx.lifecycle.Lifecycle$Event event) {
        kotlin.jvm.internal.p.g((Object) lifecycleOwner, "<anonymous parameter 0>");
        kotlin.jvm.internal.p.g((Object) event, "event");
        androidx.lifecycle.Lifecycle$Event event2 = this.$startWorkEvent;
        if (event != event2) {
            androidx.lifecycle.Lifecycle$Event event3 = this.$cancelWorkEvent;
            if (event != event3) {
                androidx.lifecycle.Lifecycle$Event event4 = androidx.lifecycle.Lifecycle$Event.ON_DESTROY;
                if (event != event4) {
                    return;
                }
                P8.l item = this.$cont;
                e7.o$a item2 = e7.o.e;
                e7.E item3 = e7.E.a;
                Object object = e7.o.a((Object) item3);
                ((j7.d) item).resumeWith(object);
                return;
            }
            kotlin.jvm.internal.G item4 = this.$launchedJob;
            Object object2 = item4.e;
            P8.n0 item5 = (P8.n0) object2;
            if (item5 == null) {
                kotlin.jvm.internal.G item6 = this.$launchedJob;
                item6.e = null;
                androidx.lifecycle.Lifecycle$Event event5 = androidx.lifecycle.Lifecycle$Event.ON_DESTROY;
                if (event != event5) {
                    return;
                }
                P8.l item7 = this.$cont;
                e7.o$a item8 = e7.o.e;
                e7.E item9 = e7.E.a;
                Object object3 = e7.o.a((Object) item9);
                ((j7.d) item7).resumeWith(object3);
                return;
            }
            P8.n0$a.a(item5, (java.util.concurrent.CancellationException) null, 1, (Object) null);
            kotlin.jvm.internal.G item10 = this.$launchedJob;
            item10.e = null;
            androidx.lifecycle.Lifecycle$Event event6 = androidx.lifecycle.Lifecycle$Event.ON_DESTROY;
            if (event != event6) {
                return;
            }
            P8.l item11 = this.$cont;
            e7.o$a item12 = e7.o.e;
            e7.E item13 = e7.E.a;
            Object object4 = e7.o.a((Object) item13);
            ((j7.d) item11).resumeWith(object4);
            return;
        }
        kotlin.jvm.internal.G item14 = this.$launchedJob;
        P8.G item15 = this.$$this$coroutineScope;
        Y8.a item16 = this.$mutex;
        kotlin.jvm.functions.Function2 function2 = this.$block;
        androidx.lifecycle.RepeatOnLifecycleKt$repeatOnLifecycle$3$1$1$1$1 item17 = new androidx.lifecycle.RepeatOnLifecycleKt$repeatOnLifecycle$3$1$1$1$1(item16, function2, (j7.d) null);
        P8.n0 item18 = P8.g.b(item15, (j7.g) null, (P8.I) null, (kotlin.jvm.functions.Function2) item17, 3, (Object) null);
        item14.e = item18;
    }
}
