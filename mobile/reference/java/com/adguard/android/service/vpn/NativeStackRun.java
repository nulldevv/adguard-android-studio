package com.adguard.android.service.vpn;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import kotlin.Logger2;
import kotlin.LoggerFactory;
import p323e7.Unit;
import p407m3.SerialWorkExecutor;
import p488t7.InterfaceC10177a;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: com.adguard.android.service.vpn.a, reason: use source file name */
/* JADX INFO: compiled from: NativeStackRun.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u0000 \u000b2\u00020\u0001:\u0001\u0011B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\u001d\u0010\u000f\u001a\u00020\n2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\n0\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0016\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m34209d2 = {"Lcom/adguard/android/service/vpn/a;", "", "Lm3/L;", "serial", "<init>", "(Lm3/L;)V", "", "timeout", "Ljava/util/concurrent/TimeUnit;", "unit", "Le7/E;", "c", "(JLjava/util/concurrent/TimeUnit;)V", "Lkotlin/Function0;", "block", DateTokenConverter.CONVERTER_KEY, "(Lt7/a;)V", "a", "Lm3/L;", "Ljava/util/concurrent/CountDownLatch;", "b", "Ljava/util/concurrent/CountDownLatch;", "finished", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class NativeStackRun {

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: d */
    public static final Logger2 f15974d = LoggerFactory.f756a.m1215b(Reflection.m34216b(NativeStackRun.class));

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final SerialWorkExecutor serial;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final CountDownLatch finished;

    /* JADX INFO: renamed from: com.adguard.android.service.vpn.a$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: NativeStackRun.kt */
    @Metadata(m34208d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J#\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m34209d2 = {"Lcom/adguard/android/service/vpn/a$a;", "", "<init>", "()V", "Lm3/L;", "serial", "Lkotlin/Function0;", "Le7/E;", "block", "Lcom/adguard/android/service/vpn/a;", "a", "(Lm3/L;Lt7/a;)Lcom/adguard/android/service/vpn/a;", "LC3/n;", "LOG", "LC3/n;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class Companion {
        public Companion() {
        }

        /* JADX INFO: renamed from: a */
        public final NativeStackRun m17080a(SerialWorkExecutor serial, InterfaceC10177a<Unit> block) {
            Intrinsics3.m34267g(serial, "serial");
            Intrinsics3.m34267g(block, "block");
            NativeStackRun nativeStackRun = new NativeStackRun(serial, null);
            nativeStackRun.m17079d(block);
            return nativeStackRun;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.service.vpn.a$b */
    /* JADX INFO: compiled from: NativeStackRun.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class b extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC10177a<Unit> f15977e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ NativeStackRun f15978i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(InterfaceC10177a<Unit> interfaceC10177a, NativeStackRun nativeStackRun) {
            super(0);
            this.f15977e = interfaceC10177a;
            this.f15978i = nativeStackRun;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            try {
                this.f15977e.invoke();
            } finally {
                this.f15978i.finished.countDown();
            }
        }
    }

    public /* synthetic */ NativeStackRun(SerialWorkExecutor serialWorkExecutor, DefaultConstructorMarker defaultConstructorMarker) {
        this(serialWorkExecutor);
    }

    /* JADX INFO: renamed from: c */
    public final void m17078c(long timeout, TimeUnit unit) {
        Intrinsics3.m34267g(unit, "unit");
        try {
            this.finished.await(timeout, unit);
        } catch (InterruptedException e10) {
            f15974d.error("The error occurred while shutting down a service synchronously", e10);
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m17079d(InterfaceC10177a<Unit> block) {
        this.serial.mo34931d(new b(block, this));
    }

    public NativeStackRun(SerialWorkExecutor serialWorkExecutor) {
        this.serial = serialWorkExecutor;
        this.finished = new CountDownLatch(1);
    }
}
