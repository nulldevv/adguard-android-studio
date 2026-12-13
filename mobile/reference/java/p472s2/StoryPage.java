package p472s2;

import androidx.p562lifecycle.LifecycleOwner;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import com.adguard.mobile.multikit.common.telemetry.TelemetryAssistant;
import com.adguard.mobile.multikit.common.telemetry.TelemetryTrackingAssistant;
import p094J3.EventRefPage;
import p126M5.TelemetryViewModel;
import p407m3.Bus;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: s2.t, reason: use source file name */
/* JADX INFO: compiled from: StoryPage.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001R\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004¨\u0006\u0006"}, m34209d2 = {"Ls2/t;", "Lcom/adguard/mobile/multikit/common/telemetry/TelemetryTrackingAssistant;", "LJ3/k;", DateTokenConverter.CONVERTER_KEY, "()LJ3/k;", "page", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public interface StoryPage extends TelemetryTrackingAssistant {

    /* JADX INFO: renamed from: s2.t$a */
    /* JADX INFO: compiled from: StoryPage.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class a {
        /* JADX INFO: renamed from: a */
        public static EventRefPage m37931a(StoryPage storyPage) {
            EventRefPage eventRefPageMo37895d = storyPage.mo37895d();
            return eventRefPageMo37895d == null ? TelemetryAssistant.a.f25099e : eventRefPageMo37895d;
        }

        /* JADX INFO: renamed from: b */
        public static void m37932b(StoryPage storyPage, TelemetryViewModel receiver, EventRefPage eventRefPage) {
            Intrinsics3.m34267g(receiver, "$receiver");
            TelemetryTrackingAssistant.DefaultImpls.m23791b(storyPage, receiver, eventRefPage);
        }

        /* JADX INFO: renamed from: c */
        public static void m37933c(StoryPage storyPage, LifecycleOwner receiver, Bus bus, EventRefPage eventRefPage) {
            Intrinsics3.m34267g(receiver, "$receiver");
            Intrinsics3.m34267g(bus, "bus");
            TelemetryTrackingAssistant.DefaultImpls.m23793d(storyPage, receiver, bus, eventRefPage);
        }
    }

    /* JADX INFO: renamed from: d */
    EventRefPage mo37895d();
}
