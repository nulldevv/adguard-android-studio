package com.adguard.android.p298ui.fragment.low_level;

import android.content.Context;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentViewModelLazy;
import androidx.navigation.NavBackStackEntry;
import androidx.navigation.NavController;
import androidx.p562lifecycle.HasDefaultViewModelProviderFactory;
import androidx.p562lifecycle.LifecycleOwner;
import androidx.p562lifecycle.Observer;
import androidx.p562lifecycle.SavedStateHandle;
import androidx.p562lifecycle.ViewModelProvider;
import androidx.p562lifecycle.ViewModelStore;
import androidx.p562lifecycle.ViewModelStoreOwner;
import androidx.p562lifecycle.viewmodel.CreationExtras;
import androidx.recyclerview.widget.RecyclerView;
import com.adguard.android.p298ui.fragment.low_level.LowLevelPreferencesFragment;
import com.adguard.mobile.multikit.common.p300ui.extension.FragmentExtensions;
import com.adguard.mobile.multikit.common.p300ui.view.collapsing.CollapsingView;
import java.util.ArrayList;
import java.util.List;
import kotlin.AsyncLoggerDecorator;
import kotlin.LoggerFactory;
import p013B2.RelatedToUsageAccess;
import p025C4.DefaultDialogPackager;
import p025C4.DefaultDialogPackager2;
import p026C5.OptionalHolder;
import p035D4.Buttons2;
import p035D4.Buttons3;
import p035D4.DialogProgressAnimation;
import p115L4.PopupInterface2;
import p115L4.PopupItem;
import p115L4.PopupPackager;
import p115L4.PopupPackager2;
import p152P1.BackButtonTelemetryTrackingFragment;
import p153P2.LowLevelPreferencesViewModel;
import p266a5.Snack;
import p315e.C7986b;
import p315e.C7990f;
import p315e.C7991g;
import p315e.C7992h;
import p315e.C7996l;
import p323e7.Lazy5;
import p323e7.Lazy7;
import p323e7.LazyJVM;
import p323e7.Tuples3;
import p323e7.Unit;
import p334f7.CollectionsJVM;
import p334f7.MapsJVM;
import p334f7.MutableCollections;
import p343g5.RealTimeLiveData;
import p354h5.Animation;
import p439p2.SettingFlowsImpl;
import p488t7.InterfaceC10177a;
import p488t7.InterfaceC10191o;
import p506v3.FragmentExtensions3;
import p506v3.ViewModelFactory;
import p538y3.ColorExtensions;
import p539y4.Dialog;
import p539y4.DialogInterface;
import p557N4.AbstractC1350S;
import p557N4.CustomSettingsHandler;
import p557N4.DividerHandlers;
import p557N4.LinearRecyclerPackager;
import p557N4.LinearRecyclerPackager2;
import p557N4.RVFastScroller;
import p557N4.RecyclerAdapter;
import p557N4.RecyclerAssistant;
import p557N4.UniversalViewHolder;
import p568kotlin.Function;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.functions.Function2;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.FunctionAdapter;
import p568kotlin.jvm.internal.FunctionReferenceImpl;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Reflection;
import p570o2.CatalogRow;
import p570o2.EntityAdapter;
import p570o2.FragmentSettingHost;
import p570o2.SettingCategory;
import p570o2.SettingText;

