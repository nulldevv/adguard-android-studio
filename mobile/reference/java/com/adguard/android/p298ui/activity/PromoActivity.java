package com.adguard.android.p298ui.activity;

import android.R;
import android.os.Bundle;
import androidx.p561activity.ComponentActivity;
import androidx.p562lifecycle.LifecycleOwner;
import androidx.p562lifecycle.ViewModelLazy;
import androidx.p562lifecycle.ViewModelProvider;
import androidx.p562lifecycle.ViewModelStore;
import androidx.p562lifecycle.viewmodel.CreationExtras;
import com.adguard.mobile.multikit.common.telemetry.TelemetryTrackingAssistant;
import p094J3.EventRefPage;
import p126M5.TelemetryViewModel;
import p195T4.SymbioticActivity;
import p315e.C7991g;
import p323e7.Lazy5;
import p323e7.LazyJVM;
import p337g.ActivityExtensions2;
import p407m3.Bus;
import p488t7.InterfaceC10177a;
import p506v3.DI;
import p506v3.ViewModelFactory;
import p544z.EventRefererPage;
import p554I2.PromoViewModel;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: compiled from: PromoActivity.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \u001f2\u00020\u00012\u00020\u0002:\u0001 B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0014¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\r\u0010\u0004J\u000f\u0010\u000e\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u000e\u0010\u0004R\u001a\u0010\u0014\u001a\u00020\u000f8\u0014X\u0094D¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u001b\u0010\u0019\u001a\u00020\u00158BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u001b\u0010\u001e\u001a\u00020\u001a8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001b\u0010\u0016\u001a\u0004\b\u001c\u0010\u001d¨\u0006!"}, m34209d2 = {"Lcom/adguard/android/ui/activity/PromoActivity;", "LT4/d;", "Lcom/adguard/mobile/multikit/common/telemetry/TelemetryTrackingAssistant;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "Le7/E;", "r", "(Landroid/os/Bundle;)V", "Lz/e;", "I", "()Lz/e;", "v", "finish", "", "q", "Z", "D", "()Z", "shouldConfigureEdgeToEdge", "Lm3/e;", "Le7/g;", "B", "()Lm3/e;", "bus", "LI2/T;", "s", "J", "()LI2/T;", "vm", "t", "a", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class PromoActivity extends SymbioticActivity implements TelemetryTrackingAssistant {

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    public final boolean shouldConfigureEdgeToEdge;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    public final Lazy5 bus;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    public final Lazy5 vm;

    /* JADX INFO: renamed from: com.adguard.android.ui.activity.PromoActivity$b */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m34208d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4605b extends Lambda implements InterfaceC10177a<Bus> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f16275e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4605b(String str) {
            super(0);
            this.f16275e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, m3.e] */
        @Override // p488t7.InterfaceC10177a
        public final Bus invoke() {
            return DI.f41138a.m39276f(Reflection.m34216b(Bus.class), this.f16275e);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.activity.PromoActivity$c */
    /* JADX INFO: compiled from: ActivityExtensions.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "T", "Landroidx/lifecycle/ViewModelProvider$Factory;", "invoke", "()Landroidx/lifecycle/ViewModelProvider$Factory;", "v3/c", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4606c extends Lambda implements InterfaceC10177a<ViewModelProvider.Factory> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f16276e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4606c(String str) {
            super(0);
            this.f16276e = str;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final ViewModelProvider.Factory invoke() {
            return new ViewModelFactory(this.f16276e, false);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.activity.PromoActivity$d */
    /* JADX INFO: compiled from: ActivityViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/ViewModelStore;", "invoke", "()Landroidx/lifecycle/ViewModelStore;", "v3/a", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4607d extends Lambda implements InterfaceC10177a<ViewModelStore> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ ComponentActivity f16277e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4607d(ComponentActivity componentActivity) {
            super(0);
            this.f16277e = componentActivity;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final ViewModelStore invoke() {
            return this.f16277e.getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.activity.PromoActivity$e */
    /* JADX INFO: compiled from: ActivityViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/viewmodel/CreationExtras;", "invoke", "()Landroidx/lifecycle/viewmodel/CreationExtras;", "v3/b", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4608e extends Lambda implements InterfaceC10177a<CreationExtras> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC10177a f16278e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ ComponentActivity f16279i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4608e(InterfaceC10177a interfaceC10177a, ComponentActivity componentActivity) {
            super(0);
            this.f16278e = interfaceC10177a;
            this.f16279i = componentActivity;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final CreationExtras invoke() {
            CreationExtras creationExtras;
            InterfaceC10177a interfaceC10177a = this.f16278e;
            return (interfaceC10177a == null || (creationExtras = (CreationExtras) interfaceC10177a.invoke()) == null) ? this.f16279i.getDefaultViewModelCreationExtras() : creationExtras;
        }
    }

    public PromoActivity() {
        DI di = DI.f41138a;
        this.bus = LazyJVM.m27662b(new C4605b(null));
        this.vm = new ViewModelLazy(Reflection.m34216b(PromoViewModel.class), new C4607d(this), new C4606c(null), new C4608e(null, this));
    }

    /* JADX INFO: renamed from: B */
    private final Bus m17367B() {
        return (Bus) this.bus.getValue();
    }

    /* JADX INFO: renamed from: J */
    private final PromoViewModel m17368J() {
        return (PromoViewModel) this.vm.getValue();
    }

    @Override // p195T4.SymbioticActivity
    /* JADX INFO: renamed from: D, reason: from getter */
    public boolean getShouldConfigureEdgeToEdge() {
        return this.shouldConfigureEdgeToEdge;
    }

    @Override // com.adguard.mobile.multikit.common.telemetry.TelemetryTrackingAssistant
    /* JADX INFO: renamed from: I, reason: merged with bridge method [inline-methods] */
    public EventRefererPage mo9433c() {
        return EventRefererPage.SellingScreen;
    }

    @Override // com.adguard.mobile.multikit.common.telemetry.TelemetryTrackingAssistant
    /* JADX INFO: renamed from: b */
    public void mo9432b(LifecycleOwner lifecycleOwner, Bus bus, EventRefPage eventRefPage) {
        TelemetryTrackingAssistant.DefaultImpls.m23793d(this, lifecycleOwner, bus, eventRefPage);
    }

    @Override // android.app.Activity
    public void finish() {
        super.finish();
        overridePendingTransition(0, R.anim.fade_out);
    }

    @Override // com.adguard.mobile.multikit.common.telemetry.TelemetryTrackingAssistant
    /* JADX INFO: renamed from: i */
    public void mo9434i(TelemetryViewModel telemetryViewModel, EventRefPage eventRefPage) {
        TelemetryTrackingAssistant.DefaultImpls.m23791b(this, telemetryViewModel, eventRefPage);
    }

    @Override // p195T4.SymbioticActivity
    /* JADX INFO: renamed from: r */
    public void mo11517r(Bundle savedInstanceState) {
        super.mo11517r(savedInstanceState);
        ActivityExtensions2.m28725a(this);
        setContentView(C7991g.f28336g);
        TelemetryTrackingAssistant.DefaultImpls.m23794e(this, this, m17367B(), null, 2, null);
        TelemetryTrackingAssistant.DefaultImpls.m23792c(this, m17368J(), null, 1, null);
    }

    @Override // p195T4.SymbioticActivity
    /* JADX INFO: renamed from: v */
    public void mo11521v() {
        super.mo11521v();
        m17368J().m5205s();
        if (getIntent().getBooleanExtra("promo_shown", false)) {
            m17368J().m5208v();
        }
    }
}
