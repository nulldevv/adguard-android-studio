package com.adguard.android.p269ui.fragment.p271tv.auth;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.core.text.HtmlCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentViewModelLazy;
import androidx.p516lifecycle.HasDefaultViewModelProviderFactory;
import androidx.p516lifecycle.Lifecycle;
import androidx.p516lifecycle.LifecycleOwner;
import androidx.p516lifecycle.Observer;
import androidx.p516lifecycle.ViewModelProvider;
import androidx.p516lifecycle.ViewModelStore;
import androidx.p516lifecycle.ViewModelStoreOwner;
import androidx.p516lifecycle.viewmodel.CreationExtras;
import com.adguard.android.p269ui.activity.p270tv.TvMainActivity;
import com.adguard.android.p269ui.fragment.p271tv.auth.TvSuccessLicenseOrTrialActivatedFragment;
import com.adguard.mobile.multikit.common.p274ui.extension.FragmentExtensions;
import java.io.Serializable;
import java.util.Arrays;
import p016B6.InterfaceC0107a;
import p056G1.RelatedToTvLicense;
import p056G1.RelatedToTvLicenseExtensions;
import p056G1.TvFocusableNavigationFragment;
import p137P1.ActivationStrategy;
import p175T3.VisibilityExtensions;
import p251b2.TvSuccessLicenseOrTrialActivatedViewModel;
import p263c4.Navigation2;
import p263c4.RealTimeLiveData;
import p284d4.Animation;
import p289e.C5310e;
import p289e.C5311f;
import p289e.C5315j;
import p376m6.Lazy5;
import p376m6.Lazy7;
import p376m6.LazyJVM;
import p376m6.Unit;
import p492y2.ViewModelFactory;
import p522kotlin.Function;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.FunctionAdapter;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;
import p522kotlin.jvm.internal.Reflection;

