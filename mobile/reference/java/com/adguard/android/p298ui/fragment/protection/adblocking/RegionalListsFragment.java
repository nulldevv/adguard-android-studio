package com.adguard.android.p298ui.fragment.protection.adblocking;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.core.text.HtmlCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentViewModelLazy;
import androidx.p562lifecycle.HasDefaultViewModelProviderFactory;
import androidx.p562lifecycle.LifecycleOwner;
import androidx.p562lifecycle.Observer;
import androidx.p562lifecycle.ViewModelProvider;
import androidx.p562lifecycle.ViewModelStore;
import androidx.p562lifecycle.ViewModelStoreOwner;
import androidx.p562lifecycle.viewmodel.CreationExtras;
import androidx.recyclerview.widget.RecyclerView;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.joran.action.Action;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.android.p298ui.fragment.protection.adblocking.RegionalListsFragment;
import com.adguard.mobile.multikit.common.p300ui.extension.FragmentExtensions;
import com.adguard.mobile.multikit.common.p300ui.view.AnimationView;
import com.adguard.mobile.multikit.common.p300ui.view.collapsing.CollapsingView;
import com.adguard.mobile.multikit.common.p300ui.view.collapsing.CollapsingViewOrchestrator;
import com.adguard.mobile.multikit.common.p300ui.view.construct.ConstructITS;
import com.adguard.mobile.multikit.common.p300ui.view.construct.ConstructLEIT;
import com.adguard.mobile.multikit.common.telemetry.TelemetryTrackingAssistant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import p003A2.TransitiveWarningBundle;
import p003A2.TransitiveWarningHandler;
import p025C4.DefaultDialogPackager;
import p025C4.DefaultDialogPackager2;
import p026C5.Holder;
import p026C5.OptionalHolder;
import p035D4.Buttons2;
import p035D4.Buttons3;
import p035D4.DialogProgressAnimation;
import p115L4.PopupInterface2;
import p115L4.PopupItem;
import p115L4.PopupPackager;
import p115L4.PopupPackager2;
import p139N8.Strings2;
import p145O4.PrimaryTransformStrategy;
import p152P1.BackButtonTelemetryTrackingFragment;
import p235X4.ColorStrategy;
import p235X4.ViewColorStrategyExtensions;
import p315e.C7989e;
import p315e.C7990f;
import p315e.C7991g;
import p315e.C7992h;
import p315e.C7996l;
import p323e7.Lazy5;
import p323e7.Lazy7;
import p323e7.LazyJVM;
import p323e7.Tuples3;
import p323e7.Unit;
import p334f7.Collections4;
import p334f7.CollectionsJVM;
import p334f7.Iterables2;
import p334f7.MapsJVM;
import p334f7._Collections;
import p343g5.RealTimeLiveData;
import p343g5.SoftInputModeAssistant;
import p354h5.Animation;
import p438p1.FilterWithMeta;
import p461r2.SearchQueryNormalization;
import p488t7.InterfaceC10177a;
import p488t7.InterfaceC10191o;
import p506v3.ViewModelFactory;
import p528x3.BundleExtensions;
import p538y3.StringExtensions4;
import p539y4.Dialog;
import p539y4.DialogInterface;
import p544z.EventRefererPage;
import p554I2.RegionalListsViewModel;
import p557N4.AbstractC1350S;
import p557N4.C1334B;
import p557N4.CustomSettingsHandler;
import p557N4.LinearRecyclerPackager;
import p557N4.LinearRecyclerPackager2;
import p557N4.PlaceholderHandler;
import p557N4.RecyclerAdapter;
import p557N4.RecyclerAssistant;
import p557N4.SearchHandlers;
import p557N4.UniversalViewHolder;
import p568kotlin.Function;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.functions.Function2;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.FunctionAdapter;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: compiled from: RegionalListsFragment.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\u0092\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 G2\u00020\u0001:\u0003HIJB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ%\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0011\u001a\u00020\u00102\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J-\u0010\u001c\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0017\u001a\u00020\u00162\b\u0010\u0019\u001a\u0004\u0018\u00010\u00182\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ!\u0010\u001e\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010!\u001a\u00020 H\u0016¢\u0006\u0004\b!\u0010\"J\u000f\u0010$\u001a\u00020#H\u0016¢\u0006\u0004\b$\u0010%J\u000f\u0010&\u001a\u00020\tH\u0016¢\u0006\u0004\b&\u0010\u0003J\u000f\u0010'\u001a\u00020\tH\u0016¢\u0006\u0004\b'\u0010\u0003J%\u0010-\u001a\u00020+2\u0006\u0010)\u001a\u00020(2\f\u0010,\u001a\b\u0012\u0004\u0012\u00020+0*H\u0002¢\u0006\u0004\b-\u0010.J\u0017\u00100\u001a\u00020\t2\u0006\u0010/\u001a\u00020\u0004H\u0002¢\u0006\u0004\b0\u00101R\u0018\u00105\u001a\u0004\u0018\u0001028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u00104R\u0018\u00108\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u00107R\u001b\u0010>\u001a\u0002098BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b:\u0010;\u001a\u0004\b<\u0010=R\u0018\u0010B\u001a\u0004\u0018\u00010?8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b@\u0010AR\u0014\u0010F\u001a\u00020C8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bD\u0010E¨\u0006K"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/protection/adblocking/RegionalListsFragment;", "LP1/j;", "<init>", "()V", "Landroid/view/View;", "view", "LC5/b;", "LI2/X$a;", "configuration", "Le7/E;", "S", "(Landroid/view/View;LC5/b;)V", "Landroid/widget/ImageView;", "option", "P", "(Landroid/widget/ImageView;)V", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "configurationHolder", "LN4/Q;", "R", "(Landroidx/recyclerview/widget/RecyclerView;LC5/b;)LN4/Q;", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Lz/e;", "M", "()Lz/e;", "", "v", "()Z", "onResume", "onDestroyView", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "", "", "locales", "N", "(Landroid/content/Context;Ljava/util/List;)Ljava/lang/String;", "sourceView", "T", "(Landroid/view/View;)V", "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;", "m", "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;", "searchView", "n", "LN4/Q;", "recyclerAssistant", "LI2/X;", "o", "Le7/g;", "O", "()LI2/X;", "vm", "LA2/b;", "p", "LA2/b;", "transitiveWarningHandler", "Lg5/q;", "q", "Lg5/q;", "softInputModeAssistant", "r", "a", "b", "c", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class RegionalListsFragment extends BackButtonTelemetryTrackingFragment {

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public ConstructLEIT searchView;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public RecyclerAssistant recyclerAssistant;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public final Lazy5 vm;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    public TransitiveWarningHandler transitiveWarningHandler;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    public final SoftInputModeAssistant softInputModeAssistant;

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.adblocking.RegionalListsFragment$b, reason: from toString */
    /* JADX INFO: compiled from: RegionalListsFragment.kt */
    @Metadata(m34208d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0014\b\u0082\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001BG\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u0012\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\r0\f¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0018\u001a\u00020\n2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u0012R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006¢\u0006\f\n\u0004\b\u001f\u0010!\u001a\u0004\b\"\u0010#R\u001d\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b$\u0010&R#\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\r0\f8\u0006¢\u0006\f\n\u0004\b\u001c\u0010'\u001a\u0004\b(\u0010)¨\u0006*"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/protection/adblocking/RegionalListsFragment$b;", "LN4/B;", "", Action.NAME_ATTRIBUTE, "LX4/a;", "colorStrategy", "", "Lp1/d;", "filters", "LC5/a;", "", "filtersGroupEnabled", "Lkotlin/Function1;", "Le7/E;", "onCheckedChangeListener", "<init>", "(Ljava/lang/String;LX4/a;Ljava/util/List;LC5/a;Lkotlin/jvm/functions/Function1;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "g", "Ljava/lang/String;", "k", "h", "LX4/a;", IntegerTokenConverter.CONVERTER_KEY, "()LX4/a;", "Ljava/util/List;", "getFilters", "()Ljava/util/List;", "j", "LC5/a;", "()LC5/a;", "Lkotlin/jvm/functions/Function1;", "getOnCheckedChangeListener", "()Lkotlin/jvm/functions/Function1;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final /* data */ class FilterGroupEntity extends C1334B<FilterGroupEntity> {

        /* JADX INFO: renamed from: g, reason: from kotlin metadata and from toString */
        public final String name;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata and from toString */
        public final ColorStrategy colorStrategy;

        /* JADX INFO: renamed from: i, reason: from kotlin metadata and from toString */
        public final List<FilterWithMeta> filters;

        /* JADX INFO: renamed from: j, reason: from kotlin metadata and from toString */
        public final Holder<Boolean> filtersGroupEnabled;

        /* JADX INFO: renamed from: k, reason: from kotlin metadata and from toString */
        public final Function1<Boolean, Unit> onCheckedChangeListener;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.adblocking.RegionalListsFragment$b$a */
        /* JADX INFO: compiled from: RegionalListsFragment.kt */
        @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"LN4/e0$a;", "LN4/e0;", "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS;", "view", "LN4/P$b;", "LN4/P;", "<anonymous parameter 1>", "Le7/E;", "a", "(LN4/e0$a;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS;LN4/P$b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10191o<UniversalViewHolder.a, ConstructITS, RecyclerAdapter.b, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ String f21449e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ Holder<Boolean> f21450i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ ColorStrategy f21451j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ Function1<Boolean, Unit> f21452k;

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.adblocking.RegionalListsFragment$b$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: RegionalListsFragment.kt */
            @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "enabled", "Le7/E;", "a", "(Z)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class C11387a extends Lambda implements Function1<Boolean, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ Holder<Boolean> f21453e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ Function1<Boolean, Unit> f21454i;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                public C11387a(Holder<Boolean> holder, Function1<? super Boolean, Unit> function1) {
                    super(1);
                    this.f21453e = holder;
                    this.f21454i = function1;
                }

                /* JADX INFO: renamed from: a */
                public final void m21179a(boolean z9) {
                    this.f21453e.m1362b(Boolean.valueOf(z9));
                    this.f21454i.invoke(Boolean.valueOf(z9));
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                    m21179a(bool.booleanValue());
                    return Unit.f31232a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public a(String str, Holder<Boolean> holder, ColorStrategy colorStrategy, Function1<? super Boolean, Unit> function1) {
                super(3);
                this.f21449e = str;
                this.f21450i = holder;
                this.f21451j = colorStrategy;
                this.f21452k = function1;
            }

            /* JADX INFO: renamed from: a */
            public final void m21178a(UniversalViewHolder.a aVar, ConstructITS view, RecyclerAdapter.b bVar) {
                Intrinsics3.m34267g(aVar, "$this$null");
                Intrinsics3.m34267g(view, "view");
                Intrinsics3.m34267g(bVar, "<anonymous parameter 1>");
                view.setMiddleTitle(this.f21449e);
                view.m24350w(this.f21450i.m1361a().booleanValue(), new C11387a(this.f21450i, this.f21452k));
                view.setSwitchTalkback(this.f21449e);
                ViewColorStrategyExtensions.m13527h(view, this.f21451j);
            }

            @Override // p488t7.InterfaceC10191o
            public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, ConstructITS constructITS, RecyclerAdapter.b bVar) {
                m21178a(aVar, constructITS, bVar);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.adblocking.RegionalListsFragment$b$b */
        /* JADX INFO: compiled from: RegionalListsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/protection/adblocking/RegionalListsFragment$b;", "a", "()Lcom/adguard/android/ui/fragment/protection/adblocking/RegionalListsFragment$b;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements InterfaceC10177a<FilterGroupEntity> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ String f21455e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ ColorStrategy f21456i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ List<FilterWithMeta> f21457j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ Holder<Boolean> f21458k;

            /* JADX INFO: renamed from: l */
            public final /* synthetic */ Function1<Boolean, Unit> f21459l;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public b(String str, ColorStrategy colorStrategy, List<? extends FilterWithMeta> list, Holder<Boolean> holder, Function1<? super Boolean, Unit> function1) {
                super(0);
                this.f21455e = str;
                this.f21456i = colorStrategy;
                this.f21457j = list;
                this.f21458k = holder;
                this.f21459l = function1;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final FilterGroupEntity invoke() {
                return new FilterGroupEntity(this.f21455e, this.f21456i, this.f21457j, this.f21458k, this.f21459l);
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.adblocking.RegionalListsFragment$b$c */
        /* JADX INFO: compiled from: RegionalListsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/protection/adblocking/RegionalListsFragment$b;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/protection/adblocking/RegionalListsFragment$b;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class c extends Lambda implements Function1<FilterGroupEntity, Boolean> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ String f21460e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(String str) {
                super(1);
                this.f21460e = str;
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(FilterGroupEntity it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.valueOf(Intrinsics3.m34262b(it.getName(), this.f21460e));
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.adblocking.RegionalListsFragment$b$d */
        /* JADX INFO: compiled from: RegionalListsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/protection/adblocking/RegionalListsFragment$b;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/protection/adblocking/RegionalListsFragment$b;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class d extends Lambda implements Function1<FilterGroupEntity, Boolean> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ Holder<Boolean> f21461e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ ColorStrategy f21462i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public d(Holder<Boolean> holder, ColorStrategy colorStrategy) {
                super(1);
                this.f21461e = holder;
                this.f21462i = colorStrategy;
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(FilterGroupEntity it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.valueOf(it.m21176j().m1361a().booleanValue() == this.f21461e.m1361a().booleanValue() && this.f21462i == it.getColorStrategy());
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public FilterGroupEntity(String name, ColorStrategy colorStrategy, List<? extends FilterWithMeta> filters, Holder<Boolean> filtersGroupEnabled, Function1<? super Boolean, Unit> onCheckedChangeListener) {
            super(C7991g.f28306b4, new a(name, filtersGroupEnabled, colorStrategy, onCheckedChangeListener), new b(name, colorStrategy, filters, filtersGroupEnabled, onCheckedChangeListener), new c(name), new d(filtersGroupEnabled, colorStrategy), false, 32, null);
            Intrinsics3.m34267g(name, "name");
            Intrinsics3.m34267g(colorStrategy, "colorStrategy");
            Intrinsics3.m34267g(filters, "filters");
            Intrinsics3.m34267g(filtersGroupEnabled, "filtersGroupEnabled");
            Intrinsics3.m34267g(onCheckedChangeListener, "onCheckedChangeListener");
            this.name = name;
            this.colorStrategy = colorStrategy;
            this.filters = filters;
            this.filtersGroupEnabled = filtersGroupEnabled;
            this.onCheckedChangeListener = onCheckedChangeListener;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof FilterGroupEntity)) {
                return false;
            }
            FilterGroupEntity filterGroupEntity = (FilterGroupEntity) other;
            return Intrinsics3.m34262b(this.name, filterGroupEntity.name) && this.colorStrategy == filterGroupEntity.colorStrategy && Intrinsics3.m34262b(this.filters, filterGroupEntity.filters) && Intrinsics3.m34262b(this.filtersGroupEnabled, filterGroupEntity.filtersGroupEnabled) && Intrinsics3.m34262b(this.onCheckedChangeListener, filterGroupEntity.onCheckedChangeListener);
        }

        public int hashCode() {
            return (((((((this.name.hashCode() * 31) + this.colorStrategy.hashCode()) * 31) + this.filters.hashCode()) * 31) + this.filtersGroupEnabled.hashCode()) * 31) + this.onCheckedChangeListener.hashCode();
        }

        /* JADX INFO: renamed from: i, reason: from getter */
        public final ColorStrategy getColorStrategy() {
            return this.colorStrategy;
        }

        /* JADX INFO: renamed from: j */
        public final Holder<Boolean> m21176j() {
            return this.filtersGroupEnabled;
        }

        /* JADX INFO: renamed from: k, reason: from getter */
        public final String getName() {
            return this.name;
        }

        public String toString() {
            return "FilterGroupEntity(name=" + this.name + ", colorStrategy=" + this.colorStrategy + ", filters=" + this.filters + ", filtersGroupEnabled=" + this.filtersGroupEnabled + ", onCheckedChangeListener=" + this.onCheckedChangeListener + ")";
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.adblocking.RegionalListsFragment$c */
    /* JADX INFO: compiled from: RegionalListsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0082\u0004\u0018\u00002\f\u0012\b\u0012\u00060\u0000R\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/protection/adblocking/RegionalListsFragment$c;", "LN4/S;", "Lcom/adguard/android/ui/fragment/protection/adblocking/RegionalListsFragment;", "<init>", "(Lcom/adguard/android/ui/fragment/protection/adblocking/RegionalListsFragment;)V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public final class C5898c extends AbstractC1350S<C5898c> {

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.adblocking.RegionalListsFragment$c$a */
        /* JADX INFO: compiled from: RegionalListsFragment.kt */
        @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"LN4/e0$a;", "LN4/e0;", "Landroid/view/View;", "<anonymous parameter 0>", "LN4/P$b;", "LN4/P;", "<anonymous parameter 1>", "Le7/E;", "a", "(LN4/e0$a;Landroid/view/View;LN4/P$b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10191o<UniversalViewHolder.a, View, RecyclerAdapter.b, Unit> {

            /* JADX INFO: renamed from: e */
            public static final a f21464e = new a();

            public a() {
                super(3);
            }

            /* JADX INFO: renamed from: a */
            public final void m21183a(UniversalViewHolder.a aVar, View view, RecyclerAdapter.b bVar) {
                Intrinsics3.m34267g(aVar, "$this$null");
                Intrinsics3.m34267g(view, "<anonymous parameter 0>");
                Intrinsics3.m34267g(bVar, "<anonymous parameter 1>");
            }

            @Override // p488t7.InterfaceC10191o
            public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, View view, RecyclerAdapter.b bVar) {
                m21183a(aVar, view, bVar);
                return Unit.f31232a;
            }
        }

        public C5898c() {
            super(C7991g.f28313c4, a.f21464e, null, null, null, false, 60, null);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.adblocking.RegionalListsFragment$d */
    /* JADX INFO: compiled from: RegionalListsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\r\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "it", "", "a", "(Ljava/lang/String;)Ljava/lang/CharSequence;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5899d extends Lambda implements Function1<String, CharSequence> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Context f21466i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5899d(Context context) {
            super(1);
            this.f21466i = context;
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final CharSequence invoke(String it) {
            Intrinsics3.m34267g(it, "it");
            return FragmentExtensions.m23996e(RegionalListsFragment.this, StringExtensions4.m40392f(this.f21466i, "ad_blocking_regional_lists_locale", it, C7996l.f30063k0), new Object[0], null, 4, null);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.adblocking.RegionalListsFragment$e */
    /* JADX INFO: compiled from: RegionalListsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "", "filtersLocales", "a", "(Ljava/util/List;)Ljava/lang/String;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5900e extends Lambda implements Function1<List<? extends String>, String> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Context f21468i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5900e(Context context) {
            super(1);
            this.f21468i = context;
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke(List<String> filtersLocales) {
            Intrinsics3.m34267g(filtersLocales, "filtersLocales");
            RegionalListsFragment regionalListsFragment = RegionalListsFragment.this;
            Context it = this.f21468i;
            Intrinsics3.m34266f(it, "$it");
            return regionalListsFragment.m21172N(it, filtersLocales);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.adblocking.RegionalListsFragment$f */
    /* JADX INFO: compiled from: RegionalListsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"LC5/b;", "LI2/X$a;", "it", "Le7/E;", "a", "(LC5/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5901f extends Lambda implements Function1<OptionalHolder<RegionalListsViewModel.Configuration>, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ ImageView f21469e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ ConstructITS f21470i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ RegionalListsFragment f21471j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ View f21472k;

        /* JADX INFO: renamed from: l */
        public final /* synthetic */ RecyclerView f21473l;

        /* JADX INFO: renamed from: m */
        public final /* synthetic */ AnimationView f21474m;

        /* JADX INFO: renamed from: n */
        public final /* synthetic */ CollapsingView f21475n;

        /* JADX INFO: renamed from: o */
        public final /* synthetic */ ConstructLEIT f21476o;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.adblocking.RegionalListsFragment$f$a */
        /* JADX INFO: compiled from: RegionalListsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "it", "Le7/E;", "a", "(Z)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<Boolean, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ RegionalListsFragment f21477e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ View f21478i;

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.adblocking.RegionalListsFragment$f$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: RegionalListsFragment.kt */
            @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "", "filtersLocales", "a", "(Ljava/util/List;)Ljava/lang/String;"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class C11388a extends Lambda implements Function1<List<? extends String>, String> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ RegionalListsFragment f21479e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ View f21480i;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C11388a(RegionalListsFragment regionalListsFragment, View view) {
                    super(1);
                    this.f21479e = regionalListsFragment;
                    this.f21480i = view;
                }

                @Override // p568kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final String invoke(List<String> filtersLocales) {
                    Intrinsics3.m34267g(filtersLocales, "filtersLocales");
                    RegionalListsFragment regionalListsFragment = this.f21479e;
                    Context context = this.f21480i.getContext();
                    Intrinsics3.m34266f(context, "getContext(...)");
                    return regionalListsFragment.m21172N(context, filtersLocales);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(RegionalListsFragment regionalListsFragment, View view) {
                super(1);
                this.f21477e = regionalListsFragment;
                this.f21478i = view;
            }

            /* JADX INFO: renamed from: a */
            public final void m21187a(boolean z9) {
                this.f21477e.m21173O().m5335l(z9, new C11388a(this.f21477e, this.f21478i));
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                m21187a(bool.booleanValue());
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.adblocking.RegionalListsFragment$f$b */
        /* JADX INFO: compiled from: RegionalListsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements InterfaceC10177a<Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ AnimationView f21481e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(AnimationView animationView) {
                super(0);
                this.f21481e = animationView;
            }

            @Override // p488t7.InterfaceC10177a
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f31232a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                this.f21481e.m24171e();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5901f(ImageView imageView, ConstructITS constructITS, RegionalListsFragment regionalListsFragment, View view, RecyclerView recyclerView, AnimationView animationView, CollapsingView collapsingView, ConstructLEIT constructLEIT) {
            super(1);
            this.f21469e = imageView;
            this.f21470i = constructITS;
            this.f21471j = regionalListsFragment;
            this.f21472k = view;
            this.f21473l = recyclerView;
            this.f21474m = animationView;
            this.f21475n = collapsingView;
            this.f21476o = constructLEIT;
        }

        /* JADX INFO: renamed from: a */
        public final void m21186a(OptionalHolder<RegionalListsViewModel.Configuration> it) {
            Intrinsics3.m34267g(it, "it");
            RegionalListsViewModel.Configuration configurationM1363a = it.m1363a();
            if (configurationM1363a == null) {
                return;
            }
            ImageView icon = this.f21469e;
            Intrinsics3.m34266f(icon, "$icon");
            ViewColorStrategyExtensions.m13526g(icon, configurationM1363a.getColorStrategy());
            ConstructITS mainSwitch = this.f21470i;
            Intrinsics3.m34266f(mainSwitch, "$mainSwitch");
            ViewColorStrategyExtensions.m13527h(mainSwitch, configurationM1363a.getColorStrategy());
            ViewColorStrategyExtensions.m13528i(this.f21470i, configurationM1363a.getColorStrategy(), C7989e.f27557z1, C7989e.f27314A1);
            this.f21470i.m24350w(configurationM1363a.getLanguageSpecificAdBlockingEnabled(), new a(this.f21471j, this.f21472k));
            RecyclerAssistant recyclerAssistant = this.f21471j.recyclerAssistant;
            if (recyclerAssistant != null) {
                recyclerAssistant.m8658a();
                return;
            }
            this.f21471j.m21170S(this.f21472k, it);
            RegionalListsFragment regionalListsFragment = this.f21471j;
            RecyclerView recyclerView = this.f21473l;
            Intrinsics3.m34266f(recyclerView, "$recyclerView");
            regionalListsFragment.recyclerAssistant = regionalListsFragment.m21169R(recyclerView, it);
            Animation animation = Animation.f32811a;
            AnimationView preloader = this.f21474m;
            Intrinsics3.m34266f(preloader, "$preloader");
            animation.m29573n(preloader, new View[]{this.f21473l, this.f21475n}, new b(this.f21474m));
            CollapsingViewOrchestrator collapsingViewOrchestrator = CollapsingViewOrchestrator.f25516a;
            CollapsingView collapsingView = this.f21475n;
            ConstructLEIT constructLEIT = this.f21471j.searchView;
            ConstructLEIT constructLEIT2 = this.f21476o;
            CollapsingView.FadeStrategy fadeStrategy = CollapsingView.FadeStrategy.FadeInFadeOut;
            collapsingViewOrchestrator.m24242a(collapsingView, constructLEIT, constructLEIT2, MapsJVM.m28275e(Tuples3.m27680a(fadeStrategy, Collections4.m28627p(Integer.valueOf(C7990f.f28133z9), Integer.valueOf(C7990f.f27797V5), Integer.valueOf(C7990f.f27990m9), Integer.valueOf(C7990f.f28099w8)))), MapsJVM.m28275e(Tuples3.m27680a(fadeStrategy, Collections4.m28627p(Integer.valueOf(C7990f.f27961k2), Integer.valueOf(C7990f.f27972l2)))));
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(OptionalHolder<RegionalListsViewModel.Configuration> optionalHolder) {
            m21186a(optionalHolder);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.adblocking.RegionalListsFragment$g */
    /* JADX INFO: compiled from: RegionalListsFragment.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class C5902g implements Observer, FunctionAdapter {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Function1 f21482a;

        public C5902g(Function1 function) {
            Intrinsics3.m34267g(function, "function");
            this.f21482a = function;
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof Observer) && (obj instanceof FunctionAdapter)) {
                return Intrinsics3.m34262b(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // p568kotlin.jvm.internal.FunctionAdapter
        public final Function<?> getFunctionDelegate() {
            return this.f21482a;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        @Override // androidx.p562lifecycle.Observer
        public final /* synthetic */ void onChanged(Object obj) {
            this.f21482a.invoke(obj);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.adblocking.RegionalListsFragment$h */
    /* JADX INFO: compiled from: RegionalListsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LL4/e;", "Le7/E;", "a", "(LL4/e;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5903h extends Lambda implements Function1<PopupPackager, Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ ImageView f21484i;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.adblocking.RegionalListsFragment$h$a */
        /* JADX INFO: compiled from: RegionalListsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LL4/c;", "Le7/E;", "a", "(LL4/c;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<PopupItem, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ RegionalListsFragment f21485e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ ImageView f21486i;

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.adblocking.RegionalListsFragment$h$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: RegionalListsFragment.kt */
            @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class C11389a extends Lambda implements InterfaceC10177a<Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ RegionalListsFragment f21487e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ ImageView f21488i;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C11389a(RegionalListsFragment regionalListsFragment, ImageView imageView) {
                    super(0);
                    this.f21487e = regionalListsFragment;
                    this.f21488i = imageView;
                }

                @Override // p488t7.InterfaceC10177a
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.f31232a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    this.f21487e.m21174T(this.f21488i);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(RegionalListsFragment regionalListsFragment, ImageView imageView) {
                super(1);
                this.f21485e = regionalListsFragment;
                this.f21486i = imageView;
            }

            /* JADX INFO: renamed from: a */
            public final void m21190a(PopupItem item) {
                Intrinsics3.m34267g(item, "$this$item");
                item.m7702f(new C11389a(this.f21485e, this.f21486i));
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(PopupItem popupItem) {
                m21190a(popupItem);
                return Unit.f31232a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5903h(ImageView imageView) {
            super(1);
            this.f21484i = imageView;
        }

        /* JADX INFO: renamed from: a */
        public final void m21189a(PopupPackager popup) {
            Intrinsics3.m34267g(popup, "$this$popup");
            popup.m7708c(C7990f.f27772T2, new a(RegionalListsFragment.this, this.f21484i));
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(PopupPackager popupPackager) {
            m21189a(popupPackager);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.adblocking.RegionalListsFragment$i */
    /* JADX INFO: compiled from: RegionalListsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LN4/J;", "Le7/E;", "a", "(LN4/J;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5904i extends Lambda implements Function1<LinearRecyclerPackager, Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ OptionalHolder<RegionalListsViewModel.Configuration> f21490i;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.adblocking.RegionalListsFragment$i$a */
        /* JADX INFO: compiled from: RegionalListsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LN4/U;", "Le7/E;", "a", "(LN4/U;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<SearchHandlers, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ RegionalListsFragment f21491e;

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.adblocking.RegionalListsFragment$i$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: RegionalListsFragment.kt */
            @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u0006\u0012\u0002\b\u00030\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"LN4/S;", "", "query", "", "a", "(LN4/S;Ljava/lang/String;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class C11390a extends Lambda implements Function2<AbstractC1350S<?>, String, Boolean> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ Function2<FilterGroupEntity, String, Boolean> f21492e;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                public C11390a(Function2<? super FilterGroupEntity, ? super String, Boolean> function2) {
                    super(2);
                    this.f21492e = function2;
                }

                @Override // p568kotlin.jvm.functions.Function2
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final Boolean mo40893invoke(AbstractC1350S<?> filterWithNormalizedQuery, String query) {
                    Intrinsics3.m34267g(filterWithNormalizedQuery, "$this$filterWithNormalizedQuery");
                    Intrinsics3.m34267g(query, "query");
                    return Boolean.valueOf(filterWithNormalizedQuery instanceof FilterGroupEntity ? this.f21492e.mo40893invoke(filterWithNormalizedQuery, query).booleanValue() : false);
                }
            }

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.adblocking.RegionalListsFragment$i$a$b */
            /* JADX INFO: compiled from: RegionalListsFragment.kt */
            @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LN4/L;", "Le7/E;", "a", "(LN4/L;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class b extends Lambda implements Function1<PlaceholderHandler, Unit> {

                /* JADX INFO: renamed from: e */
                public static final b f21493e = new b();

                public b() {
                    super(1);
                }

                /* JADX INFO: renamed from: a */
                public final void m21194a(PlaceholderHandler placeholder) {
                    Intrinsics3.m34267g(placeholder, "$this$placeholder");
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(PlaceholderHandler placeholderHandler) {
                    m21194a(placeholderHandler);
                    return Unit.f31232a;
                }
            }

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.adblocking.RegionalListsFragment$i$a$c */
            /* JADX INFO: compiled from: RegionalListsFragment.kt */
            @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/protection/adblocking/RegionalListsFragment$b;", "", "query", "", "a", "(Lcom/adguard/android/ui/fragment/protection/adblocking/RegionalListsFragment$b;Ljava/lang/String;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class c extends Lambda implements Function2<FilterGroupEntity, String, Boolean> {

                /* JADX INFO: renamed from: e */
                public static final c f21494e = new c();

                public c() {
                    super(2);
                }

                @Override // p568kotlin.jvm.functions.Function2
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final Boolean mo40893invoke(FilterGroupEntity filterGroupEntity, String query) {
                    Intrinsics3.m34267g(filterGroupEntity, "$this$null");
                    Intrinsics3.m34267g(query, "query");
                    return Boolean.valueOf(Strings2.m9014N(filterGroupEntity.getName(), query, true));
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(RegionalListsFragment regionalListsFragment) {
                super(1);
                this.f21491e = regionalListsFragment;
            }

            /* JADX INFO: renamed from: a */
            public final void m21192a(SearchHandlers search) {
                Intrinsics3.m34267g(search, "$this$search");
                SearchQueryNormalization.m37725a(search, new C11390a(c.f21494e));
                search.m8672h(this.f21491e.new C5898c(), b.f21493e);
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(SearchHandlers searchHandlers) {
                m21192a(searchHandlers);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.adblocking.RegionalListsFragment$i$b */
        /* JADX INFO: compiled from: RegionalListsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002*\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "LN4/S;", "Le7/E;", "invoke", "(Ljava/util/List;)V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<List<AbstractC1350S<?>>, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ OptionalHolder<RegionalListsViewModel.Configuration> f21495e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ RegionalListsFragment f21496i;

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.adblocking.RegionalListsFragment$i$b$a */
            /* JADX INFO: compiled from: RegionalListsFragment.kt */
            @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "enabled", "Le7/E;", "a", "(Z)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class a extends Lambda implements Function1<Boolean, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ RegionalListsFragment f21497e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ RegionalListsViewModel.LanguageSpecificGroupsToShow f21498i;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public a(RegionalListsFragment regionalListsFragment, RegionalListsViewModel.LanguageSpecificGroupsToShow languageSpecificGroupsToShow) {
                    super(1);
                    this.f21497e = regionalListsFragment;
                    this.f21498i = languageSpecificGroupsToShow;
                }

                /* JADX INFO: renamed from: a */
                public final void m21196a(boolean z9) {
                    this.f21497e.m21173O().m5336m(this.f21498i.m5342b(), z9);
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                    m21196a(bool.booleanValue());
                    return Unit.f31232a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(OptionalHolder<RegionalListsViewModel.Configuration> optionalHolder, RegionalListsFragment regionalListsFragment) {
                super(1);
                this.f21495e = optionalHolder;
                this.f21496i = regionalListsFragment;
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(List<AbstractC1350S<?>> list) {
                invoke2(list);
                return Unit.f31232a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(List<AbstractC1350S<?>> entities) {
                Intrinsics3.m34267g(entities, "$this$entities");
                RegionalListsViewModel.Configuration configurationM1363a = this.f21495e.m1363a();
                if (configurationM1363a == null) {
                    return;
                }
                TransitiveWarningHandler transitiveWarningHandler = this.f21496i.transitiveWarningHandler;
                if (transitiveWarningHandler != null) {
                    transitiveWarningHandler.m105c();
                }
                List<RegionalListsViewModel.LanguageSpecificGroupsToShow> listM5340d = configurationM1363a.m5340d();
                RegionalListsFragment regionalListsFragment = this.f21496i;
                ArrayList arrayList = new ArrayList(Iterables2.m28635x(listM5340d, 10));
                for (RegionalListsViewModel.LanguageSpecificGroupsToShow languageSpecificGroupsToShow : listM5340d) {
                    arrayList.add(new FilterGroupEntity(languageSpecificGroupsToShow.getTitle(), configurationM1363a.getColorStrategy(), languageSpecificGroupsToShow.m5342b(), languageSpecificGroupsToShow.m5341a(), new a(regionalListsFragment, languageSpecificGroupsToShow)));
                }
                entities.addAll(arrayList);
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.adblocking.RegionalListsFragment$i$c */
        /* JADX INFO: compiled from: RegionalListsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LN4/F;", "Le7/E;", "a", "(LN4/F;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class c extends Lambda implements Function1<CustomSettingsHandler, Unit> {

            /* JADX INFO: renamed from: e */
            public static final c f21499e = new c();

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.adblocking.RegionalListsFragment$i$c$a */
            /* JADX INFO: compiled from: RegionalListsFragment.kt */
            @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LN4/F$a;", "Le7/E;", "a", "(LN4/F$a;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class a extends Lambda implements Function1<CustomSettingsHandler.a, Unit> {

                /* JADX INFO: renamed from: e */
                public static final a f21500e = new a();

                public a() {
                    super(1);
                }

                /* JADX INFO: renamed from: a */
                public final void m21198a(CustomSettingsHandler.a search) {
                    Intrinsics3.m34267g(search, "$this$search");
                    search.m8572c(PrimaryTransformStrategy.GetPrimaryCached);
                    search.m8573d(true);
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(CustomSettingsHandler.a aVar) {
                    m21198a(aVar);
                    return Unit.f31232a;
                }
            }

            public c() {
                super(1);
            }

            /* JADX INFO: renamed from: a */
            public final void m21197a(CustomSettingsHandler customSettings) {
                Intrinsics3.m34267g(customSettings, "$this$customSettings");
                customSettings.m8568i(PrimaryTransformStrategy.GetPrimaryCached);
                customSettings.m8569j(true);
                customSettings.m8566g(a.f21500e);
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(CustomSettingsHandler customSettingsHandler) {
                m21197a(customSettingsHandler);
                return Unit.f31232a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5904i(OptionalHolder<RegionalListsViewModel.Configuration> optionalHolder) {
            super(1);
            this.f21490i = optionalHolder;
        }

        /* JADX INFO: renamed from: a */
        public final void m21191a(LinearRecyclerPackager linearRecycler) {
            Intrinsics3.m34267g(linearRecycler, "$this$linearRecycler");
            ConstructLEIT constructLEIT = RegionalListsFragment.this.searchView;
            if (constructLEIT != null) {
                linearRecycler.m8727z(constructLEIT, new a(RegionalListsFragment.this));
            }
            linearRecycler.m8719r(new b(this.f21490i, RegionalListsFragment.this));
            linearRecycler.m8717p(c.f21499e);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(LinearRecyclerPackager linearRecyclerPackager) {
            m21191a(linearRecyclerPackager);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.adblocking.RegionalListsFragment$j */
    /* JADX INFO: compiled from: RegionalListsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5905j extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ View f21502i;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.adblocking.RegionalListsFragment$j$a */
        /* JADX INFO: compiled from: RegionalListsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "", "filtersLocales", "a", "(Ljava/util/List;)Ljava/lang/String;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<List<? extends String>, String> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ RegionalListsFragment f21503e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ View f21504i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(RegionalListsFragment regionalListsFragment, View view) {
                super(1);
                this.f21503e = regionalListsFragment;
                this.f21504i = view;
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final String invoke(List<String> filtersLocales) {
                Intrinsics3.m34267g(filtersLocales, "filtersLocales");
                RegionalListsFragment regionalListsFragment = this.f21503e;
                Context context = this.f21504i.getContext();
                Intrinsics3.m34266f(context, "getContext(...)");
                return regionalListsFragment.m21172N(context, filtersLocales);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5905j(View view) {
            super(0);
            this.f21502i = view;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            RegionalListsFragment.this.m21173O().m5334k(new a(RegionalListsFragment.this, this.f21502i));
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.adblocking.RegionalListsFragment$k */
    /* JADX INFO: compiled from: RegionalListsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5906k extends Lambda implements InterfaceC10177a<Unit> {
        public C5906k() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            RegionalListsFragment.this.m14045o(C7990f.f27863b4, BundleExtensions.m39803i(new Bundle(), RegionalListsFragment.this.mo9433c()));
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.adblocking.RegionalListsFragment$l */
    /* JADX INFO: compiled from: RegionalListsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class C5907l extends Lambda implements InterfaceC10177a<Boolean> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ OptionalHolder<RegionalListsViewModel.Configuration> f21506e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5907l(OptionalHolder<RegionalListsViewModel.Configuration> optionalHolder) {
            super(0);
            this.f21506e = optionalHolder;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final Boolean invoke() {
            RegionalListsViewModel.Configuration configurationM1363a = this.f21506e.m1363a();
            boolean z9 = false;
            if (configurationM1363a != null && !configurationM1363a.getAdBlockingEnabled()) {
                z9 = true;
            }
            return Boolean.valueOf(z9);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.adblocking.RegionalListsFragment$m */
    /* JADX INFO: compiled from: RegionalListsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LC4/b;", "Le7/E;", "a", "(LC4/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5908m extends Lambda implements Function1<DefaultDialogPackager, Unit> {

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.adblocking.RegionalListsFragment$m$a */
        /* JADX INFO: compiled from: RegionalListsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LD4/g;", "Le7/E;", "a", "(LD4/g;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<Buttons3, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ RegionalListsFragment f21508e;

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.adblocking.RegionalListsFragment$m$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: RegionalListsFragment.kt */
            @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LD4/e;", "Le7/E;", "b", "(LD4/e;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class C11391a extends Lambda implements Function1<Buttons2, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ RegionalListsFragment f21509e;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C11391a(RegionalListsFragment regionalListsFragment) {
                    super(1);
                    this.f21509e = regionalListsFragment;
                }

                /* JADX INFO: renamed from: c */
                public static final void m21203c(RegionalListsFragment this$0, Dialog dialog, DialogProgressAnimation dialogProgressAnimation) {
                    Intrinsics3.m34267g(this$0, "this$0");
                    Intrinsics3.m34267g(dialog, "dialog");
                    Intrinsics3.m34267g(dialogProgressAnimation, "<anonymous parameter 1>");
                    this$0.m21173O().m5329f();
                    RecyclerAssistant recyclerAssistant = this$0.recyclerAssistant;
                    if (recyclerAssistant != null) {
                        recyclerAssistant.m8658a();
                    }
                    dialog.dismiss();
                }

                /* JADX INFO: renamed from: b */
                public final void m21204b(Buttons2 negative) {
                    Intrinsics3.m34267g(negative, "$this$negative");
                    negative.getText().m29804h(C7996l.f30106l0);
                    final RegionalListsFragment regionalListsFragment = this.f21509e;
                    negative.m1757e(new DialogInterface.b() { // from class: e2.p
                        @Override // p539y4.DialogInterface.b
                        /* JADX INFO: renamed from: a */
                        public final void mo699a(DialogInterface dialogInterface, DialogProgressAnimation dialogProgressAnimation) {
                            RegionalListsFragment.C5908m.a.C11391a.m21203c(regionalListsFragment, (Dialog) dialogInterface, dialogProgressAnimation);
                        }
                    });
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Buttons2 buttons2) {
                    m21204b(buttons2);
                    return Unit.f31232a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(RegionalListsFragment regionalListsFragment) {
                super(1);
                this.f21508e = regionalListsFragment;
            }

            /* JADX INFO: renamed from: a */
            public final void m21201a(Buttons3 buttons) {
                Intrinsics3.m34267g(buttons, "$this$buttons");
                buttons.m1774w(true);
                buttons.m1769m(new C11391a(this.f21508e));
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Buttons3 buttons3) {
                m21201a(buttons3);
                return Unit.f31232a;
            }
        }

        public C5908m() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m21200a(DefaultDialogPackager defaultDialog) {
            Intrinsics3.m34267g(defaultDialog, "$this$defaultDialog");
            defaultDialog.getTitle().m29804h(C7996l.f30192n0);
            defaultDialog.m1281o().m1315g(C7996l.f30149m0);
            defaultDialog.m1296A(new a(RegionalListsFragment.this));
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(DefaultDialogPackager defaultDialogPackager) {
            m21200a(defaultDialogPackager);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.adblocking.RegionalListsFragment$n */
    /* JADX INFO: compiled from: FragmentExtensions.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "T", "Landroidx/lifecycle/ViewModelProvider$Factory;", "invoke", "()Landroidx/lifecycle/ViewModelProvider$Factory;", "v3/r", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5909n extends Lambda implements InterfaceC10177a<ViewModelProvider.Factory> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f21510e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5909n(String str) {
            super(0);
            this.f21510e = str;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final ViewModelProvider.Factory invoke() {
            return new ViewModelFactory(this.f21510e, false);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.adblocking.RegionalListsFragment$o */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/fragment/app/Fragment;", "invoke", "()Landroidx/fragment/app/Fragment;", "v3/n", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5910o extends Lambda implements InterfaceC10177a<Fragment> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Fragment f21511e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5910o(Fragment fragment) {
            super(0);
            this.f21511e = fragment;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final Fragment invoke() {
            return this.f21511e;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.adblocking.RegionalListsFragment$p */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/ViewModelStoreOwner;", "invoke", "()Landroidx/lifecycle/ViewModelStoreOwner;", "v3/o", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5911p extends Lambda implements InterfaceC10177a<ViewModelStoreOwner> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC10177a f21512e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5911p(InterfaceC10177a interfaceC10177a) {
            super(0);
            this.f21512e = interfaceC10177a;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final ViewModelStoreOwner invoke() {
            return (ViewModelStoreOwner) this.f21512e.invoke();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.adblocking.RegionalListsFragment$q */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/ViewModelStore;", "invoke", "()Landroidx/lifecycle/ViewModelStore;", "v3/p", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5912q extends Lambda implements InterfaceC10177a<ViewModelStore> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Lazy5 f21513e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5912q(Lazy5 lazy5) {
            super(0);
            this.f21513e = lazy5;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final ViewModelStore invoke() {
            return FragmentViewModelLazy.m40906viewModels$lambda1(this.f21513e).getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.adblocking.RegionalListsFragment$r */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/viewmodel/CreationExtras;", "invoke", "()Landroidx/lifecycle/viewmodel/CreationExtras;", "v3/q", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5913r extends Lambda implements InterfaceC10177a<CreationExtras> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC10177a f21514e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Lazy5 f21515i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5913r(InterfaceC10177a interfaceC10177a, Lazy5 lazy5) {
            super(0);
            this.f21514e = interfaceC10177a;
            this.f21515i = lazy5;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final CreationExtras invoke() {
            CreationExtras creationExtras;
            InterfaceC10177a interfaceC10177a = this.f21514e;
            if (interfaceC10177a != null && (creationExtras = (CreationExtras) interfaceC10177a.invoke()) != null) {
                return creationExtras;
            }
            ViewModelStoreOwner viewModelStoreOwnerM40906viewModels$lambda1 = FragmentViewModelLazy.m40906viewModels$lambda1(this.f21515i);
            HasDefaultViewModelProviderFactory hasDefaultViewModelProviderFactory = viewModelStoreOwnerM40906viewModels$lambda1 instanceof HasDefaultViewModelProviderFactory ? (HasDefaultViewModelProviderFactory) viewModelStoreOwnerM40906viewModels$lambda1 : null;
            return hasDefaultViewModelProviderFactory != null ? hasDefaultViewModelProviderFactory.getDefaultViewModelCreationExtras() : CreationExtras.Empty.INSTANCE;
        }
    }

    public RegionalListsFragment() {
        C5909n c5909n = new C5909n(null);
        Lazy5 lazy5M27661a = LazyJVM.m27661a(Lazy7.NONE, new C5911p(new C5910o(this)));
        this.vm = FragmentViewModelLazy.createViewModelLazy(this, Reflection.m34216b(RegionalListsViewModel.class), new C5912q(lazy5M27661a), new C5913r(null, lazy5M27661a), c5909n);
        this.softInputModeAssistant = new SoftInputModeAssistant(this);
    }

    /* JADX INFO: renamed from: P */
    private final void m21167P(ImageView option) {
        final PopupInterface2 popupInterface2M7711a = PopupPackager2.m7711a(option, C7992h.f28493r, new C5903h(option));
        option.setOnClickListener(new View.OnClickListener() { // from class: e2.o
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                RegionalListsFragment.m21168Q(popupInterface2M7711a, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Q */
    public static final void m21168Q(PopupInterface2 popup, View view) {
        Intrinsics3.m34267g(popup, "$popup");
        popup.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: R */
    public final RecyclerAssistant m21169R(RecyclerView recyclerView, OptionalHolder<RegionalListsViewModel.Configuration> configurationHolder) {
        return LinearRecyclerPackager2.m8586d(recyclerView, null, new C5904i(configurationHolder), 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: S */
    public final void m21170S(View view, OptionalHolder<RegionalListsViewModel.Configuration> configuration) {
        if (this.transitiveWarningHandler != null) {
            return;
        }
        Context context = view.getContext();
        Intrinsics3.m34266f(context, "getContext(...)");
        int i10 = C7996l.f29892g0;
        this.transitiveWarningHandler = new TransitiveWarningHandler(view, CollectionsJVM.m28616e(new TransitiveWarningBundle((CharSequence) (i10 == 0 ? null : HtmlCompat.fromHtml(context.getString(i10, Arrays.copyOf(new Object[0], 0)), 63)), view.getContext().getText(C7996l.f29849f0), (InterfaceC10177a) new C5905j(view), (InterfaceC10177a) new C5906k(), (InterfaceC10177a) new C5907l(configuration), (InterfaceC10177a) null, (InterfaceC10177a) null, 0, true, 0, 736, (DefaultConstructorMarker) null)));
    }

    @Override // p152P1.BackButtonTelemetryTrackingFragment, com.adguard.mobile.multikit.common.telemetry.TelemetryTrackingAssistant
    /* JADX INFO: renamed from: M, reason: merged with bridge method [inline-methods] */
    public EventRefererPage mo9433c() {
        return EventRefererPage.LanguageSpecificAdBlockingScreen;
    }

    /* JADX INFO: renamed from: N */
    public final String m21172N(Context context, List<String> locales) {
        try {
            String strM28223u0 = _Collections.m28223u0(locales, FragmentExtensions.m23996e(this, C7996l.f29067Mf, new Object[0], null, 4, null), null, null, 0, null, new C5899d(context), 30, null);
            String strM23996e = FragmentExtensions.m23996e(this, C7996l.f30063k0, new Object[0], null, 4, null);
            return Strings2.m9018P(strM28223u0, strM23996e, false, 2, null) ? strM23996e : strM28223u0;
        } catch (Throwable unused) {
            return FragmentExtensions.m23996e(this, C7996l.f30063k0, new Object[0], null, 4, null);
        }
    }

    /* JADX INFO: renamed from: O */
    public final RegionalListsViewModel m21173O() {
        return (RegionalListsViewModel) this.vm.getValue();
    }

    /* JADX INFO: renamed from: T */
    public final void m21174T(View sourceView) {
        FragmentActivity activity = getActivity();
        if (activity == null) {
            return;
        }
        DefaultDialogPackager2.m1302b(activity, "RegionalLists Disable all dialog", null, sourceView, new C5908m(), 4, null);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics3.m34267g(inflater, "inflater");
        return inflater.inflate(C7991g.f28302b0, container, false);
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        this.recyclerAssistant = null;
        TransitiveWarningHandler transitiveWarningHandler = this.transitiveWarningHandler;
        if (transitiveWarningHandler != null) {
            transitiveWarningHandler.m104b();
        }
        this.transitiveWarningHandler = null;
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        Context context = getContext();
        if (context != null) {
            m21173O().m5332i(new C5900e(context));
        }
    }

    @Override // p152P1.BackButtonTelemetryTrackingFragment, com.adguard.android.p298ui.fragment.BackButtonFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics3.m34267g(view, "view");
        super.onViewCreated(view, savedInstanceState);
        SoftInputModeAssistant softInputModeAssistant = this.softInputModeAssistant;
        View viewFindViewById = view.findViewById(C7990f.f27788U7);
        Intrinsics3.m34266f(viewFindViewById, "findViewById(...)");
        softInputModeAssistant.m29073A((RecyclerView) viewFindViewById);
        AnimationView animationView = (AnimationView) view.findViewById(C7990f.f28076u7);
        RecyclerView recyclerView = (RecyclerView) view.findViewById(C7990f.f27788U7);
        ConstructLEIT constructLEIT = (ConstructLEIT) view.findViewById(C7990f.f27961k2);
        this.searchView = (ConstructLEIT) view.findViewById(C7990f.f28132z8);
        CollapsingView collapsingView = (CollapsingView) view.findViewById(C7990f.f27983m2);
        ImageView imageView = (ImageView) view.findViewById(C7990f.f27797V5);
        ConstructITS constructITS = (ConstructITS) view.findViewById(C7990f.f27567A6);
        constructITS.setSwitchTalkback(C7996l.f30536v0);
        RealTimeLiveData<OptionalHolder<RegionalListsViewModel.Configuration>> realTimeLiveDataM5330g = m21173O().m5330g();
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics3.m34266f(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        realTimeLiveDataM5330g.observe(viewLifecycleOwner, new C5902g(new C5901f(imageView, constructITS, this, view, recyclerView, animationView, collapsingView, constructLEIT)));
        ImageView imageView2 = (ImageView) view.findViewById(C7990f.f27944i7);
        if (imageView2 != null) {
            m21167P(imageView2);
        }
        TelemetryTrackingAssistant.DefaultImpls.m23792c(this, m21173O(), null, 1, null);
    }

    @Override // p255Z4.NavigationFragment
    /* JADX INFO: renamed from: v */
    public boolean mo14048v() {
        ConstructLEIT constructLEIT = this.searchView;
        if (constructLEIT == null || !Intrinsics3.m34262b(constructLEIT.m24362t(), Boolean.TRUE)) {
            return super.mo14048v();
        }
        return true;
    }
}
