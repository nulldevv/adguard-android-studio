package com.adguard.android.p298ui.fragment.protection.dns;

import android.content.Context;
import android.os.Bundle;
import android.text.Spanned;
import android.text.method.LinkMovementMethod;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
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
import com.adguard.android.extension.CharSequenceExtensions;
import com.adguard.android.p298ui.fragment.protection.dns.DnsCustomServerDetailsFragment;
import com.adguard.mobile.multikit.common.p300ui.extension.FragmentExtensions;
import com.adguard.mobile.multikit.common.p300ui.view.AnimationView;
import com.adguard.mobile.multikit.common.p300ui.view.construct.ConstructLEIT;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import p003A2.TransitiveWarningBundle;
import p003A2.TransitiveWarningHandler;
import p025C4.DefaultDialogPackager;
import p025C4.DefaultDialogPackager2;
import p026C5.OptionalHolder;
import p032D1.Links;
import p035D4.Buttons2;
import p035D4.Buttons3;
import p035D4.DialogProgressAnimation;
import p084I3.DnsServer;
import p084I3.DnsServerType;
import p113L2.DnsCustomServerDetailsViewModel;
import p139N8.StringsJVM;
import p152P1.BackButtonTelemetryTrackingFragment;
import p255Z4.NavigationFragment;
import p266a5.Snack;
import p315e.C7990f;
import p315e.C7991g;
import p315e.C7996l;
import p323e7.Lazy5;
import p323e7.Lazy7;
import p323e7.LazyJVM;
import p323e7.Unit;
import p334f7.Collections4;
import p334f7.Iterables2;
import p334f7._Collections;
import p337g.DnsUpstreamExtensions;
import p343g5.Navigation2;
import p343g5.RealTimeLiveData;
import p343g5.SoftInputModeAssistant;
import p354h5.Animation;
import p488t7.InterfaceC10177a;
import p506v3.DI;
import p506v3.ViewModelFactory;
import p528x3.CharSequenceExtensions3;
import p528x3.CollectionExtensions;
import p528x3.StringExtensions3;
import p539y4.Dialog;
import p539y4.DialogInterface;
import p568kotlin.Function;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.FunctionAdapter;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: compiled from: DnsCustomServerDetailsFragment.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000ª\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 h2\u00020\u0001:\u0001iB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ!\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0003J\u000f\u0010\u0012\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0012\u0010\u0003J\u000f\u0010\u0013\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0013\u0010\u0003J\u0015\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017J1\u0010\u001e\u001a\u00020\u000e2\u0006\u0010\u0019\u001a\u00020\u00182\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\u000e\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u001cH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010\"\u001a\u00020\u000e2\u0006\u0010!\u001a\u00020 H\u0002¢\u0006\u0004\b\"\u0010#J\u000f\u0010$\u001a\u00020\u000eH\u0002¢\u0006\u0004\b$\u0010\u0003J\u001f\u0010&\u001a\u00020\u000e2\u0006\u0010!\u001a\u00020 2\u0006\u0010%\u001a\u00020\nH\u0002¢\u0006\u0004\b&\u0010'J\u0017\u0010)\u001a\u00020\u000e2\u0006\u0010(\u001a\u00020\u0018H\u0002¢\u0006\u0004\b)\u0010*J\u0019\u0010+\u001a\u0004\u0018\u00010 2\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b+\u0010,J!\u0010/\u001a\u00020\u000e*\u00020\n2\f\u0010.\u001a\b\u0012\u0004\u0012\u00020\u00140-H\u0002¢\u0006\u0004\b/\u00100J\u0015\u00102\u001a\u0004\u0018\u00010\u001a*\u000201H\u0002¢\u0006\u0004\b2\u00103J\u001b\u00104\u001a\n\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u001c*\u000201H\u0002¢\u0006\u0004\b4\u00105J#\u00108\u001a\u0004\u0018\u000107*\b\u0012\u0004\u0012\u00020\u001a0\u001c2\u0006\u00106\u001a\u000201H\u0002¢\u0006\u0004\b8\u00109R\u0018\u0010=\u001a\u0004\u0018\u00010:8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b;\u0010<R\u0018\u0010A\u001a\u0004\u0018\u00010>8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b?\u0010@R\u0018\u0010E\u001a\u0004\u0018\u00010B8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bC\u0010DR\u0018\u0010H\u001a\u0004\u0018\u0001018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bF\u0010GR\u0018\u0010J\u001a\u0004\u0018\u0001018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bI\u0010GR\u0018\u0010N\u001a\u0004\u0018\u00010K8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bL\u0010MR\u0018\u0010P\u001a\u0004\u0018\u00010K8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bO\u0010MR\u0018\u0010R\u001a\u0004\u0018\u00010K8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bQ\u0010MR\u0018\u0010T\u001a\u0004\u0018\u00010B8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bS\u0010DR\u001b\u0010Z\u001a\u00020U8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bV\u0010W\u001a\u0004\bX\u0010YR\u001b\u0010_\u001a\u00020[8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\\\u0010W\u001a\u0004\b]\u0010^R\u0018\u0010c\u001a\u0004\u0018\u00010`8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\ba\u0010bR\u0014\u0010g\u001a\u00020d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\be\u0010f¨\u0006j"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/protection/dns/DnsCustomServerDetailsFragment;", "LP1/j;", "<init>", "()V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "Le7/E;", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onResume", "onPause", "onDestroyView", "LL2/b$b;", "configuration", "R", "(LL2/b$b;)V", "", "serverId", "", "serverName", "", "upstreams", "S", "(ILjava/lang/String;Ljava/util/List;)V", "LI3/b;", "server", "V", "(LI3/b;)V", "O", "sourceView", "Y", "(LI3/b;Landroid/view/View;)V", "id", "P", "(I)V", "I", "(I)LI3/b;", "LC5/b;", "configurationHolder", "Q", "(Landroid/view/View;LC5/b;)V", "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;", "L", "(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;)Ljava/lang/String;", "M", "(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;)Ljava/util/List;", "input", "LI3/c;", "J", "(Ljava/util/List;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;)LI3/c;", "Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;", "m", "Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;", "preloader", "Landroidx/constraintlayout/widget/ConstraintLayout;", "n", "Landroidx/constraintlayout/widget/ConstraintLayout;", "screenContent", "Landroid/widget/TextView;", "o", "Landroid/widget/TextView;", "title", "p", "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;", "editTextNameInput", "q", "editTextUpstreamsInput", "Landroid/widget/Button;", "r", "Landroid/widget/Button;", "saveButton", "s", "cancelButton", "t", "removeButton", "u", "knownDnsProviders", "LL2/b;", "v", "Le7/g;", "N", "()LL2/b;", "vm", "LD1/h;", "w", "K", "()LD1/h;", "links", "LA2/b;", "x", "LA2/b;", "transitiveWarningHandler", "Lg5/q;", "y", "Lg5/q;", "softInputModeAssistant", "z", "a", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class DnsCustomServerDetailsFragment extends BackButtonTelemetryTrackingFragment {

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public AnimationView preloader;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public ConstraintLayout screenContent;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public TextView title;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    public ConstructLEIT editTextNameInput;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    public ConstructLEIT editTextUpstreamsInput;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    public Button saveButton;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    public Button cancelButton;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    public Button removeButton;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    public TextView knownDnsProviders;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    public final Lazy5 vm;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    public final Lazy5 links;

    /* JADX INFO: renamed from: x, reason: from kotlin metadata */
    public TransitiveWarningHandler transitiveWarningHandler;

    /* JADX INFO: renamed from: y, reason: from kotlin metadata */
    public final SoftInputModeAssistant softInputModeAssistant;

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.dns.DnsCustomServerDetailsFragment$b */
    /* JADX INFO: compiled from: DnsCustomServerDetailsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "it", "Le7/E;", "a", "(I)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5934b extends Lambda implements Function1<Integer, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ ConstructLEIT f21570e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ DnsCustomServerDetailsFragment f21571i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5934b(ConstructLEIT constructLEIT, DnsCustomServerDetailsFragment dnsCustomServerDetailsFragment) {
            super(1);
            this.f21570e = constructLEIT;
            this.f21571i = dnsCustomServerDetailsFragment;
        }

        /* JADX INFO: renamed from: a */
        public final void m21254a(int i10) {
            this.f21570e.m24368z(FragmentExtensions.m23996e(this.f21571i, C7996l.f29346T5, new Object[]{Integer.valueOf(i10)}, null, 4, null), 1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
            m21254a(num.intValue());
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.dns.DnsCustomServerDetailsFragment$c */
    /* JADX INFO: compiled from: DnsCustomServerDetailsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"LC5/b;", "LL2/b$b;", "configurationHolder", "Le7/E;", "a", "(LC5/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5935c extends Lambda implements Function1<OptionalHolder<DnsCustomServerDetailsViewModel.b>, Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ View f21573i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5935c(View view) {
            super(1);
            this.f21573i = view;
        }

        /* JADX INFO: renamed from: a */
        public final void m21255a(OptionalHolder<DnsCustomServerDetailsViewModel.b> configurationHolder) {
            Intrinsics3.m34267g(configurationHolder, "configurationHolder");
            DnsCustomServerDetailsViewModel.b bVarM1363a = configurationHolder.m1363a();
            if (bVarM1363a == null) {
                return;
            }
            DnsCustomServerDetailsFragment.this.m21249Q(this.f21573i, configurationHolder);
            DnsCustomServerDetailsFragment.this.m21250R(bVarM1363a);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(OptionalHolder<DnsCustomServerDetailsViewModel.b> optionalHolder) {
            m21255a(optionalHolder);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.dns.DnsCustomServerDetailsFragment$d */
    /* JADX INFO: compiled from: DnsCustomServerDetailsFragment.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class C5936d implements Observer, FunctionAdapter {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Function1 f21574a;

        public C5936d(Function1 function) {
            Intrinsics3.m34267g(function, "function");
            this.f21574a = function;
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof Observer) && (obj instanceof FunctionAdapter)) {
                return Intrinsics3.m34262b(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // p568kotlin.jvm.internal.FunctionAdapter
        public final Function<?> getFunctionDelegate() {
            return this.f21574a;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        @Override // androidx.p562lifecycle.Observer
        public final /* synthetic */ void onChanged(Object obj) {
            this.f21574a.invoke(obj);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.dns.DnsCustomServerDetailsFragment$e */
    /* JADX INFO: compiled from: DnsCustomServerDetailsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5937e extends Lambda implements InterfaceC10177a<Unit> {
        public C5937e() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            NavigationFragment.m14042t(DnsCustomServerDetailsFragment.this, new int[]{C7990f.f27909f5, C7990f.f27642H4, C7990f.f27898e5}, C7990f.f28008o5, null, 4, null);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.dns.DnsCustomServerDetailsFragment$f */
    /* JADX INFO: compiled from: DnsCustomServerDetailsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5938f extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ View f21576e;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.dns.DnsCustomServerDetailsFragment$f$a */
        /* JADX INFO: compiled from: DnsCustomServerDetailsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10177a<Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ View f21577e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(View view) {
                super(0);
                this.f21577e = view;
            }

            @Override // p488t7.InterfaceC10177a
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f31232a;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                ((Snack) ((Snack) new Snack(this.f21577e).m14362r(C7996l.f30486tu)).m14356k(0)).m14369y();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5938f(View view) {
            super(0);
            this.f21576e = view;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            Navigation2 navigation2 = Navigation2.f32346a;
            Context context = this.f21576e.getContext();
            Intrinsics3.m34266f(context, "getContext(...)");
            navigation2.m29053u(context, new a(this.f21576e));
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.dns.DnsCustomServerDetailsFragment$g */
    /* JADX INFO: compiled from: DnsCustomServerDetailsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class C5939g extends Lambda implements InterfaceC10177a<Boolean> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ OptionalHolder<DnsCustomServerDetailsViewModel.b> f21578e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5939g(OptionalHolder<DnsCustomServerDetailsViewModel.b> optionalHolder) {
            super(0);
            this.f21578e = optionalHolder;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final Boolean invoke() {
            Object obj = (DnsCustomServerDetailsViewModel.b) this.f21578e.m1363a();
            if (obj == null) {
                obj = Boolean.FALSE;
            }
            return Boolean.valueOf(obj instanceof DnsCustomServerDetailsViewModel.b.C10952b ? ((DnsCustomServerDetailsViewModel.b.C10952b) obj).getPrivateDnsEnabled() : false);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.dns.DnsCustomServerDetailsFragment$h */
    /* JADX INFO: compiled from: DnsCustomServerDetailsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5940h extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Integer f21580i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ String f21581j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ String f21582k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5940h(Integer num, String str, String str2) {
            super(0);
            this.f21580i = num;
            this.f21581j = str;
            this.f21582k = str2;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            DnsCustomServerDetailsFragment.this.m21246N().m7527k(this.f21580i, this.f21581j, this.f21582k);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.dns.DnsCustomServerDetailsFragment$i */
    /* JADX INFO: compiled from: DnsCustomServerDetailsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5941i extends Lambda implements InterfaceC10177a<Unit> {
        public C5941i() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            NavigationFragment.m14040p(DnsCustomServerDetailsFragment.this, C7990f.f28084v4, null, 2, null);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.dns.DnsCustomServerDetailsFragment$j */
    /* JADX INFO: compiled from: DnsCustomServerDetailsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class C5942j extends Lambda implements InterfaceC10177a<Boolean> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ OptionalHolder<DnsCustomServerDetailsViewModel.b> f21584e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5942j(OptionalHolder<DnsCustomServerDetailsViewModel.b> optionalHolder) {
            super(0);
            this.f21584e = optionalHolder;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final Boolean invoke() {
            Object obj = (DnsCustomServerDetailsViewModel.b) this.f21584e.m1363a();
            if (obj == null) {
                obj = Boolean.FALSE;
            }
            boolean z9 = false;
            if ((obj instanceof DnsCustomServerDetailsViewModel.b.a) && !((DnsCustomServerDetailsViewModel.b.a) obj).getDnsProtectionEnabled()) {
                z9 = true;
            }
            return Boolean.valueOf(z9);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.dns.DnsCustomServerDetailsFragment$k */
    /* JADX INFO: compiled from: DnsCustomServerDetailsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5943k extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Integer f21586i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ String f21587j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ String f21588k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5943k(Integer num, String str, String str2) {
            super(0);
            this.f21586i = num;
            this.f21587j = str;
            this.f21588k = str2;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            DnsCustomServerDetailsFragment.this.m21246N().m7527k(this.f21586i, this.f21587j, this.f21588k);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.dns.DnsCustomServerDetailsFragment$l */
    /* JADX INFO: compiled from: DnsCustomServerDetailsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5944l extends Lambda implements InterfaceC10177a<Unit> {
        public C5944l() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            NavigationFragment.m14040p(DnsCustomServerDetailsFragment.this, C7990f.f28084v4, null, 2, null);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.dns.DnsCustomServerDetailsFragment$m */
    /* JADX INFO: compiled from: DnsCustomServerDetailsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class C5945m extends Lambda implements InterfaceC10177a<Boolean> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ OptionalHolder<DnsCustomServerDetailsViewModel.b> f21590e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5945m(OptionalHolder<DnsCustomServerDetailsViewModel.b> optionalHolder) {
            super(0);
            this.f21590e = optionalHolder;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final Boolean invoke() {
            Object obj = (DnsCustomServerDetailsViewModel.b) this.f21590e.m1363a();
            if (obj == null) {
                obj = Boolean.FALSE;
            }
            boolean z9 = false;
            if ((obj instanceof DnsCustomServerDetailsViewModel.b.C10952b) && !((DnsCustomServerDetailsViewModel.b.C10952b) obj).getDnsProtectionEnabled()) {
                z9 = true;
            }
            return Boolean.valueOf(z9);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.dns.DnsCustomServerDetailsFragment$n */
    /* JADX INFO: compiled from: DnsCustomServerDetailsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class C5946n extends Lambda implements InterfaceC10177a<Boolean> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ OptionalHolder<DnsCustomServerDetailsViewModel.b> f21591e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5946n(OptionalHolder<DnsCustomServerDetailsViewModel.b> optionalHolder) {
            super(0);
            this.f21591e = optionalHolder;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final Boolean invoke() {
            Object obj = (DnsCustomServerDetailsViewModel.b) this.f21591e.m1363a();
            if (obj == null) {
                obj = Boolean.FALSE;
            }
            return Boolean.valueOf(obj instanceof DnsCustomServerDetailsViewModel.b.a ? ((DnsCustomServerDetailsViewModel.b.a) obj).getManualProxyEnabled() : false);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.dns.DnsCustomServerDetailsFragment$o */
    /* JADX INFO: compiled from: DnsCustomServerDetailsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class C5947o extends Lambda implements InterfaceC10177a<Boolean> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ OptionalHolder<DnsCustomServerDetailsViewModel.b> f21592e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5947o(OptionalHolder<DnsCustomServerDetailsViewModel.b> optionalHolder) {
            super(0);
            this.f21592e = optionalHolder;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final Boolean invoke() {
            Object obj = (DnsCustomServerDetailsViewModel.b) this.f21592e.m1363a();
            if (obj == null) {
                obj = Boolean.FALSE;
            }
            return Boolean.valueOf(obj instanceof DnsCustomServerDetailsViewModel.b.C10952b ? ((DnsCustomServerDetailsViewModel.b.C10952b) obj).getManualProxyEnabled() : false);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.dns.DnsCustomServerDetailsFragment$p */
    /* JADX INFO: compiled from: DnsCustomServerDetailsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class C5948p extends Lambda implements InterfaceC10177a<Boolean> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ OptionalHolder<DnsCustomServerDetailsViewModel.b> f21593e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5948p(OptionalHolder<DnsCustomServerDetailsViewModel.b> optionalHolder) {
            super(0);
            this.f21593e = optionalHolder;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final Boolean invoke() {
            Object obj = (DnsCustomServerDetailsViewModel.b) this.f21593e.m1363a();
            if (obj == null) {
                obj = Boolean.FALSE;
            }
            return Boolean.valueOf(obj instanceof DnsCustomServerDetailsViewModel.b.a ? ((DnsCustomServerDetailsViewModel.b.a) obj).getPrivateDnsEnabled() : false);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.dns.DnsCustomServerDetailsFragment$q */
    /* JADX INFO: compiled from: DnsCustomServerDetailsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5949q extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ DnsServer f21595i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5949q(DnsServer dnsServer) {
            super(0);
            this.f21595i = dnsServer;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            DnsCustomServerDetailsFragment.this.m21246N().m7522d(this.f21595i);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.dns.DnsCustomServerDetailsFragment$r */
    /* JADX INFO: compiled from: DnsCustomServerDetailsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5950r extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ DnsServer f21597i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5950r(DnsServer dnsServer) {
            super(0);
            this.f21597i = dnsServer;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            DnsCustomServerDetailsFragment.this.m21246N().m7522d(this.f21597i);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.dns.DnsCustomServerDetailsFragment$s */
    /* JADX INFO: compiled from: DnsCustomServerDetailsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LC4/b;", "Le7/E;", "a", "(LC4/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5951s extends Lambda implements Function1<DefaultDialogPackager, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ DnsServer f21598e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ DnsCustomServerDetailsFragment f21599i;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.dns.DnsCustomServerDetailsFragment$s$a */
        /* JADX INFO: compiled from: DnsCustomServerDetailsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"Landroid/content/Context;", "", "a", "(Landroid/content/Context;)Ljava/lang/CharSequence;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<Context, CharSequence> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DnsServer f21600e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(DnsServer dnsServer) {
                super(1);
                this.f21600e = dnsServer;
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final CharSequence invoke(Context context) {
                Intrinsics3.m34267g(context, "$this$null");
                int i10 = C7996l.f29897g5;
                Object[] objArr = {this.f21600e.getName()};
                String string = null;
                if (i10 != 0) {
                    try {
                        string = context.getString(i10, Arrays.copyOf(objArr, 1));
                    } catch (Throwable unused) {
                    }
                }
                return string == null ? "" : string;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.dns.DnsCustomServerDetailsFragment$s$b */
        /* JADX INFO: compiled from: DnsCustomServerDetailsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LD4/g;", "Le7/E;", "a", "(LD4/g;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<Buttons3, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DnsCustomServerDetailsFragment f21601e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ DnsServer f21602i;

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.dns.DnsCustomServerDetailsFragment$s$b$a */
            /* JADX INFO: compiled from: DnsCustomServerDetailsFragment.kt */
            @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LD4/e;", "Le7/E;", "b", "(LD4/e;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class a extends Lambda implements Function1<Buttons2, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ DnsCustomServerDetailsFragment f21603e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ DnsServer f21604i;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public a(DnsCustomServerDetailsFragment dnsCustomServerDetailsFragment, DnsServer dnsServer) {
                    super(1);
                    this.f21603e = dnsCustomServerDetailsFragment;
                    this.f21604i = dnsServer;
                }

                /* JADX INFO: renamed from: c */
                public static final void m21260c(DnsCustomServerDetailsFragment this$0, DnsServer server, Dialog dialog, DialogProgressAnimation dialogProgressAnimation) {
                    Intrinsics3.m34267g(this$0, "this$0");
                    Intrinsics3.m34267g(server, "$server");
                    Intrinsics3.m34267g(dialog, "dialog");
                    Intrinsics3.m34267g(dialogProgressAnimation, "<anonymous parameter 1>");
                    dialog.dismiss();
                    this$0.m21248P(server.getId());
                }

                /* JADX INFO: renamed from: b */
                public final void m21261b(Buttons2 negative) {
                    Intrinsics3.m34267g(negative, "$this$negative");
                    negative.getText().m29804h(C7996l.f29940h5);
                    final DnsCustomServerDetailsFragment dnsCustomServerDetailsFragment = this.f21603e;
                    final DnsServer dnsServer = this.f21604i;
                    negative.m1757e(new DialogInterface.b() { // from class: h2.k
                        @Override // p539y4.DialogInterface.b
                        /* JADX INFO: renamed from: a */
                        public final void mo699a(DialogInterface dialogInterface, DialogProgressAnimation dialogProgressAnimation) {
                            DnsCustomServerDetailsFragment.C5951s.b.a.m21260c(dnsCustomServerDetailsFragment, dnsServer, (Dialog) dialogInterface, dialogProgressAnimation);
                        }
                    });
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Buttons2 buttons2) {
                    m21261b(buttons2);
                    return Unit.f31232a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(DnsCustomServerDetailsFragment dnsCustomServerDetailsFragment, DnsServer dnsServer) {
                super(1);
                this.f21601e = dnsCustomServerDetailsFragment;
                this.f21602i = dnsServer;
            }

            /* JADX INFO: renamed from: a */
            public final void m21258a(Buttons3 buttons) {
                Intrinsics3.m34267g(buttons, "$this$buttons");
                buttons.m1769m(new a(this.f21601e, this.f21602i));
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Buttons3 buttons3) {
                m21258a(buttons3);
                return Unit.f31232a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5951s(DnsServer dnsServer, DnsCustomServerDetailsFragment dnsCustomServerDetailsFragment) {
            super(1);
            this.f21598e = dnsServer;
            this.f21599i = dnsCustomServerDetailsFragment;
        }

        /* JADX INFO: renamed from: a */
        public final void m21256a(DefaultDialogPackager defaultDialog) {
            Intrinsics3.m34267g(defaultDialog, "$this$defaultDialog");
            defaultDialog.getTitle().m29804h(C7996l.f29983i5);
            defaultDialog.m1281o().m1317i(new a(this.f21598e));
            defaultDialog.m1296A(new b(this.f21599i, this.f21598e));
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(DefaultDialogPackager defaultDialogPackager) {
            m21256a(defaultDialogPackager);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.dns.DnsCustomServerDetailsFragment$t */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m34208d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5952t extends Lambda implements InterfaceC10177a<Links> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f21605e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5952t(String str) {
            super(0);
            this.f21605e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [D1.h, java.lang.Object] */
        @Override // p488t7.InterfaceC10177a
        public final Links invoke() {
            return DI.f41138a.m39276f(Reflection.m34216b(Links.class), this.f21605e);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.dns.DnsCustomServerDetailsFragment$u */
    /* JADX INFO: compiled from: FragmentExtensions.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "T", "Landroidx/lifecycle/ViewModelProvider$Factory;", "invoke", "()Landroidx/lifecycle/ViewModelProvider$Factory;", "v3/r", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5953u extends Lambda implements InterfaceC10177a<ViewModelProvider.Factory> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f21606e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5953u(String str) {
            super(0);
            this.f21606e = str;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final ViewModelProvider.Factory invoke() {
            return new ViewModelFactory(this.f21606e, false);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.dns.DnsCustomServerDetailsFragment$v */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/fragment/app/Fragment;", "invoke", "()Landroidx/fragment/app/Fragment;", "v3/n", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5954v extends Lambda implements InterfaceC10177a<Fragment> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Fragment f21607e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5954v(Fragment fragment) {
            super(0);
            this.f21607e = fragment;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final Fragment invoke() {
            return this.f21607e;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.dns.DnsCustomServerDetailsFragment$w */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/ViewModelStoreOwner;", "invoke", "()Landroidx/lifecycle/ViewModelStoreOwner;", "v3/o", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5955w extends Lambda implements InterfaceC10177a<ViewModelStoreOwner> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC10177a f21608e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5955w(InterfaceC10177a interfaceC10177a) {
            super(0);
            this.f21608e = interfaceC10177a;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final ViewModelStoreOwner invoke() {
            return (ViewModelStoreOwner) this.f21608e.invoke();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.dns.DnsCustomServerDetailsFragment$x */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/ViewModelStore;", "invoke", "()Landroidx/lifecycle/ViewModelStore;", "v3/p", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5956x extends Lambda implements InterfaceC10177a<ViewModelStore> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Lazy5 f21609e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5956x(Lazy5 lazy5) {
            super(0);
            this.f21609e = lazy5;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final ViewModelStore invoke() {
            return FragmentViewModelLazy.m40906viewModels$lambda1(this.f21609e).getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.dns.DnsCustomServerDetailsFragment$y */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/viewmodel/CreationExtras;", "invoke", "()Landroidx/lifecycle/viewmodel/CreationExtras;", "v3/q", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5957y extends Lambda implements InterfaceC10177a<CreationExtras> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC10177a f21610e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Lazy5 f21611i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5957y(InterfaceC10177a interfaceC10177a, Lazy5 lazy5) {
            super(0);
            this.f21610e = interfaceC10177a;
            this.f21611i = lazy5;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final CreationExtras invoke() {
            CreationExtras creationExtras;
            InterfaceC10177a interfaceC10177a = this.f21610e;
            if (interfaceC10177a != null && (creationExtras = (CreationExtras) interfaceC10177a.invoke()) != null) {
                return creationExtras;
            }
            ViewModelStoreOwner viewModelStoreOwnerM40906viewModels$lambda1 = FragmentViewModelLazy.m40906viewModels$lambda1(this.f21611i);
            HasDefaultViewModelProviderFactory hasDefaultViewModelProviderFactory = viewModelStoreOwnerM40906viewModels$lambda1 instanceof HasDefaultViewModelProviderFactory ? (HasDefaultViewModelProviderFactory) viewModelStoreOwnerM40906viewModels$lambda1 : null;
            return hasDefaultViewModelProviderFactory != null ? hasDefaultViewModelProviderFactory.getDefaultViewModelCreationExtras() : CreationExtras.Empty.INSTANCE;
        }
    }

    public DnsCustomServerDetailsFragment() {
        C5953u c5953u = new C5953u(null);
        Lazy5 lazy5M27661a = LazyJVM.m27661a(Lazy7.NONE, new C5955w(new C5954v(this)));
        this.vm = FragmentViewModelLazy.createViewModelLazy(this, Reflection.m34216b(DnsCustomServerDetailsViewModel.class), new C5956x(lazy5M27661a), new C5957y(null, lazy5M27661a), c5953u);
        DI di = DI.f41138a;
        this.links = LazyJVM.m27662b(new C5952t(null));
        this.softInputModeAssistant = new SoftInputModeAssistant(this);
    }

    /* JADX INFO: renamed from: K */
    private final Links m21237K() {
        return (Links) this.links.getValue();
    }

    /* JADX INFO: renamed from: T */
    public static final void m21238T(DnsCustomServerDetailsFragment this$0, int i10, ConstraintLayout screenContent, AnimationView preloader, View view) {
        Intrinsics3.m34267g(this$0, "this$0");
        Intrinsics3.m34267g(screenContent, "$screenContent");
        Intrinsics3.m34267g(preloader, "$preloader");
        DnsServer dnsServerM21242I = this$0.m21242I(i10);
        if (dnsServerM21242I == null) {
            return;
        }
        Animation.f32811a.m29572m(screenContent, preloader, this$0.new C5949q(dnsServerM21242I));
    }

    /* JADX INFO: renamed from: U */
    public static final void m21239U(DnsCustomServerDetailsFragment this$0, View view) {
        Intrinsics3.m34267g(this$0, "this$0");
        FragmentExtensions.m23999h(this$0);
    }

    /* JADX INFO: renamed from: W */
    public static final void m21240W(DnsCustomServerDetailsFragment this$0, DnsServer server, ConstraintLayout screenContent, AnimationView preloader, View view) {
        Intrinsics3.m34267g(this$0, "this$0");
        Intrinsics3.m34267g(server, "$server");
        Intrinsics3.m34267g(screenContent, "$screenContent");
        Intrinsics3.m34267g(preloader, "$preloader");
        DnsServer dnsServerM21242I = this$0.m21242I(server.getId());
        if (dnsServerM21242I == null) {
            return;
        }
        Animation.f32811a.m29572m(screenContent, preloader, this$0.new C5950r(dnsServerM21242I));
    }

    /* JADX INFO: renamed from: X */
    public static final void m21241X(DnsCustomServerDetailsFragment this$0, DnsServer server, View view) {
        Intrinsics3.m34267g(this$0, "this$0");
        Intrinsics3.m34267g(server, "$server");
        Intrinsics3.m34264d(view);
        this$0.m21253Y(server, view);
    }

    /* JADX INFO: renamed from: I */
    public final DnsServer m21242I(int serverId) {
        String strM21244L;
        ConstructLEIT constructLEIT;
        List<String> listM21245M;
        ConstructLEIT constructLEIT2;
        DnsServerType dnsServerTypeM21243J;
        ConstructLEIT constructLEIT3 = this.editTextNameInput;
        if (constructLEIT3 == null || (strM21244L = m21244L(constructLEIT3)) == null || (constructLEIT = this.editTextUpstreamsInput) == null || (listM21245M = m21245M(constructLEIT)) == null || (constructLEIT2 = this.editTextUpstreamsInput) == null || (dnsServerTypeM21243J = m21243J(listM21245M, constructLEIT2)) == null) {
            return null;
        }
        return new DnsServer(listM21245M, strM21244L, serverId, dnsServerTypeM21243J);
    }

    /* JADX INFO: renamed from: J */
    public final DnsServerType m21243J(List<String> list, ConstructLEIT constructLEIT) {
        DnsServerType dnsServerTypeM28736a = DnsUpstreamExtensions.m28736a(list);
        if (dnsServerTypeM28736a != null) {
            return dnsServerTypeM28736a;
        }
        constructLEIT.m24367y(C7996l.f29124Nu, 1);
        return null;
    }

    /* JADX INFO: renamed from: L */
    public final String m21244L(ConstructLEIT constructLEIT) {
        String strM24363u = constructLEIT.m24363u(new C5934b(constructLEIT, this));
        if (strM24363u == null) {
            return null;
        }
        if (StringsJVM.m8997y(strM24363u)) {
            constructLEIT.m24367y(C7996l.f29082Mu, 1);
            strM24363u = null;
        }
        return strM24363u;
    }

    /* JADX INFO: renamed from: M */
    public final List<String> m21245M(ConstructLEIT constructLEIT) {
        List listM39811e;
        String trimmedText = constructLEIT.getTrimmedText();
        if (trimmedText != null && (listM39811e = CharSequenceExtensions3.m39811e(trimmedText, "\n", false, 2, null)) != null) {
            ArrayList arrayList = new ArrayList(Iterables2.m28635x(listM39811e, 10));
            Iterator it = listM39811e.iterator();
            while (it.hasNext()) {
                arrayList.add(StringExtensions3.m39839c((String) it.next(), "://"));
            }
            List<String> list = (List) CollectionExtensions.m39815b(arrayList);
            if (list != null) {
                return list;
            }
        }
        constructLEIT.m24367y(C7996l.f29082Mu, 1);
        return null;
    }

    /* JADX INFO: renamed from: N */
    public final DnsCustomServerDetailsViewModel m21246N() {
        return (DnsCustomServerDetailsViewModel) this.vm.getValue();
    }

    /* JADX INFO: renamed from: O */
    public final void m21247O() {
        ConstraintLayout constraintLayout;
        AnimationView animationView = this.preloader;
        if (animationView == null || (constraintLayout = this.screenContent) == null) {
            return;
        }
        ConstructLEIT constructLEIT = this.editTextUpstreamsInput;
        if (constructLEIT != null) {
            constructLEIT.m24367y(C7996l.f29040Lu, 1);
        }
        Animation.m29563p(Animation.f32811a, animationView, constraintLayout, null, 4, null);
    }

    /* JADX INFO: renamed from: P */
    public final void m21248P(int id) {
        m21246N().m7526j(id);
        FragmentExtensions.m23999h(this);
    }

    /* JADX INFO: renamed from: Q */
    public final void m21249Q(View view, OptionalHolder<DnsCustomServerDetailsViewModel.b> optionalHolder) {
        if (this.transitiveWarningHandler != null) {
            return;
        }
        Bundle arguments = getArguments();
        Integer numValueOf = arguments != null ? Integer.valueOf(arguments.getInt("server_id")) : null;
        Bundle arguments2 = getArguments();
        String string = arguments2 != null ? arguments2.getString("server_name") : null;
        Bundle arguments3 = getArguments();
        String string2 = arguments3 != null ? arguments3.getString("server_upstream") : null;
        C5937e c5937e = new C5937e();
        C5938f c5938f = new C5938f(view);
        Context context = view.getContext();
        Intrinsics3.m34266f(context, "getContext(...)");
        int i10 = C7996l.f30455t5;
        TransitiveWarningBundle transitiveWarningBundle = new TransitiveWarningBundle((CharSequence) (i10 == 0 ? null : HtmlCompat.fromHtml(context.getString(i10, Arrays.copyOf(new Object[0], 0)), 63)), view.getContext().getText(C7996l.f30326q5), (InterfaceC10177a) new C5940h(numValueOf, string, string2), (InterfaceC10177a) new C5941i(), (InterfaceC10177a) new C5942j(optionalHolder), (InterfaceC10177a) null, (InterfaceC10177a) null, 0, false, 0, 992, (DefaultConstructorMarker) null);
        Context context2 = view.getContext();
        Intrinsics3.m34266f(context2, "getContext(...)");
        int i11 = C7996l.f30025j5;
        TransitiveWarningBundle transitiveWarningBundle2 = new TransitiveWarningBundle((CharSequence) (i11 == 0 ? null : HtmlCompat.fromHtml(context2.getString(i11, Arrays.copyOf(new Object[0], 0)), 63)), view.getContext().getText(C7996l.f30326q5), (InterfaceC10177a) new C5943k(numValueOf, string, string2), (InterfaceC10177a) new C5944l(), (InterfaceC10177a) new C5945m(optionalHolder), (InterfaceC10177a) null, (InterfaceC10177a) null, 0, false, 0, 992, (DefaultConstructorMarker) null);
        Context context3 = view.getContext();
        Intrinsics3.m34266f(context3, "getContext(...)");
        int i12 = C7996l.f30498u5;
        TransitiveWarningBundle transitiveWarningBundle3 = new TransitiveWarningBundle((CharSequence) (i12 == 0 ? null : HtmlCompat.fromHtml(context3.getString(i12, Arrays.copyOf(new Object[0], 0)), 63)), view.getContext().getText(C7996l.f30369r5), (InterfaceC10177a) c5937e, (InterfaceC10177a) c5937e, (InterfaceC10177a) new C5946n(optionalHolder), (InterfaceC10177a) null, (InterfaceC10177a) null, 0, false, 0, 992, (DefaultConstructorMarker) null);
        Context context4 = view.getContext();
        Intrinsics3.m34266f(context4, "getContext(...)");
        int i13 = C7996l.f30068k5;
        TransitiveWarningBundle transitiveWarningBundle4 = new TransitiveWarningBundle((CharSequence) (i13 == 0 ? null : HtmlCompat.fromHtml(context4.getString(i13, Arrays.copyOf(new Object[0], 0)), 63)), view.getContext().getText(C7996l.f30369r5), (InterfaceC10177a) c5937e, (InterfaceC10177a) c5937e, (InterfaceC10177a) new C5947o(optionalHolder), (InterfaceC10177a) null, (InterfaceC10177a) null, 0, false, 0, 992, (DefaultConstructorMarker) null);
        Context context5 = view.getContext();
        Intrinsics3.m34266f(context5, "getContext(...)");
        int i14 = C7996l.f30541v5;
        TransitiveWarningBundle transitiveWarningBundle5 = new TransitiveWarningBundle((CharSequence) (i14 == 0 ? null : HtmlCompat.fromHtml(context5.getString(i14, Arrays.copyOf(new Object[0], 0)), 63)), view.getContext().getText(C7996l.f30412s5), (InterfaceC10177a) c5938f, (InterfaceC10177a) c5938f, (InterfaceC10177a) new C5948p(optionalHolder), (InterfaceC10177a) null, (InterfaceC10177a) null, 0, false, 0, 992, (DefaultConstructorMarker) null);
        Context context6 = view.getContext();
        Intrinsics3.m34266f(context6, "getContext(...)");
        int i15 = C7996l.f30111l5;
        this.transitiveWarningHandler = new TransitiveWarningHandler(view, Collections4.m28627p(transitiveWarningBundle, transitiveWarningBundle2, transitiveWarningBundle3, transitiveWarningBundle4, transitiveWarningBundle5, new TransitiveWarningBundle((CharSequence) (i15 == 0 ? null : HtmlCompat.fromHtml(context6.getString(i15, Arrays.copyOf(new Object[0], 0)), 63)), view.getContext().getText(C7996l.f30412s5), (InterfaceC10177a) c5938f, (InterfaceC10177a) c5938f, (InterfaceC10177a) new C5939g(optionalHolder), (InterfaceC10177a) null, (InterfaceC10177a) null, 0, false, 0, 992, (DefaultConstructorMarker) null)));
    }

    /* JADX INFO: renamed from: R */
    public final void m21250R(DnsCustomServerDetailsViewModel.b configuration) {
        Intrinsics3.m34267g(configuration, "configuration");
        TransitiveWarningHandler transitiveWarningHandler = this.transitiveWarningHandler;
        if (transitiveWarningHandler != null) {
            transitiveWarningHandler.m105c();
        }
        if (configuration instanceof DnsCustomServerDetailsViewModel.b.a) {
            DnsCustomServerDetailsViewModel.b.a aVar = (DnsCustomServerDetailsViewModel.b.a) configuration;
            m21251S(aVar.getServerId(), aVar.getServerName(), aVar.m7534f());
        } else if (configuration instanceof DnsCustomServerDetailsViewModel.b.C10952b) {
            m21252V(((DnsCustomServerDetailsViewModel.b.C10952b) configuration).getServer());
        } else if (configuration instanceof DnsCustomServerDetailsViewModel.b.c) {
            m21247O();
        } else if (configuration instanceof DnsCustomServerDetailsViewModel.b.d) {
            FragmentExtensions.m23999h(this);
        }
    }

    /* JADX INFO: renamed from: S */
    public final void m21251S(final int serverId, String serverName, List<String> upstreams) {
        final AnimationView animationView;
        final ConstraintLayout constraintLayout;
        ConstructLEIT constructLEIT;
        ConstructLEIT constructLEIT2;
        FragmentActivity activity = getActivity();
        if (activity == null || (animationView = this.preloader) == null || (constraintLayout = this.screenContent) == null) {
            return;
        }
        TextView textView = this.title;
        if (textView != null) {
            textView.setText(C7996l.f30240o5);
        }
        TextView textView2 = this.knownDnsProviders;
        if (textView2 != null) {
            textView2.setVisibility(0);
            int i10 = C7996l.f30154m5;
            Spanned spannedFromHtml = i10 == 0 ? null : HtmlCompat.fromHtml(activity.getString(i10, Arrays.copyOf(new Object[]{m21237K().mo1615E()}, 1)), 63);
            textView2.setText(spannedFromHtml != null ? CharSequenceExtensions.m16438a(spannedFromHtml) : null);
            textView2.setMovementMethod(LinkMovementMethod.getInstance());
        }
        Button button = this.saveButton;
        if (button != null) {
            button.setText(C7996l.f30197n5);
            button.setOnClickListener(new View.OnClickListener() { // from class: h2.g
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    DnsCustomServerDetailsFragment.m21238T(this.f32696e, serverId, constraintLayout, animationView, view);
                }
            });
        }
        if (serverName != null && (constructLEIT2 = this.editTextNameInput) != null) {
            constructLEIT2.setText(serverName);
        }
        if (upstreams != null && (constructLEIT = this.editTextUpstreamsInput) != null) {
            constructLEIT.setText(_Collections.m28223u0(upstreams, "\n", null, null, 0, null, null, 62, null));
        }
        Button button2 = this.cancelButton;
        if (button2 != null) {
            button2.setVisibility(0);
            button2.setOnClickListener(new View.OnClickListener() { // from class: h2.h
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    DnsCustomServerDetailsFragment.m21239U(this.f32700e, view);
                }
            });
        }
        Button button3 = this.removeButton;
        if (button3 != null) {
            button3.setVisibility(4);
            button3.setEnabled(false);
        }
        Animation.m29563p(Animation.f32811a, animationView, constraintLayout, null, 4, null);
    }

    /* JADX INFO: renamed from: V */
    public final void m21252V(final DnsServer server) {
        final ConstraintLayout constraintLayout;
        String trimmedText;
        String strM28223u0;
        String trimmedText2;
        final AnimationView animationView = this.preloader;
        if (animationView == null || (constraintLayout = this.screenContent) == null) {
            return;
        }
        TextView textView = this.title;
        if (textView != null) {
            textView.setText(server.getName());
        }
        TextView textView2 = this.knownDnsProviders;
        if (textView2 != null) {
            textView2.setVisibility(8);
        }
        ConstructLEIT constructLEIT = this.editTextNameInput;
        if (constructLEIT != null && ((trimmedText2 = constructLEIT.getTrimmedText()) == null || trimmedText2.length() == 0)) {
            constructLEIT.setText(server.getName());
        }
        ConstructLEIT constructLEIT2 = this.editTextUpstreamsInput;
        if (constructLEIT2 != null && ((trimmedText = constructLEIT2.getTrimmedText()) == null || trimmedText.length() == 0)) {
            List<String> listM6263d = server.m6263d();
            if (listM6263d == null || (strM28223u0 = _Collections.m28223u0(listM6263d, "\n", null, null, 0, null, null, 62, null)) == null) {
                strM28223u0 = "";
            }
            constructLEIT2.setText(strM28223u0);
        }
        Button button = this.saveButton;
        if (button != null) {
            button.setText(C7996l.f30283p5);
            button.setOnClickListener(new View.OnClickListener() { // from class: h2.i
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    DnsCustomServerDetailsFragment.m21240W(this.f32701e, server, constraintLayout, animationView, view);
                }
            });
        }
        Button button2 = this.cancelButton;
        if (button2 != null) {
            button2.setVisibility(4);
            button2.setEnabled(false);
        }
        Button button3 = this.removeButton;
        if (button3 != null) {
            button3.setVisibility(0);
            button3.setOnClickListener(new View.OnClickListener() { // from class: h2.j
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    DnsCustomServerDetailsFragment.m21241X(this.f32705e, server, view);
                }
            });
        }
        Animation.m29563p(Animation.f32811a, animationView, constraintLayout, null, 4, null);
    }

    /* JADX INFO: renamed from: Y */
    public final void m21253Y(DnsServer server, View sourceView) {
        FragmentActivity activity = getActivity();
        if (activity == null) {
            return;
        }
        DefaultDialogPackager2.m1302b(activity, "Remove Dns server", null, sourceView, new C5951s(server, this), 4, null);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics3.m34267g(inflater, "inflater");
        return inflater.inflate(C7991g.f28463y0, container, false);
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
    public void onPause() {
        super.onPause();
        this.softInputModeAssistant.m29079p();
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        Bundle arguments = getArguments();
        Integer numValueOf = arguments != null ? Integer.valueOf(arguments.getInt("server_id")) : null;
        Bundle arguments2 = getArguments();
        String string = arguments2 != null ? arguments2.getString("server_name") : null;
        Bundle arguments3 = getArguments();
        m21246N().m7524g(numValueOf, string, arguments3 != null ? arguments3.getString("server_upstream") : null);
        this.softInputModeAssistant.m29074k();
    }

    @Override // p152P1.BackButtonTelemetryTrackingFragment, com.adguard.android.p298ui.fragment.BackButtonFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics3.m34267g(view, "view");
        super.onViewCreated(view, savedInstanceState);
        SoftInputModeAssistant.m29068r(this.softInputModeAssistant, null, 1, null);
        this.preloader = (AnimationView) view.findViewById(C7990f.f28076u7);
        this.screenContent = (ConstraintLayout) view.findViewById(C7990f.f28099w8);
        this.title = (TextView) view.findViewById(C7990f.f28133z9);
        this.editTextNameInput = (ConstructLEIT) view.findViewById(C7990f.f27657I8);
        this.editTextUpstreamsInput = (ConstructLEIT) view.findViewById(C7990f.f27668J8);
        this.saveButton = (Button) view.findViewById(C7990f.f27746Q9);
        this.cancelButton = (Button) view.findViewById(C7990f.f27672K1);
        this.removeButton = (Button) view.findViewById(C7990f.f27890d8);
        this.knownDnsProviders = (TextView) view.findViewById(C7990f.f27987m6);
        RealTimeLiveData<OptionalHolder<DnsCustomServerDetailsViewModel.b>> realTimeLiveDataM7523e = m21246N().m7523e();
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics3.m34266f(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        realTimeLiveDataM7523e.observe(viewLifecycleOwner, new C5936d(new C5935c(view)));
    }
}
