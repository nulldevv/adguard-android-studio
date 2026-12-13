package com.adguard.android.p298ui.fragment.preferences.filters;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.StringRes;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentViewModelLazy;
import androidx.p562lifecycle.HasDefaultViewModelProviderFactory;
import androidx.p562lifecycle.LifecycleOwner;
import androidx.p562lifecycle.Observer;
import androidx.p562lifecycle.ViewModelProvider;
import androidx.p562lifecycle.ViewModelStore;
import androidx.p562lifecycle.ViewModelStoreOwner;
import androidx.p562lifecycle.viewmodel.CreationExtras;
import androidx.recyclerview.widget.RecyclerView;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.android.p298ui.fragment.preferences.filters.FiltersFragment;
import com.adguard.mobile.multikit.common.p300ui.view.AnimationView;
import com.adguard.mobile.multikit.common.p300ui.view.collapsing.CollapsingView;
import com.adguard.mobile.multikit.common.p300ui.view.collapsing.CollapsingViewOrchestrator;
import com.adguard.mobile.multikit.common.p300ui.view.construct.ConstructLEIT;
import com.adguard.mobile.multikit.common.telemetry.TelemetryTrackingAssistant;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import p026C5.OptionalHolder;
import p152P1.BackButtonTelemetryTrackingFragment;
import p232X1.FiltersScreenSearch;
import p315e.C7990f;
import p315e.C7991g;
import p323e7.Lazy5;
import p323e7.Lazy7;
import p323e7.LazyJVM;
import p323e7.Tuples3;
import p323e7.Unit;
import p334f7.Collections4;
import p334f7.CollectionsJVM;
import p334f7.Iterables2;
import p334f7.MapsJVM;
import p334f7.MutableCollections;
import p334f7._Collections;
import p343g5.Navigation2;
import p343g5.RealTimeLiveData;
import p343g5.SoftInputModeAssistant;
import p354h5.Animation;
import p461r2.SearchQueryNormalization;
import p488t7.InterfaceC10177a;
import p488t7.InterfaceC10191o;
import p506v3.ViewModelFactory;
import p544z.EventRefererPage;
import p554I2.FiltersViewModel;
import p557N4.AbstractC1350S;
import p557N4.DividerHandlers;
import p557N4.LinearRecyclerPackager;
import p557N4.LinearRecyclerPackager2;
import p557N4.PlaceholderHandler;
import p557N4.RecyclerAdapter;
import p557N4.RecyclerAssistant;
import p557N4.SearchHandlers;
import p557N4.SearchTransformHandlers;
import p557N4.UniversalViewHolder;
import p568kotlin.Function;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.functions.Function2;
import p568kotlin.jvm.internal.FunctionAdapter;
import p568kotlin.jvm.internal.FunctionReferenceImpl;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Reflection;
import p570o2.CatalogRow;
import p570o2.EntityAdapter;
import p570o2.FragmentSettingHost;
import p570o2.SettingDescriptor;
import p570o2.SettingKey;
import p570o2.SettingRow;
import p570o2.SettingText;

