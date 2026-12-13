package com.adguard.android.p269ui.fragment.p271tv;

import android.os.Bundle;
import android.text.InputFilter;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.StringRes;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentViewModelLazy;
import androidx.p516lifecycle.HasDefaultViewModelProviderFactory;
import androidx.p516lifecycle.LifecycleOwner;
import androidx.p516lifecycle.Observer;
import androidx.p516lifecycle.ViewModelProvider;
import androidx.p516lifecycle.ViewModelStore;
import androidx.p516lifecycle.ViewModelStoreOwner;
import androidx.p516lifecycle.viewmodel.CreationExtras;
import ch.qos.logback.core.joran.action.Action;
import com.adguard.android.p269ui.fragment.p271tv.TvDialogLicenseKeyFragment;
import com.adguard.mobile.multikit.common.p274ui.extension.EditTextExtensions;
import com.adguard.mobile.multikit.common.p274ui.extension.FragmentExtensions;
import com.adguard.mobile.multikit.common.p274ui.view.ConstructEditText;
import com.adguard.mobile.multikit.common.p274ui.view.construct.ConstructLEIT;
import com.adguard.mobile.multikit.common.p274ui.view.p277tv.TvProgressButton;
import p016B6.InterfaceC0107a;
import p050F4.StateBox;
import p050F4.StateBoxBuilder;
import p058G3.TvDialogFragment;
import p064H0.LicenseActivationState;
import p175T3.ConstructLEITExtensions;
import p197V7.Strings2;
import p197V7.StringsJVM;
import p251b2.TvLogInLicenseKeyViewModel;
import p263c4.RealTimeLiveData;
import p289e.C5310e;
import p289e.C5311f;
import p289e.C5315j;
import p304f4.TvSoftInputModeAssistant;
import p376m6.Lazy5;
import p376m6.Lazy7;
import p376m6.LazyJVM;
import p376m6.Unit;
import p456u6.EnumEntries;
import p456u6.EnumEntries2;
import p482x2.DataHashable;
import p492y2.ViewModelFactory;
import p522kotlin.Function;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.FunctionAdapter;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;
import p522kotlin.jvm.internal.Reflection;

