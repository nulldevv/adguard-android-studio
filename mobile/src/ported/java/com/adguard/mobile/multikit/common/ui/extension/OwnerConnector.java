package com.adguard.mobile.multikit.common.ui.extension;

/** LifecycleOwnerExtensions.kt */
final class OwnerConnector extends B3.b implements androidx.lifecycle.LifecycleEventObserver {
    public OwnerConnector() {
        super();
    }

    public final B3.d e(androidx.lifecycle.Lifecycle$Event event) {
        int[] array = com.adguard.mobile.multikit.common.ui.extension.OwnerConnector$a.a;
        int value = ((Enum) event).ordinal();
        int value2 = array[value];
        switch (value2) {
            case 1:
            {
                return B3.d.Resumed;
            }
            case 2:
            {
                B3.d item = B3.d.Destroyed;
                return item;
            }
            case 3:
            {
                B3.d item2 = B3.d.Paused;
                return item2;
            }
            case 4:
            {
                return null;
            }
            case 5:
            {
                B3.d item3 = B3.d.Paused;
                return item3;
            }
            case 6:
            {
                B3.d item4 = B3.d.Created;
                return item4;
            }
            case 7:
            {
                B3.d item5 = B3.d.Resumed;
                return item5;
            }
        }
        e7.l item6 = new e7.l();
        throw item6;
    }

    public void onStateChanged(androidx.lifecycle.LifecycleOwner source, androidx.lifecycle.Lifecycle$Event event) {
        kotlin.jvm.internal.p.g((Object) source, "source");
        kotlin.jvm.internal.p.g((Object) event, "event");
        B3.d item = this.e(event);
        if (item != null) {
            androidx.lifecycle.Lifecycle$Event event2 = androidx.lifecycle.Lifecycle$Event.ON_DESTROY;
            if (event != event2) {
                this.c((B3.c) item);
                return;
            }
            androidx.lifecycle.Lifecycle lifecycle = source.getLifecycle();
            lifecycle.removeObserver((androidx.lifecycle.LifecycleObserver) this);
            this.c((B3.c) item);
            return;
        }
    }
}
