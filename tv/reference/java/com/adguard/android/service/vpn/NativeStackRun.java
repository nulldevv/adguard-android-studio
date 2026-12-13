package com.adguard.android.service.vpn;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import p016B6.InterfaceC0107a;
import p376m6.Unit;
import p402p2.SerialWorkExecutor;
import p509F2.Logger2;
import p509F2.LoggerFactory;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;
import p522kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: com.adguard.android.service.vpn.a, reason: use source file name */
/* JADX INFO: compiled from: NativeStackRun.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u0000 \u000b2\u00020\u0001:\u0001\u0011B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\u001d\u0010\u000f\u001a\u00020\n2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\n0\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0016\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m19802d2 = {"Lcom/adguard/android/service/vpn/a;", "", "Lp2/K;", "serial", "<init>", "(Lp2/K;)V", "", "timeout", "Ljava/util/concurrent/TimeUnit;", "unit", "Lm6/E;", "c", "(JLjava/util/concurrent/TimeUnit;)V", "Lkotlin/Function0;", "block", DateTokenConverter.CONVERTER_KEY, "(LB6/a;)V", "a", "Lp2/K;", "Ljava/util/concurrent/CountDownLatch;", "b", "Ljava/util/concurrent/CountDownLatch;", "finished", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class NativeStackRun {

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: d */
    public static final Logger2 f9591d = LoggerFactory.f1319a.m1582b(Reflection.m19809b(NativeStackRun.class));

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final SerialWorkExecutor serial;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final CountDownLatch finished;

    /* JADX INFO: renamed from: com.adguard.android.service.vpn.a$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: NativeStackRun.kt */
    @Metadata(m19801d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J#\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m19802d2 = {"Lcom/adguard/android/service/vpn/a$a;", "", "<init>", "()V", "Lp2/K;", "serial", "Lkotlin/Function0;", "Lm6/E;", "block", "Lcom/adguard/android/service/vpn/a;", "a", "(Lp2/K;LB6/a;)Lcom/adguard/android/service/vpn/a;", "LF2/n;", "LOG", "LF2/n;", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class Companion {
        public Companion() {
        }

        /* JADX INFO: renamed from: a */
        public final NativeStackRun m10959a(SerialWorkExecutor serial, InterfaceC0107a<Unit> block) {
            Intrinsics.m19859f(serial, "serial");
            Intrinsics.m19859f(block, "block");
            NativeStackRun nativeStackRun = new NativeStackRun(serial, null);
            nativeStackRun.m10958d(block);
            return nativeStackRun;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.service.vpn.a$b */
    /* JADX INFO: compiled from: NativeStackRun.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class b extends Lambda implements InterfaceC0107a<Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC0107a<Unit> f9594e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ NativeStackRun f9595i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(InterfaceC0107a<Unit> interfaceC0107a, NativeStackRun nativeStackRun) {
            super(0);
            this.f9594e = interfaceC0107a;
            this.f9595i = nativeStackRun;
        }

        @Override // p016B6.InterfaceC0107a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            try {
                this.f9594e.invoke();
            } finally {
                this.f9595i.finished.countDown();
            }
        }
    }

    public /* synthetic */ NativeStackRun(SerialWorkExecutor serialWorkExecutor, DefaultConstructorMarker defaultConstructorMarker) {
        this(serialWorkExecutor);
    }

    /* JADX INFO: renamed from: c */
    public final void m10957c(long timeout, TimeUnit unit) {
        Intrinsics.m19859f(unit, "unit");
        try {
            this.finished.await(timeout, unit);
        } catch (InterruptedException e9) {
            f9591d.error("The error occurred while shutting down a service synchronously", e9);
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m10958d(InterfaceC0107a<Unit> block) {
        this.serial.mo22949a(new b(block, this));
    }

    public NativeStackRun(SerialWorkExecutor serialWorkExecutor) {
        this.serial = serialWorkExecutor;
        this.finished = new CountDownLatch(1);
    }
}