/* JADX INFO: compiled from: FiltersFragment.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\u0088\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 C2\u00020\u0001:\u0003DEFB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ!\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0017\u0010\u0003J\u000f\u0010\u0018\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0018\u0010\u0003J-\u0010!\u001a\u00020 2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u001b2\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001dH\u0002¢\u0006\u0004\b!\u0010\"J5\u0010%\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030$0#*\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030$0#2\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001dH\u0002¢\u0006\u0004\b%\u0010&J#\u0010*\u001a\u00020\u00142\u0006\u0010(\u001a\u00020'2\n\u0010)\u001a\u0006\u0012\u0002\b\u00030$H\u0002¢\u0006\u0004\b*\u0010+R\u0014\u0010/\u001a\u00020,8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.R\u001b\u00105\u001a\u0002008BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b3\u00104R\u0018\u0010\u001c\u001a\u0004\u0018\u00010\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u00107R\u0018\u00109\u001a\u0004\u0018\u00010\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b8\u00107R\u0018\u0010\u001a\u001a\u0004\u0018\u00010\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u0010;R\u0018\u0010>\u001a\u0004\u0018\u00010 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u0010=R\u0014\u0010B\u001a\u00020?8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b@\u0010A¨\u0006G"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/preferences/filters/FiltersFragment;", "LP1/j;", "<init>", "()V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "Le7/E;", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Lz/e;", "M", "()Lz/e;", "", "v", "()Z", "onDestroyView", "K", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;", "searchView", "LC5/b;", "LI2/A$a;", "holder", "LN4/Q;", "O", "(Landroidx/recyclerview/widget/RecyclerView;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;LC5/b;)LN4/Q;", "", "LN4/S;", "P", "(Ljava/util/List;LC5/b;)Ljava/util/List;", "", "query", "recyclerEntity", "L", "(Ljava/lang/String;LN4/S;)Z", "Lo2/u;", "m", "Lo2/u;", "catalogHost", "LI2/A;", "n", "Le7/g;", "N", "()LI2/A;", "vm", "o", "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;", "p", "collapsedSearchView", "q", "Landroidx/recyclerview/widget/RecyclerView;", "r", "LN4/Q;", "recyclerAssistant", "Lg5/q;", "s", "Lg5/q;", "softInputModeAssistant", "t", "a", "b", "c", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class FiltersFragment extends BackButtonTelemetryTrackingFragment {

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public final FragmentSettingHost catalogHost = new FragmentSettingHost(this, null, mo9433c(), new C5438d(this), 2, null);

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public final Lazy5 vm;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public ConstructLEIT searchView;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    public ConstructLEIT collapsedSearchView;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    public RecyclerView recyclerView;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    public RecyclerAssistant recyclerAssistant;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    public final SoftInputModeAssistant softInputModeAssistant;

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.filters.FiltersFragment$b */
    /* JADX INFO: compiled from: FiltersFragment.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/preferences/filters/FiltersFragment$b;", "LN4/S;", "<init>", "()V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class C5436b extends AbstractC1350S<C5436b> {

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.filters.FiltersFragment$b$a */
        /* JADX INFO: compiled from: FiltersFragment.kt */
        @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"LN4/e0$a;", "LN4/e0;", "Landroid/view/View;", "<anonymous parameter 0>", "LN4/P$b;", "LN4/P;", "<anonymous parameter 1>", "Le7/E;", "a", "(LN4/e0$a;Landroid/view/View;LN4/P$b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10191o<UniversalViewHolder.a, View, RecyclerAdapter.b, Unit> {

            /* JADX INFO: renamed from: e */
            public static final a f19142e = new a();

            public a() {
                super(3);
            }

            /* JADX INFO: renamed from: a */
            public final void m19669a(UniversalViewHolder.a aVar, View view, RecyclerAdapter.b bVar) {
                Intrinsics3.m34267g(aVar, "$this$null");
                Intrinsics3.m34267g(view, "<anonymous parameter 0>");
                Intrinsics3.m34267g(bVar, "<anonymous parameter 1>");
            }

            @Override // p488t7.InterfaceC10191o
            public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, View view, RecyclerAdapter.b bVar) {
                m19669a(aVar, view, bVar);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.filters.FiltersFragment$b$b */
        /* JADX INFO: compiled from: FiltersFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/preferences/filters/FiltersFragment$b;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/preferences/filters/FiltersFragment$b;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<C5436b, Boolean> {

            /* JADX INFO: renamed from: e */
            public static final b f19143e = new b();

            public b() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C5436b it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.TRUE;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.filters.FiltersFragment$b$c */
        /* JADX INFO: compiled from: FiltersFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/preferences/filters/FiltersFragment$b;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/preferences/filters/FiltersFragment$b;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class c extends Lambda implements Function1<C5436b, Boolean> {

            /* JADX INFO: renamed from: e */
            public static final c f19144e = new c();

            public c() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C5436b it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.TRUE;
            }
        }

        public C5436b() {
            super(C7991g.f28390n4, a.f19142e, null, b.f19143e, c.f19144e, false, 36, null);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.filters.FiltersFragment$c */
    /* JADX INFO: compiled from: FiltersFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\b\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\n"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/preferences/filters/FiltersFragment$c;", "LN4/S;", "", "textId", "<init>", "(I)V", "g", "I", IntegerTokenConverter.CONVERTER_KEY, "()I", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class C5437c extends AbstractC1350S<C5437c> {

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        public final int textId;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.filters.FiltersFragment$c$a */
        /* JADX INFO: compiled from: FiltersFragment.kt */
        @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"LN4/e0$a;", "LN4/e0;", "Landroid/view/View;", "view", "LN4/P$b;", "LN4/P;", "<anonymous parameter 1>", "Le7/E;", "a", "(LN4/e0$a;Landroid/view/View;LN4/P$b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10191o<UniversalViewHolder.a, View, RecyclerAdapter.b, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ int f19146e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(int i10) {
                super(3);
                this.f19146e = i10;
            }

            /* JADX INFO: renamed from: a */
            public final void m19673a(UniversalViewHolder.a aVar, View view, RecyclerAdapter.b bVar) {
                Intrinsics3.m34267g(aVar, "$this$null");
                Intrinsics3.m34267g(view, "view");
                Intrinsics3.m34267g(bVar, "<anonymous parameter 1>");
                TextView textView = view instanceof TextView ? (TextView) view : null;
                if (textView != null) {
                    textView.setText(this.f19146e);
                }
            }

            @Override // p488t7.InterfaceC10191o
            public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, View view, RecyclerAdapter.b bVar) {
                m19673a(aVar, view, bVar);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.filters.FiltersFragment$c$b */
        /* JADX INFO: compiled from: FiltersFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/preferences/filters/FiltersFragment$c;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/preferences/filters/FiltersFragment$c;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<C5437c, Boolean> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ int f19147e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(int i10) {
                super(1);
                this.f19147e = i10;
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C5437c it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.valueOf(this.f19147e == it.getTextId());
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.filters.FiltersFragment$c$c */
        /* JADX INFO: compiled from: FiltersFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/preferences/filters/FiltersFragment$c;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/preferences/filters/FiltersFragment$c;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class c extends Lambda implements Function1<C5437c, Boolean> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ int f19148e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(int i10) {
                super(1);
                this.f19148e = i10;
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C5437c it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.valueOf(this.f19148e == it.getTextId());
            }
        }

        public C5437c(@StringRes int i10) {
            super(C7991g.f28438u3, new a(i10), null, new b(i10), new c(i10), false, 36, null);
            this.textId = i10;
        }

        /* JADX INFO: renamed from: i, reason: from getter */
        public final int getTextId() {
            return this.textId;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.filters.FiltersFragment$d */
    /* JADX INFO: compiled from: FiltersFragment.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class C5438d extends FunctionReferenceImpl implements Function2<Integer, Bundle, Unit> {
        public C5438d(Object obj) {
            super(2, obj, FiltersFragment.class, "navigate", "navigate(ILandroid/os/Bundle;)V", 0);
        }

        /* JADX INFO: renamed from: b */
        public final void m19676b(int i10, Bundle bundle) {
            ((FiltersFragment) this.receiver).m14045o(i10, bundle);
        }

        @Override // p568kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ Unit mo40893invoke(Integer num, Bundle bundle) {
            m19676b(num.intValue(), bundle);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.filters.FiltersFragment$e */
    /* JADX INFO: compiled from: FiltersFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"LC5/b;", "LI2/A$a;", "holder", "Le7/E;", "b", "(LC5/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5439e extends Lambda implements Function1<OptionalHolder<FiltersViewModel.Configuration>, Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ View f19150i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ AnimationView f19151j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ View f19152k;

        /* JADX INFO: renamed from: l */
        public final /* synthetic */ RecyclerView f19153l;

        /* JADX INFO: renamed from: m */
        public final /* synthetic */ CollapsingView f19154m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5439e(View view, AnimationView animationView, View view2, RecyclerView recyclerView, CollapsingView collapsingView) {
            super(1);
            this.f19150i = view;
            this.f19151j = animationView;
            this.f19152k = view2;
            this.f19153l = recyclerView;
            this.f19154m = collapsingView;
        }

        /* JADX INFO: renamed from: c */
        public static final void m19678c(FiltersViewModel.Configuration config, View view) {
            Intrinsics3.m34267g(config, "$config");
            Navigation2 navigation2 = Navigation2.f32346a;
            Context context = view.getContext();
            Intrinsics3.m34266f(context, "getContext(...)");
            Navigation2.m29027F(navigation2, context, config.getFiltersFaqLink(), null, false, 12, null);
        }

        /* JADX INFO: renamed from: b */
        public final void m19679b(OptionalHolder<FiltersViewModel.Configuration> holder) {
            Intrinsics3.m34267g(holder, "holder");
            final FiltersViewModel.Configuration configurationM1363a = holder.m1363a();
            if (configurationM1363a == null) {
                return;
            }
            RecyclerAssistant recyclerAssistant = FiltersFragment.this.recyclerAssistant;
            if (recyclerAssistant != null) {
                recyclerAssistant.m8658a();
                return;
            }
            ConstructLEIT constructLEIT = FiltersFragment.this.searchView;
            if (constructLEIT != null) {
                FiltersFragment filtersFragment = FiltersFragment.this;
                RecyclerView recyclerView = this.f19153l;
                Intrinsics3.m34264d(recyclerView);
                filtersFragment.recyclerAssistant = filtersFragment.m19667O(recyclerView, constructLEIT, holder);
            }
            ImageView imageView = (ImageView) this.f19150i.findViewById(C7990f.f27608E3);
            if (imageView != null) {
                imageView.setOnClickListener(new View.OnClickListener() { // from class: X1.h
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        FiltersFragment.C5439e.m19678c(configurationM1363a, view);
                    }
                });
            }
            Animation animation = Animation.f32811a;
            AnimationView preloader = this.f19151j;
            Intrinsics3.m34266f(preloader, "$preloader");
            Animation.m29564q(animation, preloader, new View[]{this.f19152k, this.f19153l, this.f19154m}, null, 4, null);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(OptionalHolder<FiltersViewModel.Configuration> optionalHolder) {
            m19679b(optionalHolder);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.filters.FiltersFragment$f */
    /* JADX INFO: compiled from: FiltersFragment.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5440f extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ ConstructLEIT f19156i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5440f(ConstructLEIT constructLEIT) {
            super(0);
            this.f19156i = constructLEIT;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            FiltersFragment.this.m19663K();
            this.f19156i.m24362t();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.filters.FiltersFragment$g */
    /* JADX INFO: compiled from: FiltersFragment.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class C5441g implements Observer, FunctionAdapter {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Function1 f19157a;

        public C5441g(Function1 function) {
            Intrinsics3.m34267g(function, "function");
            this.f19157a = function;
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof Observer) && (obj instanceof FunctionAdapter)) {
                return Intrinsics3.m34262b(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // p568kotlin.jvm.internal.FunctionAdapter
        public final Function<?> getFunctionDelegate() {
            return this.f19157a;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        @Override // androidx.p562lifecycle.Observer
        public final /* synthetic */ void onChanged(Object obj) {
            this.f19157a.invoke(obj);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.filters.FiltersFragment$h */
    /* JADX INFO: compiled from: FiltersFragment.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LN4/J;", "Le7/E;", "a", "(LN4/J;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5442h extends Lambda implements Function1<LinearRecyclerPackager, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ ConstructLEIT f19158e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ OptionalHolder<FiltersViewModel.Configuration> f19159i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ FiltersFragment f19160j;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.filters.FiltersFragment$h$a */
        /* JADX INFO: compiled from: FiltersFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002*\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "LN4/S;", "Le7/E;", "invoke", "(Ljava/util/List;)V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<List<AbstractC1350S<?>>, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ OptionalHolder<FiltersViewModel.Configuration> f19161e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ FiltersFragment f19162i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(OptionalHolder<FiltersViewModel.Configuration> optionalHolder, FiltersFragment filtersFragment) {
                super(1);
                this.f19161e = optionalHolder;
                this.f19162i = filtersFragment;
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(List<AbstractC1350S<?>> list) {
                invoke2(list);
                return Unit.f31232a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(List<AbstractC1350S<?>> entities) {
                Intrinsics3.m34267g(entities, "$this$entities");
                FiltersViewModel.Configuration configurationM1363a = this.f19161e.m1363a();
                if (configurationM1363a == null) {
                    return;
                }
                List<CatalogRow> listM4653b = configurationM1363a.m4653b();
                ArrayList<CatalogRow> arrayList = new ArrayList();
                for (Object obj : listM4653b) {
                    if (((CatalogRow) obj).getDescriptor().getKey() instanceof SettingKey.FilterGroup) {
                        arrayList.add(obj);
                    }
                }
                FiltersFragment filtersFragment = this.f19162i;
                ArrayList arrayList2 = new ArrayList(Iterables2.m28635x(arrayList, 10));
                for (CatalogRow catalogRow : arrayList) {
                    arrayList2.add(EntityAdapter.m36059a(catalogRow.getDescriptor(), filtersFragment.catalogHost, catalogRow.getSnapshot()));
                }
                entities.addAll(arrayList2);
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.filters.FiltersFragment$h$b */
        /* JADX INFO: compiled from: FiltersFragment.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LN4/H;", "Le7/E;", "a", "(LN4/H;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<DividerHandlers, Unit> {

            /* JADX INFO: renamed from: e */
            public static final b f19163e = new b();

            public b() {
                super(1);
            }

            /* JADX INFO: renamed from: a */
            public final void m19681a(DividerHandlers divider) {
                Intrinsics3.m34267g(divider, "$this$divider");
                divider.m8576c().m8766g(CollectionsJVM.m28616e(Reflection.m34216b(C5437c.class)));
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(DividerHandlers dividerHandlers) {
                m19681a(dividerHandlers);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.filters.FiltersFragment$h$c */
        /* JADX INFO: compiled from: FiltersFragment.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LN4/U;", "Le7/E;", "a", "(LN4/U;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class c extends Lambda implements Function1<SearchHandlers, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ FiltersFragment f19164e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ OptionalHolder<FiltersViewModel.Configuration> f19165i;

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.filters.FiltersFragment$h$c$a */
            /* JADX INFO: compiled from: FiltersFragment.kt */
            @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LN4/V;", "Le7/E;", "a", "(LN4/V;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class a extends Lambda implements Function1<SearchTransformHandlers, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ FiltersFragment f19166e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ OptionalHolder<FiltersViewModel.Configuration> f19167i;

                /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.filters.FiltersFragment$h$c$a$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: FiltersFragment.kt */
                @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00010\u00002\u0010\u0010\u0002\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "LN4/S;", "it", "a", "(Ljava/util/List;)Ljava/util/List;"}, m34210k = 3, m34211mv = {1, 9, 0})
                public static final class C11243a extends Lambda implements Function1<List<? extends AbstractC1350S<?>>, List<? extends AbstractC1350S<?>>> {

                    /* JADX INFO: renamed from: e */
                    public final /* synthetic */ FiltersFragment f19168e;

                    /* JADX INFO: renamed from: i */
                    public final /* synthetic */ OptionalHolder<FiltersViewModel.Configuration> f19169i;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public C11243a(FiltersFragment filtersFragment, OptionalHolder<FiltersViewModel.Configuration> optionalHolder) {
                        super(1);
                        this.f19168e = filtersFragment;
                        this.f19169i = optionalHolder;
                    }

                    @Override // p568kotlin.jvm.functions.Function1
                    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                    public final List<AbstractC1350S<?>> invoke(List<? extends AbstractC1350S<?>> it) {
                        Intrinsics3.m34267g(it, "it");
                        return this.f19168e.m19668P(it, this.f19169i);
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public a(FiltersFragment filtersFragment, OptionalHolder<FiltersViewModel.Configuration> optionalHolder) {
                    super(1);
                    this.f19166e = filtersFragment;
                    this.f19167i = optionalHolder;
                }

                /* JADX INFO: renamed from: a */
                public final void m19683a(SearchTransformHandlers entitiesToFilter) {
                    Intrinsics3.m34267g(entitiesToFilter, "$this$entitiesToFilter");
                    entitiesToFilter.m8678d(new C11243a(this.f19166e, this.f19167i));
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(SearchTransformHandlers searchTransformHandlers) {
                    m19683a(searchTransformHandlers);
                    return Unit.f31232a;
                }
            }

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.filters.FiltersFragment$h$c$b */
            /* JADX INFO: compiled from: FiltersFragment.kt */
            @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u0006\u0012\u0002\b\u00030\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"LN4/S;", "", "query", "", "a", "(LN4/S;Ljava/lang/String;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class b extends Lambda implements Function2<AbstractC1350S<?>, String, Boolean> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ FiltersFragment f19170e;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public b(FiltersFragment filtersFragment) {
                    super(2);
                    this.f19170e = filtersFragment;
                }

                @Override // p568kotlin.jvm.functions.Function2
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final Boolean mo40893invoke(AbstractC1350S<?> filterWithNormalizedQuery, String query) {
                    Intrinsics3.m34267g(filterWithNormalizedQuery, "$this$filterWithNormalizedQuery");
                    Intrinsics3.m34267g(query, "query");
                    return Boolean.valueOf(this.f19170e.m19664L(query, filterWithNormalizedQuery));
                }
            }

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.filters.FiltersFragment$h$c$c, reason: collision with other inner class name */
            /* JADX INFO: compiled from: FiltersFragment.kt */
            @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u00032\u0010\u0010\u0002\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"", "LN4/S;", "entities", "Le7/E;", "invoke", "(Ljava/util/List;)V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class C11244c extends Lambda implements Function1<List<AbstractC1350S<?>>, Unit> {

                /* JADX INFO: renamed from: e */
                public static final C11244c f19171e = new C11244c();

                public C11244c() {
                    super(1);
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(List<AbstractC1350S<?>> list) {
                    invoke2(list);
                    return Unit.f31232a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(List<AbstractC1350S<?>> entities) {
                    Intrinsics3.m34267g(entities, "entities");
                    ArrayList arrayList = new ArrayList();
                    int i10 = 0;
                    for (AbstractC1350S<?> abstractC1350S : entities) {
                        AbstractC1350S abstractC1350S2 = (AbstractC1350S) (i10 == entities.size() + (-1) ? null : _Collections.m28205f0(entities, i10 + 1));
                        if ((abstractC1350S instanceof C5437c) && (abstractC1350S2 == null || (abstractC1350S2 instanceof C5437c) || (abstractC1350S2 instanceof C5436b))) {
                            arrayList.add(abstractC1350S);
                        }
                        i10++;
                    }
                    entities.removeAll(arrayList);
                }
            }

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.filters.FiltersFragment$h$c$d */
            /* JADX INFO: compiled from: FiltersFragment.kt */
            @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LN4/L;", "Le7/E;", "a", "(LN4/L;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class d extends Lambda implements Function1<PlaceholderHandler, Unit> {

                /* JADX INFO: renamed from: e */
                public static final d f19172e = new d();

                /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.filters.FiltersFragment$h$c$d$a */
                /* JADX INFO: compiled from: FiltersFragment.kt */
                @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\u0010\u0010\u0002\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"", "LN4/S;", "list", "", "a", "(Ljava/util/List;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
                public static final class a extends Lambda implements Function1<List<? extends AbstractC1350S<?>>, Boolean> {

                    /* JADX INFO: renamed from: e */
                    public static final a f19173e = new a();

                    public a() {
                        super(1);
                    }

                    @Override // p568kotlin.jvm.functions.Function1
                    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                    public final Boolean invoke(List<? extends AbstractC1350S<?>> list) {
                        Intrinsics3.m34267g(list, "list");
                        boolean z9 = true;
                        if (!(list instanceof Collection) || !list.isEmpty()) {
                            Iterator<T> it = list.iterator();
                            while (it.hasNext()) {
                                if (!(((AbstractC1350S) it.next()) instanceof C5437c)) {
                                    z9 = false;
                                    break;
                                }
                            }
                        }
                        return Boolean.valueOf(z9);
                    }
                }

                public d() {
                    super(1);
                }

                /* JADX INFO: renamed from: a */
                public final void m19686a(PlaceholderHandler placeholder) {
                    Intrinsics3.m34267g(placeholder, "$this$placeholder");
                    placeholder.m8589c(a.f19173e);
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(PlaceholderHandler placeholderHandler) {
                    m19686a(placeholderHandler);
                    return Unit.f31232a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(FiltersFragment filtersFragment, OptionalHolder<FiltersViewModel.Configuration> optionalHolder) {
                super(1);
                this.f19164e = filtersFragment;
                this.f19165i = optionalHolder;
            }

            /* JADX INFO: renamed from: a */
            public final void m19682a(SearchHandlers search) {
                Intrinsics3.m34267g(search, "$this$search");
                search.m8665a(new a(this.f19164e, this.f19165i));
                SearchQueryNormalization.m37725a(search, new b(this.f19164e));
                search.m8673i(C11244c.f19171e);
                search.m8672h(new C5436b(), d.f19172e);
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(SearchHandlers searchHandlers) {
                m19682a(searchHandlers);
                return Unit.f31232a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5442h(ConstructLEIT constructLEIT, OptionalHolder<FiltersViewModel.Configuration> optionalHolder, FiltersFragment filtersFragment) {
            super(1);
            this.f19158e = constructLEIT;
            this.f19159i = optionalHolder;
            this.f19160j = filtersFragment;
        }

        /* JADX INFO: renamed from: a */
        public final void m19680a(LinearRecyclerPackager linearRecycler) {
            Intrinsics3.m34267g(linearRecycler, "$this$linearRecycler");
            linearRecycler.m8719r(new a(this.f19159i, this.f19160j));
            linearRecycler.m8718q(b.f19163e);
            linearRecycler.m8727z(this.f19158e, new c(this.f19160j, this.f19159i));
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(LinearRecyclerPackager linearRecyclerPackager) {
            m19680a(linearRecyclerPackager);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.filters.FiltersFragment$i */
    /* JADX INFO: compiled from: FragmentExtensions.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "T", "Landroidx/lifecycle/ViewModelProvider$Factory;", "invoke", "()Landroidx/lifecycle/ViewModelProvider$Factory;", "v3/r", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5443i extends Lambda implements InterfaceC10177a<ViewModelProvider.Factory> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f19174e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5443i(String str) {
            super(0);
            this.f19174e = str;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final ViewModelProvider.Factory invoke() {
            return new ViewModelFactory(this.f19174e, false);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.filters.FiltersFragment$j */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/fragment/app/Fragment;", "invoke", "()Landroidx/fragment/app/Fragment;", "v3/n", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5444j extends Lambda implements InterfaceC10177a<Fragment> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Fragment f19175e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5444j(Fragment fragment) {
            super(0);
            this.f19175e = fragment;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final Fragment invoke() {
            return this.f19175e;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.filters.FiltersFragment$k */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/ViewModelStoreOwner;", "invoke", "()Landroidx/lifecycle/ViewModelStoreOwner;", "v3/o", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5445k extends Lambda implements InterfaceC10177a<ViewModelStoreOwner> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC10177a f19176e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5445k(InterfaceC10177a interfaceC10177a) {
            super(0);
            this.f19176e = interfaceC10177a;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final ViewModelStoreOwner invoke() {
            return (ViewModelStoreOwner) this.f19176e.invoke();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.filters.FiltersFragment$l */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/ViewModelStore;", "invoke", "()Landroidx/lifecycle/ViewModelStore;", "v3/p", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5446l extends Lambda implements InterfaceC10177a<ViewModelStore> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Lazy5 f19177e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5446l(Lazy5 lazy5) {
            super(0);
            this.f19177e = lazy5;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final ViewModelStore invoke() {
            return FragmentViewModelLazy.m40906viewModels$lambda1(this.f19177e).getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.filters.FiltersFragment$m */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/viewmodel/CreationExtras;", "invoke", "()Landroidx/lifecycle/viewmodel/CreationExtras;", "v3/q", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5447m extends Lambda implements InterfaceC10177a<CreationExtras> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC10177a f19178e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Lazy5 f19179i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5447m(InterfaceC10177a interfaceC10177a, Lazy5 lazy5) {
            super(0);
            this.f19178e = interfaceC10177a;
            this.f19179i = lazy5;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final CreationExtras invoke() {
            CreationExtras creationExtras;
            InterfaceC10177a interfaceC10177a = this.f19178e;
            if (interfaceC10177a != null && (creationExtras = (CreationExtras) interfaceC10177a.invoke()) != null) {
                return creationExtras;
            }
            ViewModelStoreOwner viewModelStoreOwnerM40906viewModels$lambda1 = FragmentViewModelLazy.m40906viewModels$lambda1(this.f19179i);
            HasDefaultViewModelProviderFactory hasDefaultViewModelProviderFactory = viewModelStoreOwnerM40906viewModels$lambda1 instanceof HasDefaultViewModelProviderFactory ? (HasDefaultViewModelProviderFactory) viewModelStoreOwnerM40906viewModels$lambda1 : null;
            return hasDefaultViewModelProviderFactory != null ? hasDefaultViewModelProviderFactory.getDefaultViewModelCreationExtras() : CreationExtras.Empty.INSTANCE;
        }
    }

    public FiltersFragment() {
        C5443i c5443i = new C5443i(null);
        Lazy5 lazy5M27661a = LazyJVM.m27661a(Lazy7.NONE, new C5445k(new C5444j(this)));
        this.vm = FragmentViewModelLazy.createViewModelLazy(this, Reflection.m34216b(FiltersViewModel.class), new C5446l(lazy5M27661a), new C5447m(null, lazy5M27661a), c5443i);
        this.softInputModeAssistant = new SoftInputModeAssistant(this);
    }

    /* JADX INFO: renamed from: K */
    public final void m19663K() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            arguments.putIntegerArrayList("filter_ids", null);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: L */
    public final boolean m19664L(String query, AbstractC1350S<?> recyclerEntity) {
        if (recyclerEntity instanceof C5437c) {
            return true;
        }
        if (recyclerEntity instanceof SettingRow) {
            SettingRow settingRow = (SettingRow) recyclerEntity;
            if ((settingRow.getDescriptor().getKey() instanceof SettingKey.Filter) && FiltersScreenSearch.f12074a.m13400c(settingRow, query)) {
                return true;
            }
        }
        return false;
    }

    @Override // p152P1.BackButtonTelemetryTrackingFragment, com.adguard.mobile.multikit.common.telemetry.TelemetryTrackingAssistant
    /* JADX INFO: renamed from: M, reason: merged with bridge method [inline-methods] */
    public EventRefererPage mo9433c() {
        return EventRefererPage.FiltersScreen;
    }

    /* JADX INFO: renamed from: N */
    public final FiltersViewModel m19666N() {
        return (FiltersViewModel) this.vm.getValue();
    }

    /* JADX INFO: renamed from: O */
    public final RecyclerAssistant m19667O(RecyclerView recyclerView, ConstructLEIT searchView, OptionalHolder<FiltersViewModel.Configuration> holder) {
        return LinearRecyclerPackager2.m8586d(recyclerView, null, new C5442h(searchView, holder, this), 2, null);
    }

    /* JADX INFO: renamed from: P */
    public final List<AbstractC1350S<?>> m19668P(List<? extends AbstractC1350S<?>> list, OptionalHolder<FiltersViewModel.Configuration> optionalHolder) {
        Object next;
        List listM28624m;
        SettingDescriptor descriptor;
        SettingDescriptor descriptor2;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            FiltersViewModel.Configuration configurationM1363a = optionalHolder.m1363a();
            if (configurationM1363a == null) {
                listM28624m = Collections4.m28624m();
            } else {
                SettingRow settingRow = obj instanceof SettingRow ? (SettingRow) obj : null;
                SettingKey key = (settingRow == null || (descriptor2 = settingRow.getDescriptor()) == null) ? null : descriptor2.getKey();
                SettingKey.FilterGroup filterGroup = key instanceof SettingKey.FilterGroup ? (SettingKey.FilterGroup) key : null;
                if (filterGroup == null) {
                    listM28624m = Collections4.m28624m();
                } else {
                    ArrayList arrayList2 = new ArrayList();
                    Iterator<T> it = configurationM1363a.m4653b().iterator();
                    do {
                        if (!it.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it.next();
                    } while (!Intrinsics3.m34262b(((CatalogRow) next).getDescriptor().getKey(), filterGroup));
                    CatalogRow catalogRow = (CatalogRow) next;
                    SettingText title = (catalogRow == null || (descriptor = catalogRow.getDescriptor()) == null) ? null : descriptor.getTitle();
                    SettingText.Resource resource = title instanceof SettingText.Resource ? (SettingText.Resource) title : null;
                    if (resource != null) {
                        arrayList2.add(new C5437c(resource.getResId()));
                    }
                    List<CatalogRow> listM4653b = configurationM1363a.m4653b();
                    ArrayList<CatalogRow> arrayList3 = new ArrayList();
                    for (Object obj2 : listM4653b) {
                        CatalogRow catalogRow2 = (CatalogRow) obj2;
                        if (Intrinsics3.m34262b(catalogRow2.getDescriptor().getCategory().getEntryKey(), filterGroup) && (catalogRow2.getDescriptor().getKey() instanceof SettingKey.Filter)) {
                            arrayList3.add(obj2);
                        }
                    }
                    ArrayList arrayList4 = new ArrayList(Iterables2.m28635x(arrayList3, 10));
                    for (CatalogRow catalogRow3 : arrayList3) {
                        arrayList4.add(EntityAdapter.m36059a(catalogRow3.getDescriptor(), this.catalogHost, catalogRow3.getSnapshot()));
                    }
                    arrayList2.addAll(arrayList4);
                    listM28624m = arrayList2;
                }
            }
            MutableCollections.m28640C(arrayList, listM28624m);
        }
        return arrayList;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics3.m34267g(inflater, "inflater");
        return inflater.inflate(C7991g.f28211M0, container, false);
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        this.recyclerAssistant = null;
        this.recyclerView = null;
        super.onDestroyView();
    }

    @Override // p152P1.BackButtonTelemetryTrackingFragment, com.adguard.android.p298ui.fragment.BackButtonFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        ConstructLEIT constructLEIT;
        ArrayList<Integer> integerArrayList;
        Intrinsics3.m34267g(view, "view");
        super.onViewCreated(view, savedInstanceState);
        SoftInputModeAssistant softInputModeAssistant = this.softInputModeAssistant;
        View viewFindViewById = view.findViewById(C7990f.f27788U7);
        Intrinsics3.m34266f(viewFindViewById, "findViewById(...)");
        softInputModeAssistant.m29073A((RecyclerView) viewFindViewById);
        Bundle arguments = getArguments();
        List<Integer> listM28194Z0 = (arguments == null || (integerArrayList = arguments.getIntegerArrayList("filter_ids")) == null) ? null : _Collections.m28194Z0(integerArrayList);
        RecyclerView recyclerView = (RecyclerView) view.findViewById(C7990f.f27788U7);
        this.recyclerView = recyclerView;
        this.searchView = (ConstructLEIT) view.findViewById(C7990f.f28132z8);
        this.collapsedSearchView = (ConstructLEIT) view.findViewById(C7990f.f27961k2);
        AnimationView animationView = (AnimationView) view.findViewById(C7990f.f28076u7);
        View viewFindViewById2 = view.findViewById(C7990f.f27679K8);
        CollapsingView collapsingView = (CollapsingView) view.findViewById(C7990f.f27983m2);
        collapsingView.setExpanded(true);
        CollapsingViewOrchestrator collapsingViewOrchestrator = CollapsingViewOrchestrator.f25516a;
        ConstructLEIT constructLEIT2 = this.searchView;
        ConstructLEIT constructLEIT3 = this.collapsedSearchView;
        CollapsingView.FadeStrategy fadeStrategy = CollapsingView.FadeStrategy.FadeInFadeOut;
        collapsingViewOrchestrator.m24242a(collapsingView, constructLEIT2, constructLEIT3, MapsJVM.m28275e(Tuples3.m27680a(fadeStrategy, Collections4.m28627p(Integer.valueOf(C7990f.f28133z9), Integer.valueOf(C7990f.f27797V5), Integer.valueOf(C7990f.f27679K8)))), MapsJVM.m28275e(Tuples3.m27680a(fadeStrategy, Collections4.m28627p(Integer.valueOf(C7990f.f27961k2), Integer.valueOf(C7990f.f27972l2)))));
        if (listM28194Z0 != null && !listM28194Z0.isEmpty() && (constructLEIT = this.searchView) != null) {
            constructLEIT.setText(FiltersScreenSearch.f12074a.m13398a(listM28194Z0));
        }
        RealTimeLiveData<OptionalHolder<FiltersViewModel.Configuration>> realTimeLiveDataM4651g = m19666N().m4651g();
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics3.m34266f(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        realTimeLiveDataM4651g.observe(viewLifecycleOwner, new C5441g(new C5439e(view, animationView, viewFindViewById2, recyclerView, collapsingView)));
        for (ConstructLEIT constructLEIT4 : Collections4.m28629r(this.searchView, this.collapsedSearchView)) {
            constructLEIT4.setEndIconClickListener(new C5440f(constructLEIT4));
        }
        TelemetryTrackingAssistant.DefaultImpls.m23792c(this, m19666N(), null, 1, null);
        m19666N().m6017f();
    }

    @Override // p255Z4.NavigationFragment
    /* JADX INFO: renamed from: v */
    public boolean mo14048v() {
        ConstructLEIT constructLEIT;
        m19663K();
        ConstructLEIT constructLEIT2 = this.searchView;
        return (constructLEIT2 != null && Intrinsics3.m34262b(constructLEIT2.m24362t(), Boolean.TRUE)) || ((constructLEIT = this.collapsedSearchView) != null && Intrinsics3.m34262b(constructLEIT.m24362t(), Boolean.TRUE)) || super.mo14048v();
    }
}
