package com.adguard.mobile.multikit.common.telemetry;

import androidx.core.app.NotificationCompat;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import java.util.ArrayList;
import p094J3.EventRefPage;
import p323e7.Lazy5;
import p323e7.LazyJVM;
import p323e7.Unit;
import p407m3.Bus;
import p440p3.Subscription2;
import p488t7.InterfaceC10177a;
import p506v3.DI;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.FunctionReferenceImpl;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: com.adguard.mobile.multikit.common.telemetry.a, reason: use source file name */
/* JADX INFO: compiled from: TelemetryAssistant.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0002\u000e\u0010B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0003J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000b\u0010\fR\u001b\u0010\u0012\u001a\u00020\r8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u0016\u0010\u0015\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u0014R$\u0010\u001a\u001a\u0012\u0012\u0004\u0012\u00020\u00170\u0016j\b\u0012\u0004\u0012\u00020\u0017`\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0019R\u0014\u0010\u001c\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001b¨\u0006\u001d"}, m34209d2 = {"Lcom/adguard/mobile/multikit/common/telemetry/a;", "", "<init>", "()V", "Le7/E;", DateTokenConverter.CONVERTER_KEY, "", "c", "()Ljava/lang/String;", "Lcom/adguard/mobile/multikit/common/telemetry/a$b;", NotificationCompat.CATEGORY_EVENT, "e", "(Lcom/adguard/mobile/multikit/common/telemetry/a$b;)V", "Lm3/e;", "a", "Le7/g;", "b", "()Lm3/e;", "bus", "LJ3/k;", "LJ3/k;", "currentRefererPage", "Ljava/util/ArrayList;", "Lp3/a;", "Lkotlin/collections/ArrayList;", "Ljava/util/ArrayList;", "subscriptions", "Ljava/lang/Object;", "sync", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class TelemetryAssistant {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Lazy5 bus;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public EventRefPage currentRefererPage;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final ArrayList<Subscription2> subscriptions;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final Object sync;

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.telemetry.a$a */
    /* JADX INFO: compiled from: TelemetryAssistant.kt */
    @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m34209d2 = {"Lcom/adguard/mobile/multikit/common/telemetry/a$a;", "LJ3/k;", "<init>", "()V", "", "getTitle", "()Ljava/lang/String;", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class a implements EventRefPage {

        /* JADX INFO: renamed from: e */
        public static final a f25099e = new a();

        @Override // p094J3.EventRefPage
        public String getTitle() {
            return "other_activity_screen";
        }
    }

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.telemetry.a$b, reason: from toString */
    /* JADX INFO: compiled from: TelemetryAssistant.kt */
    @Metadata(m34208d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012¨\u0006\u0013"}, m34209d2 = {"Lcom/adguard/mobile/multikit/common/telemetry/a$b;", "", "LJ3/k;", "refPage", "<init>", "(LJ3/k;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "LJ3/k;", "()LJ3/k;", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final /* data */ class TelemetryTrackingPage {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final EventRefPage refPage;

        public TelemetryTrackingPage(EventRefPage refPage) {
            Intrinsics3.m34267g(refPage, "refPage");
            this.refPage = refPage;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final EventRefPage getRefPage() {
            return this.refPage;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof TelemetryTrackingPage) && Intrinsics3.m34262b(this.refPage, ((TelemetryTrackingPage) other).refPage);
        }

        public int hashCode() {
            return this.refPage.hashCode();
        }

        public String toString() {
            return "TelemetryTrackingPage(refPage=" + this.refPage + ")";
        }
    }

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.telemetry.a$c */
    /* JADX INFO: compiled from: TelemetryAssistant.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class c extends FunctionReferenceImpl implements Function1<TelemetryTrackingPage, Unit> {
        public c(Object obj) {
            super(1, obj, TelemetryAssistant.class, "onTelemetryTrackingPage", "onTelemetryTrackingPage(Lcom/adguard/mobile/multikit/common/telemetry/TelemetryAssistant$TelemetryTrackingPage;)V", 0);
        }

        /* JADX INFO: renamed from: b */
        public final void m23802b(TelemetryTrackingPage p10) {
            Intrinsics3.m34267g(p10, "p0");
            ((TelemetryAssistant) this.receiver).m23800e(p10);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(TelemetryTrackingPage telemetryTrackingPage) {
            m23802b(telemetryTrackingPage);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.telemetry.a$d */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m34208d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class d extends Lambda implements InterfaceC10177a<Bus> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f25101e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(String str) {
            super(0);
            this.f25101e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, m3.e] */
        @Override // p488t7.InterfaceC10177a
        public final Bus invoke() {
            return DI.f41138a.m39276f(Reflection.m34216b(Bus.class), this.f25101e);
        }
    }

    public TelemetryAssistant() {
        DI di = DI.f41138a;
        this.bus = LazyJVM.m27662b(new d(null));
        this.currentRefererPage = a.f25099e;
        this.subscriptions = new ArrayList<>();
        this.sync = new Object();
    }

    /* JADX INFO: renamed from: b */
    public final Bus m23797b() {
        return (Bus) this.bus.getValue();
    }

    /* JADX INFO: renamed from: c */
    public final String m23798c() {
        String title;
        synchronized (this.sync) {
            title = this.currentRefererPage.getTitle();
        }
        return title;
    }

    /* JADX INFO: renamed from: d */
    public final void m23799d() {
        this.subscriptions.add(m23797b().mo35002b(Reflection.m34216b(TelemetryTrackingPage.class), false, false, true, new c(this)));
    }

    /* JADX INFO: renamed from: e */
    public final void m23800e(TelemetryTrackingPage event) {
        synchronized (this.sync) {
            this.currentRefererPage = event.getRefPage();
            Unit unit = Unit.f31232a;
        }
    }
}
