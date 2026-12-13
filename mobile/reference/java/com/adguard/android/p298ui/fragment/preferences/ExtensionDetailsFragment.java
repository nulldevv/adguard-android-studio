package com.adguard.android.p298ui.fragment.preferences;

import android.content.Context;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.format.DateUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.URLUtil;
import android.widget.TextView;
import androidx.annotation.StringRes;
import androidx.core.text.HtmlCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentViewModelLazy;
import androidx.navigation.NavBackStackEntry;
import androidx.navigation.NavController;
import androidx.p562lifecycle.HasDefaultViewModelProviderFactory;
import androidx.p562lifecycle.LifecycleOwner;
import androidx.p562lifecycle.Observer;
import androidx.p562lifecycle.SavedStateHandle;
import androidx.p562lifecycle.ViewModelProvider;
import androidx.p562lifecycle.ViewModelStore;
import androidx.p562lifecycle.ViewModelStoreOwner;
import androidx.p562lifecycle.viewmodel.CreationExtras;
import ch.qos.logback.core.CoreConstants;
import com.adguard.android.p298ui.activity.PromoActivity;
import com.adguard.android.p298ui.fragment.preferences.ExtensionDetailsFragment;
import com.adguard.mobile.multikit.common.p300ui.extension.FragmentExtensions;
import com.adguard.mobile.multikit.common.p300ui.view.AnimationView;
import com.adguard.mobile.multikit.common.p300ui.view.collapsing.CollapsingView;
import com.adguard.mobile.multikit.common.p300ui.view.construct.ConstructITIDI;
import com.adguard.mobile.multikit.common.p300ui.view.construct.ConstructITS;
import java.io.IOException;
import java.util.Arrays;
import java.util.List;
import p003A2.TransitiveWarningBundle;
import p003A2.TransitiveWarningHandler;
import p020C.Extension;
import p025C4.DefaultDialogPackager;
import p025C4.DefaultDialogPackager2;
import p026C5.OptionalHolder;
import p035D4.Buttons2;
import p035D4.Buttons3;
import p035D4.DialogProgressAnimation;
import p056F5.Localization;
import p139N8.StringsJVM;
import p152P1.BackButtonTelemetryTrackingFragment;
import p225W4.ShadowExtensions2;
import p225W4.VisibilityExtensions;
import p235X4.ViewColorStrategyExtensions;
import p255Z4.NavigationFragment;
import p315e.C7986b;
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
import p337g.StringExtenstions;
import p343g5.Clipboard;
import p343g5.Navigation2;
import p343g5.RealTimeLiveData;
import p354h5.Animation;
import p488t7.InterfaceC10177a;
import p506v3.DI;
import p506v3.ViewModelFactory;
import p528x3.StringExtensions3;
import p539y4.Dialog;
import p539y4.DialogInterface;
import p554I2.ExtensionDetailsViewModel;
import p554I2.ExtensionEditorViewModel;
import p568kotlin.Function;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.FunctionAdapter;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: compiled from: ExtensionDetailsFragment.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\u0086\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 @2\u00020\u0001:\u0001AB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\t\u001a\u00020\b*\u00020\u00042\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u0002¢\u0006\u0004\b\t\u0010\nJ-\u0010\u0011\u001a\u0004\u0018\u00010\u00042\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J!\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\u00042\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0016\u0010\u0003J\u000f\u0010\u0017\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0017\u0010\u0003J\u001f\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ1\u0010%\u001a\u00020\b*\u00020\u001f2\b\b\u0001\u0010!\u001a\u00020 2\b\b\u0001\u0010\"\u001a\u00020 2\b\u0010$\u001a\u0004\u0018\u00010#H\u0002¢\u0006\u0004\b%\u0010&J)\u0010*\u001a\u00020\b*\u00020\u00042\u0006\u0010'\u001a\u00020#2\f\u0010)\u001a\b\u0012\u0004\u0012\u00020\b0(H\u0002¢\u0006\u0004\b*\u0010+J)\u0010,\u001a\u00020\b*\u00020\u00042\u0006\u0010'\u001a\u00020#2\f\u0010)\u001a\b\u0012\u0004\u0012\u00020\b0(H\u0002¢\u0006\u0004\b,\u0010+J/\u0010/\u001a\u00020\b*\u00020-2\u0006\u0010\u0019\u001a\u00020\u00182\b\b\u0001\u0010!\u001a\u00020 2\b\u0010.\u001a\u0004\u0018\u00010\u001cH\u0002¢\u0006\u0004\b/\u00100R\u001b\u00106\u001a\u0002018BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b2\u00103\u001a\u0004\b4\u00105R\u001b\u0010;\u001a\u0002078BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b8\u00103\u001a\u0004\b9\u0010:R\u0018\u0010?\u001a\u0004\u0018\u00010<8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b=\u0010>¨\u0006B"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/preferences/ExtensionDetailsFragment;", "LP1/j;", "<init>", "()V", "Landroid/view/View;", "LC5/b;", "LI2/u$a;", "configurationHolder", "Le7/E;", "P", "(Landroid/view/View;LC5/b;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onResume", "onDestroyView", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "LC/a;", "extension", "", "L", "(Landroid/content/Context;LC/a;)Ljava/lang/CharSequence;", "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITIDI;", "", "titleId", "copiedId", "", "url", "N", "(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITIDI;IILjava/lang/String;)V", "extensionName", "Lkotlin/Function0;", "payload", "R", "(Landroid/view/View;Ljava/lang/String;Lt7/a;)V", "T", "Landroid/text/SpannableStringBuilder;", "value", "J", "(Landroid/text/SpannableStringBuilder;Landroid/content/Context;ILjava/lang/CharSequence;)V", "LI2/u;", "m", "Le7/g;", "M", "()LI2/u;", "vm", "LF5/f;", "n", "K", "()LF5/f;", "localization", "LA2/b;", "o", "LA2/b;", "transitiveWarningHandler", "p", "a", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class ExtensionDetailsFragment extends BackButtonTelemetryTrackingFragment {

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public final Lazy5 vm;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public final Lazy5 localization;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public TransitiveWarningHandler transitiveWarningHandler;

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.ExtensionDetailsFragment$b */
    /* JADX INFO: compiled from: ExtensionDetailsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"", "kotlin.jvm.PlatformType", "newName", "Le7/E;", "a", "(Ljava/lang/String;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5236b extends Lambda implements Function1<String, Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ SavedStateHandle f18483i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5236b(SavedStateHandle savedStateHandle) {
            super(1);
            this.f18483i = savedStateHandle;
        }

        /* JADX INFO: renamed from: a */
        public final void m19212a(String str) {
            if (str != null) {
                Bundle arguments = ExtensionDetailsFragment.this.getArguments();
                if (arguments != null) {
                    arguments.putString("extension_key", str);
                }
                this.f18483i.remove("extension_result_name");
            }
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(String str) {
            m19212a(str);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.ExtensionDetailsFragment$c */
    /* JADX INFO: compiled from: ExtensionDetailsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"LC5/b;", "LI2/u$a;", "it", "Le7/E;", "a", "(LC5/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5237c extends Lambda implements Function1<OptionalHolder<ExtensionDetailsViewModel.Configuration>, Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ View f18485i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5237c(View view) {
            super(1);
            this.f18485i = view;
        }

        /* JADX INFO: renamed from: a */
        public final void m19213a(OptionalHolder<ExtensionDetailsViewModel.Configuration> it) {
            Intrinsics3.m34267g(it, "it");
            ExtensionDetailsFragment.this.m19202P(this.f18485i, it);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(OptionalHolder<ExtensionDetailsViewModel.Configuration> optionalHolder) {
            m19213a(optionalHolder);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.ExtensionDetailsFragment$d */
    /* JADX INFO: compiled from: ExtensionDetailsFragment.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class C5238d implements Observer, FunctionAdapter {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Function1 f18486a;

        public C5238d(Function1 function) {
            Intrinsics3.m34267g(function, "function");
            this.f18486a = function;
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof Observer) && (obj instanceof FunctionAdapter)) {
                return Intrinsics3.m34262b(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // p568kotlin.jvm.internal.FunctionAdapter
        public final Function<?> getFunctionDelegate() {
            return this.f18486a;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        @Override // androidx.p562lifecycle.Observer
        public final /* synthetic */ void onChanged(Object obj) {
            this.f18486a.invoke(obj);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.ExtensionDetailsFragment$e */
    /* JADX INFO: compiled from: ExtensionDetailsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5239e extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ ConstructITIDI f18487e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ String f18488i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ int f18489j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5239e(ConstructITIDI constructITIDI, String str, int i10) {
            super(0);
            this.f18487e = constructITIDI;
            this.f18488i = str;
            this.f18489j = i10;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            Clipboard clipboard = Clipboard.f32337a;
            Context context = this.f18487e.getContext();
            Intrinsics3.m34266f(context, "getContext(...)");
            clipboard.m29000a(context, this.f18487e, this.f18488i, this.f18489j);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.ExtensionDetailsFragment$f */
    /* JADX INFO: compiled from: ExtensionDetailsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5240f extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ ConstructITIDI f18490e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ String f18491i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5240f(ConstructITIDI constructITIDI, String str) {
            super(0);
            this.f18490e = constructITIDI;
            this.f18491i = str;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            Navigation2 navigation2 = Navigation2.f32346a;
            Context context = this.f18490e.getContext();
            Intrinsics3.m34266f(context, "getContext(...)");
            navigation2.m29051r(context, this.f18491i);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.ExtensionDetailsFragment$g */
    /* JADX INFO: compiled from: ExtensionDetailsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "checked", "Le7/E;", "a", "(Z)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5241g extends Lambda implements Function1<Boolean, Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ ExtensionDetailsViewModel.Configuration f18493i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5241g(ExtensionDetailsViewModel.Configuration configuration) {
            super(1);
            this.f18493i = configuration;
        }

        /* JADX INFO: renamed from: a */
        public final void m19214a(boolean z9) {
            ExtensionDetailsFragment.this.m19208M().m6117k(this.f18493i.getExtension(), z9);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
            m19214a(bool.booleanValue());
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.ExtensionDetailsFragment$h */
    /* JADX INFO: compiled from: ExtensionDetailsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5242h extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ ExtensionDetailsViewModel.Configuration f18495i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5242h(ExtensionDetailsViewModel.Configuration configuration) {
            super(0);
            this.f18495i = configuration;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            ExtensionDetailsFragment.this.m19208M().m6115i(this.f18495i.getExtension());
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.ExtensionDetailsFragment$i */
    /* JADX INFO: compiled from: ExtensionDetailsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5243i extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ ExtensionDetailsViewModel.Configuration f18497i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5243i(ExtensionDetailsViewModel.Configuration configuration) {
            super(0);
            this.f18497i = configuration;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            ExtensionDetailsFragment.this.m19208M().m6116j(this.f18497i.getExtension());
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.ExtensionDetailsFragment$j */
    /* JADX INFO: compiled from: ExtensionDetailsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5244j extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ AnimationView f18498e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5244j(AnimationView animationView) {
            super(0);
            this.f18498e = animationView;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            AnimationView animationView = this.f18498e;
            if (animationView != null) {
                animationView.m24171e();
            }
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.ExtensionDetailsFragment$k */
    /* JADX INFO: compiled from: ExtensionDetailsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5245k extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ View f18499e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ ExtensionDetailsViewModel.Configuration f18500i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ ExtensionDetailsFragment f18501j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ OptionalHolder<ExtensionDetailsViewModel.Configuration> f18502k;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.ExtensionDetailsFragment$k$a */
        /* JADX INFO: compiled from: ExtensionDetailsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10177a<Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ OptionalHolder<ExtensionDetailsViewModel.Configuration> f18503e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ ExtensionDetailsFragment f18504i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ ExtensionDetailsViewModel.Configuration f18505j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ View f18506k;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(OptionalHolder<ExtensionDetailsViewModel.Configuration> optionalHolder, ExtensionDetailsFragment extensionDetailsFragment, ExtensionDetailsViewModel.Configuration configuration, View view) {
                super(0);
                this.f18503e = optionalHolder;
                this.f18504i = extensionDetailsFragment;
                this.f18505j = configuration;
                this.f18506k = view;
            }

            @Override // p488t7.InterfaceC10177a
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f31232a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                ExtensionDetailsViewModel.Configuration configurationM1363a = this.f18503e.m1363a();
                if (configurationM1363a != null) {
                    ExtensionDetailsFragment extensionDetailsFragment = this.f18504i;
                    ExtensionDetailsViewModel.Configuration configuration = this.f18505j;
                    View view = this.f18506k;
                    if (configurationM1363a.getFullFunctionalityAvailable()) {
                        extensionDetailsFragment.m19208M().m6118l(configuration.getExtension());
                    } else {
                        Navigation2.m29032x(Navigation2.f32346a, view.getContext(), PromoActivity.class, null, null, null, 0, 60, null);
                    }
                }
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.ExtensionDetailsFragment$k$b */
        /* JADX INFO: compiled from: ExtensionDetailsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements InterfaceC10177a<Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ ExtensionDetailsFragment f18507e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(ExtensionDetailsFragment extensionDetailsFragment) {
                super(0);
                this.f18507e = extensionDetailsFragment;
            }

            @Override // p488t7.InterfaceC10177a
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f31232a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                NavigationFragment.m14040p(this.f18507e, C7990f.f27620F4, null, 2, null);
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.ExtensionDetailsFragment$k$c */
        /* JADX INFO: compiled from: ExtensionDetailsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
        public static final class c extends Lambda implements InterfaceC10177a<Boolean> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ OptionalHolder<ExtensionDetailsViewModel.Configuration> f18508e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(OptionalHolder<ExtensionDetailsViewModel.Configuration> optionalHolder) {
                super(0);
                this.f18508e = optionalHolder;
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // p488t7.InterfaceC10177a
            public final Boolean invoke() {
                ExtensionDetailsViewModel.Configuration configurationM1363a;
                ExtensionDetailsViewModel.Configuration configurationM1363a2 = this.f18508e.m1363a();
                return Boolean.valueOf(((configurationM1363a2 == null || configurationM1363a2.getExtensionsEnabled()) && ((configurationM1363a = this.f18508e.m1363a()) == null || configurationM1363a.getFullFunctionalityAvailable())) ? false : true);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5245k(View view, ExtensionDetailsViewModel.Configuration configuration, ExtensionDetailsFragment extensionDetailsFragment, OptionalHolder<ExtensionDetailsViewModel.Configuration> optionalHolder) {
            super(0);
            this.f18499e = view;
            this.f18500i = configuration;
            this.f18501j = extensionDetailsFragment;
            this.f18502k = optionalHolder;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            Context context = this.f18499e.getContext();
            Intrinsics3.m34266f(context, "getContext(...)");
            int i10 = C7996l.f29941h6;
            Spanned spannedFromHtml = i10 == 0 ? null : HtmlCompat.fromHtml(context.getString(i10, Arrays.copyOf(new Object[]{this.f18500i.getExtension().getMeta().m1011g(this.f18501j.m19200K())}, 1)), 63);
            if (spannedFromHtml == null) {
                return;
            }
            this.f18501j.transitiveWarningHandler = new TransitiveWarningHandler(this.f18499e, CollectionsJVM.m28616e(new TransitiveWarningBundle((CharSequence) spannedFromHtml, this.f18499e.getContext().getText(C7996l.f29898g6), (InterfaceC10177a) new a(this.f18502k, this.f18501j, this.f18500i, this.f18499e), (InterfaceC10177a) new b(this.f18501j), (InterfaceC10177a) new c(this.f18502k), (InterfaceC10177a) null, (InterfaceC10177a) null, 0, false, 0, 992, (DefaultConstructorMarker) null)));
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.ExtensionDetailsFragment$l */
    /* JADX INFO: compiled from: ExtensionDetailsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LC4/b;", "Le7/E;", "a", "(LC4/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5246l extends Lambda implements Function1<DefaultDialogPackager, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f18509e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ InterfaceC10177a<Unit> f18510i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ ExtensionDetailsFragment f18511j;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.ExtensionDetailsFragment$l$a */
        /* JADX INFO: compiled from: ExtensionDetailsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"Landroid/content/Context;", "", "a", "(Landroid/content/Context;)Ljava/lang/CharSequence;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<Context, CharSequence> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ String f18512e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(String str) {
                super(1);
                this.f18512e = str;
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final CharSequence invoke(Context context) {
                Intrinsics3.m34267g(context, "$this$null");
                int i10 = C7996l.f29684b6;
                Spanned spannedFromHtml = i10 == 0 ? null : HtmlCompat.fromHtml(context.getString(i10, Arrays.copyOf(new Object[]{this.f18512e}, 1)), 63);
                return spannedFromHtml == null ? "" : spannedFromHtml;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.ExtensionDetailsFragment$l$b */
        /* JADX INFO: compiled from: ExtensionDetailsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LD4/g;", "Le7/E;", "a", "(LD4/g;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<Buttons3, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ InterfaceC10177a<Unit> f18513e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ ExtensionDetailsFragment f18514i;

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.ExtensionDetailsFragment$l$b$a */
            /* JADX INFO: compiled from: ExtensionDetailsFragment.kt */
            @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LD4/e;", "Le7/E;", "b", "(LD4/e;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class a extends Lambda implements Function1<Buttons2, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ InterfaceC10177a<Unit> f18515e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ ExtensionDetailsFragment f18516i;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public a(InterfaceC10177a<Unit> interfaceC10177a, ExtensionDetailsFragment extensionDetailsFragment) {
                    super(1);
                    this.f18515e = interfaceC10177a;
                    this.f18516i = extensionDetailsFragment;
                }

                /* JADX INFO: renamed from: c */
                public static final void m19219c(InterfaceC10177a payload, ExtensionDetailsFragment this$0, Dialog dialog, DialogProgressAnimation dialogProgressAnimation) {
                    Intrinsics3.m34267g(payload, "$payload");
                    Intrinsics3.m34267g(this$0, "this$0");
                    Intrinsics3.m34267g(dialog, "dialog");
                    Intrinsics3.m34267g(dialogProgressAnimation, "<anonymous parameter 1>");
                    payload.invoke();
                    dialog.dismiss();
                    FragmentExtensions.m23999h(this$0);
                }

                /* JADX INFO: renamed from: b */
                public final void m19220b(Buttons2 positive) {
                    Intrinsics3.m34267g(positive, "$this$positive");
                    positive.getText().m29804h(C7996l.f29641a6);
                    final InterfaceC10177a<Unit> interfaceC10177a = this.f18515e;
                    final ExtensionDetailsFragment extensionDetailsFragment = this.f18516i;
                    positive.m1757e(new DialogInterface.b() { // from class: W1.q0
                        @Override // p539y4.DialogInterface.b
                        /* JADX INFO: renamed from: a */
                        public final void mo699a(DialogInterface dialogInterface, DialogProgressAnimation dialogProgressAnimation) {
                            ExtensionDetailsFragment.C5246l.b.a.m19219c(interfaceC10177a, extensionDetailsFragment, (Dialog) dialogInterface, dialogProgressAnimation);
                        }
                    });
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Buttons2 buttons2) {
                    m19220b(buttons2);
                    return Unit.f31232a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(InterfaceC10177a<Unit> interfaceC10177a, ExtensionDetailsFragment extensionDetailsFragment) {
                super(1);
                this.f18513e = interfaceC10177a;
                this.f18514i = extensionDetailsFragment;
            }

            /* JADX INFO: renamed from: a */
            public final void m19217a(Buttons3 buttons) {
                Intrinsics3.m34267g(buttons, "$this$buttons");
                buttons.m1771q(new a(this.f18513e, this.f18514i));
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Buttons3 buttons3) {
                m19217a(buttons3);
                return Unit.f31232a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5246l(String str, InterfaceC10177a<Unit> interfaceC10177a, ExtensionDetailsFragment extensionDetailsFragment) {
            super(1);
            this.f18509e = str;
            this.f18510i = interfaceC10177a;
            this.f18511j = extensionDetailsFragment;
        }

        /* JADX INFO: renamed from: a */
        public final void m19215a(DefaultDialogPackager defaultDialog) {
            Intrinsics3.m34267g(defaultDialog, "$this$defaultDialog");
            defaultDialog.getTitle().m29804h(C7996l.f29726c6);
            defaultDialog.m1281o().m1317i(new a(this.f18509e));
            defaultDialog.m1296A(new b(this.f18510i, this.f18511j));
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(DefaultDialogPackager defaultDialogPackager) {
            m19215a(defaultDialogPackager);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.ExtensionDetailsFragment$m */
    /* JADX INFO: compiled from: ExtensionDetailsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LC4/b;", "Le7/E;", "a", "(LC4/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5247m extends Lambda implements Function1<DefaultDialogPackager, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f18517e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ InterfaceC10177a<Unit> f18518i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ ExtensionDetailsFragment f18519j;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.ExtensionDetailsFragment$m$a */
        /* JADX INFO: compiled from: ExtensionDetailsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"Landroid/content/Context;", "", "a", "(Landroid/content/Context;)Ljava/lang/CharSequence;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<Context, CharSequence> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ String f18520e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(String str) {
                super(1);
                this.f18520e = str;
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final CharSequence invoke(Context context) {
                Intrinsics3.m34267g(context, "$this$null");
                int i10 = C7996l.f29514X5;
                Spanned spannedFromHtml = i10 == 0 ? null : HtmlCompat.fromHtml(context.getString(i10, Arrays.copyOf(new Object[]{this.f18520e}, 1)), 63);
                return spannedFromHtml == null ? "" : spannedFromHtml;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.ExtensionDetailsFragment$m$b */
        /* JADX INFO: compiled from: ExtensionDetailsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LD4/g;", "Le7/E;", "a", "(LD4/g;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<Buttons3, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ InterfaceC10177a<Unit> f18521e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ ExtensionDetailsFragment f18522i;

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.ExtensionDetailsFragment$m$b$a */
            /* JADX INFO: compiled from: ExtensionDetailsFragment.kt */
            @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LD4/e;", "Le7/E;", "b", "(LD4/e;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class a extends Lambda implements Function1<Buttons2, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ InterfaceC10177a<Unit> f18523e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ ExtensionDetailsFragment f18524i;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public a(InterfaceC10177a<Unit> interfaceC10177a, ExtensionDetailsFragment extensionDetailsFragment) {
                    super(1);
                    this.f18523e = interfaceC10177a;
                    this.f18524i = extensionDetailsFragment;
                }

                /* JADX INFO: Access modifiers changed from: private */
                /* JADX INFO: renamed from: c */
                public static final void m19225c(InterfaceC10177a payload, ExtensionDetailsFragment this$0, Dialog dialog, DialogProgressAnimation dialogProgressAnimation) {
                    Intrinsics3.m34267g(payload, "$payload");
                    Intrinsics3.m34267g(this$0, "this$0");
                    Intrinsics3.m34267g(dialog, "dialog");
                    Intrinsics3.m34267g(dialogProgressAnimation, "<anonymous parameter 1>");
                    payload.invoke();
                    dialog.dismiss();
                    FragmentExtensions.m23999h(this$0);
                }

                /* JADX INFO: renamed from: b */
                public final void m19226b(Buttons2 negative) {
                    Intrinsics3.m34267g(negative, "$this$negative");
                    negative.getText().m29804h(C7996l.f29472W5);
                    final InterfaceC10177a<Unit> interfaceC10177a = this.f18523e;
                    final ExtensionDetailsFragment extensionDetailsFragment = this.f18524i;
                    negative.m1757e(new DialogInterface.b() { // from class: W1.r0
                        @Override // p539y4.DialogInterface.b
                        /* JADX INFO: renamed from: a */
                        public final void mo699a(DialogInterface dialogInterface, DialogProgressAnimation dialogProgressAnimation) {
                            ExtensionDetailsFragment.C5247m.b.a.m19225c(interfaceC10177a, extensionDetailsFragment, (Dialog) dialogInterface, dialogProgressAnimation);
                        }
                    });
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Buttons2 buttons2) {
                    m19226b(buttons2);
                    return Unit.f31232a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(InterfaceC10177a<Unit> interfaceC10177a, ExtensionDetailsFragment extensionDetailsFragment) {
                super(1);
                this.f18521e = interfaceC10177a;
                this.f18522i = extensionDetailsFragment;
            }

            /* JADX INFO: renamed from: a */
            public final void m19223a(Buttons3 buttons) {
                Intrinsics3.m34267g(buttons, "$this$buttons");
                buttons.m1769m(new a(this.f18521e, this.f18522i));
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Buttons3 buttons3) {
                m19223a(buttons3);
                return Unit.f31232a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5247m(String str, InterfaceC10177a<Unit> interfaceC10177a, ExtensionDetailsFragment extensionDetailsFragment) {
            super(1);
            this.f18517e = str;
            this.f18518i = interfaceC10177a;
            this.f18519j = extensionDetailsFragment;
        }

        /* JADX INFO: renamed from: a */
        public final void m19221a(DefaultDialogPackager defaultDialog) {
            Intrinsics3.m34267g(defaultDialog, "$this$defaultDialog");
            defaultDialog.getTitle().m29804h(C7996l.f29556Y5);
            defaultDialog.m1281o().m1317i(new a(this.f18517e));
            defaultDialog.m1296A(new b(this.f18518i, this.f18519j));
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(DefaultDialogPackager defaultDialogPackager) {
            m19221a(defaultDialogPackager);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.ExtensionDetailsFragment$n */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m34208d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5248n extends Lambda implements InterfaceC10177a<Localization> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f18525e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5248n(String str) {
            super(0);
            this.f18525e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [F5.f, java.lang.Object] */
        @Override // p488t7.InterfaceC10177a
        public final Localization invoke() {
            return DI.f41138a.m39276f(Reflection.m34216b(Localization.class), this.f18525e);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.ExtensionDetailsFragment$o */
    /* JADX INFO: compiled from: FragmentExtensions.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "T", "Landroidx/lifecycle/ViewModelProvider$Factory;", "invoke", "()Landroidx/lifecycle/ViewModelProvider$Factory;", "v3/r", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5249o extends Lambda implements InterfaceC10177a<ViewModelProvider.Factory> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f18526e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5249o(String str) {
            super(0);
            this.f18526e = str;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final ViewModelProvider.Factory invoke() {
            return new ViewModelFactory(this.f18526e, false);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.ExtensionDetailsFragment$p */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/fragment/app/Fragment;", "invoke", "()Landroidx/fragment/app/Fragment;", "v3/n", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5250p extends Lambda implements InterfaceC10177a<Fragment> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Fragment f18527e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5250p(Fragment fragment) {
            super(0);
            this.f18527e = fragment;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final Fragment invoke() {
            return this.f18527e;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.ExtensionDetailsFragment$q */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/ViewModelStoreOwner;", "invoke", "()Landroidx/lifecycle/ViewModelStoreOwner;", "v3/o", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5251q extends Lambda implements InterfaceC10177a<ViewModelStoreOwner> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC10177a f18528e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5251q(InterfaceC10177a interfaceC10177a) {
            super(0);
            this.f18528e = interfaceC10177a;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final ViewModelStoreOwner invoke() {
            return (ViewModelStoreOwner) this.f18528e.invoke();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.ExtensionDetailsFragment$r */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/ViewModelStore;", "invoke", "()Landroidx/lifecycle/ViewModelStore;", "v3/p", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5252r extends Lambda implements InterfaceC10177a<ViewModelStore> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Lazy5 f18529e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5252r(Lazy5 lazy5) {
            super(0);
            this.f18529e = lazy5;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final ViewModelStore invoke() {
            return FragmentViewModelLazy.m40906viewModels$lambda1(this.f18529e).getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.ExtensionDetailsFragment$s */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/viewmodel/CreationExtras;", "invoke", "()Landroidx/lifecycle/viewmodel/CreationExtras;", "v3/q", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5253s extends Lambda implements InterfaceC10177a<CreationExtras> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC10177a f18530e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Lazy5 f18531i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5253s(InterfaceC10177a interfaceC10177a, Lazy5 lazy5) {
            super(0);
            this.f18530e = interfaceC10177a;
            this.f18531i = lazy5;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final CreationExtras invoke() {
            CreationExtras creationExtras;
            InterfaceC10177a interfaceC10177a = this.f18530e;
            if (interfaceC10177a != null && (creationExtras = (CreationExtras) interfaceC10177a.invoke()) != null) {
                return creationExtras;
            }
            ViewModelStoreOwner viewModelStoreOwnerM40906viewModels$lambda1 = FragmentViewModelLazy.m40906viewModels$lambda1(this.f18531i);
            HasDefaultViewModelProviderFactory hasDefaultViewModelProviderFactory = viewModelStoreOwnerM40906viewModels$lambda1 instanceof HasDefaultViewModelProviderFactory ? (HasDefaultViewModelProviderFactory) viewModelStoreOwnerM40906viewModels$lambda1 : null;
            return hasDefaultViewModelProviderFactory != null ? hasDefaultViewModelProviderFactory.getDefaultViewModelCreationExtras() : CreationExtras.Empty.INSTANCE;
        }
    }

    public ExtensionDetailsFragment() {
        C5249o c5249o = new C5249o(null);
        Lazy5 lazy5M27661a = LazyJVM.m27661a(Lazy7.NONE, new C5251q(new C5250p(this)));
        this.vm = FragmentViewModelLazy.createViewModelLazy(this, Reflection.m34216b(ExtensionDetailsViewModel.class), new C5252r(lazy5M27661a), new C5253s(null, lazy5M27661a), c5249o);
        DI di = DI.f41138a;
        this.localization = LazyJVM.m27662b(new C5248n(null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: K */
    public final Localization m19200K() {
        return (Localization) this.localization.getValue();
    }

    /* JADX INFO: renamed from: O */
    public static final void m19201O(ConstructITIDI this_setUpUrlViewOrHide, String url, int i10, View view) {
        Intrinsics3.m34267g(this_setUpUrlViewOrHide, "$this_setUpUrlViewOrHide");
        Intrinsics3.m34267g(url, "$url");
        Clipboard clipboard = Clipboard.f32337a;
        Context context = this_setUpUrlViewOrHide.getContext();
        Intrinsics3.m34266f(context, "getContext(...)");
        clipboard.m29000a(context, this_setUpUrlViewOrHide, url, i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: P */
    public final void m19202P(View view, OptionalHolder<ExtensionDetailsViewModel.Configuration> optionalHolder) {
        final ExtensionDetailsViewModel.Configuration configurationM1363a = optionalHolder.m1363a();
        if (configurationM1363a == null) {
            FragmentExtensions.m23993b(this, false, null, 3, null);
            return;
        }
        C5245k c5245k = new C5245k(view, configurationM1363a, this, optionalHolder);
        if (this.transitiveWarningHandler == null) {
            c5245k.invoke();
        }
        TransitiveWarningHandler transitiveWarningHandler = this.transitiveWarningHandler;
        if (transitiveWarningHandler != null) {
            transitiveWarningHandler.m105c();
        }
        String strM1011g = configurationM1363a.getExtension().getMeta().m1011g(m19200K());
        ((TextView) view.findViewById(C7990f.f28133z9)).setText(strM1011g);
        TextView textView = (TextView) view.findViewById(C7990f.f27972l2);
        if (textView != null) {
            textView.setText(strM1011g);
        }
        ConstructITS constructITS = (ConstructITS) view.findViewById(C7990f.f27567A6);
        constructITS.setMiddleTitle(strM1011g);
        constructITS.setCheckedQuietly(configurationM1363a.getExtension().getEnabled());
        constructITS.setOnSwitchCheckedChangeListener(new C5241g(configurationM1363a));
        constructITS.setSwitchTalkback(strM1011g);
        Intrinsics3.m34264d(constructITS);
        ViewColorStrategyExtensions.m13527h(constructITS, configurationM1363a.getColorStrategy());
        View viewFindViewById = view.findViewById(C7990f.f27709N5);
        Intrinsics3.m34266f(viewFindViewById, "findViewById(...)");
        m19209N((ConstructITIDI) viewFindViewById, C7996l.f29769d6, C7996l.f29812e6, configurationM1363a.getExtension().getMeta().getHomepageUrl());
        View viewFindViewById2 = view.findViewById(C7990f.f27951j3);
        Intrinsics3.m34266f(viewFindViewById2, "findViewById(...)");
        ConstructITIDI constructITIDI = (ConstructITIDI) viewFindViewById2;
        int i10 = C7996l.f30241o6;
        int i11 = C7996l.f30284p6;
        String downloadUrl = configurationM1363a.getExtension().getMeta().getDownloadUrl();
        m19209N(constructITIDI, i10, i11, URLUtil.isNetworkUrl(downloadUrl) ? downloadUrl : null);
        View viewFindViewById3 = view.findViewById(C7990f.f27713N9);
        Intrinsics3.m34266f(viewFindViewById3, "findViewById(...)");
        m19209N((ConstructITIDI) viewFindViewById3, C7996l.f30112l6, C7996l.f30155m6, configurationM1363a.getExtension().getMeta().getUpdateUrl());
        TextView textView2 = (TextView) view.findViewById(C7990f.f27586C3);
        Context context = view.getContext();
        Intrinsics3.m34266f(context, "getContext(...)");
        textView2.setText(m19207L(context, configurationM1363a.getExtension()));
        final String name = configurationM1363a.getExtension().getMeta().getName();
        if (name != null) {
            String strM1011g2 = configurationM1363a.getExtension().getMeta().m1011g(m19200K());
            if (strM1011g2 == null) {
                strM1011g2 = name;
            }
            view.findViewById(C7990f.f27962k3).setOnClickListener(new View.OnClickListener() { // from class: W1.m0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    ExtensionDetailsFragment.m19203Q(this.f11537e, name, configurationM1363a, view2);
                }
            });
            View viewFindViewById4 = view.findViewById(C7990f.f27821X7);
            Intrinsics3.m34266f(viewFindViewById4, "findViewById(...)");
            m19210R(viewFindViewById4, strM1011g2, new C5242h(configurationM1363a));
            View viewFindViewById5 = view.findViewById(C7990f.f27706N2);
            Intrinsics3.m34266f(viewFindViewById5, "findViewById(...)");
            m19211T(viewFindViewById5, strM1011g2, new C5243i(configurationM1363a));
        }
        AnimationView animationView = (AnimationView) view.findViewById(C7990f.f28076u7);
        Animation.f32811a.m29574o(new View[]{animationView}, true, new View[]{view.findViewById(C7990f.f28071u2), view.findViewById(C7990f.f27983m2)}, true, new C5244j(animationView));
    }

    /* JADX INFO: renamed from: Q */
    public static final void m19203Q(ExtensionDetailsFragment this$0, String extensionBaseName, ExtensionDetailsViewModel.Configuration configuration, View view) {
        Intrinsics3.m34267g(this$0, "this$0");
        Intrinsics3.m34267g(extensionBaseName, "$extensionBaseName");
        Intrinsics3.m34267g(configuration, "$configuration");
        int i10 = C7990f.f28024q;
        Bundle bundle = new Bundle();
        bundle.putString("extension_key", extensionBaseName);
        bundle.putSerializable("extension_type", Intrinsics3.m34262b(configuration.getExtension().getMeta().getIsStyle(), Boolean.TRUE) ? ExtensionEditorViewModel.e.Userstyle : ExtensionEditorViewModel.e.Userscript);
        Unit unit = Unit.f31232a;
        this$0.m14045o(i10, bundle);
    }

    /* JADX INFO: renamed from: S */
    public static final void m19204S(FragmentActivity activity, String extensionName, InterfaceC10177a payload, ExtensionDetailsFragment this$0, View view) {
        Intrinsics3.m34267g(activity, "$activity");
        Intrinsics3.m34267g(extensionName, "$extensionName");
        Intrinsics3.m34267g(payload, "$payload");
        Intrinsics3.m34267g(this$0, "this$0");
        DefaultDialogPackager2.m1302b(activity, "Reinstall extension", null, view, new C5246l(extensionName, payload, this$0), 4, null);
    }

    /* JADX INFO: renamed from: U */
    public static final void m19205U(FragmentActivity activity, String extensionName, InterfaceC10177a payload, ExtensionDetailsFragment this$0, View view) {
        Intrinsics3.m34267g(activity, "$activity");
        Intrinsics3.m34267g(extensionName, "$extensionName");
        Intrinsics3.m34267g(payload, "$payload");
        Intrinsics3.m34267g(this$0, "this$0");
        DefaultDialogPackager2.m1302b(activity, "Remove extension", null, view, new C5247m(extensionName, payload, this$0), 4, null);
    }

    /* JADX INFO: renamed from: J */
    public final void m19206J(SpannableStringBuilder spannableStringBuilder, Context context, @StringRes int i10, CharSequence charSequence) throws IOException {
        if (charSequence == null || StringsJVM.m8997y(charSequence)) {
            return;
        }
        if (!StringsJVM.m8997y(spannableStringBuilder)) {
            Appendable appendableAppend = spannableStringBuilder.append('\n');
            Intrinsics3.m34266f(appendableAppend, "append(...)");
            Intrinsics3.m34266f(appendableAppend.append('\n'), "append(...)");
        }
        String string = context.getString(i10);
        Intrinsics3.m34266f(string, "getString(...)");
        SpannableStringBuilder spannableStringBuilderAppend = spannableStringBuilder.append((CharSequence) StringExtenstions.m28753b(string, context, C7986b.f27297r));
        Intrinsics3.m34266f(spannableStringBuilderAppend, "append(...)");
        Appendable appendableAppend2 = spannableStringBuilderAppend.append('\n');
        Intrinsics3.m34266f(appendableAppend2, "append(...)");
        appendableAppend2.append(charSequence);
    }

    /* JADX INFO: renamed from: L */
    public final CharSequence m19207L(Context context, Extension extension) throws IOException {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        m19206J(spannableStringBuilder, context, C7996l.f29984i6, getString(Intrinsics3.m34262b(extension.getMeta().getIsStyle(), Boolean.TRUE) ? C7996l.f30069k6 : C7996l.f30026j6));
        m19206J(spannableStringBuilder, context, C7996l.f29430V5, extension.getMeta().m1010f(m19200K()));
        m19206J(spannableStringBuilder, context, C7996l.f30327q6, extension.getMeta().getVersion());
        m19206J(spannableStringBuilder, context, C7996l.f30198n6, DateUtils.formatDateTime(context, extension.getLastTimeDownloaded(), 4));
        int i10 = C7996l.f29388U5;
        List<String> listM1009e = extension.getMeta().m1009e();
        m19206J(spannableStringBuilder, context, i10, listM1009e != null ? _Collections.m28223u0(listM1009e, ", ", null, null, 0, null, null, 62, null) : null);
        int i11 = C7996l.f29855f6;
        List<String> listM1013i = extension.getMeta().m1013i();
        m19206J(spannableStringBuilder, context, i11, listM1013i != null ? _Collections.m28223u0(listM1013i, ", ", null, null, 0, null, null, 62, null) : null);
        return spannableStringBuilder;
    }

    /* JADX INFO: renamed from: M */
    public final ExtensionDetailsViewModel m19208M() {
        return (ExtensionDetailsViewModel) this.vm.getValue();
    }

    /* JADX INFO: renamed from: N */
    public final void m19209N(final ConstructITIDI constructITIDI, @StringRes int i10, @StringRes final int i11, String str) {
        final String str2;
        if (str == null || (str2 = (String) StringExtensions3.m39841e(str)) == null) {
            VisibilityExtensions.m13035b(constructITIDI, false, 1, null);
            return;
        }
        String string = constructITIDI.getContext().getString(i10);
        Intrinsics3.m34266f(string, "getString(...)");
        constructITIDI.setMiddleTitle(StringExtenstions.m28752a(string));
        constructITIDI.setMiddleSummary(str2);
        constructITIDI.setOnClickListener(new View.OnClickListener() { // from class: W1.n0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ExtensionDetailsFragment.m19201O(constructITIDI, str2, i11, view);
            }
        });
        constructITIDI.setMiddleIconClickListener(new C5239e(constructITIDI, str2, i11));
        constructITIDI.setEndIconClickListener(new C5240f(constructITIDI, str2));
    }

    /* JADX INFO: renamed from: R */
    public final void m19210R(View view, final String str, final InterfaceC10177a<Unit> interfaceC10177a) {
        final FragmentActivity activity = getActivity();
        if (activity == null) {
            return;
        }
        view.setOnClickListener(new View.OnClickListener() { // from class: W1.p0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                ExtensionDetailsFragment.m19204S(activity, str, interfaceC10177a, this, view2);
            }
        });
    }

    /* JADX INFO: renamed from: T */
    public final void m19211T(View view, final String str, final InterfaceC10177a<Unit> interfaceC10177a) {
        final FragmentActivity activity = getActivity();
        if (activity == null) {
            return;
        }
        view.setOnClickListener(new View.OnClickListener() { // from class: W1.o0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                ExtensionDetailsFragment.m19205U(activity, str, interfaceC10177a, this, view2);
            }
        });
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics3.m34267g(inflater, "inflater");
        return inflater.inflate(C7991g.f28181H0, container, false);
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
        Unit unit;
        String string;
        super.onResume();
        Bundle arguments = getArguments();
        if (arguments == null || (string = arguments.getString("extension_key")) == null) {
            unit = null;
        } else {
            m19208M().m6113g(string);
            unit = Unit.f31232a;
        }
        if (unit == null) {
            FragmentExtensions.m23993b(this, false, null, 3, null);
        }
    }

    @Override // p152P1.BackButtonTelemetryTrackingFragment, com.adguard.android.p298ui.fragment.BackButtonFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        NavBackStackEntry currentBackStackEntry;
        SavedStateHandle savedStateHandle;
        Intrinsics3.m34267g(view, "view");
        super.onViewCreated(view, savedInstanceState);
        NavController navControllerM23994c = FragmentExtensions.m23994c(this);
        if (navControllerM23994c != null && (currentBackStackEntry = navControllerM23994c.getCurrentBackStackEntry()) != null && (savedStateHandle = currentBackStackEntry.getSavedStateHandle()) != null) {
            savedStateHandle.getLiveData("extension_result_name").observe(getViewLifecycleOwner(), new C5238d(new C5236b(savedStateHandle)));
        }
        CollapsingView collapsingView = (CollapsingView) view.findViewById(C7990f.f27983m2);
        CollapsingView.FadeStrategy fadeStrategy = CollapsingView.FadeStrategy.FadeInFadeOut;
        collapsingView.m24223i(MapsJVM.m28275e(Tuples3.m27680a(fadeStrategy, CollectionsJVM.m28616e(Integer.valueOf(C7990f.f27972l2)))), MapsJVM.m28275e(Tuples3.m27680a(fadeStrategy, Collections4.m28627p(Integer.valueOf(C7990f.f28133z9), Integer.valueOf(C7990f.f27567A6)))));
        View viewFindViewById = view.findViewById(C7990f.f28071u2);
        Intrinsics3.m34266f(viewFindViewById, "findViewById(...)");
        ShadowExtensions2.m13025h(viewFindViewById, new View[0], null, 2, null);
        RealTimeLiveData<OptionalHolder<ExtensionDetailsViewModel.Configuration>> realTimeLiveDataM6111e = m19208M().m6111e();
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics3.m34266f(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        realTimeLiveDataM6111e.observe(viewLifecycleOwner, new C5238d(new C5237c(view)));
    }
}