/* JADX INFO: compiled from: TvDialogLicenseKeyFragment.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001:\u00019B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ!\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0011\u0010\u0011\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0019\u0010\u0015\u001a\u00020\u000e2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0017\u0010\u0003J\u001b\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u001a0\u0018H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u001d\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u001f\u0010 J\u001d\u0010$\u001a\u00020\u000e*\u00020!2\b\b\u0001\u0010#\u001a\u00020\"H\u0002¢\u0006\u0004\b$\u0010%R\u001b\u0010+\u001a\u00020&8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*R\u0014\u0010/\u001a\u00020,8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.R\u0018\u00102\u001a\u0004\u0018\u00010!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u00101R\u0018\u00105\u001a\u0004\u0018\u0001038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u00104R$\u00108\u001a\u0010\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u00107¨\u0006:"}, m19802d2 = {"Lcom/adguard/android/ui/fragment/tv/TvDialogLicenseKeyFragment;", "LG3/b;", "<init>", "()V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "Lm6/E;", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "m", "()Landroid/view/View;", "", Action.KEY_ATTRIBUTE, "x", "(Ljava/lang/String;)V", "A", "LF4/a;", "", "Lcom/adguard/android/ui/fragment/tv/TvDialogLicenseKeyFragment$a;", "C", "()LF4/a;", "value", "", "y", "(Ljava/lang/String;)Z", "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;", "", "textId", "D", "(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;I)V", "Lb2/x;", "j", "Lm6/g;", "z", "()Lb2/x;", "vm", "Lf4/e;", "k", "Lf4/e;", "softInputAssistant", "l", "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;", "keyInput", "Lcom/adguard/mobile/multikit/common/ui/view/tv/TvProgressButton;", "Lcom/adguard/mobile/multikit/common/ui/view/tv/TvProgressButton;", "continueButton", "n", "LF4/a;", "stateBox", "a", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class TvDialogLicenseKeyFragment extends TvDialogFragment {

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final Lazy5 vm;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public final TvSoftInputModeAssistant softInputAssistant;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public ConstructLEIT keyInput;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public TvProgressButton continueButton;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public StateBox<Object, EnumC3849a> stateBox;

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.TvDialogLicenseKeyFragment$a */
    /* JADX INFO: compiled from: TvDialogLicenseKeyFragment.kt */
    @Metadata(m19801d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0006\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u00012\u00020\u0002B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004R\u0014\u0010\b\u001a\u00020\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, m19802d2 = {"Lcom/adguard/android/ui/fragment/tv/TvDialogLicenseKeyFragment$a;", "", "Lx2/c;", "<init>", "(Ljava/lang/String;I)V", "", "getDataHash", "()J", "dataHash", "Ready", "InProgress", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public enum EnumC3849a implements DataHashable {
        Ready,
        InProgress;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntries2.m25252a(values());

        public static EnumEntries<EnumC3849a> getEntries() {
            return $ENTRIES;
        }

        public long getDataHash() {
            return ordinal();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.TvDialogLicenseKeyFragment$b */
    /* JADX INFO: compiled from: TvDialogLicenseKeyFragment.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"LH0/d;", "it", "Lm6/E;", "a", "(LH0/d;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C3850b extends Lambda implements Function1<LicenseActivationState, Unit> {
        public C3850b() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m11332a(LicenseActivationState it) {
            ConstructLEIT constructLEIT;
            Intrinsics.m19859f(it, "it");
            StateBox stateBox = TvDialogLicenseKeyFragment.this.stateBox;
            if (stateBox != null) {
                stateBox.m1634a(EnumC3849a.Ready);
            }
            TvProgressButton tvProgressButton = TvDialogLicenseKeyFragment.this.continueButton;
            if (tvProgressButton != null) {
                tvProgressButton.m12476m();
            }
            if (it instanceof LicenseActivationState.Success) {
                TvDialogLicenseKeyFragment.this.dismiss();
                return;
            }
            if (it instanceof LicenseActivationState.LicenseMaxedOut) {
                ConstructLEIT constructLEIT2 = TvDialogLicenseKeyFragment.this.keyInput;
                if (constructLEIT2 != null) {
                    TvDialogLicenseKeyFragment.this.m11328D(constructLEIT2, C5315j.f12690e4);
                    return;
                }
                return;
            }
            if (it instanceof LicenseActivationState.LicenseBlocked) {
                ConstructLEIT constructLEIT3 = TvDialogLicenseKeyFragment.this.keyInput;
                if (constructLEIT3 != null) {
                    TvDialogLicenseKeyFragment.this.m11328D(constructLEIT3, C5315j.f12678c4);
                    return;
                }
                return;
            }
            if (it instanceof LicenseActivationState.LicenseExpired) {
                ConstructLEIT constructLEIT4 = TvDialogLicenseKeyFragment.this.keyInput;
                if (constructLEIT4 != null) {
                    TvDialogLicenseKeyFragment.this.m11328D(constructLEIT4, C5315j.f12684d4);
                    return;
                }
                return;
            }
            if (it instanceof LicenseActivationState.d) {
                ConstructLEIT constructLEIT5 = TvDialogLicenseKeyFragment.this.keyInput;
                if (constructLEIT5 != null) {
                    TvDialogLicenseKeyFragment.this.m11328D(constructLEIT5, C5315j.f12696f4);
                    return;
                }
                return;
            }
            if (!(it instanceof LicenseActivationState.f) || (constructLEIT = TvDialogLicenseKeyFragment.this.keyInput) == null) {
                return;
            }
            TvDialogLicenseKeyFragment.this.m11328D(constructLEIT, C5315j.f12702g4);
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(LicenseActivationState licenseActivationState) {
            m11332a(licenseActivationState);
            return Unit.f18551a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.TvDialogLicenseKeyFragment$c */
    /* JADX INFO: compiled from: TvDialogLicenseKeyFragment.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C3851c extends Lambda implements InterfaceC0107a<Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ ConstructLEIT f10003e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3851c(ConstructLEIT constructLEIT) {
            super(0);
            this.f10003e = constructLEIT;
        }

        @Override // p016B6.InterfaceC0107a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            ConstructEditText editTextView = this.f10003e.getEditTextView();
            if (editTextView != null) {
                EditTextExtensions.m12044a(editTextView);
            }
            ConstructEditText editTextView2 = this.f10003e.getEditTextView();
            if (editTextView2 != null) {
                editTextView2.requestFocus();
            }
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.TvDialogLicenseKeyFragment$d */
    /* JADX INFO: compiled from: TvDialogLicenseKeyFragment.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C3852d extends Lambda implements InterfaceC0107a<Unit> {
        public C3852d() {
            super(0);
        }

        @Override // p016B6.InterfaceC0107a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            FragmentExtensions.m12052g(TvDialogLicenseKeyFragment.this);
            TvProgressButton tvProgressButton = TvDialogLicenseKeyFragment.this.continueButton;
            if (tvProgressButton != null) {
                tvProgressButton.requestFocus();
            }
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.TvDialogLicenseKeyFragment$e */
    /* JADX INFO: compiled from: TvDialogLicenseKeyFragment.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public static final class C3853e implements Observer, FunctionAdapter {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Function1 f10005a;

        public C3853e(Function1 function) {
            Intrinsics.m19859f(function, "function");
            this.f10005a = function;
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof Observer) && (obj instanceof FunctionAdapter)) {
                return Intrinsics.m19854a(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // p522kotlin.jvm.internal.FunctionAdapter
        public final Function<?> getFunctionDelegate() {
            return this.f10005a;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        @Override // androidx.p516lifecycle.Observer
        public final /* synthetic */ void onChanged(Object obj) {
            this.f10005a.invoke(obj);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.TvDialogLicenseKeyFragment$f */
    /* JADX INFO: compiled from: TvDialogLicenseKeyFragment.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"", "it", "Lm6/E;", "invoke", "(Ljava/lang/Object;)V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C3854f extends Lambda implements Function1<Object, Unit> {
        public C3854f() {
            super(1);
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Object obj) {
            invoke2(obj);
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(Object it) {
            Intrinsics.m19859f(it, "it");
            ConstructLEIT constructLEIT = TvDialogLicenseKeyFragment.this.keyInput;
            if (constructLEIT != null) {
                constructLEIT.setEnabled(true);
            }
            TvProgressButton tvProgressButton = TvDialogLicenseKeyFragment.this.continueButton;
            if (tvProgressButton != null) {
                tvProgressButton.setEnabled(true);
            }
            TvProgressButton tvProgressButton2 = TvDialogLicenseKeyFragment.this.continueButton;
            if (tvProgressButton2 != null) {
                tvProgressButton2.m12476m();
            }
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.TvDialogLicenseKeyFragment$g */
    /* JADX INFO: compiled from: TvDialogLicenseKeyFragment.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"", "it", "Lm6/E;", "invoke", "(Ljava/lang/Object;)V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C3855g extends Lambda implements Function1<Object, Unit> {
        public C3855g() {
            super(1);
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Object obj) {
            invoke2(obj);
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(Object it) {
            Intrinsics.m19859f(it, "it");
            ConstructLEIT constructLEIT = TvDialogLicenseKeyFragment.this.keyInput;
            if (constructLEIT != null) {
                constructLEIT.setEnabled(false);
            }
            TvProgressButton tvProgressButton = TvDialogLicenseKeyFragment.this.continueButton;
            if (tvProgressButton != null) {
                tvProgressButton.setEnabled(false);
            }
            TvProgressButton tvProgressButton2 = TvDialogLicenseKeyFragment.this.continueButton;
            if (tvProgressButton2 != null) {
                tvProgressButton2.m12475k();
            }
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.TvDialogLicenseKeyFragment$h */
    /* JADX INFO: compiled from: FragmentExtensions.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Landroidx/lifecycle/ViewModel;", "T", "Landroidx/lifecycle/ViewModelProvider$Factory;", "invoke", "()Landroidx/lifecycle/ViewModelProvider$Factory;", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C3856h extends Lambda implements InterfaceC0107a<ViewModelProvider.Factory> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f10008e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3856h(String str) {
            super(0);
            this.f10008e = str;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p016B6.InterfaceC0107a
        public final ViewModelProvider.Factory invoke() {
            return new ViewModelFactory(this.f10008e, false);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.TvDialogLicenseKeyFragment$i */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/fragment/app/Fragment;", "invoke", "()Landroidx/fragment/app/Fragment;", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C3857i extends Lambda implements InterfaceC0107a<Fragment> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Fragment f10009e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3857i(Fragment fragment) {
            super(0);
            this.f10009e = fragment;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p016B6.InterfaceC0107a
        public final Fragment invoke() {
            return this.f10009e;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.TvDialogLicenseKeyFragment$j */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/ViewModelStoreOwner;", "invoke", "()Landroidx/lifecycle/ViewModelStoreOwner;", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C3858j extends Lambda implements InterfaceC0107a<ViewModelStoreOwner> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC0107a f10010e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3858j(InterfaceC0107a interfaceC0107a) {
            super(0);
            this.f10010e = interfaceC0107a;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p016B6.InterfaceC0107a
        public final ViewModelStoreOwner invoke() {
            return (ViewModelStoreOwner) this.f10010e.invoke();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.TvDialogLicenseKeyFragment$k */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/ViewModelStore;", "invoke", "()Landroidx/lifecycle/ViewModelStore;", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C3859k extends Lambda implements InterfaceC0107a<ViewModelStore> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Lazy5 f10011e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3859k(Lazy5 lazy5) {
            super(0);
            this.f10011e = lazy5;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p016B6.InterfaceC0107a
        public final ViewModelStore invoke() {
            return FragmentViewModelLazy.m26431viewModels$lambda1(this.f10011e).getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.TvDialogLicenseKeyFragment$l */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/viewmodel/CreationExtras;", "invoke", "()Landroidx/lifecycle/viewmodel/CreationExtras;", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C3860l extends Lambda implements InterfaceC0107a<CreationExtras> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC0107a f10012e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Lazy5 f10013i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3860l(InterfaceC0107a interfaceC0107a, Lazy5 lazy5) {
            super(0);
            this.f10012e = interfaceC0107a;
            this.f10013i = lazy5;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p016B6.InterfaceC0107a
        public final CreationExtras invoke() {
            CreationExtras creationExtras;
            InterfaceC0107a interfaceC0107a = this.f10012e;
            if (interfaceC0107a != null && (creationExtras = (CreationExtras) interfaceC0107a.invoke()) != null) {
                return creationExtras;
            }
            ViewModelStoreOwner viewModelStoreOwnerM26431viewModels$lambda1 = FragmentViewModelLazy.m26431viewModels$lambda1(this.f10013i);
            HasDefaultViewModelProviderFactory hasDefaultViewModelProviderFactory = viewModelStoreOwnerM26431viewModels$lambda1 instanceof HasDefaultViewModelProviderFactory ? (HasDefaultViewModelProviderFactory) viewModelStoreOwnerM26431viewModels$lambda1 : null;
            return hasDefaultViewModelProviderFactory != null ? hasDefaultViewModelProviderFactory.getDefaultViewModelCreationExtras() : CreationExtras.Empty.INSTANCE;
        }
    }

    public TvDialogLicenseKeyFragment() {
        C3856h c3856h = new C3856h(null);
        Lazy5 lazy5M21606b = LazyJVM.m21606b(Lazy7.NONE, new C3858j(new C3857i(this)));
        this.vm = FragmentViewModelLazy.createViewModelLazy(this, Reflection.m19809b(TvLogInLicenseKeyViewModel.class), new C3859k(lazy5M21606b), new C3860l(null, lazy5M21606b), c3856h);
        this.softInputAssistant = new TvSoftInputModeAssistant(this);
    }

    /* JADX INFO: renamed from: B */
    public static final void m11319B(TvDialogLicenseKeyFragment this$0, View view) {
        Intrinsics.m19859f(this$0, "this$0");
        ConstructLEIT constructLEIT = this$0.keyInput;
        this$0.m11329x(constructLEIT != null ? constructLEIT.getTrimmedText() : null);
    }

    /* JADX INFO: renamed from: A */
    public final void m11326A() {
        RealTimeLiveData<LicenseActivationState> realTimeLiveDataM9993c = m11331z().m9993c();
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.m19858e(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        realTimeLiveDataM9993c.observe(viewLifecycleOwner, new C3853e(new C3850b()));
    }

    /* JADX INFO: renamed from: C */
    public final StateBox<Object, EnumC3849a> m11327C() {
        StateBoxBuilder stateBoxBuilder = new StateBoxBuilder(new Object());
        EnumC3849a enumC3849a = EnumC3849a.Ready;
        return stateBoxBuilder.m1636a(enumC3849a, new C3854f()).m1636a(EnumC3849a.InProgress, new C3855g()).m1638c(enumC3849a);
    }

    /* JADX INFO: renamed from: D */
    public final void m11328D(ConstructLEIT constructLEIT, @StringRes int i9) {
        constructLEIT.m12271o(i9, 1);
        ConstructEditText editTextView = constructLEIT.getEditTextView();
        if (editTextView != null) {
            editTextView.requestFocus();
        }
    }

    @Override // p193V3.TvFocusableNavigationFragment2
    /* JADX INFO: renamed from: m */
    public View getDisable() {
        return this.keyInput;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.m19859f(inflater, "inflater");
        return inflater.inflate(C5311f.f12467y, container, false);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.m19859f(view, "view");
        super.onViewCreated(view, savedInstanceState);
        TvSoftInputModeAssistant tvSoftInputModeAssistant = this.softInputAssistant;
        View viewFindViewById = view.findViewById(C5310e.f12362q1);
        Intrinsics.m19858e(viewFindViewById, "findViewById(...)");
        tvSoftInputModeAssistant.m14829g(viewFindViewById);
        ConstructLEIT constructLEIT = (ConstructLEIT) view.findViewById(C5310e.f12264K0);
        ConstructEditText editTextView = constructLEIT.getEditTextView();
        if (editTextView != null) {
            editTextView.setFilters(new InputFilter[]{new InputFilter.AllCaps()});
        }
        constructLEIT.setEndIconClickListener(new C3851c(constructLEIT));
        Intrinsics.m19856c(constructLEIT);
        ConstructLEITExtensions.m6308a(constructLEIT, new C3852d());
        this.keyInput = constructLEIT;
        TvProgressButton tvProgressButton = (TvProgressButton) view.findViewById(C5310e.f12312a0);
        tvProgressButton.setOnClickListener(new View.OnClickListener() { // from class: G1.x
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                TvDialogLicenseKeyFragment.m11319B(this.f1431e, view2);
            }
        });
        this.continueButton = tvProgressButton;
        this.stateBox = m11327C();
        m11326A();
    }

    /* JADX INFO: renamed from: x */
    public final void m11329x(String key) {
        if (key == null || !m11330y(key)) {
            ConstructLEIT constructLEIT = this.keyInput;
            if (constructLEIT != null) {
                m11328D(constructLEIT, C5315j.f12622S0);
                return;
            }
            return;
        }
        StateBox<Object, EnumC3849a> stateBox = this.stateBox;
        if (stateBox != null) {
            stateBox.m1634a(EnumC3849a.InProgress);
        }
        m11331z().m9992b(key);
        TvProgressButton tvProgressButton = this.continueButton;
        if (tvProgressButton != null) {
            tvProgressButton.m12475k();
        }
    }

    /* JADX INFO: renamed from: y */
    public final boolean m11330y(String value) {
        return (StringsJVM.m7143y(value) ^ true) && !Strings2.m7164P(value, " ", false, 2, null);
    }

    /* JADX INFO: renamed from: z */
    public final TvLogInLicenseKeyViewModel m11331z() {
        return (TvLogInLicenseKeyViewModel) this.vm.getValue();
    }
}
