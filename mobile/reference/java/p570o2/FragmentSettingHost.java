package p570o2;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.core.text.HtmlCompat;
import androidx.p561activity.result.ActivityResultCaller;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import com.adguard.mobile.multikit.common.telemetry.TelemetryTrackingAssistant;
import java.util.Arrays;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import p094J3.EventRefPage;
import p255Z4.NavigationFragment;
import p266a5.Snack;
import p323e7.Lazy5;
import p323e7.LazyJVM;
import p323e7.Unit;
import p407m3.Bus;
import p439p2.SettingFlows;
import p488t7.InterfaceC10177a;
import p506v3.DI;
import p528x3.BundleExtensions;
import p557N4.AbstractC1350S;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.functions.Function2;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: o2.u, reason: use source file name */
/* JADX INFO: compiled from: FragmentSettingHost.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001BC\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u001a\u0010\f\u001a\u0016\u0012\u0004\u0012\u00020\t\u0012\u0006\u0012\u0004\u0018\u00010\n\u0012\u0004\u0012\u00020\u000b0\b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\u000b2\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0017\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0017\u0010\u0018R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u0019\u0010\u001fR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\u001d\u0010\"R(\u0010\f\u001a\u0016\u0012\u0004\u0012\u00020\t\u0012\u0006\u0012\u0004\u0018\u00010\n\u0012\u0004\u0012\u00020\u000b0\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u001b\u0010)\u001a\u00020%8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b\u0015\u0010&\u001a\u0004\b'\u0010(R\u001b\u0010-\u001a\u00020*8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b\u0011\u0010&\u001a\u0004\b+\u0010,R*\u00104\u001a\u0012\u0012\u0004\u0012\u00020/\u0012\b\u0012\u0006\u0012\u0002\b\u0003000.8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b'\u00101\u001a\u0004\b2\u00103¨\u00065"}, m34209d2 = {"Lo2/u;", "Lo2/z0;", "LZ4/k;", "fragment", "Lp2/c;", "settingFlows", "LJ3/k;", "promoRefPage", "Lkotlin/Function2;", "", "Landroid/os/Bundle;", "Le7/E;", "navigate", "<init>", "(LZ4/k;Lp2/c;LJ3/k;Lkotlin/jvm/functions/Function2;)V", "Lo2/B0;", "route", "f", "(Lo2/B0;)V", "Lo2/r0;", "snack", "e", "(Lo2/r0;)V", "m", "(Lo2/B0;)Landroid/os/Bundle;", "a", "LZ4/k;", "l", "()LZ4/k;", "b", "Lp2/c;", "()Lp2/c;", "c", "LJ3/k;", "()LJ3/k;", DateTokenConverter.CONVERTER_KEY, "Lkotlin/jvm/functions/Function2;", "Lm3/e;", "Le7/g;", "g", "()Lm3/e;", "bus", "Lo2/l;", "j", "()Lo2/l;", "store", "", "Lo2/A0;", "LN4/S;", "Ljava/util/Map;", "h", "()Ljava/util/Map;", "entityReuse", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class FragmentSettingHost implements SettingHost {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final NavigationFragment fragment;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final SettingFlows settingFlows;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final EventRefPage promoRefPage;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final Function2<Integer, Bundle, Unit> navigate;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final Lazy5 bus;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final Lazy5 store;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public final Map<SettingKey, AbstractC1350S<?>> entityReuse;

    /* JADX INFO: renamed from: o2.u$a */
    /* JADX INFO: compiled from: FragmentSettingHost.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Landroid/view/View;", "it", "Le7/E;", "a", "(Landroid/view/View;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class a extends Lambda implements Function1<View, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ RowSnack f38565e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ FragmentSettingHost f38566i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(RowSnack rowSnack, FragmentSettingHost fragmentSettingHost) {
            super(1);
            this.f38565e = rowSnack;
            this.f38566i = fragmentSettingHost;
        }

        /* JADX INFO: renamed from: a */
        public final void m36152a(View it) {
            Intrinsics3.m34267g(it, "it");
            SettingRoute messageRoute = ((RowSnack.Action) this.f38565e).getMessageRoute();
            if (messageRoute != null) {
                this.f38566i.mo36144f(messageRoute);
            }
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(View view) {
            m36152a(view);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: o2.u$b */
    /* JADX INFO: compiled from: FragmentSettingHost.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Landroid/view/View;", "it", "Le7/E;", "a", "(Landroid/view/View;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class b extends Lambda implements Function1<View, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ RowSnack f38567e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ FragmentSettingHost f38568i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(RowSnack rowSnack, FragmentSettingHost fragmentSettingHost) {
            super(1);
            this.f38567e = rowSnack;
            this.f38568i = fragmentSettingHost;
        }

        /* JADX INFO: renamed from: a */
        public final void m36153a(View it) {
            Intrinsics3.m34267g(it, "it");
            SettingConfirmationRequest actionRequest = ((RowSnack.Action) this.f38567e).getActionRequest();
            if (actionRequest != null) {
                this.f38568i.mo36142d(actionRequest);
                return;
            }
            SettingRoute actionRoute = ((RowSnack.Action) this.f38567e).getActionRoute();
            if (actionRoute != null) {
                this.f38568i.mo36144f(actionRoute);
            }
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(View view) {
            m36153a(view);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: o2.u$c */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m34208d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class c extends Lambda implements InterfaceC10177a<Bus> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f38569e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(String str) {
            super(0);
            this.f38569e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, m3.e] */
        @Override // p488t7.InterfaceC10177a
        public final Bus invoke() {
            return DI.f41138a.m39276f(Reflection.m34216b(Bus.class), this.f38569e);
        }
    }

    /* JADX INFO: renamed from: o2.u$d */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m34208d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class d extends Lambda implements InterfaceC10177a<CatalogStore> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f38570e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(String str) {
            super(0);
            this.f38570e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, o2.l] */
        @Override // p488t7.InterfaceC10177a
        public final CatalogStore invoke() {
            return DI.f41138a.m39276f(Reflection.m34216b(CatalogStore.class), this.f38570e);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public FragmentSettingHost(NavigationFragment fragment, SettingFlows settingFlows, EventRefPage eventRefPage, Function2<? super Integer, ? super Bundle, Unit> navigate) {
        Intrinsics3.m34267g(fragment, "fragment");
        Intrinsics3.m34267g(navigate, "navigate");
        this.fragment = fragment;
        this.settingFlows = settingFlows;
        this.promoRefPage = eventRefPage;
        this.navigate = navigate;
        DI di = DI.f41138a;
        this.bus = LazyJVM.m27662b(new c(null));
        this.store = LazyJVM.m27662b(new d(null));
        this.entityReuse = new ConcurrentHashMap();
    }

    @Override // p570o2.SettingHost
    /* JADX INFO: renamed from: a, reason: from getter */
    public SettingFlows getSettingFlows() {
        return this.settingFlows;
    }

    @Override // p570o2.SettingHost
    /* JADX INFO: renamed from: b, reason: from getter */
    public EventRefPage getPromoRefPage() {
        return this.promoRefPage;
    }

    @Override // p570o2.SettingHost
    /* JADX INFO: renamed from: d */
    public void mo36142d(SettingConfirmationRequest settingConfirmationRequest) {
        SettingHost.b.m36258c(this, settingConfirmationRequest);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p570o2.SettingHost
    /* JADX INFO: renamed from: e */
    public void mo36143e(RowSnack snack) {
        Intrinsics3.m34267g(snack, "snack");
        View view = mo36141c().getView();
        if (view == null) {
            return;
        }
        if (snack instanceof RowSnack.Message) {
            ((Snack) new Snack(view).m14362r(((RowSnack.Message) snack).getResId())).m14369y();
            return;
        }
        if (snack instanceof RowSnack.Action) {
            Snack snack2 = new Snack(view);
            Context context = view.getContext();
            Intrinsics3.m34266f(context, "getContext(...)");
            RowSnack.Action action = (RowSnack.Action) snack;
            int messageRes = action.getMessageRes();
            ((Snack) snack2.m14365u(messageRes == 0 ? null : HtmlCompat.fromHtml(context.getString(messageRes, Arrays.copyOf(new Object[0], 0)), 63), new a(snack, this))).m14379E(view.getContext().getText(action.getActionRes()), new b(snack, this)).m14369y();
        }
    }

    @Override // p570o2.SettingHost
    /* JADX INFO: renamed from: f */
    public void mo36144f(SettingRoute route) {
        Intrinsics3.m34267g(route, "route");
        this.navigate.mo40893invoke(Integer.valueOf(route.getDestination()), m36151m(route));
    }

    @Override // p570o2.SettingHost
    /* JADX INFO: renamed from: g */
    public Bus mo36145g() {
        return (Bus) this.bus.getValue();
    }

    @Override // p570o2.SettingHost
    /* JADX INFO: renamed from: h */
    public Map<SettingKey, AbstractC1350S<?>> mo36146h() {
        return this.entityReuse;
    }

    @Override // p570o2.SettingHost
    /* JADX INFO: renamed from: i */
    public View mo36147i() {
        return SettingHost.b.m36257b(this);
    }

    @Override // p570o2.SettingHost
    /* JADX INFO: renamed from: j */
    public CatalogStore mo36148j() {
        return (CatalogStore) this.store.getValue();
    }

    @Override // p570o2.SettingHost
    /* JADX INFO: renamed from: k */
    public Activity mo36149k() {
        return SettingHost.b.m36256a(this);
    }

    @Override // p570o2.SettingHost
    /* JADX INFO: renamed from: l, reason: from getter and merged with bridge method [inline-methods] */
    public NavigationFragment mo36141c() {
        return this.fragment;
    }

    /* JADX INFO: renamed from: m */
    public final Bundle m36151m(SettingRoute route) {
        ActivityResultCaller activityResultCallerMo36141c = mo36141c();
        TelemetryTrackingAssistant telemetryTrackingAssistant = activityResultCallerMo36141c instanceof TelemetryTrackingAssistant ? (TelemetryTrackingAssistant) activityResultCallerMo36141c : null;
        EventRefPage eventRefPageMo9433c = telemetryTrackingAssistant != null ? telemetryTrackingAssistant.mo9433c() : null;
        Bundle bundle = new Bundle();
        Function1<Bundle, Unit> function1M35480a = route.m35480a();
        if (function1M35480a != null) {
            function1M35480a.invoke(bundle);
        }
        if (eventRefPageMo9433c != null) {
            BundleExtensions.m39803i(bundle, eventRefPageMo9433c);
        }
        return bundle;
    }

    public /* synthetic */ FragmentSettingHost(NavigationFragment navigationFragment, SettingFlows settingFlows, EventRefPage eventRefPage, Function2 function2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(navigationFragment, (i10 & 2) != 0 ? null : settingFlows, (i10 & 4) != 0 ? null : eventRefPage, function2);
    }
}
