package com.adguard.android.p298ui.fragment.preferences;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.Spanned;
import android.text.method.LinkMovementMethod;
import android.text.method.MovementMethod;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.DrawableRes;
import androidx.annotation.StringRes;
import androidx.core.text.HtmlCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentViewModelLazy;
import androidx.p562lifecycle.HasDefaultViewModelProviderFactory;
import androidx.p562lifecycle.LifecycleOwner;
import androidx.p562lifecycle.Observer;
import androidx.p562lifecycle.ViewModelProvider;
import androidx.p562lifecycle.ViewModelStore;
import androidx.p562lifecycle.ViewModelStoreOwner;
import androidx.p562lifecycle.viewmodel.CreationExtras;
import ch.qos.logback.core.CoreConstants;
import com.adguard.android.p298ui.activity.PromoActivity;
import com.adguard.android.p298ui.fragment.preferences.AppDetailsFragment;
import com.adguard.mobile.multikit.common.p300ui.extension.FragmentExtensions;
import com.adguard.mobile.multikit.common.p300ui.view.AnimationView;
import com.adguard.mobile.multikit.common.p300ui.view.construct.ConstructITDS;
import com.adguard.mobile.multikit.common.p300ui.view.construct.ConstructITI;
import com.adguard.mobile.multikit.common.p300ui.view.construct.ConstructITIIIIII;
import com.adguard.mobile.multikit.common.p300ui.view.construct.ConstructITS;
import com.adguard.mobile.multikit.common.telemetry.TelemetryTrackingAssistant;
import java.util.Arrays;
import kotlin.AsyncLoggerDecorator;
import kotlin.LoggerFactory;
import p025C4.DefaultDialogPackager;
import p025C4.DefaultDialogPackager2;
import p025C4.MessageViewPackager;
import p035D4.Buttons2;
import p035D4.Buttons3;
import p035D4.DialogProgressAnimation;
import p035D4.ViewConfiguration;
import p035D4.ViewConfiguration3;
import p046E5.Icon;
import p056F5.Localization;
import p115L4.PopupInterface2;
import p115L4.PopupItem;
import p115L4.PopupPackager;
import p115L4.PopupPackager2;
import p152P1.BackButtonTelemetryTrackingFragment;
import p225W4.VisibilityExtensions;
import p235X4.ViewColorStrategyExtensions;
import p255Z4.NavigationFragment;
import p266a5.Snack;
import p288c1.Statistics3;
import p315e.C7986b;
import p315e.C7989e;
import p315e.C7990f;
import p315e.C7991g;
import p315e.C7992h;
import p315e.C7996l;
import p323e7.Lazy5;
import p323e7.Lazy7;
import p323e7.LazyJVM;
import p323e7.NoWhenBranchMatchedException;
import p323e7.Tuples;
import p323e7.Tuples3;
import p323e7.Unit;
import p343g5.Clipboard;
import p343g5.Navigation2;
import p343g5.RealTimeLiveData;
import p354h5.Animation;
import p376j5.CustomizableLinkMovementMethod;
import p406m2.RequestsStatsSummaryExtensions;
import p442p5.EndImage;
import p442p5.FifthBottomImage;
import p442p5.FirstBottomImage;
import p442p5.FourthBottomImage;
import p442p5.SecondBottomImage;
import p442p5.StartImage;
import p442p5.ThirdBottomImage;
import p488t7.InterfaceC10177a;
import p506v3.DI;
import p506v3.ViewModelFactory;
import p528x3.BundleExtensions;
import p530x5.MemCache;
import p538y3.ColorExtensions;
import p539y4.Dialog;
import p539y4.DialogInterface;
import p544z.EventRefererPage;
import p554I2.AppDetailsViewModel;
import p568kotlin.Function;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.FunctionAdapter;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Ref;
import p568kotlin.jvm.internal.Ref4;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: compiled from: AppDetailsFragment.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000Ê\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 n2\u00020\u0001:\u0001oB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ!\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u001f\u0010\u001b\u001a\u00020\u000e2\u0006\u0010\u0018\u001a\u00020\n2\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ!\u0010 \u001a\u00020\u000e2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\u0006\u0010\u001f\u001a\u00020\nH\u0002¢\u0006\u0004\b \u0010!J\u001f\u0010$\u001a\u00020\u00142\u0006\u0010#\u001a\u00020\"2\u0006\u0010\u001e\u001a\u00020\u001dH\u0002¢\u0006\u0004\b$\u0010%J\u001f\u0010'\u001a\u00020\u000e2\u0006\u0010&\u001a\u00020\u00142\u0006\u0010\u001f\u001a\u00020\nH\u0002¢\u0006\u0004\b'\u0010(J\u001f\u0010-\u001a\u00020,2\u0006\u0010*\u001a\u00020)2\u0006\u0010+\u001a\u00020)H\u0003¢\u0006\u0004\b-\u0010.J\u001f\u0010/\u001a\u00020,2\u0006\u0010*\u001a\u00020)2\u0006\u0010+\u001a\u00020)H\u0003¢\u0006\u0004\b/\u0010.J\u001f\u00100\u001a\u00020,2\u0006\u0010*\u001a\u00020)2\u0006\u0010+\u001a\u00020)H\u0003¢\u0006\u0004\b0\u0010.J\u001f\u00101\u001a\u00020,2\u0006\u0010*\u001a\u00020)2\u0006\u0010+\u001a\u00020)H\u0003¢\u0006\u0004\b1\u0010.J\u001f\u00102\u001a\u00020,2\u0006\u0010*\u001a\u00020)2\u0006\u0010+\u001a\u00020)H\u0003¢\u0006\u0004\b2\u0010.J=\u00106\u001a\u00020,2\u0006\u0010*\u001a\u00020)2\u0006\u0010+\u001a\u00020)2\b\b\u0001\u00103\u001a\u00020,2\b\b\u0001\u00104\u001a\u00020,2\b\b\u0001\u00105\u001a\u00020,H\u0003¢\u0006\u0004\b6\u00107J'\u0010<\u001a\u00020\u000e*\u0002082\u0006\u00109\u001a\u00020)2\n\b\u0002\u0010;\u001a\u0004\u0018\u00010:H\u0002¢\u0006\u0004\b<\u0010=Jq\u0010G\u001a\u00020\u000e*\u0002082\u0006\u00109\u001a\u00020)2\u0006\u0010>\u001a\u00020)2\b\b\u0001\u0010?\u001a\u00020,2\b\b\u0001\u0010@\u001a\u00020,2\b\b\u0002\u0010A\u001a\u00020)2\u001a\b\u0002\u0010D\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010:\u0012\u0006\u0012\u0004\u0018\u00010C\u0018\u00010B2\u0012\u0010F\u001a\u000e\u0012\u0004\u0012\u00020)\u0012\u0004\u0012\u00020\u000e0EH\u0002¢\u0006\u0004\bG\u0010HJ/\u0010J\u001a\u00020\u000e*\u00020I2\u0006\u00109\u001a\u00020)2\u0006\u0010>\u001a\u00020)2\n\b\u0003\u0010D\u001a\u0004\u0018\u00010,H\u0002¢\u0006\u0004\bJ\u0010KJ#\u0010N\u001a\u00020\u000e*\u00020L2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010M\u001a\u00020,H\u0002¢\u0006\u0004\bN\u0010OJ+\u0010S\u001a\u00020\u000e*\u00020P2\u0006\u0010&\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010R\u001a\u00020QH\u0002¢\u0006\u0004\bS\u0010TJ7\u0010Y\u001a\u00060Uj\u0002`V*\u00060Uj\u0002`V2\u0006\u0010#\u001a\u00020\"2\b\b\u0001\u0010W\u001a\u00020,2\b\u0010X\u001a\u0004\u0018\u00010,H\u0002¢\u0006\u0004\bY\u0010ZJ7\u0010[\u001a\u00060Uj\u0002`V*\u00060Uj\u0002`V2\u0006\u0010#\u001a\u00020\"2\b\b\u0001\u0010W\u001a\u00020,2\b\u0010X\u001a\u0004\u0018\u00010\u0014H\u0002¢\u0006\u0004\b[\u0010\\R\u001b\u0010b\u001a\u00020]8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b^\u0010_\u001a\u0004\b`\u0010aR'\u0010h\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020d0c8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\be\u0010_\u001a\u0004\bf\u0010gR\u001b\u0010m\u001a\u00020i8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bj\u0010_\u001a\u0004\bk\u0010l¨\u0006p"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/preferences/AppDetailsFragment;", "LP1/j;", "<init>", "()V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "Le7/E;", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Lz/e;", "c0", "()Lz/e;", "", "packageName", "g0", "(Ljava/lang/String;)V", "option", "LI2/i$e$b;", "configuration", "n0", "(Landroid/view/View;LI2/i$e$b;)V", "LI2/i$c;", "appInfo", "sourceView", "t0", "(LI2/i$c;Landroid/view/View;)V", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "b0", "(Landroid/content/Context;LI2/i$c;)Ljava/lang/String;", "appName", "s0", "(Ljava/lang/String;Landroid/view/View;)V", "", "filteringForAppEnabled", "allowed", "", "Z", "(ZZ)I", "W", "a0", "X", "Y", "iconFilteringDisabled", "iconAllowed", "iconDisallowed", "V", "(ZZIII)I", "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS;", "checked", "", "warning", "r0", "(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS;ZLjava/lang/CharSequence;)V", "filterTrafficAllowed", "enabledIcon", "disabledIcon", "functionalityAvailable", "Le7/n;", "Landroid/text/method/MovementMethod;", "transitiveWarning", "Lkotlin/Function1;", "listener", "h0", "(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS;ZZIIZLe7/n;Lkotlin/jvm/functions/Function1;)V", "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITDS;", "p0", "(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITDS;ZZLjava/lang/Integer;)V", "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITIIIIII;", "uid", "l0", "(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITIIIIII;LI2/i$e$b;I)V", "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;", "Lc1/j;", "appStatistics", "j0", "(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;Ljava/lang/String;Ljava/lang/String;Lc1/j;)V", "Ljava/lang/StringBuilder;", "Lkotlin/text/StringBuilder;", "titleId", "value", "T", "(Ljava/lang/StringBuilder;Landroid/content/Context;ILjava/lang/Integer;)Ljava/lang/StringBuilder;", "U", "(Ljava/lang/StringBuilder;Landroid/content/Context;ILjava/lang/String;)Ljava/lang/StringBuilder;", "LI2/i;", "m", "Le7/g;", "f0", "()LI2/i;", "vm", "Lx5/n;", "LE5/b;", "n", "d0", "()Lx5/n;", "iconCache", "LF5/f;", "o", "e0", "()LF5/f;", "localization", "p", "a", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class AppDetailsFragment extends BackButtonTelemetryTrackingFragment {

    /* JADX INFO: renamed from: q */
    public static final AsyncLoggerDecorator f17718q = new AsyncLoggerDecorator(LoggerFactory.f756a.m1215b(Reflection.m34216b(AppDetailsFragment.class)));

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public final Lazy5 vm;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public final Lazy5 iconCache;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public final Lazy5 localization;

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.AppDetailsFragment$b */
    /* JADX INFO: compiled from: AppDetailsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"LI2/i$e;", "configuration", "Le7/E;", "b", "(LI2/i$e;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5071b extends Lambda implements Function1<AppDetailsViewModel.e, Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ View f17723i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ ConstructITS f17724j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ ImageView f17725k;

        /* JADX INFO: renamed from: l */
        public final /* synthetic */ TextView f17726l;

        /* JADX INFO: renamed from: m */
        public final /* synthetic */ TextView f17727m;

        /* JADX INFO: renamed from: n */
        public final /* synthetic */ ConstructITS f17728n;

        /* JADX INFO: renamed from: o */
        public final /* synthetic */ ConstructITS f17729o;

        /* JADX INFO: renamed from: p */
        public final /* synthetic */ ConstructITDS f17730p;

        /* JADX INFO: renamed from: q */
        public final /* synthetic */ ConstructITIIIIII f17731q;

        /* JADX INFO: renamed from: r */
        public final /* synthetic */ int f17732r;

        /* JADX INFO: renamed from: s */
        public final /* synthetic */ ConstructITI f17733s;

        /* JADX INFO: renamed from: t */
        public final /* synthetic */ AnimationView f17734t;

        /* JADX INFO: renamed from: u */
        public final /* synthetic */ View f17735u;

        /* JADX INFO: renamed from: v */
        public final /* synthetic */ View f17736v;

        /* JADX INFO: renamed from: w */
        public final /* synthetic */ View f17737w;

        /* JADX INFO: renamed from: x */
        public final /* synthetic */ TextView f17738x;

        /* JADX INFO: renamed from: y */
        public final /* synthetic */ View f17739y;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.AppDetailsFragment$b$a */
        /* JADX INFO: compiled from: AppDetailsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "it", "Le7/E;", "a", "(Z)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<Boolean, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ AppDetailsFragment f17740e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(AppDetailsFragment appDetailsFragment) {
                super(1);
                this.f17740e = appDetailsFragment;
            }

            /* JADX INFO: renamed from: a */
            public final void m18767a(boolean z9) {
                this.f17740e.m18754f0().m5763x(z9);
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                m18767a(bool.booleanValue());
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.AppDetailsFragment$b$b */
        /* JADX INFO: compiled from: AppDetailsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "it", "Le7/E;", "a", "(Z)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<Boolean, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ AppDetailsFragment f17741e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(AppDetailsFragment appDetailsFragment) {
                super(1);
                this.f17741e = appDetailsFragment;
            }

            /* JADX INFO: renamed from: a */
            public final void m18768a(boolean z9) {
                this.f17741e.m18754f0().m5755m(z9);
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                m18768a(bool.booleanValue());
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.AppDetailsFragment$b$c */
        /* JADX INFO: compiled from: AppDetailsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class c extends Lambda implements InterfaceC10177a<Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ AppDetailsFragment f17742e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(AppDetailsFragment appDetailsFragment) {
                super(0);
                this.f17742e = appDetailsFragment;
            }

            @Override // p488t7.InterfaceC10177a
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f31232a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                NavigationFragment.m14040p(this.f17742e, C7990f.f27752R4, null, 2, null);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5071b(View view, ConstructITS constructITS, ImageView imageView, TextView textView, TextView textView2, ConstructITS constructITS2, ConstructITS constructITS3, ConstructITDS constructITDS, ConstructITIIIIII constructITIIIIII, int i10, ConstructITI constructITI, AnimationView animationView, View view2, View view3, View view4, TextView textView3, View view5) {
            super(1);
            this.f17723i = view;
            this.f17724j = constructITS;
            this.f17725k = imageView;
            this.f17726l = textView;
            this.f17727m = textView2;
            this.f17728n = constructITS2;
            this.f17729o = constructITS3;
            this.f17730p = constructITDS;
            this.f17731q = constructITIIIIII;
            this.f17732r = i10;
            this.f17733s = constructITI;
            this.f17734t = animationView;
            this.f17735u = view2;
            this.f17736v = view3;
            this.f17737w = view4;
            this.f17738x = textView3;
            this.f17739y = view5;
        }

        /* JADX INFO: renamed from: c */
        public static final void m18765c(AppDetailsFragment this$0, AppDetailsViewModel.e configuration, View view) {
            Intrinsics3.m34267g(this$0, "this$0");
            Intrinsics3.m34267g(configuration, "$configuration");
            this$0.m18755g0(((AppDetailsViewModel.e.b) configuration).getPackageName());
        }

        /* JADX WARN: Code duplicated, block: B:36:0x00eb  */
        /* JADX WARN: Code duplicated, block: B:37:0x00fa A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:38:0x00fc  */
        /* JADX WARN: Code duplicated, block: B:44:0x0111  */
        /* JADX WARN: Code duplicated, block: B:47:0x011c  */
        /* JADX WARN: Code duplicated, block: B:48:0x0130  */
        /* JADX WARN: Code duplicated, block: B:51:0x0154  */
        /* JADX WARN: Code duplicated, block: B:52:0x015d  */
        /* JADX WARN: Code duplicated, block: B:54:0x0161  */
        /* JADX WARN: Code duplicated, block: B:56:0x017e  */
        /* JADX WARN: Code duplicated, block: B:57:0x0180  */
        /* JADX WARN: Code duplicated, block: B:59:0x01a1  */
        /* JADX WARN: Code duplicated, block: B:61:0x01a9  */
        /* JADX WARN: Code duplicated, block: B:64:0x01c4  */
        /* JADX WARN: Code duplicated, block: B:65:0x01cd A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:68:0x02ab  */
        /* JADX WARN: Code duplicated, block: B:69:0x02b3  */
        /* JADX WARN: Code duplicated, block: B:71:0x02b9  */
        /* JADX WARN: Code duplicated, block: B:76:? A[RETURN, SYNTHETIC] */
        /* JADX INFO: renamed from: b */
        public final void m18766b(final AppDetailsViewModel.e configuration) {
            Tuples tuples;
            Tuples tuplesM27680a;
            AppDetailsViewModel.b adBlockingWarning;
            Tuples tuplesM27680a2;
            Integer numValueOf;
            boolean filterTrafficAllowed;
            String packageNameForIcon;
            AppDetailsViewModel.g summaryWarning;
            Context context;
            int i10;
            Object[] objArr;
            Spanned spannedFromHtml;
            AppDetailsViewModel.h trafficFilteringWarning;
            View view;
            Intrinsics3.m34267g(configuration, "configuration");
            String string = null;
            if (Intrinsics3.m34262b(configuration, AppDetailsViewModel.e.a.f4764a)) {
                FragmentExtensions.m23993b(AppDetailsFragment.this, false, null, 3, null);
                return;
            }
            if (configuration instanceof AppDetailsViewModel.e.b) {
                AppDetailsViewModel.e.b bVar = (AppDetailsViewModel.e.b) configuration;
                AppDetailsViewModel.f httpsFilteringWarning = bVar.getHttpsFilteringWarning();
                if (httpsFilteringWarning instanceof AppDetailsViewModel.f.a) {
                    Context context2 = this.f17723i.getContext();
                    Intrinsics3.m34266f(context2, "getContext(...)");
                    int i11 = C7996l.f28859Hh;
                    tuplesM27680a = Tuples3.m27680a(i11 == 0 ? null : HtmlCompat.fromHtml(context2.getString(i11, Arrays.copyOf(new Object[]{((AppDetailsViewModel.f.a) bVar.getHttpsFilteringWarning()).getUrl()}, 1)), 63), LinkMovementMethod.getInstance());
                } else if (httpsFilteringWarning instanceof AppDetailsViewModel.f.b) {
                    tuplesM27680a = Tuples3.m27680a(AppDetailsFragment.this.getString(C7996l.f28901Ih), null);
                } else if (httpsFilteringWarning instanceof AppDetailsViewModel.f.c) {
                    tuplesM27680a = Tuples3.m27680a(AppDetailsFragment.this.getString(C7996l.f29027Lh), null);
                } else {
                    if (!(httpsFilteringWarning instanceof AppDetailsViewModel.f.d)) {
                        if (httpsFilteringWarning instanceof AppDetailsViewModel.f.e) {
                            Context context3 = this.f17723i.getContext();
                            Intrinsics3.m34266f(context3, "getContext(...)");
                            int i12 = C7996l.f28985Kh;
                            Spanned spannedFromHtml2 = i12 == 0 ? null : HtmlCompat.fromHtml(context3.getString(i12, Arrays.copyOf(new Object[]{"install_ca"}, 1)), 63);
                            ConstructITS httpsFiltering = this.f17724j;
                            Intrinsics3.m34266f(httpsFiltering, "$httpsFiltering");
                            tuplesM27680a = Tuples3.m27680a(spannedFromHtml2, new CustomizableLinkMovementMethod(httpsFiltering, (Tuples<String, ? extends InterfaceC10177a<Unit>>[]) new Tuples[]{Tuples3.m27680a("install_ca", new c(AppDetailsFragment.this))}));
                        } else {
                            if (httpsFilteringWarning != null) {
                                throw new NoWhenBranchMatchedException();
                            }
                            tuples = null;
                        }
                        adBlockingWarning = bVar.getAdBlockingWarning();
                        if (Intrinsics3.m34262b(adBlockingWarning, AppDetailsViewModel.b.a.f4757a)) {
                            tuplesM27680a2 = Tuples3.m27680a(AppDetailsFragment.this.getString(C7996l.f28559Ah), null);
                        } else {
                            if (adBlockingWarning == null) {
                                throw new NoWhenBranchMatchedException();
                            }
                            tuplesM27680a2 = null;
                        }
                        if (!bVar.getOutboundProxyEnabled() || bVar.getIntegrationEnabled()) {
                            numValueOf = null;
                        } else {
                            numValueOf = Integer.valueOf(C7996l.f29069Mh);
                        }
                        filterTrafficAllowed = bVar.getFilterTrafficAllowed();
                        packageNameForIcon = bVar.getPackageNameForIcon();
                        if (packageNameForIcon != null) {
                            this.f17725k.setImageDrawable(ViewColorStrategyExtensions.m13522c(AppDetailsFragment.this.m18753d0(), packageNameForIcon, ViewColorStrategyExtensions.m13529j(filterTrafficAllowed)));
                        } else {
                            this.f17725k.setImageResource(C7989e.f27456f0);
                        }
                        this.f17726l.setText(bVar.getAppName());
                        TextView textView = this.f17726l;
                        final AppDetailsFragment appDetailsFragment = AppDetailsFragment.this;
                        textView.setOnClickListener(new View.OnClickListener() { // from class: W1.w
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view2) {
                                AppDetailsFragment.C5071b.m18765c(appDetailsFragment, configuration, view2);
                            }
                        });
                        summaryWarning = bVar.getSummaryWarning();
                        if (summaryWarning == null) {
                            TextView summary = this.f17727m;
                            Intrinsics3.m34266f(summary, "$summary");
                            VisibilityExtensions.m13035b(summary, false, 1, null);
                        } else if (summaryWarning instanceof AppDetailsViewModel.g.a) {
                            TextView textView2 = this.f17727m;
                            context = this.f17723i.getContext();
                            Intrinsics3.m34266f(context, "getContext(...)");
                            i10 = C7996l.f28731Eh;
                            objArr = new Object[]{((AppDetailsViewModel.g.a) bVar.getSummaryWarning()).getUrl()};
                            if (i10 == 0) {
                                spannedFromHtml = null;
                            } else {
                                spannedFromHtml = HtmlCompat.fromHtml(context.getString(i10, Arrays.copyOf(objArr, 1)), 63);
                            }
                            textView2.setText(spannedFromHtml);
                            this.f17727m.setMovementMethod(LinkMovementMethod.getInstance());
                            TextView summary2 = this.f17727m;
                            Intrinsics3.m34266f(summary2, "$summary");
                            VisibilityExtensions.m13036c(summary2);
                        } else if (Intrinsics3.m34262b(summaryWarning, AppDetailsViewModel.g.b.f4792a)) {
                            this.f17727m.setText(C7996l.f28774Fh);
                            TextView summary3 = this.f17727m;
                            Intrinsics3.m34266f(summary3, "$summary");
                            VisibilityExtensions.m13036c(summary3);
                        }
                        trafficFilteringWarning = bVar.getTrafficFilteringWarning();
                        if (Intrinsics3.m34262b(trafficFilteringWarning, AppDetailsViewModel.h.a.f4793a)) {
                            string = AppDetailsFragment.this.getString(C7996l.f28688Dh);
                        } else if (trafficFilteringWarning != null) {
                            throw new NoWhenBranchMatchedException();
                        }
                        AppDetailsFragment appDetailsFragment2 = AppDetailsFragment.this;
                        ConstructITS traffic = this.f17728n;
                        Intrinsics3.m34266f(traffic, "$traffic");
                        appDetailsFragment2.m18761r0(traffic, filterTrafficAllowed, string);
                        AppDetailsFragment appDetailsFragment3 = AppDetailsFragment.this;
                        ConstructITS adBlocking = this.f17729o;
                        Intrinsics3.m34266f(adBlocking, "$adBlocking");
                        appDetailsFragment3.m18756h0(adBlocking, bVar.getBlockAdsAllowed(), filterTrafficAllowed, C7989e.f27455f, C7989e.f27460g, bVar.getFunctionalityAvailable(), tuplesM27680a2, new a(AppDetailsFragment.this));
                        AppDetailsFragment appDetailsFragment4 = AppDetailsFragment.this;
                        ConstructITS httpsFiltering2 = this.f17724j;
                        Intrinsics3.m34266f(httpsFiltering2, "$httpsFiltering");
                        appDetailsFragment4.m18756h0(httpsFiltering2, bVar.getFilterHttpsTraffic(), filterTrafficAllowed, C7989e.f27349H1, C7989e.f27354I1, bVar.getFunctionalityAvailable(), tuples, new b(AppDetailsFragment.this));
                        AppDetailsFragment appDetailsFragment5 = AppDetailsFragment.this;
                        ConstructITDS processThroughOutboundProxy = this.f17730p;
                        Intrinsics3.m34266f(processThroughOutboundProxy, "$processThroughOutboundProxy");
                        appDetailsFragment5.m18760p0(processThroughOutboundProxy, bVar.getProcessThroughOutboundProxyAllowed(), filterTrafficAllowed, numValueOf);
                        AppDetailsFragment appDetailsFragment6 = AppDetailsFragment.this;
                        ConstructITIIIIII firewall = this.f17731q;
                        Intrinsics3.m34266f(firewall, "$firewall");
                        appDetailsFragment6.m18758l0(firewall, bVar, this.f17732r);
                        AppDetailsFragment appDetailsFragment7 = AppDetailsFragment.this;
                        ConstructITI appStats = this.f17733s;
                        Intrinsics3.m34266f(appStats, "$appStats");
                        appDetailsFragment7.m18757j0(appStats, bVar.getAppName(), bVar.getPackageName(), bVar.getAppStatistics());
                        Animation animation = Animation.f32811a;
                        AnimationView progress = this.f17734t;
                        Intrinsics3.m34266f(progress, "$progress");
                        Animation.m29564q(animation, progress, new View[]{this.f17725k, this.f17728n, this.f17729o, this.f17735u, this.f17724j, this.f17736v, this.f17730p, this.f17737w, this.f17731q, this.f17738x, this.f17733s}, null, 4, null);
                        view = this.f17739y;
                        if (view != null) {
                            AppDetailsFragment.this.m18759n0(view, bVar);
                        }
                    }
                    tuplesM27680a = Tuples3.m27680a(AppDetailsFragment.this.getString(C7996l.f28943Jh), null);
                }
                tuples = tuplesM27680a;
                adBlockingWarning = bVar.getAdBlockingWarning();
                if (Intrinsics3.m34262b(adBlockingWarning, AppDetailsViewModel.b.a.f4757a)) {
                    tuplesM27680a2 = Tuples3.m27680a(AppDetailsFragment.this.getString(C7996l.f28559Ah), null);
                } else {
                    if (adBlockingWarning == null) {
                        throw new NoWhenBranchMatchedException();
                    }
                    tuplesM27680a2 = null;
                }
                if (bVar.getOutboundProxyEnabled()) {
                    numValueOf = null;
                } else {
                    numValueOf = null;
                }
                filterTrafficAllowed = bVar.getFilterTrafficAllowed();
                packageNameForIcon = bVar.getPackageNameForIcon();
                if (packageNameForIcon != null) {
                    this.f17725k.setImageDrawable(ViewColorStrategyExtensions.m13522c(AppDetailsFragment.this.m18753d0(), packageNameForIcon, ViewColorStrategyExtensions.m13529j(filterTrafficAllowed)));
                } else {
                    this.f17725k.setImageResource(C7989e.f27456f0);
                }
                this.f17726l.setText(bVar.getAppName());
                TextView textView3 = this.f17726l;
                final AppDetailsFragment appDetailsFragment8 = AppDetailsFragment.this;
                textView3.setOnClickListener(new View.OnClickListener() { // from class: W1.w
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        AppDetailsFragment.C5071b.m18765c(appDetailsFragment8, configuration, view2);
                    }
                });
                summaryWarning = bVar.getSummaryWarning();
                if (summaryWarning == null) {
                    TextView summary4 = this.f17727m;
                    Intrinsics3.m34266f(summary4, "$summary");
                    VisibilityExtensions.m13035b(summary4, false, 1, null);
                } else if (summaryWarning instanceof AppDetailsViewModel.g.a) {
                    TextView textView4 = this.f17727m;
                    context = this.f17723i.getContext();
                    Intrinsics3.m34266f(context, "getContext(...)");
                    i10 = C7996l.f28731Eh;
                    objArr = new Object[]{((AppDetailsViewModel.g.a) bVar.getSummaryWarning()).getUrl()};
                    if (i10 == 0) {
                        spannedFromHtml = null;
                    } else {
                        spannedFromHtml = HtmlCompat.fromHtml(context.getString(i10, Arrays.copyOf(objArr, 1)), 63);
                    }
                    textView4.setText(spannedFromHtml);
                    this.f17727m.setMovementMethod(LinkMovementMethod.getInstance());
                    TextView summary5 = this.f17727m;
                    Intrinsics3.m34266f(summary5, "$summary");
                    VisibilityExtensions.m13036c(summary5);
                } else if (Intrinsics3.m34262b(summaryWarning, AppDetailsViewModel.g.b.f4792a)) {
                    this.f17727m.setText(C7996l.f28774Fh);
                    TextView summary6 = this.f17727m;
                    Intrinsics3.m34266f(summary6, "$summary");
                    VisibilityExtensions.m13036c(summary6);
                }
                trafficFilteringWarning = bVar.getTrafficFilteringWarning();
                if (Intrinsics3.m34262b(trafficFilteringWarning, AppDetailsViewModel.h.a.f4793a)) {
                    string = AppDetailsFragment.this.getString(C7996l.f28688Dh);
                } else if (trafficFilteringWarning != null) {
                    throw new NoWhenBranchMatchedException();
                }
                AppDetailsFragment appDetailsFragment9 = AppDetailsFragment.this;
                ConstructITS traffic2 = this.f17728n;
                Intrinsics3.m34266f(traffic2, "$traffic");
                appDetailsFragment9.m18761r0(traffic2, filterTrafficAllowed, string);
                AppDetailsFragment appDetailsFragment10 = AppDetailsFragment.this;
                ConstructITS adBlocking2 = this.f17729o;
                Intrinsics3.m34266f(adBlocking2, "$adBlocking");
                appDetailsFragment10.m18756h0(adBlocking2, bVar.getBlockAdsAllowed(), filterTrafficAllowed, C7989e.f27455f, C7989e.f27460g, bVar.getFunctionalityAvailable(), tuplesM27680a2, new a(AppDetailsFragment.this));
                AppDetailsFragment appDetailsFragment11 = AppDetailsFragment.this;
                ConstructITS httpsFiltering3 = this.f17724j;
                Intrinsics3.m34266f(httpsFiltering3, "$httpsFiltering");
                appDetailsFragment11.m18756h0(httpsFiltering3, bVar.getFilterHttpsTraffic(), filterTrafficAllowed, C7989e.f27349H1, C7989e.f27354I1, bVar.getFunctionalityAvailable(), tuples, new b(AppDetailsFragment.this));
                AppDetailsFragment appDetailsFragment12 = AppDetailsFragment.this;
                ConstructITDS processThroughOutboundProxy2 = this.f17730p;
                Intrinsics3.m34266f(processThroughOutboundProxy2, "$processThroughOutboundProxy");
                appDetailsFragment12.m18760p0(processThroughOutboundProxy2, bVar.getProcessThroughOutboundProxyAllowed(), filterTrafficAllowed, numValueOf);
                AppDetailsFragment appDetailsFragment13 = AppDetailsFragment.this;
                ConstructITIIIIII firewall2 = this.f17731q;
                Intrinsics3.m34266f(firewall2, "$firewall");
                appDetailsFragment13.m18758l0(firewall2, bVar, this.f17732r);
                AppDetailsFragment appDetailsFragment14 = AppDetailsFragment.this;
                ConstructITI appStats2 = this.f17733s;
                Intrinsics3.m34266f(appStats2, "$appStats");
                appDetailsFragment14.m18757j0(appStats2, bVar.getAppName(), bVar.getPackageName(), bVar.getAppStatistics());
                Animation animation2 = Animation.f32811a;
                AnimationView progress2 = this.f17734t;
                Intrinsics3.m34266f(progress2, "$progress");
                Animation.m29564q(animation2, progress2, new View[]{this.f17725k, this.f17728n, this.f17729o, this.f17735u, this.f17724j, this.f17736v, this.f17730p, this.f17737w, this.f17731q, this.f17738x, this.f17733s}, null, 4, null);
                view = this.f17739y;
                if (view != null) {
                    AppDetailsFragment.this.m18759n0(view, bVar);
                }
            }
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(AppDetailsViewModel.e eVar) {
            m18766b(eVar);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.AppDetailsFragment$c */
    /* JADX INFO: compiled from: AppDetailsFragment.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class C5072c implements Observer, FunctionAdapter {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Function1 f17743a;

        public C5072c(Function1 function) {
            Intrinsics3.m34267g(function, "function");
            this.f17743a = function;
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof Observer) && (obj instanceof FunctionAdapter)) {
                return Intrinsics3.m34262b(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // p568kotlin.jvm.internal.FunctionAdapter
        public final Function<?> getFunctionDelegate() {
            return this.f17743a;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        @Override // androidx.p562lifecycle.Observer
        public final /* synthetic */ void onChanged(Object obj) {
            this.f17743a.invoke(obj);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.AppDetailsFragment$d */
    /* JADX INFO: compiled from: AppDetailsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "it", "Le7/E;", "a", "(Z)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5073d extends Lambda implements Function1<Boolean, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Function1<Boolean, Unit> f17744e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Function1<Boolean, Unit> f17745i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C5073d(Function1<? super Boolean, Unit> function1, Function1<? super Boolean, Unit> function2) {
            super(1);
            this.f17744e = function1;
            this.f17745i = function2;
        }

        /* JADX INFO: renamed from: a */
        public final void m18769a(boolean z9) {
            this.f17744e.invoke(Boolean.valueOf(z9));
            this.f17745i.invoke(Boolean.valueOf(z9));
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
            m18769a(bool.booleanValue());
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.AppDetailsFragment$e */
    /* JADX INFO: compiled from: AppDetailsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "it", "Le7/E;", "a", "(Z)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5074e extends Lambda implements Function1<Boolean, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ ConstructITS f17746e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ AppDetailsFragment f17747i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5074e(ConstructITS constructITS, AppDetailsFragment appDetailsFragment) {
            super(1);
            this.f17746e = constructITS;
            this.f17747i = appDetailsFragment;
        }

        /* JADX INFO: renamed from: a */
        public final void m18770a(boolean z9) {
            this.f17746e.setCheckedQuietly(false);
            Navigation2.m29032x(Navigation2.f32346a, this.f17746e.getContext(), PromoActivity.class, BundleExtensions.m39803i(new Bundle(), this.f17747i.mo9433c()), null, null, 0, 56, null);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
            m18770a(bool.booleanValue());
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.AppDetailsFragment$f */
    /* JADX INFO: compiled from: AppDetailsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5075f extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ ConstructITS f17748e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ AppDetailsFragment f17749i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5075f(ConstructITS constructITS, AppDetailsFragment appDetailsFragment) {
            super(0);
            this.f17748e = constructITS;
            this.f17749i = appDetailsFragment;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            Navigation2.m29032x(Navigation2.f32346a, this.f17748e.getContext(), PromoActivity.class, BundleExtensions.m39803i(new Bundle(), this.f17749i.mo9433c()), null, null, 0, 56, null);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.AppDetailsFragment$g */
    /* JADX INFO: compiled from: AppDetailsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "it", "Le7/E;", "a", "(Z)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5076g extends Lambda implements Function1<Boolean, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ ConstructITS f17750e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ boolean f17751i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ int f17752j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ int f17753k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5076g(ConstructITS constructITS, boolean z9, int i10, int i11) {
            super(1);
            this.f17750e = constructITS;
            this.f17751i = z9;
            this.f17752j = i10;
            this.f17753k = i11;
        }

        /* JADX INFO: renamed from: a */
        public final void m18771a(boolean z9) {
            StartImage.a.m37260a(this.f17750e, (z9 && this.f17751i) ? this.f17752j : this.f17753k, false, 2, null);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
            m18771a(bool.booleanValue());
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.AppDetailsFragment$h */
    /* JADX INFO: compiled from: AppDetailsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LL4/e;", "Le7/E;", "a", "(LL4/e;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5077h extends Lambda implements Function1<PopupPackager, Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ AppDetailsViewModel.e.b f17755i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ View f17756j;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.AppDetailsFragment$h$a */
        /* JADX INFO: compiled from: AppDetailsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LL4/c;", "Le7/E;", "a", "(LL4/c;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<PopupItem, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ AppDetailsFragment f17757e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ AppDetailsViewModel.e.b f17758i;

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.AppDetailsFragment$h$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: AppDetailsFragment.kt */
            @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class C11169a extends Lambda implements InterfaceC10177a<Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ AppDetailsFragment f17759e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ AppDetailsViewModel.e.b f17760i;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C11169a(AppDetailsFragment appDetailsFragment, AppDetailsViewModel.e.b bVar) {
                    super(0);
                    this.f17759e = appDetailsFragment;
                    this.f17760i = bVar;
                }

                @Override // p488t7.InterfaceC10177a
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.f31232a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    AppDetailsFragment appDetailsFragment = this.f17759e;
                    int[] iArr = {C7990f.f28030q5};
                    int i10 = C7990f.f27952j4;
                    Bundle bundle = new Bundle();
                    bundle.putString("package_name", this.f17760i.getPackageName());
                    Unit unit = Unit.f31232a;
                    appDetailsFragment.m14047s(iArr, i10, bundle);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(AppDetailsFragment appDetailsFragment, AppDetailsViewModel.e.b bVar) {
                super(1);
                this.f17757e = appDetailsFragment;
                this.f17758i = bVar;
            }

            /* JADX INFO: renamed from: a */
            public final void m18773a(PopupItem item) {
                Intrinsics3.m34267g(item, "$this$item");
                item.m7702f(new C11169a(this.f17757e, this.f17758i));
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(PopupItem popupItem) {
                m18773a(popupItem);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.AppDetailsFragment$h$b */
        /* JADX INFO: compiled from: AppDetailsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LL4/c;", "Le7/E;", "a", "(LL4/c;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<PopupItem, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ View f17761e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ AppDetailsFragment f17762i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ AppDetailsViewModel.e.b f17763j;

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.AppDetailsFragment$h$b$a */
            /* JADX INFO: compiled from: AppDetailsFragment.kt */
            @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class a extends Lambda implements InterfaceC10177a<Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ AppDetailsFragment f17764e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ AppDetailsViewModel.e.b f17765i;

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ View f17766j;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public a(AppDetailsFragment appDetailsFragment, AppDetailsViewModel.e.b bVar, View view) {
                    super(0);
                    this.f17764e = appDetailsFragment;
                    this.f17765i = bVar;
                    this.f17766j = view;
                }

                @Override // p488t7.InterfaceC10177a
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.f31232a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    this.f17764e.m18762s0(this.f17765i.getAppName(), this.f17766j);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(View view, AppDetailsFragment appDetailsFragment, AppDetailsViewModel.e.b bVar) {
                super(1);
                this.f17761e = view;
                this.f17762i = appDetailsFragment;
                this.f17763j = bVar;
            }

            /* JADX INFO: renamed from: a */
            public final void m18774a(PopupItem item) {
                Intrinsics3.m34267g(item, "$this$item");
                Context context = this.f17761e.getContext();
                Intrinsics3.m34266f(context, "getContext(...)");
                item.m7703g(Integer.valueOf(ColorExtensions.m40365a(context, C7986b.f27273G)));
                item.m7702f(new a(this.f17762i, this.f17763j, this.f17761e));
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(PopupItem popupItem) {
                m18774a(popupItem);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.AppDetailsFragment$h$c */
        /* JADX INFO: compiled from: AppDetailsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LL4/c;", "Le7/E;", "a", "(LL4/c;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class c extends Lambda implements Function1<PopupItem, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ AppDetailsFragment f17767e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ AppDetailsViewModel.e.b f17768i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ View f17769j;

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.AppDetailsFragment$h$c$a */
            /* JADX INFO: compiled from: AppDetailsFragment.kt */
            @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class a extends Lambda implements InterfaceC10177a<Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ AppDetailsFragment f17770e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ AppDetailsViewModel.e.b f17771i;

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ View f17772j;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public a(AppDetailsFragment appDetailsFragment, AppDetailsViewModel.e.b bVar, View view) {
                    super(0);
                    this.f17770e = appDetailsFragment;
                    this.f17771i = bVar;
                    this.f17772j = view;
                }

                @Override // p488t7.InterfaceC10177a
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.f31232a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    this.f17770e.m18763t0(this.f17771i.getAppInfo(), this.f17772j);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(AppDetailsFragment appDetailsFragment, AppDetailsViewModel.e.b bVar, View view) {
                super(1);
                this.f17767e = appDetailsFragment;
                this.f17768i = bVar;
                this.f17769j = view;
            }

            /* JADX INFO: renamed from: a */
            public final void m18775a(PopupItem item) {
                Intrinsics3.m34267g(item, "$this$item");
                item.m7702f(new a(this.f17767e, this.f17768i, this.f17769j));
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(PopupItem popupItem) {
                m18775a(popupItem);
                return Unit.f31232a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5077h(AppDetailsViewModel.e.b bVar, View view) {
            super(1);
            this.f17755i = bVar;
            this.f17756j = view;
        }

        /* JADX INFO: renamed from: a */
        public final void m18772a(PopupPackager popup) {
            Intrinsics3.m34267g(popup, "$this$popup");
            popup.m7708c(C7990f.f27860b1, new a(AppDetailsFragment.this, this.f17755i));
            popup.m7708c(C7990f.f27989m8, new b(this.f17756j, AppDetailsFragment.this, this.f17755i));
            popup.m7708c(C7990f.f28056s9, new c(AppDetailsFragment.this, this.f17755i, this.f17756j));
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(PopupPackager popupPackager) {
            m18772a(popupPackager);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.AppDetailsFragment$i */
    /* JADX INFO: compiled from: AppDetailsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "it", "Le7/E;", "a", "(Z)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5078i extends Lambda implements Function1<Boolean, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Function1<Boolean, Unit> f17773e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ AppDetailsFragment f17774i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C5078i(Function1<? super Boolean, Unit> function1, AppDetailsFragment appDetailsFragment) {
            super(1);
            this.f17773e = function1;
            this.f17774i = appDetailsFragment;
        }

        /* JADX INFO: renamed from: a */
        public final void m18776a(boolean z9) {
            this.f17773e.invoke(Boolean.valueOf(z9));
            this.f17774i.m18754f0().m5765z(z9);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
            m18776a(bool.booleanValue());
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.AppDetailsFragment$j */
    /* JADX INFO: compiled from: AppDetailsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "it", "Le7/E;", "a", "(Z)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5079j extends Lambda implements Function1<Boolean, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ ConstructITDS f17775e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ boolean f17776i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5079j(ConstructITDS constructITDS, boolean z9) {
            super(1);
            this.f17775e = constructITDS;
            this.f17776i = z9;
        }

        /* JADX INFO: renamed from: a */
        public final void m18777a(boolean z9) {
            StartImage.a.m37260a(this.f17775e, (z9 && this.f17776i) ? C7989e.f27488l2 : C7989e.f27493m2, false, 2, null);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
            m18777a(bool.booleanValue());
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.AppDetailsFragment$k */
    /* JADX INFO: compiled from: AppDetailsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "it", "Le7/E;", "a", "(Z)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5080k extends Lambda implements Function1<Boolean, Unit> {
        public C5080k() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m18778a(boolean z9) {
            AppDetailsFragment.this.m18754f0().m5764y(z9);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
            m18778a(bool.booleanValue());
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.AppDetailsFragment$l */
    /* JADX INFO: compiled from: AppDetailsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LC4/b;", "Le7/E;", "a", "(LC4/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5081l extends Lambda implements Function1<DefaultDialogPackager, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f17778e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ AppDetailsFragment f17779i;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.AppDetailsFragment$l$a */
        /* JADX INFO: compiled from: AppDetailsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"Landroid/content/Context;", "", "a", "(Landroid/content/Context;)Ljava/lang/CharSequence;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<Context, CharSequence> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ String f17780e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(String str) {
                super(1);
                this.f17780e = str;
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final CharSequence invoke(Context context) {
                Intrinsics3.m34267g(context, "$this$null");
                int i10 = C7996l.f28602Bh;
                Spanned spannedFromHtml = i10 == 0 ? null : HtmlCompat.fromHtml(context.getString(i10, Arrays.copyOf(new Object[]{this.f17780e}, 1)), 63);
                return spannedFromHtml == null ? "" : spannedFromHtml;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.AppDetailsFragment$l$b */
        /* JADX INFO: compiled from: AppDetailsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"LD4/s;", "Ly4/b;", "Le7/E;", "c", "(LD4/s;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<ViewConfiguration3<Dialog>, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ Ref f17781e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ Ref f17782i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ Ref f17783j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ Ref f17784k;

            /* JADX INFO: renamed from: l */
            public final /* synthetic */ Ref f17785l;

            /* JADX INFO: renamed from: m */
            public final /* synthetic */ AppDetailsFragment f17786m;

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.AppDetailsFragment$l$b$a */
            /* JADX INFO: compiled from: AppDetailsFragment.kt */
            @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "isChecked", "Le7/E;", "a", "(Z)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class a extends Lambda implements Function1<Boolean, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ Ref f17787e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ TextView f17788i;

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ Ref f17789j;

                /* JADX INFO: renamed from: k */
                public final /* synthetic */ Ref f17790k;

                /* JADX INFO: renamed from: l */
                public final /* synthetic */ Ref f17791l;

                /* JADX INFO: renamed from: m */
                public final /* synthetic */ Ref f17792m;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public a(Ref ref, TextView textView, Ref ref2, Ref ref3, Ref ref4, Ref ref5) {
                    super(1);
                    this.f17787e = ref;
                    this.f17788i = textView;
                    this.f17789j = ref2;
                    this.f17790k = ref3;
                    this.f17791l = ref4;
                    this.f17792m = ref5;
                }

                /* JADX INFO: renamed from: a */
                public final void m18786a(boolean z9) {
                    this.f17787e.f36704e = z9;
                    this.f17788i.setEnabled(z9 || this.f17789j.f36704e || this.f17790k.f36704e || this.f17791l.f36704e || this.f17792m.f36704e);
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                    m18786a(bool.booleanValue());
                    return Unit.f31232a;
                }
            }

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.AppDetailsFragment$l$b$b, reason: collision with other inner class name */
            /* JADX INFO: compiled from: AppDetailsFragment.kt */
            @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "isChecked", "Le7/E;", "a", "(Z)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class C11170b extends Lambda implements Function1<Boolean, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ Ref f17793e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ TextView f17794i;

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ Ref f17795j;

                /* JADX INFO: renamed from: k */
                public final /* synthetic */ Ref f17796k;

                /* JADX INFO: renamed from: l */
                public final /* synthetic */ Ref f17797l;

                /* JADX INFO: renamed from: m */
                public final /* synthetic */ Ref f17798m;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C11170b(Ref ref, TextView textView, Ref ref2, Ref ref3, Ref ref4, Ref ref5) {
                    super(1);
                    this.f17793e = ref;
                    this.f17794i = textView;
                    this.f17795j = ref2;
                    this.f17796k = ref3;
                    this.f17797l = ref4;
                    this.f17798m = ref5;
                }

                /* JADX INFO: renamed from: a */
                public final void m18787a(boolean z9) {
                    this.f17793e.f36704e = z9;
                    this.f17794i.setEnabled(this.f17795j.f36704e || z9 || this.f17796k.f36704e || this.f17797l.f36704e || this.f17798m.f36704e);
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                    m18787a(bool.booleanValue());
                    return Unit.f31232a;
                }
            }

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.AppDetailsFragment$l$b$c */
            /* JADX INFO: compiled from: AppDetailsFragment.kt */
            @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "isChecked", "Le7/E;", "a", "(Z)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class c extends Lambda implements Function1<Boolean, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ Ref f17799e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ TextView f17800i;

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ Ref f17801j;

                /* JADX INFO: renamed from: k */
                public final /* synthetic */ Ref f17802k;

                /* JADX INFO: renamed from: l */
                public final /* synthetic */ Ref f17803l;

                /* JADX INFO: renamed from: m */
                public final /* synthetic */ Ref f17804m;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public c(Ref ref, TextView textView, Ref ref2, Ref ref3, Ref ref4, Ref ref5) {
                    super(1);
                    this.f17799e = ref;
                    this.f17800i = textView;
                    this.f17801j = ref2;
                    this.f17802k = ref3;
                    this.f17803l = ref4;
                    this.f17804m = ref5;
                }

                /* JADX INFO: renamed from: a */
                public final void m18788a(boolean z9) {
                    this.f17799e.f36704e = z9;
                    this.f17800i.setEnabled(this.f17801j.f36704e || this.f17802k.f36704e || z9 || this.f17803l.f36704e || this.f17804m.f36704e);
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                    m18788a(bool.booleanValue());
                    return Unit.f31232a;
                }
            }

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.AppDetailsFragment$l$b$d */
            /* JADX INFO: compiled from: AppDetailsFragment.kt */
            @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "isChecked", "Le7/E;", "a", "(Z)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class d extends Lambda implements Function1<Boolean, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ Ref f17805e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ TextView f17806i;

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ Ref f17807j;

                /* JADX INFO: renamed from: k */
                public final /* synthetic */ Ref f17808k;

                /* JADX INFO: renamed from: l */
                public final /* synthetic */ Ref f17809l;

                /* JADX INFO: renamed from: m */
                public final /* synthetic */ Ref f17810m;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public d(Ref ref, TextView textView, Ref ref2, Ref ref3, Ref ref4, Ref ref5) {
                    super(1);
                    this.f17805e = ref;
                    this.f17806i = textView;
                    this.f17807j = ref2;
                    this.f17808k = ref3;
                    this.f17809l = ref4;
                    this.f17810m = ref5;
                }

                /* JADX INFO: renamed from: a */
                public final void m18789a(boolean z9) {
                    this.f17805e.f36704e = z9;
                    this.f17806i.setEnabled(this.f17807j.f36704e || this.f17808k.f36704e || this.f17809l.f36704e || z9 || this.f17810m.f36704e);
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                    m18789a(bool.booleanValue());
                    return Unit.f31232a;
                }
            }

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.AppDetailsFragment$l$b$e */
            /* JADX INFO: compiled from: AppDetailsFragment.kt */
            @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "isChecked", "Le7/E;", "a", "(Z)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class e extends Lambda implements Function1<Boolean, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ Ref f17811e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ TextView f17812i;

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ Ref f17813j;

                /* JADX INFO: renamed from: k */
                public final /* synthetic */ Ref f17814k;

                /* JADX INFO: renamed from: l */
                public final /* synthetic */ Ref f17815l;

                /* JADX INFO: renamed from: m */
                public final /* synthetic */ Ref f17816m;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public e(Ref ref, TextView textView, Ref ref2, Ref ref3, Ref ref4, Ref ref5) {
                    super(1);
                    this.f17811e = ref;
                    this.f17812i = textView;
                    this.f17813j = ref2;
                    this.f17814k = ref3;
                    this.f17815l = ref4;
                    this.f17816m = ref5;
                }

                /* JADX INFO: renamed from: a */
                public final void m18790a(boolean z9) {
                    this.f17811e.f36704e = z9;
                    this.f17812i.setEnabled(this.f17813j.f36704e || this.f17814k.f36704e || this.f17815l.f36704e || this.f17816m.f36704e || z9);
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                    m18790a(bool.booleanValue());
                    return Unit.f31232a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(Ref ref, Ref ref2, Ref ref3, Ref ref4, Ref ref5, AppDetailsFragment appDetailsFragment) {
                super(1);
                this.f17781e = ref;
                this.f17782i = ref2;
                this.f17783j = ref3;
                this.f17784k = ref4;
                this.f17785l = ref5;
                this.f17786m = appDetailsFragment;
            }

            /* JADX INFO: renamed from: d */
            public static final void m18783d(final Ref routing, final Ref filtering, final Ref httpsFiltering, final Ref proxyRouting, final Ref firewall, final AppDetailsFragment this$0, View view, final Dialog dialog) {
                Intrinsics3.m34267g(routing, "$routing");
                Intrinsics3.m34267g(filtering, "$filtering");
                Intrinsics3.m34267g(httpsFiltering, "$httpsFiltering");
                Intrinsics3.m34267g(proxyRouting, "$proxyRouting");
                Intrinsics3.m34267g(firewall, "$firewall");
                Intrinsics3.m34267g(this$0, "this$0");
                Intrinsics3.m34267g(view, "view");
                Intrinsics3.m34267g(dialog, "dialog");
                TextView textView = (TextView) view.findViewById(C7990f.f27584C1);
                ((ConstructITS) view.findViewById(C7990f.f28033q8)).m24350w(true, new a(routing, textView, filtering, httpsFiltering, proxyRouting, firewall));
                ((ConstructITS) view.findViewById(C7990f.f27707N3)).m24350w(true, new C11170b(filtering, textView, routing, httpsFiltering, proxyRouting, firewall));
                ((ConstructITS) view.findViewById(C7990f.f27742Q5)).m24350w(true, new c(httpsFiltering, textView, routing, filtering, proxyRouting, firewall));
                ((ConstructITS) view.findViewById(C7990f.f27711N7)).m24350w(true, new d(proxyRouting, textView, routing, filtering, httpsFiltering, firewall));
                ((ConstructITS) view.findViewById(C7990f.f27740Q3)).m24350w(true, new e(firewall, textView, routing, filtering, httpsFiltering, proxyRouting));
                textView.setOnClickListener(new View.OnClickListener() { // from class: W1.y
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        AppDetailsFragment.C5081l.b.m18784e(this$0, routing, filtering, httpsFiltering, proxyRouting, firewall, dialog, view2);
                    }
                });
            }

            /* JADX INFO: renamed from: e */
            public static final void m18784e(AppDetailsFragment this$0, Ref routing, Ref filtering, Ref httpsFiltering, Ref proxyRouting, Ref firewall, Dialog dialog, View view) {
                Intrinsics3.m34267g(this$0, "this$0");
                Intrinsics3.m34267g(routing, "$routing");
                Intrinsics3.m34267g(filtering, "$filtering");
                Intrinsics3.m34267g(httpsFiltering, "$httpsFiltering");
                Intrinsics3.m34267g(proxyRouting, "$proxyRouting");
                Intrinsics3.m34267g(firewall, "$firewall");
                Intrinsics3.m34267g(dialog, "$dialog");
                this$0.m18754f0().m5762w(routing.f36704e, filtering.f36704e, httpsFiltering.f36704e, proxyRouting.f36704e, firewall.f36704e);
                dialog.dismiss();
            }

            /* JADX INFO: renamed from: c */
            public final void m18785c(ViewConfiguration3<Dialog> customView) {
                Intrinsics3.m34267g(customView, "$this$customView");
                final Ref ref = this.f17781e;
                final Ref ref2 = this.f17782i;
                final Ref ref3 = this.f17783j;
                final Ref ref4 = this.f17784k;
                final Ref ref5 = this.f17785l;
                final AppDetailsFragment appDetailsFragment = this.f17786m;
                customView.m1806a(new ViewConfiguration() { // from class: W1.x
                    @Override // p035D4.ViewConfiguration
                    /* JADX INFO: renamed from: a */
                    public final void mo1778a(View view, DialogInterface dialogInterface) {
                        AppDetailsFragment.C5081l.b.m18783d(ref, ref2, ref3, ref4, ref5, appDetailsFragment, view, (Dialog) dialogInterface);
                    }
                });
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(ViewConfiguration3<Dialog> viewConfiguration3) {
                m18785c(viewConfiguration3);
                return Unit.f31232a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5081l(String str, AppDetailsFragment appDetailsFragment) {
            super(1);
            this.f17778e = str;
            this.f17779i = appDetailsFragment;
        }

        /* JADX INFO: renamed from: a */
        public final void m18779a(DefaultDialogPackager defaultDialog) {
            Intrinsics3.m34267g(defaultDialog, "$this$defaultDialog");
            Ref ref = new Ref();
            ref.f36704e = true;
            Ref ref2 = new Ref();
            ref2.f36704e = true;
            Ref ref3 = new Ref();
            ref3.f36704e = true;
            Ref ref4 = new Ref();
            ref4.f36704e = true;
            Ref ref5 = new Ref();
            ref5.f36704e = true;
            defaultDialog.getTitle().m29804h(C7996l.f28645Ch);
            defaultDialog.m1281o().m1317i(new a(this.f17778e));
            defaultDialog.m1298C(C7991g.f28251S4, new b(ref, ref2, ref3, ref4, ref5, this.f17779i));
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(DefaultDialogPackager defaultDialogPackager) {
            m18779a(defaultDialogPackager);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.AppDetailsFragment$m */
    /* JADX INFO: compiled from: AppDetailsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LC4/b;", "Le7/E;", "a", "(LC4/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5082m extends Lambda implements Function1<DefaultDialogPackager, Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ AppDetailsViewModel.AppInfo f17818i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ Ref4<String> f17819j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ FragmentActivity f17820k;

        /* JADX INFO: renamed from: l */
        public final /* synthetic */ View f17821l;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.AppDetailsFragment$m$a */
        /* JADX INFO: compiled from: AppDetailsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"LC4/e;", "Ly4/b;", "Le7/E;", "a", "(LC4/e;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<MessageViewPackager<Dialog>, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ AppDetailsFragment f17822e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ AppDetailsViewModel.AppInfo f17823i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ Ref4<String> f17824j;

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.AppDetailsFragment$m$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: AppDetailsFragment.kt */
            @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"Landroid/content/Context;", "", "a", "(Landroid/content/Context;)Ljava/lang/CharSequence;"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class C11171a extends Lambda implements Function1<Context, CharSequence> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ AppDetailsFragment f17825e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ AppDetailsViewModel.AppInfo f17826i;

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ Ref4<String> f17827j;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C11171a(AppDetailsFragment appDetailsFragment, AppDetailsViewModel.AppInfo appInfo, Ref4<String> ref4) {
                    super(1);
                    this.f17825e = appDetailsFragment;
                    this.f17826i = appInfo;
                    this.f17827j = ref4;
                }

                /* JADX WARN: Type inference failed for: r3v1, types: [T, java.lang.CharSequence, java.lang.String] */
                @Override // p568kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final CharSequence invoke(Context context) {
                    Intrinsics3.m34267g(context, "$this$null");
                    ?? M18751b0 = this.f17825e.m18751b0(context, this.f17826i);
                    this.f17827j.f36707e = M18751b0;
                    return M18751b0;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(AppDetailsFragment appDetailsFragment, AppDetailsViewModel.AppInfo appInfo, Ref4<String> ref4) {
                super(1);
                this.f17822e = appDetailsFragment;
                this.f17823i = appInfo;
                this.f17824j = ref4;
            }

            /* JADX INFO: renamed from: a */
            public final void m18792a(MessageViewPackager<Dialog> invoke) {
                Intrinsics3.m34267g(invoke, "$this$invoke");
                invoke.getText().m29806j(new C11171a(this.f17822e, this.f17823i, this.f17824j));
                invoke.m1312g(4);
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(MessageViewPackager<Dialog> messageViewPackager) {
                m18792a(messageViewPackager);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.AppDetailsFragment$m$b */
        /* JADX INFO: compiled from: AppDetailsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LD4/g;", "Le7/E;", "a", "(LD4/g;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<Buttons3, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ FragmentActivity f17828e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ View f17829i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ Ref4<String> f17830j;

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.AppDetailsFragment$m$b$a */
            /* JADX INFO: compiled from: AppDetailsFragment.kt */
            @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LD4/e;", "Le7/E;", "b", "(LD4/e;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class a extends Lambda implements Function1<Buttons2, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ FragmentActivity f17831e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ View f17832i;

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ Ref4<String> f17833j;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public a(FragmentActivity fragmentActivity, View view, Ref4<String> ref4) {
                    super(1);
                    this.f17831e = fragmentActivity;
                    this.f17832i = view;
                    this.f17833j = ref4;
                }

                /* JADX INFO: renamed from: c */
                public static final void m18796c(FragmentActivity activity, View view, Ref4 uiString, Dialog dialog, DialogProgressAnimation dialogProgressAnimation) {
                    Intrinsics3.m34267g(activity, "$activity");
                    Intrinsics3.m34267g(view, "$view");
                    Intrinsics3.m34267g(uiString, "$uiString");
                    Intrinsics3.m34267g(dialog, "dialog");
                    Intrinsics3.m34267g(dialogProgressAnimation, "<anonymous parameter 1>");
                    Clipboard.m28999b(Clipboard.f32337a, activity, view, (CharSequence) uiString.f36707e, 0, 8, null);
                    new Snack(view).m14362r(C7996l.f28600Bf);
                    dialog.dismiss();
                }

                /* JADX INFO: renamed from: b */
                public final void m18797b(Buttons2 neutral) {
                    Intrinsics3.m34267g(neutral, "$this$neutral");
                    neutral.getText().m29804h(C7996l.f29594Z1);
                    final FragmentActivity fragmentActivity = this.f17831e;
                    final View view = this.f17832i;
                    final Ref4<String> ref4 = this.f17833j;
                    neutral.m1757e(new DialogInterface.b() { // from class: W1.z
                        @Override // p539y4.DialogInterface.b
                        /* JADX INFO: renamed from: a */
                        public final void mo699a(DialogInterface dialogInterface, DialogProgressAnimation dialogProgressAnimation) {
                            AppDetailsFragment.C5082m.b.a.m18796c(fragmentActivity, view, ref4, (Dialog) dialogInterface, dialogProgressAnimation);
                        }
                    });
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Buttons2 buttons2) {
                    m18797b(buttons2);
                    return Unit.f31232a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(FragmentActivity fragmentActivity, View view, Ref4<String> ref4) {
                super(1);
                this.f17828e = fragmentActivity;
                this.f17829i = view;
                this.f17830j = ref4;
            }

            /* JADX INFO: renamed from: a */
            public final void m18794a(Buttons3 buttons) {
                Intrinsics3.m34267g(buttons, "$this$buttons");
                buttons.m1770o(new a(this.f17828e, this.f17829i, this.f17830j));
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Buttons3 buttons3) {
                m18794a(buttons3);
                return Unit.f31232a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5082m(AppDetailsViewModel.AppInfo appInfo, Ref4<String> ref4, FragmentActivity fragmentActivity, View view) {
            super(1);
            this.f17818i = appInfo;
            this.f17819j = ref4;
            this.f17820k = fragmentActivity;
            this.f17821l = view;
        }

        /* JADX INFO: renamed from: a */
        public final void m18791a(DefaultDialogPackager defaultDialog) {
            Intrinsics3.m34267g(defaultDialog, "$this$defaultDialog");
            defaultDialog.getTitle().m29804h(C7996l.f29468W1);
            defaultDialog.m1281o().m1318j(new a(AppDetailsFragment.this, this.f17818i, this.f17819j));
            defaultDialog.m1296A(new b(this.f17820k, this.f17821l, this.f17819j));
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(DefaultDialogPackager defaultDialogPackager) {
            m18791a(defaultDialogPackager);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.AppDetailsFragment$n */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m34208d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5083n extends Lambda implements InterfaceC10177a<MemCache<String, Icon>> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f17834e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5083n(String str) {
            super(0);
            this.f17834e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, x5.n<java.lang.String, E5.b>] */
        @Override // p488t7.InterfaceC10177a
        public final MemCache<String, Icon> invoke() {
            return DI.f41138a.m39276f(Reflection.m34216b(MemCache.class), this.f17834e);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.AppDetailsFragment$o */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m34208d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5084o extends Lambda implements InterfaceC10177a<Localization> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f17835e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5084o(String str) {
            super(0);
            this.f17835e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [F5.f, java.lang.Object] */
        @Override // p488t7.InterfaceC10177a
        public final Localization invoke() {
            return DI.f41138a.m39276f(Reflection.m34216b(Localization.class), this.f17835e);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.AppDetailsFragment$p */
    /* JADX INFO: compiled from: FragmentExtensions.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "T", "Landroidx/lifecycle/ViewModelProvider$Factory;", "invoke", "()Landroidx/lifecycle/ViewModelProvider$Factory;", "v3/r", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5085p extends Lambda implements InterfaceC10177a<ViewModelProvider.Factory> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f17836e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5085p(String str) {
            super(0);
            this.f17836e = str;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final ViewModelProvider.Factory invoke() {
            return new ViewModelFactory(this.f17836e, false);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.AppDetailsFragment$q */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/fragment/app/Fragment;", "invoke", "()Landroidx/fragment/app/Fragment;", "v3/n", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5086q extends Lambda implements InterfaceC10177a<Fragment> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Fragment f17837e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5086q(Fragment fragment) {
            super(0);
            this.f17837e = fragment;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final Fragment invoke() {
            return this.f17837e;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.AppDetailsFragment$r */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/ViewModelStoreOwner;", "invoke", "()Landroidx/lifecycle/ViewModelStoreOwner;", "v3/o", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5087r extends Lambda implements InterfaceC10177a<ViewModelStoreOwner> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC10177a f17838e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5087r(InterfaceC10177a interfaceC10177a) {
            super(0);
            this.f17838e = interfaceC10177a;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final ViewModelStoreOwner invoke() {
            return (ViewModelStoreOwner) this.f17838e.invoke();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.AppDetailsFragment$s */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/ViewModelStore;", "invoke", "()Landroidx/lifecycle/ViewModelStore;", "v3/p", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5088s extends Lambda implements InterfaceC10177a<ViewModelStore> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Lazy5 f17839e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5088s(Lazy5 lazy5) {
            super(0);
            this.f17839e = lazy5;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final ViewModelStore invoke() {
            return FragmentViewModelLazy.m40906viewModels$lambda1(this.f17839e).getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.AppDetailsFragment$t */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/viewmodel/CreationExtras;", "invoke", "()Landroidx/lifecycle/viewmodel/CreationExtras;", "v3/q", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5089t extends Lambda implements InterfaceC10177a<CreationExtras> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC10177a f17840e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Lazy5 f17841i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5089t(InterfaceC10177a interfaceC10177a, Lazy5 lazy5) {
            super(0);
            this.f17840e = interfaceC10177a;
            this.f17841i = lazy5;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final CreationExtras invoke() {
            CreationExtras creationExtras;
            InterfaceC10177a interfaceC10177a = this.f17840e;
            if (interfaceC10177a != null && (creationExtras = (CreationExtras) interfaceC10177a.invoke()) != null) {
                return creationExtras;
            }
            ViewModelStoreOwner viewModelStoreOwnerM40906viewModels$lambda1 = FragmentViewModelLazy.m40906viewModels$lambda1(this.f17841i);
            HasDefaultViewModelProviderFactory hasDefaultViewModelProviderFactory = viewModelStoreOwnerM40906viewModels$lambda1 instanceof HasDefaultViewModelProviderFactory ? (HasDefaultViewModelProviderFactory) viewModelStoreOwnerM40906viewModels$lambda1 : null;
            return hasDefaultViewModelProviderFactory != null ? hasDefaultViewModelProviderFactory.getDefaultViewModelCreationExtras() : CreationExtras.Empty.INSTANCE;
        }
    }

    public AppDetailsFragment() {
        C5085p c5085p = new C5085p(null);
        Lazy5 lazy5M27661a = LazyJVM.m27661a(Lazy7.NONE, new C5087r(new C5086q(this)));
        this.vm = FragmentViewModelLazy.createViewModelLazy(this, Reflection.m34216b(AppDetailsViewModel.class), new C5088s(lazy5M27661a), new C5089t(null, lazy5M27661a), c5085p);
        DI di = DI.f41138a;
        this.iconCache = LazyJVM.m27662b(new C5083n(null));
        this.localization = LazyJVM.m27662b(new C5084o(null));
    }

    /* JADX INFO: renamed from: e0 */
    private final Localization m18737e0() {
        return (Localization) this.localization.getValue();
    }

    /* JADX INFO: renamed from: i0 */
    public static final void m18738i0(ConstructITS this_setUp, AppDetailsFragment this$0, View view) {
        Intrinsics3.m34267g(this_setUp, "$this_setUp");
        Intrinsics3.m34267g(this$0, "this$0");
        this_setUp.setCheckedQuietly(false);
        Navigation2.m29032x(Navigation2.f32346a, this_setUp.getContext(), PromoActivity.class, BundleExtensions.m39803i(new Bundle(), this$0.mo9433c()), null, null, 0, 56, null);
    }

    /* JADX INFO: renamed from: k0 */
    public static final void m18739k0(AppDetailsFragment this$0, String packageName, View view) {
        Intrinsics3.m34267g(this$0, "this$0");
        Intrinsics3.m34267g(packageName, "$packageName");
        int[] iArr = {C7990f.f28030q5};
        int i10 = C7990f.f27952j4;
        Bundle bundle = new Bundle();
        bundle.putString("package_name", packageName);
        Unit unit = Unit.f31232a;
        this$0.m14047s(iArr, i10, bundle);
    }

    /* JADX INFO: renamed from: m0 */
    public static final void m18740m0(AppDetailsFragment this$0, int i10, View view) {
        Intrinsics3.m34267g(this$0, "this$0");
        int i11 = C7990f.f27719O4;
        Bundle bundle = new Bundle();
        bundle.putInt("app_uid_key", i10);
        Unit unit = Unit.f31232a;
        this$0.m14045o(i11, bundle);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: o0 */
    public static final void m18741o0(PopupInterface2 popup, View view) {
        Intrinsics3.m34267g(popup, "$popup");
        popup.show();
    }

    /* JADX INFO: renamed from: q0 */
    public static final void m18742q0(AppDetailsFragment this$0, View view) {
        Intrinsics3.m34267g(this$0, "this$0");
        NavigationFragment.m14040p(this$0, C7990f.f27975l5, null, 2, null);
    }

    /* JADX INFO: renamed from: T */
    public final StringBuilder m18743T(StringBuilder sb, Context context, @StringRes int i10, Integer num) {
        if (num != null) {
            sb.append(context.getString(i10, num));
            Intrinsics3.m34266f(sb, "append(...)");
            sb.append('\n');
            Intrinsics3.m34266f(sb, "append(...)");
        }
        return sb;
    }

    /* JADX INFO: renamed from: U */
    public final StringBuilder m18744U(StringBuilder sb, Context context, @StringRes int i10, String str) {
        if (str != null && str.length() != 0) {
            sb.append(context.getString(i10, str));
        }
        return sb;
    }

    @DrawableRes
    /* JADX INFO: renamed from: V */
    public final int m18745V(boolean filteringForAppEnabled, boolean allowed, @DrawableRes int iconFilteringDisabled, @DrawableRes int iconAllowed, @DrawableRes int iconDisallowed) {
        if (filteringForAppEnabled) {
            return allowed ? iconAllowed : iconDisallowed;
        }
        return iconFilteringDisabled;
    }

    @DrawableRes
    /* JADX INFO: renamed from: W */
    public final int m18746W(boolean filteringForAppEnabled, boolean allowed) {
        return m18745V(filteringForAppEnabled, allowed, C7989e.f27338F0, C7989e.f27343G0, C7989e.f27333E0);
    }

    @DrawableRes
    /* JADX INFO: renamed from: X */
    public final int m18747X(boolean filteringForAppEnabled, boolean allowed) {
        return m18745V(filteringForAppEnabled, allowed, C7989e.f27318B0, C7989e.f27323C0, C7989e.f27313A0);
    }

    @DrawableRes
    /* JADX INFO: renamed from: Y */
    public final int m18748Y(boolean filteringForAppEnabled, boolean allowed) {
        return m18745V(filteringForAppEnabled, allowed, C7989e.f27533u2, C7989e.f27538v2, C7989e.f27528t2);
    }

    @DrawableRes
    /* JADX INFO: renamed from: Z */
    public final int m18749Z(boolean filteringForAppEnabled, boolean allowed) {
        return m18745V(filteringForAppEnabled, allowed, C7989e.f27504o3, C7989e.f27509p3, C7989e.f27499n3);
    }

    @DrawableRes
    /* JADX INFO: renamed from: a0 */
    public final int m18750a0(boolean filteringForAppEnabled, boolean allowed) {
        return m18745V(filteringForAppEnabled, allowed, C7989e.f27484k3, C7989e.f27489l3, C7989e.f27479j3);
    }

    /* JADX INFO: renamed from: b0 */
    public final String m18751b0(Context context, AppDetailsViewModel.AppInfo appInfo) {
        StringBuilder sb = new StringBuilder();
        int i10 = C7996l.f29637a2;
        Object[] objArr = {appInfo.getPackageName()};
        String string = null;
        if (i10 != 0) {
            try {
                string = context.getString(i10, Arrays.copyOf(objArr, 1));
            } catch (Throwable unused) {
            }
        }
        if (string == null) {
            string = "";
        }
        sb.append((CharSequence) string);
        Intrinsics3.m34266f(sb, "append(...)");
        sb.append('\n');
        Intrinsics3.m34266f(sb, "append(...)");
        StringBuilder sbM18744U = m18744U(m18743T(m18743T(m18743T(sb, context, C7996l.f29552Y1, appInfo.getCategory()), context, C7996l.f29722c2, Integer.valueOf(appInfo.getUid())), context, C7996l.f29680b2, Integer.valueOf(appInfo.getTargetSdk())), context, C7996l.f29765d2, appInfo.getVersionName());
        sbM18744U.append('\n');
        Intrinsics3.m34266f(sbM18744U, "append(...)");
        String string2 = m18744U(sbM18744U, context, C7996l.f29510X1, String.valueOf(appInfo.getBuildVersion())).toString();
        Intrinsics3.m34266f(string2, "toString(...)");
        return string2;
    }

    @Override // p152P1.BackButtonTelemetryTrackingFragment, com.adguard.mobile.multikit.common.telemetry.TelemetryTrackingAssistant
    /* JADX INFO: renamed from: c0, reason: merged with bridge method [inline-methods] */
    public EventRefererPage mo9433c() {
        return EventRefererPage.AppSettingsScreen;
    }

    /* JADX INFO: renamed from: d0 */
    public final MemCache<String, Icon> m18753d0() {
        return (MemCache) this.iconCache.getValue();
    }

    /* JADX INFO: renamed from: f0 */
    public final AppDetailsViewModel m18754f0() {
        return (AppDetailsViewModel) this.vm.getValue();
    }

    /* JADX INFO: renamed from: g0 */
    public final void m18755g0(String packageName) {
        Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
        intent.addCategory("android.intent.category.DEFAULT");
        intent.setData(Uri.parse("package:" + packageName));
        try {
            startActivity(intent);
        } catch (Exception e10) {
            f17718q.error("Settings activity for " + intent + " not found!", e10);
        }
    }

    /* JADX INFO: renamed from: h0 */
    public final void m18756h0(final ConstructITS constructITS, boolean z9, boolean z10, @DrawableRes int i10, @DrawableRes int i11, boolean z11, Tuples<? extends CharSequence, ? extends MovementMethod> tuples, Function1<? super Boolean, Unit> function1) {
        MovementMethod movementMethodM27667d;
        CharSequence charSequenceM27666c;
        C5076g c5076g = new C5076g(constructITS, z10, i10, i11);
        c5076g.invoke(Boolean.valueOf(z9));
        ViewColorStrategyExtensions.m13527h(constructITS, ViewColorStrategyExtensions.m13529j(z10));
        if (z11) {
            constructITS.m24350w(z9, new C5073d(c5076g, function1));
            if (tuples == null || (charSequenceM27666c = tuples.m27666c()) == null) {
                constructITS.setMiddleNote((String) null);
            } else {
                constructITS.setMiddleNote(charSequenceM27666c);
            }
            if (tuples == null || (movementMethodM27667d = tuples.m27667d()) == null) {
                return;
            }
            constructITS.setMiddleNoteMovementMethod(movementMethodM27667d);
            return;
        }
        constructITS.m24350w(false, new C5074e(constructITS, this));
        constructITS.setOnClickListener(new View.OnClickListener() { // from class: W1.u
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AppDetailsFragment.m18738i0(constructITS, this, view);
            }
        });
        Context context = constructITS.getContext();
        Intrinsics3.m34266f(context, "getContext(...)");
        String strM40367c = ColorExtensions.m40367c(ColorExtensions.m40365a(context, C7986b.f27271E), false);
        CustomizableLinkMovementMethod customizableLinkMovementMethod = new CustomizableLinkMovementMethod(constructITS, (Tuples<String, ? extends InterfaceC10177a<Unit>>[]) new Tuples[]{Tuples3.m27680a("showPromoActivity", new C5075f(constructITS, this))});
        Context context2 = constructITS.getContext();
        Intrinsics3.m34266f(context2, "getContext(...)");
        int i12 = C7996l.f29596Z3;
        constructITS.setMiddleNote(i12 != 0 ? HtmlCompat.fromHtml(context2.getString(i12, Arrays.copyOf(new Object[]{strM40367c, "showPromoActivity"}, 2)), 63) : null);
        constructITS.setMiddleNoteMovementMethod(customizableLinkMovementMethod);
    }

    /* JADX INFO: renamed from: j0 */
    public final void m18757j0(ConstructITI constructITI, String str, final String str2, Statistics3 statistics3) {
        Icon iconM39907i = m18753d0().m39907i(str2);
        StartImage.a.m37261b(constructITI, iconM39907i != null ? iconM39907i.getDrawable() : null, false, 2, null);
        constructITI.setMiddleTitle(str);
        Context context = constructITI.getContext();
        Intrinsics3.m34266f(context, "getContext(...)");
        constructITI.setMiddleSummary(RequestsStatsSummaryExtensions.m34925a(context, m18737e0(), statistics3.getFirst(), statistics3.getSecond(), statistics3.getThird()));
        EndImage.a.m37252a(constructITI, C7989e.f27476j0, false, 2, null);
        constructITI.setOnClickListener(new View.OnClickListener() { // from class: W1.s
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AppDetailsFragment.m18739k0(this.f11559e, str2, view);
            }
        });
    }

    /* JADX INFO: renamed from: l0 */
    public final void m18758l0(ConstructITIIIIII constructITIIIIII, AppDetailsViewModel.e.b bVar, final int i10) {
        boolean filterTrafficAllowed = bVar.getFilterTrafficAllowed();
        FirstBottomImage.a.m37256a(constructITIIIIII, m18749Z(filterTrafficAllowed, bVar.getWifiAccessAllowed()), false, 2, null);
        SecondBottomImage.a.m37259a(constructITIIIIII, m18750a0(filterTrafficAllowed, bVar.getWifiAccessWhenScreenIsOffAllowed()), false, 2, null);
        ThirdBottomImage.a.m37262a(constructITIIIIII, m18746W(filterTrafficAllowed, bVar.getCellularAccessAllowed()), false, 2, null);
        FourthBottomImage.a.m37257a(constructITIIIIII, m18747X(filterTrafficAllowed, bVar.getCellularAccessWhenScreenIsOffAllowed()), false, 2, null);
        FifthBottomImage.a.m37255a(constructITIIIIII, m18748Y(filterTrafficAllowed, bVar.getRoamingAccessAllowed()), false, 2, null);
        constructITIIIIII.setMiddleSummary(C7996l.f28817Gh);
        StartImage.a.m37260a(constructITIIIIII, !filterTrafficAllowed ? C7989e.f27527t1 : C7989e.f27522s1, false, 2, null);
        if (i10 != 0) {
            constructITIIIIII.setOnClickListener(new View.OnClickListener() { // from class: W1.t
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    AppDetailsFragment.m18740m0(this.f11562e, i10, view);
                }
            });
        }
    }

    /* JADX INFO: renamed from: n0 */
    public final void m18759n0(View option, AppDetailsViewModel.e.b configuration) {
        final PopupInterface2 popupInterface2M7711a = PopupPackager2.m7711a(option, C7992h.f28476a, new C5077h(configuration, option));
        option.setOnClickListener(new View.OnClickListener() { // from class: W1.v
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AppDetailsFragment.m18741o0(popupInterface2M7711a, view);
            }
        });
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics3.m34267g(inflater, "inflater");
        return inflater.inflate(C7991g.f28415r1, container, false);
    }

    @Override // p152P1.BackButtonTelemetryTrackingFragment, com.adguard.android.p298ui.fragment.BackButtonFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics3.m34267g(view, "view");
        super.onViewCreated(view, savedInstanceState);
        Bundle arguments = getArguments();
        if (arguments == null) {
            FragmentExtensions.m23993b(this, false, null, 3, null);
            return;
        }
        int i10 = arguments.getInt("uid");
        AnimationView animationView = (AnimationView) view.findViewById(C7990f.f28109x7);
        ImageView imageView = (ImageView) view.findViewById(C7990f.f27825Y0);
        ConstructITS constructITS = (ConstructITS) view.findViewById(C7990f.f27614E9);
        ConstructITS constructITS2 = (ConstructITS) view.findViewById(C7990f.f27616F0);
        View viewFindViewById = view.findViewById(C7990f.f27627G0);
        ConstructITS constructITS3 = (ConstructITS) view.findViewById(C7990f.f27742Q5);
        View viewFindViewById2 = view.findViewById(C7990f.f27753R5);
        ConstructITDS constructITDS = (ConstructITDS) view.findViewById(C7990f.f27645H7);
        View viewFindViewById3 = view.findViewById(C7990f.f27656I7);
        ConstructITIIIIII constructITIIIIII = (ConstructITIIIIII) view.findViewById(C7990f.f27740Q3);
        TextView textView = (TextView) view.findViewById(C7990f.f27883d1);
        ConstructITI constructITI = (ConstructITI) view.findViewById(C7990f.f27872c1);
        TextView textView2 = (TextView) view.findViewById(C7990f.f28133z9);
        TextView textView3 = (TextView) view.findViewById(C7990f.f27990m9);
        View viewFindViewById4 = view.findViewById(C7990f.f27944i7);
        RealTimeLiveData<AppDetailsViewModel.e> realTimeLiveDataM5758p = m18754f0().m5758p();
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics3.m34266f(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        realTimeLiveDataM5758p.observe(viewLifecycleOwner, new C5072c(new C5071b(view, constructITS3, imageView, textView2, textView3, constructITS, constructITS2, constructITDS, constructITIIIIII, i10, constructITI, animationView, viewFindViewById, viewFindViewById2, viewFindViewById3, textView, viewFindViewById4)));
        m18754f0().m5759q(i10);
        TelemetryTrackingAssistant.DefaultImpls.m23792c(this, m18754f0(), null, 1, null);
    }

    /* JADX INFO: renamed from: p0 */
    public final void m18760p0(ConstructITDS constructITDS, boolean z9, boolean z10, @StringRes Integer num) {
        C5079j c5079j = new C5079j(constructITDS, z10);
        c5079j.invoke(Boolean.valueOf(z9));
        ViewColorStrategyExtensions.m13527h(constructITDS, ViewColorStrategyExtensions.m13529j(z10));
        constructITDS.m24276u(z9, new C5078i(c5079j, this));
        if (num != null) {
            constructITDS.setMiddleNote(num.intValue());
        }
        constructITDS.setOnClickListener(new View.OnClickListener() { // from class: W1.r
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AppDetailsFragment.m18742q0(this.f11556e, view);
            }
        });
    }

    /* JADX INFO: renamed from: r0 */
    public final void m18761r0(ConstructITS constructITS, boolean z9, CharSequence charSequence) {
        StartImage.a.m37260a(constructITS, z9 ? C7989e.f27480k : C7989e.f27485l, false, 2, null);
        constructITS.m24350w(z9, new C5080k());
        if (charSequence != null) {
            constructITS.setMiddleNote(charSequence);
        }
    }

    /* JADX INFO: renamed from: s0 */
    public final void m18762s0(String appName, View sourceView) {
        FragmentActivity activity = getActivity();
        if (activity == null) {
            return;
        }
        DefaultDialogPackager2.m1302b(activity, "Reset to default dialog", null, sourceView, new C5081l(appName, this), 4, null);
    }

    /* JADX INFO: renamed from: t0 */
    public final void m18763t0(AppDetailsViewModel.AppInfo appInfo, View sourceView) {
        View view;
        FragmentActivity activity = getActivity();
        if (activity == null || (view = getView()) == null || appInfo == null) {
            return;
        }
        Ref4 ref4 = new Ref4();
        ref4.f36707e = "";
        DefaultDialogPackager2.m1302b(activity, "Show technical information for current application. Package name: " + appInfo.getPackageName(), null, sourceView, new C5082m(appInfo, ref4, activity, view), 4, null);
    }
}
