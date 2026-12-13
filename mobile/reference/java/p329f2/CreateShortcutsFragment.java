package p329f2;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.text.HtmlCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentViewModelLazy;
import androidx.p562lifecycle.LifecycleOwner;
import androidx.p562lifecycle.Observer;
import androidx.p562lifecycle.ViewModelProvider;
import androidx.p562lifecycle.ViewModelStore;
import androidx.p562lifecycle.viewmodel.CreationExtras;
import com.adguard.android.p298ui.viewmodel.browser.BrowserViewModel;
import java.util.Arrays;
import p026C5.OptionalHolder;
import p103K2.BrowserHomeConfiguration;
import p255Z4.NavigationFragment;
import p315e.C7990f;
import p315e.C7991g;
import p315e.C7996l;
import p323e7.Lazy5;
import p323e7.Unit;
import p343g5.RealTimeLiveData;
import p354h5.Animation;
import p385k3.DeviceName;
import p488t7.InterfaceC10177a;
import p505v2.RelatedToCreateShorcutXiaomiExtensions;
import p505v2.RelatedToCreateShortcutXiaomi;
import p506v3.ViewModelFactory;
import p568kotlin.Function;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.FunctionAdapter;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: f2.t, reason: use source file name */
/* JADX INFO: compiled from: CreateShortcutsFragment.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J-\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\f\u0010\rJ!\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u001b\u0010\u001a\u001a\u00020\u00158BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001b"}, m34209d2 = {"Lf2/t;", "LZ4/k;", "Lv2/w;", "<init>", "()V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "Le7/E;", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "", "v", "()Z", "Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;", "j", "Le7/g;", "z", "()Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;", "vm", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class CreateShortcutsFragment extends NavigationFragment implements RelatedToCreateShortcutXiaomi {

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final Lazy5 vm = FragmentViewModelLazy.createViewModelLazy(this, Reflection.m34216b(BrowserViewModel.class), new d(this), new e(null, this), new c(null));

    /* JADX INFO: renamed from: f2.t$a */
    /* JADX INFO: compiled from: CreateShortcutsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"LC5/b;", "LK2/a;", "holder", "Le7/E;", "b", "(LC5/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class a extends Lambda implements Function1<OptionalHolder<BrowserHomeConfiguration>, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ View f31799e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ View f31800i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ View f31801j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ CreateShortcutsFragment f31802k;

        /* JADX INFO: renamed from: f2.t$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: CreateShortcutsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class C11580a extends Lambda implements InterfaceC10177a<Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ CreateShortcutsFragment f31803e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C11580a(CreateShortcutsFragment createShortcutsFragment) {
                super(0);
                this.f31803e = createShortcutsFragment;
            }

            @Override // p488t7.InterfaceC10177a
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f31232a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                this.f31803e.m28113z().m23575f1();
            }
        }

        /* JADX INFO: renamed from: f2.t$a$b */
        /* JADX INFO: compiled from: CreateShortcutsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements InterfaceC10177a<Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ CreateShortcutsFragment f31804e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(CreateShortcutsFragment createShortcutsFragment) {
                super(0);
                this.f31804e = createShortcutsFragment;
            }

            @Override // p488t7.InterfaceC10177a
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f31232a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                this.f31804e.m28113z().m23541M0();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(View view, View view2, View view3, CreateShortcutsFragment createShortcutsFragment) {
            super(1);
            this.f31799e = view;
            this.f31800i = view2;
            this.f31801j = view3;
            this.f31802k = createShortcutsFragment;
        }

        /* JADX INFO: renamed from: c */
        public static final void m28115c(CreateShortcutsFragment this$0, boolean z9, View view, View view2) {
            Intrinsics3.m34267g(this$0, "this$0");
            FragmentActivity activity = this$0.getActivity();
            if (activity == null || !z9) {
                this$0.m28113z().m23541M0();
            } else {
                Intrinsics3.m34264d(view);
                RelatedToCreateShorcutXiaomiExtensions.m39247c(this$0, activity, view, new C11580a(this$0), new b(this$0));
            }
        }

        /* JADX INFO: renamed from: b */
        public final void m28116b(OptionalHolder<BrowserHomeConfiguration> holder) {
            Intrinsics3.m34267g(holder, "holder");
            BrowserHomeConfiguration browserHomeConfigurationM1363a = holder.m1363a();
            if (browserHomeConfigurationM1363a == null) {
                return;
            }
            BrowserHomeConfiguration.a.b bVar = browserHomeConfigurationM1363a instanceof BrowserHomeConfiguration.a.b ? (BrowserHomeConfiguration.a.b) browserHomeConfigurationM1363a : null;
            final boolean z9 = false;
            if (bVar != null && bVar.getCanShowCreateShortcutXiaomiDialog()) {
                z9 = true;
            }
            final View view = this.f31799e;
            final CreateShortcutsFragment createShortcutsFragment = this.f31802k;
            view.setOnClickListener(new View.OnClickListener() { // from class: f2.s
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    CreateShortcutsFragment.a.m28115c(createShortcutsFragment, z9, view, view2);
                }
            });
            Animation.m29563p(Animation.f32811a, this.f31800i, this.f31801j, null, 4, null);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(OptionalHolder<BrowserHomeConfiguration> optionalHolder) {
            m28116b(optionalHolder);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: f2.t$b */
    /* JADX INFO: compiled from: CreateShortcutsFragment.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class b implements Observer, FunctionAdapter {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Function1 f31805a;

        public b(Function1 function) {
            Intrinsics3.m34267g(function, "function");
            this.f31805a = function;
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof Observer) && (obj instanceof FunctionAdapter)) {
                return Intrinsics3.m34262b(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // p568kotlin.jvm.internal.FunctionAdapter
        public final Function<?> getFunctionDelegate() {
            return this.f31805a;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        @Override // androidx.p562lifecycle.Observer
        public final /* synthetic */ void onChanged(Object obj) {
            this.f31805a.invoke(obj);
        }
    }

    /* JADX INFO: renamed from: f2.t$c */
    /* JADX INFO: compiled from: FragmentExtensions.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "T", "Landroidx/lifecycle/ViewModelProvider$Factory;", "invoke", "()Landroidx/lifecycle/ViewModelProvider$Factory;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class c extends Lambda implements InterfaceC10177a<ViewModelProvider.Factory> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f31806e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(String str) {
            super(0);
            this.f31806e = str;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final ViewModelProvider.Factory invoke() {
            return new ViewModelFactory(this.f31806e, false);
        }
    }

    /* JADX INFO: renamed from: f2.t$d */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/ViewModelStore;", "invoke", "()Landroidx/lifecycle/ViewModelStore;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class d extends Lambda implements InterfaceC10177a<ViewModelStore> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Fragment f31807e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(Fragment fragment) {
            super(0);
            this.f31807e = fragment;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final ViewModelStore invoke() {
            ViewModelStore viewModelStore = this.f31807e.requireActivity().getViewModelStore();
            Intrinsics3.m34266f(viewModelStore, "requireActivity().viewModelStore");
            return viewModelStore;
        }
    }

    /* JADX INFO: renamed from: f2.t$e */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/viewmodel/CreationExtras;", "invoke", "()Landroidx/lifecycle/viewmodel/CreationExtras;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class e extends Lambda implements InterfaceC10177a<CreationExtras> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC10177a f31808e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Fragment f31809i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(InterfaceC10177a interfaceC10177a, Fragment fragment) {
            super(0);
            this.f31808e = interfaceC10177a;
            this.f31809i = fragment;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final CreationExtras invoke() {
            CreationExtras creationExtras;
            InterfaceC10177a interfaceC10177a = this.f31808e;
            if (interfaceC10177a != null && (creationExtras = (CreationExtras) interfaceC10177a.invoke()) != null) {
                return creationExtras;
            }
            CreationExtras defaultViewModelCreationExtras = this.f31809i.requireActivity().getDefaultViewModelCreationExtras();
            Intrinsics3.m34266f(defaultViewModelCreationExtras, "requireActivity().defaultViewModelCreationExtras");
            return defaultViewModelCreationExtras;
        }
    }

    /* JADX INFO: renamed from: A */
    public static final void m28108A(CreateShortcutsFragment this$0, View view) {
        Intrinsics3.m34267g(this$0, "this$0");
        this$0.m28113z().m23541M0();
    }

    /* JADX INFO: renamed from: B */
    public static final void m28109B(CreateShortcutsFragment this$0, View view) {
        Intrinsics3.m34267g(this$0, "this$0");
        this$0.m28113z().m23541M0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: z */
    public final BrowserViewModel m28113z() {
        return (BrowserViewModel) this.vm.getValue();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics3.m34267g(inflater, "inflater");
        return inflater.inflate(C7991g.f28456x0, container, false);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics3.m34267g(view, "view");
        super.onViewCreated(view, savedInstanceState);
        View viewFindViewById = view.findViewById(C7990f.f28071u2);
        Intrinsics3.m34266f(viewFindViewById, "findViewById(...)");
        View viewFindViewById2 = view.findViewById(C7990f.f28109x7);
        Intrinsics3.m34266f(viewFindViewById2, "findViewById(...)");
        View viewFindViewById3 = view.findViewById(C7990f.f27990m9);
        Intrinsics3.m34266f(viewFindViewById3, "findViewById(...)");
        TextView textView = (TextView) viewFindViewById3;
        View viewFindViewById4 = view.findViewById(C7990f.f27939i2);
        Intrinsics3.m34266f(viewFindViewById4, "findViewById(...)");
        ImageView imageView = (ImageView) viewFindViewById4;
        View viewFindViewById5 = view.findViewById(C7990f.f27643H5);
        Context context = view.getContext();
        Intrinsics3.m34266f(context, "getContext(...)");
        int i10 = C7996l.f29854f5;
        textView.setText(i10 == 0 ? null : HtmlCompat.fromHtml(context.getString(i10, Arrays.copyOf(new Object[0], 0)), 63));
        imageView.setOnClickListener(new View.OnClickListener() { // from class: f2.q
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                CreateShortcutsFragment.m28108A(this.f31793e, view2);
            }
        });
        if (!DeviceName.INSTANCE.m33757c()) {
            viewFindViewById5.setOnClickListener(new View.OnClickListener() { // from class: f2.r
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    CreateShortcutsFragment.m28109B(this.f31794e, view2);
                }
            });
            Animation.m29563p(Animation.f32811a, viewFindViewById2, viewFindViewById, null, 4, null);
            return;
        }
        RealTimeLiveData<OptionalHolder<BrowserHomeConfiguration>> realTimeLiveDataM23582j0 = m28113z().m23582j0();
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics3.m34266f(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        realTimeLiveDataM23582j0.observe(viewLifecycleOwner, new b(new a(viewFindViewById5, viewFindViewById2, viewFindViewById, this)));
        m28113z().m23551T0();
    }

    @Override // p255Z4.NavigationFragment
    /* JADX INFO: renamed from: v */
    public boolean mo14048v() {
        m28113z().m23541M0();
        return true;
    }
}
