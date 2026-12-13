package com.adguard.mobile.multikit.common.p274ui.dsl.recycler.lifecycle;

import androidx.core.app.NotificationCompat;
import androidx.p516lifecycle.Lifecycle;
import androidx.p516lifecycle.LifecycleObserver;
import androidx.p516lifecycle.LifecycleOwner;
import androidx.p516lifecycle.OnLifecycleEvent;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.util.EnumMap;
import java.util.Iterator;
import java.util.List;
import p016B6.InterfaceC0107a;
import p376m6.Unit;
import p386n6._Collections;
import p509F2.AsyncLoggerDecorator;
import p509F2.LoggerFactory;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Reflection;

/* JADX INFO: compiled from: LifecycleOwnerManager.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u00192\u00020\u0001:\u0001\u0011B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0003¢\u0006\u0004\b\t\u0010\bJ\u000f\u0010\n\u001a\u00020\u0006H\u0003¢\u0006\u0004\b\n\u0010\bJ\u000f\u0010\u000b\u001a\u00020\u0006H\u0003¢\u0006\u0004\b\u000b\u0010\bJ\u000f\u0010\f\u001a\u00020\u0006H\u0003¢\u0006\u0004\b\f\u0010\bJ\u000f\u0010\r\u001a\u00020\u0006H\u0003¢\u0006\u0004\b\r\u0010\bJ\u000f\u0010\u000e\u001a\u00020\u0006H\u0003¢\u0006\u0004\b\u000e\u0010\bJ\u0017\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012R,\u0010\u0018\u001a\u001a\u0012\u0004\u0012\u00020\u000f\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00150\u00140\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017¨\u0006\u001a"}, m19802d2 = {"Lcom/adguard/mobile/multikit/common/ui/dsl/recycler/lifecycle/LifecycleOwnerManager;", "Landroidx/lifecycle/LifecycleObserver;", "Landroidx/lifecycle/LifecycleOwner;", "owner", "<init>", "(Landroidx/lifecycle/LifecycleOwner;)V", "Lm6/E;", "onCreate", "()V", "onStart", "onResume", "onPause", "onStop", "onDestroy", "onAny", "Landroidx/lifecycle/Lifecycle$Event;", NotificationCompat.CATEGORY_EVENT, "a", "(Landroidx/lifecycle/Lifecycle$Event;)V", "Ljava/util/EnumMap;", "", "Lkotlin/Function0;", "e", "Ljava/util/EnumMap;", "observers", IntegerTokenConverter.CONVERTER_KEY, "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class LifecycleOwnerManager implements LifecycleObserver {

    /* JADX INFO: renamed from: j */
    public static final AsyncLoggerDecorator f10919j = new AsyncLoggerDecorator(LoggerFactory.f1319a.m1582b(Reflection.m19809b(LifecycleOwnerManager.class)));

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final EnumMap<Lifecycle.Event, List<InterfaceC0107a<Unit>>> observers;

    public LifecycleOwnerManager(LifecycleOwner owner) {
        Intrinsics.m19859f(owner, "owner");
        this.observers = new EnumMap<>(Lifecycle.Event.class);
        owner.getLifecycle().addObserver(this);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_ANY)
    private final void onAny() {
        m12023a(Lifecycle.Event.ON_ANY);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_CREATE)
    private final void onCreate() {
        m12023a(Lifecycle.Event.ON_CREATE);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    private final void onDestroy() {
        m12023a(Lifecycle.Event.ON_DESTROY);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
    private final void onPause() {
        m12023a(Lifecycle.Event.ON_PAUSE);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    private final void onResume() {
        m12023a(Lifecycle.Event.ON_RESUME);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_START)
    private final void onStart() {
        m12023a(Lifecycle.Event.ON_START);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_STOP)
    private final void onStop() {
        m12023a(Lifecycle.Event.ON_STOP);
    }

    /* JADX INFO: renamed from: a */
    public final void m12023a(Lifecycle.Event event) {
        synchronized (this.observers) {
            try {
                List<InterfaceC0107a<Unit>> list = this.observers.get(event);
                if (list != null) {
                    Intrinsics.m19856c(list);
                    List listM21902Z0 = _Collections.m21902Z0(list);
                    if (listM21902Z0 != null) {
                        Iterator it = listM21902Z0.iterator();
                        while (it.hasNext()) {
                            try {
                                ((InterfaceC0107a) it.next()).invoke();
                            } catch (Throwable th) {
                                f10919j.error("The error occurred while invoking a listener for the " + event + " event", th);
                            }
                        }
                    }
                }
                Unit unit = Unit.f18551a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
