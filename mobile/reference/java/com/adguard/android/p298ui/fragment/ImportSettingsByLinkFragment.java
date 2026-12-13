package com.adguard.android.p298ui.fragment;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ProgressBar;
import androidx.core.app.NotificationCompat;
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
import androidx.recyclerview.widget.RecyclerView;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.android.p298ui.activity.HttpsCaActivationActivity;
import com.adguard.android.p298ui.activity.HttpsCaInstallationActivity;
import com.adguard.android.p298ui.fragment.ImportSettingsByLinkFragment;
import com.adguard.mobile.multikit.common.p300ui.extension.FragmentExtensions;
import com.adguard.mobile.multikit.common.p300ui.view.AnimationView;
import com.adguard.mobile.multikit.common.p300ui.view.collapsing.CollapsingView;
import com.adguard.mobile.multikit.common.p300ui.view.construct.ConstructITI;
import java.util.ArrayList;
import java.util.List;
import p020C.Extension;
import p025C4.DefaultDialogPackager;
import p025C4.DefaultDialogPackager2;
import p030D.FilterInfo;
import p035D4.Buttons2;
import p035D4.Buttons3;
import p035D4.DialogProgressAnimation;
import p056F5.Localization;
import p090J.CheckHttpsCaEvent;
import p152P1.BackButtonTelemetryTrackingFragment;
import p152P1.ImportSettingsByLinkEvent;
import p225W4.ShadowExtensions2;
import p266a5.Snack;
import p315e.C7989e;
import p315e.C7990f;
import p315e.C7991g;
import p315e.C7996l;
import p323e7.Lazy5;
import p323e7.Lazy7;
import p323e7.LazyJVM;
import p323e7.Tuples3;
import p323e7.Unit;
import p334f7.Collections4;
import p334f7.CollectionsJVM;
import p334f7.MapsJVM;
import p334f7._Collections;
import p343g5.Navigation2;
import p343g5.RealTimeLiveData;
import p354h5.Animation;
import p385k3.AndroidVersion;
import p404m0.DataToImport;
import p407m3.Bus;
import p407m3.SerialWorkExecutor2;
import p407m3.Threading;
import p440p3.Subscription2;
import p442p5.StartImage;
import p488t7.InterfaceC10177a;
import p488t7.InterfaceC10191o;
import p506v3.DI;
import p506v3.ViewModelFactory;
import p528x3.StringExtensions3;
import p534y.DnsFilterInfo;
import p539y4.Dialog;
import p539y4.DialogInterface;
import p554I2.ImportSettingsByLinkViewModel;
import p557N4.AbstractC1350S;
import p557N4.C1384v;
import p557N4.DividerHandlers;
import p557N4.LinearRecyclerPackager;
import p557N4.LinearRecyclerPackager2;
import p557N4.RecyclerAdapter;
import p557N4.RecyclerAssistant;
import p557N4.UniversalViewHolder;
import p568kotlin.Function;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.FunctionAdapter;
import p568kotlin.jvm.internal.FunctionReferenceImpl;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Reflection;
import p568kotlin.reflect.KClass;

