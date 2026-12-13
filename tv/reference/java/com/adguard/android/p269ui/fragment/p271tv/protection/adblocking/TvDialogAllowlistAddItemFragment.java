package com.adguard.android.p269ui.fragment.p271tv.protection.adblocking;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import androidx.annotation.StringRes;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentViewModelLazy;
import androidx.p516lifecycle.HasDefaultViewModelProviderFactory;
import androidx.p516lifecycle.ViewModelProvider;
import androidx.p516lifecycle.ViewModelStore;
import androidx.p516lifecycle.ViewModelStoreOwner;
import androidx.p516lifecycle.viewmodel.CreationExtras;
import com.adguard.android.p269ui.fragment.p271tv.protection.adblocking.TvDialogAllowlistAddItemFragment;
import com.adguard.mobile.multikit.common.p274ui.extension.EditTextExtensions;
import com.adguard.mobile.multikit.common.p274ui.extension.FragmentExtensions;
import com.adguard.mobile.multikit.common.p274ui.view.ConstructEditText;
import com.adguard.mobile.multikit.common.p274ui.view.construct.p276tv.TVConstructLEIT;
import java.lang.ref.WeakReference;
import p016B6.InterfaceC0107a;
import p058G3.TvDialogFragment;
import p175T3.ConstructLEITExtensions;
import p175T3.RequestFocusExtensions;
import p251b2.TvDialogAllowlistAddItemViewModel;
import p251b2.TvDialogAllowlistViewModel;
import p289e.C5310e;
import p289e.C5311f;
import p289e.C5315j;
import p304f4.TvSoftInputModeAssistant;
import p376m6.Lazy5;
import p376m6.Lazy7;
import p376m6.LazyJVM;
import p376m6.Unit;
import p402p2.Threading;
import p492y2.DI;
import p492y2.ViewModelFactory;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;
import p522kotlin.jvm.internal.Reflection;

