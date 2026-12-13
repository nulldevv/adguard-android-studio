package com.adguard.android.p269ui.fragment.p271tv.user_rules;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import androidx.core.os.Bundle2;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentViewModelLazy;
import androidx.p516lifecycle.HasDefaultViewModelProviderFactory;
import androidx.p516lifecycle.ViewModelProvider;
import androidx.p516lifecycle.ViewModelStore;
import androidx.p516lifecycle.ViewModelStoreOwner;
import androidx.p516lifecycle.viewmodel.CreationExtras;
import com.adguard.android.p269ui.fragment.p271tv.user_rules.TvAddUserRuleFragment;
import com.adguard.mobile.multikit.common.p274ui.extension.EditTextExtensions;
import com.adguard.mobile.multikit.common.p274ui.extension.FragmentExtensions;
import com.adguard.mobile.multikit.common.p274ui.view.ConstructEditText;
import com.adguard.mobile.multikit.common.p274ui.view.construct.p276tv.TVConstructLEIT;
import java.io.Serializable;
import p016B6.InterfaceC0107a;
import p058G3.TvDialogFragment;
import p175T3.ConstructLEITExtensions;
import p175T3.RequestFocusExtensions;
import p251b2.TvAddUserRuleViewModel;
import p261c2.UserFilterType;
import p289e.C5310e;
import p289e.C5311f;
import p289e.C5315j;
import p304f4.TvSoftInputModeAssistant;
import p376m6.Lazy5;
import p376m6.Lazy7;
import p376m6.LazyJVM;
import p376m6.Tuples3;
import p376m6.Unit;
import p492y2.ViewModelFactory;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;
import p522kotlin.jvm.internal.Reflection;