/* JADX INFO: compiled from: LowLevelPreferencesFragment.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 42\u00020\u00012\u00020\u0002:\u000256B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\tJ+\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00020\u00052\u0012\u0010\u000e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\f0\u000bH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J-\u0010\u0018\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0013\u001a\u00020\u00122\b\u0010\u0015\u001a\u0004\u0018\u00010\u00142\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J!\u0010\u001a\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u00052\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u001c\u0010\u0004J\u000f\u0010\u001d\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u001d\u0010\u0004J\u000f\u0010\u001f\u001a\u00020\u001eH\u0016¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010\"\u001a\u00020\u00072\u0006\u0010!\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\"\u0010\tR\u001b\u0010(\u001a\u00020#8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R\u0014\u0010,\u001a\u00020)8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+R\u0018\u0010/\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010.R\u0018\u00103\u001a\u0004\u0018\u0001008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u00102¨\u00067"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/low_level/LowLevelPreferencesFragment;", "LP1/j;", "LB2/a;", "<init>", "()V", "Landroid/view/View;", "option", "Le7/E;", "L", "(Landroid/view/View;)V", "view", "LC5/b;", "", "Lo2/k;", "holder", "LN4/Q;", "N", "(Landroid/view/View;LC5/b;)LN4/Q;", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onDestroyView", "onPause", "", "v", "()Z", "sourceView", "O", "LP2/e;", "m", "Le7/g;", "K", "()LP2/e;", "vm", "Lo2/u;", "n", "Lo2/u;", "catalogHost", "o", "LN4/Q;", "assistant", "Landroidx/recyclerview/widget/RecyclerView;", "p", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "q", "b", "c", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class LowLevelPreferencesFragment extends BackButtonTelemetryTrackingFragment implements RelatedToUsageAccess {

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: r */
    public static final Lazy5<AsyncLoggerDecorator> f17382r = LazyJVM.m27662b(C4941a.f17387e);

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public final Lazy5 vm;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public final FragmentSettingHost catalogHost;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public RecyclerAssistant assistant;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    public RecyclerView recyclerView;

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFragment$a */
    /* JADX INFO: compiled from: LowLevelPreferencesFragment.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"LC3/a;", "a", "()LC3/a;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4941a extends Lambda implements InterfaceC10177a<AsyncLoggerDecorator> {

        /* JADX INFO: renamed from: e */
        public static final C4941a f17387e = new C4941a();

        public C4941a() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final AsyncLoggerDecorator invoke() {
            return new AsyncLoggerDecorator(LoggerFactory.f756a.m1215b(Reflection.m34216b(LowLevelPreferencesFragment.class)));
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFragment$b, reason: from kotlin metadata */
    /* JADX INFO: compiled from: LowLevelPreferencesFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001b\u0010\t\u001a\u00020\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0014\u0010\r\u001a\u00020\n8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\r\u0010\f¨\u0006\u000e"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/low_level/LowLevelPreferencesFragment$b;", "", "<init>", "()V", "LC3/a;", "LOG$delegate", "Le7/g;", "b", "()LC3/a;", "LOG", "", "IS_COLLAPSING_VIEW_COLLAPSED", "Ljava/lang/String;", "RECENT_LIST_STATE", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class Companion {
        public Companion() {
        }

        /* JADX INFO: renamed from: b */
        public final AsyncLoggerDecorator m18354b() {
            return (AsyncLoggerDecorator) LowLevelPreferencesFragment.f17382r.getValue();
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFragment$c */
    /* JADX INFO: compiled from: LowLevelPreferencesFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0002\b\u0006\b\u0082\u0004\u0018\u00002\f\u0012\b\u0012\u00060\u0000R\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\b¨\u0006\t"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/low_level/LowLevelPreferencesFragment$c;", "LN4/S;", "Lcom/adguard/android/ui/fragment/low_level/LowLevelPreferencesFragment;", "", "title", "<init>", "(Lcom/adguard/android/ui/fragment/low_level/LowLevelPreferencesFragment;Ljava/lang/CharSequence;)V", "g", "Ljava/lang/CharSequence;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public final class C4943c extends AbstractC1350S<C4943c> {

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        public final CharSequence title;

        /* JADX INFO: renamed from: h */
        public final /* synthetic */ LowLevelPreferencesFragment f17389h;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFragment$c$a */
        /* JADX INFO: compiled from: LowLevelPreferencesFragment.kt */
        @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"LN4/e0$a;", "LN4/e0;", "Landroid/view/View;", "view", "LN4/P$b;", "LN4/P;", "<anonymous parameter 1>", "Le7/E;", "a", "(LN4/e0$a;Landroid/view/View;LN4/P$b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10191o<UniversalViewHolder.a, View, RecyclerAdapter.b, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ CharSequence f17390e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(CharSequence charSequence) {
                super(3);
                this.f17390e = charSequence;
            }

            /* JADX INFO: renamed from: a */
            public final void m18355a(UniversalViewHolder.a aVar, View view, RecyclerAdapter.b bVar) {
                Intrinsics3.m34267g(aVar, "$this$null");
                Intrinsics3.m34267g(view, "view");
                Intrinsics3.m34267g(bVar, "<anonymous parameter 1>");
                TextView textView = view instanceof TextView ? (TextView) view : null;
                if (textView == null) {
                    return;
                }
                textView.setText(this.f17390e);
            }

            @Override // p488t7.InterfaceC10191o
            public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, View view, RecyclerAdapter.b bVar) {
                m18355a(aVar, view, bVar);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFragment$c$b */
        /* JADX INFO: compiled from: LowLevelPreferencesFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/low_level/LowLevelPreferencesFragment$c;", "Lcom/adguard/android/ui/fragment/low_level/LowLevelPreferencesFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/low_level/LowLevelPreferencesFragment$c;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<C4943c, Boolean> {

            /* JADX INFO: renamed from: e */
            public static final b f17391e = new b();

            public b() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C4943c it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.TRUE;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFragment$c$c */
        /* JADX INFO: compiled from: LowLevelPreferencesFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/low_level/LowLevelPreferencesFragment$c;", "Lcom/adguard/android/ui/fragment/low_level/LowLevelPreferencesFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/low_level/LowLevelPreferencesFragment$c;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class c extends Lambda implements Function1<C4943c, Boolean> {

            /* JADX INFO: renamed from: e */
            public static final c f17392e = new c();

            public c() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C4943c it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.TRUE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4943c(LowLevelPreferencesFragment lowLevelPreferencesFragment, CharSequence title) {
            super(C7991g.f28238Q3, new a(title), null, b.f17391e, c.f17392e, false, 36, null);
            Intrinsics3.m34267g(title, "title");
            this.f17389h = lowLevelPreferencesFragment;
            this.title = title;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFragment$d */
    /* JADX INFO: compiled from: LowLevelPreferencesFragment.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class C4944d extends FunctionReferenceImpl implements Function2<Integer, Bundle, Unit> {
        public C4944d(Object obj) {
            super(2, obj, LowLevelPreferencesFragment.class, "navigate", "navigate(ILandroid/os/Bundle;)V", 0);
        }

        /* JADX INFO: renamed from: b */
        public final void m18358b(int i10, Bundle bundle) {
            ((LowLevelPreferencesFragment) this.receiver).m14045o(i10, bundle);
        }

        @Override // p568kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ Unit mo40893invoke(Integer num, Bundle bundle) {
            m18358b(num.intValue(), bundle);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFragment$e */
    /* JADX INFO: compiled from: LowLevelPreferencesFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0012\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m34209d2 = {"LC5/b;", "", "Lo2/k;", "holder", "Le7/E;", "a", "(LC5/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4945e extends Lambda implements Function1<OptionalHolder<List<? extends CatalogRow>>, Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ View f17394i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ Parcelable f17395j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ CollapsingView f17396k;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFragment$e$a */
        /* JADX INFO: compiled from: LowLevelPreferencesFragment.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10177a<Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ CollapsingView f17397e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(CollapsingView collapsingView) {
                super(0);
                this.f17397e = collapsingView;
            }

            @Override // p488t7.InterfaceC10177a
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f31232a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                this.f17397e.setExpanded(false);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4945e(View view, Parcelable parcelable, CollapsingView collapsingView) {
            super(1);
            this.f17394i = view;
            this.f17395j = parcelable;
            this.f17396k = collapsingView;
        }

        /* JADX INFO: renamed from: a */
        public final void m18359a(OptionalHolder<List<CatalogRow>> holder) {
            NavBackStackEntry currentBackStackEntry;
            SavedStateHandle savedStateHandle;
            RecyclerView.LayoutManager layoutManager;
            Intrinsics3.m34267g(holder, "holder");
            RecyclerAssistant recyclerAssistant = LowLevelPreferencesFragment.this.assistant;
            if (recyclerAssistant != null) {
                recyclerAssistant.m8658a();
                return;
            }
            LowLevelPreferencesFragment lowLevelPreferencesFragment = LowLevelPreferencesFragment.this;
            lowLevelPreferencesFragment.assistant = lowLevelPreferencesFragment.m18348N(this.f17394i, holder);
            RecyclerView recyclerView = LowLevelPreferencesFragment.this.recyclerView;
            if (recyclerView != null) {
                View view = this.f17394i;
                CollapsingView collapsingView = this.f17396k;
                Animation animation = Animation.f32811a;
                View viewFindViewById = view.findViewById(C7990f.f28109x7);
                Intrinsics3.m34266f(viewFindViewById, "findViewById(...)");
                Animation.m29563p(animation, viewFindViewById, recyclerView, null, 4, null);
                Context context = view.getContext();
                Intrinsics3.m34266f(context, "getContext(...)");
                int iM40365a = ColorExtensions.m40365a(context, C7986b.f27305z);
                Context context2 = view.getContext();
                Intrinsics3.m34266f(context2, "getContext(...)");
                new RVFastScroller(recyclerView, iM40365a, ColorExtensions.m40365a(context2, C7986b.f27267A), new a(collapsingView));
            }
            if (this.f17395j != null) {
                RecyclerView recyclerView2 = LowLevelPreferencesFragment.this.recyclerView;
                if (recyclerView2 != null && (layoutManager = recyclerView2.getLayoutManager()) != null) {
                    layoutManager.onRestoreInstanceState(this.f17395j);
                }
                NavController navControllerM23994c = FragmentExtensions.m23994c(LowLevelPreferencesFragment.this);
                if (navControllerM23994c == null || (currentBackStackEntry = navControllerM23994c.getCurrentBackStackEntry()) == null || (savedStateHandle = currentBackStackEntry.getSavedStateHandle()) == null || !Intrinsics3.m34262b(savedStateHandle.get("is_collapsing_view_collapsed"), Boolean.TRUE)) {
                    return;
                }
                this.f17396k.setExpanded(false, false);
            }
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(OptionalHolder<List<? extends CatalogRow>> optionalHolder) {
            m18359a(optionalHolder);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFragment$f */
    /* JADX INFO: compiled from: LowLevelPreferencesFragment.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class C4946f implements Observer, FunctionAdapter {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Function1 f17398a;

        public C4946f(Function1 function) {
            Intrinsics3.m34267g(function, "function");
            this.f17398a = function;
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof Observer) && (obj instanceof FunctionAdapter)) {
                return Intrinsics3.m34262b(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // p568kotlin.jvm.internal.FunctionAdapter
        public final Function<?> getFunctionDelegate() {
            return this.f17398a;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        @Override // androidx.p562lifecycle.Observer
        public final /* synthetic */ void onChanged(Object obj) {
            this.f17398a.invoke(obj);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFragment$g */
    /* JADX INFO: compiled from: LowLevelPreferencesFragment.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LL4/e;", "Le7/E;", "a", "(LL4/e;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4947g extends Lambda implements Function1<PopupPackager, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ View f17399e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ LowLevelPreferencesFragment f17400i;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFragment$g$a */
        /* JADX INFO: compiled from: LowLevelPreferencesFragment.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LL4/c;", "Le7/E;", "a", "(LL4/c;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<PopupItem, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ View f17401e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ LowLevelPreferencesFragment f17402i;

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFragment$g$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: LowLevelPreferencesFragment.kt */
            @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class C11156a extends Lambda implements InterfaceC10177a<Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ LowLevelPreferencesFragment f17403e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ View f17404i;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C11156a(LowLevelPreferencesFragment lowLevelPreferencesFragment, View view) {
                    super(0);
                    this.f17403e = lowLevelPreferencesFragment;
                    this.f17404i = view;
                }

                @Override // p488t7.InterfaceC10177a
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.f31232a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    this.f17403e.m18351O(this.f17404i);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(View view, LowLevelPreferencesFragment lowLevelPreferencesFragment) {
                super(1);
                this.f17401e = view;
                this.f17402i = lowLevelPreferencesFragment;
            }

            /* JADX INFO: renamed from: a */
            public final void m18361a(PopupItem item) {
                Intrinsics3.m34267g(item, "$this$item");
                Context context = this.f17401e.getContext();
                Intrinsics3.m34266f(context, "getContext(...)");
                item.m7703g(Integer.valueOf(ColorExtensions.m40365a(context, C7986b.f27273G)));
                item.m7702f(new C11156a(this.f17402i, this.f17401e));
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(PopupItem popupItem) {
                m18361a(popupItem);
                return Unit.f31232a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4947g(View view, LowLevelPreferencesFragment lowLevelPreferencesFragment) {
            super(1);
            this.f17399e = view;
            this.f17400i = lowLevelPreferencesFragment;
        }

        /* JADX INFO: renamed from: a */
        public final void m18360a(PopupPackager popup) {
            Intrinsics3.m34267g(popup, "$this$popup");
            popup.m7708c(C7990f.f28000n8, new a(this.f17399e, this.f17400i));
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(PopupPackager popupPackager) {
            m18360a(popupPackager);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFragment$h */
    /* JADX INFO: compiled from: LowLevelPreferencesFragment.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LN4/J;", "Le7/E;", "a", "(LN4/J;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4948h extends Lambda implements Function1<LinearRecyclerPackager, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ OptionalHolder<List<CatalogRow>> f17405e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ LowLevelPreferencesFragment f17406i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ View f17407j;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFragment$h$a */
        /* JADX INFO: compiled from: LowLevelPreferencesFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002*\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "LN4/S;", "Le7/E;", "invoke", "(Ljava/util/List;)V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<List<AbstractC1350S<?>>, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ OptionalHolder<List<CatalogRow>> f17408e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ LowLevelPreferencesFragment f17409i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ View f17410j;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(OptionalHolder<List<CatalogRow>> optionalHolder, LowLevelPreferencesFragment lowLevelPreferencesFragment, View view) {
                super(1);
                this.f17408e = optionalHolder;
                this.f17409i = lowLevelPreferencesFragment;
                this.f17410j = view;
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(List<AbstractC1350S<?>> list) {
                invoke2(list);
                return Unit.f31232a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(List<AbstractC1350S<?>> entities) {
                Intrinsics3.m34267g(entities, "$this$entities");
                List<CatalogRow> listM1363a = this.f17408e.m1363a();
                if (listM1363a == null) {
                    return;
                }
                LowLevelPreferencesFragment lowLevelPreferencesFragment = this.f17409i;
                View view = this.f17410j;
                ArrayList arrayList = new ArrayList();
                SettingCategory category = null;
                for (CatalogRow catalogRow : listM1363a) {
                    ArrayList arrayList2 = new ArrayList(2);
                    if (!Intrinsics3.m34262b(catalogRow.getDescriptor().getCategory(), category)) {
                        category = catalogRow.getDescriptor().getCategory();
                        SettingText title = catalogRow.getDescriptor().getCategory().getTitle();
                        Context context = view.getContext();
                        Intrinsics3.m34266f(context, "getContext(...)");
                        arrayList2.add(new C4943c(lowLevelPreferencesFragment, title.m35509c(context)));
                    }
                    arrayList2.add(EntityAdapter.m36059a(catalogRow.getDescriptor(), lowLevelPreferencesFragment.catalogHost, catalogRow.getSnapshot()));
                    MutableCollections.m28640C(arrayList, arrayList2);
                }
                entities.addAll(arrayList);
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFragment$h$b */
        /* JADX INFO: compiled from: LowLevelPreferencesFragment.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LN4/H;", "Le7/E;", "a", "(LN4/H;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<DividerHandlers, Unit> {

            /* JADX INFO: renamed from: e */
            public static final b f17411e = new b();

            public b() {
                super(1);
            }

            /* JADX INFO: renamed from: a */
            public final void m18363a(DividerHandlers divider) {
                Intrinsics3.m34267g(divider, "$this$divider");
                divider.m8577d().m8766g(CollectionsJVM.m28616e(Reflection.m34216b(C4943c.class)));
                divider.m8576c().m8766g(CollectionsJVM.m28616e(Reflection.m34216b(C4943c.class)));
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(DividerHandlers dividerHandlers) {
                m18363a(dividerHandlers);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFragment$h$c */
        /* JADX INFO: compiled from: LowLevelPreferencesFragment.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LN4/F;", "Le7/E;", "a", "(LN4/F;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class c extends Lambda implements Function1<CustomSettingsHandler, Unit> {

            /* JADX INFO: renamed from: e */
            public static final c f17412e = new c();

            public c() {
                super(1);
            }

            /* JADX INFO: renamed from: a */
            public final void m18364a(CustomSettingsHandler customSettings) {
                Intrinsics3.m34267g(customSettings, "$this$customSettings");
                customSettings.m8567h(false);
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(CustomSettingsHandler customSettingsHandler) {
                m18364a(customSettingsHandler);
                return Unit.f31232a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4948h(OptionalHolder<List<CatalogRow>> optionalHolder, LowLevelPreferencesFragment lowLevelPreferencesFragment, View view) {
            super(1);
            this.f17405e = optionalHolder;
            this.f17406i = lowLevelPreferencesFragment;
            this.f17407j = view;
        }

        /* JADX INFO: renamed from: a */
        public final void m18362a(LinearRecyclerPackager linearRecycler) {
            Intrinsics3.m34267g(linearRecycler, "$this$linearRecycler");
            linearRecycler.m8719r(new a(this.f17405e, this.f17406i, this.f17407j));
            linearRecycler.m8718q(b.f17411e);
            linearRecycler.m8717p(c.f17412e);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(LinearRecyclerPackager linearRecyclerPackager) {
            m18362a(linearRecyclerPackager);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFragment$i */
    /* JADX INFO: compiled from: LowLevelPreferencesFragment.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LC4/b;", "Le7/E;", "a", "(LC4/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4949i extends Lambda implements Function1<DefaultDialogPackager, Unit> {

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFragment$i$a */
        /* JADX INFO: compiled from: LowLevelPreferencesFragment.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LD4/g;", "Le7/E;", "a", "(LD4/g;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<Buttons3, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ LowLevelPreferencesFragment f17414e;

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFragment$i$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: LowLevelPreferencesFragment.kt */
            @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LD4/e;", "Le7/E;", "b", "(LD4/e;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class C11157a extends Lambda implements Function1<Buttons2, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ LowLevelPreferencesFragment f17415e;

                /* JADX INFO: renamed from: com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFragment$i$a$a$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: LowLevelPreferencesFragment.kt */
                @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Landroid/view/View;", "view", "Le7/E;", "a", "(Landroid/view/View;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
                public static final class C11158a extends Lambda implements Function1<View, Unit> {

                    /* JADX INFO: renamed from: e */
                    public static final C11158a f17416e = new C11158a();

                    public C11158a() {
                        super(1);
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX INFO: renamed from: a */
                    public final void m18370a(View view) {
                        Intrinsics3.m34267g(view, "view");
                        ((Snack) new Snack(view).m14362r(C7996l.f29581Yp)).m14369y();
                    }

                    @Override // p568kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(View view) {
                        m18370a(view);
                        return Unit.f31232a;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C11157a(LowLevelPreferencesFragment lowLevelPreferencesFragment) {
                    super(1);
                    this.f17415e = lowLevelPreferencesFragment;
                }

                /* JADX INFO: renamed from: c */
                public static final void m18368c(LowLevelPreferencesFragment this$0, Dialog dialog, DialogProgressAnimation dialogProgressAnimation) {
                    Intrinsics3.m34267g(this$0, "this$0");
                    Intrinsics3.m34267g(dialog, "dialog");
                    Intrinsics3.m34267g(dialogProgressAnimation, "<anonymous parameter 1>");
                    this$0.m18350K().m9535s();
                    dialog.dismiss();
                    FragmentExtensions3.m39304a(this$0, LowLevelPreferencesFragment.INSTANCE.m18354b(), C11158a.f17416e);
                }

                /* JADX INFO: renamed from: b */
                public final void m18369b(Buttons2 negative) {
                    Intrinsics3.m34267g(negative, "$this$negative");
                    negative.getText().m29804h(C7996l.f29623Zp);
                    final LowLevelPreferencesFragment lowLevelPreferencesFragment = this.f17415e;
                    negative.m1757e(new DialogInterface.b() { // from class: T1.e
                        @Override // p539y4.DialogInterface.b
                        /* JADX INFO: renamed from: a */
                        public final void mo699a(DialogInterface dialogInterface, DialogProgressAnimation dialogProgressAnimation) {
                            LowLevelPreferencesFragment.C4949i.a.C11157a.m18368c(lowLevelPreferencesFragment, (Dialog) dialogInterface, dialogProgressAnimation);
                        }
                    });
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Buttons2 buttons2) {
                    m18369b(buttons2);
                    return Unit.f31232a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(LowLevelPreferencesFragment lowLevelPreferencesFragment) {
                super(1);
                this.f17414e = lowLevelPreferencesFragment;
            }

            /* JADX INFO: renamed from: a */
            public final void m18366a(Buttons3 buttons) {
                Intrinsics3.m34267g(buttons, "$this$buttons");
                buttons.m1769m(new C11157a(this.f17414e));
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Buttons3 buttons3) {
                m18366a(buttons3);
                return Unit.f31232a;
            }
        }

        public C4949i() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m18365a(DefaultDialogPackager defaultDialog) {
            Intrinsics3.m34267g(defaultDialog, "$this$defaultDialog");
            defaultDialog.getTitle().m29804h(C7996l.f29710bq);
            defaultDialog.m1281o().m1315g(C7996l.f29667aq);
            defaultDialog.m1296A(new a(LowLevelPreferencesFragment.this));
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(DefaultDialogPackager defaultDialogPackager) {
            m18365a(defaultDialogPackager);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFragment$j */
    /* JADX INFO: compiled from: FragmentExtensions.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "T", "Landroidx/lifecycle/ViewModelProvider$Factory;", "invoke", "()Landroidx/lifecycle/ViewModelProvider$Factory;", "v3/r", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4950j extends Lambda implements InterfaceC10177a<ViewModelProvider.Factory> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f17417e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4950j(String str) {
            super(0);
            this.f17417e = str;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final ViewModelProvider.Factory invoke() {
            return new ViewModelFactory(this.f17417e, false);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFragment$k */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/fragment/app/Fragment;", "invoke", "()Landroidx/fragment/app/Fragment;", "v3/n", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4951k extends Lambda implements InterfaceC10177a<Fragment> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Fragment f17418e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4951k(Fragment fragment) {
            super(0);
            this.f17418e = fragment;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final Fragment invoke() {
            return this.f17418e;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFragment$l */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/ViewModelStoreOwner;", "invoke", "()Landroidx/lifecycle/ViewModelStoreOwner;", "v3/o", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4952l extends Lambda implements InterfaceC10177a<ViewModelStoreOwner> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC10177a f17419e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4952l(InterfaceC10177a interfaceC10177a) {
            super(0);
            this.f17419e = interfaceC10177a;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final ViewModelStoreOwner invoke() {
            return (ViewModelStoreOwner) this.f17419e.invoke();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFragment$m */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/ViewModelStore;", "invoke", "()Landroidx/lifecycle/ViewModelStore;", "v3/p", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4953m extends Lambda implements InterfaceC10177a<ViewModelStore> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Lazy5 f17420e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4953m(Lazy5 lazy5) {
            super(0);
            this.f17420e = lazy5;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final ViewModelStore invoke() {
            return FragmentViewModelLazy.m40906viewModels$lambda1(this.f17420e).getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFragment$n */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/viewmodel/CreationExtras;", "invoke", "()Landroidx/lifecycle/viewmodel/CreationExtras;", "v3/q", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4954n extends Lambda implements InterfaceC10177a<CreationExtras> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC10177a f17421e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Lazy5 f17422i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4954n(InterfaceC10177a interfaceC10177a, Lazy5 lazy5) {
            super(0);
            this.f17421e = interfaceC10177a;
            this.f17422i = lazy5;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final CreationExtras invoke() {
            CreationExtras creationExtras;
            InterfaceC10177a interfaceC10177a = this.f17421e;
            if (interfaceC10177a != null && (creationExtras = (CreationExtras) interfaceC10177a.invoke()) != null) {
                return creationExtras;
            }
            ViewModelStoreOwner viewModelStoreOwnerM40906viewModels$lambda1 = FragmentViewModelLazy.m40906viewModels$lambda1(this.f17422i);
            HasDefaultViewModelProviderFactory hasDefaultViewModelProviderFactory = viewModelStoreOwnerM40906viewModels$lambda1 instanceof HasDefaultViewModelProviderFactory ? (HasDefaultViewModelProviderFactory) viewModelStoreOwnerM40906viewModels$lambda1 : null;
            return hasDefaultViewModelProviderFactory != null ? hasDefaultViewModelProviderFactory.getDefaultViewModelCreationExtras() : CreationExtras.Empty.INSTANCE;
        }
    }

    public LowLevelPreferencesFragment() {
        C4950j c4950j = new C4950j(null);
        Lazy5 lazy5M27661a = LazyJVM.m27661a(Lazy7.NONE, new C4952l(new C4951k(this)));
        this.vm = FragmentViewModelLazy.createViewModelLazy(this, Reflection.m34216b(LowLevelPreferencesViewModel.class), new C4953m(lazy5M27661a), new C4954n(null, lazy5M27661a), c4950j);
        this.catalogHost = new FragmentSettingHost(this, new SettingFlowsImpl(this), null, new C4944d(this), 4, null);
    }

    /* JADX INFO: renamed from: L */
    private final void m18346L(View option) {
        final PopupInterface2 popupInterface2M7711a = PopupPackager2.m7711a(option, C7992h.f28488m, new C4947g(option, this));
        option.setOnClickListener(new View.OnClickListener() { // from class: T1.d
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                LowLevelPreferencesFragment.m18347M(popupInterface2M7711a, view);
            }
        });
    }

    /* JADX INFO: renamed from: M */
    public static final void m18347M(PopupInterface2 popup, View view) {
        Intrinsics3.m34267g(popup, "$popup");
        popup.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: N */
    public final RecyclerAssistant m18348N(View view, OptionalHolder<List<CatalogRow>> holder) {
        return LinearRecyclerPackager2.m8585c(view, C7990f.f27788U7, null, new C4948h(holder, this, view), 4, null);
    }

    /* JADX INFO: renamed from: K */
    public final LowLevelPreferencesViewModel m18350K() {
        return (LowLevelPreferencesViewModel) this.vm.getValue();
    }

    /* JADX INFO: renamed from: O */
    public final void m18351O(View sourceView) {
        FragmentActivity activity = getActivity();
        if (activity == null) {
            return;
        }
        DefaultDialogPackager2.m1302b(activity, "Reset to default dialog", null, sourceView, new C4949i(), 4, null);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics3.m34267g(inflater, "inflater");
        return inflater.inflate(C7991g.f28150C1, container, false);
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        this.assistant = null;
        super.onDestroyView();
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        NavBackStackEntry previousBackStackEntry;
        SavedStateHandle savedStateHandle;
        CollapsingView collapsingView;
        RecyclerView.LayoutManager layoutManager;
        super.onPause();
        NavController navControllerM23994c = FragmentExtensions.m23994c(this);
        if (navControllerM23994c == null || (previousBackStackEntry = navControllerM23994c.getPreviousBackStackEntry()) == null || (savedStateHandle = previousBackStackEntry.getSavedStateHandle()) == null) {
            return;
        }
        RecyclerView recyclerView = this.recyclerView;
        savedStateHandle.set("recent_list_state", (recyclerView == null || (layoutManager = recyclerView.getLayoutManager()) == null) ? null : layoutManager.onSaveInstanceState());
        View view = getView();
        savedStateHandle.set("is_collapsing_view_collapsed", Boolean.valueOf((view == null || (collapsingView = (CollapsingView) view.findViewById(C7990f.f27983m2)) == null) ? false : collapsingView.m24229o()));
    }

    @Override // p152P1.BackButtonTelemetryTrackingFragment, com.adguard.android.p298ui.fragment.BackButtonFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        NavBackStackEntry previousBackStackEntry;
        SavedStateHandle savedStateHandle;
        Intrinsics3.m34267g(view, "view");
        super.onViewCreated(view, savedInstanceState);
        NavController navControllerM23994c = FragmentExtensions.m23994c(this);
        Parcelable parcelable = (navControllerM23994c == null || (previousBackStackEntry = navControllerM23994c.getPreviousBackStackEntry()) == null || (savedStateHandle = previousBackStackEntry.getSavedStateHandle()) == null) ? null : (Parcelable) savedStateHandle.get("recent_list_state");
        this.recyclerView = (RecyclerView) view.findViewById(C7990f.f27788U7);
        View viewFindViewById = view.findViewById(C7990f.f27944i7);
        if (viewFindViewById != null) {
            m18346L(viewFindViewById);
        }
        CollapsingView collapsingView = (CollapsingView) view.findViewById(C7990f.f27983m2);
        CollapsingView.FadeStrategy fadeStrategy = CollapsingView.FadeStrategy.FadeInFadeOut;
        collapsingView.m24223i(MapsJVM.m28275e(Tuples3.m27680a(fadeStrategy, CollectionsJVM.m28616e(Integer.valueOf(C7990f.f27972l2)))), MapsJVM.m28275e(Tuples3.m27680a(fadeStrategy, CollectionsJVM.m28616e(Integer.valueOf(C7990f.f28133z9)))));
        RealTimeLiveData<OptionalHolder<List<CatalogRow>>> realTimeLiveDataM6015c = m18350K().m6015c();
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics3.m34266f(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        realTimeLiveDataM6015c.observe(viewLifecycleOwner, new C4946f(new C4945e(view, parcelable, collapsingView)));
        m18350K().m6017f();
    }

    @Override // p255Z4.NavigationFragment
    /* JADX INFO: renamed from: v */
    public boolean mo14048v() {
        NavBackStackEntry previousBackStackEntry;
        SavedStateHandle savedStateHandle;
        NavController navControllerM23994c = FragmentExtensions.m23994c(this);
        if (navControllerM23994c != null && (previousBackStackEntry = navControllerM23994c.getPreviousBackStackEntry()) != null && (savedStateHandle = previousBackStackEntry.getSavedStateHandle()) != null) {
            savedStateHandle.remove("recent_list_state");
            savedStateHandle.remove("is_collapsing_view_collapsed");
        }
        return super.mo14048v();
    }
}
