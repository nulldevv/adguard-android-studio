package com.adguard.android.p269ui.fragment.p271tv;

import android.animation.Animator;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentViewModelLazy;
import androidx.p516lifecycle.HasDefaultViewModelProviderFactory;
import androidx.p516lifecycle.LifecycleOwner;
import androidx.p516lifecycle.Observer;
import androidx.p516lifecycle.ViewModelProvider;
import androidx.p516lifecycle.ViewModelStore;
import androidx.p516lifecycle.ViewModelStoreOwner;
import androidx.p516lifecycle.viewmodel.CreationExtras;
import com.adguard.android.p269ui.fragment.p271tv.TvUpdatesFragment;
import p016B6.InterfaceC0107a;
import p050F4.StateBox;
import p050F4.StateBoxBuilder;
import p058G3.TvDialogFragment;
import p175T3.VisibilityExtensions;
import p197V7.StringsJVM;
import p251b2.TvDialogUpdatesViewModel;
import p263c4.RealTimeLiveData;
import p284d4.Animation;
import p289e.C5310e;
import p289e.C5311f;
import p289e.C5315j;
import p329i.ApkDownloadingProgress;
import p329i.AppBackendUpdateInfo;
import p376m6.Lazy5;
import p376m6.Lazy7;
import p376m6.LazyJVM;
import p376m6.Unit;
import p456u6.EnumEntries;
import p456u6.EnumEntries2;
import p482x2.DataHashable;
import p492y2.ViewModelFactory;
import p494y4.OptionalHolder;
import p509F2.AsyncLoggerDecorator;
import p509F2.LoggerFactory;
import p522kotlin.Function;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.FunctionAdapter;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;
import p522kotlin.jvm.internal.Reflection;

