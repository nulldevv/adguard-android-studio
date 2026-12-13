package com.adguard.android.p298ui.fragment.protection;

import android.content.Context;
import android.os.Bundle;
import android.text.Spanned;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.text.HtmlCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentViewModelLazy;
import androidx.p562lifecycle.HasDefaultViewModelProviderFactory;
import androidx.p562lifecycle.LifecycleOwner;
import androidx.p562lifecycle.Observer;
import androidx.p562lifecycle.ViewModelProvider;
import androidx.p562lifecycle.ViewModelStore;
import androidx.p562lifecycle.ViewModelStoreOwner;
import androidx.p562lifecycle.viewmodel.CreationExtras;
import com.adguard.android.extension.CharSequenceExtensions;
import com.adguard.android.p298ui.activity.PromoActivity;
import com.adguard.mobile.multikit.common.p300ui.view.AnimationView;
import com.adguard.mobile.multikit.common.p300ui.view.construct.ConstructITS;
import com.adguard.mobile.multikit.common.telemetry.TelemetryTrackingAssistant;
import java.util.Arrays;
import p003A2.TransitiveWarningBundle;
import p003A2.TransitiveWarningHandler;
import p032D1.Links;
import p096J5.StateBox;
import p096J5.StateBoxBuilder;
import p152P1.BackButtonTelemetryTrackingFragment;
import p225W4.VisibilityExtensions;
import p235X4.ColorStrategy;
import p235X4.ViewColorStrategyExtensions;
import p315e.C7990f;
import p315e.C7991g;
import p315e.C7996l;
import p323e7.Lazy5;
import p323e7.Lazy7;
import p323e7.LazyJVM;
import p323e7.Unit;
import p334f7.CollectionsJVM;
import p343g5.Navigation2;
import p343g5.RealTimeLiveData;
import p354h5.Animation;
import p376j5.BoundsFixedLinkMovementMethod;
import p411m7.EnumEntries;
import p411m7.EnumEntries2;
import p488t7.InterfaceC10177a;
import p495u3.DataHashable;
import p506v3.DI;
import p506v3.ViewModelFactory;
import p528x3.BundleExtensions;
import p544z.EventRefererPage;
import p554I2.BrowsingSecurityViewModel;
import p568kotlin.Function;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.FunctionAdapter;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: compiled from: BrowsingSecurityFragment.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\u008e\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0001MB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ-\u0010\u000f\u001a\u0004\u0018\u00010\u00042\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J!\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0016\u0010\u0003J\u000f\u0010\u0017\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0017\u0010\u0003J\u0017\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001c\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001c\u0010\bJ\u000f\u0010\u001d\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001d\u0010\u0003J\u000f\u0010\u001e\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001e\u0010\u0003J\u0013\u0010\u001f\u001a\u00020\u0006*\u00020\u0004H\u0002¢\u0006\u0004\b\u001f\u0010\bJ+\u0010#\u001a\u000e\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\"0 *\u000e\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\"0 H\u0002¢\u0006\u0004\b#\u0010$J+\u0010%\u001a\u000e\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\"0 *\u000e\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\"0 H\u0002¢\u0006\u0004\b%\u0010$J+\u0010&\u001a\u000e\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\"0 *\u000e\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\"0 H\u0002¢\u0006\u0004\b&\u0010$R\u001b\u0010,\u001a\u00020'8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+R\u001b\u00101\u001a\u00020-8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b.\u0010)\u001a\u0004\b/\u00100R$\u00105\u001a\u0010\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\"\u0018\u0001028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u00104R\u0018\u00109\u001a\u0004\u0018\u0001068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u00108R\u0018\u0010=\u001a\u0004\u0018\u00010:8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b;\u0010<R\u0018\u0010A\u001a\u0004\u0018\u00010>8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b?\u0010@R\u0018\u0010D\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bB\u0010CR\u0018\u0010H\u001a\u0004\u0018\u00010E8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bF\u0010GR\u0018\u0010L\u001a\u0004\u0018\u00010I8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bJ\u0010K¨\u0006N"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/protection/BrowsingSecurityFragment;", "LP1/j;", "<init>", "()V", "Landroid/view/View;", "view", "Le7/E;", "S", "(Landroid/view/View;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Lz/e;", "N", "()Lz/e;", "onResume", "onDestroyView", "LX4/a;", "colorStrategy", "T", "(LX4/a;)V", "U", "Q", "V", "R", "LJ5/b;", "", "Lcom/adguard/android/ui/fragment/protection/BrowsingSecurityFragment$a;", "M", "(LJ5/b;)LJ5/b;", "K", "L", "LI2/o;", "m", "Le7/g;", "P", "()LI2/o;", "vm", "LD1/h;", "n", "O", "()LD1/h;", "links", "LJ5/a;", "o", "LJ5/a;", "stateBox", "Landroid/widget/ImageView;", "p", "Landroid/widget/ImageView;", "browsingSecurityIcon", "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS;", "q", "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS;", "mainSwitch", "Landroid/widget/TextView;", "r", "Landroid/widget/TextView;", "contentMessageTextView", "s", "Landroid/view/View;", "settingsWrapper", "Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;", "t", "Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;", "preloader", "LA2/b;", "u", "LA2/b;", "transitiveWarningHandler", "a", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class BrowsingSecurityFragment extends BackButtonTelemetryTrackingFragment {

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public final Lazy5 vm;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public final Lazy5 links;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public StateBox<Object, EnumC5724a> stateBox;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    public ImageView browsingSecurityIcon;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    public ConstructITS mainSwitch;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    public TextView contentMessageTextView;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    public View settingsWrapper;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    public AnimationView preloader;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    public TransitiveWarningHandler transitiveWarningHandler;

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.BrowsingSecurityFragment$a */
    /* JADX INFO: compiled from: BrowsingSecurityFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0007\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u00012\u00020\u0002B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004R\u0014\u0010\b\u001a\u00020\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/protection/BrowsingSecurityFragment$a;", "", "Lu3/c;", "<init>", "(Ljava/lang/String;I)V", "", "getDataHash", "()J", "dataHash", "Waiting", "FullFunctionalityAvailable", "FullFunctionalityUnavailable", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public enum EnumC5724a implements DataHashable {
        Waiting,
        FullFunctionalityAvailable,
        FullFunctionalityUnavailable;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntries2.m35125a(values());

        public static EnumEntries<EnumC5724a> getEntries() {
            return $ENTRIES;
        }

        public long getDataHash() {
            return ordinal();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.BrowsingSecurityFragment$b */
    /* JADX INFO: compiled from: BrowsingSecurityFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "it", "Le7/E;", "invoke", "(Ljava/lang/Object;)V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5725b extends Lambda implements Function1<Object, Unit> {

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.BrowsingSecurityFragment$b$a */
        /* JADX INFO: compiled from: BrowsingSecurityFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "it", "Le7/E;", "a", "(Z)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<Boolean, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ BrowsingSecurityFragment f20601e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(BrowsingSecurityFragment browsingSecurityFragment) {
                super(1);
                this.f20601e = browsingSecurityFragment;
            }

            /* JADX INFO: renamed from: a */
            public final void m20583a(boolean z9) {
                this.f20601e.m20577P().m6014g(z9);
                BrowsingSecurityFragment browsingSecurityFragment = this.f20601e;
                browsingSecurityFragment.m20580T(browsingSecurityFragment.m20577P().m6013f());
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                m20583a(bool.booleanValue());
                return Unit.f31232a;
            }
        }

        public C5725b() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Object obj) {
            invoke2(obj);
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(Object it) {
            Intrinsics3.m34267g(it, "it");
            ConstructITS constructITS = BrowsingSecurityFragment.this.mainSwitch;
            if (constructITS != null) {
                constructITS.m24350w(BrowsingSecurityFragment.this.m20577P().m6012e(), new a(BrowsingSecurityFragment.this));
            }
            BrowsingSecurityFragment browsingSecurityFragment = BrowsingSecurityFragment.this;
            browsingSecurityFragment.m20580T(browsingSecurityFragment.m20577P().m6013f());
            BrowsingSecurityFragment.this.m20582V();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.BrowsingSecurityFragment$c */
    /* JADX INFO: compiled from: BrowsingSecurityFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "it", "Le7/E;", "invoke", "(Ljava/lang/Object;)V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5726c extends Lambda implements Function1<Object, Unit> {

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.BrowsingSecurityFragment$c$a */
        /* JADX INFO: compiled from: BrowsingSecurityFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "it", "Le7/E;", "a", "(Z)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<Boolean, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ ConstructITS f20603e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ Context f20604i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ BrowsingSecurityFragment f20605j;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(ConstructITS constructITS, Context context, BrowsingSecurityFragment browsingSecurityFragment) {
                super(1);
                this.f20603e = constructITS;
                this.f20604i = context;
                this.f20605j = browsingSecurityFragment;
            }

            /* JADX INFO: renamed from: a */
            public final void m20584a(boolean z9) {
                this.f20603e.setCheckedQuietly(false);
                Navigation2.m29032x(Navigation2.f32346a, this.f20604i, PromoActivity.class, BundleExtensions.m39803i(new Bundle(), this.f20605j.mo9433c()), null, null, 0, 56, null);
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                m20584a(bool.booleanValue());
                return Unit.f31232a;
            }
        }

        public C5726c() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Object obj) {
            invoke2(obj);
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(Object it) {
            Intrinsics3.m34267g(it, "it");
            Context context = BrowsingSecurityFragment.this.getContext();
            if (context == null) {
                return;
            }
            ConstructITS constructITS = BrowsingSecurityFragment.this.mainSwitch;
            if (constructITS != null) {
                constructITS.m24350w(false, new a(constructITS, context, BrowsingSecurityFragment.this));
            }
            BrowsingSecurityFragment.this.m20580T(ColorStrategy.GrayedOut);
            BrowsingSecurityFragment.this.m20582V();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.BrowsingSecurityFragment$d */
    /* JADX INFO: compiled from: BrowsingSecurityFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "it", "Le7/E;", "invoke", "(Ljava/lang/Object;)V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5727d extends Lambda implements Function1<Object, Unit> {

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.BrowsingSecurityFragment$d$a */
        /* JADX INFO: compiled from: BrowsingSecurityFragment.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10177a<Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ BrowsingSecurityFragment f20607e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(BrowsingSecurityFragment browsingSecurityFragment) {
                super(0);
                this.f20607e = browsingSecurityFragment;
            }

            @Override // p488t7.InterfaceC10177a
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f31232a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                AnimationView animationView = this.f20607e.preloader;
                if (animationView != null) {
                    animationView.m24170d();
                }
                View view = this.f20607e.settingsWrapper;
                if (view != null) {
                    VisibilityExtensions.m13034a(view, true);
                }
            }
        }

        public C5727d() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Object obj) {
            invoke2(obj);
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(Object it) {
            Intrinsics3.m34267g(it, "it");
            Animation.f32811a.m29574o(new View[]{BrowsingSecurityFragment.this.settingsWrapper}, true, new View[]{BrowsingSecurityFragment.this.preloader}, true, new a(BrowsingSecurityFragment.this));
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.BrowsingSecurityFragment$e */
    /* JADX INFO: compiled from: BrowsingSecurityFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "it", "Le7/E;", "a", "(Z)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5728e extends Lambda implements Function1<Boolean, Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ View f20609i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5728e(View view) {
            super(1);
            this.f20609i = view;
        }

        /* JADX INFO: renamed from: a */
        public final void m20585a(boolean z9) {
            BrowsingSecurityFragment.this.m20581U(this.f20609i);
            TransitiveWarningHandler transitiveWarningHandler = BrowsingSecurityFragment.this.transitiveWarningHandler;
            if (transitiveWarningHandler != null) {
                transitiveWarningHandler.m105c();
            }
            EnumC5724a enumC5724a = z9 ? EnumC5724a.FullFunctionalityAvailable : EnumC5724a.FullFunctionalityUnavailable;
            StateBox stateBox = BrowsingSecurityFragment.this.stateBox;
            if (stateBox != null) {
                stateBox.m6853a(enumC5724a);
            }
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
            m20585a(bool.booleanValue());
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.BrowsingSecurityFragment$f */
    /* JADX INFO: compiled from: BrowsingSecurityFragment.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class C5729f implements Observer, FunctionAdapter {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Function1 f20610a;

        public C5729f(Function1 function) {
            Intrinsics3.m34267g(function, "function");
            this.f20610a = function;
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof Observer) && (obj instanceof FunctionAdapter)) {
                return Intrinsics3.m34262b(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // p568kotlin.jvm.internal.FunctionAdapter
        public final Function<?> getFunctionDelegate() {
            return this.f20610a;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        @Override // androidx.p562lifecycle.Observer
        public final /* synthetic */ void onChanged(Object obj) {
            this.f20610a.invoke(obj);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.BrowsingSecurityFragment$g */
    /* JADX INFO: compiled from: BrowsingSecurityFragment.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5730g extends Lambda implements InterfaceC10177a<Unit> {
        public C5730g() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            Navigation2.m29032x(Navigation2.f32346a, BrowsingSecurityFragment.this.getContext(), PromoActivity.class, BundleExtensions.m39803i(new Bundle(), BrowsingSecurityFragment.this.mo9433c()), null, null, 0, 56, null);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.BrowsingSecurityFragment$h */
    /* JADX INFO: compiled from: BrowsingSecurityFragment.kt */
    @Metadata(m34208d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class C5731h extends Lambda implements InterfaceC10177a<Boolean> {
        public C5731h() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final Boolean invoke() {
            return Boolean.valueOf(Intrinsics3.m34262b(BrowsingSecurityFragment.this.m20577P().m10155c().getValue(), Boolean.FALSE));
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.BrowsingSecurityFragment$i */
    /* JADX INFO: compiled from: BrowsingSecurityFragment.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5732i extends Lambda implements InterfaceC10177a<Unit> {
        public C5732i() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            BrowsingSecurityFragment.this.m20577P().m7881b(EventRefererPage.FullVersionRequiredForInAppBlockingToastNotification, BrowsingSecurityFragment.this.mo9433c());
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.BrowsingSecurityFragment$j */
    /* JADX INFO: compiled from: BrowsingSecurityFragment.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5733j extends Lambda implements InterfaceC10177a<Unit> {
        public C5733j() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            AnimationView animationView = BrowsingSecurityFragment.this.preloader;
            if (animationView != null) {
                animationView.m24171e();
            }
            View view = BrowsingSecurityFragment.this.settingsWrapper;
            if (view != null) {
                VisibilityExtensions.m13036c(view);
            }
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.BrowsingSecurityFragment$k */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m34208d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5734k extends Lambda implements InterfaceC10177a<Links> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f20615e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5734k(String str) {
            super(0);
            this.f20615e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [D1.h, java.lang.Object] */
        @Override // p488t7.InterfaceC10177a
        public final Links invoke() {
            return DI.f41138a.m39276f(Reflection.m34216b(Links.class), this.f20615e);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.BrowsingSecurityFragment$l */
    /* JADX INFO: compiled from: FragmentExtensions.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "T", "Landroidx/lifecycle/ViewModelProvider$Factory;", "invoke", "()Landroidx/lifecycle/ViewModelProvider$Factory;", "v3/r", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5735l extends Lambda implements InterfaceC10177a<ViewModelProvider.Factory> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f20616e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5735l(String str) {
            super(0);
            this.f20616e = str;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final ViewModelProvider.Factory invoke() {
            return new ViewModelFactory(this.f20616e, false);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.BrowsingSecurityFragment$m */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/fragment/app/Fragment;", "invoke", "()Landroidx/fragment/app/Fragment;", "v3/n", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5736m extends Lambda implements InterfaceC10177a<Fragment> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Fragment f20617e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5736m(Fragment fragment) {
            super(0);
            this.f20617e = fragment;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final Fragment invoke() {
            return this.f20617e;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.BrowsingSecurityFragment$n */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/ViewModelStoreOwner;", "invoke", "()Landroidx/lifecycle/ViewModelStoreOwner;", "v3/o", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5737n extends Lambda implements InterfaceC10177a<ViewModelStoreOwner> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC10177a f20618e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5737n(InterfaceC10177a interfaceC10177a) {
            super(0);
            this.f20618e = interfaceC10177a;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final ViewModelStoreOwner invoke() {
            return (ViewModelStoreOwner) this.f20618e.invoke();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.BrowsingSecurityFragment$o */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/ViewModelStore;", "invoke", "()Landroidx/lifecycle/ViewModelStore;", "v3/p", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5738o extends Lambda implements InterfaceC10177a<ViewModelStore> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Lazy5 f20619e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5738o(Lazy5 lazy5) {
            super(0);
            this.f20619e = lazy5;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final ViewModelStore invoke() {
            return FragmentViewModelLazy.m40906viewModels$lambda1(this.f20619e).getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.BrowsingSecurityFragment$p */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/viewmodel/CreationExtras;", "invoke", "()Landroidx/lifecycle/viewmodel/CreationExtras;", "v3/q", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5739p extends Lambda implements InterfaceC10177a<CreationExtras> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC10177a f20620e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Lazy5 f20621i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5739p(InterfaceC10177a interfaceC10177a, Lazy5 lazy5) {
            super(0);
            this.f20620e = interfaceC10177a;
            this.f20621i = lazy5;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final CreationExtras invoke() {
            CreationExtras creationExtras;
            InterfaceC10177a interfaceC10177a = this.f20620e;
            if (interfaceC10177a != null && (creationExtras = (CreationExtras) interfaceC10177a.invoke()) != null) {
                return creationExtras;
            }
            ViewModelStoreOwner viewModelStoreOwnerM40906viewModels$lambda1 = FragmentViewModelLazy.m40906viewModels$lambda1(this.f20621i);
            HasDefaultViewModelProviderFactory hasDefaultViewModelProviderFactory = viewModelStoreOwnerM40906viewModels$lambda1 instanceof HasDefaultViewModelProviderFactory ? (HasDefaultViewModelProviderFactory) viewModelStoreOwnerM40906viewModels$lambda1 : null;
            return hasDefaultViewModelProviderFactory != null ? hasDefaultViewModelProviderFactory.getDefaultViewModelCreationExtras() : CreationExtras.Empty.INSTANCE;
        }
    }

    public BrowsingSecurityFragment() {
        C5735l c5735l = new C5735l(null);
        Lazy5 lazy5M27661a = LazyJVM.m27661a(Lazy7.NONE, new C5737n(new C5736m(this)));
        this.vm = FragmentViewModelLazy.createViewModelLazy(this, Reflection.m34216b(BrowsingSecurityViewModel.class), new C5738o(lazy5M27661a), new C5739p(null, lazy5M27661a), c5735l);
        DI di = DI.f41138a;
        this.links = LazyJVM.m27662b(new C5734k(null));
    }

    /* JADX INFO: renamed from: O */
    private final Links m20571O() {
        return (Links) this.links.getValue();
    }

    /* JADX INFO: renamed from: S */
    private final void m20572S(View view) {
        RealTimeLiveData<Boolean> realTimeLiveDataM10155c = m20577P().m10155c();
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics3.m34266f(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        realTimeLiveDataM10155c.observe(viewLifecycleOwner, new C5729f(new C5728e(view)));
    }

    /* JADX INFO: renamed from: K */
    public final StateBoxBuilder<Object, EnumC5724a> m20573K(StateBoxBuilder<Object, EnumC5724a> stateBoxBuilder) {
        return stateBoxBuilder.m6856a(EnumC5724a.FullFunctionalityAvailable, new C5725b());
    }

    /* JADX INFO: renamed from: L */
    public final StateBoxBuilder<Object, EnumC5724a> m20574L(StateBoxBuilder<Object, EnumC5724a> stateBoxBuilder) {
        return stateBoxBuilder.m6856a(EnumC5724a.FullFunctionalityUnavailable, new C5726c());
    }

    /* JADX INFO: renamed from: M */
    public final StateBoxBuilder<Object, EnumC5724a> m20575M(StateBoxBuilder<Object, EnumC5724a> stateBoxBuilder) {
        return stateBoxBuilder.m6856a(EnumC5724a.Waiting, new C5727d());
    }

    @Override // p152P1.BackButtonTelemetryTrackingFragment, com.adguard.mobile.multikit.common.telemetry.TelemetryTrackingAssistant
    /* JADX INFO: renamed from: N, reason: merged with bridge method [inline-methods] */
    public EventRefererPage mo9433c() {
        return EventRefererPage.BrowserSecurityScreen;
    }

    /* JADX INFO: renamed from: P */
    public final BrowsingSecurityViewModel m20577P() {
        return (BrowsingSecurityViewModel) this.vm.getValue();
    }

    /* JADX INFO: renamed from: Q */
    public final void m20578Q() {
        this.stateBox = m20574L(m20573K(m20575M(new StateBoxBuilder<>(new Object())))).m6858c(EnumC5724a.Waiting);
    }

    /* JADX INFO: renamed from: R */
    public final void m20579R(View view) {
        this.browsingSecurityIcon = (ImageView) view.findViewById(C7990f.f27573B1);
        this.mainSwitch = (ConstructITS) view.findViewById(C7990f.f27567A6);
        this.settingsWrapper = view.findViewById(C7990f.f27679K8);
        this.preloader = (AnimationView) view.findViewById(C7990f.f28076u7);
        TextView textView = (TextView) view.findViewById(C7990f.f28082v2);
        if (textView != null) {
            Context context = textView.getContext();
            Intrinsics3.m34266f(context, "getContext(...)");
            int i10 = C7996l.f28614Bt;
            Spanned spannedFromHtml = i10 == 0 ? null : HtmlCompat.fromHtml(context.getString(i10, Arrays.copyOf(new Object[]{m20571O().mo1665v("browsing_security_screen")}, 1)), 63);
            textView.setText(spannedFromHtml != null ? CharSequenceExtensions.m16438a(spannedFromHtml) : null);
            textView.setMovementMethod(BoundsFixedLinkMovementMethod.f36036a);
        } else {
            textView = null;
        }
        this.contentMessageTextView = textView;
    }

    /* JADX INFO: renamed from: T */
    public final void m20580T(ColorStrategy colorStrategy) {
        ImageView imageView = this.browsingSecurityIcon;
        if (imageView != null) {
            ViewColorStrategyExtensions.m13526g(imageView, colorStrategy);
        }
    }

    /* JADX INFO: renamed from: U */
    public final void m20581U(View view) {
        if (this.transitiveWarningHandler != null) {
            return;
        }
        C5730g c5730g = new C5730g();
        this.transitiveWarningHandler = new TransitiveWarningHandler(view, CollectionsJVM.m28616e(new TransitiveWarningBundle(view.getContext().getText(C7996l.f28657Ct), view.getContext().getText(C7996l.f28700Dt), (InterfaceC10177a) c5730g, (InterfaceC10177a) c5730g, (InterfaceC10177a) new C5731h(), (InterfaceC10177a) null, (InterfaceC10177a) new C5732i(), 0, false, 0, 928, (DefaultConstructorMarker) null)));
    }

    /* JADX INFO: renamed from: V */
    public final void m20582V() {
        Animation.f32811a.m29574o(new View[]{this.preloader}, true, new View[]{this.settingsWrapper}, true, new C5733j());
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics3.m34267g(inflater, "inflater");
        return inflater.inflate(C7991g.f28428t0, container, false);
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        TransitiveWarningHandler transitiveWarningHandler = this.transitiveWarningHandler;
        if (transitiveWarningHandler != null) {
            transitiveWarningHandler.m104b();
        }
        this.transitiveWarningHandler = null;
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        m20577P().m10156d();
    }

    @Override // p152P1.BackButtonTelemetryTrackingFragment, com.adguard.android.p298ui.fragment.BackButtonFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics3.m34267g(view, "view");
        super.onViewCreated(view, savedInstanceState);
        m20579R(view);
        m20578Q();
        m20572S(view);
        TelemetryTrackingAssistant.DefaultImpls.m23792c(this, m20577P(), null, 1, null);
    }
}