/* JADX INFO: compiled from: ImportSettingsByLinkFragment.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000Ð\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\u00020\u0001:\u0003hijB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ!\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0003J)\u0010\u0017\u001a\u00020\u000e2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u00122\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001b\u001a\u00020\u000e2\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ?\u0010'\u001a\u00020\u000e2\u0006\u0010\u001d\u001a\u00020\n2\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010!\u001a\u00020 2\u0006\u0010\"\u001a\u00020\n2\u0006\u0010$\u001a\u00020#2\u0006\u0010&\u001a\u00020%H\u0002¢\u0006\u0004\b'\u0010(J\u000f\u0010)\u001a\u00020\u000eH\u0002¢\u0006\u0004\b)\u0010\u0003J\u000f\u0010*\u001a\u00020\u000eH\u0002¢\u0006\u0004\b*\u0010\u0003J\u000f\u0010+\u001a\u00020\u000eH\u0002¢\u0006\u0004\b+\u0010\u0003J\u000f\u0010,\u001a\u00020\u000eH\u0002¢\u0006\u0004\b,\u0010\u0003J\u000f\u0010-\u001a\u00020\u000eH\u0002¢\u0006\u0004\b-\u0010\u0003J\u001f\u00100\u001a\u00020/2\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010.\u001a\u00020%H\u0002¢\u0006\u0004\b0\u00101J'\u00104\u001a\u00020\u000e2\u0006\u00103\u001a\u0002022\u0006\u0010!\u001a\u00020 2\u0006\u0010$\u001a\u00020\nH\u0002¢\u0006\u0004\b4\u00105J/\u0010:\u001a\u0002092\u001e\u00108\u001a\u0010\u0012\f\b\u0001\u0012\b\u0012\u0002\b\u0003\u0018\u00010706\"\b\u0012\u0002\b\u0003\u0018\u000107H\u0002¢\u0006\u0004\b:\u0010;J\u0017\u0010=\u001a\u00020\u000e2\u0006\u0010<\u001a\u000209H\u0002¢\u0006\u0004\b=\u0010>J\u0019\u0010B\u001a\u00020A*\b\u0012\u0004\u0012\u00020@0?H\u0002¢\u0006\u0004\bB\u0010CJ\u0017\u0010F\u001a\u00020\u000e*\u00060Dj\u0002`EH\u0002¢\u0006\u0004\bF\u0010GJ\u0017\u0010H\u001a\u00020\u000e*\u00060Dj\u0002`EH\u0002¢\u0006\u0004\bH\u0010GR\u001b\u0010N\u001a\u00020I8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bJ\u0010K\u001a\u0004\bL\u0010MR\u001b\u0010S\u001a\u00020O8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bP\u0010K\u001a\u0004\bQ\u0010RR\u001b\u0010X\u001a\u00020T8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bU\u0010K\u001a\u0004\bV\u0010WR\u001b\u0010]\u001a\u00020Y8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bZ\u0010K\u001a\u0004\b[\u0010\\R$\u0010c\u001a\u0012\u0012\u0004\u0012\u00020_0^j\b\u0012\u0004\u0012\u00020_``8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\ba\u0010bR\u0016\u0010$\u001a\u00020#8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bd\u0010eR\u0016\u0010!\u001a\u00020 8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bf\u0010g¨\u0006k"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/ImportSettingsByLinkFragment;", "LP1/j;", "<init>", "()V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "Le7/E;", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onDestroyView", "", "requestCode", "resultCode", "Landroid/content/Intent;", "data", "onActivityResult", "(IILandroid/content/Intent;)V", "LP1/v0;", NotificationCompat.CATEGORY_EVENT, "Z", "(LP1/v0;)V", "preloader", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "Landroid/widget/Button;", "button", "collapsingView", "Landroid/widget/ProgressBar;", "progressBar", "LI2/L$f;", "configuration", "f0", "(Landroid/view/View;Landroidx/recyclerview/widget/RecyclerView;Landroid/widget/Button;Landroid/view/View;Landroid/widget/ProgressBar;LI2/L$f;)V", "h0", "i0", "g0", "k0", "j0", "settingsConfiguration", "LN4/Q;", "e0", "(Landroidx/recyclerview/widget/RecyclerView;LI2/L$f;)LN4/Q;", "Lm0/a;", "dataToImport", "c0", "(Lm0/a;Landroid/widget/Button;Landroid/view/View;)V", "", "LI2/L$d;", "settings", "", "T", "([LI2/L$d;)Z", "enabled", "b0", "(Z)V", "", "LC/a;", "", "l0", "(Ljava/util/List;)Ljava/lang/String;", "Ljava/lang/StringBuilder;", "Lkotlin/text/StringBuilder;", "V", "(Ljava/lang/StringBuilder;)V", "U", "Lm3/e;", "m", "Le7/g;", "A", "()Lm3/e;", "bus", "LI2/L;", "n", "Y", "()LI2/L;", "vm", "LF5/f;", "o", "W", "()LF5/f;", "localization", "Lm3/N;", "p", "X", "()Lm3/N;", "threading", "Ljava/util/ArrayList;", "Lp3/a;", "Lkotlin/collections/ArrayList;", "q", "Ljava/util/ArrayList;", "subscriptions", "r", "Landroid/widget/ProgressBar;", "s", "Landroid/widget/Button;", "a", "b", "c", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class ImportSettingsByLinkFragment extends BackButtonTelemetryTrackingFragment {

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public final Lazy5 bus;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public final Lazy5 vm;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public final Lazy5 localization;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    public final Lazy5 threading;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    public final ArrayList<Subscription2> subscriptions;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    public ProgressBar progressBar;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    public Button button;

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.ImportSettingsByLinkFragment$a */
    /* JADX INFO: compiled from: ImportSettingsByLinkFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0082\u0004\u0018\u00002\f\u0012\b\u0012\u00060\u0000R\u00020\u00020\u0001¨\u0006\u0003"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/ImportSettingsByLinkFragment$a;", "LN4/S;", "Lcom/adguard/android/ui/fragment/ImportSettingsByLinkFragment;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public final class C4701a extends AbstractC1350S<C4701a> {
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.ImportSettingsByLinkFragment$c */
    /* JADX INFO: compiled from: ImportSettingsByLinkFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0082\u0004\u0018\u00002\f\u0012\b\u0012\u00060\u0000R\u00020\u00020\u0001¨\u0006\u0003"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/ImportSettingsByLinkFragment$c;", "LN4/S;", "Lcom/adguard/android/ui/fragment/ImportSettingsByLinkFragment;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public final class C4703c extends AbstractC1350S<C4703c> {
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.ImportSettingsByLinkFragment$d */
    /* JADX INFO: compiled from: ImportSettingsByLinkFragment.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4704d extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.ImportSettingsByLinkFragment$d$a */
        /* JADX INFO: compiled from: ImportSettingsByLinkFragment.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10177a<Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ boolean f16773e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ ImportSettingsByLinkFragment f16774i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(boolean z9, ImportSettingsByLinkFragment importSettingsByLinkFragment) {
                super(0);
                this.f16773e = z9;
                this.f16774i = importSettingsByLinkFragment;
            }

            @Override // p488t7.InterfaceC10177a
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f31232a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                if (!this.f16773e) {
                    this.f16774i.m17856j0();
                    return;
                }
                Button button = this.f16774i.button;
                if (button == null) {
                    Intrinsics3.m34284x("button");
                    button = null;
                }
                button.performClick();
            }
        }

        public C4704d() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            SerialWorkExecutor2.m34952a(ImportSettingsByLinkFragment.this.m17841X().mo34953a(), new a(ImportSettingsByLinkFragment.this.m17847Y().m5031f(), ImportSettingsByLinkFragment.this));
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.ImportSettingsByLinkFragment$e */
    /* JADX INFO: compiled from: ImportSettingsByLinkFragment.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class C4705e extends FunctionReferenceImpl implements Function1<ImportSettingsByLinkEvent, Unit> {
        public C4705e(Object obj) {
            super(1, obj, ImportSettingsByLinkFragment.class, "onImportSettingsByLinkEvent", "onImportSettingsByLinkEvent(Lcom/adguard/android/ui/fragment/ImportSettingsByLinkEvent;)V", 0);
        }

        /* JADX INFO: renamed from: b */
        public final void m17862b(ImportSettingsByLinkEvent p10) {
            Intrinsics3.m34267g(p10, "p0");
            ((ImportSettingsByLinkFragment) this.receiver).m17848Z(p10);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(ImportSettingsByLinkEvent importSettingsByLinkEvent) {
            m17862b(importSettingsByLinkEvent);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.ImportSettingsByLinkFragment$f */
    /* JADX INFO: compiled from: ImportSettingsByLinkFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"LI2/L$a;", "it", "Le7/E;", "a", "(LI2/L$a;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4706f extends Lambda implements Function1<ImportSettingsByLinkViewModel.a, Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ AnimationView f16776i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ RecyclerView f16777j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ CollapsingView f16778k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4706f(AnimationView animationView, RecyclerView recyclerView, CollapsingView collapsingView) {
            super(1);
            this.f16776i = animationView;
            this.f16777j = recyclerView;
            this.f16778k = collapsingView;
        }

        /* JADX INFO: renamed from: a */
        public final void m17863a(ImportSettingsByLinkViewModel.a it) {
            Intrinsics3.m34267g(it, "it");
            if (it instanceof ImportSettingsByLinkViewModel.b) {
                ImportSettingsByLinkFragment.this.m17854h0();
                return;
            }
            if (it instanceof ImportSettingsByLinkViewModel.e) {
                ImportSettingsByLinkFragment.this.m17855i0();
                return;
            }
            if (!(it instanceof ImportSettingsByLinkViewModel.f)) {
                if (it instanceof ImportSettingsByLinkViewModel.c) {
                    ImportSettingsByLinkFragment.this.m17853g0();
                    return;
                }
                return;
            }
            ImportSettingsByLinkFragment importSettingsByLinkFragment = ImportSettingsByLinkFragment.this;
            AnimationView preloader = this.f16776i;
            Intrinsics3.m34266f(preloader, "$preloader");
            RecyclerView recyclerView = this.f16777j;
            Intrinsics3.m34266f(recyclerView, "$recyclerView");
            Button button = ImportSettingsByLinkFragment.this.button;
            if (button == null) {
                Intrinsics3.m34284x("button");
                button = null;
            }
            CollapsingView collapsingView = this.f16778k;
            Intrinsics3.m34266f(collapsingView, "$collapsingView");
            ProgressBar progressBar = ImportSettingsByLinkFragment.this.progressBar;
            if (progressBar == null) {
                Intrinsics3.m34284x("progressBar");
                progressBar = null;
            }
            importSettingsByLinkFragment.m17852f0(preloader, recyclerView, button, collapsingView, progressBar, (ImportSettingsByLinkViewModel.f) it);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(ImportSettingsByLinkViewModel.a aVar) {
            m17863a(aVar);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.ImportSettingsByLinkFragment$g */
    /* JADX INFO: compiled from: ImportSettingsByLinkFragment.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class C4707g implements Observer, FunctionAdapter {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Function1 f16779a;

        public C4707g(Function1 function) {
            Intrinsics3.m34267g(function, "function");
            this.f16779a = function;
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof Observer) && (obj instanceof FunctionAdapter)) {
                return Intrinsics3.m34262b(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // p568kotlin.jvm.internal.FunctionAdapter
        public final Function<?> getFunctionDelegate() {
            return this.f16779a;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        @Override // androidx.p562lifecycle.Observer
        public final /* synthetic */ void onChanged(Object obj) {
            this.f16779a.invoke(obj);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.ImportSettingsByLinkFragment$h */
    /* JADX INFO: compiled from: ImportSettingsByLinkFragment.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LN4/J;", "Le7/E;", "a", "(LN4/J;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4708h extends Lambda implements Function1<LinearRecyclerPackager, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ RecyclerView f16780e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ ImportSettingsByLinkFragment f16781i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ ImportSettingsByLinkViewModel.f f16782j;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.ImportSettingsByLinkFragment$h$a */
        /* JADX INFO: compiled from: ImportSettingsByLinkFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002*\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "LN4/S;", "Le7/E;", "invoke", "(Ljava/util/List;)V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<List<AbstractC1350S<?>>, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ ImportSettingsByLinkFragment f16783e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ ImportSettingsByLinkViewModel.f f16784i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ RecyclerView f16785j;

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.ImportSettingsByLinkFragment$h$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: ImportSettingsByLinkFragment.kt */
            @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"LD/a;", "it", "", "a", "(LD/a;)Ljava/lang/CharSequence;"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class C11136a extends Lambda implements Function1<FilterInfo, CharSequence> {

                /* JADX INFO: renamed from: e */
                public static final C11136a f16786e = new C11136a();

                public C11136a() {
                    super(1);
                }

                @Override // p568kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final CharSequence invoke(FilterInfo it) {
                    Intrinsics3.m34267g(it, "it");
                    return it.getUrl();
                }
            }

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.ImportSettingsByLinkFragment$h$a$b */
            /* JADX INFO: compiled from: ImportSettingsByLinkFragment.kt */
            @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Ly/b;", "it", "", "a", "(Ly/b;)Ljava/lang/CharSequence;"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class b extends Lambda implements Function1<DnsFilterInfo, CharSequence> {

                /* JADX INFO: renamed from: e */
                public static final b f16787e = new b();

                public b() {
                    super(1);
                }

                @Override // p568kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final CharSequence invoke(DnsFilterInfo it) {
                    Intrinsics3.m34267g(it, "it");
                    return it.getTitle();
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(ImportSettingsByLinkFragment importSettingsByLinkFragment, ImportSettingsByLinkViewModel.f fVar, RecyclerView recyclerView) {
                super(1);
                this.f16783e = importSettingsByLinkFragment;
                this.f16784i = fVar;
                this.f16785j = recyclerView;
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(List<AbstractC1350S<?>> list) {
                invoke2(list);
                return Unit.f31232a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(List<AbstractC1350S<?>> entities) {
                ImportSettingsByLinkViewModel.d.o extensionsEnabled;
                String str;
                Intrinsics3.m34267g(entities, "$this$entities");
                if (this.f16783e.m17844T(this.f16784i.getDefaultFilters(), this.f16784i.getCustomFilters())) {
                    ImportSettingsByLinkFragment importSettingsByLinkFragment = this.f16783e;
                    ImportSettingsByLinkViewModel.d.g defaultFilters = this.f16784i.getDefaultFilters();
                    String strM23996e = FragmentExtensions.m23996e(this.f16783e, C7996l.f29360Te, new Object[0], null, 4, null);
                    StringBuilder sb = new StringBuilder();
                    ImportSettingsByLinkViewModel.f fVar = this.f16784i;
                    ImportSettingsByLinkFragment importSettingsByLinkFragment2 = this.f16783e;
                    ImportSettingsByLinkViewModel.d.g defaultFilters2 = fVar.getDefaultFilters();
                    if (defaultFilters2 != null) {
                        sb.append(FragmentExtensions.m23996e(importSettingsByLinkFragment2, C7996l.f29937h2, new Object[0], null, 4, null));
                        importSettingsByLinkFragment2.m17846V(sb);
                        sb.append(_Collections.m28223u0(defaultFilters2.m5038b(), ", ", null, null, 0, null, null, 62, null));
                    }
                    ImportSettingsByLinkViewModel.d.e customFilters = fVar.getCustomFilters();
                    if (customFilters != null) {
                        importSettingsByLinkFragment2.m17845U(sb);
                        sb.append(FragmentExtensions.m23996e(importSettingsByLinkFragment2, C7996l.f29894g2, new Object[0], null, 4, null));
                        importSettingsByLinkFragment2.m17846V(sb);
                        sb.append(_Collections.m28223u0(customFilters.m5037a(), ", ", null, null, 0, null, C11136a.f16786e, 30, null));
                    }
                    Unit unit = Unit.f31232a;
                    entities.add(new C4702b(importSettingsByLinkFragment, defaultFilters, strM23996e, sb.toString(), Integer.valueOf(C7989e.f27455f)));
                }
                if (this.f16783e.m17844T(this.f16784i.getDnsFilters(), this.f16784i.getDnsServers())) {
                    ImportSettingsByLinkFragment importSettingsByLinkFragment3 = this.f16783e;
                    ImportSettingsByLinkViewModel.d.k dnsFilters = this.f16784i.getDnsFilters();
                    String strM23996e2 = FragmentExtensions.m23996e(this.f16783e, C7996l.f28561Aj, new Object[0], null, 4, null);
                    StringBuilder sb2 = new StringBuilder();
                    ImportSettingsByLinkViewModel.f fVar2 = this.f16784i;
                    ImportSettingsByLinkFragment importSettingsByLinkFragment4 = this.f16783e;
                    RecyclerView recyclerView = this.f16785j;
                    ImportSettingsByLinkViewModel.d.n dnsServers = fVar2.getDnsServers();
                    if (dnsServers != null) {
                        sb2.append(FragmentExtensions.m23996e(importSettingsByLinkFragment4, C7996l.f29827ef, new Object[0], null, 4, null));
                        importSettingsByLinkFragment4.m17846V(sb2);
                        String strM5037a = dnsServers.m5037a();
                        if (strM5037a != null) {
                            sb2.append(strM5037a);
                        } else {
                            sb2.append(recyclerView.getContext().getString(C7996l.f28965K2));
                        }
                    }
                    ImportSettingsByLinkViewModel.d.k dnsFilters2 = fVar2.getDnsFilters();
                    if (dnsFilters2 != null) {
                        importSettingsByLinkFragment4.m17845U(sb2);
                        sb2.append(FragmentExtensions.m23996e(importSettingsByLinkFragment4, C7996l.f30022j2, new Object[0], null, 4, null));
                        importSettingsByLinkFragment4.m17846V(sb2);
                        sb2.append(_Collections.m28223u0(dnsFilters2.m5037a(), ", ", null, null, 0, null, b.f16787e, 30, null));
                    }
                    Unit unit2 = Unit.f31232a;
                    entities.add(new C4702b(importSettingsByLinkFragment3, dnsFilters, strM23996e2, sb2.toString(), Integer.valueOf(C7989e.f27432a1)));
                }
                if (this.f16783e.m17844T(this.f16784i.getStealthModeEnabled())) {
                    ImportSettingsByLinkFragment importSettingsByLinkFragment5 = this.f16783e;
                    ImportSettingsByLinkViewModel.d.z stealthModeEnabled = this.f16784i.getStealthModeEnabled();
                    String strM23996e3 = FragmentExtensions.m23996e(this.f16783e, C7996l.f29956hf, new Object[0], null, 4, null);
                    StringBuilder sb3 = new StringBuilder();
                    ImportSettingsByLinkFragment importSettingsByLinkFragment6 = this.f16783e;
                    ImportSettingsByLinkViewModel.f fVar3 = this.f16784i;
                    if (importSettingsByLinkFragment6.m17844T(fVar3.getHideSearchQuery(), fVar3.getSendDoNotTrackSignals())) {
                        sb3.append(FragmentExtensions.m23996e(importSettingsByLinkFragment6, C7996l.f30514uf, new Object[0], null, 4, null));
                        importSettingsByLinkFragment6.m17846V(sb3);
                        ArrayList arrayList = new ArrayList();
                        if (fVar3.getHideSearchQuery() != null) {
                            arrayList.add(FragmentExtensions.m23996e(importSettingsByLinkFragment6, C7996l.f30213nf, new Object[0], null, 4, null));
                        }
                        if (fVar3.getSendDoNotTrackSignals() != null) {
                            arrayList.add(FragmentExtensions.m23996e(importSettingsByLinkFragment6, C7996l.f30428sf, new Object[0], null, 4, null));
                        }
                        sb3.append(_Collections.m28223u0(arrayList, ", ", null, null, 0, null, null, 62, null));
                    }
                    if (importSettingsByLinkFragment6.m17844T(fVar3.getThirdPartyCookieValue(), fVar3.getFirstPartyCookieValue(), fVar3.getDisableCacheForThirdPartyRequests(), fVar3.getDisableThirdPartyRequestsAuthorization())) {
                        importSettingsByLinkFragment6.m17845U(sb3);
                        str = " (";
                        sb3.append(FragmentExtensions.m23996e(importSettingsByLinkFragment6, C7996l.f30600wf, new Object[0], null, 4, null));
                        importSettingsByLinkFragment6.m17846V(sb3);
                        ArrayList arrayList2 = new ArrayList();
                        if (fVar3.getDisableThirdPartyRequestsAuthorization() != null) {
                            arrayList2.add(FragmentExtensions.m23996e(importSettingsByLinkFragment6, C7996l.f30127lf, new Object[0], null, 4, null));
                        }
                        ImportSettingsByLinkViewModel.d.p firstPartyCookieValue = fVar3.getFirstPartyCookieValue();
                        if (firstPartyCookieValue != null) {
                            arrayList2.add(FragmentExtensions.m23996e(importSettingsByLinkFragment6, C7996l.f29999if, new Object[0], null, 4, null) + str + FragmentExtensions.m23996e(importSettingsByLinkFragment6, C7996l.f29612Ze, new Object[]{firstPartyCookieValue.m5037a()}, null, 4, null) + ")");
                        }
                        ImportSettingsByLinkViewModel.d.A thirdPartyCookieValue = fVar3.getThirdPartyCookieValue();
                        if (thirdPartyCookieValue != null) {
                            arrayList2.add(FragmentExtensions.m23996e(importSettingsByLinkFragment6, C7996l.f30084kf, new Object[0], null, 4, null) + str + FragmentExtensions.m23996e(importSettingsByLinkFragment6, C7996l.f29612Ze, new Object[]{thirdPartyCookieValue.m5037a()}, null, 4, null) + ")");
                        }
                        if (fVar3.getDisableCacheForThirdPartyRequests() != null) {
                            arrayList2.add(FragmentExtensions.m23996e(importSettingsByLinkFragment6, C7996l.f30471tf, new Object[0], null, 4, null));
                        }
                        sb3.append(_Collections.m28223u0(arrayList2, ", ", null, null, 0, null, null, 62, null));
                    } else {
                        str = " (";
                    }
                    if (importSettingsByLinkFragment6.m17844T(fVar3.getBlockWebRtc(), fVar3.getBlockPushApi(), fVar3.getBlockLocation())) {
                        importSettingsByLinkFragment6.m17845U(sb3);
                        sb3.append(FragmentExtensions.m23996e(importSettingsByLinkFragment6, C7996l.f30600wf, new Object[0], null, 4, null));
                        importSettingsByLinkFragment6.m17846V(sb3);
                        ArrayList arrayList3 = new ArrayList();
                        if (fVar3.getBlockWebRtc() != null) {
                            arrayList3.add(FragmentExtensions.m23996e(importSettingsByLinkFragment6, C7996l.f29741cf, new Object[0], null, 4, null));
                        }
                        if (fVar3.getBlockPushApi() != null) {
                            arrayList3.add(FragmentExtensions.m23996e(importSettingsByLinkFragment6, C7996l.f29699bf, new Object[0], null, 4, null));
                        }
                        if (fVar3.getBlockLocation() != null) {
                            arrayList3.add(FragmentExtensions.m23996e(importSettingsByLinkFragment6, C7996l.f29656af, new Object[0], null, 4, null));
                        }
                        sb3.append(_Collections.m28223u0(arrayList3, ", ", null, null, 0, null, null, 62, null));
                    }
                    if (importSettingsByLinkFragment6.m17844T(fVar3.getHideRefererFromThirdParties(), fVar3.getHideUserAgent(), fVar3.getHideIpAddress(), fVar3.getRemoveXClientDataHeader(), fVar3.getProtectFromDpi())) {
                        importSettingsByLinkFragment6.m17845U(sb3);
                        sb3.append(FragmentExtensions.m23996e(importSettingsByLinkFragment6, C7996l.f30256of, new Object[0], null, 4, null));
                        importSettingsByLinkFragment6.m17846V(sb3);
                        ArrayList arrayList4 = new ArrayList();
                        ImportSettingsByLinkViewModel.d.r hideRefererFromThirdParties = fVar3.getHideRefererFromThirdParties();
                        if (hideRefererFromThirdParties != null) {
                            arrayList4.add(FragmentExtensions.m23996e(importSettingsByLinkFragment6, C7996l.f30170mf, new Object[0], null, 4, null) + str + FragmentExtensions.m23996e(importSettingsByLinkFragment6, C7996l.f30557vf, new Object[]{hideRefererFromThirdParties.m5037a()}, null, 4, null) + ")");
                        }
                        if (fVar3.getHideUserAgent() != null) {
                            arrayList4.add(FragmentExtensions.m23996e(importSettingsByLinkFragment6, C7996l.f30041jf, new Object[0], null, 4, null));
                        }
                        if (fVar3.getHideIpAddress() != null) {
                            arrayList4.add(FragmentExtensions.m23996e(importSettingsByLinkFragment6, C7996l.f30299pf, new Object[0], null, 4, null));
                        }
                        if (fVar3.getRemoveXClientDataHeader() != null) {
                            arrayList4.add(FragmentExtensions.m23996e(importSettingsByLinkFragment6, C7996l.f30385rf, new Object[0], null, 4, null));
                        }
                        if (fVar3.getProtectFromDpi() != null) {
                            arrayList4.add(FragmentExtensions.m23996e(importSettingsByLinkFragment6, C7996l.f30342qf, new Object[0], null, 4, null));
                        }
                        sb3.append(_Collections.m28223u0(arrayList4, ", ", null, null, 0, null, null, 62, null));
                    }
                    Unit unit3 = Unit.f31232a;
                    entities.add(new C4702b(importSettingsByLinkFragment5, stealthModeEnabled, strM23996e3, sb3.toString(), Integer.valueOf(C7989e.f27443c2)));
                }
                if (this.f16783e.m17844T(this.f16784i.getExtensionsEnabled()) && (extensionsEnabled = this.f16784i.getExtensionsEnabled()) != null) {
                    ImportSettingsByLinkFragment importSettingsByLinkFragment7 = this.f16783e;
                    String strM23996e4 = FragmentExtensions.m23996e(importSettingsByLinkFragment7, C7996l.f29870ff, new Object[0], null, 4, null);
                    List<Extension> listM5039b = extensionsEnabled.m5039b();
                    entities.add(new C4702b(importSettingsByLinkFragment7, extensionsEnabled, strM23996e4, listM5039b != null ? importSettingsByLinkFragment7.m17858l0(listM5039b) : null, Integer.valueOf(C7989e.f27542w1)));
                }
                if (this.f16783e.m17844T(this.f16784i.getBrowsingSecurity())) {
                    entities.add(new C4702b(this.f16783e, this.f16784i.getBrowsingSecurity(), FragmentExtensions.m23996e(this.f16783e, C7996l.f29913gf, new Object[0], null, 4, null), null, Integer.valueOf(C7989e.f27422Y), 4, null));
                }
                if (this.f16783e.m17844T(this.f16784i.getHttpsFilteringEnabled(), this.f16784i.getRoutingMode())) {
                    entities.add(new C4702b(this.f16783e, this.f16784i.getHttpsFilteringEnabled(), FragmentExtensions.m23996e(this.f16783e, C7996l.f29784df, new Object[0], null, 4, null), null, Integer.valueOf(C7989e.f27469h3), 4, null));
                }
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.ImportSettingsByLinkFragment$h$b */
        /* JADX INFO: compiled from: ImportSettingsByLinkFragment.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LN4/H;", "Le7/E;", "a", "(LN4/H;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<DividerHandlers, Unit> {

            /* JADX INFO: renamed from: e */
            public static final b f16788e = new b();

            public b() {
                super(1);
            }

            /* JADX INFO: renamed from: a */
            public final void m17867a(DividerHandlers divider) {
                Intrinsics3.m34267g(divider, "$this$divider");
                divider.m8576c().m8766g(CollectionsJVM.m28616e(Reflection.m34216b(C4703c.class)));
                divider.m8577d().m8766g(Collections4.m28627p(Reflection.m34216b(C4701a.class), Reflection.m34216b(C4703c.class)));
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(DividerHandlers dividerHandlers) {
                m17867a(dividerHandlers);
                return Unit.f31232a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4708h(RecyclerView recyclerView, ImportSettingsByLinkFragment importSettingsByLinkFragment, ImportSettingsByLinkViewModel.f fVar) {
            super(1);
            this.f16780e = recyclerView;
            this.f16781i = importSettingsByLinkFragment;
            this.f16782j = fVar;
        }

        /* JADX INFO: renamed from: a */
        public final void m17864a(LinearRecyclerPackager linearRecycler) {
            Intrinsics3.m34267g(linearRecycler, "$this$linearRecycler");
            ShadowExtensions2.m13023f(this.f16780e, new View[0], null, 2, null);
            linearRecycler.m8719r(new a(this.f16781i, this.f16782j, this.f16780e));
            linearRecycler.m8718q(b.f16788e);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(LinearRecyclerPackager linearRecyclerPackager) {
            m17864a(linearRecyclerPackager);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.ImportSettingsByLinkFragment$i */
    /* JADX INFO: compiled from: ImportSettingsByLinkFragment.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LC4/b;", "Le7/E;", "b", "(LC4/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4709i extends Lambda implements Function1<DefaultDialogPackager, Unit> {

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.ImportSettingsByLinkFragment$i$a */
        /* JADX INFO: compiled from: ImportSettingsByLinkFragment.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LD4/g;", "Le7/E;", "a", "(LD4/g;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<Buttons3, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ ImportSettingsByLinkFragment f16790e;

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.ImportSettingsByLinkFragment$i$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: ImportSettingsByLinkFragment.kt */
            @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LD4/e;", "Le7/E;", "b", "(LD4/e;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class C11137a extends Lambda implements Function1<Buttons2, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ ImportSettingsByLinkFragment f16791e;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C11137a(ImportSettingsByLinkFragment importSettingsByLinkFragment) {
                    super(1);
                    this.f16791e = importSettingsByLinkFragment;
                }

                /* JADX INFO: renamed from: c */
                public static final void m17873c(ImportSettingsByLinkFragment this$0, Dialog dialog, DialogProgressAnimation dialogProgressAnimation) {
                    Intrinsics3.m34267g(this$0, "this$0");
                    Intrinsics3.m34267g(dialog, "dialog");
                    Intrinsics3.m34267g(dialogProgressAnimation, "<anonymous parameter 1>");
                    dialog.dismiss();
                    this$0.m17857k0();
                }

                /* JADX INFO: renamed from: b */
                public final void m17874b(Buttons2 positive) {
                    Intrinsics3.m34267g(positive, "$this$positive");
                    positive.getText().m29804h(C7996l.f28989Kl);
                    final ImportSettingsByLinkFragment importSettingsByLinkFragment = this.f16791e;
                    positive.m1757e(new DialogInterface.b() { // from class: P1.z0
                        @Override // p539y4.DialogInterface.b
                        /* JADX INFO: renamed from: a */
                        public final void mo699a(DialogInterface dialogInterface, DialogProgressAnimation dialogProgressAnimation) {
                            ImportSettingsByLinkFragment.C4709i.a.C11137a.m17873c(importSettingsByLinkFragment, (Dialog) dialogInterface, dialogProgressAnimation);
                        }
                    });
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Buttons2 buttons2) {
                    m17874b(buttons2);
                    return Unit.f31232a;
                }
            }

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.ImportSettingsByLinkFragment$i$a$b */
            /* JADX INFO: compiled from: ImportSettingsByLinkFragment.kt */
            @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LD4/e;", "Le7/E;", "b", "(LD4/e;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class b extends Lambda implements Function1<Buttons2, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ ImportSettingsByLinkFragment f16792e;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public b(ImportSettingsByLinkFragment importSettingsByLinkFragment) {
                    super(1);
                    this.f16792e = importSettingsByLinkFragment;
                }

                /* JADX INFO: Access modifiers changed from: private */
                /* JADX INFO: renamed from: c */
                public static final void m17876c(ImportSettingsByLinkFragment this$0, Dialog dialog, DialogProgressAnimation dialogProgressAnimation) {
                    Intrinsics3.m34267g(this$0, "this$0");
                    Intrinsics3.m34267g(dialog, "dialog");
                    Intrinsics3.m34267g(dialogProgressAnimation, "<anonymous parameter 1>");
                    dialog.dismiss();
                    this$0.m17856j0();
                }

                /* JADX INFO: renamed from: b */
                public final void m17877b(Buttons2 neutral) {
                    Intrinsics3.m34267g(neutral, "$this$neutral");
                    neutral.getText().m29804h(C7996l.f28947Jl);
                    final ImportSettingsByLinkFragment importSettingsByLinkFragment = this.f16792e;
                    neutral.m1757e(new DialogInterface.b() { // from class: P1.A0
                        @Override // p539y4.DialogInterface.b
                        /* JADX INFO: renamed from: a */
                        public final void mo699a(DialogInterface dialogInterface, DialogProgressAnimation dialogProgressAnimation) {
                            ImportSettingsByLinkFragment.C4709i.a.b.m17876c(importSettingsByLinkFragment, (Dialog) dialogInterface, dialogProgressAnimation);
                        }
                    });
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Buttons2 buttons2) {
                    m17877b(buttons2);
                    return Unit.f31232a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(ImportSettingsByLinkFragment importSettingsByLinkFragment) {
                super(1);
                this.f16790e = importSettingsByLinkFragment;
            }

            /* JADX INFO: renamed from: a */
            public final void m17871a(Buttons3 buttons) {
                Intrinsics3.m34267g(buttons, "$this$buttons");
                buttons.m1771q(new C11137a(this.f16790e));
                buttons.m1770o(new b(this.f16790e));
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Buttons3 buttons3) {
                m17871a(buttons3);
                return Unit.f31232a;
            }
        }

        public C4709i() {
            super(1);
        }

        /* JADX INFO: renamed from: c */
        public static final void m17869c(ImportSettingsByLinkFragment this$0, Dialog it) {
            Intrinsics3.m34267g(this$0, "this$0");
            Intrinsics3.m34267g(it, "it");
            this$0.m17849b0(false);
        }

        /* JADX INFO: renamed from: b */
        public final void m17870b(DefaultDialogPackager defaultDialog) {
            Intrinsics3.m34267g(defaultDialog, "$this$defaultDialog");
            DefaultDialogPackager.m1295E(defaultDialog, C7991g.f28141B, null, 2, null);
            defaultDialog.getTitle().m29804h(C7996l.f29073Ml);
            defaultDialog.m1281o().m1315g(C7996l.f29031Ll);
            defaultDialog.m1296A(new a(ImportSettingsByLinkFragment.this));
            final ImportSettingsByLinkFragment importSettingsByLinkFragment = ImportSettingsByLinkFragment.this;
            defaultDialog.m1289w(new DialogInterface.c() { // from class: P1.y0
                @Override // p539y4.DialogInterface.c
                /* JADX INFO: renamed from: a */
                public final void mo698a(DialogInterface dialogInterface) {
                    ImportSettingsByLinkFragment.C4709i.m17869c(importSettingsByLinkFragment, (Dialog) dialogInterface);
                }
            });
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(DefaultDialogPackager defaultDialogPackager) {
            m17870b(defaultDialogPackager);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.ImportSettingsByLinkFragment$j */
    /* JADX INFO: compiled from: ImportSettingsByLinkFragment.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LC4/b;", "Le7/E;", "b", "(LC4/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4710j extends Lambda implements Function1<DefaultDialogPackager, Unit> {

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.ImportSettingsByLinkFragment$j$a */
        /* JADX INFO: compiled from: ImportSettingsByLinkFragment.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LD4/g;", "Le7/E;", "a", "(LD4/g;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<Buttons3, Unit> {

            /* JADX INFO: renamed from: e */
            public static final a f16794e = new a();

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.ImportSettingsByLinkFragment$j$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: ImportSettingsByLinkFragment.kt */
            @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LD4/e;", "Le7/E;", "b", "(LD4/e;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class C11138a extends Lambda implements Function1<Buttons2, Unit> {

                /* JADX INFO: renamed from: e */
                public static final C11138a f16795e = new C11138a();

                public C11138a() {
                    super(1);
                }

                /* JADX INFO: Access modifiers changed from: private */
                /* JADX INFO: renamed from: c */
                public static final void m17883c(Dialog dialog, DialogProgressAnimation dialogProgressAnimation) {
                    Intrinsics3.m34267g(dialog, "dialog");
                    Intrinsics3.m34267g(dialogProgressAnimation, "<anonymous parameter 1>");
                    dialog.dismiss();
                }

                /* JADX INFO: renamed from: b */
                public final void m17884b(Buttons2 positive) {
                    Intrinsics3.m34267g(positive, "$this$positive");
                    positive.getText().m29804h(C7996l.f28667D2);
                    positive.m1757e(new DialogInterface.b() { // from class: P1.C0
                        @Override // p539y4.DialogInterface.b
                        /* JADX INFO: renamed from: a */
                        public final void mo699a(DialogInterface dialogInterface, DialogProgressAnimation dialogProgressAnimation) {
                            ImportSettingsByLinkFragment.C4710j.a.C11138a.m17883c((Dialog) dialogInterface, dialogProgressAnimation);
                        }
                    });
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Buttons2 buttons2) {
                    m17884b(buttons2);
                    return Unit.f31232a;
                }
            }

            public a() {
                super(1);
            }

            /* JADX INFO: renamed from: a */
            public final void m17881a(Buttons3 buttons) {
                Intrinsics3.m34267g(buttons, "$this$buttons");
                buttons.m1771q(C11138a.f16795e);
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Buttons3 buttons3) {
                m17881a(buttons3);
                return Unit.f31232a;
            }
        }

        public C4710j() {
            super(1);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: c */
        public static final void m17879c(ImportSettingsByLinkFragment this$0, Dialog it) {
            Intrinsics3.m34267g(this$0, "this$0");
            Intrinsics3.m34267g(it, "it");
            FragmentExtensions.m23999h(this$0);
        }

        /* JADX INFO: renamed from: b */
        public final void m17880b(DefaultDialogPackager defaultDialog) {
            Intrinsics3.m34267g(defaultDialog, "$this$defaultDialog");
            DefaultDialogPackager.m1295E(defaultDialog, C7991g.f28469z, null, 2, null);
            defaultDialog.getTitle().m29804h(C7996l.f29486We);
            defaultDialog.m1281o().m1315g(C7996l.f29444Ve);
            defaultDialog.m1296A(a.f16794e);
            final ImportSettingsByLinkFragment importSettingsByLinkFragment = ImportSettingsByLinkFragment.this;
            defaultDialog.m1289w(new DialogInterface.c() { // from class: P1.B0
                @Override // p539y4.DialogInterface.c
                /* JADX INFO: renamed from: a */
                public final void mo698a(DialogInterface dialogInterface) {
                    ImportSettingsByLinkFragment.C4710j.m17879c(importSettingsByLinkFragment, (Dialog) dialogInterface);
                }
            });
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(DefaultDialogPackager defaultDialogPackager) {
            m17880b(defaultDialogPackager);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.ImportSettingsByLinkFragment$k */
    /* JADX INFO: compiled from: ImportSettingsByLinkFragment.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LC4/b;", "Le7/E;", "b", "(LC4/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4711k extends Lambda implements Function1<DefaultDialogPackager, Unit> {

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.ImportSettingsByLinkFragment$k$a */
        /* JADX INFO: compiled from: ImportSettingsByLinkFragment.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LD4/g;", "Le7/E;", "a", "(LD4/g;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<Buttons3, Unit> {

            /* JADX INFO: renamed from: e */
            public static final a f16797e = new a();

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.ImportSettingsByLinkFragment$k$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: ImportSettingsByLinkFragment.kt */
            @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LD4/e;", "Le7/E;", "b", "(LD4/e;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class C11139a extends Lambda implements Function1<Buttons2, Unit> {

                /* JADX INFO: renamed from: e */
                public static final C11139a f16798e = new C11139a();

                public C11139a() {
                    super(1);
                }

                /* JADX INFO: Access modifiers changed from: private */
                /* JADX INFO: renamed from: c */
                public static final void m17890c(Dialog dialog, DialogProgressAnimation dialogProgressAnimation) {
                    Intrinsics3.m34267g(dialog, "dialog");
                    Intrinsics3.m34267g(dialogProgressAnimation, "<anonymous parameter 1>");
                    dialog.dismiss();
                }

                /* JADX INFO: renamed from: b */
                public final void m17891b(Buttons2 positive) {
                    Intrinsics3.m34267g(positive, "$this$positive");
                    positive.getText().m29804h(C7996l.f29402Ue);
                    positive.m1757e(new DialogInterface.b() { // from class: P1.E0
                        @Override // p539y4.DialogInterface.b
                        /* JADX INFO: renamed from: a */
                        public final void mo699a(DialogInterface dialogInterface, DialogProgressAnimation dialogProgressAnimation) {
                            ImportSettingsByLinkFragment.C4711k.a.C11139a.m17890c((Dialog) dialogInterface, dialogProgressAnimation);
                        }
                    });
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Buttons2 buttons2) {
                    m17891b(buttons2);
                    return Unit.f31232a;
                }
            }

            public a() {
                super(1);
            }

            /* JADX INFO: renamed from: a */
            public final void m17888a(Buttons3 buttons) {
                Intrinsics3.m34267g(buttons, "$this$buttons");
                buttons.m1771q(C11139a.f16798e);
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Buttons3 buttons3) {
                m17888a(buttons3);
                return Unit.f31232a;
            }
        }

        public C4711k() {
            super(1);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: c */
        public static final void m17886c(ImportSettingsByLinkFragment this$0, Dialog it) {
            Intrinsics3.m34267g(this$0, "this$0");
            Intrinsics3.m34267g(it, "it");
            FragmentExtensions.m23999h(this$0);
        }

        /* JADX INFO: renamed from: b */
        public final void m17887b(DefaultDialogPackager defaultDialog) {
            Intrinsics3.m34267g(defaultDialog, "$this$defaultDialog");
            DefaultDialogPackager.m1295E(defaultDialog, C7991g.f28462y, null, 2, null);
            defaultDialog.getTitle().m29804h(C7996l.f29570Ye);
            defaultDialog.m1281o().m1315g(C7996l.f29528Xe);
            defaultDialog.m1296A(a.f16797e);
            final ImportSettingsByLinkFragment importSettingsByLinkFragment = ImportSettingsByLinkFragment.this;
            defaultDialog.m1289w(new DialogInterface.c() { // from class: P1.D0
                @Override // p539y4.DialogInterface.c
                /* JADX INFO: renamed from: a */
                public final void mo698a(DialogInterface dialogInterface) {
                    ImportSettingsByLinkFragment.C4711k.m17886c(importSettingsByLinkFragment, (Dialog) dialogInterface);
                }
            });
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(DefaultDialogPackager defaultDialogPackager) {
            m17887b(defaultDialogPackager);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.ImportSettingsByLinkFragment$l */
    /* JADX INFO: compiled from: ImportSettingsByLinkFragment.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LC4/b;", "Le7/E;", "b", "(LC4/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4712l extends Lambda implements Function1<DefaultDialogPackager, Unit> {

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.ImportSettingsByLinkFragment$l$a */
        /* JADX INFO: compiled from: ImportSettingsByLinkFragment.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LD4/g;", "Le7/E;", "a", "(LD4/g;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<Buttons3, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ ImportSettingsByLinkFragment f16800e;

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.ImportSettingsByLinkFragment$l$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: ImportSettingsByLinkFragment.kt */
            @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LD4/e;", "Le7/E;", "b", "(LD4/e;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class C11140a extends Lambda implements Function1<Buttons2, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ ImportSettingsByLinkFragment f16801e;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C11140a(ImportSettingsByLinkFragment importSettingsByLinkFragment) {
                    super(1);
                    this.f16801e = importSettingsByLinkFragment;
                }

                /* JADX INFO: Access modifiers changed from: private */
                /* JADX INFO: renamed from: c */
                public static final void m17897c(ImportSettingsByLinkFragment this$0, Dialog dialog, DialogProgressAnimation dialogProgressAnimation) {
                    Intrinsics3.m34267g(this$0, "this$0");
                    Intrinsics3.m34267g(dialog, "dialog");
                    Intrinsics3.m34267g(dialogProgressAnimation, "<anonymous parameter 1>");
                    dialog.dismiss();
                    this$0.m17847Y().m5033h();
                    Button button = this$0.button;
                    if (button == null) {
                        Intrinsics3.m34284x("button");
                        button = null;
                    }
                    button.performClick();
                }

                /* JADX INFO: renamed from: b */
                public final void m17898b(Buttons2 positive) {
                    Intrinsics3.m34267g(positive, "$this$positive");
                    positive.getText().m29804h(C7996l.f28649Cl);
                    final ImportSettingsByLinkFragment importSettingsByLinkFragment = this.f16801e;
                    positive.m1757e(new DialogInterface.b() { // from class: P1.G0
                        @Override // p539y4.DialogInterface.b
                        /* JADX INFO: renamed from: a */
                        public final void mo699a(DialogInterface dialogInterface, DialogProgressAnimation dialogProgressAnimation) {
                            ImportSettingsByLinkFragment.C4712l.a.C11140a.m17897c(importSettingsByLinkFragment, (Dialog) dialogInterface, dialogProgressAnimation);
                        }
                    });
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Buttons2 buttons2) {
                    m17898b(buttons2);
                    return Unit.f31232a;
                }
            }

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.ImportSettingsByLinkFragment$l$a$b */
            /* JADX INFO: compiled from: ImportSettingsByLinkFragment.kt */
            @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LD4/e;", "Le7/E;", "b", "(LD4/e;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class b extends Lambda implements Function1<Buttons2, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ ImportSettingsByLinkFragment f16802e;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public b(ImportSettingsByLinkFragment importSettingsByLinkFragment) {
                    super(1);
                    this.f16802e = importSettingsByLinkFragment;
                }

                /* JADX INFO: Access modifiers changed from: private */
                /* JADX INFO: renamed from: c */
                public static final void m17900c(ImportSettingsByLinkFragment this$0, Dialog dialog, DialogProgressAnimation dialogProgressAnimation) {
                    Intrinsics3.m34267g(this$0, "this$0");
                    Intrinsics3.m34267g(dialog, "dialog");
                    Intrinsics3.m34267g(dialogProgressAnimation, "<anonymous parameter 1>");
                    dialog.dismiss();
                    this$0.m17857k0();
                }

                /* JADX INFO: renamed from: b */
                public final void m17901b(Buttons2 neutral) {
                    Intrinsics3.m34267g(neutral, "$this$neutral");
                    neutral.getText().m29804h(C7996l.f28735El);
                    final ImportSettingsByLinkFragment importSettingsByLinkFragment = this.f16802e;
                    neutral.m1757e(new DialogInterface.b() { // from class: P1.H0
                        @Override // p539y4.DialogInterface.b
                        /* JADX INFO: renamed from: a */
                        public final void mo699a(DialogInterface dialogInterface, DialogProgressAnimation dialogProgressAnimation) {
                            ImportSettingsByLinkFragment.C4712l.a.b.m17900c(importSettingsByLinkFragment, (Dialog) dialogInterface, dialogProgressAnimation);
                        }
                    });
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Buttons2 buttons2) {
                    m17901b(buttons2);
                    return Unit.f31232a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(ImportSettingsByLinkFragment importSettingsByLinkFragment) {
                super(1);
                this.f16800e = importSettingsByLinkFragment;
            }

            /* JADX INFO: renamed from: a */
            public final void m17895a(Buttons3 buttons) {
                Intrinsics3.m34267g(buttons, "$this$buttons");
                buttons.m1771q(new C11140a(this.f16800e));
                buttons.m1770o(new b(this.f16800e));
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Buttons3 buttons3) {
                m17895a(buttons3);
                return Unit.f31232a;
            }
        }

        public C4712l() {
            super(1);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: c */
        public static final void m17893c(ImportSettingsByLinkFragment this$0, Dialog it) {
            Intrinsics3.m34267g(this$0, "this$0");
            Intrinsics3.m34267g(it, "it");
            this$0.m17849b0(false);
        }

        /* JADX INFO: renamed from: b */
        public final void m17894b(DefaultDialogPackager defaultDialog) {
            Intrinsics3.m34267g(defaultDialog, "$this$defaultDialog");
            DefaultDialogPackager.m1295E(defaultDialog, C7991g.f28148C, null, 2, null);
            defaultDialog.getTitle().m29804h(C7996l.f29325Sl);
            defaultDialog.m1281o().m1315g(C7996l.f29283Rl);
            defaultDialog.m1296A(new a(ImportSettingsByLinkFragment.this));
            final ImportSettingsByLinkFragment importSettingsByLinkFragment = ImportSettingsByLinkFragment.this;
            defaultDialog.m1289w(new DialogInterface.c() { // from class: P1.F0
                @Override // p539y4.DialogInterface.c
                /* JADX INFO: renamed from: a */
                public final void mo698a(DialogInterface dialogInterface) {
                    ImportSettingsByLinkFragment.C4712l.m17893c(importSettingsByLinkFragment, (Dialog) dialogInterface);
                }
            });
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(DefaultDialogPackager defaultDialogPackager) {
            m17894b(defaultDialogPackager);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.ImportSettingsByLinkFragment$m */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m34208d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4713m extends Lambda implements InterfaceC10177a<Bus> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f16803e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4713m(String str) {
            super(0);
            this.f16803e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, m3.e] */
        @Override // p488t7.InterfaceC10177a
        public final Bus invoke() {
            return DI.f41138a.m39276f(Reflection.m34216b(Bus.class), this.f16803e);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.ImportSettingsByLinkFragment$n */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m34208d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4714n extends Lambda implements InterfaceC10177a<Localization> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f16804e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4714n(String str) {
            super(0);
            this.f16804e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [F5.f, java.lang.Object] */
        @Override // p488t7.InterfaceC10177a
        public final Localization invoke() {
            return DI.f41138a.m39276f(Reflection.m34216b(Localization.class), this.f16804e);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.ImportSettingsByLinkFragment$o */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m34208d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4715o extends Lambda implements InterfaceC10177a<Threading> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f16805e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4715o(String str) {
            super(0);
            this.f16805e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, m3.N] */
        @Override // p488t7.InterfaceC10177a
        public final Threading invoke() {
            return DI.f41138a.m39276f(Reflection.m34216b(Threading.class), this.f16805e);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.ImportSettingsByLinkFragment$p */
    /* JADX INFO: compiled from: FragmentExtensions.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "T", "Landroidx/lifecycle/ViewModelProvider$Factory;", "invoke", "()Landroidx/lifecycle/ViewModelProvider$Factory;", "v3/r", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4716p extends Lambda implements InterfaceC10177a<ViewModelProvider.Factory> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f16806e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4716p(String str) {
            super(0);
            this.f16806e = str;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final ViewModelProvider.Factory invoke() {
            return new ViewModelFactory(this.f16806e, false);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.ImportSettingsByLinkFragment$q */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/fragment/app/Fragment;", "invoke", "()Landroidx/fragment/app/Fragment;", "v3/n", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4717q extends Lambda implements InterfaceC10177a<Fragment> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Fragment f16807e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4717q(Fragment fragment) {
            super(0);
            this.f16807e = fragment;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final Fragment invoke() {
            return this.f16807e;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.ImportSettingsByLinkFragment$r */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/ViewModelStoreOwner;", "invoke", "()Landroidx/lifecycle/ViewModelStoreOwner;", "v3/o", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4718r extends Lambda implements InterfaceC10177a<ViewModelStoreOwner> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC10177a f16808e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4718r(InterfaceC10177a interfaceC10177a) {
            super(0);
            this.f16808e = interfaceC10177a;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final ViewModelStoreOwner invoke() {
            return (ViewModelStoreOwner) this.f16808e.invoke();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.ImportSettingsByLinkFragment$s */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/ViewModelStore;", "invoke", "()Landroidx/lifecycle/ViewModelStore;", "v3/p", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4719s extends Lambda implements InterfaceC10177a<ViewModelStore> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Lazy5 f16809e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4719s(Lazy5 lazy5) {
            super(0);
            this.f16809e = lazy5;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final ViewModelStore invoke() {
            return FragmentViewModelLazy.m40906viewModels$lambda1(this.f16809e).getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.ImportSettingsByLinkFragment$t */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/viewmodel/CreationExtras;", "invoke", "()Landroidx/lifecycle/viewmodel/CreationExtras;", "v3/q", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4720t extends Lambda implements InterfaceC10177a<CreationExtras> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC10177a f16810e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Lazy5 f16811i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4720t(InterfaceC10177a interfaceC10177a, Lazy5 lazy5) {
            super(0);
            this.f16810e = interfaceC10177a;
            this.f16811i = lazy5;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final CreationExtras invoke() {
            CreationExtras creationExtras;
            InterfaceC10177a interfaceC10177a = this.f16810e;
            if (interfaceC10177a != null && (creationExtras = (CreationExtras) interfaceC10177a.invoke()) != null) {
                return creationExtras;
            }
            ViewModelStoreOwner viewModelStoreOwnerM40906viewModels$lambda1 = FragmentViewModelLazy.m40906viewModels$lambda1(this.f16811i);
            HasDefaultViewModelProviderFactory hasDefaultViewModelProviderFactory = viewModelStoreOwnerM40906viewModels$lambda1 instanceof HasDefaultViewModelProviderFactory ? (HasDefaultViewModelProviderFactory) viewModelStoreOwnerM40906viewModels$lambda1 : null;
            return hasDefaultViewModelProviderFactory != null ? hasDefaultViewModelProviderFactory.getDefaultViewModelCreationExtras() : CreationExtras.Empty.INSTANCE;
        }
    }

    public ImportSettingsByLinkFragment() {
        DI di = DI.f41138a;
        this.bus = LazyJVM.m27662b(new C4713m(null));
        C4716p c4716p = new C4716p(null);
        Lazy5 lazy5M27661a = LazyJVM.m27661a(Lazy7.NONE, new C4718r(new C4717q(this)));
        this.vm = FragmentViewModelLazy.createViewModelLazy(this, Reflection.m34216b(ImportSettingsByLinkViewModel.class), new C4719s(lazy5M27661a), new C4720t(null, lazy5M27661a), c4716p);
        this.localization = LazyJVM.m27662b(new C4714n(null));
        this.threading = LazyJVM.m27662b(new C4715o(null));
        this.subscriptions = new ArrayList<>();
    }

    /* JADX INFO: renamed from: A */
    private final Bus m17821A() {
        return (Bus) this.bus.getValue();
    }

    /* JADX INFO: renamed from: W */
    private final Localization m17840W() {
        return (Localization) this.localization.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: X */
    public final Threading m17841X() {
        return (Threading) this.threading.getValue();
    }

    /* JADX INFO: renamed from: a0 */
    public static final void m17842a0(ImportSettingsByLinkFragment this$0, View view) {
        Intrinsics3.m34267g(this$0, "this$0");
        FragmentExtensions.m23999h(this$0);
    }

    /* JADX INFO: renamed from: d0 */
    public static final void m17843d0(ImportSettingsByLinkFragment this$0, DataToImport dataToImport, View view) {
        Intrinsics3.m34267g(this$0, "this$0");
        Intrinsics3.m34267g(dataToImport, "$dataToImport");
        this$0.m17849b0(true);
        this$0.m17847Y().m5030e(dataToImport);
    }

    /* JADX INFO: renamed from: T */
    public final boolean m17844T(ImportSettingsByLinkViewModel.d<?>... settings) {
        for (ImportSettingsByLinkViewModel.d<?> dVar : settings) {
            if (dVar != null) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: U */
    public final void m17845U(StringBuilder sb) {
        sb.append("\n");
    }

    /* JADX INFO: renamed from: V */
    public final void m17846V(StringBuilder sb) {
        sb.append(": ");
    }

    /* JADX INFO: renamed from: Y */
    public final ImportSettingsByLinkViewModel m17847Y() {
        return (ImportSettingsByLinkViewModel) this.vm.getValue();
    }

    /* JADX INFO: renamed from: Z */
    public final void m17848Z(ImportSettingsByLinkEvent event) {
        m17847Y().m5036l(event.m9435a());
        m17821A().mo35004d(Reflection.m34216b(ImportSettingsByLinkEvent.class));
    }

    /* JADX INFO: renamed from: b0 */
    public final void m17849b0(boolean enabled) {
        Button button = this.button;
        ProgressBar progressBar = null;
        if (button == null) {
            Intrinsics3.m34284x("button");
            button = null;
        }
        button.setEnabled(!enabled);
        if (!enabled) {
            Animation animation = Animation.f32811a;
            ProgressBar progressBar2 = this.progressBar;
            if (progressBar2 == null) {
                Intrinsics3.m34284x("progressBar");
            } else {
                progressBar = progressBar2;
            }
            Animation.m29565r(animation, new View[]{progressBar}, false, new View[0], false, null, 26, null);
            return;
        }
        Animation animation2 = Animation.f32811a;
        View[] viewArr = new View[0];
        ProgressBar progressBar3 = this.progressBar;
        if (progressBar3 == null) {
            Intrinsics3.m34284x("progressBar");
        } else {
            progressBar = progressBar3;
        }
        Animation.m29565r(animation2, viewArr, false, new View[]{progressBar}, false, null, 26, null);
    }

    /* JADX INFO: renamed from: c0 */
    public final void m17850c0(final DataToImport dataToImport, Button button, View progressBar) {
        button.setOnClickListener(new View.OnClickListener() { // from class: P1.x0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ImportSettingsByLinkFragment.m17843d0(this.f8147e, dataToImport, view);
            }
        });
    }

    /* JADX INFO: renamed from: e0 */
    public final RecyclerAssistant m17851e0(RecyclerView recyclerView, ImportSettingsByLinkViewModel.f settingsConfiguration) {
        return LinearRecyclerPackager2.m8586d(recyclerView, null, new C4708h(recyclerView, this, settingsConfiguration), 2, null);
    }

    /* JADX INFO: renamed from: f0 */
    public final void m17852f0(View preloader, RecyclerView recyclerView, Button button, View collapsingView, ProgressBar progressBar, ImportSettingsByLinkViewModel.f configuration) {
        Animation.m29564q(Animation.f32811a, preloader, new View[]{recyclerView, button, collapsingView}, null, 4, null);
        m17851e0(recyclerView, configuration);
        m17850c0(configuration.getDataToImport(), button, progressBar);
    }

    /* JADX INFO: renamed from: g0 */
    public final void m17853g0() {
        FragmentActivity activity = getActivity();
        if (activity == null) {
            return;
        }
        DefaultDialogPackager2.m1302b(activity, "Https filtering is enabled but no CA cert found", null, null, new C4709i(), 4, null);
    }

    /* JADX INFO: renamed from: h0 */
    public final void m17854h0() {
        FragmentActivity activity = getActivity();
        if (activity == null) {
            return;
        }
        DefaultDialogPackager2.m1302b(activity, "Failed to import settings", null, null, new C4710j(), 4, null);
    }

    /* JADX INFO: renamed from: i0 */
    public final void m17855i0() {
        FragmentActivity activity = getActivity();
        if (activity == null) {
            return;
        }
        DefaultDialogPackager2.m1302b(activity, "Settings were successfully imported", null, null, new C4711k(), 4, null);
    }

    /* JADX INFO: renamed from: j0 */
    public final void m17856j0() {
        FragmentActivity activity = getActivity();
        if (activity == null) {
            return;
        }
        DefaultDialogPackager2.m1302b(activity, "Certificate wasn't installed", null, null, new C4712l(), 4, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: k0 */
    public final void m17857k0() {
        if (AndroidVersion.f36465a.m33750g()) {
            HttpsCaActivationActivity.Companion.m17219d(HttpsCaActivationActivity.INSTANCE, this, false, null, 6, null);
            return;
        }
        try {
            Navigation2 navigation2 = Navigation2.f32346a;
            FragmentActivity activity = getActivity();
            if (activity == null) {
                return;
            }
            Navigation2.m29032x(navigation2, activity, HttpsCaInstallationActivity.class, null, null, null, 0, 60, null);
        } catch (Throwable unused) {
            View view = getView();
            if (view != null) {
                ((Snack) new Snack(view).m14362r(C7996l.f30734zk)).m14369y();
            }
        }
    }

    /* JADX INFO: renamed from: l0 */
    public final String m17858l0(List<Extension> list) {
        StringBuilder sb = new StringBuilder();
        for (Extension extension : list) {
            sb.append(extension.getMeta().m1011g(m17840W()) + " " + extension.getMeta().m1010f(m17840W()) + "\n");
        }
        String string = sb.toString();
        Intrinsics3.m34266f(string, "toString(...)");
        return string;
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode != 123) {
            return;
        }
        if (resultCode != -1) {
            if (resultCode != 0) {
                return;
            }
            m17856j0();
        } else {
            m17821A().mo35001a(Reflection.m34216b(CheckHttpsCaEvent.class), CheckHttpsCaEvent.f5536a);
            m17841X().getBackground().mo34931d(new C4704d());
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics3.m34267g(inflater, "inflater");
        return inflater.inflate(C7991g.f28289Z0, container, false);
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        Bus.a.m35008c(m17821A(), this.subscriptions, false, 2, null);
    }

    @Override // p152P1.BackButtonTelemetryTrackingFragment, com.adguard.android.p298ui.fragment.BackButtonFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics3.m34267g(view, "view");
        super.onViewCreated(view, savedInstanceState);
        this.subscriptions.add(m17821A().mo35002b(Reflection.m34216b(ImportSettingsByLinkEvent.class), true, true, true, new C4705e(this)));
        AnimationView animationView = (AnimationView) view.findViewById(C7990f.f28109x7);
        RecyclerView recyclerView = (RecyclerView) view.findViewById(C7990f.f27788U7);
        View viewFindViewById = view.findViewById(C7990f.f27830Y5);
        Intrinsics3.m34266f(viewFindViewById, "findViewById(...)");
        this.button = (Button) viewFindViewById;
        CollapsingView collapsingView = (CollapsingView) view.findViewById(C7990f.f27983m2);
        View viewFindViewById2 = view.findViewById(C7990f.f28120y7);
        Intrinsics3.m34266f(viewFindViewById2, "findViewById(...)");
        this.progressBar = (ProgressBar) viewFindViewById2;
        View viewFindViewById3 = view.findViewById(C7990f.f27993n1);
        if (viewFindViewById3 != null) {
            viewFindViewById3.setOnClickListener(new View.OnClickListener() { // from class: P1.w0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    ImportSettingsByLinkFragment.m17842a0(this.f8145e, view2);
                }
            });
        }
        RealTimeLiveData<ImportSettingsByLinkViewModel.a> realTimeLiveDataM5034j = m17847Y().m5034j();
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics3.m34266f(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        realTimeLiveDataM5034j.observe(viewLifecycleOwner, new C4707g(new C4706f(animationView, recyclerView, collapsingView)));
        m17847Y().m5036l(null);
        CollapsingView.FadeStrategy fadeStrategy = CollapsingView.FadeStrategy.FadeInFadeOut;
        collapsingView.m24223i(MapsJVM.m28275e(Tuples3.m27680a(fadeStrategy, CollectionsJVM.m28616e(Integer.valueOf(C7990f.f27972l2)))), MapsJVM.m28275e(Tuples3.m27680a(fadeStrategy, Collections4.m28627p(Integer.valueOf(C7990f.f28133z9), Integer.valueOf(C7990f.f27990m9)))));
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.ImportSettingsByLinkFragment$b */
    /* JADX INFO: compiled from: ImportSettingsByLinkFragment.kt */
    @Metadata(m34208d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\b\u0082\u0004\u0018\u00002\f\u0012\b\u0012\u00060\u0000R\u00020\u00020\u0001B5\u0012\f\u0010\u0004\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bR\u001d\u0010\u0004\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00038\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/ImportSettingsByLinkFragment$b;", "LN4/v;", "Lcom/adguard/android/ui/fragment/ImportSettingsByLinkFragment;", "LI2/L$d;", "settingKey", "", "title", "summary", "", "icon", "<init>", "(Lcom/adguard/android/ui/fragment/ImportSettingsByLinkFragment;LI2/L$d;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)V", "g", "LI2/L$d;", IntegerTokenConverter.CONVERTER_KEY, "()LI2/L$d;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public final class C4702b extends C1384v<C4702b> {

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        public final ImportSettingsByLinkViewModel.d<?> settingKey;

        /* JADX INFO: renamed from: h */
        public final /* synthetic */ ImportSettingsByLinkFragment f16767h;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.ImportSettingsByLinkFragment$b$a */
        /* JADX INFO: compiled from: ImportSettingsByLinkFragment.kt */
        @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"LN4/e0$a;", "LN4/e0;", "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;", "view", "LN4/P$b;", "LN4/P;", "<anonymous parameter 1>", "Le7/E;", "a", "(LN4/e0$a;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;LN4/P$b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10191o<UniversalViewHolder.a, ConstructITI, RecyclerAdapter.b, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ String f16768e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ String f16769i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ Integer f16770j;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(String str, String str2, Integer num) {
                super(3);
                this.f16768e = str;
                this.f16769i = str2;
                this.f16770j = num;
            }

            /* JADX INFO: renamed from: a */
            public final void m17860a(UniversalViewHolder.a aVar, ConstructITI view, RecyclerAdapter.b bVar) {
                Intrinsics3.m34267g(aVar, "$this$null");
                Intrinsics3.m34267g(view, "view");
                Intrinsics3.m34267g(bVar, "<anonymous parameter 1>");
                view.setMiddleTitle(this.f16768e);
                String str = this.f16769i;
                view.setMiddleSummary(str != null ? (String) StringExtensions3.m39841e(str) : null);
                Integer num = this.f16770j;
                if (num != null) {
                    StartImage.a.m37260a(view, num.intValue(), false, 2, null);
                } else {
                    StartImage.a.m37261b(view, null, false, 2, null);
                }
            }

            @Override // p488t7.InterfaceC10191o
            public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, ConstructITI constructITI, RecyclerAdapter.b bVar) {
                m17860a(aVar, constructITI, bVar);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.ImportSettingsByLinkFragment$b$b */
        /* JADX INFO: compiled from: ImportSettingsByLinkFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/ImportSettingsByLinkFragment$b;", "Lcom/adguard/android/ui/fragment/ImportSettingsByLinkFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/ImportSettingsByLinkFragment$b;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<C4702b, Boolean> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ ImportSettingsByLinkViewModel.d<?> f16771e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(ImportSettingsByLinkViewModel.d<?> dVar) {
                super(1);
                this.f16771e = dVar;
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C4702b it) {
                Intrinsics3.m34267g(it, "it");
                ImportSettingsByLinkViewModel.d<?> dVarM17859i = it.m17859i();
                KClass kClassM34216b = dVarM17859i != null ? Reflection.m34216b(dVarM17859i.getClass()) : null;
                ImportSettingsByLinkViewModel.d<?> dVar = this.f16771e;
                return Boolean.valueOf(Intrinsics3.m34262b(kClassM34216b, dVar != null ? Reflection.m34216b(dVar.getClass()) : null));
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4702b(ImportSettingsByLinkFragment importSettingsByLinkFragment, ImportSettingsByLinkViewModel.d<?> dVar, String title, String str, Integer num) {
            super(new a(title, str, num), null, new b(dVar), null, false, 26, null);
            Intrinsics3.m34267g(title, "title");
            this.f16767h = importSettingsByLinkFragment;
            this.settingKey = dVar;
        }

        /* JADX INFO: renamed from: i */
        public final ImportSettingsByLinkViewModel.d<?> m17859i() {
            return this.settingKey;
        }

        public /* synthetic */ C4702b(ImportSettingsByLinkFragment importSettingsByLinkFragment, ImportSettingsByLinkViewModel.d dVar, String str, String str2, Integer num, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this(importSettingsByLinkFragment, dVar, str, (i10 & 4) != 0 ? null : str2, (i10 & 8) != 0 ? null : num);
        }
    }
}
