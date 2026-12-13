package com.adguard.mobile.multikit.common.p300ui.dsl.recycler.lifecycle;

import androidx.core.app.NotificationCompat;
import androidx.p562lifecycle.Lifecycle;
import androidx.p562lifecycle.LifecycleObserver;
import androidx.p562lifecycle.LifecycleOwner;
import androidx.p562lifecycle.OnLifecycleEvent;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.util.EnumMap;
import java.util.Iterator;
import java.util.List;
import kotlin.AsyncLoggerDecorator;
import kotlin.LoggerFactory;
import p323e7.Unit;
import p334f7.Collections4;
import p334f7._Collections;
import p488t7.InterfaceC10177a;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: compiled from: LifecycleOwnerManager.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000  2\u00020\u0001:\u0001\u0014B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0003¢\u0006\u0004\b\t\u0010\bJ\u000f\u0010\n\u001a\u00020\u0006H\u0003¢\u0006\u0004\b\n\u0010\bJ\u000f\u0010\u000b\u001a\u00020\u0006H\u0003¢\u0006\u0004\b\u000b\u0010\bJ\u000f\u0010\f\u001a\u00020\u0006H\u0003¢\u0006\u0004\b\f\u0010\bJ\u000f\u0010\r\u001a\u00020\u0006H\u0003¢\u0006\u0004\b\r\u0010\bJ\u000f\u0010\u000e\u001a\u00020\u0006H\u0003¢\u0006\u0004\b\u000e\u0010\bJ)\u0010\u0012\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u000f\u0018\u00010\u00112\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00060\u000f¢\u0006\u0004\b\u0012\u0010\u0013J)\u0010\u0014\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u000f\u0018\u00010\u00112\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00060\u000f¢\u0006\u0004\b\u0014\u0010\u0013J3\u0010\u0018\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u000f\u0018\u00010\u00112\u0006\u0010\u0016\u001a\u00020\u00152\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00060\u000fH\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u001a\u0010\u001bR,\u0010\u001f\u001a\u001a\u0012\u0004\u0012\u00020\u0015\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u000f0\u00110\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001e¨\u0006!"}, m34209d2 = {"Lcom/adguard/mobile/multikit/common/ui/dsl/recycler/lifecycle/LifecycleOwnerManager;", "Landroidx/lifecycle/LifecycleObserver;", "Landroidx/lifecycle/LifecycleOwner;", "owner", "<init>", "(Landroidx/lifecycle/LifecycleOwner;)V", "Le7/E;", "onCreate", "()V", "onStart", "onResume", "onPause", "onStop", "onDestroy", "onAny", "Lkotlin/Function0;", "block", "", "b", "(Lt7/a;)Ljava/util/List;", "a", "Landroidx/lifecycle/Lifecycle$Event;", NotificationCompat.CATEGORY_EVENT, "payload", DateTokenConverter.CONVERTER_KEY, "(Landroidx/lifecycle/Lifecycle$Event;Lt7/a;)Ljava/util/List;", "c", "(Landroidx/lifecycle/Lifecycle$Event;)V", "Ljava/util/EnumMap;", "e", "Ljava/util/EnumMap;", "observers", IntegerTokenConverter.CONVERTER_KEY, "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class LifecycleOwnerManager implements LifecycleObserver {

    /* JADX INFO: renamed from: j */
    public static final AsyncLoggerDecorator f25238j = new AsyncLoggerDecorator(LoggerFactory.f756a.m1215b(Reflection.m34216b(LifecycleOwnerManager.class)));

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final EnumMap<Lifecycle.Event, List<InterfaceC10177a<Unit>>> observers;

    public LifecycleOwnerManager(LifecycleOwner owner) {
        Intrinsics3.m34267g(owner, "owner");
        this.observers = new EnumMap<>(Lifecycle.Event.class);
        owner.getLifecycle().addObserver(this);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_ANY)
    private final void onAny() {
        m23960c(Lifecycle.Event.ON_ANY);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_CREATE)
    private final void onCreate() {
        m23960c(Lifecycle.Event.ON_CREATE);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    private final void onDestroy() {
        m23960c(Lifecycle.Event.ON_DESTROY);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
    private final void onPause() {
        m23960c(Lifecycle.Event.ON_PAUSE);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    private final void onResume() {
        m23960c(Lifecycle.Event.ON_RESUME);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_START)
    private final void onStart() {
        m23960c(Lifecycle.Event.ON_START);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_STOP)
    private final void onStop() {
        m23960c(Lifecycle.Event.ON_STOP);
    }

    /* JADX INFO: renamed from: a */
    public final List<InterfaceC10177a<Unit>> m23958a(InterfaceC10177a<Unit> block) {
        Intrinsics3.m34267g(block, "block");
        return m23961d(Lifecycle.Event.ON_PAUSE, block);
    }

    /* JADX INFO: renamed from: b */
    public final List<InterfaceC10177a<Unit>> m23959b(InterfaceC10177a<Unit> block) {
        Intrinsics3.m34267g(block, "block");
        return m23961d(Lifecycle.Event.ON_RESUME, block);
    }

    /* JADX INFO: renamed from: c */
    public final void m23960c(Lifecycle.Event event) {
        synchronized (this.observers) {
            try {
                List<InterfaceC10177a<Unit>> list = this.observers.get(event);
                if (list != null) {
                    Intrinsics3.m34264d(list);
                    List listM28194Z0 = _Collections.m28194Z0(list);
                    if (listM28194Z0 != null) {
                        Iterator it = listM28194Z0.iterator();
                        while (it.hasNext()) {
                            try {
                                ((InterfaceC10177a) it.next()).invoke();
                            } catch (Throwable th) {
                                f25238j.error("The error occurred while invoking a listener for the " + event + " event", th);
                            }
                        }
                    }
                }
                Unit unit = Unit.f31232a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public final List<InterfaceC10177a<Unit>> m23961d(Lifecycle.Event event, InterfaceC10177a<Unit> payload) {
        List<InterfaceC10177a<Unit>> listPut;
        synchronized (this.observers) {
            try {
                listPut = this.observers.get(event);
                if (listPut != null) {
                    listPut.add(payload);
                } else {
                    listPut = this.observers.put(event, Collections4.m28619h(payload));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return listPut;
    }
}