/* JADX INFO: compiled from: TvDialogAllowlistAddItemFragment.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ!\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0011\u0010\u0011\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J+\u0010\u0018\u001a\u00020\u000e*\b\u0012\u0004\u0012\u00020\u00140\u00132\b\b\u0001\u0010\u0016\u001a\u00020\u00152\b\b\u0002\u0010\u0017\u001a\u00020\u0015¢\u0006\u0004\b\u0018\u0010\u0019J%\u0010\u001d\u001a\u00020\u000e2\u0006\u0010\u001a\u001a\u00020\u00142\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u000e0\u001bH\u0002¢\u0006\u0004\b\u001d\u0010\u001eR\u001b\u0010$\u001a\u00020\u001f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u001b\u0010)\u001a\u00020%8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b&\u0010!\u001a\u0004\b'\u0010(R\u0014\u0010-\u001a\u00020*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,R\u0018\u0010/\u001a\u0004\u0018\u00010\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010.¨\u00060"}, m19802d2 = {"Lcom/adguard/android/ui/fragment/tv/protection/adblocking/TvDialogAllowlistAddItemFragment;", "LG3/b;", "<init>", "()V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "Lm6/E;", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "m", "()Landroid/view/View;", "Ljava/lang/ref/WeakReference;", "Lcom/adguard/mobile/multikit/common/ui/view/construct/tv/TVConstructLEIT;", "", "mistakeId", "type", "z", "(Ljava/lang/ref/WeakReference;II)V", "inputView", "Lkotlin/Function0;", "doOnExit", "v", "(Lcom/adguard/mobile/multikit/common/ui/view/construct/tv/TVConstructLEIT;LB6/a;)V", "Lp2/M;", "j", "Lm6/g;", "w", "()Lp2/M;", "threading", "Lb2/j;", "k", "x", "()Lb2/j;", "vm", "Lf4/e;", "l", "Lf4/e;", "softInputAssistant", "Lcom/adguard/mobile/multikit/common/ui/view/construct/tv/TVConstructLEIT;", "input", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class TvDialogAllowlistAddItemFragment extends TvDialogFragment {

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final Lazy5 threading;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public final Lazy5 vm;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public final TvSoftInputModeAssistant softInputAssistant;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public TVConstructLEIT input;

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.protection.adblocking.TvDialogAllowlistAddItemFragment$a */
    /* JADX INFO: compiled from: TvDialogAllowlistAddItemFragment.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C4053a extends Lambda implements InterfaceC0107a<Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ TVConstructLEIT f10486e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ TvDialogAllowlistAddItemFragment f10487i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ InterfaceC0107a<Unit> f10488j;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.protection.adblocking.TvDialogAllowlistAddItemFragment$a$a */
        /* JADX INFO: compiled from: TvDialogAllowlistAddItemFragment.kt */
        @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
        public /* synthetic */ class a {

            /* JADX INFO: renamed from: a */
            public static final /* synthetic */ int[] f10489a;

            static {
                int[] iArr = new int[TvDialogAllowlistViewModel.a.values().length];
                try {
                    iArr[TvDialogAllowlistViewModel.a.Added.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[TvDialogAllowlistViewModel.a.NotValidError.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[TvDialogAllowlistViewModel.a.DuplicateError.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[TvDialogAllowlistViewModel.a.EmptyFieldError.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                f10489a = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4053a(TVConstructLEIT tVConstructLEIT, TvDialogAllowlistAddItemFragment tvDialogAllowlistAddItemFragment, InterfaceC0107a<Unit> interfaceC0107a) {
            super(0);
            this.f10486e = tVConstructLEIT;
            this.f10487i = tvDialogAllowlistAddItemFragment;
            this.f10488j = interfaceC0107a;
        }

        @Override // p016B6.InterfaceC0107a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            String trimmedText = this.f10486e.getTrimmedText();
            if (trimmedText == null) {
                trimmedText = "";
            }
            WeakReference<TVConstructLEIT> weakReference = new WeakReference<>(this.f10486e);
            int i9 = a.f10489a[this.f10487i.m11649x().m9806c(trimmedText).m23065c().ordinal()];
            if (i9 == 1) {
                FragmentExtensions.m12054i(this.f10487i, this.f10488j);
                return;
            }
            if (i9 == 2) {
                this.f10487i.m11650z(weakReference, C5315j.f12639V2, 1);
                return;
            }
            if (i9 == 3) {
                this.f10487i.m11650z(weakReference, C5315j.f12634U2, 1);
            } else if (i9 != 4) {
                this.f10487i.m11650z(weakReference, C5315j.f12639V2, 1);
            } else {
                this.f10487i.m11650z(weakReference, C5315j.f12644W2, 1);
            }
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.protection.adblocking.TvDialogAllowlistAddItemFragment$b */
    /* JADX INFO: compiled from: TvDialogAllowlistAddItemFragment.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C4054b extends Lambda implements InterfaceC0107a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Button f10491i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4054b(Button button) {
            super(0);
            this.f10491i = button;
        }

        @Override // p016B6.InterfaceC0107a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            FragmentExtensions.m12052g(TvDialogAllowlistAddItemFragment.this);
            Button button = this.f10491i;
            if (button != null) {
                button.requestFocus();
            }
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.protection.adblocking.TvDialogAllowlistAddItemFragment$c */
    /* JADX INFO: compiled from: TvDialogAllowlistAddItemFragment.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C4055c extends Lambda implements InterfaceC0107a<Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ TVConstructLEIT f10492e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4055c(TVConstructLEIT tVConstructLEIT) {
            super(0);
            this.f10492e = tVConstructLEIT;
        }

        @Override // p016B6.InterfaceC0107a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            ConstructEditText editTextView = this.f10492e.getEditTextView();
            if (editTextView != null) {
                EditTextExtensions.m12044a(editTextView);
            }
            ConstructEditText editTextView2 = this.f10492e.getEditTextView();
            if (editTextView2 != null) {
                editTextView2.requestFocus();
            }
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.protection.adblocking.TvDialogAllowlistAddItemFragment$d */
    /* JADX INFO: compiled from: TvDialogAllowlistAddItemFragment.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C4056d extends Lambda implements InterfaceC0107a<Unit> {
        public C4056d() {
            super(0);
        }

        @Override // p016B6.InterfaceC0107a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            TvDialogAllowlistAddItemFragment.this.m1725n();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.protection.adblocking.TvDialogAllowlistAddItemFragment$e */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m19801d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C4057e extends Lambda implements InterfaceC0107a<Threading> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f10494e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4057e(String str) {
            super(0);
            this.f10494e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, p2.M] */
        @Override // p016B6.InterfaceC0107a
        public final Threading invoke() {
            return DI.f21784a.m26163f(Reflection.m19809b(Threading.class), this.f10494e);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.protection.adblocking.TvDialogAllowlistAddItemFragment$f */
    /* JADX INFO: compiled from: FragmentExtensions.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Landroidx/lifecycle/ViewModel;", "T", "Landroidx/lifecycle/ViewModelProvider$Factory;", "invoke", "()Landroidx/lifecycle/ViewModelProvider$Factory;", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C4058f extends Lambda implements InterfaceC0107a<ViewModelProvider.Factory> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f10495e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4058f(String str) {
            super(0);
            this.f10495e = str;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p016B6.InterfaceC0107a
        public final ViewModelProvider.Factory invoke() {
            return new ViewModelFactory(this.f10495e, false);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.protection.adblocking.TvDialogAllowlistAddItemFragment$g */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/fragment/app/Fragment;", "invoke", "()Landroidx/fragment/app/Fragment;", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C4059g extends Lambda implements InterfaceC0107a<Fragment> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Fragment f10496e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4059g(Fragment fragment) {
            super(0);
            this.f10496e = fragment;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p016B6.InterfaceC0107a
        public final Fragment invoke() {
            return this.f10496e;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.protection.adblocking.TvDialogAllowlistAddItemFragment$h */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/ViewModelStoreOwner;", "invoke", "()Landroidx/lifecycle/ViewModelStoreOwner;", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C4060h extends Lambda implements InterfaceC0107a<ViewModelStoreOwner> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC0107a f10497e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4060h(InterfaceC0107a interfaceC0107a) {
            super(0);
            this.f10497e = interfaceC0107a;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p016B6.InterfaceC0107a
        public final ViewModelStoreOwner invoke() {
            return (ViewModelStoreOwner) this.f10497e.invoke();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.protection.adblocking.TvDialogAllowlistAddItemFragment$i */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/ViewModelStore;", "invoke", "()Landroidx/lifecycle/ViewModelStore;", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C4061i extends Lambda implements InterfaceC0107a<ViewModelStore> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Lazy5 f10498e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4061i(Lazy5 lazy5) {
            super(0);
            this.f10498e = lazy5;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p016B6.InterfaceC0107a
        public final ViewModelStore invoke() {
            return FragmentViewModelLazy.m26431viewModels$lambda1(this.f10498e).getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.protection.adblocking.TvDialogAllowlistAddItemFragment$j */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/viewmodel/CreationExtras;", "invoke", "()Landroidx/lifecycle/viewmodel/CreationExtras;", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C4062j extends Lambda implements InterfaceC0107a<CreationExtras> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC0107a f10499e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Lazy5 f10500i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4062j(InterfaceC0107a interfaceC0107a, Lazy5 lazy5) {
            super(0);
            this.f10499e = interfaceC0107a;
            this.f10500i = lazy5;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p016B6.InterfaceC0107a
        public final CreationExtras invoke() {
            CreationExtras creationExtras;
            InterfaceC0107a interfaceC0107a = this.f10499e;
            if (interfaceC0107a != null && (creationExtras = (CreationExtras) interfaceC0107a.invoke()) != null) {
                return creationExtras;
            }
            ViewModelStoreOwner viewModelStoreOwnerM26431viewModels$lambda1 = FragmentViewModelLazy.m26431viewModels$lambda1(this.f10500i);
            HasDefaultViewModelProviderFactory hasDefaultViewModelProviderFactory = viewModelStoreOwnerM26431viewModels$lambda1 instanceof HasDefaultViewModelProviderFactory ? (HasDefaultViewModelProviderFactory) viewModelStoreOwnerM26431viewModels$lambda1 : null;
            return hasDefaultViewModelProviderFactory != null ? hasDefaultViewModelProviderFactory.getDefaultViewModelCreationExtras() : CreationExtras.Empty.INSTANCE;
        }
    }

    public TvDialogAllowlistAddItemFragment() {
        DI di = DI.f21784a;
        this.threading = LazyJVM.m21605a(new C4057e(null));
        C4058f c4058f = new C4058f(null);
        Lazy5 lazy5M21606b = LazyJVM.m21606b(Lazy7.NONE, new C4060h(new C4059g(this)));
        this.vm = FragmentViewModelLazy.createViewModelLazy(this, Reflection.m19809b(TvDialogAllowlistAddItemViewModel.class), new C4061i(lazy5M21606b), new C4062j(null, lazy5M21606b), c4058f);
        this.softInputAssistant = new TvSoftInputModeAssistant(this);
    }

    /* JADX INFO: renamed from: A */
    public static final void m11641A(TVConstructLEIT it, int i9, int i10) {
        Intrinsics.m19859f(it, "$it");
        it.m12271o(i9, i10);
    }

    /* JADX INFO: renamed from: w */
    private final Threading m11646w() {
        return (Threading) this.threading.getValue();
    }

    /* JADX INFO: renamed from: y */
    public static final void m11647y(TvDialogAllowlistAddItemFragment this$0, View view) {
        Intrinsics.m19859f(this$0, "this$0");
        TVConstructLEIT tVConstructLEIT = this$0.input;
        if (tVConstructLEIT != null) {
            this$0.m11648v(tVConstructLEIT, this$0.new C4056d());
        }
    }

    @Override // p193V3.TvFocusableNavigationFragment2
    /* JADX INFO: renamed from: m */
    public View getDisable() {
        return null;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.m19859f(inflater, "inflater");
        return inflater.inflate(C5311f.f12441l, container, false);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.m19859f(view, "view");
        super.onViewCreated(view, savedInstanceState);
        TvSoftInputModeAssistant tvSoftInputModeAssistant = this.softInputAssistant;
        View viewFindViewById = view.findViewById(C5310e.f12362q1);
        Intrinsics.m19858e(viewFindViewById, "findViewById(...)");
        tvSoftInputModeAssistant.m14829g(viewFindViewById);
        this.input = (TVConstructLEIT) view.findViewById(C5310e.f12249F0);
        Button button = (Button) view.findViewById(C5310e.f12381x);
        TVConstructLEIT tVConstructLEIT = this.input;
        if (tVConstructLEIT != null) {
            ConstructEditText editTextView = tVConstructLEIT.getEditTextView();
            if (editTextView != null) {
                RequestFocusExtensions.m6323e(editTextView, 0L, false, 3, null);
            }
            ConstructLEITExtensions.m6308a(tVConstructLEIT, new C4054b(button));
            tVConstructLEIT.setEndIconClickListener(new C4055c(tVConstructLEIT));
        }
        button.setOnClickListener(new View.OnClickListener() { // from class: L1.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                TvDialogAllowlistAddItemFragment.m11647y(this.f2830e, view2);
            }
        });
    }

    /* JADX INFO: renamed from: v */
    public final void m11648v(TVConstructLEIT inputView, InterfaceC0107a<Unit> doOnExit) {
        m11646w().getBackground().mo22949a(new C4053a(inputView, this, doOnExit));
    }

    /* JADX INFO: renamed from: x */
    public final TvDialogAllowlistAddItemViewModel m11649x() {
        return (TvDialogAllowlistAddItemViewModel) this.vm.getValue();
    }

    /* JADX INFO: renamed from: z */
    public final void m11650z(WeakReference<TVConstructLEIT> weakReference, @StringRes final int i9, final int i10) {
        Intrinsics.m19859f(weakReference, "<this>");
        final TVConstructLEIT tVConstructLEIT = weakReference.get();
        if (tVConstructLEIT != null) {
            tVConstructLEIT.post(new Runnable() { // from class: L1.d
                @Override // java.lang.Runnable
                public final void run() {
                    TvDialogAllowlistAddItemFragment.m11641A(tVConstructLEIT, i9, i10);
                }
            });
        }
    }
}
