package com.adguard.mobile.multikit.common.ui.extension;

/** LifecycleOwnerExtensions.kt */
final class OwnerConnector extends E2.b implements androidx.lifecycle.LifecycleEventObserver {
    public OwnerConnector() {
        super();
    }

    public final E2.d b(androidx.lifecycle.Lifecycle$Event event) {
        int[] array = com.adguard.mobile.multikit.common.ui.extension.OwnerConnector$a.a;
        int value = ((Enum) event).ordinal();
        int value2 = array[value];
        switch (value2) {
            case 1:
            {
                return E2.d.Resumed;
            }
            case 2:
            {
                E2.d item = E2.d.Destroyed;
                return item;
            }
            case 3:
            {
                E2.d item2 = E2.d.Paused;
                return item2;
            }
            case 4:
            {
                return null;
            }
            case 5:
            {
                E2.d item3 = E2.d.Paused;
                return item3;
            }
            case 6:
            {
                E2.d item4 = E2.d.Created;
                return item4;
            }
            case 7:
            {
                E2.d item5 = E2.d.Resumed;
                return item5;
            }
        }
        m6.l item6 = new m6.l();
        throw item6;
    }

    public void onStateChanged(androidx.lifecycle.LifecycleOwner source, androidx.lifecycle.Lifecycle$Event event) {
        kotlin.jvm.internal.p.f((Object) source, "source");
        kotlin.jvm.internal.p.f((Object) event, "event");
        E2.d item = this.b(event);
        if (item != null) {
            androidx.lifecycle.Lifecycle$Event event2 = androidx.lifecycle.Lifecycle$Event.ON_DESTROY;
            if (event != event2) {
                this.a((E2.c) item);
                return;
            }
            androidx.lifecycle.Lifecycle lifecycle = source.getLifecycle();
            lifecycle.removeObserver((androidx.lifecycle.LifecycleObserver) this);
            this.a((E2.c) item);
            return;
        }
    }
}
