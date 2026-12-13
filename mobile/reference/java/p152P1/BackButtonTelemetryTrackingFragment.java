package p152P1;

import android.os.Bundle;
import android.view.View;
import androidx.p562lifecycle.LifecycleOwner;
import com.adguard.android.p298ui.fragment.BackButtonFragment;
import com.adguard.mobile.multikit.common.telemetry.TelemetryTrackingAssistant;
import p094J3.EventRefPage;
import p126M5.TelemetryViewModel;
import p323e7.Lazy5;
import p323e7.LazyJVM;
import p407m3.Bus;
import p488t7.InterfaceC10177a;
import p506v3.DI;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: P1.j, reason: use source file name */
/* JADX INFO: compiled from: BackButtonTelemetryTrackingFragment.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b&\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J!\u0010\n\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bR\u001b\u0010\u0011\u001a\u00020\f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, m34209d2 = {"LP1/j;", "Lcom/adguard/android/ui/fragment/a;", "Lcom/adguard/mobile/multikit/common/telemetry/TelemetryTrackingAssistant;", "<init>", "()V", "Landroid/view/View;", "view", "Landroid/os/Bundle;", "savedInstanceState", "Le7/E;", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Lm3/e;", "l", "Le7/g;", "A", "()Lm3/e;", "bus", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public abstract class BackButtonTelemetryTrackingFragment extends BackButtonFragment implements TelemetryTrackingAssistant {

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public final Lazy5 bus;

    /* JADX INFO: renamed from: P1.j$a */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m34208d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class a extends Lambda implements InterfaceC10177a<Bus> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f8090e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(String str) {
            super(0);
            this.f8090e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, m3.e] */
        @Override // p488t7.InterfaceC10177a
        public final Bus invoke() {
            return DI.f41138a.m39276f(Reflection.m34216b(Bus.class), this.f8090e);
        }
    }

    public BackButtonTelemetryTrackingFragment() {
        DI di = DI.f41138a;
        this.bus = LazyJVM.m27662b(new a(null));
    }

    /* JADX INFO: renamed from: A */
    private final Bus m9431A() {
        return (Bus) this.bus.getValue();
    }

    @Override // com.adguard.mobile.multikit.common.telemetry.TelemetryTrackingAssistant
    /* JADX INFO: renamed from: b */
    public void mo9432b(LifecycleOwner lifecycleOwner, Bus bus, EventRefPage eventRefPage) {
        TelemetryTrackingAssistant.DefaultImpls.m23793d(this, lifecycleOwner, bus, eventRefPage);
    }

    @Override // com.adguard.mobile.multikit.common.telemetry.TelemetryTrackingAssistant
    /* JADX INFO: renamed from: c */
    public EventRefPage mo9433c() {
        return TelemetryTrackingAssistant.DefaultImpls.m23790a(this);
    }

    @Override // com.adguard.mobile.multikit.common.telemetry.TelemetryTrackingAssistant
    /* JADX INFO: renamed from: i */
    public void mo9434i(TelemetryViewModel telemetryViewModel, EventRefPage eventRefPage) {
        TelemetryTrackingAssistant.DefaultImpls.m23791b(this, telemetryViewModel, eventRefPage);
    }

    @Override // com.adguard.android.p298ui.fragment.BackButtonFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics3.m34267g(view, "view");
        super.onViewCreated(view, savedInstanceState);
        TelemetryTrackingAssistant.DefaultImpls.m23794e(this, this, m9431A(), null, 2, null);
    }
}
