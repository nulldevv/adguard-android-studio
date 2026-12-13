package com.adguard.mobile.multikit.common.telemetry;

import androidx.core.app.NotificationCompat;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import java.util.ArrayList;
import p016B6.InterfaceC0107a;
import p111M2.EventRefPage;
import p376m6.Lazy5;
import p376m6.LazyJVM;
import p376m6.Unit;
import p402p2.Bus;
import p432s2.Subscription2;
import p492y2.DI;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.FunctionReferenceImpl;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;
import p522kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: com.adguard.mobile.multikit.common.telemetry.a, reason: use source file name */
/* JADX INFO: compiled from: TelemetryAssistant.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0002\u000e\u0010B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0003J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000b\u0010\fR\u001b\u0010\u0012\u001a\u00020\r8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u0016\u0010\u0015\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u0014R$\u0010\u001a\u001a\u0012\u0012\u0004\u0012\u00020\u00170\u0016j\b\u0012\u0004\u0012\u00020\u0017`\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0019R\u0014\u0010\u001c\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001b¨\u0006\u001d"}, m19802d2 = {"Lcom/adguard/mobile/multikit/common/telemetry/a;", "", "<init>", "()V", "Lm6/E;", DateTokenConverter.CONVERTER_KEY, "", "c", "()Ljava/lang/String;", "Lcom/adguard/mobile/multikit/common/telemetry/a$b;", NotificationCompat.CATEGORY_EVENT, "e", "(Lcom/adguard/mobile/multikit/common/telemetry/a$b;)V", "Lp2/e;", "a", "Lm6/g;", "b", "()Lp2/e;", "bus", "LM2/j;", "LM2/j;", "currentRefererPage", "Ljava/util/ArrayList;", "Ls2/a;", "Lkotlin/collections/ArrayList;", "Ljava/util/ArrayList;", "subscriptions", "Ljava/lang/Object;", "sync", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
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
    @Metadata(m19801d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m19802d2 = {"Lcom/adguard/mobile/multikit/common/telemetry/a$a;", "LM2/j;", "<init>", "()V", "", "getTitle", "()Ljava/lang/String;", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class a implements EventRefPage {

        /* JADX INFO: renamed from: e */
        public static final a f10780e = new a();

        @Override // p111M2.EventRefPage
        public String getTitle() {
            return "other_activity_screen";
        }
    }

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.telemetry.a$b, reason: from toString */
    /* JADX INFO: compiled from: TelemetryAssistant.kt */
    @Metadata(m19801d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012¨\u0006\u0013"}, m19802d2 = {"Lcom/adguard/mobile/multikit/common/telemetry/a$b;", "", "LM2/j;", "refPage", "<init>", "(LM2/j;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "LM2/j;", "()LM2/j;", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final /* data */ class TelemetryTrackingPage {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final EventRefPage refPage;

        public TelemetryTrackingPage(EventRefPage refPage) {
            Intrinsics.m19859f(refPage, "refPage");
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
            return (other instanceof TelemetryTrackingPage) && Intrinsics.m19854a(this.refPage, ((TelemetryTrackingPage) other).refPage);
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
    @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public /* synthetic */ class c extends FunctionReferenceImpl implements Function1<TelemetryTrackingPage, Unit> {
        public c(Object obj) {
            super(1, obj, TelemetryAssistant.class, "onTelemetryTrackingPage", "onTelemetryTrackingPage(Lcom/adguard/mobile/multikit/common/telemetry/TelemetryAssistant$TelemetryTrackingPage;)V", 0);
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(TelemetryTrackingPage telemetryTrackingPage) {
            m11871t(telemetryTrackingPage);
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: t */
        public final void m11871t(TelemetryTrackingPage p9) {
            Intrinsics.m19859f(p9, "p0");
            ((TelemetryAssistant) this.receiver).m11869e(p9);
        }
    }

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.telemetry.a$d */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m19801d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class d extends Lambda implements InterfaceC0107a<Bus> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f10782e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(String str) {
            super(0);
            this.f10782e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, p2.e] */
        @Override // p016B6.InterfaceC0107a
        public final Bus invoke() {
            return DI.f21784a.m26163f(Reflection.m19809b(Bus.class), this.f10782e);
        }
    }

    public TelemetryAssistant() {
        DI di = DI.f21784a;
        this.bus = LazyJVM.m21605a(new d(null));
        this.currentRefererPage = a.f10780e;
        this.subscriptions = new ArrayList<>();
        this.sync = new Object();
    }

    /* JADX INFO: renamed from: b */
    public final Bus m11866b() {
        return (Bus) this.bus.getValue();
    }

    /* JADX INFO: renamed from: c */
    public final String m11867c() {
        String title;
        synchronized (this.sync) {
            title = this.currentRefererPage.getTitle();
        }
        return title;
    }

    /* JADX INFO: renamed from: d */
    public final void m11868d() {
        this.subscriptions.add(m11866b().mo23021c(Reflection.m19809b(TelemetryTrackingPage.class), false, false, true, new c(this)));
    }

    /* JADX INFO: renamed from: e */
    public final void m11869e(TelemetryTrackingPage event) {
        synchronized (this.sync) {
            this.currentRefererPage = event.getRefPage();
            Unit unit = Unit.f18551a;
        }
    }
}