/* JADX INFO: compiled from: TvUpdatesFragment.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u00132\u00020\u0001:\u000289B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ!\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0003J\u000f\u0010\u0012\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0012\u0010\u0003J\u0011\u0010\u0013\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0015\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001c\u001a\u00020\u00192\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u001c\u0010\u001bJ9\u0010\"\u001a\u00020\u000e2\u000e\u0010\u001e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\u001d2\u0006\u0010\u001f\u001a\u00020\n2\u0010\b\u0002\u0010!\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010 H\u0002¢\u0006\u0004\b\"\u0010#J\u0013\u0010%\u001a\u00020$*\u00020\u0017H\u0002¢\u0006\u0004\b%\u0010&J\u0013\u0010'\u001a\u00020\u000e*\u00020\nH\u0002¢\u0006\u0004\b'\u0010\u0016J\u0013\u0010(\u001a\u00020\u000e*\u00020\nH\u0002¢\u0006\u0004\b(\u0010\u0016R\u001b\u0010.\u001a\u00020)8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-R$\u00103\u001a\u0010\u0012\u0004\u0012\u000200\u0012\u0004\u0012\u00020$\u0018\u00010/8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u00102R\u0018\u00107\u001a\u0004\u0018\u0001048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u00106¨\u0006:"}, m19802d2 = {"Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment;", "LG3/b;", "<init>", "()V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "Lm6/E;", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onResume", "onDestroyView", "m", "()Landroid/view/View;", "F", "(Landroid/view/View;)V", "Lb2/t$e;", "configuration", "", "D", "(Lb2/t$e;)Z", "E", "", "from", "to", "Lkotlin/Function0;", "onContainerReady", "y", "([Landroid/view/View;Landroid/view/View;LB6/a;)V", "Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment$b;", "G", "(Lb2/t$e;)Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment$b;", "B", "A", "Lb2/t;", "j", "Lm6/g;", "C", "()Lb2/t;", "vm", "LF4/a;", "", "k", "LF4/a;", "updateStateBox", "Landroid/animation/Animator;", "l", "Landroid/animation/Animator;", "currentAnimator", "a", "b", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class TvUpdatesFragment extends TvDialogFragment {

    /* JADX INFO: renamed from: n */
    public static final AsyncLoggerDecorator f10164n = new AsyncLoggerDecorator(LoggerFactory.f1319a.m1582b(Reflection.m19809b(TvUpdatesFragment.class)));

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final Lazy5 vm;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public StateBox<Object, EnumC3932b> updateStateBox;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public Animator currentAnimator;

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.TvUpdatesFragment$b */
    /* JADX INFO: compiled from: TvUpdatesFragment.kt */
    @Metadata(m19801d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\r\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u00012\u00020\u0002B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004R\u0014\u0010\b\u001a\u00020\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011¨\u0006\u0012"}, m19802d2 = {"Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment$b;", "", "Lx2/c;", "<init>", "(Ljava/lang/String;I)V", "", "getDataHash", "()J", "dataHash", "Done", "Updating", "Downloading", "FilterErrorAppUpdateAvailable", "FilterErrorAppUpdateNotAvailable", "AppUpdateAvailable", "AppUpdateDownloaded", "AppUpdateDownloadError", "SomeUpdatesNotInstalled", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public enum EnumC3932b implements DataHashable {
        Done,
        Updating,
        Downloading,
        FilterErrorAppUpdateAvailable,
        FilterErrorAppUpdateNotAvailable,
        AppUpdateAvailable,
        AppUpdateDownloaded,
        AppUpdateDownloadError,
        SomeUpdatesNotInstalled;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntries2.m25252a(values());

        public static EnumEntries<EnumC3932b> getEntries() {
            return $ENTRIES;
        }

        public long getDataHash() {
            return ordinal();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.TvUpdatesFragment$c */
    /* JADX INFO: compiled from: TvUpdatesFragment.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C3933c extends Lambda implements InterfaceC0107a<Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ View[] f10168e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ TvUpdatesFragment f10169i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ View f10170j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ InterfaceC0107a<Unit> f10171k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3933c(View[] viewArr, TvUpdatesFragment tvUpdatesFragment, View view, InterfaceC0107a<Unit> interfaceC0107a) {
            super(0);
            this.f10168e = viewArr;
            this.f10169i = tvUpdatesFragment;
            this.f10170j = view;
            this.f10171k = interfaceC0107a;
        }

        @Override // p016B6.InterfaceC0107a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            View[] viewArr = this.f10168e;
            TvUpdatesFragment tvUpdatesFragment = this.f10169i;
            for (View view : viewArr) {
                if (view != null) {
                    tvUpdatesFragment.m11467A(view);
                }
            }
            this.f10169i.m11468B(this.f10170j);
            InterfaceC0107a<Unit> interfaceC0107a = this.f10171k;
            if (interfaceC0107a != null) {
                interfaceC0107a.invoke();
            }
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.TvUpdatesFragment$d */
    /* JADX INFO: compiled from: TvUpdatesFragment.kt */
    @Metadata(m19801d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m19802d2 = {"Ly4/b;", "Lb2/t$e;", "it", "Lm6/E;", "a", "(Ly4/b;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C3934d extends Lambda implements Function1<OptionalHolder<TvDialogUpdatesViewModel.UpdateConfiguration>, Unit> {
        public C3934d() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m11475a(OptionalHolder<TvDialogUpdatesViewModel.UpdateConfiguration> it) {
            StateBox stateBox;
            Intrinsics.m19859f(it, "it");
            TvDialogUpdatesViewModel.UpdateConfiguration updateConfigurationM26196a = it.m26196a();
            if (updateConfigurationM26196a == null || (stateBox = TvUpdatesFragment.this.updateStateBox) == null) {
                return;
            }
            stateBox.m1634a(TvUpdatesFragment.this.m11473G(updateConfigurationM26196a));
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(OptionalHolder<TvDialogUpdatesViewModel.UpdateConfiguration> optionalHolder) {
            m11475a(optionalHolder);
            return Unit.f18551a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.TvUpdatesFragment$e */
    /* JADX INFO: compiled from: TvUpdatesFragment.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Li/a;", "it", "Lm6/E;", "a", "(Li/a;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C3935e extends Lambda implements Function1<ApkDownloadingProgress, Unit> {
        public C3935e() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m11476a(ApkDownloadingProgress it) {
            StateBox stateBox;
            Intrinsics.m19859f(it, "it");
            if (it instanceof ApkDownloadingProgress.a) {
                StateBox stateBox2 = TvUpdatesFragment.this.updateStateBox;
                if (stateBox2 != null) {
                    stateBox2.m1634a(EnumC3932b.AppUpdateDownloaded);
                    return;
                }
                return;
            }
            if (it instanceof ApkDownloadingProgress.c) {
                StateBox stateBox3 = TvUpdatesFragment.this.updateStateBox;
                if (stateBox3 != null) {
                    stateBox3.m1634a(EnumC3932b.Downloading);
                    return;
                }
                return;
            }
            if (!(it instanceof ApkDownloadingProgress.b) || (stateBox = TvUpdatesFragment.this.updateStateBox) == null) {
                return;
            }
            stateBox.m1634a(EnumC3932b.AppUpdateDownloadError);
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(ApkDownloadingProgress apkDownloadingProgress) {
            m11476a(apkDownloadingProgress);
            return Unit.f18551a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.TvUpdatesFragment$f */
    /* JADX INFO: compiled from: TvUpdatesFragment.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public static final class C3936f implements Observer, FunctionAdapter {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Function1 f10174a;

        public C3936f(Function1 function) {
            Intrinsics.m19859f(function, "function");
            this.f10174a = function;
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof Observer) && (obj instanceof FunctionAdapter)) {
                return Intrinsics.m19854a(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // p522kotlin.jvm.internal.FunctionAdapter
        public final Function<?> getFunctionDelegate() {
            return this.f10174a;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        @Override // androidx.p516lifecycle.Observer
        public final /* synthetic */ void onChanged(Object obj) {
            this.f10174a.invoke(obj);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.TvUpdatesFragment$g */
    /* JADX INFO: compiled from: TvUpdatesFragment.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"", "it", "Lm6/E;", "invoke", "(Ljava/lang/Object;)V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C3937g extends Lambda implements Function1<Object, Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ ConstraintLayout f10176i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ ConstraintLayout f10177j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ ConstraintLayout f10178k;

        /* JADX INFO: renamed from: l */
        public final /* synthetic */ TextView f10179l;

        /* JADX INFO: renamed from: m */
        public final /* synthetic */ View f10180m;

        /* JADX INFO: renamed from: n */
        public final /* synthetic */ TextView f10181n;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3937g(ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, ConstraintLayout constraintLayout3, TextView textView, View view, TextView textView2) {
            super(1);
            this.f10176i = constraintLayout;
            this.f10177j = constraintLayout2;
            this.f10178k = constraintLayout3;
            this.f10179l = textView;
            this.f10180m = view;
            this.f10181n = textView2;
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Object obj) {
            invoke2(obj);
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(Object it) {
            Intrinsics.m19859f(it, "it");
            TvUpdatesFragment tvUpdatesFragment = TvUpdatesFragment.this;
            View[] viewArr = {this.f10176i, this.f10177j};
            ConstraintLayout loadingContainer = this.f10178k;
            Intrinsics.m19858e(loadingContainer, "$loadingContainer");
            TvUpdatesFragment.m11466z(tvUpdatesFragment, viewArr, loadingContainer, null, 4, null);
            this.f10179l.setText(this.f10180m.getContext().getString(C5315j.f12802x2));
            TextView loadingSummary = this.f10181n;
            Intrinsics.m19858e(loadingSummary, "$loadingSummary");
            VisibilityExtensions.m6344a(loadingSummary, true);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.TvUpdatesFragment$h */
    /* JADX INFO: compiled from: TvUpdatesFragment.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"", "it", "Lm6/E;", "invoke", "(Ljava/lang/Object;)V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C3938h extends Lambda implements Function1<Object, Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ ConstraintLayout f10183i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ ConstraintLayout f10184j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ ConstraintLayout f10185k;

        /* JADX INFO: renamed from: l */
        public final /* synthetic */ TextView f10186l;

        /* JADX INFO: renamed from: m */
        public final /* synthetic */ View f10187m;

        /* JADX INFO: renamed from: n */
        public final /* synthetic */ TextView f10188n;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3938h(ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, ConstraintLayout constraintLayout3, TextView textView, View view, TextView textView2) {
            super(1);
            this.f10183i = constraintLayout;
            this.f10184j = constraintLayout2;
            this.f10185k = constraintLayout3;
            this.f10186l = textView;
            this.f10187m = view;
            this.f10188n = textView2;
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Object obj) {
            invoke2(obj);
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(Object it) {
            Intrinsics.m19859f(it, "it");
            TvUpdatesFragment tvUpdatesFragment = TvUpdatesFragment.this;
            View[] viewArr = {this.f10183i, this.f10184j};
            ConstraintLayout loadingContainer = this.f10185k;
            Intrinsics.m19858e(loadingContainer, "$loadingContainer");
            TvUpdatesFragment.m11466z(tvUpdatesFragment, viewArr, loadingContainer, null, 4, null);
            this.f10186l.setText(this.f10187m.getContext().getString(C5315j.f12730l2));
            TextView loadingSummary = this.f10188n;
            Intrinsics.m19858e(loadingSummary, "$loadingSummary");
            VisibilityExtensions.m6346c(loadingSummary);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.TvUpdatesFragment$i */
    /* JADX INFO: compiled from: TvUpdatesFragment.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"", "it", "Lm6/E;", "invoke", "(Ljava/lang/Object;)V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C3939i extends Lambda implements Function1<Object, Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ ConstraintLayout f10190i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ ConstraintLayout f10191j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ ConstraintLayout f10192k;

        /* JADX INFO: renamed from: l */
        public final /* synthetic */ TextView f10193l;

        /* JADX INFO: renamed from: m */
        public final /* synthetic */ View f10194m;

        /* JADX INFO: renamed from: n */
        public final /* synthetic */ TextView f10195n;

        /* JADX INFO: renamed from: o */
        public final /* synthetic */ Button f10196o;

        /* JADX INFO: renamed from: p */
        public final /* synthetic */ Button f10197p;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.TvUpdatesFragment$i$a */
        /* JADX INFO: compiled from: TvUpdatesFragment.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC0107a<Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ Button f10198e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(Button button) {
                super(0);
                this.f10198e = button;
            }

            @Override // p016B6.InterfaceC0107a
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f18551a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                this.f10198e.requestFocus();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3939i(ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, ConstraintLayout constraintLayout3, TextView textView, View view, TextView textView2, Button button, Button button2) {
            super(1);
            this.f10190i = constraintLayout;
            this.f10191j = constraintLayout2;
            this.f10192k = constraintLayout3;
            this.f10193l = textView;
            this.f10194m = view;
            this.f10195n = textView2;
            this.f10196o = button;
            this.f10197p = button2;
        }

        /* JADX INFO: renamed from: c */
        public static final void m11479c(TvUpdatesFragment this$0, View view) {
            Intrinsics.m19859f(this$0, "this$0");
            StateBox stateBox = this$0.updateStateBox;
            if (stateBox != null) {
                stateBox.m1634a(EnumC3932b.Updating);
            }
            this$0.m11469C().m9914j();
        }

        /* JADX INFO: renamed from: d */
        public static final void m11480d(TvUpdatesFragment this$0, View view) {
            Intrinsics.m19859f(this$0, "this$0");
            StateBox stateBox = this$0.updateStateBox;
            if (stateBox != null) {
                stateBox.m1634a(EnumC3932b.SomeUpdatesNotInstalled);
            }
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Object obj) {
            invoke2(obj);
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(Object it) {
            Intrinsics.m19859f(it, "it");
            TvUpdatesFragment tvUpdatesFragment = TvUpdatesFragment.this;
            View[] viewArr = {this.f10190i, this.f10191j};
            ConstraintLayout intermediateContainer = this.f10192k;
            Intrinsics.m19858e(intermediateContainer, "$intermediateContainer");
            tvUpdatesFragment.m11474y(viewArr, intermediateContainer, new a(this.f10196o));
            this.f10193l.setText(this.f10194m.getContext().getString(C5315j.f12742n2));
            this.f10195n.setText(this.f10194m.getContext().getString(C5315j.f12736m2));
            Button button = this.f10196o;
            View view = this.f10194m;
            final TvUpdatesFragment tvUpdatesFragment2 = TvUpdatesFragment.this;
            button.setText(view.getContext().getString(C5315j.f12790v2));
            button.setOnClickListener(new View.OnClickListener() { // from class: G1.S
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    TvUpdatesFragment.C3939i.m11479c(tvUpdatesFragment2, view2);
                }
            });
            Button button2 = this.f10197p;
            View view2 = this.f10194m;
            final TvUpdatesFragment tvUpdatesFragment3 = TvUpdatesFragment.this;
            button2.setText(view2.getContext().getString(C5315j.f12766r2));
            button2.setOnClickListener(new View.OnClickListener() { // from class: G1.T
                @Override // android.view.View.OnClickListener
                public final void onClick(View view3) {
                    TvUpdatesFragment.C3939i.m11480d(tvUpdatesFragment3, view3);
                }
            });
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.TvUpdatesFragment$j */
    /* JADX INFO: compiled from: TvUpdatesFragment.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"", "it", "Lm6/E;", "invoke", "(Ljava/lang/Object;)V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C3940j extends Lambda implements Function1<Object, Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ ConstraintLayout f10200i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ ConstraintLayout f10201j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ ConstraintLayout f10202k;

        /* JADX INFO: renamed from: l */
        public final /* synthetic */ TextView f10203l;

        /* JADX INFO: renamed from: m */
        public final /* synthetic */ View f10204m;

        /* JADX INFO: renamed from: n */
        public final /* synthetic */ TextView f10205n;

        /* JADX INFO: renamed from: o */
        public final /* synthetic */ Button f10206o;

        /* JADX INFO: renamed from: p */
        public final /* synthetic */ Button f10207p;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.TvUpdatesFragment$j$a */
        /* JADX INFO: compiled from: TvUpdatesFragment.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC0107a<Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ Button f10208e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(Button button) {
                super(0);
                this.f10208e = button;
            }

            @Override // p016B6.InterfaceC0107a
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f18551a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                this.f10208e.requestFocus();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3940j(ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, ConstraintLayout constraintLayout3, TextView textView, View view, TextView textView2, Button button, Button button2) {
            super(1);
            this.f10200i = constraintLayout;
            this.f10201j = constraintLayout2;
            this.f10202k = constraintLayout3;
            this.f10203l = textView;
            this.f10204m = view;
            this.f10205n = textView2;
            this.f10206o = button;
            this.f10207p = button2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: c */
        public static final void m11483c(TvUpdatesFragment this$0, View view) {
            Intrinsics.m19859f(this$0, "this$0");
            StateBox stateBox = this$0.updateStateBox;
            if (stateBox != null) {
                stateBox.m1634a(EnumC3932b.Updating);
            }
            this$0.m11469C().m9914j();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: d */
        public static final void m11484d(TvUpdatesFragment this$0, View view) {
            Intrinsics.m19859f(this$0, "this$0");
            StateBox stateBox = this$0.updateStateBox;
            if (stateBox != null) {
                stateBox.m1634a(EnumC3932b.AppUpdateAvailable);
            }
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Object obj) {
            invoke2(obj);
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(Object it) {
            Intrinsics.m19859f(it, "it");
            TvUpdatesFragment tvUpdatesFragment = TvUpdatesFragment.this;
            View[] viewArr = {this.f10200i, this.f10201j};
            ConstraintLayout intermediateContainer = this.f10202k;
            Intrinsics.m19858e(intermediateContainer, "$intermediateContainer");
            tvUpdatesFragment.m11474y(viewArr, intermediateContainer, new a(this.f10206o));
            this.f10203l.setText(this.f10204m.getContext().getString(C5315j.f12742n2));
            this.f10205n.setText(this.f10204m.getContext().getString(C5315j.f12736m2));
            Button button = this.f10206o;
            View view = this.f10204m;
            final TvUpdatesFragment tvUpdatesFragment2 = TvUpdatesFragment.this;
            button.setText(view.getContext().getString(C5315j.f12790v2));
            button.setOnClickListener(new View.OnClickListener() { // from class: G1.U
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    TvUpdatesFragment.C3940j.m11483c(tvUpdatesFragment2, view2);
                }
            });
            Button button2 = this.f10207p;
            View view2 = this.f10204m;
            final TvUpdatesFragment tvUpdatesFragment3 = TvUpdatesFragment.this;
            button2.setText(view2.getContext().getString(C5315j.f12766r2));
            button2.setOnClickListener(new View.OnClickListener() { // from class: G1.V
                @Override // android.view.View.OnClickListener
                public final void onClick(View view3) {
                    TvUpdatesFragment.C3940j.m11484d(tvUpdatesFragment3, view3);
                }
            });
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.TvUpdatesFragment$k */
    /* JADX INFO: compiled from: TvUpdatesFragment.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"", "it", "Lm6/E;", "invoke", "(Ljava/lang/Object;)V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C3941k extends Lambda implements Function1<Object, Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ ConstraintLayout f10210i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ ConstraintLayout f10211j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ ConstraintLayout f10212k;

        /* JADX INFO: renamed from: l */
        public final /* synthetic */ TextView f10213l;

        /* JADX INFO: renamed from: m */
        public final /* synthetic */ View f10214m;

        /* JADX INFO: renamed from: n */
        public final /* synthetic */ TextView f10215n;

        /* JADX INFO: renamed from: o */
        public final /* synthetic */ Button f10216o;

        /* JADX INFO: renamed from: p */
        public final /* synthetic */ Button f10217p;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.TvUpdatesFragment$k$a */
        /* JADX INFO: compiled from: TvUpdatesFragment.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC0107a<Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ Button f10218e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(Button button) {
                super(0);
                this.f10218e = button;
            }

            @Override // p016B6.InterfaceC0107a
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f18551a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                this.f10218e.requestFocus();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3941k(ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, ConstraintLayout constraintLayout3, TextView textView, View view, TextView textView2, Button button, Button button2) {
            super(1);
            this.f10210i = constraintLayout;
            this.f10211j = constraintLayout2;
            this.f10212k = constraintLayout3;
            this.f10213l = textView;
            this.f10214m = view;
            this.f10215n = textView2;
            this.f10216o = button;
            this.f10217p = button2;
        }

        /* JADX INFO: renamed from: c */
        public static final void m11487c(AppBackendUpdateInfo appBackendUpdateInfo, TvUpdatesFragment this$0, View view) {
            Intrinsics.m19859f(this$0, "this$0");
            String updateUrl = appBackendUpdateInfo != null ? appBackendUpdateInfo.getUpdateUrl() : null;
            if (updateUrl != null && StringsJVM.m7141w(updateUrl, ".apk", false, 2, null)) {
                this$0.m11469C().m9919o(updateUrl, appBackendUpdateInfo != null ? appBackendUpdateInfo.getVersion() : null);
                return;
            }
            StateBox stateBox = this$0.updateStateBox;
            if (stateBox != null) {
                stateBox.m1634a(EnumC3932b.Done);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: d */
        public static final void m11488d(TvUpdatesFragment this$0, View view) {
            Intrinsics.m19859f(this$0, "this$0");
            StateBox stateBox = this$0.updateStateBox;
            if (stateBox != null) {
                stateBox.m1634a(EnumC3932b.SomeUpdatesNotInstalled);
            }
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Object obj) {
            invoke2(obj);
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(Object it) {
            TvDialogUpdatesViewModel.UpdateConfiguration updateConfigurationM26196a;
            Intrinsics.m19859f(it, "it");
            OptionalHolder<TvDialogUpdatesViewModel.UpdateConfiguration> value = TvUpdatesFragment.this.m11469C().m9912h().getValue();
            TvDialogUpdatesViewModel.a appUpdateInfo = (value == null || (updateConfigurationM26196a = value.m26196a()) == null) ? null : updateConfigurationM26196a.getAppUpdateInfo();
            TvDialogUpdatesViewModel.a.Success success = appUpdateInfo instanceof TvDialogUpdatesViewModel.a.Success ? (TvDialogUpdatesViewModel.a.Success) appUpdateInfo : null;
            final AppBackendUpdateInfo applicationUpdateResponse = success != null ? success.getApplicationUpdateResponse() : null;
            TvUpdatesFragment tvUpdatesFragment = TvUpdatesFragment.this;
            View[] viewArr = {this.f10210i, this.f10211j};
            ConstraintLayout intermediateContainer = this.f10212k;
            Intrinsics.m19858e(intermediateContainer, "$intermediateContainer");
            tvUpdatesFragment.m11474y(viewArr, intermediateContainer, new a(this.f10216o));
            this.f10213l.setText(this.f10214m.getContext().getString(C5315j.f12748o2));
            this.f10215n.setText(this.f10214m.getContext().getString(C5315j.f12760q2));
            Button button = this.f10216o;
            View view = this.f10214m;
            final TvUpdatesFragment tvUpdatesFragment2 = TvUpdatesFragment.this;
            button.setText(view.getContext().getString(C5315j.f12724k2));
            button.setOnClickListener(new View.OnClickListener() { // from class: G1.W
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    TvUpdatesFragment.C3941k.m11487c(applicationUpdateResponse, tvUpdatesFragment2, view2);
                }
            });
            Button button2 = this.f10217p;
            View view2 = this.f10214m;
            final TvUpdatesFragment tvUpdatesFragment3 = TvUpdatesFragment.this;
            button2.setText(view2.getContext().getString(C5315j.f12766r2));
            button2.setOnClickListener(new View.OnClickListener() { // from class: G1.X
                @Override // android.view.View.OnClickListener
                public final void onClick(View view3) {
                    TvUpdatesFragment.C3941k.m11488d(tvUpdatesFragment3, view3);
                }
            });
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.TvUpdatesFragment$l */
    /* JADX INFO: compiled from: TvUpdatesFragment.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"", "it", "Lm6/E;", "invoke", "(Ljava/lang/Object;)V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C3942l extends Lambda implements Function1<Object, Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ ConstraintLayout f10220i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ ConstraintLayout f10221j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ ConstraintLayout f10222k;

        /* JADX INFO: renamed from: l */
        public final /* synthetic */ TextView f10223l;

        /* JADX INFO: renamed from: m */
        public final /* synthetic */ View f10224m;

        /* JADX INFO: renamed from: n */
        public final /* synthetic */ TextView f10225n;

        /* JADX INFO: renamed from: o */
        public final /* synthetic */ Button f10226o;

        /* JADX INFO: renamed from: p */
        public final /* synthetic */ Button f10227p;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.TvUpdatesFragment$l$a */
        /* JADX INFO: compiled from: TvUpdatesFragment.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC0107a<Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ Button f10228e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(Button button) {
                super(0);
                this.f10228e = button;
            }

            @Override // p016B6.InterfaceC0107a
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f18551a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                this.f10228e.requestFocus();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3942l(ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, ConstraintLayout constraintLayout3, TextView textView, View view, TextView textView2, Button button, Button button2) {
            super(1);
            this.f10220i = constraintLayout;
            this.f10221j = constraintLayout2;
            this.f10222k = constraintLayout3;
            this.f10223l = textView;
            this.f10224m = view;
            this.f10225n = textView2;
            this.f10226o = button;
            this.f10227p = button2;
        }

        /* JADX INFO: renamed from: c */
        public static final void m11491c(Uri uri, TvUpdatesFragment this$0, FragmentActivity activity, View view) {
            Intrinsics.m19859f(this$0, "this$0");
            Intrinsics.m19859f(activity, "$activity");
            if (uri != null) {
                this$0.m11469C().m9913i(activity, uri);
            }
        }

        /* JADX INFO: renamed from: d */
        public static final void m11492d(TvUpdatesFragment this$0, View view) {
            Intrinsics.m19859f(this$0, "this$0");
            StateBox stateBox = this$0.updateStateBox;
            if (stateBox != null) {
                stateBox.m1634a(EnumC3932b.SomeUpdatesNotInstalled);
            }
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Object obj) {
            invoke2(obj);
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(Object it) {
            Intrinsics.m19859f(it, "it");
            final FragmentActivity activity = TvUpdatesFragment.this.getActivity();
            if (activity == null) {
                return;
            }
            ApkDownloadingProgress value = TvUpdatesFragment.this.m11469C().m9911g().getValue();
            ApkDownloadingProgress.a aVar = value instanceof ApkDownloadingProgress.a ? (ApkDownloadingProgress.a) value : null;
            final Uri apkFileUri = aVar != null ? aVar.getApkFileUri() : null;
            TvUpdatesFragment tvUpdatesFragment = TvUpdatesFragment.this;
            View[] viewArr = {this.f10220i, this.f10221j};
            ConstraintLayout intermediateContainer = this.f10222k;
            Intrinsics.m19858e(intermediateContainer, "$intermediateContainer");
            tvUpdatesFragment.m11474y(viewArr, intermediateContainer, new a(this.f10226o));
            this.f10223l.setText(this.f10224m.getContext().getString(C5315j.f12754p2));
            this.f10225n.setText(this.f10224m.getContext().getString(C5315j.f12760q2));
            Button button = this.f10226o;
            View view = this.f10224m;
            final TvUpdatesFragment tvUpdatesFragment2 = TvUpdatesFragment.this;
            button.setText(view.getContext().getString(C5315j.f12796w2));
            button.setOnClickListener(new View.OnClickListener() { // from class: G1.Y
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    TvUpdatesFragment.C3942l.m11491c(apkFileUri, tvUpdatesFragment2, activity, view2);
                }
            });
            Button button2 = this.f10227p;
            View view2 = this.f10224m;
            final TvUpdatesFragment tvUpdatesFragment3 = TvUpdatesFragment.this;
            button2.setText(view2.getContext().getString(C5315j.f12766r2));
            button2.setOnClickListener(new View.OnClickListener() { // from class: G1.Z
                @Override // android.view.View.OnClickListener
                public final void onClick(View view3) {
                    TvUpdatesFragment.C3942l.m11492d(tvUpdatesFragment3, view3);
                }
            });
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.TvUpdatesFragment$m */
    /* JADX INFO: compiled from: TvUpdatesFragment.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"", "it", "Lm6/E;", "invoke", "(Ljava/lang/Object;)V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C3943m extends Lambda implements Function1<Object, Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ ConstraintLayout f10230i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ ConstraintLayout f10231j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ ConstraintLayout f10232k;

        /* JADX INFO: renamed from: l */
        public final /* synthetic */ TextView f10233l;

        /* JADX INFO: renamed from: m */
        public final /* synthetic */ View f10234m;

        /* JADX INFO: renamed from: n */
        public final /* synthetic */ TextView f10235n;

        /* JADX INFO: renamed from: o */
        public final /* synthetic */ Button f10236o;

        /* JADX INFO: renamed from: p */
        public final /* synthetic */ Button f10237p;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.TvUpdatesFragment$m$a */
        /* JADX INFO: compiled from: TvUpdatesFragment.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC0107a<Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ Button f10238e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(Button button) {
                super(0);
                this.f10238e = button;
            }

            @Override // p016B6.InterfaceC0107a
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f18551a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                this.f10238e.requestFocus();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3943m(ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, ConstraintLayout constraintLayout3, TextView textView, View view, TextView textView2, Button button, Button button2) {
            super(1);
            this.f10230i = constraintLayout;
            this.f10231j = constraintLayout2;
            this.f10232k = constraintLayout3;
            this.f10233l = textView;
            this.f10234m = view;
            this.f10235n = textView2;
            this.f10236o = button;
            this.f10237p = button2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: c */
        public static final void m11495c(AppBackendUpdateInfo appBackendUpdateInfo, TvUpdatesFragment this$0, View view) {
            Intrinsics.m19859f(this$0, "this$0");
            String updateUrl = appBackendUpdateInfo != null ? appBackendUpdateInfo.getUpdateUrl() : null;
            if (updateUrl == null || !StringsJVM.m7141w(updateUrl, ".apk", false, 2, null)) {
                StateBox stateBox = this$0.updateStateBox;
                if (stateBox != null) {
                    stateBox.m1634a(EnumC3932b.Updating);
                }
                this$0.m11469C().m9914j();
                return;
            }
            StateBox stateBox2 = this$0.updateStateBox;
            if (stateBox2 != null) {
                stateBox2.m1634a(EnumC3932b.Downloading);
            }
            this$0.m11469C().m9919o(updateUrl, appBackendUpdateInfo != null ? appBackendUpdateInfo.getVersion() : null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: d */
        public static final void m11496d(TvUpdatesFragment this$0, View view) {
            Intrinsics.m19859f(this$0, "this$0");
            this$0.dismiss();
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Object obj) {
            invoke2(obj);
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(Object it) {
            TvDialogUpdatesViewModel.UpdateConfiguration updateConfigurationM26196a;
            Intrinsics.m19859f(it, "it");
            OptionalHolder<TvDialogUpdatesViewModel.UpdateConfiguration> value = TvUpdatesFragment.this.m11469C().m9912h().getValue();
            TvDialogUpdatesViewModel.a appUpdateInfo = (value == null || (updateConfigurationM26196a = value.m26196a()) == null) ? null : updateConfigurationM26196a.getAppUpdateInfo();
            TvDialogUpdatesViewModel.a.Success success = appUpdateInfo instanceof TvDialogUpdatesViewModel.a.Success ? (TvDialogUpdatesViewModel.a.Success) appUpdateInfo : null;
            final AppBackendUpdateInfo applicationUpdateResponse = success != null ? success.getApplicationUpdateResponse() : null;
            TvUpdatesFragment tvUpdatesFragment = TvUpdatesFragment.this;
            View[] viewArr = {this.f10230i, this.f10231j};
            ConstraintLayout intermediateContainer = this.f10232k;
            Intrinsics.m19858e(intermediateContainer, "$intermediateContainer");
            tvUpdatesFragment.m11474y(viewArr, intermediateContainer, new a(this.f10236o));
            this.f10233l.setText(this.f10234m.getContext().getString(C5315j.f12712i2));
            this.f10235n.setText(this.f10234m.getContext().getString(C5315j.f12736m2));
            Button button = this.f10236o;
            View view = this.f10234m;
            final TvUpdatesFragment tvUpdatesFragment2 = TvUpdatesFragment.this;
            button.setText(view.getContext().getString(C5315j.f12790v2));
            button.setOnClickListener(new View.OnClickListener() { // from class: G1.a0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    TvUpdatesFragment.C3943m.m11495c(applicationUpdateResponse, tvUpdatesFragment2, view2);
                }
            });
            Button button2 = this.f10237p;
            View view2 = this.f10234m;
            final TvUpdatesFragment tvUpdatesFragment3 = TvUpdatesFragment.this;
            button2.setText(view2.getContext().getString(C5315j.f12718j2));
            button2.setOnClickListener(new View.OnClickListener() { // from class: G1.b0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view3) {
                    TvUpdatesFragment.C3943m.m11496d(tvUpdatesFragment3, view3);
                }
            });
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.TvUpdatesFragment$n */
    /* JADX INFO: compiled from: TvUpdatesFragment.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"", "it", "Lm6/E;", "invoke", "(Ljava/lang/Object;)V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C3944n extends Lambda implements Function1<Object, Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ ConstraintLayout f10240i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ ConstraintLayout f10241j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ ConstraintLayout f10242k;

        /* JADX INFO: renamed from: l */
        public final /* synthetic */ TextView f10243l;

        /* JADX INFO: renamed from: m */
        public final /* synthetic */ View f10244m;

        /* JADX INFO: renamed from: n */
        public final /* synthetic */ TextView f10245n;

        /* JADX INFO: renamed from: o */
        public final /* synthetic */ Button f10246o;

        /* JADX INFO: renamed from: p */
        public final /* synthetic */ Button f10247p;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.TvUpdatesFragment$n$a */
        /* JADX INFO: compiled from: TvUpdatesFragment.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC0107a<Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ Button f10248e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(Button button) {
                super(0);
                this.f10248e = button;
            }

            @Override // p016B6.InterfaceC0107a
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f18551a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                this.f10248e.requestFocus();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3944n(ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, ConstraintLayout constraintLayout3, TextView textView, View view, TextView textView2, Button button, Button button2) {
            super(1);
            this.f10240i = constraintLayout;
            this.f10241j = constraintLayout2;
            this.f10242k = constraintLayout3;
            this.f10243l = textView;
            this.f10244m = view;
            this.f10245n = textView2;
            this.f10246o = button;
            this.f10247p = button2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: c */
        public static final void m11499c(TvUpdatesFragment this$0, View view) {
            Intrinsics.m19859f(this$0, "this$0");
            this$0.dismiss();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: d */
        public static final void m11500d(TvUpdatesFragment this$0, View view) {
            Intrinsics.m19859f(this$0, "this$0");
            StateBox stateBox = this$0.updateStateBox;
            if (stateBox != null) {
                stateBox.m1634a(EnumC3932b.Updating);
            }
            this$0.m11469C().m9914j();
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Object obj) {
            invoke2(obj);
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(Object it) {
            Intrinsics.m19859f(it, "it");
            TvUpdatesFragment tvUpdatesFragment = TvUpdatesFragment.this;
            View[] viewArr = {this.f10240i, this.f10241j};
            ConstraintLayout intermediateContainer = this.f10242k;
            Intrinsics.m19858e(intermediateContainer, "$intermediateContainer");
            tvUpdatesFragment.m11474y(viewArr, intermediateContainer, new a(this.f10246o));
            this.f10243l.setText(this.f10244m.getContext().getString(C5315j.f12778t2));
            this.f10245n.setText(this.f10244m.getContext().getString(C5315j.f12772s2));
            Button button = this.f10246o;
            View view = this.f10244m;
            final TvUpdatesFragment tvUpdatesFragment2 = TvUpdatesFragment.this;
            button.setText(view.getContext().getString(C5315j.f12718j2));
            button.setOnClickListener(new View.OnClickListener() { // from class: G1.c0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    TvUpdatesFragment.C3944n.m11499c(tvUpdatesFragment2, view2);
                }
            });
            Button button2 = this.f10247p;
            View view2 = this.f10244m;
            final TvUpdatesFragment tvUpdatesFragment3 = TvUpdatesFragment.this;
            button2.setText(view2.getContext().getString(C5315j.f12784u2));
            button2.setOnClickListener(new View.OnClickListener() { // from class: G1.d0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view3) {
                    TvUpdatesFragment.C3944n.m11500d(tvUpdatesFragment3, view3);
                }
            });
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.TvUpdatesFragment$o */
    /* JADX INFO: compiled from: TvUpdatesFragment.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"", "it", "Lm6/E;", "invoke", "(Ljava/lang/Object;)V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C3945o extends Lambda implements Function1<Object, Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ ConstraintLayout f10250i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ ConstraintLayout f10251j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ ConstraintLayout f10252k;

        /* JADX INFO: renamed from: l */
        public final /* synthetic */ Button f10253l;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.TvUpdatesFragment$o$a */
        /* JADX INFO: compiled from: TvUpdatesFragment.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC0107a<Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ Button f10254e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(Button button) {
                super(0);
                this.f10254e = button;
            }

            @Override // p016B6.InterfaceC0107a
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f18551a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                this.f10254e.requestFocus();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3945o(ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, ConstraintLayout constraintLayout3, Button button) {
            super(1);
            this.f10250i = constraintLayout;
            this.f10251j = constraintLayout2;
            this.f10252k = constraintLayout3;
            this.f10253l = button;
        }

        /* JADX INFO: renamed from: b */
        public static final void m11502b(TvUpdatesFragment this$0, View view) {
            Intrinsics.m19859f(this$0, "this$0");
            this$0.dismiss();
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Object obj) {
            invoke2(obj);
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(Object it) {
            Intrinsics.m19859f(it, "it");
            TvUpdatesFragment tvUpdatesFragment = TvUpdatesFragment.this;
            View[] viewArr = {this.f10250i, this.f10251j};
            ConstraintLayout finishContainer = this.f10252k;
            Intrinsics.m19858e(finishContainer, "$finishContainer");
            tvUpdatesFragment.m11474y(viewArr, finishContainer, new a(this.f10253l));
            Button button = this.f10253l;
            final TvUpdatesFragment tvUpdatesFragment2 = TvUpdatesFragment.this;
            button.setOnClickListener(new View.OnClickListener() { // from class: G1.e0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    TvUpdatesFragment.C3945o.m11502b(tvUpdatesFragment2, view);
                }
            });
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.TvUpdatesFragment$p */
    /* JADX INFO: compiled from: FragmentExtensions.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Landroidx/lifecycle/ViewModel;", "T", "Landroidx/lifecycle/ViewModelProvider$Factory;", "invoke", "()Landroidx/lifecycle/ViewModelProvider$Factory;", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C3946p extends Lambda implements InterfaceC0107a<ViewModelProvider.Factory> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f10255e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3946p(String str) {
            super(0);
            this.f10255e = str;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p016B6.InterfaceC0107a
        public final ViewModelProvider.Factory invoke() {
            return new ViewModelFactory(this.f10255e, false);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.TvUpdatesFragment$q */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/fragment/app/Fragment;", "invoke", "()Landroidx/fragment/app/Fragment;", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C3947q extends Lambda implements InterfaceC0107a<Fragment> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Fragment f10256e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3947q(Fragment fragment) {
            super(0);
            this.f10256e = fragment;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p016B6.InterfaceC0107a
        public final Fragment invoke() {
            return this.f10256e;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.TvUpdatesFragment$r */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/ViewModelStoreOwner;", "invoke", "()Landroidx/lifecycle/ViewModelStoreOwner;", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C3948r extends Lambda implements InterfaceC0107a<ViewModelStoreOwner> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC0107a f10257e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3948r(InterfaceC0107a interfaceC0107a) {
            super(0);
            this.f10257e = interfaceC0107a;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p016B6.InterfaceC0107a
        public final ViewModelStoreOwner invoke() {
            return (ViewModelStoreOwner) this.f10257e.invoke();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.TvUpdatesFragment$s */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/ViewModelStore;", "invoke", "()Landroidx/lifecycle/ViewModelStore;", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C3949s extends Lambda implements InterfaceC0107a<ViewModelStore> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Lazy5 f10258e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3949s(Lazy5 lazy5) {
            super(0);
            this.f10258e = lazy5;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p016B6.InterfaceC0107a
        public final ViewModelStore invoke() {
            return FragmentViewModelLazy.m26431viewModels$lambda1(this.f10258e).getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.TvUpdatesFragment$t */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/viewmodel/CreationExtras;", "invoke", "()Landroidx/lifecycle/viewmodel/CreationExtras;", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C3950t extends Lambda implements InterfaceC0107a<CreationExtras> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC0107a f10259e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Lazy5 f10260i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3950t(InterfaceC0107a interfaceC0107a, Lazy5 lazy5) {
            super(0);
            this.f10259e = interfaceC0107a;
            this.f10260i = lazy5;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p016B6.InterfaceC0107a
        public final CreationExtras invoke() {
            CreationExtras creationExtras;
            InterfaceC0107a interfaceC0107a = this.f10259e;
            if (interfaceC0107a != null && (creationExtras = (CreationExtras) interfaceC0107a.invoke()) != null) {
                return creationExtras;
            }
            ViewModelStoreOwner viewModelStoreOwnerM26431viewModels$lambda1 = FragmentViewModelLazy.m26431viewModels$lambda1(this.f10260i);
            HasDefaultViewModelProviderFactory hasDefaultViewModelProviderFactory = viewModelStoreOwnerM26431viewModels$lambda1 instanceof HasDefaultViewModelProviderFactory ? (HasDefaultViewModelProviderFactory) viewModelStoreOwnerM26431viewModels$lambda1 : null;
            return hasDefaultViewModelProviderFactory != null ? hasDefaultViewModelProviderFactory.getDefaultViewModelCreationExtras() : CreationExtras.Empty.INSTANCE;
        }
    }

    public TvUpdatesFragment() {
        C3946p c3946p = new C3946p(null);
        Lazy5 lazy5M21606b = LazyJVM.m21606b(Lazy7.NONE, new C3948r(new C3947q(this)));
        this.vm = FragmentViewModelLazy.createViewModelLazy(this, Reflection.m19809b(TvDialogUpdatesViewModel.class), new C3949s(lazy5M21606b), new C3950t(null, lazy5M21606b), c3946p);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: z */
    public static /* synthetic */ void m11466z(TvUpdatesFragment tvUpdatesFragment, View[] viewArr, View view, InterfaceC0107a interfaceC0107a, int i9, Object obj) {
        if ((i9 & 4) != 0) {
            interfaceC0107a = null;
        }
        tvUpdatesFragment.m11474y(viewArr, view, interfaceC0107a);
    }

    /* JADX INFO: renamed from: A */
    public final void m11467A(View view) {
        if (view instanceof ViewGroup) {
            ((ViewGroup) view).setDescendantFocusability(393216);
        }
        view.setFocusable(false);
        view.setFocusableInTouchMode(false);
        view.setClickable(false);
    }

    /* JADX INFO: renamed from: B */
    public final void m11468B(View view) {
        if (view instanceof ViewGroup) {
            ((ViewGroup) view).setDescendantFocusability(262144);
        }
        view.setFocusable(true);
        view.setFocusableInTouchMode(true);
        view.setClickable(true);
    }

    /* JADX INFO: renamed from: C */
    public final TvDialogUpdatesViewModel m11469C() {
        return (TvDialogUpdatesViewModel) this.vm.getValue();
    }

    /* JADX INFO: renamed from: D */
    public final boolean m11470D(TvDialogUpdatesViewModel.UpdateConfiguration configuration) {
        return Intrinsics.m19854a(configuration.getFiltersUpdateInfo(), TvDialogUpdatesViewModel.c.a.f8169a) || Intrinsics.m19854a(configuration.getDnsFiltersUpdateInfo(), TvDialogUpdatesViewModel.b.C7764b.f8166a) || Intrinsics.m19854a(configuration.getSafebrowsingUpdateInfo(), TvDialogUpdatesViewModel.d.a.f8173a);
    }

    /* JADX INFO: renamed from: E */
    public final boolean m11471E(TvDialogUpdatesViewModel.UpdateConfiguration configuration) {
        return !(configuration.getAppUpdateInfo() instanceof TvDialogUpdatesViewModel.a.Success);
    }

    /* JADX INFO: renamed from: F */
    public final void m11472F(View view) {
        ConstraintLayout constraintLayout = (ConstraintLayout) view.findViewById(C5310e.f12270M0);
        ConstraintLayout constraintLayout2 = (ConstraintLayout) view.findViewById(C5310e.f12255H0);
        ConstraintLayout constraintLayout3 = (ConstraintLayout) view.findViewById(C5310e.f12385y0);
        TextView textView = (TextView) view.findViewById(C5310e.f12276O0);
        TextView textView2 = (TextView) view.findViewById(C5310e.f12273N0);
        TextView textView3 = (TextView) view.findViewById(C5310e.f12261J0);
        TextView textView4 = (TextView) view.findViewById(C5310e.f12258I0);
        Button button = (Button) view.findViewById(C5310e.f12321d);
        Button button2 = (Button) view.findViewById(C5310e.f12377v1);
        this.updateStateBox = new StateBoxBuilder(new Object()).m1636a(EnumC3932b.Updating, new C3937g(constraintLayout2, constraintLayout3, constraintLayout, textView, view, textView2)).m1636a(EnumC3932b.Downloading, new C3938h(constraintLayout2, constraintLayout3, constraintLayout, textView, view, textView2)).m1636a(EnumC3932b.FilterErrorAppUpdateNotAvailable, new C3939i(constraintLayout, constraintLayout3, constraintLayout2, textView3, view, textView4, button, button2)).m1636a(EnumC3932b.FilterErrorAppUpdateAvailable, new C3940j(constraintLayout, constraintLayout3, constraintLayout2, textView3, view, textView4, button, button2)).m1636a(EnumC3932b.AppUpdateAvailable, new C3941k(constraintLayout, constraintLayout3, constraintLayout2, textView3, view, textView4, button, button2)).m1636a(EnumC3932b.AppUpdateDownloaded, new C3942l(constraintLayout, constraintLayout3, constraintLayout2, textView3, view, textView4, button, button2)).m1636a(EnumC3932b.AppUpdateDownloadError, new C3943m(constraintLayout, constraintLayout3, constraintLayout2, textView3, view, textView4, button, button2)).m1636a(EnumC3932b.SomeUpdatesNotInstalled, new C3944n(constraintLayout, constraintLayout3, constraintLayout2, textView3, view, textView4, button, button2)).m1636a(EnumC3932b.Done, new C3945o(constraintLayout, constraintLayout2, constraintLayout3, (Button) view.findViewById(C5310e.f12382x0))).m1637b();
    }

    /* JADX INFO: renamed from: G */
    public final EnumC3932b m11473G(TvDialogUpdatesViewModel.UpdateConfiguration updateConfiguration) {
        f10164n.debug("Received configuration = " + updateConfiguration);
        boolean zM11470D = m11470D(updateConfiguration);
        boolean zM11471E = m11471E(updateConfiguration);
        if (zM11470D && zM11471E) {
            return EnumC3932b.FilterErrorAppUpdateNotAvailable;
        }
        if (zM11470D && !zM11471E) {
            return EnumC3932b.FilterErrorAppUpdateAvailable;
        }
        if (!zM11470D && (updateConfiguration.getAppUpdateInfo() instanceof TvDialogUpdatesViewModel.a.Success)) {
            return EnumC3932b.AppUpdateAvailable;
        }
        if (zM11470D || !(updateConfiguration.getAppUpdateInfo() instanceof TvDialogUpdatesViewModel.a.b)) {
            return (zM11470D || !(updateConfiguration.getAppUpdateInfo() instanceof TvDialogUpdatesViewModel.a.C7763a)) ? EnumC3932b.Done : EnumC3932b.Done;
        }
        return EnumC3932b.SomeUpdatesNotInstalled;
    }

    @Override // p193V3.TvFocusableNavigationFragment2
    /* JADX INFO: renamed from: m */
    public View getDisable() {
        return null;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.m19859f(inflater, "inflater");
        return inflater.inflate(C5311f.f12465x, container, false);
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        Animator animator = this.currentAnimator;
        if (animator != null) {
            animator.cancel();
        }
        this.currentAnimator = null;
        this.updateStateBox = null;
        super.onDestroyView();
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        StateBox<Object, EnumC3932b> stateBox = this.updateStateBox;
        if (stateBox != null) {
            stateBox.m1634a(EnumC3932b.Updating);
        }
        m11469C().m9914j();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.m19859f(view, "view");
        super.onViewCreated(view, savedInstanceState);
        m11472F(view);
        RealTimeLiveData<OptionalHolder<TvDialogUpdatesViewModel.UpdateConfiguration>> realTimeLiveDataM9912h = m11469C().m9912h();
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.m19858e(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        realTimeLiveDataM9912h.observe(viewLifecycleOwner, new C3936f(new C3934d()));
        RealTimeLiveData<ApkDownloadingProgress> realTimeLiveDataM9911g = m11469C().m9911g();
        LifecycleOwner viewLifecycleOwner2 = getViewLifecycleOwner();
        Intrinsics.m19858e(viewLifecycleOwner2, "getViewLifecycleOwner(...)");
        realTimeLiveDataM9911g.observe(viewLifecycleOwner2, new C3936f(new C3935e()));
    }

    /* JADX INFO: renamed from: y */
    public final void m11474y(View[] from, View to, InterfaceC0107a<Unit> onContainerReady) {
        Animator animator = this.currentAnimator;
        if (animator != null) {
            animator.cancel();
        }
        this.currentAnimator = Animation.m14340p(Animation.f12118a, from, false, new View[]{to}, false, new C3933c(from, this, to, onContainerReady), 10, null);
    }
}