/* JADX INFO: compiled from: TvSuccessLicenseOrTrialActivatedFragment.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \u00132\u00020\u00012\u00020\u0002:\u0001\"B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J-\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\f\u0010\rJ!\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0011\u0010\u0015\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0017\u0010\u0004R\u0018\u0010\u001b\u001a\u0004\u0018\u00010\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u001b\u0010!\u001a\u00020\u001c8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 ¨\u0006#"}, m19802d2 = {"Lcom/adguard/android/ui/fragment/tv/auth/TvSuccessLicenseOrTrialActivatedFragment;", "LG1/J;", "LG1/a;", "<init>", "()V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "Lm6/E;", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "", "l", "()Z", "m", "()Landroid/view/View;", "t", "Landroid/widget/Button;", "j", "Landroid/widget/Button;", "greatButton", "Lb2/E;", "k", "Lm6/g;", "q", "()Lb2/E;", "vm", "a", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class TvSuccessLicenseOrTrialActivatedFragment extends TvFocusableNavigationFragment implements RelatedToTvLicense {

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public Button greatButton;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public final Lazy5 vm;

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.auth.TvSuccessLicenseOrTrialActivatedFragment$b */
    /* JADX INFO: compiled from: TvSuccessLicenseOrTrialActivatedFragment.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Lb2/E$b;", "it", "Lm6/E;", "a", "(Lb2/E$b;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C3969b extends Lambda implements Function1<TvSuccessLicenseOrTrialActivatedViewModel.b, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ TextView f10295e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ TvSuccessLicenseOrTrialActivatedFragment f10296i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ TextView f10297j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ Button f10298k;

        /* JADX INFO: renamed from: l */
        public final /* synthetic */ View f10299l;

        /* JADX INFO: renamed from: m */
        public final /* synthetic */ ViewGroup f10300m;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.auth.TvSuccessLicenseOrTrialActivatedFragment$b$a */
        /* JADX INFO: compiled from: TvSuccessLicenseOrTrialActivatedFragment.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC0107a<Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ TvSuccessLicenseOrTrialActivatedFragment f10301e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(TvSuccessLicenseOrTrialActivatedFragment tvSuccessLicenseOrTrialActivatedFragment) {
                super(0);
                this.f10301e = tvSuccessLicenseOrTrialActivatedFragment;
            }

            @Override // p016B6.InterfaceC0107a
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f18551a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                Button button = this.f10301e.greatButton;
                if (button != null) {
                    button.requestFocus();
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3969b(TextView textView, TvSuccessLicenseOrTrialActivatedFragment tvSuccessLicenseOrTrialActivatedFragment, TextView textView2, Button button, View view, ViewGroup viewGroup) {
            super(1);
            this.f10295e = textView;
            this.f10296i = tvSuccessLicenseOrTrialActivatedFragment;
            this.f10297j = textView2;
            this.f10298k = button;
            this.f10299l = view;
            this.f10300m = viewGroup;
        }

        /* JADX INFO: renamed from: a */
        public final void m11524a(TvSuccessLicenseOrTrialActivatedViewModel.b it) {
            Intrinsics.m19859f(it, "it");
            CharSequence charSequenceM12051f = null;
            if (it instanceof TvSuccessLicenseOrTrialActivatedViewModel.b.a) {
                this.f10295e.setText(FragmentExtensions.m12051f(this.f10296i, C5315j.f12744n4, new Object[0], null, 4, null));
                this.f10297j.setText(FragmentExtensions.m12051f(this.f10296i, C5315j.f12720j4, new Object[0], null, 4, null));
                Button buyLicenseButton = this.f10298k;
                Intrinsics.m19858e(buyLicenseButton, "$buyLicenseButton");
                VisibilityExtensions.m6345b(buyLicenseButton, false, 1, null);
            } else if (it instanceof TvSuccessLicenseOrTrialActivatedViewModel.b.Trial) {
                this.f10295e.setText(FragmentExtensions.m12051f(this.f10296i, C5315j.f12738m4, new Object[0], null, 4, null));
                TextView textView = this.f10297j;
                TvSuccessLicenseOrTrialActivatedViewModel.b.Trial trial = (TvSuccessLicenseOrTrialActivatedViewModel.b.Trial) it;
                if (trial.getExpirationDate() != null) {
                    Context context = this.f10297j.getContext();
                    Intrinsics.m19858e(context, "getContext(...)");
                    int i9 = C5315j.f12726k4;
                    Object[] objArr = {trial.getExpirationDate()};
                    if (i9 != 0) {
                        charSequenceM12051f = HtmlCompat.fromHtml(context.getString(i9, Arrays.copyOf(objArr, 1)), 63);
                    }
                } else {
                    charSequenceM12051f = FragmentExtensions.m12051f(this.f10296i, C5315j.f12732l4, new Object[0], null, 4, null);
                }
                textView.setText(charSequenceM12051f);
                Button buyLicenseButton2 = this.f10298k;
                Intrinsics.m19858e(buyLicenseButton2, "$buyLicenseButton");
                VisibilityExtensions.m6346c(buyLicenseButton2);
            } else if (it instanceof TvSuccessLicenseOrTrialActivatedViewModel.b.c) {
                FragmentExtensions.m12048c(this.f10296i, false, null, 3, null);
                return;
            }
            Animation.m14340p(Animation.f12118a, new View[]{this.f10299l}, false, new View[]{this.f10300m}, false, new a(this.f10296i), 10, null);
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(TvSuccessLicenseOrTrialActivatedViewModel.b bVar) {
            m11524a(bVar);
            return Unit.f18551a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.auth.TvSuccessLicenseOrTrialActivatedFragment$c */
    /* JADX INFO: compiled from: TvSuccessLicenseOrTrialActivatedFragment.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public static final class C3970c implements Observer, FunctionAdapter {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Function1 f10302a;

        public C3970c(Function1 function) {
            Intrinsics.m19859f(function, "function");
            this.f10302a = function;
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof Observer) && (obj instanceof FunctionAdapter)) {
                return Intrinsics.m19854a(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // p522kotlin.jvm.internal.FunctionAdapter
        public final Function<?> getFunctionDelegate() {
            return this.f10302a;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        @Override // androidx.p516lifecycle.Observer
        public final /* synthetic */ void onChanged(Object obj) {
            this.f10302a.invoke(obj);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.auth.TvSuccessLicenseOrTrialActivatedFragment$d */
    /* JADX INFO: compiled from: FragmentExtensions.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Landroidx/lifecycle/ViewModel;", "T", "Landroidx/lifecycle/ViewModelProvider$Factory;", "invoke", "()Landroidx/lifecycle/ViewModelProvider$Factory;", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C3971d extends Lambda implements InterfaceC0107a<ViewModelProvider.Factory> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f10303e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3971d(String str) {
            super(0);
            this.f10303e = str;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p016B6.InterfaceC0107a
        public final ViewModelProvider.Factory invoke() {
            return new ViewModelFactory(this.f10303e, false);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.auth.TvSuccessLicenseOrTrialActivatedFragment$e */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/fragment/app/Fragment;", "invoke", "()Landroidx/fragment/app/Fragment;", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C3972e extends Lambda implements InterfaceC0107a<Fragment> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Fragment f10304e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3972e(Fragment fragment) {
            super(0);
            this.f10304e = fragment;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p016B6.InterfaceC0107a
        public final Fragment invoke() {
            return this.f10304e;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.auth.TvSuccessLicenseOrTrialActivatedFragment$f */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/ViewModelStoreOwner;", "invoke", "()Landroidx/lifecycle/ViewModelStoreOwner;", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C3973f extends Lambda implements InterfaceC0107a<ViewModelStoreOwner> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC0107a f10305e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3973f(InterfaceC0107a interfaceC0107a) {
            super(0);
            this.f10305e = interfaceC0107a;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p016B6.InterfaceC0107a
        public final ViewModelStoreOwner invoke() {
            return (ViewModelStoreOwner) this.f10305e.invoke();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.auth.TvSuccessLicenseOrTrialActivatedFragment$g */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/ViewModelStore;", "invoke", "()Landroidx/lifecycle/ViewModelStore;", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C3974g extends Lambda implements InterfaceC0107a<ViewModelStore> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Lazy5 f10306e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3974g(Lazy5 lazy5) {
            super(0);
            this.f10306e = lazy5;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p016B6.InterfaceC0107a
        public final ViewModelStore invoke() {
            return FragmentViewModelLazy.m26431viewModels$lambda1(this.f10306e).getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.auth.TvSuccessLicenseOrTrialActivatedFragment$h */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/viewmodel/CreationExtras;", "invoke", "()Landroidx/lifecycle/viewmodel/CreationExtras;", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C3975h extends Lambda implements InterfaceC0107a<CreationExtras> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC0107a f10307e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Lazy5 f10308i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3975h(InterfaceC0107a interfaceC0107a, Lazy5 lazy5) {
            super(0);
            this.f10307e = interfaceC0107a;
            this.f10308i = lazy5;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p016B6.InterfaceC0107a
        public final CreationExtras invoke() {
            CreationExtras creationExtras;
            InterfaceC0107a interfaceC0107a = this.f10307e;
            if (interfaceC0107a != null && (creationExtras = (CreationExtras) interfaceC0107a.invoke()) != null) {
                return creationExtras;
            }
            ViewModelStoreOwner viewModelStoreOwnerM26431viewModels$lambda1 = FragmentViewModelLazy.m26431viewModels$lambda1(this.f10308i);
            HasDefaultViewModelProviderFactory hasDefaultViewModelProviderFactory = viewModelStoreOwnerM26431viewModels$lambda1 instanceof HasDefaultViewModelProviderFactory ? (HasDefaultViewModelProviderFactory) viewModelStoreOwnerM26431viewModels$lambda1 : null;
            return hasDefaultViewModelProviderFactory != null ? hasDefaultViewModelProviderFactory.getDefaultViewModelCreationExtras() : CreationExtras.Empty.INSTANCE;
        }
    }

    public TvSuccessLicenseOrTrialActivatedFragment() {
        C3971d c3971d = new C3971d(null);
        Lazy5 lazy5M21606b = LazyJVM.m21606b(Lazy7.NONE, new C3973f(new C3972e(this)));
        this.vm = FragmentViewModelLazy.createViewModelLazy(this, Reflection.m19809b(TvSuccessLicenseOrTrialActivatedViewModel.class), new C3974g(lazy5M21606b), new C3975h(null, lazy5M21606b), c3971d);
    }

    /* JADX INFO: renamed from: r */
    public static final void m11520r(TvSuccessLicenseOrTrialActivatedFragment this$0, View view) {
        Intrinsics.m19859f(this$0, "this$0");
        FragmentActivity activity = this$0.getActivity();
        if (activity == null) {
            return;
        }
        Lifecycle lifecycle = this$0.getLifecycle();
        Intrinsics.m19858e(lifecycle, "<get-lifecycle>(...)");
        Intrinsics.m19856c(view);
        RelatedToTvLicenseExtensions.m1677d(this$0, activity, lifecycle, view);
    }

    /* JADX INFO: renamed from: s */
    public static final void m11521s(TvSuccessLicenseOrTrialActivatedFragment this$0, View view) {
        Intrinsics.m19859f(this$0, "this$0");
        this$0.m11523t();
    }

    @Override // p202W3.NavigationFragment
    /* JADX INFO: renamed from: l */
    public boolean mo7336l() {
        m11523t();
        return true;
    }

    @Override // p056G1.TvFocusableNavigationFragment
    /* JADX INFO: renamed from: m */
    public View getPrivacyPolicy() {
        return this.greatButton;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.m19859f(inflater, "inflater");
        return inflater.inflate(C5311f.f12393B0, container, false);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intent intent;
        Bundle extras;
        Intrinsics.m19859f(view, "view");
        super.onViewCreated(view, savedInstanceState);
        FragmentActivity activity = getActivity();
        Serializable serializable = (activity == null || (intent = activity.getIntent()) == null || (extras = intent.getExtras()) == null) ? null : extras.getSerializable("activation_type_key");
        ActivationStrategy activationStrategy = serializable instanceof ActivationStrategy ? (ActivationStrategy) serializable : null;
        if (activationStrategy == null) {
            FragmentExtensions.m12048c(this, false, null, 3, null);
            return;
        }
        TextView textView = (TextView) view.findViewById(C5310e.f12250F1);
        TextView textView2 = (TextView) view.findViewById(C5310e.f12386y1);
        ViewGroup viewGroup = (ViewGroup) view.findViewById(C5310e.f12308Z);
        View viewFindViewById = view.findViewById(C5310e.f12320c1);
        Button button = (Button) view.findViewById(C5310e.f12281Q);
        button.setOnClickListener(new View.OnClickListener() { // from class: H1.d
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                TvSuccessLicenseOrTrialActivatedFragment.m11520r(this.f1859e, view2);
            }
        });
        Button button2 = (Button) view.findViewById(C5310e.f12237B0);
        button2.setOnClickListener(new View.OnClickListener() { // from class: H1.e
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                TvSuccessLicenseOrTrialActivatedFragment.m11521s(this.f1860e, view2);
            }
        });
        this.greatButton = button2;
        RealTimeLiveData<TvSuccessLicenseOrTrialActivatedViewModel.b> realTimeLiveDataM9653d = m11522q().m9653d();
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.m19858e(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        realTimeLiveDataM9653d.observe(viewLifecycleOwner, new C3970c(new C3969b(textView, this, textView2, button, viewFindViewById, viewGroup)));
        m11522q().m9654e(activationStrategy);
    }

    /* JADX INFO: renamed from: q */
    public final TvSuccessLicenseOrTrialActivatedViewModel m11522q() {
        return (TvSuccessLicenseOrTrialActivatedViewModel) this.vm.getValue();
    }

    /* JADX INFO: renamed from: t */
    public final void m11523t() {
        FragmentActivity activity = getActivity();
        if (activity == null) {
            return;
        }
        Navigation2.m10260i(Navigation2.f8517a, activity, TvMainActivity.class, null, null, null, 0, 60, null);
        activity.finish();
    }
}
