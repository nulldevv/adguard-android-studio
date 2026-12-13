package p212V1;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import androidx.core.app.NotificationCompat;
import androidx.core.graphics.Insets;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentViewModelLazy;
import androidx.p562lifecycle.LifecycleOwner;
import androidx.p562lifecycle.Observer;
import androidx.p562lifecycle.ViewModelProvider;
import androidx.p562lifecycle.ViewModelStore;
import androidx.p562lifecycle.viewmodel.CreationExtras;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.util.ArrayList;
import p026C5.OptionalHolder;
import p096J5.StateBox;
import p096J5.StateBoxBuilder;
import p111L0.ExtTrialInfo;
import p131N0.CheckLicenseActivationState;
import p131N0.LicenseActivationState;
import p131N0.PlusState;
import p171R0.PromotionCampaign;
import p225W4.VisibilityExtensions;
import p315e.C7990f;
import p315e.C7994j;
import p315e.C7996l;
import p323e7.Lazy5;
import p323e7.LazyJVM;
import p323e7.NoWhenBranchMatchedException;
import p323e7.Unit;
import p343g5.Navigation2;
import p343g5.RealTimeLiveData;
import p354h5.Animation;
import p407m3.Bus;
import p411m7.EnumEntries;
import p411m7.EnumEntries2;
import p440p3.Subscription2;
import p488t7.InterfaceC10177a;
import p495u3.DataHashable;
import p506v3.DI;
import p506v3.ViewModelFactory;
import p516w2.ActivationStrategy;
import p516w2.CheckActivationEvent;
import p516w2.RelatedToLicense;
import p516w2.RelatedToLicenseExtensions;
import p538y3.StringExtensions4;
import p544z.EventName2;
import p544z.EventRefererPage;
import p554I2.PromoViewModel;
import p568kotlin.Function;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.FunctionAdapter;
import p568kotlin.jvm.internal.FunctionReferenceImpl;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: V1.e, reason: use source file name */
/* JADX INFO: compiled from: BasePaywallFragment.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\u009a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b&\u0018\u00002\u00020\u00012\u00020\u0002:\u0001eB\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\tJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0016\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0013\u0010\u001a\u001a\u00020\u0019*\u00020\u0018H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ!\u0010\u001e\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u00102\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\u0007H\u0016¢\u0006\u0004\b \u0010\tJ\u0017\u0010!\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u0010H$¢\u0006\u0004\b!\u0010\u0013J\u0017\u0010\"\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u0010H$¢\u0006\u0004\b\"\u0010\u0013J\u000f\u0010#\u001a\u00020\u0003H$¢\u0006\u0004\b#\u0010$J\u0019\u0010'\u001a\u00020\u00072\b\u0010&\u001a\u0004\u0018\u00010%H\u0014¢\u0006\u0004\b'\u0010(J/\u0010.\u001a\u00020\u00072\u0006\u0010*\u001a\u00020)2\u0006\u0010+\u001a\u00020)2\u0006\u0010,\u001a\u00020)2\u0006\u0010-\u001a\u00020\u0010H\u0014¢\u0006\u0004\b.\u0010/J\u0019\u00101\u001a\u0004\u0018\u00010\u00072\u0006\u00100\u001a\u00020\u0019H\u0004¢\u0006\u0004\b1\u00102J\u000f\u00104\u001a\u000203H\u0004¢\u0006\u0004\b4\u00105J\u001f\u00107\u001a\u00020\u00072\u0006\u0010*\u001a\u00020)2\u0006\u00106\u001a\u00020\u0003H\u0004¢\u0006\u0004\b7\u00108J\u001f\u0010:\u001a\u00020\u00072\u0006\u0010+\u001a\u00020)2\u0006\u00109\u001a\u00020\rH\u0004¢\u0006\u0004\b:\u0010;J\u0017\u0010<\u001a\u00020\u00072\u0006\u0010,\u001a\u00020)H\u0004¢\u0006\u0004\b<\u0010=J/\u0010>\u001a\u00020\u00072\u0006\u0010*\u001a\u00020)2\u0006\u0010+\u001a\u00020)2\u0006\u0010,\u001a\u00020)2\u0006\u0010-\u001a\u00020\u0010H\u0004¢\u0006\u0004\b>\u0010/R\u001b\u0010D\u001a\u00020?8DX\u0084\u0084\u0002¢\u0006\f\n\u0004\b@\u0010A\u001a\u0004\bB\u0010CR\u0018\u0010H\u001a\u0004\u0018\u00010E8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bF\u0010GR\u0018\u0010K\u001a\u0004\u0018\u00010%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bI\u0010JR\u0016\u0010N\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bL\u0010MR0\u0010W\u001a\u0010\u0012\u0004\u0012\u00020P\u0012\u0004\u0012\u00020\u0019\u0018\u00010O8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\bQ\u0010R\u001a\u0004\bS\u0010T\"\u0004\bU\u0010VR\u0018\u0010*\u001a\u0004\u0018\u00010)8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bX\u0010YR\u001b\u0010^\u001a\u00020Z8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b[\u0010A\u001a\u0004\b\\\u0010]R$\u0010d\u001a\u0012\u0012\u0004\u0012\u00020`0_j\b\u0012\u0004\u0012\u00020``a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bb\u0010c¨\u0006f"}, m34209d2 = {"LV1/e;", "Landroidx/fragment/app/Fragment;", "Lw2/d;", "", "layoutId", "<init>", "(I)V", "Le7/E;", "y", "()V", "C", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "", "v", "(Landroid/content/Context;)Ljava/lang/CharSequence;", "Landroid/view/View;", "view", "N", "(Landroid/view/View;)V", "Lw2/c;", NotificationCompat.CATEGORY_EVENT, "z", "(Lw2/c;)V", "LI2/T$d;", "LV1/e$a;", "P", "(LI2/T$d;)LV1/e$a;", "Landroid/os/Bundle;", "savedInstanceState", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onDestroyView", "M", "L", "w", "()I", "LI2/T$c;", "promotion", "B", "(LI2/T$c;)V", "Landroid/widget/Button;", "positiveButton", "neutralButton", "alreadyPurchasedButton", "preloader", "A", "(Landroid/widget/Button;Landroid/widget/Button;Landroid/widget/Button;Landroid/view/View;)V", "premiumState", "D", "(LV1/e$a;)Le7/E;", "Lz/e;", "u", "()Lz/e;", "textResId", "J", "(Landroid/widget/Button;I)V", "text", "H", "(Landroid/widget/Button;Ljava/lang/CharSequence;)V", "E", "(Landroid/widget/Button;)V", "G", "LI2/T;", "e", "Le7/g;", "x", "()LI2/T;", "vm", "LI2/T$b$a;", IntegerTokenConverter.CONVERTER_KEY, "LI2/T$b$a;", "currentConfiguration", "j", "LI2/T$c;", "currentPromotionConfiguration", "k", "LV1/e$a;", "currentPremiumState", "LJ5/a;", "", "l", "LJ5/a;", "getStateBox", "()LJ5/a;", "setStateBox", "(LJ5/a;)V", "stateBox", "m", "Landroid/widget/Button;", "Lm3/e;", "n", "t", "()Lm3/e;", "bus", "Ljava/util/ArrayList;", "Lp3/a;", "Lkotlin/collections/ArrayList;", "o", "Ljava/util/ArrayList;", "subscriptions", "a", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public abstract class BasePaywallFragment extends Fragment implements RelatedToLicense {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final Lazy5 vm;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public PromoViewModel.b.Config currentConfiguration;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public PromoViewModel.PromotionConfig currentPromotionConfiguration;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public a currentPremiumState;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public StateBox<Object, a> stateBox;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public Button positiveButton;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public final Lazy5 bus;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public final ArrayList<Subscription2> subscriptions;

    /* JADX INFO: renamed from: V1.e$a */
    /* JADX INFO: compiled from: BasePaywallFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\n\b\u0084\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u00012\u00020\u0002B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004R\u0014\u0010\b\u001a\u00020\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000e¨\u0006\u000f"}, m34209d2 = {"LV1/e$a;", "", "Lu3/c;", "<init>", "(Ljava/lang/String;I)V", "", "getDataHash", "()J", "dataHash", "Undefined", "FreeTrialUnavailable", "FreeTrialAvailable", "Trial", "Premium", "ExpiredLicenseOrSubscription", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public enum a implements DataHashable {
        Undefined,
        FreeTrialUnavailable,
        FreeTrialAvailable,
        Trial,
        Premium,
        ExpiredLicenseOrSubscription;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntries2.m35125a(values());

        public static EnumEntries<a> getEntries() {
            return $ENTRIES;
        }

        public long getDataHash() {
            return ordinal();
        }
    }

    /* JADX INFO: renamed from: V1.e$b */
    /* JADX INFO: compiled from: BasePaywallFragment.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f10667a;

        static {
            int[] iArr = new int[PromoViewModel.d.values().length];
            try {
                iArr[PromoViewModel.d.FreeTrialUnavailable.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PromoViewModel.d.FreeTrialAvailable.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[PromoViewModel.d.Trial.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[PromoViewModel.d.Paid.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[PromoViewModel.d.ExpiredLicenseOrSubscription.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            f10667a = iArr;
        }
    }

    /* JADX INFO: renamed from: V1.e$c */
    /* JADX INFO: compiled from: BasePaywallFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"LI2/T$b;", "it", "Le7/E;", "a", "(LI2/T$b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class c extends Lambda implements Function1<PromoViewModel.b, Unit> {

        /* JADX INFO: renamed from: V1.e$c$a */
        /* JADX INFO: compiled from: BasePaywallFragment.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"LN0/c;", "a", "()LN0/c;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10177a<CheckLicenseActivationState> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ BasePaywallFragment f10669e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(BasePaywallFragment basePaywallFragment) {
                super(0);
                this.f10669e = basePaywallFragment;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final CheckLicenseActivationState invoke() {
                return this.f10669e.m12139x().m5201l(ActivationStrategy.License);
            }
        }

        public c() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m12142a(PromoViewModel.b it) {
            Intrinsics3.m34267g(it, "it");
            if (it instanceof PromoViewModel.b.C10917b) {
                BasePaywallFragment basePaywallFragment = BasePaywallFragment.this;
                FragmentActivity activity = basePaywallFragment.getActivity();
                if (activity == null) {
                    return;
                }
                RelatedToLicenseExtensions.m39466b(basePaywallFragment, activity, BasePaywallFragment.this.m12136u(), new a(BasePaywallFragment.this));
                return;
            }
            if (it instanceof PromoViewModel.b.Config) {
                PromoViewModel.b.Config config = (PromoViewModel.b.Config) it;
                BasePaywallFragment.this.currentConfiguration = config;
                BasePaywallFragment basePaywallFragment2 = BasePaywallFragment.this;
                basePaywallFragment2.currentPremiumState = basePaywallFragment2.m12135P(config.getState());
                BasePaywallFragment basePaywallFragment3 = BasePaywallFragment.this;
                basePaywallFragment3.m12127D(basePaywallFragment3.currentPremiumState);
                BasePaywallFragment.this.m12126C();
            }
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(PromoViewModel.b bVar) {
            m12142a(bVar);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: V1.e$d */
    /* JADX INFO: compiled from: BasePaywallFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"LC5/b;", "LI2/T$c;", "it", "Le7/E;", "a", "(LC5/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class d extends Lambda implements Function1<OptionalHolder<PromoViewModel.PromotionConfig>, Unit> {
        public d() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m12144a(OptionalHolder<PromoViewModel.PromotionConfig> it) {
            Intrinsics3.m34267g(it, "it");
            BasePaywallFragment.this.currentPromotionConfiguration = it.m1363a();
            BasePaywallFragment.this.m12126C();
            BasePaywallFragment.this.mo12125B(it.m1363a());
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(OptionalHolder<PromoViewModel.PromotionConfig> optionalHolder) {
            m12144a(optionalHolder);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: V1.e$e */
    /* JADX INFO: compiled from: BasePaywallFragment.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class e extends FunctionReferenceImpl implements Function1<CheckActivationEvent, Unit> {
        public e(Object obj) {
            super(1, obj, BasePaywallFragment.class, "onCheckActivationEvent", "onCheckActivationEvent(Lcom/adguard/android/ui/support/license/CheckActivationEvent;)V", 0);
        }

        /* JADX INFO: renamed from: b */
        public final void m12145b(CheckActivationEvent p10) {
            Intrinsics3.m34267g(p10, "p0");
            ((BasePaywallFragment) this.receiver).m12141z(p10);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(CheckActivationEvent checkActivationEvent) {
            m12145b(checkActivationEvent);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: V1.e$f */
    /* JADX INFO: compiled from: BasePaywallFragment.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class f implements Observer, FunctionAdapter {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Function1 f10671a;

        public f(Function1 function) {
            Intrinsics3.m34267g(function, "function");
            this.f10671a = function;
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof Observer) && (obj instanceof FunctionAdapter)) {
                return Intrinsics3.m34262b(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // p568kotlin.jvm.internal.FunctionAdapter
        public final Function<?> getFunctionDelegate() {
            return this.f10671a;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        @Override // androidx.p562lifecycle.Observer
        public final /* synthetic */ void onChanged(Object obj) {
            this.f10671a.invoke(obj);
        }
    }

    /* JADX INFO: renamed from: V1.e$g */
    /* JADX INFO: compiled from: BasePaywallFragment.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class g extends Lambda implements InterfaceC10177a<Unit> {
        public g() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            BasePaywallFragment.this.m12139x().m5207u();
        }
    }

    /* JADX INFO: renamed from: V1.e$h */
    /* JADX INFO: compiled from: BasePaywallFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "it", "LN0/f;", "a", "(Ljava/lang/String;)LN0/f;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class h extends Lambda implements Function1<String, LicenseActivationState> {
        public h() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final LicenseActivationState invoke(String it) {
            Intrinsics3.m34267g(it, "it");
            return BasePaywallFragment.this.m12139x().m5200k(it);
        }
    }

    /* JADX INFO: renamed from: V1.e$i */
    /* JADX INFO: compiled from: BasePaywallFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "it", "Le7/E;", "invoke", "(Ljava/lang/Object;)V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class i extends Lambda implements Function1<Object, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Button f10674e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Button f10675i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ Button f10676j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ View f10677k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(Button button, Button button2, Button button3, View view) {
            super(1);
            this.f10674e = button;
            this.f10675i = button2;
            this.f10676j = button3;
            this.f10677k = view;
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Object obj) {
            invoke2(obj);
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(Object it) {
            Intrinsics3.m34267g(it, "it");
            Animation animation = Animation.f32811a;
            Animation.m29562l(animation, new View[]{this.f10674e, this.f10675i, this.f10676j}, true, 0L, null, 8, null);
            animation.m29570f(new View[]{this.f10677k}, true, 0L);
        }
    }

    /* JADX INFO: renamed from: V1.e$j */
    /* JADX INFO: compiled from: BasePaywallFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "it", "Le7/E;", "invoke", "(Ljava/lang/Object;)V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class j extends Lambda implements Function1<Object, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ View f10678e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Button f10679i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ Button f10680j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ Button f10681k;

        /* JADX INFO: renamed from: l */
        public final /* synthetic */ BasePaywallFragment f10682l;

        /* JADX INFO: renamed from: V1.e$j$a */
        /* JADX INFO: compiled from: BasePaywallFragment.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10177a<Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ BasePaywallFragment f10683e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ Button f10684i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ Button f10685j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ Button f10686k;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(BasePaywallFragment basePaywallFragment, Button button, Button button2, Button button3) {
                super(0);
                this.f10683e = basePaywallFragment;
                this.f10684i = button;
                this.f10685j = button2;
                this.f10686k = button3;
            }

            @Override // p488t7.InterfaceC10177a
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f31232a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                BasePaywallFragment basePaywallFragment = this.f10683e;
                basePaywallFragment.m12131J(this.f10684i, basePaywallFragment.mo12138w());
                BasePaywallFragment basePaywallFragment2 = this.f10683e;
                Button button = this.f10685j;
                Context context = basePaywallFragment2.getContext();
                if (context == null) {
                    return;
                }
                basePaywallFragment2.m12130H(button, basePaywallFragment2.m12137v(context));
                this.f10683e.m12128E(this.f10686k);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(View view, Button button, Button button2, Button button3, BasePaywallFragment basePaywallFragment) {
            super(1);
            this.f10678e = view;
            this.f10679i = button;
            this.f10680j = button2;
            this.f10681k = button3;
            this.f10682l = basePaywallFragment;
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Object obj) {
            invoke2(obj);
            return Unit.f31232a;
        }

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$ArrayArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(Object it) {
            Intrinsics3.m34267g(it, "it");
            Animation animation = Animation.f32811a;
            View[] viewArr = {this.f10678e};
            Button button = this.f10679i;
            Button button2 = this.f10680j;
            Button button3 = this.f10681k;
            animation.m29574o(viewArr, true, new View[]{button, button2, button3}, true, new a(this.f10682l, button, button2, button3));
        }
    }

    /* JADX INFO: renamed from: V1.e$k */
    /* JADX INFO: compiled from: BasePaywallFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "it", "Le7/E;", "invoke", "(Ljava/lang/Object;)V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class k extends Lambda implements Function1<Object, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ View f10687e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Button f10688i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ Button f10689j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ Button f10690k;

        /* JADX INFO: renamed from: l */
        public final /* synthetic */ BasePaywallFragment f10691l;

        /* JADX INFO: renamed from: V1.e$k$a */
        /* JADX INFO: compiled from: BasePaywallFragment.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10177a<Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ BasePaywallFragment f10692e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ Button f10693i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ Button f10694j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ Button f10695k;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(BasePaywallFragment basePaywallFragment, Button button, Button button2, Button button3) {
                super(0);
                this.f10692e = basePaywallFragment;
                this.f10693i = button;
                this.f10694j = button2;
                this.f10695k = button3;
            }

            @Override // p488t7.InterfaceC10177a
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f31232a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                BasePaywallFragment basePaywallFragment = this.f10692e;
                basePaywallFragment.m12131J(this.f10693i, basePaywallFragment.mo12138w());
                VisibilityExtensions.m13035b(this.f10694j, false, 1, null);
                this.f10692e.m12128E(this.f10695k);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public k(View view, Button button, Button button2, Button button3, BasePaywallFragment basePaywallFragment) {
            super(1);
            this.f10687e = view;
            this.f10688i = button;
            this.f10689j = button2;
            this.f10690k = button3;
            this.f10691l = basePaywallFragment;
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Object obj) {
            invoke2(obj);
            return Unit.f31232a;
        }

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$ArrayArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(Object it) {
            Intrinsics3.m34267g(it, "it");
            Animation animation = Animation.f32811a;
            View[] viewArr = {this.f10687e};
            Button button = this.f10688i;
            Button button2 = this.f10689j;
            Button button3 = this.f10690k;
            animation.m29574o(viewArr, true, new View[]{button, button2, button3}, true, new a(this.f10691l, button, button2, button3));
        }
    }

    /* JADX INFO: renamed from: V1.e$l */
    /* JADX INFO: compiled from: BasePaywallFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "it", "Le7/E;", "invoke", "(Ljava/lang/Object;)V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class l extends Lambda implements Function1<Object, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ View f10696e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Button f10697i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ Button f10698j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ Button f10699k;

        /* JADX INFO: renamed from: l */
        public final /* synthetic */ BasePaywallFragment f10700l;

        /* JADX INFO: renamed from: V1.e$l$a */
        /* JADX INFO: compiled from: BasePaywallFragment.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10177a<Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ BasePaywallFragment f10701e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ Button f10702i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ Button f10703j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ Button f10704k;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(BasePaywallFragment basePaywallFragment, Button button, Button button2, Button button3) {
                super(0);
                this.f10701e = basePaywallFragment;
                this.f10702i = button;
                this.f10703j = button2;
                this.f10704k = button3;
            }

            @Override // p488t7.InterfaceC10177a
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f31232a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                BasePaywallFragment basePaywallFragment = this.f10701e;
                basePaywallFragment.m12131J(this.f10702i, basePaywallFragment.mo12138w());
                VisibilityExtensions.m13035b(this.f10703j, false, 1, null);
                this.f10701e.m12128E(this.f10704k);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public l(View view, Button button, Button button2, Button button3, BasePaywallFragment basePaywallFragment) {
            super(1);
            this.f10696e = view;
            this.f10697i = button;
            this.f10698j = button2;
            this.f10699k = button3;
            this.f10700l = basePaywallFragment;
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Object obj) {
            invoke2(obj);
            return Unit.f31232a;
        }

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$ArrayArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(Object it) {
            Intrinsics3.m34267g(it, "it");
            Animation animation = Animation.f32811a;
            View[] viewArr = {this.f10696e};
            Button button = this.f10697i;
            Button button2 = this.f10698j;
            Button button3 = this.f10699k;
            animation.m29574o(viewArr, true, new View[]{button, button2, button3}, true, new a(this.f10700l, button, button2, button3));
        }
    }

    /* JADX INFO: renamed from: V1.e$m */
    /* JADX INFO: compiled from: BasePaywallFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "it", "Le7/E;", "invoke", "(Ljava/lang/Object;)V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class m extends Lambda implements Function1<Object, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ View f10705e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Button f10706i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ Button f10707j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ Button f10708k;

        /* JADX INFO: renamed from: l */
        public final /* synthetic */ BasePaywallFragment f10709l;

        /* JADX INFO: renamed from: V1.e$m$a */
        /* JADX INFO: compiled from: BasePaywallFragment.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10177a<Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ BasePaywallFragment f10710e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ Button f10711i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ Button f10712j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ Button f10713k;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(BasePaywallFragment basePaywallFragment, Button button, Button button2, Button button3) {
                super(0);
                this.f10710e = basePaywallFragment;
                this.f10711i = button;
                this.f10712j = button2;
                this.f10713k = button3;
            }

            @Override // p488t7.InterfaceC10177a
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f31232a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                BasePaywallFragment basePaywallFragment = this.f10710e;
                basePaywallFragment.m12131J(this.f10711i, basePaywallFragment.mo12138w());
                VisibilityExtensions.m13035b(this.f10712j, false, 1, null);
                this.f10710e.m12128E(this.f10713k);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public m(View view, Button button, Button button2, Button button3, BasePaywallFragment basePaywallFragment) {
            super(1);
            this.f10705e = view;
            this.f10706i = button;
            this.f10707j = button2;
            this.f10708k = button3;
            this.f10709l = basePaywallFragment;
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Object obj) {
            invoke2(obj);
            return Unit.f31232a;
        }

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$ArrayArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(Object it) {
            Intrinsics3.m34267g(it, "it");
            Animation animation = Animation.f32811a;
            View[] viewArr = {this.f10705e};
            Button button = this.f10706i;
            Button button2 = this.f10707j;
            Button button3 = this.f10708k;
            animation.m29574o(viewArr, true, new View[]{button, button2, button3}, true, new a(this.f10709l, button, button2, button3));
        }
    }

    /* JADX INFO: renamed from: V1.e$n */
    /* JADX INFO: compiled from: BasePaywallFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "it", "Le7/E;", "invoke", "(Ljava/lang/Object;)V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class n extends Lambda implements Function1<Object, Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Button f10715i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ Button f10716j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ Button f10717k;

        /* JADX INFO: renamed from: l */
        public final /* synthetic */ View f10718l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public n(Button button, Button button2, Button button3, View view) {
            super(1);
            this.f10715i = button;
            this.f10716j = button2;
            this.f10717k = button3;
            this.f10718l = view;
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Object obj) {
            invoke2(obj);
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(Object it) {
            Intrinsics3.m34267g(it, "it");
            BasePaywallFragment.this.mo12124A(this.f10715i, this.f10716j, this.f10717k, this.f10718l);
        }
    }

    /* JADX INFO: renamed from: V1.e$o */
    /* JADX INFO: compiled from: FragmentExtensions.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "T", "Landroidx/lifecycle/ViewModelProvider$Factory;", "invoke", "()Landroidx/lifecycle/ViewModelProvider$Factory;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class o extends Lambda implements InterfaceC10177a<ViewModelProvider.Factory> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f10719e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public o(String str) {
            super(0);
            this.f10719e = str;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final ViewModelProvider.Factory invoke() {
            return new ViewModelFactory(this.f10719e, false);
        }
    }

    /* JADX INFO: renamed from: V1.e$p */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/ViewModelStore;", "invoke", "()Landroidx/lifecycle/ViewModelStore;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class p extends Lambda implements InterfaceC10177a<ViewModelStore> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Fragment f10720e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public p(Fragment fragment) {
            super(0);
            this.f10720e = fragment;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final ViewModelStore invoke() {
            ViewModelStore viewModelStore = this.f10720e.requireActivity().getViewModelStore();
            Intrinsics3.m34266f(viewModelStore, "requireActivity().viewModelStore");
            return viewModelStore;
        }
    }

    /* JADX INFO: renamed from: V1.e$q */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/viewmodel/CreationExtras;", "invoke", "()Landroidx/lifecycle/viewmodel/CreationExtras;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class q extends Lambda implements InterfaceC10177a<CreationExtras> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC10177a f10721e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Fragment f10722i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public q(InterfaceC10177a interfaceC10177a, Fragment fragment) {
            super(0);
            this.f10721e = interfaceC10177a;
            this.f10722i = fragment;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final CreationExtras invoke() {
            CreationExtras creationExtras;
            InterfaceC10177a interfaceC10177a = this.f10721e;
            if (interfaceC10177a != null && (creationExtras = (CreationExtras) interfaceC10177a.invoke()) != null) {
                return creationExtras;
            }
            CreationExtras defaultViewModelCreationExtras = this.f10722i.requireActivity().getDefaultViewModelCreationExtras();
            Intrinsics3.m34266f(defaultViewModelCreationExtras, "requireActivity().defaultViewModelCreationExtras");
            return defaultViewModelCreationExtras;
        }
    }

    /* JADX INFO: renamed from: V1.e$r */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m34208d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class r extends Lambda implements InterfaceC10177a<Bus> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f10723e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public r(String str) {
            super(0);
            this.f10723e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, m3.e] */
        @Override // p488t7.InterfaceC10177a
        public final Bus invoke() {
            return DI.f41138a.m39276f(Reflection.m34216b(Bus.class), this.f10723e);
        }
    }

    public BasePaywallFragment(int i10) {
        super(i10);
        this.vm = FragmentViewModelLazy.createViewModelLazy(this, Reflection.m34216b(PromoViewModel.class), new p(this), new q(null, this), new o(null));
        this.currentPremiumState = a.Undefined;
        DI di = DI.f41138a;
        this.bus = LazyJVM.m27662b(new r(null));
        this.subscriptions = new ArrayList<>();
    }

    /* JADX INFO: renamed from: F */
    public static final void m12107F(BasePaywallFragment this$0, PromoViewModel.b.Config config, View view) {
        Intrinsics3.m34267g(this$0, "this$0");
        Intrinsics3.m34267g(config, "$config");
        FragmentActivity activity = this$0.getActivity();
        if (activity == null) {
            return;
        }
        String licenseUrl = config.getLicenseUrl();
        String activateLicenseUrl = config.getActivateLicenseUrl();
        String adBlockerUrl = config.getAdBlockerUrl();
        PromoViewModel promoViewModelM12139x = this$0.m12139x();
        EventRefererPage eventRefererPageM12136u = this$0.m12136u();
        Intrinsics3.m34264d(view);
        RelatedToLicenseExtensions.m39465a(this$0, activity, licenseUrl, adBlockerUrl, activateLicenseUrl, promoViewModelM12139x, eventRefererPageM12136u, view, this$0.new g(), this$0.new h());
    }

    /* JADX INFO: renamed from: I */
    public static final void m12108I(BasePaywallFragment this$0, PromoViewModel.b.Config config, View view) {
        Intrinsics3.m34267g(this$0, "this$0");
        Intrinsics3.m34267g(config, "$config");
        this$0.m12139x().m7880a(EventName2.GetTrialClick, this$0.m12136u());
        this$0.m12139x().m5207u();
        Navigation2 navigation2 = Navigation2.f32346a;
        FragmentActivity activity = this$0.getActivity();
        if (activity == null) {
            return;
        }
        Navigation2.m29027F(navigation2, activity, config.getActivateTrialUrl(), null, false, 12, null);
    }

    /* JADX INFO: renamed from: K */
    public static final void m12109K(BasePaywallFragment this$0, String str, PromoViewModel.b.Config config, Button positiveButton, View view) {
        Intrinsics3.m34267g(this$0, "this$0");
        Intrinsics3.m34267g(config, "$config");
        Intrinsics3.m34267g(positiveButton, "$positiveButton");
        this$0.m12139x().m7880a(EventName2.PurchaseClick, this$0.m12136u());
        this$0.m12139x().m5207u();
        if (str == null) {
            str = config.getBuyLicenseUrl();
        }
        String str2 = str;
        Navigation2 navigation2 = Navigation2.f32346a;
        FragmentActivity activity = this$0.getActivity();
        if (activity == null) {
            return;
        }
        Navigation2.m29027F(navigation2, activity, str2, positiveButton, false, 8, null);
    }

    /* JADX INFO: renamed from: O */
    public static final WindowInsetsCompat m12110O(View view, WindowInsetsCompat insets) {
        Intrinsics3.m34267g(view, "view");
        Intrinsics3.m34267g(insets, "insets");
        Insets insets2 = insets.getInsets(WindowInsetsCompat.Type.navigationBars());
        Intrinsics3.m34266f(insets2, "getInsets(...)");
        view.setPadding(view.getPaddingLeft(), view.getPaddingTop(), view.getPaddingRight(), insets2.bottom);
        return insets;
    }

    /* JADX INFO: renamed from: t */
    private final Bus m12123t() {
        return (Bus) this.bus.getValue();
    }

    /* JADX INFO: renamed from: A */
    public void mo12124A(Button positiveButton, Button neutralButton, Button alreadyPurchasedButton, View preloader) {
        Intrinsics3.m34267g(positiveButton, "positiveButton");
        Intrinsics3.m34267g(neutralButton, "neutralButton");
        Intrinsics3.m34267g(alreadyPurchasedButton, "alreadyPurchasedButton");
        Intrinsics3.m34267g(preloader, "preloader");
        FragmentActivity activity = getActivity();
        if (activity != null) {
            activity.finish();
        }
    }

    /* JADX INFO: renamed from: C */
    public final void m12126C() {
        Button button;
        a aVar = this.currentPremiumState;
        if (aVar == a.Undefined || aVar == a.Premium || (button = this.positiveButton) == null) {
            return;
        }
        m12131J(button, mo12138w());
    }

    /* JADX INFO: renamed from: D */
    public final Unit m12127D(a premiumState) {
        Intrinsics3.m34267g(premiumState, "premiumState");
        StateBox<Object, a> stateBox = this.stateBox;
        if (stateBox == null) {
            return null;
        }
        stateBox.m6853a(premiumState);
        return Unit.f31232a;
    }

    /* JADX INFO: renamed from: E */
    public final void m12128E(Button alreadyPurchasedButton) {
        Intrinsics3.m34267g(alreadyPurchasedButton, "alreadyPurchasedButton");
        final PromoViewModel.b.Config config = this.currentConfiguration;
        if (config == null) {
            return;
        }
        VisibilityExtensions.m13036c(alreadyPurchasedButton);
        alreadyPurchasedButton.setOnClickListener(new View.OnClickListener() { // from class: V1.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                BasePaywallFragment.m12107F(this.f10655e, config, view);
            }
        });
    }

    /* JADX INFO: renamed from: G */
    public final void m12129G(Button positiveButton, Button neutralButton, Button alreadyPurchasedButton, View preloader) {
        Intrinsics3.m34267g(positiveButton, "positiveButton");
        Intrinsics3.m34267g(neutralButton, "neutralButton");
        Intrinsics3.m34267g(alreadyPurchasedButton, "alreadyPurchasedButton");
        Intrinsics3.m34267g(preloader, "preloader");
        this.positiveButton = positiveButton;
        StateBoxBuilder stateBoxBuilder = new StateBoxBuilder(new Object());
        a aVar = a.Undefined;
        StateBox<Object, a> stateBoxM6857b = stateBoxBuilder.m6856a(aVar, new i(positiveButton, neutralButton, alreadyPurchasedButton, preloader)).m6856a(a.FreeTrialAvailable, new j(preloader, positiveButton, neutralButton, alreadyPurchasedButton, this)).m6856a(a.FreeTrialUnavailable, new k(preloader, positiveButton, neutralButton, alreadyPurchasedButton, this)).m6856a(a.Trial, new l(preloader, positiveButton, neutralButton, alreadyPurchasedButton, this)).m6856a(a.ExpiredLicenseOrSubscription, new m(preloader, positiveButton, neutralButton, alreadyPurchasedButton, this)).m6856a(a.Premium, new n(positiveButton, neutralButton, alreadyPurchasedButton, preloader)).m6857b();
        stateBoxM6857b.m6853a(aVar);
        this.stateBox = stateBoxM6857b;
    }

    /* JADX INFO: renamed from: H */
    public final void m12130H(Button neutralButton, CharSequence text) {
        Intrinsics3.m34267g(neutralButton, "neutralButton");
        Intrinsics3.m34267g(text, "text");
        final PromoViewModel.b.Config config = this.currentConfiguration;
        if (config == null) {
            return;
        }
        VisibilityExtensions.m13036c(neutralButton);
        neutralButton.setText(text);
        neutralButton.setOnClickListener(new View.OnClickListener() { // from class: V1.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                BasePaywallFragment.m12108I(this.f10657e, config, view);
            }
        });
    }

    /* JADX INFO: renamed from: J */
    public final void m12131J(final Button positiveButton, int textResId) {
        Intrinsics3.m34267g(positiveButton, "positiveButton");
        final PromoViewModel.b.Config config = this.currentConfiguration;
        if (config == null) {
            return;
        }
        PromoViewModel.PromotionConfig promotionConfig = this.currentPromotionConfiguration;
        PromotionCampaign campaign = promotionConfig != null ? promotionConfig.getCampaign() : null;
        String buttonText = campaign != null ? campaign.getButtonText() : null;
        final String buttonUrl = campaign != null ? campaign.getButtonUrl() : null;
        VisibilityExtensions.m13036c(positiveButton);
        if (buttonText == null || buttonUrl == null) {
            positiveButton.setText(textResId);
        } else {
            positiveButton.setText(buttonText);
        }
        positiveButton.setOnClickListener(new View.OnClickListener() { // from class: V1.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                BasePaywallFragment.m12109K(this.f10651e, buttonUrl, config, positiveButton, view);
            }
        });
    }

    /* JADX INFO: renamed from: L */
    public abstract void mo12132L(View view);

    /* JADX INFO: renamed from: M */
    public abstract void mo12133M(View view);

    /* JADX INFO: renamed from: N */
    public final void m12134N(View view) {
        ViewCompat.setOnApplyWindowInsetsListener(view.findViewById(C7990f.f27650I1), new OnApplyWindowInsetsListener() { // from class: V1.d
            @Override // androidx.core.view.OnApplyWindowInsetsListener
            public final WindowInsetsCompat onApplyWindowInsets(View view2, WindowInsetsCompat windowInsetsCompat) {
                return BasePaywallFragment.m12110O(view2, windowInsetsCompat);
            }
        });
        mo12133M(view);
    }

    /* JADX INFO: renamed from: P */
    public final a m12135P(PromoViewModel.d dVar) {
        int i10 = b.f10667a[dVar.ordinal()];
        if (i10 == 1) {
            return a.FreeTrialUnavailable;
        }
        if (i10 == 2) {
            return a.FreeTrialAvailable;
        }
        if (i10 == 3) {
            return a.Trial;
        }
        if (i10 == 4) {
            return a.Premium;
        }
        if (i10 == 5) {
            return a.ExpiredLicenseOrSubscription;
        }
        throw new NoWhenBranchMatchedException();
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        this.stateBox = null;
        this.positiveButton = null;
        Bus.a.m35008c(m12123t(), this.subscriptions, false, 2, null);
        super.onDestroyView();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics3.m34267g(view, "view");
        super.onViewCreated(view, savedInstanceState);
        m12134N(view);
        mo12132L(view);
        m12140y();
        RealTimeLiveData<OptionalHolder<PromoViewModel.PromotionConfig>> realTimeLiveDataM5204o = m12139x().m5204o();
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics3.m34266f(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        realTimeLiveDataM5204o.observe(viewLifecycleOwner, new f(new d()));
        m12139x().m5206t();
        this.subscriptions.add(m12123t().mo35002b(Reflection.m34216b(CheckActivationEvent.class), false, true, true, new e(this)));
    }

    /* JADX INFO: renamed from: u */
    public final EventRefererPage m12136u() {
        return EventRefererPage.SellingScreen;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x002f  */
    /* JADX INFO: renamed from: v */
    public final CharSequence m12137v(Context context) {
        int iIntValue;
        ExtTrialInfo extTrialInfo;
        Integer durationInDays;
        PromoViewModel.b.Config config = this.currentConfiguration;
        PlusState plusState = config != null ? config.getPlusState() : null;
        PlusState.Free free = plusState instanceof PlusState.Free ? (PlusState.Free) plusState : null;
        if (free == null || (extTrialInfo = free.getExtTrialInfo()) == null || (durationInDays = extTrialInfo.getDurationInDays()) == null) {
            iIntValue = 0;
        } else {
            Integer num = durationInDays.intValue() > 0 ? durationInDays : null;
            if (num != null) {
                iIntValue = num.intValue();
            } else {
                iIntValue = 0;
            }
        }
        return StringExtensions4.m40389c(context, C7994j.f28515i, iIntValue, C7996l.f29884ft, Integer.valueOf(iIntValue));
    }

    /* JADX INFO: renamed from: w */
    public abstract int mo12138w();

    /* JADX INFO: renamed from: x */
    public final PromoViewModel m12139x() {
        return (PromoViewModel) this.vm.getValue();
    }

    /* JADX INFO: renamed from: y */
    public final void m12140y() {
        RealTimeLiveData<PromoViewModel.b> realTimeLiveDataM5203n = m12139x().m5203n();
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics3.m34266f(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        realTimeLiveDataM5203n.observe(viewLifecycleOwner, new f(new c()));
    }

    /* JADX INFO: renamed from: z */
    public final void m12141z(CheckActivationEvent event) {
        m12123t().mo35004d(Reflection.m34216b(event.getClass()));
        m12139x().m5207u();
    }

    /* JADX INFO: renamed from: B */
    public void mo12125B(PromoViewModel.PromotionConfig promotion) {
    }
}
