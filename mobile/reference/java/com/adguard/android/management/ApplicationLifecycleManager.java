package com.adguard.android.management;

import androidx.p562lifecycle.Lifecycle;
import androidx.p562lifecycle.LifecycleObserver;
import androidx.p562lifecycle.OnLifecycleEvent;
import androidx.p562lifecycle.ProcessLifecycleOwner;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import p323e7.Unit;
import p407m3.Bus;
import p407m3.SerialWorkExecutor2;
import p407m3.Threading;
import p488t7.InterfaceC10177a;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: compiled from: ApplicationLifecycleManager.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\t\u0018\u00002\u00020\u0001:\u0001\u0016B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0007¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0007¢\u0006\u0004\b\u000b\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR*\u0010\u0018\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00108F@BX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, m34209d2 = {"Lcom/adguard/android/management/ApplicationLifecycleManager;", "Landroidx/lifecycle/LifecycleObserver;", "Lm3/e;", "bus", "Lm3/N;", "threading", "<init>", "(Lm3/e;Lm3/N;)V", "Le7/E;", "onStop", "()V", "onStart", "e", "Lm3/e;", IntegerTokenConverter.CONVERTER_KEY, "Lm3/N;", "", "value", "j", "Z", "a", "()Z", "b", "(Z)V", "foreground", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class ApplicationLifecycleManager implements LifecycleObserver {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final Bus bus;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final Threading threading;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public boolean foreground;

    /* JADX INFO: renamed from: com.adguard.android.management.ApplicationLifecycleManager$a */
    /* JADX INFO: compiled from: ApplicationLifecycleManager.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4368a extends Lambda implements InterfaceC10177a<Unit> {
        public C4368a() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            ProcessLifecycleOwner.INSTANCE.get().getLifecycle().addObserver(ApplicationLifecycleManager.this);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.management.ApplicationLifecycleManager$b */
    /* JADX INFO: compiled from: ApplicationLifecycleManager.kt */
    @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b¨\u0006\t"}, m34209d2 = {"Lcom/adguard/android/management/ApplicationLifecycleManager$b;", "", "", "inForeground", "<init>", "(Z)V", "a", "Z", "()Z", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class C4369b {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final boolean inForeground;

        public C4369b(boolean z9) {
            this.inForeground = z9;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final boolean getInForeground() {
            return this.inForeground;
        }
    }

    public ApplicationLifecycleManager(Bus bus, Threading threading) {
        Intrinsics3.m34267g(bus, "bus");
        Intrinsics3.m34267g(threading, "threading");
        this.bus = bus;
        this.threading = threading;
        SerialWorkExecutor2.m34952a(threading.mo34953a(), new C4368a());
    }

    /* JADX INFO: renamed from: a */
    public final boolean m16439a() {
        boolean z9;
        synchronized (this) {
            z9 = this.foreground;
        }
        return z9;
    }

    /* JADX INFO: renamed from: b */
    public final void m16440b(boolean z9) {
        synchronized (this) {
            this.foreground = z9;
            this.bus.mo35001a(Reflection.m34216b(C4369b.class), new C4369b(z9));
            Unit unit = Unit.f31232a;
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_START)
    public final void onStart() {
        m16440b(true);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_STOP)
    public final void onStop() {
        m16440b(false);
    }
}
