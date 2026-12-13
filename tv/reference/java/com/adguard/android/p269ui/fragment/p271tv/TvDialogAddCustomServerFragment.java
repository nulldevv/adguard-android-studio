package com.adguard.android.p269ui.fragment.p271tv;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.os.Bundle2;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentViewModelLazy;
import androidx.p516lifecycle.HasDefaultViewModelProviderFactory;
import androidx.p516lifecycle.LifecycleOwner;
import androidx.p516lifecycle.Observer;
import androidx.p516lifecycle.ViewModelProvider;
import androidx.p516lifecycle.ViewModelStore;
import androidx.p516lifecycle.ViewModelStoreOwner;
import androidx.p516lifecycle.viewmodel.CreationExtras;
import com.adguard.android.p269ui.fragment.p271tv.TvDialogAddCustomServerFragment;
import com.adguard.mobile.multikit.common.p274ui.extension.EditTextExtensions;
import com.adguard.mobile.multikit.common.p274ui.extension.FragmentExtensions;
import com.adguard.mobile.multikit.common.p274ui.view.AnimationView;
import com.adguard.mobile.multikit.common.p274ui.view.ConstructEditText;
import com.adguard.mobile.multikit.common.p274ui.view.construct.ConstructLEIT;
import com.adguard.mobile.multikit.common.p274ui.view.construct.p276tv.TVConstructLEIT;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p003A2.CharSequenceExtensions;
import p003A2.CollectionExtensions;
import p003A2.StringExtensions;
import p016B6.InterfaceC0107a;
import p058G3.TvDialogFragment;
import p102L2.DnsServerType;
import p175T3.ConstructLEITExtensions;
import p175T3.RequestFocusExtensions;
import p197V7.StringsJVM;
import p202W3.NavigationFragment;
import p251b2.TvDialogAddCustomServerViewModel;
import p263c4.RealTimeLiveData;
import p284d4.Animation;
import p289e.C5310e;
import p289e.C5311f;
import p289e.C5315j;
import p304f4.TvSoftInputModeAssistant;
import p309g.DnsUpstreamExtensions;
import p376m6.Lazy5;
import p376m6.Lazy7;
import p376m6.LazyJVM;
import p376m6.Tuples;
import p376m6.Tuples3;
import p376m6.Unit;
import p386n6.Iterables2;
import p492y2.ViewModelFactory;
import p494y4.OptionalHolder;
import p522kotlin.Function;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.FunctionAdapter;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;
import p522kotlin.jvm.internal.Reflection;

