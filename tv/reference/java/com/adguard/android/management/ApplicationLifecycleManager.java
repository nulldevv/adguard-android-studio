package com.adguard.android.management;

import androidx.p516lifecycle.Lifecycle;
import androidx.p516lifecycle.LifecycleObserver;
import androidx.p516lifecycle.OnLifecycleEvent;
import androidx.p516lifecycle.ProcessLifecycleOwner;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import p016B6.InterfaceC0107a;
import p376m6.Unit;
import p402p2.Bus;
import p402p2.SerialWorkExecutor2;
import p402p2.Threading;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;
import p522kotlin.jvm.internal.Reflection;

/* JADX INFO: compiled from: ApplicationLifecycleManager.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\t\u0018\u00002\u00020\u0001:\u0001\u0016B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0007¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0007¢\u0006\u0004\b\u000b\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR*\u0010\u0018\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00108F@BX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, m19802d2 = {"Lcom/adguard/android/management/ApplicationLifecycleManager;", "Landroidx/lifecycle/LifecycleObserver;", "Lp2/e;", "bus", "Lp2/M;", "threading", "<init>", "(Lp2/e;Lp2/M;)V", "Lm6/E;", "onStop", "()V", "onStart", "e", "Lp2/e;", IntegerTokenConverter.CONVERTER_KEY, "Lp2/M;", "", "value", "j", "Z", "a", "()Z", "b", "(Z)V", "foreground", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class ApplicationLifecycleManager implements LifecycleObserver {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final Bus bus;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final Threading threading;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public boolean foreground;

    /* JADX INFO: renamed from: com.adguard.android.management.ApplicationLifecycleManager$a */
    /* JADX INFO: compiled from: ApplicationLifecycleManager.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C3554a extends Lambda implements InterfaceC0107a<Unit> {
        public C3554a() {
            super(0);
        }

        @Override // p016B6.InterfaceC0107a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            ProcessLifecycleOwner.INSTANCE.get().getLifecycle().addObserver(ApplicationLifecycleManager.this);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.management.ApplicationLifecycleManager$b */
    /* JADX INFO: compiled from: ApplicationLifecycleManager.kt */
    @Metadata(m19801d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b¨\u0006\t"}, m19802d2 = {"Lcom/adguard/android/management/ApplicationLifecycleManager$b;", "", "", "inForeground", "<init>", "(Z)V", "a", "Z", "()Z", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class C3555b {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final boolean inForeground;

        public C3555b(boolean z9) {
            this.inForeground = z9;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final boolean getInForeground() {
            return this.inForeground;
        }
    }

    public ApplicationLifecycleManager(Bus bus, Threading threading) {
        Intrinsics.m19859f(bus, "bus");
        Intrinsics.m19859f(threading, "threading");
        this.bus = bus;
        this.threading = threading;
        SerialWorkExecutor2.m22971a(threading.mo22972a(), new C3554a());
    }

    /* JADX INFO: renamed from: a */
    public final boolean m10453a() {
        boolean z9;
        synchronized (this) {
            z9 = this.foreground;
        }
        return z9;
    }

    /* JADX INFO: renamed from: b */
    public final void m10454b(boolean z9) {
        synchronized (this) {
            this.foreground = z9;
            this.bus.mo23020b(Reflection.m19809b(C3555b.class), new C3555b(z9));
            Unit unit = Unit.f18551a;
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_START)
    public final void onStart() {
        m10454b(true);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_STOP)
    public final void onStop() {
        m10454b(false);
    }
}
