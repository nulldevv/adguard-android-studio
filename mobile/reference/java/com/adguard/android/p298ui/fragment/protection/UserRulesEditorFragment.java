package com.adguard.android.p298ui.fragment.protection;

import android.content.Context;
import android.graphics.Rect;
import android.os.Bundle;
import android.text.Editable;
import android.text.Layout;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.graphics.Insets;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentViewModelLazy;
import androidx.navigation.NavController;
import androidx.p562lifecycle.HasDefaultViewModelProviderFactory;
import androidx.p562lifecycle.LifecycleOwner;
import androidx.p562lifecycle.Observer;
import androidx.p562lifecycle.ViewModelProvider;
import androidx.p562lifecycle.ViewModelStore;
import androidx.p562lifecycle.ViewModelStoreOwner;
import androidx.p562lifecycle.viewmodel.CreationExtras;
import com.adguard.android.p298ui.fragment.protection.UserRulesEditorFragment;
import com.adguard.android.p298ui.view.ThumbDraggableVerticalScrollBarScrollView;
import com.adguard.mobile.multikit.common.p300ui.extension.FragmentExtensions;
import com.adguard.mobile.multikit.common.p300ui.view.ConstructEditText;
import com.adguard.mobile.multikit.common.p300ui.view.collapsing.CollapsingView;
import com.adguard.mobile.multikit.common.p300ui.view.construct.ConstructLEIT;
import java.io.Serializable;
import java.util.List;
import p152P1.BackButtonTelemetryTrackingFragment;
import p225W4.ListenerExtensions;
import p233X2.UserFilterType;
import p233X2.UserRulesEditorViewModel;
import p235X4.ViewColorStrategyExtensions;
import p315e.C7990f;
import p315e.C7991g;
import p323e7.Lazy5;
import p323e7.Lazy7;
import p323e7.LazyJVM;
import p323e7.NoWhenBranchMatchedException;
import p323e7.Tuples3;
import p323e7.Unit;
import p334f7.Collections4;
import p334f7.CollectionsJVM;
import p334f7.MapsJVM;
import p334f7._Collections;
import p343g5.Navigation2;
import p343g5.RealTimeLiveData;
import p343g5.SoftInputModeAssistant;
import p488t7.InterfaceC10177a;
import p506v3.ViewModelFactory;
import p528x3.CharSequenceExtensions3;
import p568kotlin.Function;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.FunctionAdapter;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: compiled from: UserRulesEditorFragment.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 >2\u00020\u0001:\u0001?B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\r\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ-\u0010\u0015\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J!\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u00042\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u001a\u0010\u0003J\u000f\u0010\u001b\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u001b\u0010\u0003J\u000f\u0010\u001c\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u001c\u0010\u0003J\u0013\u0010\u001e\u001a\u00020\u000b*\u00020\u001dH\u0002¢\u0006\u0004\b\u001e\u0010\u001fR\u001b\u0010%\u001a\u00020 8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R\u0018\u0010)\u001a\u0004\u0018\u00010&8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010(R\u0018\u0010-\u001a\u0004\u0018\u00010*8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010,R\u0018\u00101\u001a\u0004\u0018\u00010.8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u00100R\u0018\u00105\u001a\u0004\u0018\u0001028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u00104R\u0018\u00109\u001a\u0004\u0018\u0001068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u00108R\u0014\u0010=\u001a\u00020:8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u0010<¨\u0006@"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/protection/UserRulesEditorFragment;", "LP1/j;", "<init>", "()V", "Landroid/view/View;", "rootView", "Le7/E;", "J", "(Landroid/view/View;)V", "Landroid/widget/EditText;", "editText", "", "keyboardHeight", "G", "(Landroid/widget/EditText;I)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onResume", "onPause", "onDestroyView", "LX2/a;", "H", "(LX2/a;)I", "LX2/b;", "m", "Le7/g;", "I", "()LX2/b;", "vm", "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;", "n", "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;", "input", "Landroid/widget/Button;", "o", "Landroid/widget/Button;", "saveButton", "Landroid/widget/TextView;", "p", "Landroid/widget/TextView;", "collapsedTitle", "Lcom/adguard/android/ui/view/ThumbDraggableVerticalScrollBarScrollView;", "q", "Lcom/adguard/android/ui/view/ThumbDraggableVerticalScrollBarScrollView;", "scrollView", "Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;", "r", "Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;", "collapsingView", "Lg5/q;", "s", "Lg5/q;", "softInputModeAssistant", "t", "a", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class UserRulesEditorFragment extends BackButtonTelemetryTrackingFragment {

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public final Lazy5 vm;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public ConstructLEIT input;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public Button saveButton;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    public TextView collapsedTitle;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    public ThumbDraggableVerticalScrollBarScrollView scrollView;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    public CollapsingView collapsingView;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    public final SoftInputModeAssistant softInputModeAssistant;

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.UserRulesEditorFragment$b */
    /* JADX INFO: compiled from: UserRulesEditorFragment.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class C5813b {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f20895a;

        static {
            int[] iArr = new int[UserFilterType.values().length];
            try {
                iArr[UserFilterType.HttpsFilter.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[UserFilterType.DnsFilter.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f20895a = iArr;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.UserRulesEditorFragment$c */
    /* JADX INFO: compiled from: UserRulesEditorFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"LX2/b$b;", "config", "Le7/E;", "c", "(LX2/b$b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5814c extends Lambda implements Function1<UserRulesEditorViewModel.b, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ ImageView f20896e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ UserRulesEditorFragment f20897i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ TextView f20898j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ TextView f20899k;

        /* JADX INFO: renamed from: l */
        public final /* synthetic */ ImageView f20900l;

        /* JADX INFO: renamed from: m */
        public final /* synthetic */ View f20901m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5814c(ImageView imageView, UserRulesEditorFragment userRulesEditorFragment, TextView textView, TextView textView2, ImageView imageView2, View view) {
            super(1);
            this.f20896e = imageView;
            this.f20897i = userRulesEditorFragment;
            this.f20898j = textView;
            this.f20899k = textView2;
            this.f20900l = imageView2;
            this.f20901m = view;
        }

        /* JADX INFO: renamed from: d */
        public static final void m20802d(View view, UserRulesEditorViewModel.b config, View view2) {
            Intrinsics3.m34267g(view, "$view");
            Intrinsics3.m34267g(config, "$config");
            Navigation2 navigation2 = Navigation2.f32346a;
            Context context = view.getContext();
            Intrinsics3.m34266f(context, "getContext(...)");
            Navigation2.m29027F(navigation2, context, config.getRedirectToKbLink(), null, false, 12, null);
        }

        /* JADX INFO: renamed from: e */
        public static final void m20803e(UserRulesEditorFragment this$0, UserRulesEditorViewModel.b config, View view) {
            Editable text;
            String string;
            List<String> listM39811e;
            Intrinsics3.m34267g(this$0, "this$0");
            Intrinsics3.m34267g(config, "$config");
            ConstructLEIT constructLEIT = this$0.input;
            if (constructLEIT == null || (text = constructLEIT.getText()) == null || (string = text.toString()) == null || (listM39811e = CharSequenceExtensions3.m39811e(string, "\n", false, 2, null)) == null) {
                return;
            }
            config.m13423f().invoke(listM39811e);
            NavController navControllerM23994c = FragmentExtensions.m23994c(this$0);
            if (navControllerM23994c != null) {
                navControllerM23994c.popBackStack();
            }
        }

        /* JADX INFO: renamed from: c */
        public final void m20804c(final UserRulesEditorViewModel.b config) {
            Intrinsics3.m34267g(config, "config");
            ImageView imageView = this.f20896e;
            if (imageView != null) {
                ViewColorStrategyExtensions.m13526g(imageView, config.getColorStrategy());
            }
            String string = this.f20897i.getString(config.getFragmentTitle());
            Intrinsics3.m34266f(string, "getString(...)");
            this.f20898j.setText(config.getFragmentTitle());
            TextView textView = this.f20897i.collapsedTitle;
            if (textView != null) {
                textView.setText(string);
            }
            this.f20899k.setText(config.getFragmentSummary());
            ImageView imageView2 = this.f20900l;
            final View view = this.f20901m;
            imageView2.setOnClickListener(new View.OnClickListener() { // from class: d2.t
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    UserRulesEditorFragment.C5814c.m20802d(view, config, view2);
                }
            });
            ConstructLEIT constructLEIT = this.f20897i.input;
            if (constructLEIT != null) {
                constructLEIT.setText(_Collections.m28223u0(config.m13418a(), "\n", null, null, 0, null, null, 62, null));
            }
            Button button = this.f20897i.saveButton;
            if (button != null) {
                final UserRulesEditorFragment userRulesEditorFragment = this.f20897i;
                button.setOnClickListener(new View.OnClickListener() { // from class: d2.u
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        UserRulesEditorFragment.C5814c.m20803e(userRulesEditorFragment, config, view2);
                    }
                });
            }
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(UserRulesEditorViewModel.b bVar) {
            m20804c(bVar);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.UserRulesEditorFragment$d */
    /* JADX INFO: compiled from: UserRulesEditorFragment.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class C5815d implements Observer, FunctionAdapter {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Function1 f20902a;

        public C5815d(Function1 function) {
            Intrinsics3.m34267g(function, "function");
            this.f20902a = function;
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof Observer) && (obj instanceof FunctionAdapter)) {
                return Intrinsics3.m34262b(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // p568kotlin.jvm.internal.FunctionAdapter
        public final Function<?> getFunctionDelegate() {
            return this.f20902a;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        @Override // androidx.p562lifecycle.Observer
        public final /* synthetic */ void onChanged(Object obj) {
            this.f20902a.invoke(obj);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.UserRulesEditorFragment$e */
    /* JADX INFO: compiled from: UserRulesEditorFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lcom/adguard/mobile/multikit/common/ui/view/ConstructEditText;", "it", "Le7/E;", "a", "(Lcom/adguard/mobile/multikit/common/ui/view/ConstructEditText;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5816e extends Lambda implements Function1<ConstructEditText, Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Insets f20904i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ Insets f20905j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5816e(Insets insets, Insets insets2) {
            super(1);
            this.f20904i = insets;
            this.f20905j = insets2;
        }

        /* JADX INFO: renamed from: a */
        public final void m20805a(ConstructEditText it) {
            Intrinsics3.m34267g(it, "it");
            UserRulesEditorFragment.this.m20795G(it, this.f20904i.bottom - this.f20905j.bottom);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(ConstructEditText constructEditText) {
            m20805a(constructEditText);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.UserRulesEditorFragment$f */
    /* JADX INFO: compiled from: FragmentExtensions.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "T", "Landroidx/lifecycle/ViewModelProvider$Factory;", "invoke", "()Landroidx/lifecycle/ViewModelProvider$Factory;", "v3/r", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5817f extends Lambda implements InterfaceC10177a<ViewModelProvider.Factory> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f20906e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5817f(String str) {
            super(0);
            this.f20906e = str;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final ViewModelProvider.Factory invoke() {
            return new ViewModelFactory(this.f20906e, false);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.UserRulesEditorFragment$g */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/fragment/app/Fragment;", "invoke", "()Landroidx/fragment/app/Fragment;", "v3/n", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5818g extends Lambda implements InterfaceC10177a<Fragment> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Fragment f20907e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5818g(Fragment fragment) {
            super(0);
            this.f20907e = fragment;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final Fragment invoke() {
            return this.f20907e;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.UserRulesEditorFragment$h */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/ViewModelStoreOwner;", "invoke", "()Landroidx/lifecycle/ViewModelStoreOwner;", "v3/o", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5819h extends Lambda implements InterfaceC10177a<ViewModelStoreOwner> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC10177a f20908e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5819h(InterfaceC10177a interfaceC10177a) {
            super(0);
            this.f20908e = interfaceC10177a;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final ViewModelStoreOwner invoke() {
            return (ViewModelStoreOwner) this.f20908e.invoke();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.UserRulesEditorFragment$i */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/ViewModelStore;", "invoke", "()Landroidx/lifecycle/ViewModelStore;", "v3/p", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5820i extends Lambda implements InterfaceC10177a<ViewModelStore> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Lazy5 f20909e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5820i(Lazy5 lazy5) {
            super(0);
            this.f20909e = lazy5;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final ViewModelStore invoke() {
            return FragmentViewModelLazy.m40906viewModels$lambda1(this.f20909e).getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.UserRulesEditorFragment$j */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/viewmodel/CreationExtras;", "invoke", "()Landroidx/lifecycle/viewmodel/CreationExtras;", "v3/q", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5821j extends Lambda implements InterfaceC10177a<CreationExtras> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC10177a f20910e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Lazy5 f20911i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5821j(InterfaceC10177a interfaceC10177a, Lazy5 lazy5) {
            super(0);
            this.f20910e = interfaceC10177a;
            this.f20911i = lazy5;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final CreationExtras invoke() {
            CreationExtras creationExtras;
            InterfaceC10177a interfaceC10177a = this.f20910e;
            if (interfaceC10177a != null && (creationExtras = (CreationExtras) interfaceC10177a.invoke()) != null) {
                return creationExtras;
            }
            ViewModelStoreOwner viewModelStoreOwnerM40906viewModels$lambda1 = FragmentViewModelLazy.m40906viewModels$lambda1(this.f20911i);
            HasDefaultViewModelProviderFactory hasDefaultViewModelProviderFactory = viewModelStoreOwnerM40906viewModels$lambda1 instanceof HasDefaultViewModelProviderFactory ? (HasDefaultViewModelProviderFactory) viewModelStoreOwnerM40906viewModels$lambda1 : null;
            return hasDefaultViewModelProviderFactory != null ? hasDefaultViewModelProviderFactory.getDefaultViewModelCreationExtras() : CreationExtras.Empty.INSTANCE;
        }
    }

    public UserRulesEditorFragment() {
        C5817f c5817f = new C5817f(null);
        Lazy5 lazy5M27661a = LazyJVM.m27661a(Lazy7.NONE, new C5819h(new C5818g(this)));
        this.vm = FragmentViewModelLazy.createViewModelLazy(this, Reflection.m34216b(UserRulesEditorViewModel.class), new C5820i(lazy5M27661a), new C5821j(null, lazy5M27661a), c5817f);
        this.softInputModeAssistant = new SoftInputModeAssistant(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: G */
    public final void m20795G(EditText editText, int keyboardHeight) {
        Layout layout;
        int selectionStart;
        if (editText.isFocused() && (layout = editText.getLayout()) != null && (selectionStart = editText.getSelectionStart()) >= 0) {
            int lineForOffset = layout.getLineForOffset(selectionStart);
            editText.requestRectangleOnScreen(new Rect(0, layout.getLineTop(lineForOffset), editText.getWidth(), layout.getLineBottom(lineForOffset) + keyboardHeight));
        }
    }

    /* JADX INFO: renamed from: J */
    private final void m20796J(View rootView) {
        final ConstructLEIT constructLEIT;
        final Button button = this.saveButton;
        if (button == null || (constructLEIT = this.input) == null) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = button.getLayoutParams();
        final ConstraintLayout.LayoutParams layoutParams2 = layoutParams instanceof ConstraintLayout.LayoutParams ? (ConstraintLayout.LayoutParams) layoutParams : null;
        if (layoutParams2 == null) {
            return;
        }
        final int i10 = ((ViewGroup.MarginLayoutParams) layoutParams2).bottomMargin;
        ViewCompat.setOnApplyWindowInsetsListener(rootView, new OnApplyWindowInsetsListener() { // from class: d2.s
            @Override // androidx.core.view.OnApplyWindowInsetsListener
            public final WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
                return UserRulesEditorFragment.m20797K(layoutParams2, i10, button, constructLEIT, this, view, windowInsetsCompat);
            }
        });
    }

    /* JADX INFO: renamed from: K */
    public static final WindowInsetsCompat m20797K(ConstraintLayout.LayoutParams saveButtonLp, int i10, Button saveButton, ConstructLEIT input, UserRulesEditorFragment this$0, View view, WindowInsetsCompat windowInsets) {
        Intrinsics3.m34267g(saveButtonLp, "$saveButtonLp");
        Intrinsics3.m34267g(saveButton, "$saveButton");
        Intrinsics3.m34267g(input, "$input");
        Intrinsics3.m34267g(this$0, "this$0");
        Intrinsics3.m34267g(view, "<anonymous parameter 0>");
        Intrinsics3.m34267g(windowInsets, "windowInsets");
        Insets insets = windowInsets.getInsets(WindowInsetsCompat.Type.ime());
        Intrinsics3.m34266f(insets, "getInsets(...)");
        Insets insets2 = windowInsets.getInsets(WindowInsetsCompat.Type.systemBars());
        Intrinsics3.m34266f(insets2, "getInsets(...)");
        Insets insets3 = windowInsets.getInsets(WindowInsetsCompat.Type.navigationBars());
        Intrinsics3.m34266f(insets3, "getInsets(...)");
        int i11 = insets.bottom;
        if (i11 > 0) {
            i10 = Math.max((i11 - insets3.bottom) - insets2.bottom, 0);
        }
        ((ViewGroup.MarginLayoutParams) saveButtonLp).bottomMargin = i10;
        saveButton.setLayoutParams(saveButtonLp);
        ConstructEditText editTextView = input.getEditTextView();
        if (editTextView != null) {
            ListenerExtensions.m13000b(editTextView, this$0.new C5816e(insets, insets3));
        }
        return windowInsets;
    }

    /* JADX INFO: renamed from: H */
    public final int m20798H(UserFilterType userFilterType) {
        int i10 = C5813b.f20895a[userFilterType.ordinal()];
        if (i10 == 1) {
            return C7991g.f28184H3;
        }
        if (i10 == 2) {
            return C7991g.f28354i3;
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX INFO: renamed from: I */
    public final UserRulesEditorViewModel m20799I() {
        return (UserRulesEditorViewModel) this.vm.getValue();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics3.m34267g(inflater, "inflater");
        return inflater.inflate(C7991g.f28416r2, container, false);
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        FragmentExtensions.m23997f(this);
        super.onDestroyView();
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        this.softInputModeAssistant.m29079p();
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        this.softInputModeAssistant.m29074k();
    }

    @Override // p152P1.BackButtonTelemetryTrackingFragment, com.adguard.android.p298ui.fragment.BackButtonFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics3.m34267g(view, "view");
        super.onViewCreated(view, savedInstanceState);
        Bundle arguments = getArguments();
        ConstructLEIT constructLEIT = null;
        Serializable serializable = arguments != null ? arguments.getSerializable("user_filter_mode") : null;
        UserFilterType userFilterType = serializable instanceof UserFilterType ? (UserFilterType) serializable : null;
        if (userFilterType == null) {
            FragmentExtensions.m23993b(this, false, null, 3, null);
            return;
        }
        ((LinearLayout) view.findViewById(C7990f.f27654I5)).addView(getLayoutInflater().inflate(m20798H(userFilterType), (ViewGroup) null));
        TextView textView = (TextView) view.findViewById(C7990f.f28133z9);
        TextView textView2 = (TextView) view.findViewById(C7990f.f27990m9);
        ImageView imageView = (ImageView) view.findViewById(C7990f.f27608E3);
        ImageView imageView2 = (ImageView) view.findViewById(C7990f.f27797V5);
        this.saveButton = (Button) view.findViewById(C7990f.f28077u8);
        this.collapsedTitle = (TextView) view.findViewById(C7990f.f27972l2);
        this.scrollView = (ThumbDraggableVerticalScrollBarScrollView) view.findViewById(C7990f.f28121y8);
        this.collapsingView = (CollapsingView) view.findViewById(C7990f.f27983m2);
        ThumbDraggableVerticalScrollBarScrollView thumbDraggableVerticalScrollBarScrollView = this.scrollView;
        if (thumbDraggableVerticalScrollBarScrollView != null) {
            thumbDraggableVerticalScrollBarScrollView.setFastScrollEnabled(true);
        }
        SoftInputModeAssistant.m29068r(this.softInputModeAssistant, null, 1, null);
        ConstructLEIT constructLEIT2 = (ConstructLEIT) view.findViewById(C7990f.f27888d6);
        if (constructLEIT2 != null) {
            ConstructEditText editTextView = constructLEIT2.getEditTextView();
            if (editTextView != null) {
                editTextView.setMinLines(6);
            }
            constructLEIT = constructLEIT2;
        }
        this.input = constructLEIT;
        RealTimeLiveData<UserRulesEditorViewModel.b> realTimeLiveDataM13414g = m20799I().m13414g();
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics3.m34266f(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        realTimeLiveDataM13414g.observe(viewLifecycleOwner, new C5815d(new C5814c(imageView2, this, textView, textView2, imageView, view)));
        m20796J(view);
        CollapsingView collapsingView = this.collapsingView;
        if (collapsingView != null) {
            CollapsingView.FadeStrategy fadeStrategy = CollapsingView.FadeStrategy.FadeInFadeOut;
            collapsingView.m24223i(MapsJVM.m28275e(Tuples3.m27680a(fadeStrategy, CollectionsJVM.m28616e(Integer.valueOf(C7990f.f27972l2)))), MapsJVM.m28275e(Tuples3.m27680a(fadeStrategy, Collections4.m28627p(Integer.valueOf(C7990f.f27654I5), Integer.valueOf(C7990f.f27990m9)))));
        }
        m20799I().m13415j(userFilterType);
    }
}