/* JADX INFO: compiled from: TvDialogAddCustomServerFragment.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000\u008e\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 N2\u00020\u0001:\u0001OB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J-\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ!\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0011\u0010\u0012\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0018\u0010\u0003J\u0017\u0010\u001b\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001d\u0010\u0003J\u000f\u0010\u001e\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001e\u0010\u0003J\u0017\u0010 \u001a\u00020\u00042\u0006\u0010\u001f\u001a\u00020\nH\u0002¢\u0006\u0004\b \u0010!J\u0015\u0010$\u001a\u0004\u0018\u00010#*\u00020\"H\u0002¢\u0006\u0004\b$\u0010%J\u001b\u0010'\u001a\n\u0012\u0004\u0012\u00020#\u0018\u00010&*\u00020\"H\u0002¢\u0006\u0004\b'\u0010(J#\u0010,\u001a\u0004\u0018\u00010+*\b\u0012\u0004\u0012\u00020#0&2\u0006\u0010*\u001a\u00020)H\u0002¢\u0006\u0004\b,\u0010-R\u001b\u00103\u001a\u00020.8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b1\u00102R\u0014\u00107\u001a\u0002048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u00106R\u0018\u0010;\u001a\u0004\u0018\u0001088\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u0010:R\u0018\u0010>\u001a\u0004\u0018\u00010<8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010=R\u0018\u0010B\u001a\u0004\u0018\u00010?8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b@\u0010AR\u0018\u0010E\u001a\u0004\u0018\u00010\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bC\u0010DR\u0018\u0010G\u001a\u0004\u0018\u00010\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bF\u0010DR\u0018\u0010K\u001a\u0004\u0018\u00010H8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bI\u0010JR\u0018\u0010M\u001a\u0004\u0018\u00010H8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bL\u0010J¨\u0006P"}, m19802d2 = {"Lcom/adguard/android/ui/fragment/tv/TvDialogAddCustomServerFragment;", "LG3/b;", "<init>", "()V", "Lm6/E;", "J", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "m", "()Landroid/view/View;", "Lb2/h$a;", "result", "D", "(Lb2/h$a;)V", "G", "Lb2/h$a$a;", "configuration", "E", "(Lb2/h$a$a;)V", "F", "I", "bundle", "H", "(Landroid/os/Bundle;)V", "Lcom/adguard/mobile/multikit/common/ui/view/construct/tv/TVConstructLEIT;", "", "A", "(Lcom/adguard/mobile/multikit/common/ui/view/construct/tv/TVConstructLEIT;)Ljava/lang/String;", "", "B", "(Lcom/adguard/mobile/multikit/common/ui/view/construct/tv/TVConstructLEIT;)Ljava/util/List;", "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;", "input", "LL2/c;", "z", "(Ljava/util/List;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;)LL2/c;", "Lb2/h;", "j", "Lm6/g;", "C", "()Lb2/h;", "vm", "Lf4/e;", "k", "Lf4/e;", "softInputAssistant", "Landroid/widget/TextView;", "l", "Landroid/widget/TextView;", "title", "Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;", "Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;", "preloader", "Landroidx/constraintlayout/widget/ConstraintLayout;", "n", "Landroidx/constraintlayout/widget/ConstraintLayout;", "screenContent", "o", "Lcom/adguard/mobile/multikit/common/ui/view/construct/tv/TVConstructLEIT;", "editName", "p", "editAddress", "Landroid/widget/Button;", "q", "Landroid/widget/Button;", "submitButton", "r", "providersButton", "s", "a", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class TvDialogAddCustomServerFragment extends TvDialogFragment {

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final Lazy5 vm;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public final TvSoftInputModeAssistant softInputAssistant;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public TextView title;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public AnimationView preloader;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public ConstraintLayout screenContent;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public TVConstructLEIT editName;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    public TVConstructLEIT editAddress;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    public Button submitButton;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    public Button providersButton;

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.TvDialogAddCustomServerFragment$b */
    /* JADX INFO: compiled from: TvDialogAddCustomServerFragment.kt */
    @Metadata(m19801d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m19802d2 = {"Ly4/b;", "Lb2/h$a;", "configurationHolder", "Lm6/E;", "a", "(Ly4/b;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C3800b extends Lambda implements Function1<OptionalHolder<TvDialogAddCustomServerViewModel.a>, Unit> {
        public C3800b() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m11231a(OptionalHolder<TvDialogAddCustomServerViewModel.a> configurationHolder) {
            Intrinsics.m19859f(configurationHolder, "configurationHolder");
            TvDialogAddCustomServerViewModel.a aVarM26196a = configurationHolder.m26196a();
            if (aVarM26196a == null) {
                return;
            }
            TvDialogAddCustomServerFragment.this.m11224D(aVarM26196a);
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(OptionalHolder<TvDialogAddCustomServerViewModel.a> optionalHolder) {
            m11231a(optionalHolder);
            return Unit.f18551a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.TvDialogAddCustomServerFragment$c */
    /* JADX INFO: compiled from: TvDialogAddCustomServerFragment.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public static final class C3801c implements Observer, FunctionAdapter {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Function1 f9865a;

        public C3801c(Function1 function) {
            Intrinsics.m19859f(function, "function");
            this.f9865a = function;
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof Observer) && (obj instanceof FunctionAdapter)) {
                return Intrinsics.m19854a(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // p522kotlin.jvm.internal.FunctionAdapter
        public final Function<?> getFunctionDelegate() {
            return this.f9865a;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        @Override // androidx.p516lifecycle.Observer
        public final /* synthetic */ void onChanged(Object obj) {
            this.f9865a.invoke(obj);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.TvDialogAddCustomServerFragment$d */
    /* JADX INFO: compiled from: TvDialogAddCustomServerFragment.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C3802d extends Lambda implements InterfaceC0107a<Unit> {
        public C3802d() {
            super(0);
        }

        @Override // p016B6.InterfaceC0107a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            ConstructEditText editTextView;
            TVConstructLEIT tVConstructLEIT = TvDialogAddCustomServerFragment.this.editAddress;
            if (tVConstructLEIT == null || (editTextView = tVConstructLEIT.getEditTextView()) == null) {
                return;
            }
            editTextView.requestFocus();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.TvDialogAddCustomServerFragment$e */
    /* JADX INFO: compiled from: TvDialogAddCustomServerFragment.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C3803e extends Lambda implements InterfaceC0107a<Unit> {
        public C3803e() {
            super(0);
        }

        @Override // p016B6.InterfaceC0107a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            ConstructEditText editTextView;
            ConstructEditText editTextView2;
            TVConstructLEIT tVConstructLEIT = TvDialogAddCustomServerFragment.this.editName;
            if (tVConstructLEIT != null && (editTextView2 = tVConstructLEIT.getEditTextView()) != null) {
                EditTextExtensions.m12044a(editTextView2);
            }
            TVConstructLEIT tVConstructLEIT2 = TvDialogAddCustomServerFragment.this.editName;
            if (tVConstructLEIT2 == null || (editTextView = tVConstructLEIT2.getEditTextView()) == null) {
                return;
            }
            editTextView.requestFocus();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.TvDialogAddCustomServerFragment$f */
    /* JADX INFO: compiled from: TvDialogAddCustomServerFragment.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C3804f extends Lambda implements InterfaceC0107a<Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ TVConstructLEIT f9868e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3804f(TVConstructLEIT tVConstructLEIT) {
            super(0);
            this.f9868e = tVConstructLEIT;
        }

        @Override // p016B6.InterfaceC0107a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            ConstructEditText editTextView = this.f9868e.getEditTextView();
            if (editTextView != null) {
                EditTextExtensions.m12044a(editTextView);
            }
            ConstructEditText editTextView2 = this.f9868e.getEditTextView();
            if (editTextView2 != null) {
                editTextView2.requestFocus();
            }
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.TvDialogAddCustomServerFragment$g */
    /* JADX INFO: compiled from: TvDialogAddCustomServerFragment.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C3805g extends Lambda implements InterfaceC0107a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ String f9870i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ List<String> f9871j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ DnsServerType f9872k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3805g(String str, List<String> list, DnsServerType dnsServerType) {
            super(0);
            this.f9870i = str;
            this.f9871j = list;
            this.f9872k = dnsServerType;
        }

        @Override // p016B6.InterfaceC0107a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            TvDialogAddCustomServerFragment.this.m11223C().m9793d(this.f9870i, this.f9871j, this.f9872k);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.TvDialogAddCustomServerFragment$h */
    /* JADX INFO: compiled from: FragmentExtensions.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Landroidx/lifecycle/ViewModel;", "T", "Landroidx/lifecycle/ViewModelProvider$Factory;", "invoke", "()Landroidx/lifecycle/ViewModelProvider$Factory;", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C3806h extends Lambda implements InterfaceC0107a<ViewModelProvider.Factory> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f9873e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3806h(String str) {
            super(0);
            this.f9873e = str;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p016B6.InterfaceC0107a
        public final ViewModelProvider.Factory invoke() {
            return new ViewModelFactory(this.f9873e, false);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.TvDialogAddCustomServerFragment$i */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/fragment/app/Fragment;", "invoke", "()Landroidx/fragment/app/Fragment;", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C3807i extends Lambda implements InterfaceC0107a<Fragment> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Fragment f9874e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3807i(Fragment fragment) {
            super(0);
            this.f9874e = fragment;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p016B6.InterfaceC0107a
        public final Fragment invoke() {
            return this.f9874e;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.TvDialogAddCustomServerFragment$j */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/ViewModelStoreOwner;", "invoke", "()Landroidx/lifecycle/ViewModelStoreOwner;", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C3808j extends Lambda implements InterfaceC0107a<ViewModelStoreOwner> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC0107a f9875e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3808j(InterfaceC0107a interfaceC0107a) {
            super(0);
            this.f9875e = interfaceC0107a;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p016B6.InterfaceC0107a
        public final ViewModelStoreOwner invoke() {
            return (ViewModelStoreOwner) this.f9875e.invoke();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.TvDialogAddCustomServerFragment$k */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/ViewModelStore;", "invoke", "()Landroidx/lifecycle/ViewModelStore;", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C3809k extends Lambda implements InterfaceC0107a<ViewModelStore> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Lazy5 f9876e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3809k(Lazy5 lazy5) {
            super(0);
            this.f9876e = lazy5;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p016B6.InterfaceC0107a
        public final ViewModelStore invoke() {
            return FragmentViewModelLazy.m26431viewModels$lambda1(this.f9876e).getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.TvDialogAddCustomServerFragment$l */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/viewmodel/CreationExtras;", "invoke", "()Landroidx/lifecycle/viewmodel/CreationExtras;", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C3810l extends Lambda implements InterfaceC0107a<CreationExtras> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC0107a f9877e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Lazy5 f9878i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3810l(InterfaceC0107a interfaceC0107a, Lazy5 lazy5) {
            super(0);
            this.f9877e = interfaceC0107a;
            this.f9878i = lazy5;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p016B6.InterfaceC0107a
        public final CreationExtras invoke() {
            CreationExtras creationExtras;
            InterfaceC0107a interfaceC0107a = this.f9877e;
            if (interfaceC0107a != null && (creationExtras = (CreationExtras) interfaceC0107a.invoke()) != null) {
                return creationExtras;
            }
            ViewModelStoreOwner viewModelStoreOwnerM26431viewModels$lambda1 = FragmentViewModelLazy.m26431viewModels$lambda1(this.f9878i);
            HasDefaultViewModelProviderFactory hasDefaultViewModelProviderFactory = viewModelStoreOwnerM26431viewModels$lambda1 instanceof HasDefaultViewModelProviderFactory ? (HasDefaultViewModelProviderFactory) viewModelStoreOwnerM26431viewModels$lambda1 : null;
            return hasDefaultViewModelProviderFactory != null ? hasDefaultViewModelProviderFactory.getDefaultViewModelCreationExtras() : CreationExtras.Empty.INSTANCE;
        }
    }

    public TvDialogAddCustomServerFragment() {
        C3806h c3806h = new C3806h(null);
        Lazy5 lazy5M21606b = LazyJVM.m21606b(Lazy7.NONE, new C3808j(new C3807i(this)));
        this.vm = FragmentViewModelLazy.createViewModelLazy(this, Reflection.m19809b(TvDialogAddCustomServerViewModel.class), new C3809k(lazy5M21606b), new C3810l(null, lazy5M21606b), c3806h);
        this.softInputAssistant = new TvSoftInputModeAssistant(this);
    }

    /* JADX INFO: renamed from: J */
    private final void m11208J() {
        final ConstraintLayout constraintLayout;
        ConstructEditText editTextView;
        final AnimationView animationView = this.preloader;
        if (animationView == null || (constraintLayout = this.screenContent) == null) {
            return;
        }
        TextView textView = this.title;
        if (textView != null) {
            textView.setText(C5315j.f12654Y2);
        }
        TVConstructLEIT tVConstructLEIT = this.editName;
        if (tVConstructLEIT != null) {
            if (m11223C().getSavedInstanceState() == null && (editTextView = tVConstructLEIT.getEditTextView()) != null) {
                RequestFocusExtensions.m6323e(editTextView, 0L, false, 3, null);
                Unit unit = Unit.f18551a;
            }
            ConstructLEITExtensions.m6308a(tVConstructLEIT, new C3802d());
            tVConstructLEIT.setEndIconClickListener(new C3803e());
        }
        TVConstructLEIT tVConstructLEIT2 = this.editAddress;
        if (tVConstructLEIT2 != null) {
            tVConstructLEIT2.setEndIconClickListener(new C3804f(tVConstructLEIT2));
            View viewFindViewById = tVConstructLEIT2.findViewById(C5310e.f12376v0);
            ConstructEditText editTextView2 = tVConstructLEIT2.getEditTextView();
            if (editTextView2 != null) {
                editTextView2.setNextFocusRightId(viewFindViewById.getId());
            }
            if (viewFindViewById != null) {
                viewFindViewById.setNextFocusLeftId(tVConstructLEIT2.getEditTextViewId());
            }
            Button button = this.submitButton;
            if (button != null) {
                int id = button.getId();
                ConstructEditText editTextView3 = tVConstructLEIT2.getEditTextView();
                if (editTextView3 != null) {
                    editTextView3.setNextFocusDownId(id);
                }
                if (viewFindViewById != null) {
                    viewFindViewById.setNextFocusDownId(id);
                }
            }
        }
        Button button2 = this.providersButton;
        if (button2 != null) {
            button2.setOnClickListener(new View.OnClickListener() { // from class: G1.i
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    TvDialogAddCustomServerFragment.m11211M(this.f1412e, view);
                }
            });
            button2.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: G1.j
                @Override // android.view.View.OnFocusChangeListener
                public final void onFocusChange(View view, boolean z9) {
                    TvDialogAddCustomServerFragment.m11212N(this.f1413e, view, z9);
                }
            });
        }
        Button button3 = this.submitButton;
        if (button3 != null) {
            button3.setOnClickListener(new View.OnClickListener() { // from class: G1.k
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    TvDialogAddCustomServerFragment.m11210L(this.f1414e, constraintLayout, animationView, view);
                }
            });
            button3.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: G1.l
                @Override // android.view.View.OnFocusChangeListener
                public final void onFocusChange(View view, boolean z9) {
                    TvDialogAddCustomServerFragment.m11209K(this.f1417e, view, z9);
                }
            });
        }
        Bundle savedInstanceState = m11223C().getSavedInstanceState();
        if (savedInstanceState != null) {
            m11228H(savedInstanceState);
            Button button4 = this.providersButton;
            if (button4 != null) {
                button4.requestFocus();
            }
        }
        Animation.m14339o(Animation.f12118a, animationView, constraintLayout, null, 4, null);
    }

    /* JADX INFO: renamed from: K */
    public static final void m11209K(TvDialogAddCustomServerFragment this$0, View view, boolean z9) {
        Intrinsics.m19859f(this$0, "this$0");
        if (z9) {
            FragmentExtensions.m12052g(this$0);
        }
    }

    /* JADX INFO: renamed from: L */
    public static final void m11210L(TvDialogAddCustomServerFragment this$0, ConstraintLayout screenContent, AnimationView preloader, View view) {
        String strM11221A;
        TVConstructLEIT tVConstructLEIT;
        List<String> listM11222B;
        TVConstructLEIT tVConstructLEIT2;
        DnsServerType dnsServerTypeM11230z;
        Intrinsics.m19859f(this$0, "this$0");
        Intrinsics.m19859f(screenContent, "$screenContent");
        Intrinsics.m19859f(preloader, "$preloader");
        TVConstructLEIT tVConstructLEIT3 = this$0.editName;
        if (tVConstructLEIT3 == null || (strM11221A = this$0.m11221A(tVConstructLEIT3)) == null || (tVConstructLEIT = this$0.editAddress) == null || (listM11222B = this$0.m11222B(tVConstructLEIT)) == null || (tVConstructLEIT2 = this$0.editAddress) == null || (dnsServerTypeM11230z = this$0.m11230z(listM11222B, tVConstructLEIT2)) == null) {
            return;
        }
        Animation.f12118a.m14347m(screenContent, preloader, this$0.new C3805g(strM11221A, listM11222B, dnsServerTypeM11230z));
    }

    /* JADX INFO: renamed from: M */
    public static final void m11211M(TvDialogAddCustomServerFragment this$0, View view) {
        Intrinsics.m19859f(this$0, "this$0");
        this$0.m11227G();
    }

    /* JADX INFO: renamed from: N */
    public static final void m11212N(TvDialogAddCustomServerFragment this$0, View view, boolean z9) {
        Intrinsics.m19859f(this$0, "this$0");
        if (z9) {
            FragmentExtensions.m12052g(this$0);
        }
    }

    /* JADX INFO: renamed from: A */
    public final String m11221A(TVConstructLEIT tVConstructLEIT) {
        String trimmedText = tVConstructLEIT.getTrimmedText();
        if (trimmedText == null) {
            return null;
        }
        if (StringsJVM.m7143y(trimmedText)) {
            tVConstructLEIT.m12271o(C5315j.f12677c3, 1);
            TVConstructLEIT tVConstructLEIT2 = this.editName;
            if (tVConstructLEIT2 != null) {
                tVConstructLEIT2.requestFocus();
            }
            trimmedText = null;
        }
        return trimmedText;
    }

    /* JADX INFO: renamed from: B */
    public final List<String> m11222B(TVConstructLEIT tVConstructLEIT) {
        List listM82e;
        String trimmedText = tVConstructLEIT.getTrimmedText();
        if (trimmedText != null && (listM82e = CharSequenceExtensions.m82e(trimmedText, "\n", false, 2, null)) != null) {
            ArrayList arrayList = new ArrayList(Iterables2.m22336x(listM82e, 10));
            Iterator it = listM82e.iterator();
            while (it.hasNext()) {
                arrayList.add(StringExtensions.m108c((String) it.next(), "://"));
            }
            List<String> list = (List) CollectionExtensions.m86b(arrayList);
            if (list != null) {
                return list;
            }
        }
        tVConstructLEIT.m12271o(C5315j.f12677c3, 1);
        TVConstructLEIT tVConstructLEIT2 = this.editAddress;
        if (tVConstructLEIT2 == null) {
            return null;
        }
        tVConstructLEIT2.requestFocus();
        return null;
    }

    /* JADX INFO: renamed from: C */
    public final TvDialogAddCustomServerViewModel m11223C() {
        return (TvDialogAddCustomServerViewModel) this.vm.getValue();
    }

    /* JADX INFO: renamed from: D */
    public final void m11224D(TvDialogAddCustomServerViewModel.a result) {
        if (result instanceof TvDialogAddCustomServerViewModel.a.AbstractC7758a) {
            m11225E((TvDialogAddCustomServerViewModel.a.AbstractC7758a) result);
        } else if (result instanceof TvDialogAddCustomServerViewModel.a.b) {
            m11226F();
        }
    }

    /* JADX INFO: renamed from: E */
    public final void m11225E(TvDialogAddCustomServerViewModel.a.AbstractC7758a configuration) {
        ConstraintLayout constraintLayout;
        AnimationView animationView = this.preloader;
        if (animationView == null || (constraintLayout = this.screenContent) == null) {
            return;
        }
        if (configuration instanceof TvDialogAddCustomServerViewModel.a.AbstractC7758a.b) {
            TVConstructLEIT tVConstructLEIT = this.editAddress;
            if (tVConstructLEIT != null) {
                tVConstructLEIT.m12271o(C5315j.f12683d3, 1);
            }
            TVConstructLEIT tVConstructLEIT2 = this.editAddress;
            if (tVConstructLEIT2 != null) {
                tVConstructLEIT2.requestFocus();
            }
        } else if (configuration instanceof TvDialogAddCustomServerViewModel.a.AbstractC7758a.C7759a) {
            TVConstructLEIT tVConstructLEIT3 = this.editName;
            if (tVConstructLEIT3 != null) {
                tVConstructLEIT3.m12271o(C5315j.f12671b3, 1);
            }
            TVConstructLEIT tVConstructLEIT4 = this.editName;
            if (tVConstructLEIT4 != null) {
                tVConstructLEIT4.requestFocus();
            }
        }
        Animation.m14339o(Animation.f12118a, animationView, constraintLayout, null, 4, null);
    }

    /* JADX INFO: renamed from: F */
    public final void m11226F() {
        m1725n();
    }

    /* JADX INFO: renamed from: G */
    public final void m11227G() {
        m11229I();
        NavigationFragment.m7331i(this, C5310e.f12324e, null, 2, null);
    }

    /* JADX INFO: renamed from: H */
    public final void m11228H(Bundle bundle) {
        String string = bundle.getString("server_name", null);
        String string2 = bundle.getString("server_address", null);
        TVConstructLEIT tVConstructLEIT = this.editName;
        if (tVConstructLEIT != null) {
            Intrinsics.m19856c(string);
            tVConstructLEIT.setText(string);
        }
        TVConstructLEIT tVConstructLEIT2 = this.editAddress;
        if (tVConstructLEIT2 != null) {
            Intrinsics.m19856c(string2);
            tVConstructLEIT2.setText(string2);
        }
        m11223C().m9794e();
    }

    /* JADX INFO: renamed from: I */
    public final void m11229I() {
        TvDialogAddCustomServerViewModel tvDialogAddCustomServerViewModelM11223C = m11223C();
        TVConstructLEIT tVConstructLEIT = this.editName;
        Tuples tuplesM21624a = Tuples3.m21624a("server_name", tVConstructLEIT != null ? tVConstructLEIT.getTrimmedText() : null);
        TVConstructLEIT tVConstructLEIT2 = this.editAddress;
        tvDialogAddCustomServerViewModelM11223C.m9797h(Bundle2.bundleOf(tuplesM21624a, Tuples3.m21624a("server_address", tVConstructLEIT2 != null ? tVConstructLEIT2.getTrimmedText() : null)));
    }

    @Override // p193V3.TvFocusableNavigationFragment2
    /* JADX INFO: renamed from: m */
    public View getDisable() {
        return null;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.m19859f(inflater, "inflater");
        return inflater.inflate(C5311f.f12435i, container, false);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        TVConstructLEIT tVConstructLEIT;
        TVConstructLEIT tVConstructLEIT2;
        Intrinsics.m19859f(view, "view");
        super.onViewCreated(view, savedInstanceState);
        TvSoftInputModeAssistant tvSoftInputModeAssistant = this.softInputAssistant;
        View viewFindViewById = view.findViewById(C5310e.f12362q1);
        Intrinsics.m19858e(viewFindViewById, "findViewById(...)");
        tvSoftInputModeAssistant.m14829g(viewFindViewById);
        Bundle arguments = getArguments();
        String string = arguments != null ? arguments.getString("tv-add-dns-server-name") : null;
        Bundle arguments2 = getArguments();
        String string2 = arguments2 != null ? arguments2.getString("tv-add-server-address") : null;
        this.title = (TextView) view.findViewById(C5310e.f12250F1);
        this.editName = (TVConstructLEIT) view.findViewById(C5310e.f12300W0);
        this.editAddress = (TVConstructLEIT) view.findViewById(C5310e.f12384y);
        this.submitButton = (Button) view.findViewById(C5310e.f12383x1);
        this.providersButton = (Button) view.findViewById(C5310e.f12332g1);
        this.preloader = (AnimationView) view.findViewById(C5310e.f12320c1);
        this.screenContent = (ConstraintLayout) view.findViewById(C5310e.f12308Z);
        RealTimeLiveData<OptionalHolder<TvDialogAddCustomServerViewModel.a>> realTimeLiveDataM9795f = m11223C().m9795f();
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.m19858e(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        realTimeLiveDataM9795f.observe(viewLifecycleOwner, new C3801c(new C3800b()));
        if (string != null && (tVConstructLEIT2 = this.editName) != null) {
            tVConstructLEIT2.setText(string);
        }
        if (string2 != null && (tVConstructLEIT = this.editAddress) != null) {
            tVConstructLEIT.setText(string2);
        }
        m11208J();
    }

    /* JADX INFO: renamed from: z */
    public final DnsServerType m11230z(List<String> list, ConstructLEIT constructLEIT) {
        DnsServerType dnsServerTypeM14997a = DnsUpstreamExtensions.m14997a(list);
        if (dnsServerTypeM14997a != null) {
            return dnsServerTypeM14997a;
        }
        constructLEIT.m12271o(C5315j.f12689e3, 1);
        TVConstructLEIT tVConstructLEIT = this.editAddress;
        if (tVConstructLEIT != null) {
            tVConstructLEIT.requestFocus();
        }
        return null;
    }
}