/* JADX INFO: compiled from: TvAddUserRuleFragment.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 .2\u00020\u0001:\u0001/B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\b\u0010\tJ-\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J!\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0011\u0010\u0015\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\u0015\u0010\u0016J!\u0010\u001b\u001a\u00020\u00042\b\u0010\u0018\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001b\u0010\u001cR\u001b\u0010\"\u001a\u00020\u001d8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u0014\u0010&\u001a\u00020#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%R\u0018\u0010\u0018\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010(R\u0018\u0010+\u001a\u0004\u0018\u00010)8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010*R\u0018\u0010-\u001a\u0004\u0018\u00010)8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010*¨\u00060"}, m19802d2 = {"Lcom/adguard/android/ui/fragment/tv/user_rules/TvAddUserRuleFragment;", "LG3/b;", "<init>", "()V", "Lm6/E;", "z", "Landroid/os/Bundle;", "bundle", "y", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "m", "()Landroid/view/View;", "Lcom/adguard/mobile/multikit/common/ui/view/construct/tv/TVConstructLEIT;", "input", "Lb2/d$a;", "addResult", "u", "(Lcom/adguard/mobile/multikit/common/ui/view/construct/tv/TVConstructLEIT;Lb2/d$a;)V", "Lb2/d;", "j", "Lm6/g;", "v", "()Lb2/d;", "vm", "Lf4/e;", "k", "Lf4/e;", "softInputAssistant", "l", "Lcom/adguard/mobile/multikit/common/ui/view/construct/tv/TVConstructLEIT;", "Landroid/widget/Button;", "Landroid/widget/Button;", "createButton", "n", "syntaxButton", "o", "a", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class TvAddUserRuleFragment extends TvDialogFragment {

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final Lazy5 vm;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public final TvSoftInputModeAssistant softInputAssistant;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public TVConstructLEIT input;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public Button createButton;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public Button syntaxButton;

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.user_rules.TvAddUserRuleFragment$b */
    /* JADX INFO: compiled from: TvAddUserRuleFragment.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public /* synthetic */ class C4086b {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f10563a;

        static {
            int[] iArr = new int[TvAddUserRuleViewModel.a.C7755a.EnumC7756a.values().length];
            try {
                iArr[TvAddUserRuleViewModel.a.C7755a.EnumC7756a.Duplicate.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[TvAddUserRuleViewModel.a.C7755a.EnumC7756a.Empty.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f10563a = iArr;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.user_rules.TvAddUserRuleFragment$c */
    /* JADX INFO: compiled from: TvAddUserRuleFragment.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C4087c extends Lambda implements InterfaceC0107a<Unit> {
        public C4087c() {
            super(0);
        }

        @Override // p016B6.InterfaceC0107a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            FragmentExtensions.m12052g(TvAddUserRuleFragment.this);
            Button button = TvAddUserRuleFragment.this.createButton;
            if (button != null) {
                button.requestFocus();
            }
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.user_rules.TvAddUserRuleFragment$d */
    /* JADX INFO: compiled from: TvAddUserRuleFragment.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C4088d extends Lambda implements InterfaceC0107a<Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ TVConstructLEIT f10565e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4088d(TVConstructLEIT tVConstructLEIT) {
            super(0);
            this.f10565e = tVConstructLEIT;
        }

        @Override // p016B6.InterfaceC0107a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            ConstructEditText editTextView = this.f10565e.getEditTextView();
            if (editTextView != null) {
                EditTextExtensions.m12044a(editTextView);
            }
            ConstructEditText editTextView2 = this.f10565e.getEditTextView();
            if (editTextView2 != null) {
                editTextView2.requestFocus();
            }
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.user_rules.TvAddUserRuleFragment$e */
    /* JADX INFO: compiled from: FragmentExtensions.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Landroidx/lifecycle/ViewModel;", "T", "Landroidx/lifecycle/ViewModelProvider$Factory;", "invoke", "()Landroidx/lifecycle/ViewModelProvider$Factory;", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C4089e extends Lambda implements InterfaceC0107a<ViewModelProvider.Factory> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f10566e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4089e(String str) {
            super(0);
            this.f10566e = str;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p016B6.InterfaceC0107a
        public final ViewModelProvider.Factory invoke() {
            return new ViewModelFactory(this.f10566e, false);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.user_rules.TvAddUserRuleFragment$f */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/fragment/app/Fragment;", "invoke", "()Landroidx/fragment/app/Fragment;", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C4090f extends Lambda implements InterfaceC0107a<Fragment> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Fragment f10567e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4090f(Fragment fragment) {
            super(0);
            this.f10567e = fragment;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p016B6.InterfaceC0107a
        public final Fragment invoke() {
            return this.f10567e;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.user_rules.TvAddUserRuleFragment$g */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/ViewModelStoreOwner;", "invoke", "()Landroidx/lifecycle/ViewModelStoreOwner;", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C4091g extends Lambda implements InterfaceC0107a<ViewModelStoreOwner> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC0107a f10568e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4091g(InterfaceC0107a interfaceC0107a) {
            super(0);
            this.f10568e = interfaceC0107a;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p016B6.InterfaceC0107a
        public final ViewModelStoreOwner invoke() {
            return (ViewModelStoreOwner) this.f10568e.invoke();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.user_rules.TvAddUserRuleFragment$h */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/ViewModelStore;", "invoke", "()Landroidx/lifecycle/ViewModelStore;", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C4092h extends Lambda implements InterfaceC0107a<ViewModelStore> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Lazy5 f10569e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4092h(Lazy5 lazy5) {
            super(0);
            this.f10569e = lazy5;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p016B6.InterfaceC0107a
        public final ViewModelStore invoke() {
            return FragmentViewModelLazy.m26431viewModels$lambda1(this.f10569e).getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.user_rules.TvAddUserRuleFragment$i */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/viewmodel/CreationExtras;", "invoke", "()Landroidx/lifecycle/viewmodel/CreationExtras;", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C4093i extends Lambda implements InterfaceC0107a<CreationExtras> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC0107a f10570e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Lazy5 f10571i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4093i(InterfaceC0107a interfaceC0107a, Lazy5 lazy5) {
            super(0);
            this.f10570e = interfaceC0107a;
            this.f10571i = lazy5;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p016B6.InterfaceC0107a
        public final CreationExtras invoke() {
            CreationExtras creationExtras;
            InterfaceC0107a interfaceC0107a = this.f10570e;
            if (interfaceC0107a != null && (creationExtras = (CreationExtras) interfaceC0107a.invoke()) != null) {
                return creationExtras;
            }
            ViewModelStoreOwner viewModelStoreOwnerM26431viewModels$lambda1 = FragmentViewModelLazy.m26431viewModels$lambda1(this.f10571i);
            HasDefaultViewModelProviderFactory hasDefaultViewModelProviderFactory = viewModelStoreOwnerM26431viewModels$lambda1 instanceof HasDefaultViewModelProviderFactory ? (HasDefaultViewModelProviderFactory) viewModelStoreOwnerM26431viewModels$lambda1 : null;
            return hasDefaultViewModelProviderFactory != null ? hasDefaultViewModelProviderFactory.getDefaultViewModelCreationExtras() : CreationExtras.Empty.INSTANCE;
        }
    }

    public TvAddUserRuleFragment() {
        C4089e c4089e = new C4089e(null);
        Lazy5 lazy5M21606b = LazyJVM.m21606b(Lazy7.NONE, new C4091g(new C4090f(this)));
        this.vm = FragmentViewModelLazy.createViewModelLazy(this, Reflection.m19809b(TvAddUserRuleViewModel.class), new C4092h(lazy5M21606b), new C4093i(null, lazy5M21606b), c4089e);
        this.softInputAssistant = new TvSoftInputModeAssistant(this);
    }

    /* JADX INFO: renamed from: w */
    public static final void m11691w(TvAddUserRuleFragment this$0, UserFilterType userFilterType, View view) {
        Intrinsics.m19859f(this$0, "this$0");
        Intrinsics.m19859f(userFilterType, "$userFilterType");
        TvAddUserRuleViewModel tvAddUserRuleViewModelM11696v = this$0.m11696v();
        TVConstructLEIT tVConstructLEIT = this$0.input;
        this$0.m11695u(this$0.input, tvAddUserRuleViewModelM11696v.m9755e(tVConstructLEIT != null ? tVConstructLEIT.getTrimmedText() : null, userFilterType));
    }

    /* JADX INFO: renamed from: x */
    public static final void m11692x(TvAddUserRuleFragment this$0, UserFilterType userFilterType, View view) {
        Intrinsics.m19859f(this$0, "this$0");
        Intrinsics.m19859f(userFilterType, "$userFilterType");
        this$0.m11694z();
        int i9 = C5310e.f12327f;
        Bundle bundle = new Bundle();
        bundle.putSerializable("tv_about_user_rule_syntax_mode", userFilterType);
        Unit unit = Unit.f18551a;
        this$0.m7334h(i9, bundle);
    }

    /* JADX INFO: renamed from: y */
    private final void m11693y(Bundle bundle) {
        String string = bundle.getString("user_rule", null);
        TVConstructLEIT tVConstructLEIT = this.input;
        if (tVConstructLEIT != null) {
            Intrinsics.m19856c(string);
            tVConstructLEIT.setText(string);
        }
        m11696v().m9756f();
    }

    /* JADX INFO: renamed from: z */
    private final void m11694z() {
        TvAddUserRuleViewModel tvAddUserRuleViewModelM11696v = m11696v();
        TVConstructLEIT tVConstructLEIT = this.input;
        tvAddUserRuleViewModelM11696v.m9759i(Bundle2.bundleOf(Tuples3.m21624a("user_rule", tVConstructLEIT != null ? tVConstructLEIT.getTrimmedText() : null)));
    }

    @Override // p193V3.TvFocusableNavigationFragment2
    /* JADX INFO: renamed from: m */
    public View getDisable() {
        return null;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.m19859f(inflater, "inflater");
        return inflater.inflate(C5311f.f12401I, container, false);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        ConstructEditText editTextView;
        Intrinsics.m19859f(view, "view");
        super.onViewCreated(view, savedInstanceState);
        Bundle arguments = getArguments();
        Serializable serializable = arguments != null ? arguments.getSerializable("tv_add_user_filter_mode") : null;
        final UserFilterType userFilterType = serializable instanceof UserFilterType ? (UserFilterType) serializable : null;
        if (userFilterType == null) {
            FragmentExtensions.m12048c(this, false, null, 3, null);
            return;
        }
        TvSoftInputModeAssistant tvSoftInputModeAssistant = this.softInputAssistant;
        View viewFindViewById = view.findViewById(C5310e.f12362q1);
        Intrinsics.m19858e(viewFindViewById, "findViewById(...)");
        tvSoftInputModeAssistant.m14829g(viewFindViewById);
        this.input = (TVConstructLEIT) view.findViewById(C5310e.f12249F0);
        this.createButton = (Button) view.findViewById(C5310e.f12328f0);
        this.syntaxButton = (Button) view.findViewById(C5310e.f12238B1);
        Button button = this.createButton;
        if (button != null) {
            button.setOnClickListener(new View.OnClickListener() { // from class: M1.a
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    TvAddUserRuleFragment.m11691w(this.f3276e, userFilterType, view2);
                }
            });
        }
        Button button2 = this.syntaxButton;
        if (button2 != null) {
            button2.setOnClickListener(new View.OnClickListener() { // from class: M1.b
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    TvAddUserRuleFragment.m11692x(this.f3278e, userFilterType, view2);
                }
            });
        }
        TVConstructLEIT tVConstructLEIT = this.input;
        if (tVConstructLEIT != null) {
            ConstructLEITExtensions.m6308a(tVConstructLEIT, new C4087c());
            tVConstructLEIT.setEndIconClickListener(new C4088d(tVConstructLEIT));
        }
        Bundle savedInstanceState2 = m11696v().getSavedInstanceState();
        if (savedInstanceState2 != null) {
            m11693y(savedInstanceState2);
            Button button3 = this.syntaxButton;
            if ((button3 != null ? Boolean.valueOf(button3.requestFocus()) : null) != null) {
                return;
            }
        }
        TVConstructLEIT tVConstructLEIT2 = this.input;
        if (tVConstructLEIT2 == null || (editTextView = tVConstructLEIT2.getEditTextView()) == null) {
            return;
        }
        RequestFocusExtensions.m6323e(editTextView, 0L, false, 3, null);
        Unit unit = Unit.f18551a;
    }

    /* JADX INFO: renamed from: u */
    public final void m11695u(TVConstructLEIT input, TvAddUserRuleViewModel.a addResult) {
        if (input != null) {
            if (addResult instanceof TvAddUserRuleViewModel.a.b) {
                m1725n();
                FragmentExtensions.m12052g(this);
            } else if (addResult instanceof TvAddUserRuleViewModel.a.C7755a) {
                int i9 = C4086b.f10563a[((TvAddUserRuleViewModel.a.C7755a) addResult).getReason().ordinal()];
                if (i9 == 1) {
                    input.m12271o(C5315j.f12607P2, 1);
                } else {
                    if (i9 != 2) {
                        return;
                    }
                    input.m12271o(C5315j.f12613Q2, 1);
                }
            }
        }
    }

    /* JADX INFO: renamed from: v */
    public final TvAddUserRuleViewModel m11696v() {
        return (TvAddUserRuleViewModel) this.vm.getValue();
    }
}
