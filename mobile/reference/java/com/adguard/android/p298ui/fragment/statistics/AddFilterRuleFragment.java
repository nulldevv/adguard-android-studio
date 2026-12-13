package com.adguard.android.p298ui.fragment.statistics;

import android.content.Context;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.StringRes;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentViewModelLazy;
import androidx.navigation.NavBackStackEntry;
import androidx.navigation.NavController;
import androidx.p562lifecycle.HasDefaultViewModelProviderFactory;
import androidx.p562lifecycle.LifecycleOwner;
import androidx.p562lifecycle.SavedStateHandle;
import androidx.p562lifecycle.ViewModelProvider;
import androidx.p562lifecycle.ViewModelStore;
import androidx.p562lifecycle.ViewModelStoreOwner;
import androidx.p562lifecycle.viewmodel.CreationExtras;
import androidx.recyclerview.widget.RecyclerView;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import com.adguard.android.p298ui.fragment.statistics.AddFilterRuleFragment;
import com.adguard.mobile.multikit.common.p300ui.extension.FragmentExtensions;
import com.adguard.mobile.multikit.common.p300ui.extension.LifecycleOwnerExtensions2;
import com.adguard.mobile.multikit.common.p300ui.view.AnimationView;
import com.adguard.mobile.multikit.common.p300ui.view.ConstructEditText;
import com.adguard.mobile.multikit.common.p300ui.view.construct.ConstructCTI;
import com.adguard.mobile.multikit.common.p300ui.view.construct.ConstructLEIT;
import com.adguard.mobile.multikit.common.p300ui.view.construct.ConstructRTI;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p026C5.C0280c;
import p026C5.Holder;
import p193T2.RuleModifier;
import p193T2.RuleType2;
import p225W4.ShadowExtensions2;
import p255Z4.NavigationTelemetryTrackingFragment;
import p315e.C7990f;
import p315e.C7991g;
import p315e.C7996l;
import p323e7.Lazy5;
import p323e7.Lazy7;
import p323e7.LazyJVM;
import p323e7.NoWhenBranchMatchedException;
import p323e7.Tuples3;
import p323e7.Unit;
import p334f7.Collections4;
import p334f7.Iterables2;
import p343g5.SoftInputModeAssistant;
import p354h5.Animation;
import p488t7.InterfaceC10177a;
import p488t7.InterfaceC10191o;
import p506v3.ViewModelFactory;
import p528x3.CollectionExtensions;
import p554I2.AddFilterRuleViewModel;
import p557N4.AbstractC1350S;
import p557N4.C1377o;
import p557N4.C1387y;
import p557N4.DividerHandlers;
import p557N4.LinearRecyclerPackager;
import p557N4.LinearRecyclerPackager2;
import p557N4.RecyclerAdapter;
import p557N4.RecyclerAssistant;
import p557N4.UniversalViewHolder;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: compiled from: AddFilterRuleFragment.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\u0093\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t*\u0001@\u0018\u0000 H2\u00020\u0001:\u0004IJKLB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\n\u001a\u00020\t2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\u000bJ-\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0006\u0010\r\u001a\u00020\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J!\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0019\u0010\u0003J\u000f\u0010\u001a\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u001a\u0010\u0003J\u000f\u0010\u001b\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u001b\u0010\u0003J\u001b\u0010 \u001a\u00020\u001f*\u00020\u001c2\u0006\u0010\u001e\u001a\u00020\u001dH\u0002¢\u0006\u0004\b \u0010!J\u0013\u0010$\u001a\u00020#*\u00020\"H\u0003¢\u0006\u0004\b$\u0010%R\u001b\u0010+\u001a\u00020&8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*R\u0018\u0010.\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010-R\u0018\u00102\u001a\u0004\u0018\u00010/8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u00101R\u0018\u00106\u001a\u0004\u0018\u0001038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u00105R\u0018\u0010:\u001a\u0004\u0018\u0001078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b8\u00109R\u0018\u0010=\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b;\u0010<R\u001c\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b>\u0010?R\u0014\u0010C\u001a\u00020@8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bA\u0010BR\u0014\u0010G\u001a\u00020D8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bE\u0010F¨\u0006M"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/statistics/AddFilterRuleFragment;", "LZ4/m;", "<init>", "()V", "LC5/c;", "LI2/f$a;", "configurationHolder", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "LN4/Q;", "Q", "(LC5/c;Landroidx/recyclerview/widget/RecyclerView;)LN4/Q;", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "Le7/E;", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onResume", "onPause", "onDestroyView", "LT2/i;", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "", "M", "(LT2/i;Landroid/content/Context;)Ljava/lang/String;", "LT2/k;", "", "L", "(LT2/k;)I", "LI2/f;", "k", "Le7/g;", "N", "()LI2/f;", "vm", "l", "LN4/Q;", "recyclerAssistant", "Landroid/widget/Button;", "m", "Landroid/widget/Button;", "button", "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;", "n", "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;", "editorView", "Landroid/widget/TextView;", "o", "Landroid/widget/TextView;", "headerTitle", "p", "Landroid/view/View;", "scrollContainer", "q", "LC5/c;", "com/adguard/android/ui/fragment/statistics/AddFilterRuleFragment$f", "r", "Lcom/adguard/android/ui/fragment/statistics/AddFilterRuleFragment$f;", "editorListener", "Lg5/q;", "s", "Lg5/q;", "softInputModeAssistant", "t", "a", "b", "c", DateTokenConverter.CONVERTER_KEY, "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class AddFilterRuleFragment extends NavigationTelemetryTrackingFragment {

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public final Lazy5 vm;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public RecyclerAssistant recyclerAssistant;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public Button button;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public ConstructLEIT editorView;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public TextView headerTitle;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    public View scrollContainer;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    public C0280c<AddFilterRuleViewModel.Configuration> configurationHolder;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    public final C6323f editorListener;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    public final SoftInputModeAssistant softInputModeAssistant;

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.AddFilterRuleFragment$b */
    /* JADX INFO: compiled from: AddFilterRuleFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\b\b\u0082\u0004\u0018\u00002\f\u0012\b\u0012\u00060\u0000R\u00020\u00020\u0001B\u001d\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u001a\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\r¨\u0006\u000e"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/statistics/AddFilterRuleFragment$b;", "LN4/o;", "Lcom/adguard/android/ui/fragment/statistics/AddFilterRuleFragment;", "LI2/f$c;", "item", "LC5/a;", "", "enabled", "<init>", "(Lcom/adguard/android/ui/fragment/statistics/AddFilterRuleFragment;LI2/f$c;LC5/a;)V", "g", "LI2/f$c;", "h", "LC5/a;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public final class C6319b extends C1377o<C6319b> {

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        public final AddFilterRuleViewModel.ModifierItem item;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata */
        public final Holder<Boolean> enabled;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ AddFilterRuleFragment f23067i;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.AddFilterRuleFragment$b$a */
        /* JADX INFO: compiled from: AddFilterRuleFragment.kt */
        @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"LN4/e0$a;", "LN4/e0;", "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructCTI;", "view", "LN4/P$b;", "LN4/P;", "<anonymous parameter 1>", "Le7/E;", "a", "(LN4/e0$a;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructCTI;LN4/P$b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10191o<UniversalViewHolder.a, ConstructCTI, RecyclerAdapter.b, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ AddFilterRuleFragment f23068e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ AddFilterRuleViewModel.ModifierItem f23069i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ Holder<Boolean> f23070j;

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.AddFilterRuleFragment$b$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: AddFilterRuleFragment.kt */
            @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "isChecked", "Le7/E;", "a", "(Z)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class C11466a extends Lambda implements Function1<Boolean, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ AddFilterRuleFragment f23071e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ AddFilterRuleViewModel.ModifierItem f23072i;

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ Holder<Boolean> f23073j;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C11466a(AddFilterRuleFragment addFilterRuleFragment, AddFilterRuleViewModel.ModifierItem modifierItem, Holder<Boolean> holder) {
                    super(1);
                    this.f23071e = addFilterRuleFragment;
                    this.f23072i = modifierItem;
                    this.f23073j = holder;
                }

                /* JADX INFO: renamed from: a */
                public final void m22262a(boolean z9) {
                    this.f23071e.m22258N().m5665z(this.f23072i.getModifier(), z9);
                    this.f23073j.m1362b(Boolean.valueOf(z9));
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                    m22262a(bool.booleanValue());
                    return Unit.f31232a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(AddFilterRuleFragment addFilterRuleFragment, AddFilterRuleViewModel.ModifierItem modifierItem, Holder<Boolean> holder) {
                super(3);
                this.f23068e = addFilterRuleFragment;
                this.f23069i = modifierItem;
                this.f23070j = holder;
            }

            /* JADX INFO: renamed from: a */
            public final void m22261a(UniversalViewHolder.a aVar, ConstructCTI view, RecyclerAdapter.b bVar) {
                Intrinsics3.m34267g(aVar, "$this$null");
                Intrinsics3.m34267g(view, "view");
                Intrinsics3.m34267g(bVar, "<anonymous parameter 1>");
                AddFilterRuleFragment addFilterRuleFragment = this.f23068e;
                RuleModifier modifier = this.f23069i.getModifier();
                Context context = view.getContext();
                Intrinsics3.m34266f(context, "getContext(...)");
                String strM22257M = addFilterRuleFragment.m22257M(modifier, context);
                view.setMiddleTitle(strM22257M);
                view.m24260t(this.f23069i.getEnabled(), new C11466a(this.f23068e, this.f23069i, this.f23070j));
                view.setCompoundButtonTalkback(strM22257M);
            }

            @Override // p488t7.InterfaceC10191o
            public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, ConstructCTI constructCTI, RecyclerAdapter.b bVar) {
                m22261a(aVar, constructCTI, bVar);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.AddFilterRuleFragment$b$b */
        /* JADX INFO: compiled from: AddFilterRuleFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/statistics/AddFilterRuleFragment$b;", "Lcom/adguard/android/ui/fragment/statistics/AddFilterRuleFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/statistics/AddFilterRuleFragment$b;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<C6319b, Boolean> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ AddFilterRuleViewModel.ModifierItem f23074e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(AddFilterRuleViewModel.ModifierItem modifierItem) {
                super(1);
                this.f23074e = modifierItem;
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C6319b it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.valueOf(Intrinsics3.m34262b(this.f23074e.getModifier(), it.item.getModifier()));
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.AddFilterRuleFragment$b$c */
        /* JADX INFO: compiled from: AddFilterRuleFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/statistics/AddFilterRuleFragment$b;", "Lcom/adguard/android/ui/fragment/statistics/AddFilterRuleFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/statistics/AddFilterRuleFragment$b;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class c extends Lambda implements Function1<C6319b, Boolean> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ Holder<Boolean> f23075e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(Holder<Boolean> holder) {
                super(1);
                this.f23075e = holder;
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C6319b it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.valueOf(this.f23075e.m1361a().booleanValue() == ((Boolean) it.enabled.m1361a()).booleanValue());
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6319b(AddFilterRuleFragment addFilterRuleFragment, AddFilterRuleViewModel.ModifierItem item, Holder<Boolean> enabled) {
            super(new a(addFilterRuleFragment, item, enabled), null, new b(item), new c(enabled), false, 18, null);
            Intrinsics3.m34267g(item, "item");
            Intrinsics3.m34267g(enabled, "enabled");
            this.f23067i = addFilterRuleFragment;
            this.item = item;
            this.enabled = enabled;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.AddFilterRuleFragment$c */
    /* JADX INFO: compiled from: AddFilterRuleFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0006\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/statistics/AddFilterRuleFragment$c;", "LN4/S;", "", "text", "<init>", "(I)V", "g", "I", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class C6320c extends AbstractC1350S<C6320c> {

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        public final int text;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.AddFilterRuleFragment$c$a */
        /* JADX INFO: compiled from: AddFilterRuleFragment.kt */
        @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"LN4/e0$a;", "LN4/e0;", "Landroid/view/View;", "view", "LN4/P$b;", "LN4/P;", "assistant", "Le7/E;", "a", "(LN4/e0$a;Landroid/view/View;LN4/P$b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10191o<UniversalViewHolder.a, View, RecyclerAdapter.b, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ int f23077e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(int i10) {
                super(3);
                this.f23077e = i10;
            }

            /* JADX INFO: renamed from: a */
            public final void m22266a(UniversalViewHolder.a aVar, View view, RecyclerAdapter.b assistant) {
                Intrinsics3.m34267g(aVar, "$this$null");
                Intrinsics3.m34267g(view, "view");
                Intrinsics3.m34267g(assistant, "assistant");
                TextView textView = (TextView) aVar.m8778b(C7990f.f27946i9);
                if (textView != null) {
                    textView.setText(this.f23077e);
                }
            }

            @Override // p488t7.InterfaceC10191o
            public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, View view, RecyclerAdapter.b bVar) {
                m22266a(aVar, view, bVar);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.AddFilterRuleFragment$c$b */
        /* JADX INFO: compiled from: AddFilterRuleFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/statistics/AddFilterRuleFragment$c;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/statistics/AddFilterRuleFragment$c;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<C6320c, Boolean> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ int f23078e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(int i10) {
                super(1);
                this.f23078e = i10;
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C6320c it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.valueOf(this.f23078e == it.text);
            }
        }

        public C6320c(@StringRes int i10) {
            super(C7991g.f28445v3, new a(i10), null, new b(i10), null, false, 52, null);
            this.text = i10;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.AddFilterRuleFragment$d */
    /* JADX INFO: compiled from: AddFilterRuleFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0082\u0004\u0018\u00002\f\u0012\b\u0012\u00060\u0000R\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\b¨\u0006\t"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/statistics/AddFilterRuleFragment$d;", "LN4/y;", "Lcom/adguard/android/ui/fragment/statistics/AddFilterRuleFragment;", "LI2/f$d;", "item", "<init>", "(Lcom/adguard/android/ui/fragment/statistics/AddFilterRuleFragment;LI2/f$d;)V", "g", "LI2/f$d;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public final class C6321d extends C1387y<C6321d> {

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        public final AddFilterRuleViewModel.TemplateItem item;

        /* JADX INFO: renamed from: h */
        public final /* synthetic */ AddFilterRuleFragment f23080h;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.AddFilterRuleFragment$d$a */
        /* JADX INFO: compiled from: AddFilterRuleFragment.kt */
        @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"LN4/e0$a;", "LN4/e0;", "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructRTI;", "view", "LN4/P$b;", "LN4/P;", "<anonymous parameter 1>", "Le7/E;", "a", "(LN4/e0$a;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructRTI;LN4/P$b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10191o<UniversalViewHolder.a, ConstructRTI, RecyclerAdapter.b, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ AddFilterRuleViewModel.TemplateItem f23081e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ AddFilterRuleFragment f23082i;

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.AddFilterRuleFragment$d$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: AddFilterRuleFragment.kt */
            @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "isChecked", "Le7/E;", "a", "(Z)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class C11467a extends Lambda implements Function1<Boolean, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ AddFilterRuleFragment f23083e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ AddFilterRuleViewModel.TemplateItem f23084i;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C11467a(AddFilterRuleFragment addFilterRuleFragment, AddFilterRuleViewModel.TemplateItem templateItem) {
                    super(1);
                    this.f23083e = addFilterRuleFragment;
                    this.f23084i = templateItem;
                }

                /* JADX INFO: renamed from: a */
                public final void m22270a(boolean z9) {
                    if (z9) {
                        this.f23083e.m22258N().m5652A(this.f23084i.getTemplate());
                    }
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                    m22270a(bool.booleanValue());
                    return Unit.f31232a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(AddFilterRuleViewModel.TemplateItem templateItem, AddFilterRuleFragment addFilterRuleFragment) {
                super(3);
                this.f23081e = templateItem;
                this.f23082i = addFilterRuleFragment;
            }

            /* JADX INFO: renamed from: a */
            public final void m22269a(UniversalViewHolder.a aVar, ConstructRTI view, RecyclerAdapter.b bVar) {
                Intrinsics3.m34267g(aVar, "$this$null");
                Intrinsics3.m34267g(view, "view");
                Intrinsics3.m34267g(bVar, "<anonymous parameter 1>");
                view.setMiddleTitle(this.f23081e.getTemplate().getTemplateString());
                view.m24380v(this.f23081e.getSelected(), new C11467a(this.f23082i, this.f23081e));
            }

            @Override // p488t7.InterfaceC10191o
            public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, ConstructRTI constructRTI, RecyclerAdapter.b bVar) {
                m22269a(aVar, constructRTI, bVar);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.AddFilterRuleFragment$d$b */
        /* JADX INFO: compiled from: AddFilterRuleFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/statistics/AddFilterRuleFragment$d;", "Lcom/adguard/android/ui/fragment/statistics/AddFilterRuleFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/statistics/AddFilterRuleFragment$d;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<C6321d, Boolean> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ AddFilterRuleViewModel.TemplateItem f23085e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(AddFilterRuleViewModel.TemplateItem templateItem) {
                super(1);
                this.f23085e = templateItem;
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C6321d it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.valueOf(Intrinsics3.m34262b(this.f23085e.getTemplate().getTemplateString(), it.item.getTemplate().getTemplateString()));
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.AddFilterRuleFragment$d$c */
        /* JADX INFO: compiled from: AddFilterRuleFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/statistics/AddFilterRuleFragment$d;", "Lcom/adguard/android/ui/fragment/statistics/AddFilterRuleFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/statistics/AddFilterRuleFragment$d;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class c extends Lambda implements Function1<C6321d, Boolean> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ AddFilterRuleViewModel.TemplateItem f23086e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(AddFilterRuleViewModel.TemplateItem templateItem) {
                super(1);
                this.f23086e = templateItem;
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C6321d it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.valueOf(this.f23086e.getSelected() == it.item.getSelected());
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6321d(AddFilterRuleFragment addFilterRuleFragment, AddFilterRuleViewModel.TemplateItem item) {
            super(new a(item, addFilterRuleFragment), null, new b(item), new c(item), false, 18, null);
            Intrinsics3.m34267g(item, "item");
            this.f23080h = addFilterRuleFragment;
            this.item = item;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.AddFilterRuleFragment$e */
    /* JADX INFO: compiled from: AddFilterRuleFragment.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class C6322e {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f23087a;

        static {
            int[] iArr = new int[RuleType2.values().length];
            try {
                iArr[RuleType2.Block.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[RuleType2.Whitelist.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f23087a = iArr;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.AddFilterRuleFragment$g */
    /* JADX INFO: compiled from: AddFilterRuleFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"LI2/f$a;", "configuration", "Le7/E;", "a", "(LI2/f$a;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6324g extends Lambda implements Function1<AddFilterRuleViewModel.Configuration, Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ RecyclerView f23090i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ AnimationView f23091j;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.AddFilterRuleFragment$g$a */
        /* JADX INFO: compiled from: AddFilterRuleFragment.kt */
        @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
        public /* synthetic */ class a {

            /* JADX INFO: renamed from: a */
            public static final /* synthetic */ int[] f23092a;

            /* JADX INFO: renamed from: b */
            public static final /* synthetic */ int[] f23093b;

            static {
                int[] iArr = new int[AddFilterRuleViewModel.b.values().length];
                try {
                    iArr[AddFilterRuleViewModel.b.Empty.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[AddFilterRuleViewModel.b.Duplicate.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[AddFilterRuleViewModel.b.InvalidSyntax.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                f23092a = iArr;
                int[] iArr2 = new int[RuleType2.values().length];
                try {
                    iArr2[RuleType2.Block.ordinal()] = 1;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr2[RuleType2.Whitelist.ordinal()] = 2;
                } catch (NoSuchFieldError unused5) {
                }
                f23093b = iArr2;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6324g(RecyclerView recyclerView, AnimationView animationView) {
            super(1);
            this.f23090i = recyclerView;
            this.f23091j = animationView;
        }

        /* JADX INFO: renamed from: a */
        public final void m22273a(AddFilterRuleViewModel.Configuration configuration) {
            int i10;
            ConstructLEIT constructLEIT;
            ConstructEditText editTextView;
            ConstructEditText editTextView2;
            Editable text;
            Intrinsics3.m34267g(configuration, "configuration");
            RuleType2 ruleType = configuration.getRuleType();
            if (ruleType == null) {
                return;
            }
            Button button = AddFilterRuleFragment.this.button;
            if (button != null) {
                button.setEnabled(configuration.getErrorType() == null);
            }
            String strM1361a = configuration.m5671f().m1361a();
            ConstructLEIT constructLEIT2 = AddFilterRuleFragment.this.editorView;
            if (!Intrinsics3.m34262b((constructLEIT2 == null || (editTextView2 = constructLEIT2.getEditTextView()) == null || (text = editTextView2.getText()) == null) ? null : text.toString(), strM1361a)) {
                ConstructLEIT constructLEIT3 = AddFilterRuleFragment.this.editorView;
                if (constructLEIT3 != null) {
                    constructLEIT3.m24365w(AddFilterRuleFragment.this.editorListener);
                }
                ConstructLEIT constructLEIT4 = AddFilterRuleFragment.this.editorView;
                if (constructLEIT4 != null) {
                    constructLEIT4.setText(strM1361a);
                }
                ConstructLEIT constructLEIT5 = AddFilterRuleFragment.this.editorView;
                if (constructLEIT5 != null && (editTextView = constructLEIT5.getEditTextView()) != null) {
                    editTextView.setSelection(strM1361a.length());
                }
                ConstructLEIT constructLEIT6 = AddFilterRuleFragment.this.editorView;
                if (constructLEIT6 != null) {
                    constructLEIT6.mo23417k(AddFilterRuleFragment.this.editorListener);
                }
            }
            AddFilterRuleViewModel.b errorType = configuration.getErrorType();
            int i11 = errorType == null ? -1 : a.f23092a[errorType.ordinal()];
            if (i11 == -1) {
                ConstructLEIT constructLEIT7 = AddFilterRuleFragment.this.editorView;
                if (constructLEIT7 != null) {
                    constructLEIT7.m24364v();
                }
            } else if (i11 == 1) {
                ConstructLEIT constructLEIT8 = AddFilterRuleFragment.this.editorView;
                if (constructLEIT8 != null) {
                    constructLEIT8.m24367y(C7996l.f28665D0, 1);
                }
            } else if (i11 == 2) {
                ConstructLEIT constructLEIT9 = AddFilterRuleFragment.this.editorView;
                if (constructLEIT9 != null) {
                    constructLEIT9.m24367y(C7996l.f28622C0, 1);
                }
            } else if (i11 == 3 && (constructLEIT = AddFilterRuleFragment.this.editorView) != null) {
                constructLEIT.m24367y(C7996l.f28708E0, 1);
            }
            AddFilterRuleFragment.this.configurationHolder.m1370b(configuration);
            RecyclerAssistant recyclerAssistant = AddFilterRuleFragment.this.recyclerAssistant;
            if (recyclerAssistant != null) {
                recyclerAssistant.m8658a();
                return;
            }
            TextView textView = AddFilterRuleFragment.this.headerTitle;
            if (textView != null) {
                int i12 = a.f23093b[ruleType.ordinal()];
                if (i12 == 1) {
                    i10 = C7996l.f28579B0;
                } else {
                    if (i12 != 2) {
                        throw new NoWhenBranchMatchedException();
                    }
                    i10 = C7996l.f28536A0;
                }
                textView.setText(i10);
            }
            AddFilterRuleFragment addFilterRuleFragment = AddFilterRuleFragment.this;
            C0280c c0280c = addFilterRuleFragment.configurationHolder;
            RecyclerView recycler = this.f23090i;
            Intrinsics3.m34266f(recycler, "$recycler");
            addFilterRuleFragment.recyclerAssistant = addFilterRuleFragment.m22252Q(c0280c, recycler);
            Animation.m29565r(Animation.f32811a, new View[]{this.f23091j}, false, new View[]{AddFilterRuleFragment.this.scrollContainer, AddFilterRuleFragment.this.button}, false, null, 26, null);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(AddFilterRuleViewModel.Configuration configuration) {
            m22273a(configuration);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.AddFilterRuleFragment$h */
    /* JADX INFO: compiled from: AddFilterRuleFragment.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LN4/J;", "Le7/E;", "a", "(LN4/J;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6325h extends Lambda implements Function1<LinearRecyclerPackager, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ C0280c<AddFilterRuleViewModel.Configuration> f23094e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ AddFilterRuleFragment f23095i;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.AddFilterRuleFragment$h$a */
        /* JADX INFO: compiled from: AddFilterRuleFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002*\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "LN4/S;", "Le7/E;", "invoke", "(Ljava/util/List;)V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<List<AbstractC1350S<?>>, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ C0280c<AddFilterRuleViewModel.Configuration> f23096e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ AddFilterRuleFragment f23097i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(C0280c<AddFilterRuleViewModel.Configuration> c0280c, AddFilterRuleFragment addFilterRuleFragment) {
                super(1);
                this.f23096e = c0280c;
                this.f23097i = addFilterRuleFragment;
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(List<AbstractC1350S<?>> list) {
                invoke2(list);
                return Unit.f31232a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(List<AbstractC1350S<?>> entities) {
                RuleType2 ruleType;
                Intrinsics3.m34267g(entities, "$this$entities");
                AddFilterRuleViewModel.Configuration configurationM1369a = this.f23096e.m1369a();
                if (configurationM1369a == null || (ruleType = configurationM1369a.getRuleType()) == null) {
                    return;
                }
                entities.add(new C6320c(this.f23097i.m22256L(ruleType)));
                List<AddFilterRuleViewModel.TemplateItem> listM5674i = configurationM1369a.m5674i();
                AddFilterRuleFragment addFilterRuleFragment = this.f23097i;
                ArrayList arrayList = new ArrayList(Iterables2.m28635x(listM5674i, 10));
                Iterator<T> it = listM5674i.iterator();
                while (it.hasNext()) {
                    arrayList.add(new C6321d(addFilterRuleFragment, (AddFilterRuleViewModel.TemplateItem) it.next()));
                }
                entities.addAll(arrayList);
                List<AddFilterRuleViewModel.ModifierItem> list = (List) CollectionExtensions.m39815b(configurationM1369a.m5670e());
                if (list == null) {
                    return;
                }
                entities.add(new C6320c(C7996l.f28963K0));
                AddFilterRuleFragment addFilterRuleFragment2 = this.f23097i;
                ArrayList arrayList2 = new ArrayList(Iterables2.m28635x(list, 10));
                for (AddFilterRuleViewModel.ModifierItem modifierItem : list) {
                    arrayList2.add(new C6319b(addFilterRuleFragment2, modifierItem, new Holder(Boolean.valueOf(modifierItem.getEnabled()))));
                }
                entities.addAll(arrayList2);
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.AddFilterRuleFragment$h$b */
        /* JADX INFO: compiled from: AddFilterRuleFragment.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LN4/H;", "Le7/E;", "a", "(LN4/H;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<DividerHandlers, Unit> {

            /* JADX INFO: renamed from: e */
            public static final b f23098e = new b();

            public b() {
                super(1);
            }

            /* JADX INFO: renamed from: a */
            public final void m22275a(DividerHandlers divider) {
                Intrinsics3.m34267g(divider, "$this$divider");
                divider.getHideBetweenTypes().m8759g(Collections4.m28627p(Tuples3.m27680a(Reflection.m34216b(C6320c.class), Reflection.m34216b(C6321d.class)), Tuples3.m27680a(Reflection.m34216b(C6320c.class), Reflection.m34216b(C6319b.class))));
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(DividerHandlers dividerHandlers) {
                m22275a(dividerHandlers);
                return Unit.f31232a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6325h(C0280c<AddFilterRuleViewModel.Configuration> c0280c, AddFilterRuleFragment addFilterRuleFragment) {
            super(1);
            this.f23094e = c0280c;
            this.f23095i = addFilterRuleFragment;
        }

        /* JADX INFO: renamed from: a */
        public final void m22274a(LinearRecyclerPackager linearRecycler) {
            Intrinsics3.m34267g(linearRecycler, "$this$linearRecycler");
            linearRecycler.m8719r(new a(this.f23094e, this.f23095i));
            linearRecycler.m8718q(b.f23098e);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(LinearRecyclerPackager linearRecyclerPackager) {
            m22274a(linearRecyclerPackager);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.AddFilterRuleFragment$i */
    /* JADX INFO: compiled from: FragmentExtensions.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "T", "Landroidx/lifecycle/ViewModelProvider$Factory;", "invoke", "()Landroidx/lifecycle/ViewModelProvider$Factory;", "v3/r", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6326i extends Lambda implements InterfaceC10177a<ViewModelProvider.Factory> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f23099e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6326i(String str) {
            super(0);
            this.f23099e = str;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final ViewModelProvider.Factory invoke() {
            return new ViewModelFactory(this.f23099e, false);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.AddFilterRuleFragment$j */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/fragment/app/Fragment;", "invoke", "()Landroidx/fragment/app/Fragment;", "v3/n", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6327j extends Lambda implements InterfaceC10177a<Fragment> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Fragment f23100e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6327j(Fragment fragment) {
            super(0);
            this.f23100e = fragment;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final Fragment invoke() {
            return this.f23100e;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.AddFilterRuleFragment$k */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/ViewModelStoreOwner;", "invoke", "()Landroidx/lifecycle/ViewModelStoreOwner;", "v3/o", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6328k extends Lambda implements InterfaceC10177a<ViewModelStoreOwner> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC10177a f23101e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6328k(InterfaceC10177a interfaceC10177a) {
            super(0);
            this.f23101e = interfaceC10177a;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final ViewModelStoreOwner invoke() {
            return (ViewModelStoreOwner) this.f23101e.invoke();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.AddFilterRuleFragment$l */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/ViewModelStore;", "invoke", "()Landroidx/lifecycle/ViewModelStore;", "v3/p", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6329l extends Lambda implements InterfaceC10177a<ViewModelStore> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Lazy5 f23102e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6329l(Lazy5 lazy5) {
            super(0);
            this.f23102e = lazy5;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final ViewModelStore invoke() {
            return FragmentViewModelLazy.m40906viewModels$lambda1(this.f23102e).getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.AddFilterRuleFragment$m */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/viewmodel/CreationExtras;", "invoke", "()Landroidx/lifecycle/viewmodel/CreationExtras;", "v3/q", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6330m extends Lambda implements InterfaceC10177a<CreationExtras> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC10177a f23103e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Lazy5 f23104i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6330m(InterfaceC10177a interfaceC10177a, Lazy5 lazy5) {
            super(0);
            this.f23103e = interfaceC10177a;
            this.f23104i = lazy5;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final CreationExtras invoke() {
            CreationExtras creationExtras;
            InterfaceC10177a interfaceC10177a = this.f23103e;
            if (interfaceC10177a != null && (creationExtras = (CreationExtras) interfaceC10177a.invoke()) != null) {
                return creationExtras;
            }
            ViewModelStoreOwner viewModelStoreOwnerM40906viewModels$lambda1 = FragmentViewModelLazy.m40906viewModels$lambda1(this.f23104i);
            HasDefaultViewModelProviderFactory hasDefaultViewModelProviderFactory = viewModelStoreOwnerM40906viewModels$lambda1 instanceof HasDefaultViewModelProviderFactory ? (HasDefaultViewModelProviderFactory) viewModelStoreOwnerM40906viewModels$lambda1 : null;
            return hasDefaultViewModelProviderFactory != null ? hasDefaultViewModelProviderFactory.getDefaultViewModelCreationExtras() : CreationExtras.Empty.INSTANCE;
        }
    }

    public AddFilterRuleFragment() {
        C6326i c6326i = new C6326i(null);
        Lazy5 lazy5M27661a = LazyJVM.m27661a(Lazy7.NONE, new C6328k(new C6327j(this)));
        this.vm = FragmentViewModelLazy.createViewModelLazy(this, Reflection.m34216b(AddFilterRuleViewModel.class), new C6329l(lazy5M27661a), new C6330m(null, lazy5M27661a), c6326i);
        this.configurationHolder = new C0280c<>(null, 1, null);
        this.editorListener = new C6323f();
        this.softInputModeAssistant = new SoftInputModeAssistant(this);
    }

    /* JADX INFO: renamed from: O */
    public static final void m22250O(AddFilterRuleFragment this$0, View view) {
        Intrinsics3.m34267g(this$0, "this$0");
        FragmentExtensions.m23999h(this$0);
    }

    /* JADX INFO: renamed from: P */
    public static final void m22251P(AddFilterRuleFragment this$0, View view) {
        NavController navControllerM23994c;
        NavBackStackEntry previousBackStackEntry;
        SavedStateHandle savedStateHandle;
        Intrinsics3.m34267g(this$0, "this$0");
        AddFilterRuleViewModel.Configuration configurationM1369a = this$0.configurationHolder.m1369a();
        RuleType2 ruleType = configurationM1369a != null ? configurationM1369a.getRuleType() : null;
        if (ruleType != null && (navControllerM23994c = FragmentExtensions.m23994c(this$0)) != null && (previousBackStackEntry = navControllerM23994c.getPreviousBackStackEntry()) != null && (savedStateHandle = previousBackStackEntry.getSavedStateHandle()) != null) {
            savedStateHandle.set("filter_rule_added", ruleType);
        }
        this$0.m22258N().m5653B();
        FragmentExtensions.m23999h(this$0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Q */
    public final RecyclerAssistant m22252Q(C0280c<AddFilterRuleViewModel.Configuration> configurationHolder, RecyclerView recyclerView) {
        return LinearRecyclerPackager2.m8586d(recyclerView, null, new C6325h(configurationHolder, this), 2, null);
    }

    @StringRes
    /* JADX INFO: renamed from: L */
    public final int m22256L(RuleType2 ruleType2) {
        int i10 = C6322e.f23087a[ruleType2.ordinal()];
        if (i10 == 1) {
            return C7996l.f29005L0;
        }
        if (i10 == 2) {
            return C7996l.f30622x0;
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX INFO: renamed from: M */
    public final String m22257M(RuleModifier ruleModifier, Context context) {
        if (ruleModifier instanceof RuleModifier.a) {
            String string = context.getString(C7996l.f28751F0);
            Intrinsics3.m34266f(string, "getString(...)");
            return string;
        }
        if (ruleModifier instanceof RuleModifier.b) {
            String string2 = context.getString(C7996l.f28794G0, ((RuleModifier.b) ruleModifier).getAppName());
            Intrinsics3.m34266f(string2, "getString(...)");
            return string2;
        }
        if (ruleModifier instanceof RuleModifier.c) {
            String string3 = context.getString(C7996l.f28837H0);
            Intrinsics3.m34266f(string3, "getString(...)");
            return string3;
        }
        if (ruleModifier instanceof RuleModifier.d) {
            String string4 = context.getString(C7996l.f28879I0);
            Intrinsics3.m34266f(string4, "getString(...)");
            return string4;
        }
        if (!(ruleModifier instanceof RuleModifier.e)) {
            throw new NoWhenBranchMatchedException();
        }
        String string5 = context.getString(C7996l.f28921J0);
        Intrinsics3.m34266f(string5, "getString(...)");
        return string5;
    }

    /* JADX INFO: renamed from: N */
    public final AddFilterRuleViewModel m22258N() {
        return (AddFilterRuleViewModel) this.vm.getValue();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics3.m34267g(inflater, "inflater");
        return inflater.inflate(C7991g.f28205L0, container, false);
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        ConstructLEIT constructLEIT = this.editorView;
        if (constructLEIT != null) {
            constructLEIT.m24365w(this.editorListener);
        }
        this.editorView = null;
        this.headerTitle = null;
        this.scrollContainer = null;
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

    @Override // p255Z4.NavigationTelemetryTrackingFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics3.m34267g(view, "view");
        super.onViewCreated(view, savedInstanceState);
        SoftInputModeAssistant.m29068r(this.softInputModeAssistant, null, 1, null);
        View viewFindViewById = view.findViewById(C7990f.f27993n1);
        if (viewFindViewById != null) {
            viewFindViewById.setOnClickListener(new View.OnClickListener() { // from class: l2.a
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    AddFilterRuleFragment.m22250O(this.f36844e, view2);
                }
            });
        }
        this.headerTitle = (TextView) view.findViewById(C7990f.f28133z9);
        ConstructLEIT constructLEIT = (ConstructLEIT) view.findViewById(C7990f.f27973l3);
        this.editorView = constructLEIT;
        if (constructLEIT != null) {
            constructLEIT.mo23417k(this.editorListener);
        }
        this.scrollContainer = view.findViewById(C7990f.f28110x8);
        RecyclerView recyclerView = (RecyclerView) view.findViewById(C7990f.f27788U7);
        Intrinsics3.m34264d(recyclerView);
        ShadowExtensions2.m13023f(recyclerView, new View[0], null, 2, null);
        AnimationView animationView = (AnimationView) view.findViewById(C7990f.f28076u7);
        Button button = (Button) view.findViewById(C7990f.f27682L0);
        this.button = button;
        if (button != null) {
            button.setOnClickListener(new View.OnClickListener() { // from class: l2.b
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    AddFilterRuleFragment.m22251P(this.f36846e, view2);
                }
            });
        }
        AddFilterRuleViewModel addFilterRuleViewModelM22258N = m22258N();
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics3.m34266f(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        addFilterRuleViewModelM22258N.m7886i(LifecycleOwnerExtensions2.m24001a(viewLifecycleOwner), new C6324g(recyclerView, animationView));
        m22258N().m5654C();
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.AddFilterRuleFragment$f */
    /* JADX INFO: compiled from: AddFilterRuleFragment.kt */
    @Metadata(m34208d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J1\u0010\t\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\t\u0010\nJ1\u0010\f\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\f\u0010\nJ\u0019\u0010\u000e\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m34209d2 = {"com/adguard/android/ui/fragment/statistics/AddFilterRuleFragment$f", "Landroid/text/TextWatcher;", "", "s", "", "start", "count", "after", "Le7/E;", "beforeTextChanged", "(Ljava/lang/CharSequence;III)V", "before", "onTextChanged", "Landroid/text/Editable;", "afterTextChanged", "(Landroid/text/Editable;)V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class C6323f implements TextWatcher {
        public C6323f() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable s10) {
            String string;
            AddFilterRuleViewModel addFilterRuleViewModelM22258N = AddFilterRuleFragment.this.m22258N();
            if (s10 == null || (string = s10.toString()) == null) {
                string = "";
            }
            addFilterRuleViewModelM22258N.m5656E(string);
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence s10, int start, int count, int after) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence s10, int start, int before, int count) {
        }
    }
}
