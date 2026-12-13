package com.adguard.android.p298ui.fragment.protection.dns;

import android.content.Context;
import android.os.Bundle;
import android.text.Spanned;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import androidx.constraintlayout.widget.ConstraintLayout;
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
import com.adguard.android.p298ui.fragment.protection.dns.AutomaticDnsFragment;
import com.adguard.mobile.multikit.common.p300ui.extension.FragmentExtensions;
import com.adguard.mobile.multikit.common.p300ui.view.AnimationView;
import com.adguard.mobile.multikit.common.p300ui.view.ConstructEditText;
import com.adguard.mobile.multikit.common.p300ui.view.construct.ConstructITI;
import com.adguard.mobile.multikit.common.p300ui.view.construct.ConstructLEIT;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import p003A2.TransitiveWarningBundle;
import p003A2.TransitiveWarningHandler;
import p025C4.DefaultDialogPackager;
import p025C4.DefaultDialogPackager2;
import p026C5.OptionalHolder;
import p035D4.Buttons2;
import p035D4.Buttons3;
import p035D4.DialogProgressAnimation;
import p035D4.ViewConfiguration;
import p035D4.ViewConfiguration3;
import p066G5.C0661e;
import p066G5.NetworkerCommonPart;
import p081I0.OutboundProxy;
import p113L2.AutomaticDnsViewModel;
import p152P1.BackButtonTelemetryTrackingFragment;
import p225W4.RequestFocusExtensions;
import p255Z4.NavigationFragment;
import p266a5.Snack;
import p315e.C7989e;
import p315e.C7990f;
import p315e.C7991g;
import p315e.C7996l;
import p323e7.Lazy5;
import p323e7.Lazy7;
import p323e7.LazyJVM;
import p323e7.NoWhenBranchMatchedException;
import p323e7.Unit;
import p334f7.Collections4;
import p334f7._Collections;
import p343g5.Navigation2;
import p343g5.RealTimeLiveData;
import p354h5.Animation;
import p411m7.EnumEntries;
import p411m7.EnumEntries2;
import p442p5.StartImage;
import p488t7.InterfaceC10177a;
import p506v3.ViewModelFactory;
import p528x3.CharSequenceExtensions3;
import p539y4.Dialog;
import p539y4.DialogInterface;
import p568kotlin.Function;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.FunctionAdapter;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Ref4;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: compiled from: AutomaticDnsFragment.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0001/B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0002¢\u0006\u0004\b\n\u0010\u000bJ-\u0010\u0012\u001a\u0004\u0018\u00010\u00042\u0006\u0010\r\u001a\u00020\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J!\u0010\u0014\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0016\u0010\u0003J\u000f\u0010\u0017\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0017\u0010\u0003J3\u0010\u001d\u001a\u00020\t2\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u00182\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00190\u00182\u0006\u0010\u001c\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u001d\u0010 \u001a\u00020\u001f2\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u0018H\u0002¢\u0006\u0004\b \u0010!J\u0013\u0010#\u001a\u00020\"*\u00020\u0007H\u0002¢\u0006\u0004\b#\u0010$R\u001b\u0010*\u001a\u00020%8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)R\u0018\u0010.\u001a\u0004\u0018\u00010+8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010-¨\u00060"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/protection/dns/AutomaticDnsFragment;", "LP1/j;", "<init>", "()V", "Landroid/view/View;", "view", "LC5/b;", "LL2/a$d;", "configurationHolder", "Le7/E;", "J", "(Landroid/view/View;LC5/b;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onResume", "onDestroyView", "", "", "upstreams", "defaultUpstreams", "sourceView", "K", "(Ljava/util/List;Ljava/util/List;Landroid/view/View;)V", "", "M", "(Ljava/util/List;)Z", "Lcom/adguard/android/ui/fragment/protection/dns/AutomaticDnsFragment$a;", "L", "(LL2/a$d;)Lcom/adguard/android/ui/fragment/protection/dns/AutomaticDnsFragment$a;", "LL2/a;", "m", "Le7/g;", "I", "()LL2/a;", "vm", "LA2/b;", "n", "LA2/b;", "transitiveWarningHandler", "a", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class AutomaticDnsFragment extends BackButtonTelemetryTrackingFragment {

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public final Lazy5 vm;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public TransitiveWarningHandler transitiveWarningHandler;

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.dns.AutomaticDnsFragment$a */
    /* JADX INFO: compiled from: AutomaticDnsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/protection/dns/AutomaticDnsFragment$a;", "", "<init>", "(Ljava/lang/String;I)V", "NotSelected", "System", "OutboundProxyOrIntegration", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public enum EnumC5914a {
        NotSelected,
        System,
        OutboundProxyOrIntegration;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntries2.m35125a(values());

        public static EnumEntries<EnumC5914a> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.dns.AutomaticDnsFragment$b */
    /* JADX INFO: compiled from: AutomaticDnsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"LC5/b;", "LL2/a$d;", "it", "Le7/E;", "c", "(LC5/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5915b extends Lambda implements Function1<OptionalHolder<AutomaticDnsViewModel.Configuration>, Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ ConstructITI f21519i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ ConstructITI f21520j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ Button f21521k;

        /* JADX INFO: renamed from: l */
        public final /* synthetic */ AnimationView f21522l;

        /* JADX INFO: renamed from: m */
        public final /* synthetic */ ConstraintLayout f21523m;

        /* JADX INFO: renamed from: n */
        public final /* synthetic */ View f21524n;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.dns.AutomaticDnsFragment$b$a */
        /* JADX INFO: compiled from: AutomaticDnsFragment.kt */
        @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
        public /* synthetic */ class a {

            /* JADX INFO: renamed from: a */
            public static final /* synthetic */ int[] f21525a;

            static {
                int[] iArr = new int[EnumC5914a.values().length];
                try {
                    iArr[EnumC5914a.NotSelected.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[EnumC5914a.System.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[EnumC5914a.OutboundProxyOrIntegration.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                f21525a = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5915b(ConstructITI constructITI, ConstructITI constructITI2, Button button, AnimationView animationView, ConstraintLayout constraintLayout, View view) {
            super(1);
            this.f21519i = constructITI;
            this.f21520j = constructITI2;
            this.f21521k = button;
            this.f21522l = animationView;
            this.f21523m = constraintLayout;
            this.f21524n = view;
        }

        /* JADX INFO: renamed from: d */
        public static final void m21219d(AutomaticDnsFragment this$0, View view) {
            Intrinsics3.m34267g(this$0, "this$0");
            this$0.m21213I().m7499r();
        }

        /* JADX INFO: renamed from: e */
        public static final void m21220e(AutomaticDnsFragment this$0, AutomaticDnsViewModel.Configuration configuration, View view) {
            Intrinsics3.m34267g(this$0, "this$0");
            Intrinsics3.m34267g(configuration, "$configuration");
            List<String> listM7511g = configuration.m7511g();
            List<String> listM7506b = configuration.m7506b();
            Intrinsics3.m34264d(view);
            this$0.m21214K(listM7511g, listM7506b, view);
        }

        /* JADX INFO: renamed from: c */
        public final void m21221c(OptionalHolder<AutomaticDnsViewModel.Configuration> it) {
            String strM28223u0;
            Intrinsics3.m34267g(it, "it");
            final AutomaticDnsViewModel.Configuration configurationM1363a = it.m1363a();
            if (configurationM1363a == null) {
                return;
            }
            int i10 = a.f21525a[AutomaticDnsFragment.this.m21215L(configurationM1363a).ordinal()];
            if (i10 == 1) {
                ConstructITI system = this.f21519i;
                Intrinsics3.m34266f(system, "$system");
                StartImage.a.m37260a(system, C7989e.f27373M0, false, 2, null);
                ConstructITI outboundProxy = this.f21520j;
                Intrinsics3.m34266f(outboundProxy, "$outboundProxy");
                StartImage.a.m37260a(outboundProxy, C7989e.f27373M0, false, 2, null);
                this.f21519i.setMiddleNote((String) null);
                this.f21520j.setMiddleNote((String) null);
            } else if (i10 == 2) {
                ConstructITI system2 = this.f21519i;
                Intrinsics3.m34266f(system2, "$system");
                StartImage.a.m37260a(system2, C7989e.f27363K0, false, 2, null);
                this.f21519i.setStartIconTintByColorStrategy(configurationM1363a.getColorStrategy());
                ConstructITI outboundProxy2 = this.f21520j;
                Intrinsics3.m34266f(outboundProxy2, "$outboundProxy");
                StartImage.a.m37260a(outboundProxy2, C7989e.f27373M0, false, 2, null);
                this.f21519i.setMiddleNote(C7996l.f30281p3);
                this.f21520j.setMiddleNote((String) null);
            } else if (i10 == 3) {
                ConstructITI system3 = this.f21519i;
                Intrinsics3.m34266f(system3, "$system");
                StartImage.a.m37260a(system3, C7989e.f27373M0, false, 2, null);
                ConstructITI outboundProxy3 = this.f21520j;
                Intrinsics3.m34266f(outboundProxy3, "$outboundProxy");
                StartImage.a.m37260a(outboundProxy3, C7989e.f27363K0, false, 2, null);
                this.f21519i.setMiddleNote((String) null);
                this.f21520j.setMiddleNote(C7996l.f30281p3);
            }
            this.f21521k.setText(configurationM1363a.getSelected() ? C7996l.f30238o3 : C7996l.f30195n3);
            this.f21521k.setEnabled(!configurationM1363a.getSelected());
            Button button = this.f21521k;
            final AutomaticDnsFragment automaticDnsFragment = AutomaticDnsFragment.this;
            button.setOnClickListener(new View.OnClickListener() { // from class: h2.c
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    AutomaticDnsFragment.C5915b.m21219d(automaticDnsFragment, view);
                }
            });
            ConstructITI constructITI = this.f21520j;
            final AutomaticDnsFragment automaticDnsFragment2 = AutomaticDnsFragment.this;
            constructITI.setOnClickListener(new View.OnClickListener() { // from class: h2.d
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    AutomaticDnsFragment.C5915b.m21220e(automaticDnsFragment2, configurationM1363a, view);
                }
            });
            AutomaticDnsViewModel.e systemUpstreams = configurationM1363a.getSystemUpstreams();
            if (systemUpstreams instanceof AutomaticDnsViewModel.e.b) {
                strM28223u0 = AutomaticDnsFragment.this.getString(C7996l.f30582w3);
            } else {
                if (!(systemUpstreams instanceof AutomaticDnsViewModel.e.Addresses)) {
                    throw new NoWhenBranchMatchedException();
                }
                strM28223u0 = _Collections.m28223u0(((AutomaticDnsViewModel.e.Addresses) systemUpstreams).m7516a(), "\n", null, null, 0, null, null, 62, null);
            }
            Intrinsics3.m34264d(strM28223u0);
            this.f21519i.setMiddleSummary(FragmentExtensions.m23996e(AutomaticDnsFragment.this, C7996l.f30625x3, new Object[]{strM28223u0}, null, 4, null));
            this.f21520j.setMiddleSummary(configurationM1363a.m7511g().isEmpty() ^ true ? FragmentExtensions.m23996e(AutomaticDnsFragment.this, C7996l.f30324q3, new Object[]{_Collections.m28223u0(configurationM1363a.m7511g(), "\n", null, null, 0, null, null, 62, null)}, null, 4, null) : FragmentExtensions.m23996e(AutomaticDnsFragment.this, C7996l.f30367r3, new Object[0], null, 4, null));
            Animation animation = Animation.f32811a;
            AnimationView progress = this.f21522l;
            Intrinsics3.m34266f(progress, "$progress");
            Animation.m29564q(animation, progress, new View[]{this.f21523m, this.f21521k}, null, 4, null);
            AutomaticDnsFragment.this.m21212J(this.f21524n, it);
            TransitiveWarningHandler transitiveWarningHandler = AutomaticDnsFragment.this.transitiveWarningHandler;
            if (transitiveWarningHandler != null) {
                transitiveWarningHandler.m105c();
            }
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(OptionalHolder<AutomaticDnsViewModel.Configuration> optionalHolder) {
            m21221c(optionalHolder);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.dns.AutomaticDnsFragment$c */
    /* JADX INFO: compiled from: AutomaticDnsFragment.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class C5916c implements Observer, FunctionAdapter {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Function1 f21526a;

        public C5916c(Function1 function) {
            Intrinsics3.m34267g(function, "function");
            this.f21526a = function;
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof Observer) && (obj instanceof FunctionAdapter)) {
                return Intrinsics3.m34262b(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // p568kotlin.jvm.internal.FunctionAdapter
        public final Function<?> getFunctionDelegate() {
            return this.f21526a;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        @Override // androidx.p562lifecycle.Observer
        public final /* synthetic */ void onChanged(Object obj) {
            this.f21526a.invoke(obj);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.dns.AutomaticDnsFragment$d */
    /* JADX INFO: compiled from: AutomaticDnsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5917d extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ OptionalHolder<AutomaticDnsViewModel.Configuration> f21528i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5917d(OptionalHolder<AutomaticDnsViewModel.Configuration> optionalHolder) {
            super(0);
            this.f21528i = optionalHolder;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            OutboundProxy selectedProxy;
            Integer id;
            AutomaticDnsFragment automaticDnsFragment = AutomaticDnsFragment.this;
            int[] iArr = {C7990f.f27909f5, C7990f.f27642H4, C7990f.f27898e5, C7990f.f27975l5, C7990f.f27986m5};
            int i10 = C7990f.f27598D4;
            Bundle bundle = new Bundle();
            AutomaticDnsViewModel.Configuration configurationM1363a = this.f21528i.m1363a();
            if (configurationM1363a != null && (selectedProxy = configurationM1363a.getSelectedProxy()) != null && (id = selectedProxy.getId()) != null) {
                bundle.putInt("current_proxy_id", id.intValue());
            }
            Unit unit = Unit.f31232a;
            automaticDnsFragment.m14047s(iArr, i10, bundle);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.dns.AutomaticDnsFragment$e */
    /* JADX INFO: compiled from: AutomaticDnsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5918e extends Lambda implements InterfaceC10177a<Unit> {
        public C5918e() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            NavigationFragment.m14042t(AutomaticDnsFragment.this, new int[]{C7990f.f27909f5, C7990f.f27642H4, C7990f.f27898e5}, C7990f.f28008o5, null, 4, null);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.dns.AutomaticDnsFragment$f */
    /* JADX INFO: compiled from: AutomaticDnsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5919f extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ View f21530e;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.dns.AutomaticDnsFragment$f$a */
        /* JADX INFO: compiled from: AutomaticDnsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10177a<Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ View f21531e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(View view) {
                super(0);
                this.f21531e = view;
            }

            @Override // p488t7.InterfaceC10177a
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f31232a;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                ((Snack) ((Snack) new Snack(this.f21531e).m14362r(C7996l.f30486tu)).m14356k(0)).m14369y();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5919f(View view) {
            super(0);
            this.f21530e = view;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            Navigation2 navigation2 = Navigation2.f32346a;
            Context context = this.f21530e.getContext();
            Intrinsics3.m34266f(context, "getContext(...)");
            navigation2.m29053u(context, new a(this.f21530e));
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.dns.AutomaticDnsFragment$g */
    /* JADX INFO: compiled from: AutomaticDnsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5920g extends Lambda implements InterfaceC10177a<Unit> {
        public C5920g() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            AutomaticDnsFragment.this.m21213I().m7500s();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.dns.AutomaticDnsFragment$h */
    /* JADX INFO: compiled from: AutomaticDnsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5921h extends Lambda implements InterfaceC10177a<Unit> {
        public C5921h() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            NavigationFragment.m14040p(AutomaticDnsFragment.this, C7990f.f28084v4, null, 2, null);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.dns.AutomaticDnsFragment$i */
    /* JADX INFO: compiled from: AutomaticDnsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class C5922i extends Lambda implements InterfaceC10177a<Boolean> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ OptionalHolder<AutomaticDnsViewModel.Configuration> f21534e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5922i(OptionalHolder<AutomaticDnsViewModel.Configuration> optionalHolder) {
            super(0);
            this.f21534e = optionalHolder;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final Boolean invoke() {
            AutomaticDnsViewModel.Configuration configurationM1363a = this.f21534e.m1363a();
            boolean z9 = false;
            if (configurationM1363a != null && !configurationM1363a.getDnsModuleEnabled()) {
                z9 = true;
            }
            return Boolean.valueOf(z9);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.dns.AutomaticDnsFragment$j */
    /* JADX INFO: compiled from: AutomaticDnsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class C5923j extends Lambda implements InterfaceC10177a<Boolean> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ OptionalHolder<AutomaticDnsViewModel.Configuration> f21535e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5923j(OptionalHolder<AutomaticDnsViewModel.Configuration> optionalHolder) {
            super(0);
            this.f21535e = optionalHolder;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final Boolean invoke() {
            AutomaticDnsViewModel.Configuration configurationM1363a = this.f21535e.m1363a();
            boolean z9 = false;
            if (configurationM1363a != null && configurationM1363a.getManualProxyEnabled()) {
                z9 = true;
            }
            return Boolean.valueOf(z9);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.dns.AutomaticDnsFragment$k */
    /* JADX INFO: compiled from: AutomaticDnsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class C5924k extends Lambda implements InterfaceC10177a<Boolean> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ OptionalHolder<AutomaticDnsViewModel.Configuration> f21536e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5924k(OptionalHolder<AutomaticDnsViewModel.Configuration> optionalHolder) {
            super(0);
            this.f21536e = optionalHolder;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final Boolean invoke() {
            AutomaticDnsViewModel.Configuration configurationM1363a = this.f21536e.m1363a();
            boolean z9 = false;
            if (configurationM1363a != null && configurationM1363a.getPrivateDnsEnabled()) {
                z9 = true;
            }
            return Boolean.valueOf(z9);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.dns.AutomaticDnsFragment$l */
    /* JADX INFO: compiled from: AutomaticDnsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5925l extends Lambda implements InterfaceC10177a<Unit> {
        public C5925l() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            AutomaticDnsFragment.this.m21213I().m7493k();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.dns.AutomaticDnsFragment$m */
    /* JADX INFO: compiled from: AutomaticDnsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class C5926m extends Lambda implements InterfaceC10177a<Boolean> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ OptionalHolder<AutomaticDnsViewModel.Configuration> f21538e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5926m(OptionalHolder<AutomaticDnsViewModel.Configuration> optionalHolder) {
            super(0);
            this.f21538e = optionalHolder;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final Boolean invoke() {
            AutomaticDnsViewModel.Configuration configurationM1363a = this.f21538e.m1363a();
            boolean z9 = false;
            if (configurationM1363a != null && configurationM1363a.getFakeDnsEnabled()) {
                z9 = true;
            }
            return Boolean.valueOf(z9);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.dns.AutomaticDnsFragment$n */
    /* JADX INFO: compiled from: AutomaticDnsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LC4/b;", "Le7/E;", "a", "(LC4/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5927n extends Lambda implements Function1<DefaultDialogPackager, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Ref4<ConstructLEIT> f21539e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ List<String> f21540i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ List<String> f21541j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ AutomaticDnsFragment f21542k;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.dns.AutomaticDnsFragment$n$a */
        /* JADX INFO: compiled from: AutomaticDnsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"LD4/s;", "Ly4/b;", "Le7/E;", "b", "(LD4/s;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<ViewConfiguration3<Dialog>, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ Ref4<ConstructLEIT> f21543e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ List<String> f21544i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ List<String> f21545j;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(Ref4<ConstructLEIT> ref4, List<String> list, List<String> list2) {
                super(1);
                this.f21543e = ref4;
                this.f21544i = list;
                this.f21545j = list2;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX INFO: renamed from: c */
            public static final void m21224c(Ref4 input, List upstreams, List defaultUpstreams, View view, Dialog dialog) {
                T t10;
                Intrinsics3.m34267g(input, "$input");
                Intrinsics3.m34267g(upstreams, "$upstreams");
                Intrinsics3.m34267g(defaultUpstreams, "$defaultUpstreams");
                Intrinsics3.m34267g(view, "view");
                Intrinsics3.m34267g(dialog, "<anonymous parameter 1>");
                ConstructLEIT constructLEIT = (ConstructLEIT) view.findViewById(C7990f.f27888d6);
                if (constructLEIT != null) {
                    constructLEIT.setText(_Collections.m28223u0(upstreams, "\n", null, null, 0, null, null, 62, null));
                    String str = (String) _Collections.m28216n0(defaultUpstreams);
                    if (str != null) {
                        constructLEIT.setHint(str);
                    }
                    constructLEIT.setInputType(131073);
                    constructLEIT.setSingleLine(false);
                    ConstructEditText editTextView = constructLEIT.getEditTextView();
                    t10 = constructLEIT;
                    if (editTextView != null) {
                        RequestFocusExtensions.m13011g(editTextView, 0L, true, 1, null);
                        t10 = constructLEIT;
                    }
                } else {
                    t10 = 0;
                }
                input.f36707e = t10;
            }

            /* JADX INFO: renamed from: b */
            public final void m21225b(ViewConfiguration3<Dialog> customView) {
                Intrinsics3.m34267g(customView, "$this$customView");
                customView.m1808c(true);
                final Ref4<ConstructLEIT> ref4 = this.f21543e;
                final List<String> list = this.f21544i;
                final List<String> list2 = this.f21545j;
                customView.m1806a(new ViewConfiguration() { // from class: h2.e
                    @Override // p035D4.ViewConfiguration
                    /* JADX INFO: renamed from: a */
                    public final void mo1778a(View view, DialogInterface dialogInterface) {
                        AutomaticDnsFragment.C5927n.a.m21224c(ref4, list, list2, view, (Dialog) dialogInterface);
                    }
                });
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(ViewConfiguration3<Dialog> viewConfiguration3) {
                m21225b(viewConfiguration3);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.dns.AutomaticDnsFragment$n$b */
        /* JADX INFO: compiled from: AutomaticDnsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LD4/g;", "Le7/E;", "a", "(LD4/g;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<Buttons3, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ Ref4<ConstructLEIT> f21546e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ AutomaticDnsFragment f21547i;

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.dns.AutomaticDnsFragment$n$b$a */
            /* JADX INFO: compiled from: AutomaticDnsFragment.kt */
            @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LD4/e;", "Le7/E;", "b", "(LD4/e;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class a extends Lambda implements Function1<Buttons2, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ Ref4<ConstructLEIT> f21548e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ AutomaticDnsFragment f21549i;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public a(Ref4<ConstructLEIT> ref4, AutomaticDnsFragment automaticDnsFragment) {
                    super(1);
                    this.f21548e = ref4;
                    this.f21549i = automaticDnsFragment;
                }

                /* JADX WARN: Multi-variable type inference failed */
                /* JADX INFO: renamed from: c */
                public static final void m21228c(Ref4 input, AutomaticDnsFragment this$0, Dialog dialog, DialogProgressAnimation dialogProgressAnimation) {
                    List<String> listM28624m;
                    String trimmedText;
                    Intrinsics3.m34267g(input, "$input");
                    Intrinsics3.m34267g(this$0, "this$0");
                    Intrinsics3.m34267g(dialog, "dialog");
                    Intrinsics3.m34267g(dialogProgressAnimation, "<anonymous parameter 1>");
                    ConstructLEIT constructLEIT = (ConstructLEIT) input.f36707e;
                    if (constructLEIT == null || (trimmedText = constructLEIT.getTrimmedText()) == null || (listM28624m = CharSequenceExtensions3.m39811e(trimmedText, "\n", false, 2, null)) == null) {
                        listM28624m = Collections4.m28624m();
                    }
                    if (!this$0.m21216M(listM28624m)) {
                        ConstructLEIT constructLEIT2 = (ConstructLEIT) input.f36707e;
                        if (constructLEIT2 != null) {
                            constructLEIT2.m24367y(C7996l.f30453t3, 1);
                            return;
                        }
                        return;
                    }
                    ConstructLEIT constructLEIT3 = (ConstructLEIT) input.f36707e;
                    if (constructLEIT3 != null) {
                        constructLEIT3.m24364v();
                    }
                    this$0.m21213I().m7501t(listM28624m);
                    dialog.dismiss();
                }

                /* JADX INFO: renamed from: b */
                public final void m21229b(Buttons2 positive) {
                    Intrinsics3.m34267g(positive, "$this$positive");
                    positive.getText().m29804h(C7996l.f30410s3);
                    final Ref4<ConstructLEIT> ref4 = this.f21548e;
                    final AutomaticDnsFragment automaticDnsFragment = this.f21549i;
                    positive.m1757e(new DialogInterface.b() { // from class: h2.f
                        @Override // p539y4.DialogInterface.b
                        /* JADX INFO: renamed from: a */
                        public final void mo699a(DialogInterface dialogInterface, DialogProgressAnimation dialogProgressAnimation) {
                            AutomaticDnsFragment.C5927n.b.a.m21228c(ref4, automaticDnsFragment, (Dialog) dialogInterface, dialogProgressAnimation);
                        }
                    });
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Buttons2 buttons2) {
                    m21229b(buttons2);
                    return Unit.f31232a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(Ref4<ConstructLEIT> ref4, AutomaticDnsFragment automaticDnsFragment) {
                super(1);
                this.f21546e = ref4;
                this.f21547i = automaticDnsFragment;
            }

            /* JADX INFO: renamed from: a */
            public final void m21226a(Buttons3 buttons) {
                Intrinsics3.m34267g(buttons, "$this$buttons");
                buttons.m1771q(new a(this.f21546e, this.f21547i));
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Buttons3 buttons3) {
                m21226a(buttons3);
                return Unit.f31232a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5927n(Ref4<ConstructLEIT> ref4, List<String> list, List<String> list2, AutomaticDnsFragment automaticDnsFragment) {
            super(1);
            this.f21539e = ref4;
            this.f21540i = list;
            this.f21541j = list2;
            this.f21542k = automaticDnsFragment;
        }

        /* JADX INFO: renamed from: a */
        public final void m21222a(DefaultDialogPackager defaultDialog) {
            Intrinsics3.m34267g(defaultDialog, "$this$defaultDialog");
            defaultDialog.getTitle().m29804h(C7996l.f30539v3);
            defaultDialog.m1281o().m1315g(C7996l.f30496u3);
            defaultDialog.m1298C(C7991g.f28384m5, new a(this.f21539e, this.f21540i, this.f21541j));
            defaultDialog.m1296A(new b(this.f21539e, this.f21542k));
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(DefaultDialogPackager defaultDialogPackager) {
            m21222a(defaultDialogPackager);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.dns.AutomaticDnsFragment$o */
    /* JADX INFO: compiled from: FragmentExtensions.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "T", "Landroidx/lifecycle/ViewModelProvider$Factory;", "invoke", "()Landroidx/lifecycle/ViewModelProvider$Factory;", "v3/r", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5928o extends Lambda implements InterfaceC10177a<ViewModelProvider.Factory> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f21550e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5928o(String str) {
            super(0);
            this.f21550e = str;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final ViewModelProvider.Factory invoke() {
            return new ViewModelFactory(this.f21550e, false);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.dns.AutomaticDnsFragment$p */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/fragment/app/Fragment;", "invoke", "()Landroidx/fragment/app/Fragment;", "v3/n", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5929p extends Lambda implements InterfaceC10177a<Fragment> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Fragment f21551e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5929p(Fragment fragment) {
            super(0);
            this.f21551e = fragment;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final Fragment invoke() {
            return this.f21551e;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.dns.AutomaticDnsFragment$q */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/ViewModelStoreOwner;", "invoke", "()Landroidx/lifecycle/ViewModelStoreOwner;", "v3/o", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5930q extends Lambda implements InterfaceC10177a<ViewModelStoreOwner> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC10177a f21552e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5930q(InterfaceC10177a interfaceC10177a) {
            super(0);
            this.f21552e = interfaceC10177a;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final ViewModelStoreOwner invoke() {
            return (ViewModelStoreOwner) this.f21552e.invoke();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.dns.AutomaticDnsFragment$r */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/ViewModelStore;", "invoke", "()Landroidx/lifecycle/ViewModelStore;", "v3/p", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5931r extends Lambda implements InterfaceC10177a<ViewModelStore> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Lazy5 f21553e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5931r(Lazy5 lazy5) {
            super(0);
            this.f21553e = lazy5;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final ViewModelStore invoke() {
            return FragmentViewModelLazy.m40906viewModels$lambda1(this.f21553e).getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.dns.AutomaticDnsFragment$s */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/viewmodel/CreationExtras;", "invoke", "()Landroidx/lifecycle/viewmodel/CreationExtras;", "v3/q", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5932s extends Lambda implements InterfaceC10177a<CreationExtras> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC10177a f21554e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Lazy5 f21555i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5932s(InterfaceC10177a interfaceC10177a, Lazy5 lazy5) {
            super(0);
            this.f21554e = interfaceC10177a;
            this.f21555i = lazy5;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final CreationExtras invoke() {
            CreationExtras creationExtras;
            InterfaceC10177a interfaceC10177a = this.f21554e;
            if (interfaceC10177a != null && (creationExtras = (CreationExtras) interfaceC10177a.invoke()) != null) {
                return creationExtras;
            }
            ViewModelStoreOwner viewModelStoreOwnerM40906viewModels$lambda1 = FragmentViewModelLazy.m40906viewModels$lambda1(this.f21555i);
            HasDefaultViewModelProviderFactory hasDefaultViewModelProviderFactory = viewModelStoreOwnerM40906viewModels$lambda1 instanceof HasDefaultViewModelProviderFactory ? (HasDefaultViewModelProviderFactory) viewModelStoreOwnerM40906viewModels$lambda1 : null;
            return hasDefaultViewModelProviderFactory != null ? hasDefaultViewModelProviderFactory.getDefaultViewModelCreationExtras() : CreationExtras.Empty.INSTANCE;
        }
    }

    public AutomaticDnsFragment() {
        C5928o c5928o = new C5928o(null);
        Lazy5 lazy5M27661a = LazyJVM.m27661a(Lazy7.NONE, new C5930q(new C5929p(this)));
        this.vm = FragmentViewModelLazy.createViewModelLazy(this, Reflection.m34216b(AutomaticDnsViewModel.class), new C5931r(lazy5M27661a), new C5932s(null, lazy5M27661a), c5928o);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: J */
    public final void m21212J(View view, OptionalHolder<AutomaticDnsViewModel.Configuration> configurationHolder) {
        int i10;
        Spanned spannedFromHtml;
        if (this.transitiveWarningHandler != null) {
            return;
        }
        C5918e c5918e = new C5918e();
        C5919f c5919f = new C5919f(view);
        C5917d c5917d = new C5917d(configurationHolder);
        Context context = view.getContext();
        Intrinsics3.m34266f(context, "getContext(...)");
        int i11 = C7996l.f28582B3;
        TransitiveWarningBundle transitiveWarningBundle = new TransitiveWarningBundle((CharSequence) (i11 == 0 ? null : HtmlCompat.fromHtml(context.getString(i11, Arrays.copyOf(new Object[0], 0)), 63)), view.getContext().getText(C7996l.f30668y3), (InterfaceC10177a) new C5920g(), (InterfaceC10177a) new C5921h(), (InterfaceC10177a) new C5922i(configurationHolder), (InterfaceC10177a) null, (InterfaceC10177a) null, 0, false, 0, 992, (DefaultConstructorMarker) null);
        Context context2 = view.getContext();
        Intrinsics3.m34266f(context2, "getContext(...)");
        int i12 = C7996l.f28625C3;
        TransitiveWarningBundle transitiveWarningBundle2 = new TransitiveWarningBundle((CharSequence) (i12 == 0 ? null : HtmlCompat.fromHtml(context2.getString(i12, Arrays.copyOf(new Object[0], 0)), 63)), view.getContext().getText(C7996l.f30711z3), (InterfaceC10177a) c5918e, (InterfaceC10177a) c5918e, (InterfaceC10177a) new C5923j(configurationHolder), (InterfaceC10177a) null, (InterfaceC10177a) null, 0, false, 0, 992, (DefaultConstructorMarker) null);
        Context context3 = view.getContext();
        Intrinsics3.m34266f(context3, "getContext(...)");
        int i13 = C7996l.f28668D3;
        Object[] objArr = new Object[0];
        if (i13 == 0) {
            spannedFromHtml = null;
            i10 = 63;
        } else {
            String string = context3.getString(i13, Arrays.copyOf(objArr, 0));
            i10 = 63;
            spannedFromHtml = HtmlCompat.fromHtml(string, 63);
        }
        TransitiveWarningBundle transitiveWarningBundle3 = new TransitiveWarningBundle((CharSequence) spannedFromHtml, view.getContext().getText(C7996l.f28539A3), (InterfaceC10177a) c5919f, (InterfaceC10177a) c5919f, (InterfaceC10177a) new C5924k(configurationHolder), (InterfaceC10177a) null, (InterfaceC10177a) null, 0, false, 0, 992, (DefaultConstructorMarker) null);
        Context context4 = view.getContext();
        Intrinsics3.m34266f(context4, "getContext(...)");
        int i14 = C7996l.f29800dv;
        this.transitiveWarningHandler = new TransitiveWarningHandler(view, Collections4.m28627p(transitiveWarningBundle, transitiveWarningBundle2, transitiveWarningBundle3, new TransitiveWarningBundle((CharSequence) (i14 == 0 ? null : HtmlCompat.fromHtml(context4.getString(i14, Arrays.copyOf(new Object[0], 0)), i10)), view.getContext().getText(C7996l.f29672av), (InterfaceC10177a) new C5925l(), (InterfaceC10177a) c5917d, (InterfaceC10177a) new C5926m(configurationHolder), (InterfaceC10177a) null, (InterfaceC10177a) null, 0, false, 0, 992, (DefaultConstructorMarker) null)));
    }

    /* JADX INFO: renamed from: I */
    public final AutomaticDnsViewModel m21213I() {
        return (AutomaticDnsViewModel) this.vm.getValue();
    }

    /* JADX INFO: renamed from: K */
    public final void m21214K(List<String> upstreams, List<String> defaultUpstreams, View sourceView) {
        FragmentActivity activity = getActivity();
        if (activity == null) {
            return;
        }
        DefaultDialogPackager2.m1302b(activity, "Custom outbound proxy upstreams dialog", null, sourceView, new C5927n(new Ref4(), upstreams, defaultUpstreams, this), 4, null);
    }

    /* JADX INFO: renamed from: L */
    public final EnumC5914a m21215L(AutomaticDnsViewModel.Configuration configuration) {
        if (configuration.getSelected()) {
            return configuration.getIntegrationOrOutboundProxyEnabled() ? EnumC5914a.OutboundProxyOrIntegration : EnumC5914a.System;
        }
        return EnumC5914a.NotSelected;
    }

    /* JADX INFO: renamed from: M */
    public final boolean m21216M(List<String> upstreams) {
        Iterator<T> it = upstreams.iterator();
        while (it.hasNext()) {
            if (!NetworkerCommonPart.m3784d(C0661e.f2609n, (String) it.next(), false, 2, null)) {
                return false;
            }
        }
        return true;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics3.m34267g(inflater, "inflater");
        return inflater.inflate(C7991g.f28149C0, container, false);
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        TransitiveWarningHandler transitiveWarningHandler = this.transitiveWarningHandler;
        if (transitiveWarningHandler != null) {
            transitiveWarningHandler.m104b();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        m21213I().m7498p();
    }

    @Override // p152P1.BackButtonTelemetryTrackingFragment, com.adguard.android.p298ui.fragment.BackButtonFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics3.m34267g(view, "view");
        super.onViewCreated(view, savedInstanceState);
        ConstraintLayout constraintLayout = (ConstraintLayout) view.findViewById(C7990f.f28099w8);
        ConstructITI constructITI = (ConstructITI) view.findViewById(C7990f.f28012o9);
        ConstructITI constructITI2 = (ConstructITI) view.findViewById(C7990f.f27988m7);
        AnimationView animationView = (AnimationView) view.findViewById(C7990f.f28109x7);
        Button button = (Button) view.findViewById(C7990f.f27584C1);
        RealTimeLiveData<OptionalHolder<AutomaticDnsViewModel.Configuration>> realTimeLiveDataM7494l = m21213I().m7494l();
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics3.m34266f(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        realTimeLiveDataM7494l.observe(viewLifecycleOwner, new C5916c(new C5915b(constructITI, constructITI2, button, animationView, constraintLayout, view)));
    }
}
