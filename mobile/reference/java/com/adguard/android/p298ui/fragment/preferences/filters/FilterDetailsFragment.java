package com.adguard.android.p298ui.fragment.preferences.filters;

import android.content.Context;
import android.os.Bundle;
import android.text.Spanned;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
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
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.android.management.filtering.FilteringManager;
import com.adguard.android.model.filter.FilterGroup;
import com.adguard.android.p298ui.activity.PromoActivity;
import com.adguard.android.p298ui.fragment.preferences.filters.FilterDetailsFragment;
import com.adguard.mobile.multikit.common.p300ui.extension.FragmentExtensions;
import com.adguard.mobile.multikit.common.p300ui.view.AnimationView;
import com.adguard.mobile.multikit.common.p300ui.view.collapsing.CollapsingView;
import com.adguard.mobile.multikit.common.p300ui.view.construct.ConstructITI;
import com.adguard.mobile.multikit.common.p300ui.view.construct.ConstructITS;
import com.adguard.mobile.multikit.common.p300ui.view.construct.support.Ellipsize;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.AsyncLoggerDecorator;
import kotlin.LoggerFactory;
import p003A2.TransitiveWarningBundle;
import p003A2.TransitiveWarningHandler;
import p025C4.DefaultDialogPackager;
import p025C4.DefaultDialogPackager2;
import p026C5.C0280c;
import p026C5.OptionalHolder;
import p032D1.Links;
import p035D4.Buttons2;
import p035D4.Buttons3;
import p035D4.DialogProgressAnimation;
import p056F5.Localization;
import p115L4.PopupInterface2;
import p115L4.PopupItem;
import p115L4.PopupPackager;
import p115L4.PopupPackager2;
import p152P1.BackButtonTelemetryTrackingFragment;
import p225W4.VisibilityExtensions;
import p235X4.ColorStrategy;
import p235X4.ViewColorStrategyExtensions;
import p255Z4.NavigationFragment;
import p264a3.DateFormatter;
import p315e.C7986b;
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
import p343g5.Navigation2;
import p343g5.RealTimeLiveData;
import p354h5.Animation;
import p437p0.LocalizationManager;
import p438p1.FilterTag;
import p438p1.FilterWithMeta;
import p442p5.EndImage;
import p442p5.StartImage;
import p449q1.LocalizationInfo;
import p488t7.InterfaceC10177a;
import p488t7.InterfaceC10191o;
import p494u2.RelatedToAnnoyanceFiltersConsent;
import p494u2.RelatedToAnnoyanceFiltersConsentExtensions4;
import p506v3.DI;
import p506v3.ViewModelFactory;
import p528x3.MapExtensions;
import p528x3.StringExtensions3;
import p538y3.ColorExtensions;
import p539y4.Dialog;
import p539y4.DialogInterface;
import p554I2.FilterDetailsViewModel;
import p557N4.AbstractC1350S;
import p557N4.C1384v;
import p557N4.C1386x;
import p557N4.DividerHandlers;
import p557N4.LinearRecyclerPackager;
import p557N4.LinearRecyclerPackager2;
import p557N4.RecyclerAdapter;
import p557N4.RecyclerAssistant;
import p557N4.UniversalViewHolder;
import p568kotlin.Function;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.FunctionAdapter;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Ref;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: compiled from: FilterDetailsFragment.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\u0092\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\r\u0018\u0000 F2\u00020\u00012\u00020\u0002:\bGHIJKLMNB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J-\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\f\u0010\rJ!\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0012\u0010\u0004J-\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00152\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u0017H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ)\u0010\"\u001a\u00020\u000f2\u0006\u0010\u001e\u001a\u00020\u001d2\b\u0010 \u001a\u0004\u0018\u00010\u001f2\u0006\u0010!\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\"\u0010#J!\u0010$\u001a\u00020\u000f*\u00020\u00152\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u0017H\u0002¢\u0006\u0004\b$\u0010%R\u001b\u0010+\u001a\u00020&8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*R\u001b\u00100\u001a\u00020,8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b-\u0010(\u001a\u0004\b.\u0010/R\u001b\u00105\u001a\u0002018BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b2\u0010(\u001a\u0004\b3\u00104R\u001b\u0010 \u001a\u0002068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b7\u0010(\u001a\u0004\b8\u00109R\u0018\u0010<\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u0010;R\u0018\u0010@\u001a\u0004\u0018\u00010=8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b>\u0010?R\u001a\u0010E\u001a\u00020B*\u0004\u0018\u00010A8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bC\u0010D¨\u0006O"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/preferences/filters/FilterDetailsFragment;", "LP1/j;", "Lu2/f;", "<init>", "()V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "Le7/E;", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onDestroyView", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;", "collapsingView", "LC5/b;", "LI2/x$a;", "configurationHolder", "LN4/Q;", "Y", "(Landroidx/recyclerview/widget/RecyclerView;Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;LC5/b;)LN4/Q;", "Lp1/d;", "filterWithMeta", "Lq1/a;", "localization", "sourceView", "Z", "(Lp1/d;Lq1/a;Landroid/view/View;)V", "V", "(Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;LC5/b;)V", "LI2/x;", "m", "Le7/g;", "U", "()LI2/x;", "vm", "LD1/h;", "n", "Q", "()LD1/h;", "links", "Lp0/a;", "o", "S", "()Lp0/a;", "localizationManager", "LF5/f;", "p", "R", "()LF5/f;", "q", "LN4/Q;", "recyclerAssistant", "LA2/b;", "r", "LA2/b;", "transitiveWarningHandler", "Lcom/adguard/android/model/filter/FilterGroup;", "", "T", "(Lcom/adguard/android/model/filter/FilterGroup;)Z", "premium", "s", "a", "b", "c", DateTokenConverter.CONVERTER_KEY, "e", "f", "g", "h", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class FilterDetailsFragment extends BackButtonTelemetryTrackingFragment implements RelatedToAnnoyanceFiltersConsent {

    /* JADX INFO: renamed from: t */
    public static final AsyncLoggerDecorator f18996t = new AsyncLoggerDecorator(LoggerFactory.f756a.m1215b(Reflection.m34216b(FilterDetailsFragment.class)));

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public final Lazy5 vm;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public final Lazy5 links;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public final Lazy5 localizationManager;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    public final Lazy5 localization;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    public RecyclerAssistant recyclerAssistant;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    public TransitiveWarningHandler transitiveWarningHandler;

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment$b */
    /* JADX INFO: compiled from: FilterDetailsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\t¨\u0006\n"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/preferences/filters/FilterDetailsFragment$b;", "LN4/v;", "", "homepageUrl", "LX4/a;", "colorStrategy", "<init>", "(Ljava/lang/String;LX4/a;)V", "g", "LX4/a;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class C5413b extends C1384v<C5413b> {

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        public final ColorStrategy colorStrategy;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment$b$a */
        /* JADX INFO: compiled from: FilterDetailsFragment.kt */
        @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"LN4/e0$a;", "LN4/e0;", "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;", "view", "LN4/P$b;", "LN4/P;", "<anonymous parameter 1>", "Le7/E;", "b", "(LN4/e0$a;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;LN4/P$b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10191o<UniversalViewHolder.a, ConstructITI, RecyclerAdapter.b, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ String f19004e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ ColorStrategy f19005i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(String str, ColorStrategy colorStrategy) {
                super(3);
                this.f19004e = str;
                this.f19005i = colorStrategy;
            }

            /* JADX INFO: renamed from: c */
            public static final void m19604c(ConstructITI view, String homepageUrl, View view2) {
                Intrinsics3.m34267g(view, "$view");
                Intrinsics3.m34267g(homepageUrl, "$homepageUrl");
                Navigation2 navigation2 = Navigation2.f32346a;
                Context context = view.getContext();
                Intrinsics3.m34266f(context, "getContext(...)");
                Navigation2.m29027F(navigation2, context, homepageUrl, null, false, 12, null);
            }

            /* JADX INFO: renamed from: b */
            public final void m19605b(UniversalViewHolder.a aVar, final ConstructITI view, RecyclerAdapter.b bVar) {
                Intrinsics3.m34267g(aVar, "$this$null");
                Intrinsics3.m34267g(view, "view");
                Intrinsics3.m34267g(bVar, "<anonymous parameter 1>");
                view.setMiddleTitle(C7996l.f28927J6);
                view.setMiddleSummary(this.f19004e);
                EndImage.a.m37252a(view, C7989e.f27476j0, false, 2, null);
                view.setMiddleSummarySingleLine(false);
                view.setMiddleSummaryMaxLines(2);
                view.setMiddleSummaryEllipsize(Ellipsize.End);
                final String str = this.f19004e;
                view.setOnClickListener(new View.OnClickListener() { // from class: X1.d
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        FilterDetailsFragment.C5413b.a.m19604c(view, str, view2);
                    }
                });
                StartImage.a.m37260a(view, C7989e.f27469h3, false, 2, null);
                view.setStartIconTintByColorStrategy(this.f19005i);
            }

            @Override // p488t7.InterfaceC10191o
            public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, ConstructITI constructITI, RecyclerAdapter.b bVar) {
                m19605b(aVar, constructITI, bVar);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment$b$b */
        /* JADX INFO: compiled from: FilterDetailsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/preferences/filters/FilterDetailsFragment$b;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/preferences/filters/FilterDetailsFragment$b;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<C5413b, Boolean> {

            /* JADX INFO: renamed from: e */
            public static final b f19006e = new b();

            public b() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C5413b it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.TRUE;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment$b$c */
        /* JADX INFO: compiled from: FilterDetailsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/preferences/filters/FilterDetailsFragment$b;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/preferences/filters/FilterDetailsFragment$b;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class c extends Lambda implements Function1<C5413b, Boolean> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ ColorStrategy f19007e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(ColorStrategy colorStrategy) {
                super(1);
                this.f19007e = colorStrategy;
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C5413b it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.valueOf(this.f19007e == it.colorStrategy);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5413b(String homepageUrl, ColorStrategy colorStrategy) {
            super(new a(homepageUrl, colorStrategy), null, b.f19006e, new c(colorStrategy), false, 18, null);
            Intrinsics3.m34267g(homepageUrl, "homepageUrl");
            Intrinsics3.m34267g(colorStrategy, "colorStrategy");
            this.colorStrategy = colorStrategy;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment$c */
    /* JADX INFO: compiled from: FilterDetailsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000b¨\u0006\f"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/preferences/filters/FilterDetailsFragment$c;", "LN4/v;", "", "date", "LX4/a;", "colorStrategy", "<init>", "(Ljava/lang/String;LX4/a;)V", "g", "Ljava/lang/String;", "h", "LX4/a;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class C5414c extends C1384v<C5414c> {

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        public final String date;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata */
        public final ColorStrategy colorStrategy;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment$c$a */
        /* JADX INFO: compiled from: FilterDetailsFragment.kt */
        @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"LN4/e0$a;", "LN4/e0;", "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;", "view", "LN4/P$b;", "LN4/P;", "<anonymous parameter 1>", "Le7/E;", "a", "(LN4/e0$a;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;LN4/P$b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10191o<UniversalViewHolder.a, ConstructITI, RecyclerAdapter.b, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ String f19010e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ ColorStrategy f19011i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(String str, ColorStrategy colorStrategy) {
                super(3);
                this.f19010e = str;
                this.f19011i = colorStrategy;
            }

            /* JADX INFO: renamed from: a */
            public final void m19610a(UniversalViewHolder.a aVar, ConstructITI view, RecyclerAdapter.b bVar) {
                Intrinsics3.m34267g(aVar, "$this$null");
                Intrinsics3.m34267g(view, "view");
                Intrinsics3.m34267g(bVar, "<anonymous parameter 1>");
                view.setMiddleTitle(C7996l.f28969K6);
                view.setMiddleSummary(this.f19010e);
                StartImage.a.m37260a(view, C7989e.f27536v0, false, 2, null);
                view.setStartIconTintByColorStrategy(this.f19011i);
            }

            @Override // p488t7.InterfaceC10191o
            public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, ConstructITI constructITI, RecyclerAdapter.b bVar) {
                m19610a(aVar, constructITI, bVar);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment$c$b */
        /* JADX INFO: compiled from: FilterDetailsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/preferences/filters/FilterDetailsFragment$c;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/preferences/filters/FilterDetailsFragment$c;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<C5414c, Boolean> {

            /* JADX INFO: renamed from: e */
            public static final b f19012e = new b();

            public b() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C5414c it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.TRUE;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment$c$c */
        /* JADX INFO: compiled from: FilterDetailsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/preferences/filters/FilterDetailsFragment$c;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/preferences/filters/FilterDetailsFragment$c;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class c extends Lambda implements Function1<C5414c, Boolean> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ String f19013e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ ColorStrategy f19014i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(String str, ColorStrategy colorStrategy) {
                super(1);
                this.f19013e = str;
                this.f19014i = colorStrategy;
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C5414c it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.valueOf(Intrinsics3.m34262b(this.f19013e, it.date) && this.f19014i == it.colorStrategy);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5414c(String date, ColorStrategy colorStrategy) {
            super(new a(date, colorStrategy), null, b.f19012e, new c(date, colorStrategy), false, 18, null);
            Intrinsics3.m34267g(date, "date");
            Intrinsics3.m34267g(colorStrategy, "colorStrategy");
            this.date = date;
            this.colorStrategy = colorStrategy;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment$d */
    /* JADX INFO: compiled from: FilterDetailsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000b¨\u0006\f"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/preferences/filters/FilterDetailsFragment$d;", "LN4/v;", "", "rulesCount", "LX4/a;", "colorStrategy", "<init>", "(ILX4/a;)V", "g", "I", "h", "LX4/a;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class C5415d extends C1384v<C5415d> {

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        public final int rulesCount;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata */
        public final ColorStrategy colorStrategy;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment$d$a */
        /* JADX INFO: compiled from: FilterDetailsFragment.kt */
        @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"LN4/e0$a;", "LN4/e0;", "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;", "view", "LN4/P$b;", "LN4/P;", "<anonymous parameter 1>", "Le7/E;", "a", "(LN4/e0$a;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;LN4/P$b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10191o<UniversalViewHolder.a, ConstructITI, RecyclerAdapter.b, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ int f19017e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ ColorStrategy f19018i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(int i10, ColorStrategy colorStrategy) {
                super(3);
                this.f19017e = i10;
                this.f19018i = colorStrategy;
            }

            /* JADX INFO: renamed from: a */
            public final void m19615a(UniversalViewHolder.a aVar, ConstructITI view, RecyclerAdapter.b bVar) {
                Intrinsics3.m34267g(aVar, "$this$null");
                Intrinsics3.m34267g(view, "view");
                Intrinsics3.m34267g(bVar, "<anonymous parameter 1>");
                view.setMiddleTitle(C7996l.f29137O6);
                view.setMiddleSummary(String.valueOf(this.f19017e));
                StartImage.a.m37260a(view, C7989e.f27324C1, false, 2, null);
                view.setStartIconTintByColorStrategy(this.f19018i);
            }

            @Override // p488t7.InterfaceC10191o
            public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, ConstructITI constructITI, RecyclerAdapter.b bVar) {
                m19615a(aVar, constructITI, bVar);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment$d$b */
        /* JADX INFO: compiled from: FilterDetailsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/preferences/filters/FilterDetailsFragment$d;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/preferences/filters/FilterDetailsFragment$d;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<C5415d, Boolean> {

            /* JADX INFO: renamed from: e */
            public static final b f19019e = new b();

            public b() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C5415d it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.TRUE;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment$d$c */
        /* JADX INFO: compiled from: FilterDetailsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/preferences/filters/FilterDetailsFragment$d;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/preferences/filters/FilterDetailsFragment$d;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class c extends Lambda implements Function1<C5415d, Boolean> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ int f19020e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ ColorStrategy f19021i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(int i10, ColorStrategy colorStrategy) {
                super(1);
                this.f19020e = i10;
                this.f19021i = colorStrategy;
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C5415d it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.valueOf(this.f19020e == it.rulesCount && this.f19021i == it.colorStrategy);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5415d(int i10, ColorStrategy colorStrategy) {
            super(new a(i10, colorStrategy), null, b.f19019e, new c(i10, colorStrategy), false, 18, null);
            Intrinsics3.m34267g(colorStrategy, "colorStrategy");
            this.rulesCount = i10;
            this.colorStrategy = colorStrategy;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment$e */
    /* JADX INFO: compiled from: FilterDetailsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\t¨\u0006\n"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/preferences/filters/FilterDetailsFragment$e;", "LN4/v;", "", "sourceUrl", "LX4/a;", "colorStrategy", "<init>", "(Ljava/lang/String;LX4/a;)V", "g", "LX4/a;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class C5416e extends C1384v<C5416e> {

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        public final ColorStrategy colorStrategy;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment$e$a */
        /* JADX INFO: compiled from: FilterDetailsFragment.kt */
        @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"LN4/e0$a;", "LN4/e0;", "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;", "view", "LN4/P$b;", "LN4/P;", "<anonymous parameter 1>", "Le7/E;", "b", "(LN4/e0$a;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;LN4/P$b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10191o<UniversalViewHolder.a, ConstructITI, RecyclerAdapter.b, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ String f19023e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ ColorStrategy f19024i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(String str, ColorStrategy colorStrategy) {
                super(3);
                this.f19023e = str;
                this.f19024i = colorStrategy;
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* JADX INFO: renamed from: c */
            public static final void m19620c(ConstructITI view, String sourceUrl, View view2) {
                Intrinsics3.m34267g(view, "$view");
                Intrinsics3.m34267g(sourceUrl, "$sourceUrl");
                Navigation2 navigation2 = Navigation2.f32346a;
                Context context = view.getContext();
                Intrinsics3.m34266f(context, "getContext(...)");
                Navigation2.m29027F(navigation2, context, sourceUrl, null, false, 12, null);
            }

            /* JADX INFO: renamed from: b */
            public final void m19621b(UniversalViewHolder.a aVar, final ConstructITI view, RecyclerAdapter.b bVar) {
                Intrinsics3.m34267g(aVar, "$this$null");
                Intrinsics3.m34267g(view, "view");
                Intrinsics3.m34267g(bVar, "<anonymous parameter 1>");
                view.setMiddleTitle(C7996l.f29557Y6);
                view.setMiddleSummary(this.f19023e);
                EndImage.a.m37252a(view, C7989e.f27476j0, false, 2, null);
                view.setMiddleSummarySingleLine(false);
                view.setMiddleSummaryMaxLines(2);
                view.setMiddleSummaryEllipsize(Ellipsize.End);
                final String str = this.f19023e;
                view.setOnClickListener(new View.OnClickListener() { // from class: X1.e
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        FilterDetailsFragment.C5416e.a.m19620c(view, str, view2);
                    }
                });
                StartImage.a.m37260a(view, C7989e.f27334E1, false, 2, null);
                view.setStartIconTintByColorStrategy(this.f19024i);
            }

            @Override // p488t7.InterfaceC10191o
            public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, ConstructITI constructITI, RecyclerAdapter.b bVar) {
                m19621b(aVar, constructITI, bVar);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment$e$b */
        /* JADX INFO: compiled from: FilterDetailsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/preferences/filters/FilterDetailsFragment$e;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/preferences/filters/FilterDetailsFragment$e;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<C5416e, Boolean> {

            /* JADX INFO: renamed from: e */
            public static final b f19025e = new b();

            public b() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C5416e it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.TRUE;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment$e$c */
        /* JADX INFO: compiled from: FilterDetailsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/preferences/filters/FilterDetailsFragment$e;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/preferences/filters/FilterDetailsFragment$e;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class c extends Lambda implements Function1<C5416e, Boolean> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ ColorStrategy f19026e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(ColorStrategy colorStrategy) {
                super(1);
                this.f19026e = colorStrategy;
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C5416e it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.valueOf(this.f19026e == it.colorStrategy);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5416e(String sourceUrl, ColorStrategy colorStrategy) {
            super(new a(sourceUrl, colorStrategy), null, b.f19025e, new c(colorStrategy), false, 18, null);
            Intrinsics3.m34267g(sourceUrl, "sourceUrl");
            Intrinsics3.m34267g(colorStrategy, "colorStrategy");
            this.colorStrategy = colorStrategy;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment$f */
    /* JADX INFO: compiled from: FilterDetailsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/preferences/filters/FilterDetailsFragment$f;", "LN4/S;", "<init>", "()V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class C5417f extends AbstractC1350S<C5417f> {

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment$f$a */
        /* JADX INFO: compiled from: FilterDetailsFragment.kt */
        @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"LN4/e0$a;", "LN4/e0;", "Landroid/view/View;", "<anonymous parameter 0>", "LN4/P$b;", "LN4/P;", "<anonymous parameter 1>", "Le7/E;", "a", "(LN4/e0$a;Landroid/view/View;LN4/P$b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10191o<UniversalViewHolder.a, View, RecyclerAdapter.b, Unit> {

            /* JADX INFO: renamed from: e */
            public static final a f19027e = new a();

            public a() {
                super(3);
            }

            /* JADX INFO: renamed from: a */
            public final void m19624a(UniversalViewHolder.a aVar, View view, RecyclerAdapter.b bVar) {
                Intrinsics3.m34267g(aVar, "$this$null");
                Intrinsics3.m34267g(view, "<anonymous parameter 0>");
                Intrinsics3.m34267g(bVar, "<anonymous parameter 1>");
            }

            @Override // p488t7.InterfaceC10191o
            public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, View view, RecyclerAdapter.b bVar) {
                m19624a(aVar, view, bVar);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment$f$b */
        /* JADX INFO: compiled from: FilterDetailsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/preferences/filters/FilterDetailsFragment$f;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/preferences/filters/FilterDetailsFragment$f;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<C5417f, Boolean> {

            /* JADX INFO: renamed from: e */
            public static final b f19028e = new b();

            public b() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C5417f it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.TRUE;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment$f$c */
        /* JADX INFO: compiled from: FilterDetailsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/preferences/filters/FilterDetailsFragment$f;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/preferences/filters/FilterDetailsFragment$f;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class c extends Lambda implements Function1<C5417f, Boolean> {

            /* JADX INFO: renamed from: e */
            public static final c f19029e = new c();

            public c() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C5417f it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.TRUE;
            }
        }

        public C5417f() {
            super(C7991g.f28424s3, a.f19027e, null, b.f19028e, c.f19029e, false, 36, null);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment$g */
    /* JADX INFO: compiled from: FilterDetailsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/preferences/filters/FilterDetailsFragment$g;", "LN4/v;", "Lp1/c;", "tag", "Lq1/a;", "localization", "LX4/a;", "colorStrategy", "<init>", "(Lp1/c;Lq1/a;LX4/a;)V", "g", "Lp1/c;", "h", "Lq1/a;", IntegerTokenConverter.CONVERTER_KEY, "LX4/a;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class C5418g extends C1384v<C5418g> {

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        public final FilterTag tag;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata */
        public final LocalizationInfo localization;

        /* JADX INFO: renamed from: i, reason: from kotlin metadata */
        public final ColorStrategy colorStrategy;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment$g$a */
        /* JADX INFO: compiled from: FilterDetailsFragment.kt */
        @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"LN4/e0$a;", "LN4/e0;", "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;", "view", "LN4/P$b;", "LN4/P;", "<anonymous parameter 1>", "Le7/E;", "a", "(LN4/e0$a;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;LN4/P$b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10191o<UniversalViewHolder.a, ConstructITI, RecyclerAdapter.b, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ LocalizationInfo f19033e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ FilterTag f19034i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ ColorStrategy f19035j;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(LocalizationInfo localizationInfo, FilterTag filterTag, ColorStrategy colorStrategy) {
                super(3);
                this.f19033e = localizationInfo;
                this.f19034i = filterTag;
                this.f19035j = colorStrategy;
            }

            /* JADX INFO: renamed from: a */
            public final void m19630a(UniversalViewHolder.a aVar, ConstructITI view, RecyclerAdapter.b bVar) {
                Intrinsics3.m34267g(aVar, "$this$null");
                Intrinsics3.m34267g(view, "view");
                Intrinsics3.m34267g(bVar, "<anonymous parameter 1>");
                view.setClickable(false);
                view.m24298s(this.f19033e.getName(), this.f19033e.getDescription());
                StartImage.a.m37260a(view, this.f19034i.m37222e() ? C7989e.f27454e3 : C7989e.f27363K0, false, 2, null);
                view.setStartIconTintByColorStrategy(this.f19035j);
            }

            @Override // p488t7.InterfaceC10191o
            public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, ConstructITI constructITI, RecyclerAdapter.b bVar) {
                m19630a(aVar, constructITI, bVar);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment$g$b */
        /* JADX INFO: compiled from: FilterDetailsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/preferences/filters/FilterDetailsFragment$g;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/preferences/filters/FilterDetailsFragment$g;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<C5418g, Boolean> {

            /* JADX INFO: renamed from: e */
            public static final b f19036e = new b();

            public b() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C5418g it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.TRUE;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment$g$c */
        /* JADX INFO: compiled from: FilterDetailsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/preferences/filters/FilterDetailsFragment$g;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/preferences/filters/FilterDetailsFragment$g;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class c extends Lambda implements Function1<C5418g, Boolean> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ FilterTag f19037e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ LocalizationInfo f19038i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ ColorStrategy f19039j;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(FilterTag filterTag, LocalizationInfo localizationInfo, ColorStrategy colorStrategy) {
                super(1);
                this.f19037e = filterTag;
                this.f19038i = localizationInfo;
                this.f19039j = colorStrategy;
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C5418g it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.valueOf(Intrinsics3.m34262b(this.f19037e, it.tag) && Intrinsics3.m34262b(this.f19038i, it.localization) && this.f19039j == it.colorStrategy);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5418g(FilterTag tag, LocalizationInfo localization, ColorStrategy colorStrategy) {
            super(new a(localization, tag, colorStrategy), null, b.f19036e, new c(tag, localization, colorStrategy), false, 18, null);
            Intrinsics3.m34267g(tag, "tag");
            Intrinsics3.m34267g(localization, "localization");
            Intrinsics3.m34267g(colorStrategy, "colorStrategy");
            this.tag = tag;
            this.localization = localization;
            this.colorStrategy = colorStrategy;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment$h */
    /* JADX INFO: compiled from: FilterDetailsFragment.kt */
    @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\b\u0082\u0004\u0018\u00002\f\u0012\b\u0012\u00060\u0000R\u00020\u00020\u0001B\u001f\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/preferences/filters/FilterDetailsFragment$h;", "LN4/x;", "Lcom/adguard/android/ui/fragment/preferences/filters/FilterDetailsFragment;", "", "filterId", "", "enabled", "LX4/a;", "colorStrategy", "<init>", "(Lcom/adguard/android/ui/fragment/preferences/filters/FilterDetailsFragment;IZLX4/a;)V", "g", "Z", "j", "()Z", "h", "LX4/a;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public final class C5419h extends C1386x<C5419h> {

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        public final boolean enabled;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata */
        public final ColorStrategy colorStrategy;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ FilterDetailsFragment f19042i;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment$h$a */
        /* JADX INFO: compiled from: FilterDetailsFragment.kt */
        @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"LN4/e0$a;", "LN4/e0;", "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS;", "view", "LN4/P$b;", "LN4/P;", "<anonymous parameter 1>", "Le7/E;", "a", "(LN4/e0$a;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS;LN4/P$b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10191o<UniversalViewHolder.a, ConstructITS, RecyclerAdapter.b, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ ColorStrategy f19043e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ boolean f19044i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ FilterDetailsFragment f19045j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ int f19046k;

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment$h$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: FilterDetailsFragment.kt */
            @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "it", "Le7/E;", "a", "(Z)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class C11241a extends Lambda implements Function1<Boolean, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ FilterDetailsFragment f19047e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ int f19048i;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C11241a(FilterDetailsFragment filterDetailsFragment, int i10) {
                    super(1);
                    this.f19047e = filterDetailsFragment;
                    this.f19048i = i10;
                }

                /* JADX INFO: renamed from: a */
                public final void m19636a(boolean z9) {
                    this.f19047e.m19598U().m6208o(this.f19048i, z9);
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                    m19636a(bool.booleanValue());
                    return Unit.f31232a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(ColorStrategy colorStrategy, boolean z9, FilterDetailsFragment filterDetailsFragment, int i10) {
                super(3);
                this.f19043e = colorStrategy;
                this.f19044i = z9;
                this.f19045j = filterDetailsFragment;
                this.f19046k = i10;
            }

            /* JADX INFO: renamed from: a */
            public final void m19635a(UniversalViewHolder.a aVar, ConstructITS view, RecyclerAdapter.b bVar) {
                Intrinsics3.m34267g(aVar, "$this$null");
                Intrinsics3.m34267g(view, "view");
                Intrinsics3.m34267g(bVar, "<anonymous parameter 1>");
                StartImage.a.m37260a(view, C7989e.f27513q2, false, 2, null);
                view.setStartIconTintByColorStrategy(this.f19043e);
                view.m24349v(C7996l.f29515X6, C7996l.f29473W6);
                view.m24350w(this.f19044i, new C11241a(this.f19045j, this.f19046k));
                ViewColorStrategyExtensions.m13527h(view, this.f19043e);
                view.setSwitchTalkback(C7996l.f29515X6);
            }

            @Override // p488t7.InterfaceC10191o
            public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, ConstructITS constructITS, RecyclerAdapter.b bVar) {
                m19635a(aVar, constructITS, bVar);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment$h$b */
        /* JADX INFO: compiled from: FilterDetailsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/preferences/filters/FilterDetailsFragment$h;", "Lcom/adguard/android/ui/fragment/preferences/filters/FilterDetailsFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/preferences/filters/FilterDetailsFragment$h;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<C5419h, Boolean> {

            /* JADX INFO: renamed from: e */
            public static final b f19049e = new b();

            public b() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C5419h it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.TRUE;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment$h$c */
        /* JADX INFO: compiled from: FilterDetailsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/preferences/filters/FilterDetailsFragment$h;", "Lcom/adguard/android/ui/fragment/preferences/filters/FilterDetailsFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/preferences/filters/FilterDetailsFragment$h;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class c extends Lambda implements Function1<C5419h, Boolean> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ boolean f19050e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ ColorStrategy f19051i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(boolean z9, ColorStrategy colorStrategy) {
                super(1);
                this.f19050e = z9;
                this.f19051i = colorStrategy;
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C5419h it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.valueOf(this.f19050e == it.getEnabled() && this.f19051i == it.colorStrategy);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5419h(FilterDetailsFragment filterDetailsFragment, int i10, boolean z9, ColorStrategy colorStrategy) {
            super(new a(colorStrategy, z9, filterDetailsFragment, i10), null, b.f19049e, new c(z9, colorStrategy), false, 18, null);
            Intrinsics3.m34267g(colorStrategy, "colorStrategy");
            this.f19042i = filterDetailsFragment;
            this.enabled = z9;
            this.colorStrategy = colorStrategy;
        }

        /* JADX INFO: renamed from: j, reason: from getter */
        public final boolean getEnabled() {
            return this.enabled;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment$i */
    /* JADX INFO: compiled from: FilterDetailsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"LI2/x$b;", "kotlin.jvm.PlatformType", "it", "Le7/E;", "a", "(LI2/x$b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5420i extends Lambda implements Function1<FilterDetailsViewModel.b, Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ RecyclerView f19053i;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment$i$a */
        /* JADX INFO: compiled from: FilterDetailsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10177a<Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ FilterDetailsFragment f19054e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ FilterDetailsViewModel.b f19055i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(FilterDetailsFragment filterDetailsFragment, FilterDetailsViewModel.b bVar) {
                super(0);
                this.f19054e = filterDetailsFragment;
                this.f19055i = bVar;
            }

            @Override // p488t7.InterfaceC10177a
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f31232a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                FilterDetailsViewModel filterDetailsViewModelM19598U = this.f19054e.m19598U();
                List<FilterWithMeta> listM6219a = this.f19055i.m6219a();
                ArrayList arrayList = new ArrayList(Iterables2.m28635x(listM6219a, 10));
                Iterator<T> it = listM6219a.iterator();
                while (it.hasNext()) {
                    arrayList.add(Integer.valueOf(((FilterWithMeta) it.next()).m37226b()));
                }
                filterDetailsViewModelM19598U.m6204k(arrayList);
                FilterDetailsViewModel.b bVar = this.f19055i;
                if (bVar instanceof FilterDetailsViewModel.b.a) {
                    this.f19054e.m19598U().m6203j(this.f19055i.getCurrentFilter());
                } else if (bVar instanceof FilterDetailsViewModel.b.C10927b) {
                    this.f19054e.m19598U().m6205l(this.f19055i.getCurrentFilter(), true);
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5420i(RecyclerView recyclerView) {
            super(1);
            this.f19053i = recyclerView;
        }

        /* JADX INFO: renamed from: a */
        public final void m19639a(FilterDetailsViewModel.b bVar) {
            FilterDetailsFragment filterDetailsFragment = FilterDetailsFragment.this;
            C0280c c0280c = new C0280c(filterDetailsFragment.getActivity());
            List<FilterWithMeta> listM6219a = bVar.m6219a();
            String strMo1652i = FilterDetailsFragment.this.m19592Q().mo1652i();
            LocalizationManager localizationManagerM19594S = FilterDetailsFragment.this.m19594S();
            RecyclerView recycler = this.f19053i;
            Intrinsics3.m34266f(recycler, "$recycler");
            RelatedToAnnoyanceFiltersConsentExtensions4.m38293e(filterDetailsFragment, c0280c, listM6219a, strMo1652i, localizationManagerM19594S, recycler, (64 & 32) != 0 ? RelatedToAnnoyanceFiltersConsentExtensions4.a.f40148e : null, (64 & 64) != 0 ? RelatedToAnnoyanceFiltersConsentExtensions4.b.f40149e : null, new a(FilterDetailsFragment.this, bVar));
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(FilterDetailsViewModel.b bVar) {
            m19639a(bVar);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment$j */
    /* JADX INFO: compiled from: FilterDetailsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"LC5/b;", "LI2/x$a;", "it", "Le7/E;", "a", "(LC5/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5421j extends Lambda implements Function1<OptionalHolder<FilterDetailsViewModel.Configuration>, Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ View f19057i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ RecyclerView f19058j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ CollapsingView f19059k;

        /* JADX INFO: renamed from: l */
        public final /* synthetic */ AnimationView f19060l;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment$j$a */
        /* JADX INFO: compiled from: FilterDetailsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10177a<Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ AnimationView f19061e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(AnimationView animationView) {
                super(0);
                this.f19061e = animationView;
            }

            @Override // p488t7.InterfaceC10177a
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f31232a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                this.f19061e.m24171e();
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment$j$b */
        /* JADX INFO: compiled from: FilterDetailsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
        public static final class b extends Lambda implements InterfaceC10177a<Boolean> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ FilterDetailsFragment f19062e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ FilterGroup f19063i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ OptionalHolder<FilterDetailsViewModel.Configuration> f19064j;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(FilterDetailsFragment filterDetailsFragment, FilterGroup filterGroup, OptionalHolder<FilterDetailsViewModel.Configuration> optionalHolder) {
                super(0);
                this.f19062e = filterDetailsFragment;
                this.f19063i = filterGroup;
                this.f19064j = optionalHolder;
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // p488t7.InterfaceC10177a
            public final Boolean invoke() {
                FilterDetailsViewModel.Configuration configurationM1363a;
                return Boolean.valueOf((!this.f19062e.m19597T(this.f19063i) || (configurationM1363a = this.f19064j.m1363a()) == null || configurationM1363a.getFullFunctionalityAvailable()) ? false : true);
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment$j$c */
        /* JADX INFO: compiled from: FilterDetailsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class c extends Lambda implements InterfaceC10177a<Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ FilterDetailsFragment f19065e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ FilterWithMeta f19066i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(FilterDetailsFragment filterDetailsFragment, FilterWithMeta filterWithMeta) {
                super(0);
                this.f19065e = filterDetailsFragment;
                this.f19066i = filterWithMeta;
            }

            @Override // p488t7.InterfaceC10177a
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f31232a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                this.f19065e.m19598U().m6207n(this.f19066i.m37226b());
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment$j$d */
        /* JADX INFO: compiled from: FilterDetailsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class d extends Lambda implements InterfaceC10177a<Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ FilterDetailsFragment f19067e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public d(FilterDetailsFragment filterDetailsFragment) {
                super(0);
                this.f19067e = filterDetailsFragment;
            }

            @Override // p488t7.InterfaceC10177a
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f31232a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                NavigationFragment.m14042t(this.f19067e, new int[]{C7990f.f27964k5}, C7990f.f28107x5, null, 4, null);
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment$j$e */
        /* JADX INFO: compiled from: FilterDetailsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
        public static final class e extends Lambda implements InterfaceC10177a<Boolean> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ InterfaceC10177a<Boolean> f19068e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ OptionalHolder<FilterDetailsViewModel.Configuration> f19069i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ FilterGroup f19070j;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public e(InterfaceC10177a<Boolean> interfaceC10177a, OptionalHolder<FilterDetailsViewModel.Configuration> optionalHolder, FilterGroup filterGroup) {
                super(0);
                this.f19068e = interfaceC10177a;
                this.f19069i = optionalHolder;
                this.f19070j = filterGroup;
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // p488t7.InterfaceC10177a
            public final Boolean invoke() {
                FilterDetailsViewModel.Configuration configurationM1363a;
                return Boolean.valueOf((this.f19068e.invoke().booleanValue() || (configurationM1363a = this.f19069i.m1363a()) == null || configurationM1363a.getTrackingProtectionEnabled() || !FilteringManager.INSTANCE.m16600g().contains(this.f19070j)) ? false : true);
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment$j$f */
        /* JADX INFO: compiled from: FilterDetailsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class f extends Lambda implements InterfaceC10177a<Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ FilterDetailsFragment f19071e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public f(FilterDetailsFragment filterDetailsFragment) {
                super(0);
                this.f19071e = filterDetailsFragment;
            }

            @Override // p488t7.InterfaceC10177a
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f31232a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                Navigation2.m29032x(Navigation2.f32346a, this.f19071e.getContext(), PromoActivity.class, null, null, null, 0, 60, null);
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment$j$g */
        /* JADX INFO: compiled from: FilterDetailsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class g extends Lambda implements InterfaceC10177a<Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ FilterDetailsFragment f19072e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public g(FilterDetailsFragment filterDetailsFragment) {
                super(0);
                this.f19072e = filterDetailsFragment;
            }

            @Override // p488t7.InterfaceC10177a
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f31232a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                Navigation2.m29032x(Navigation2.f32346a, this.f19072e.getContext(), PromoActivity.class, null, null, null, 0, 60, null);
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment$j$h */
        /* JADX INFO: compiled from: FilterDetailsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
        public static final class h extends Lambda implements InterfaceC10177a<Boolean> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ InterfaceC10177a<Boolean> f19073e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ FilterGroup f19074i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public h(InterfaceC10177a<Boolean> interfaceC10177a, FilterGroup filterGroup) {
                super(0);
                this.f19073e = interfaceC10177a;
                this.f19074i = filterGroup;
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // p488t7.InterfaceC10177a
            public final Boolean invoke() {
                return Boolean.valueOf(this.f19073e.invoke().booleanValue() && FilteringManager.INSTANCE.m16599f().contains(this.f19074i));
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment$j$i */
        /* JADX INFO: compiled from: FilterDetailsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class i extends Lambda implements InterfaceC10177a<Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ FilterDetailsFragment f19075e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ FilterWithMeta f19076i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public i(FilterDetailsFragment filterDetailsFragment, FilterWithMeta filterWithMeta) {
                super(0);
                this.f19075e = filterDetailsFragment;
                this.f19076i = filterWithMeta;
            }

            @Override // p488t7.InterfaceC10177a
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f31232a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                this.f19075e.m19598U().m6206m(this.f19076i.m37226b());
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment$j$j */
        /* JADX INFO: compiled from: FilterDetailsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class j extends Lambda implements InterfaceC10177a<Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ FilterDetailsFragment f19077e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public j(FilterDetailsFragment filterDetailsFragment) {
                super(0);
                this.f19077e = filterDetailsFragment;
            }

            @Override // p488t7.InterfaceC10177a
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f31232a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                NavigationFragment.m14042t(this.f19077e, new int[]{C7990f.f27964k5, C7990f.f27863b4}, C7990f.f27997n5, null, 4, null);
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment$j$k */
        /* JADX INFO: compiled from: FilterDetailsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
        public static final class k extends Lambda implements InterfaceC10177a<Boolean> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ InterfaceC10177a<Boolean> f19078e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ OptionalHolder<FilterDetailsViewModel.Configuration> f19079i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ FilterGroup f19080j;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public k(InterfaceC10177a<Boolean> interfaceC10177a, OptionalHolder<FilterDetailsViewModel.Configuration> optionalHolder, FilterGroup filterGroup) {
                super(0);
                this.f19078e = interfaceC10177a;
                this.f19079i = optionalHolder;
                this.f19080j = filterGroup;
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // p488t7.InterfaceC10177a
            public final Boolean invoke() {
                FilterDetailsViewModel.Configuration configurationM1363a;
                return Boolean.valueOf((this.f19078e.invoke().booleanValue() || (configurationM1363a = this.f19079i.m1363a()) == null || configurationM1363a.getLanguageSpecificAdBlockingEnabled() || this.f19080j != FilterGroup.Language) ? false : true);
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment$j$l */
        /* JADX INFO: compiled from: FilterDetailsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class l extends Lambda implements InterfaceC10177a<Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ FilterDetailsFragment f19081e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ FilterWithMeta f19082i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public l(FilterDetailsFragment filterDetailsFragment, FilterWithMeta filterWithMeta) {
                super(0);
                this.f19081e = filterDetailsFragment;
                this.f19082i = filterWithMeta;
            }

            @Override // p488t7.InterfaceC10177a
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f31232a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                this.f19081e.m19598U().m6202i(this.f19082i.m37226b());
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment$j$m */
        /* JADX INFO: compiled from: FilterDetailsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class m extends Lambda implements InterfaceC10177a<Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ FilterDetailsFragment f19083e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public m(FilterDetailsFragment filterDetailsFragment) {
                super(0);
                this.f19083e = filterDetailsFragment;
            }

            @Override // p488t7.InterfaceC10177a
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f31232a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                NavigationFragment.m14042t(this.f19083e, new int[]{C7990f.f27964k5}, C7990f.f27863b4, null, 4, null);
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment$j$n */
        /* JADX INFO: compiled from: FilterDetailsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
        public static final class n extends Lambda implements InterfaceC10177a<Boolean> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ InterfaceC10177a<Boolean> f19084e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ OptionalHolder<FilterDetailsViewModel.Configuration> f19085i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ FilterGroup f19086j;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public n(InterfaceC10177a<Boolean> interfaceC10177a, OptionalHolder<FilterDetailsViewModel.Configuration> optionalHolder, FilterGroup filterGroup) {
                super(0);
                this.f19084e = interfaceC10177a;
                this.f19085i = optionalHolder;
                this.f19086j = filterGroup;
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // p488t7.InterfaceC10177a
            public final Boolean invoke() {
                FilterDetailsViewModel.Configuration configurationM1363a;
                return Boolean.valueOf((this.f19084e.invoke().booleanValue() || (configurationM1363a = this.f19085i.m1363a()) == null || configurationM1363a.getAdBlockingEnabled() || !FilteringManager.INSTANCE.m16594a().contains(this.f19086j)) ? false : true);
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment$j$o */
        /* JADX INFO: compiled from: FilterDetailsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class o extends Lambda implements InterfaceC10177a<Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ FilterDetailsFragment f19087e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ FilterWithMeta f19088i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public o(FilterDetailsFragment filterDetailsFragment, FilterWithMeta filterWithMeta) {
                super(0);
                this.f19087e = filterDetailsFragment;
                this.f19088i = filterWithMeta;
            }

            @Override // p488t7.InterfaceC10177a
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f31232a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                this.f19087e.m19598U().m6203j(this.f19088i);
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment$j$p */
        /* JADX INFO: compiled from: FilterDetailsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class p extends Lambda implements InterfaceC10177a<Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ FilterDetailsFragment f19089e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public p(FilterDetailsFragment filterDetailsFragment) {
                super(0);
                this.f19089e = filterDetailsFragment;
            }

            @Override // p488t7.InterfaceC10177a
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f31232a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                NavigationFragment.m14042t(this.f19089e, new int[]{C7990f.f27964k5}, C7990f.f27930h4, null, 4, null);
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment$j$q */
        /* JADX INFO: compiled from: FilterDetailsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
        public static final class q extends Lambda implements InterfaceC10177a<Boolean> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ InterfaceC10177a<Boolean> f19090e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ OptionalHolder<FilterDetailsViewModel.Configuration> f19091i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ FilterGroup f19092j;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public q(InterfaceC10177a<Boolean> interfaceC10177a, OptionalHolder<FilterDetailsViewModel.Configuration> optionalHolder, FilterGroup filterGroup) {
                super(0);
                this.f19090e = interfaceC10177a;
                this.f19091i = optionalHolder;
                this.f19092j = filterGroup;
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // p488t7.InterfaceC10177a
            public final Boolean invoke() {
                FilterDetailsViewModel.Configuration configurationM1363a;
                return Boolean.valueOf((this.f19090e.invoke().booleanValue() || (configurationM1363a = this.f19091i.m1363a()) == null || configurationM1363a.getAnnoyancesBlockingEnabled() || !FilteringManager.INSTANCE.m16596c().contains(this.f19092j)) ? false : true);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5421j(View view, RecyclerView recyclerView, CollapsingView collapsingView, AnimationView animationView) {
            super(1);
            this.f19057i = view;
            this.f19058j = recyclerView;
            this.f19059k = collapsingView;
            this.f19060l = animationView;
        }

        /* JADX INFO: renamed from: a */
        public final void m19640a(OptionalHolder<FilterDetailsViewModel.Configuration> it) {
            FilterWithMeta filterWithMeta;
            Intrinsics3.m34267g(it, "it");
            FilterDetailsViewModel.Configuration configurationM1363a = it.m1363a();
            if (configurationM1363a == null || (filterWithMeta = configurationM1363a.getFilterWithMeta()) == null) {
                FragmentExtensions.m23993b(FilterDetailsFragment.this, false, null, 3, null);
                return;
            }
            FilterGroup group = filterWithMeta.getFilter().getGroup();
            if (group == null) {
                FragmentExtensions.m23993b(FilterDetailsFragment.this, false, null, 3, null);
                return;
            }
            b bVar = new b(FilterDetailsFragment.this, group, it);
            Context context = this.f19057i.getContext();
            Intrinsics3.m34266f(context, "getContext(...)");
            int i10 = C7996l.f29389U6;
            TransitiveWarningBundle transitiveWarningBundle = new TransitiveWarningBundle((CharSequence) (i10 == 0 ? null : HtmlCompat.fromHtml(context.getString(i10, Arrays.copyOf(new Object[0], 0)), 63)), (CharSequence) FragmentExtensions.m23996e(FilterDetailsFragment.this, C7996l.f29179P6, new Object[0], null, 4, null), (InterfaceC10177a) new i(FilterDetailsFragment.this, filterWithMeta), (InterfaceC10177a) new j(FilterDetailsFragment.this), (InterfaceC10177a) new k(bVar, it, group), (InterfaceC10177a) null, (InterfaceC10177a) null, 0, false, 0, 992, (DefaultConstructorMarker) null);
            Context context2 = this.f19057i.getContext();
            Intrinsics3.m34266f(context2, "getContext(...)");
            int i11 = C7996l.f29263R6;
            TransitiveWarningBundle transitiveWarningBundle2 = new TransitiveWarningBundle((CharSequence) (i11 == 0 ? null : HtmlCompat.fromHtml(context2.getString(i11, Arrays.copyOf(new Object[0], 0)), 63)), (CharSequence) FragmentExtensions.m23996e(FilterDetailsFragment.this, C7996l.f29179P6, new Object[0], null, 4, null), (InterfaceC10177a) new l(FilterDetailsFragment.this, filterWithMeta), (InterfaceC10177a) new m(FilterDetailsFragment.this), (InterfaceC10177a) new n(bVar, it, group), (InterfaceC10177a) null, (InterfaceC10177a) null, 0, false, 0, 992, (DefaultConstructorMarker) null);
            Context context3 = this.f19057i.getContext();
            Intrinsics3.m34266f(context3, "getContext(...)");
            int i12 = C7996l.f29305S6;
            TransitiveWarningBundle transitiveWarningBundle3 = new TransitiveWarningBundle((CharSequence) (i12 == 0 ? null : HtmlCompat.fromHtml(context3.getString(i12, Arrays.copyOf(new Object[0], 0)), 63)), (CharSequence) FragmentExtensions.m23996e(FilterDetailsFragment.this, C7996l.f29179P6, new Object[0], null, 4, null), (InterfaceC10177a) new o(FilterDetailsFragment.this, filterWithMeta), (InterfaceC10177a) new p(FilterDetailsFragment.this), (InterfaceC10177a) new q(bVar, it, group), (InterfaceC10177a) null, (InterfaceC10177a) null, 0, false, 0, 992, (DefaultConstructorMarker) null);
            Context context4 = this.f19057i.getContext();
            Intrinsics3.m34266f(context4, "getContext(...)");
            int i13 = C7996l.f29431V6;
            TransitiveWarningBundle transitiveWarningBundle4 = new TransitiveWarningBundle((CharSequence) (i13 == 0 ? null : HtmlCompat.fromHtml(context4.getString(i13, Arrays.copyOf(new Object[0], 0)), 63)), (CharSequence) FragmentExtensions.m23996e(FilterDetailsFragment.this, C7996l.f29179P6, new Object[0], null, 4, null), (InterfaceC10177a) new c(FilterDetailsFragment.this, filterWithMeta), (InterfaceC10177a) new d(FilterDetailsFragment.this), (InterfaceC10177a) new e(bVar, it, group), (InterfaceC10177a) null, (InterfaceC10177a) null, 0, false, 0, 992, (DefaultConstructorMarker) null);
            Context context5 = this.f19057i.getContext();
            Intrinsics3.m34266f(context5, "getContext(...)");
            int i14 = C7996l.f29347T6;
            FilterDetailsFragment.this.transitiveWarningHandler = new TransitiveWarningHandler(this.f19057i, Collections4.m28627p(transitiveWarningBundle, transitiveWarningBundle2, transitiveWarningBundle3, transitiveWarningBundle4, new TransitiveWarningBundle((CharSequence) (i14 == 0 ? null : HtmlCompat.fromHtml(context5.getString(i14, Arrays.copyOf(new Object[0], 0)), 63)), (CharSequence) FragmentExtensions.m23996e(FilterDetailsFragment.this, C7996l.f29221Q6, new Object[0], null, 4, null), (InterfaceC10177a) new f(FilterDetailsFragment.this), (InterfaceC10177a) new g(FilterDetailsFragment.this), (InterfaceC10177a) new h(bVar, group), (InterfaceC10177a) null, (InterfaceC10177a) null, 0, false, 0, 992, (DefaultConstructorMarker) null)));
            RecyclerAssistant recyclerAssistant = FilterDetailsFragment.this.recyclerAssistant;
            if (recyclerAssistant != null) {
                recyclerAssistant.m8658a();
                return;
            }
            FilterDetailsFragment filterDetailsFragment = FilterDetailsFragment.this;
            RecyclerView recycler = this.f19058j;
            Intrinsics3.m34266f(recycler, "$recycler");
            CollapsingView collapsingView = this.f19059k;
            Intrinsics3.m34266f(collapsingView, "$collapsingView");
            filterDetailsFragment.recyclerAssistant = filterDetailsFragment.m19600Y(recycler, collapsingView, it);
            Animation animation = Animation.f32811a;
            AnimationView progress = this.f19060l;
            Intrinsics3.m34266f(progress, "$progress");
            animation.m29573n(progress, new View[]{this.f19058j, this.f19059k}, new a(this.f19060l));
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(OptionalHolder<FilterDetailsViewModel.Configuration> optionalHolder) {
            m19640a(optionalHolder);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment$k */
    /* JADX INFO: compiled from: FilterDetailsFragment.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class C5422k implements Observer, FunctionAdapter {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Function1 f19093a;

        public C5422k(Function1 function) {
            Intrinsics3.m34267g(function, "function");
            this.f19093a = function;
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof Observer) && (obj instanceof FunctionAdapter)) {
                return Intrinsics3.m34262b(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // p568kotlin.jvm.internal.FunctionAdapter
        public final Function<?> getFunctionDelegate() {
            return this.f19093a;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        @Override // androidx.p562lifecycle.Observer
        public final /* synthetic */ void onChanged(Object obj) {
            this.f19093a.invoke(obj);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment$l */
    /* JADX INFO: compiled from: FilterDetailsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LL4/e;", "Le7/E;", "a", "(LL4/e;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5423l extends Lambda implements Function1<PopupPackager, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ ImageView f19094e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ FilterDetailsFragment f19095i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ FilterWithMeta f19096j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ FilterDetailsViewModel.Configuration f19097k;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment$l$a */
        /* JADX INFO: compiled from: FilterDetailsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LL4/c;", "Le7/E;", "a", "(LL4/c;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<PopupItem, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ ImageView f19098e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ FilterDetailsFragment f19099i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ FilterWithMeta f19100j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ FilterDetailsViewModel.Configuration f19101k;

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment$l$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: FilterDetailsFragment.kt */
            @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class C11242a extends Lambda implements InterfaceC10177a<Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ FilterDetailsFragment f19102e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ FilterWithMeta f19103i;

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ FilterDetailsViewModel.Configuration f19104j;

                /* JADX INFO: renamed from: k */
                public final /* synthetic */ ImageView f19105k;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C11242a(FilterDetailsFragment filterDetailsFragment, FilterWithMeta filterWithMeta, FilterDetailsViewModel.Configuration configuration, ImageView imageView) {
                    super(0);
                    this.f19102e = filterDetailsFragment;
                    this.f19103i = filterWithMeta;
                    this.f19104j = configuration;
                    this.f19105k = imageView;
                }

                @Override // p488t7.InterfaceC10177a
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.f31232a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    this.f19102e.m19601Z(this.f19103i, this.f19104j.getFilterLocalization(), this.f19105k);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(ImageView imageView, FilterDetailsFragment filterDetailsFragment, FilterWithMeta filterWithMeta, FilterDetailsViewModel.Configuration configuration) {
                super(1);
                this.f19098e = imageView;
                this.f19099i = filterDetailsFragment;
                this.f19100j = filterWithMeta;
                this.f19101k = configuration;
            }

            /* JADX INFO: renamed from: a */
            public final void m19642a(PopupItem item) {
                Intrinsics3.m34267g(item, "$this$item");
                Context context = this.f19098e.getContext();
                Intrinsics3.m34266f(context, "getContext(...)");
                item.m7703g(Integer.valueOf(ColorExtensions.m40365a(context, C7986b.f27273G)));
                item.m7702f(new C11242a(this.f19099i, this.f19100j, this.f19101k, this.f19098e));
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(PopupItem popupItem) {
                m19642a(popupItem);
                return Unit.f31232a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5423l(ImageView imageView, FilterDetailsFragment filterDetailsFragment, FilterWithMeta filterWithMeta, FilterDetailsViewModel.Configuration configuration) {
            super(1);
            this.f19094e = imageView;
            this.f19095i = filterDetailsFragment;
            this.f19096j = filterWithMeta;
            this.f19097k = configuration;
        }

        /* JADX INFO: renamed from: a */
        public final void m19641a(PopupPackager popup) {
            Intrinsics3.m34267g(popup, "$this$popup");
            popup.m7708c(C7990f.f27855a8, new a(this.f19094e, this.f19095i, this.f19096j, this.f19097k));
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(PopupPackager popupPackager) {
            m19641a(popupPackager);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment$m */
    /* JADX INFO: compiled from: FilterDetailsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "checked", "Le7/E;", "a", "(Z)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5424m extends Lambda implements Function1<Boolean, Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ FilterWithMeta f19107i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5424m(FilterWithMeta filterWithMeta) {
            super(1);
            this.f19107i = filterWithMeta;
        }

        /* JADX INFO: renamed from: a */
        public final void m19643a(boolean z9) {
            FilterDetailsFragment.this.m19598U().m6205l(this.f19107i, z9);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
            m19643a(bool.booleanValue());
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment$n */
    /* JADX INFO: compiled from: FilterDetailsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LN4/J;", "Le7/E;", "a", "(LN4/J;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5425n extends Lambda implements Function1<LinearRecyclerPackager, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ OptionalHolder<FilterDetailsViewModel.Configuration> f19108e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ FilterDetailsFragment f19109i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ CollapsingView f19110j;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment$n$a */
        /* JADX INFO: compiled from: FilterDetailsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002*\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "LN4/S;", "Le7/E;", "invoke", "(Ljava/util/List;)V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<List<AbstractC1350S<?>>, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ OptionalHolder<FilterDetailsViewModel.Configuration> f19111e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ FilterDetailsFragment f19112i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ CollapsingView f19113j;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(OptionalHolder<FilterDetailsViewModel.Configuration> optionalHolder, FilterDetailsFragment filterDetailsFragment, CollapsingView collapsingView) {
                super(1);
                this.f19111e = optionalHolder;
                this.f19112i = filterDetailsFragment;
                this.f19113j = collapsingView;
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(List<AbstractC1350S<?>> list) {
                invoke2(list);
                return Unit.f31232a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(List<AbstractC1350S<?>> entities) {
                String str;
                String strM14341c;
                Intrinsics3.m34267g(entities, "$this$entities");
                FilterDetailsViewModel.Configuration configurationM1363a = this.f19111e.m1363a();
                if (configurationM1363a == null) {
                    return;
                }
                FilterWithMeta filterWithMeta = configurationM1363a.getFilterWithMeta();
                if (filterWithMeta == null) {
                    FragmentExtensions.m23999h(this.f19112i);
                    return;
                }
                TransitiveWarningHandler transitiveWarningHandler = this.f19112i.transitiveWarningHandler;
                if (transitiveWarningHandler != null) {
                    transitiveWarningHandler.m105c();
                }
                this.f19112i.m19599V(this.f19113j, this.f19111e);
                Date lastTimeDownloaded = filterWithMeta.getFilter().getLastTimeDownloaded();
                if (lastTimeDownloaded != null && (strM14341c = DateFormatter.m14341c(DateFormatter.f12866a, lastTimeDownloaded, FilterDetailsFragment.f18996t, this.f19112i.m19593R(), null, 4, null)) != null) {
                    entities.add(new C5414c(strM14341c, configurationM1363a.getColorStrategy()));
                }
                Integer filterRulesCount = configurationM1363a.getFilterRulesCount();
                if (filterRulesCount != null) {
                    entities.add(new C5415d(filterRulesCount.intValue(), configurationM1363a.getColorStrategy()));
                }
                String str2 = (String) StringExtensions3.m39841e(filterWithMeta.getFilter().getHomepage());
                if (str2 != null) {
                    entities.add(new C5413b(str2, configurationM1363a.getColorStrategy()));
                }
                String subscriptionUrl = filterWithMeta.getFilter().getSubscriptionUrl();
                if (subscriptionUrl != null && (str = (String) StringExtensions3.m39841e(subscriptionUrl)) != null) {
                    entities.add(new C5416e(str, configurationM1363a.getColorStrategy()));
                }
                if (filterWithMeta.getFilter().getGroup() == FilterGroup.Custom) {
                    entities.add(new C5419h(this.f19112i, filterWithMeta.m37226b(), filterWithMeta.getMeta().getTrusted(), configurationM1363a.getColorStrategy()));
                }
                Map mapM39828b = MapExtensions.m39828b(configurationM1363a.m6217i());
                if (mapM39828b == null) {
                    return;
                }
                entities.add(new C5417f());
                ArrayList arrayList = new ArrayList(mapM39828b.size());
                for (Map.Entry entry : mapM39828b.entrySet()) {
                    arrayList.add(new C5418g((FilterTag) entry.getKey(), (LocalizationInfo) entry.getValue(), configurationM1363a.getColorStrategy()));
                }
                entities.addAll(arrayList);
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment$n$b */
        /* JADX INFO: compiled from: FilterDetailsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LN4/H;", "Le7/E;", "a", "(LN4/H;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<DividerHandlers, Unit> {

            /* JADX INFO: renamed from: e */
            public static final b f19114e = new b();

            public b() {
                super(1);
            }

            /* JADX INFO: renamed from: a */
            public final void m19645a(DividerHandlers divider) {
                Intrinsics3.m34267g(divider, "$this$divider");
                divider.getHideBetweenTypes().m8759g(CollectionsJVM.m28616e(Tuples3.m27680a(Reflection.m34216b(C5418g.class), Reflection.m34216b(C5417f.class))));
                divider.m8577d().m8766g(CollectionsJVM.m28616e(Reflection.m34216b(C5417f.class)));
                divider.m8576c().m8766g(CollectionsJVM.m28616e(Reflection.m34216b(C5417f.class)));
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(DividerHandlers dividerHandlers) {
                m19645a(dividerHandlers);
                return Unit.f31232a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5425n(OptionalHolder<FilterDetailsViewModel.Configuration> optionalHolder, FilterDetailsFragment filterDetailsFragment, CollapsingView collapsingView) {
            super(1);
            this.f19108e = optionalHolder;
            this.f19109i = filterDetailsFragment;
            this.f19110j = collapsingView;
        }

        /* JADX INFO: renamed from: a */
        public final void m19644a(LinearRecyclerPackager linearRecycler) {
            Intrinsics3.m34267g(linearRecycler, "$this$linearRecycler");
            linearRecycler.m8719r(new a(this.f19108e, this.f19109i, this.f19110j));
            linearRecycler.m8718q(b.f19114e);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(LinearRecyclerPackager linearRecyclerPackager) {
            m19644a(linearRecyclerPackager);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment$o */
    /* JADX INFO: compiled from: FilterDetailsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LC4/b;", "Le7/E;", "b", "(LC4/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5426o extends Lambda implements Function1<DefaultDialogPackager, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f19115e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ FilterDetailsFragment f19116i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ FilterWithMeta f19117j;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment$o$a */
        /* JADX INFO: compiled from: FilterDetailsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"Landroid/content/Context;", "", "a", "(Landroid/content/Context;)Ljava/lang/CharSequence;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<Context, CharSequence> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ String f19118e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(String str) {
                super(1);
                this.f19118e = str;
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final CharSequence invoke(Context context) {
                Intrinsics3.m34267g(context, "$this$null");
                int i10 = C7996l.f29053M6;
                Spanned spannedFromHtml = i10 == 0 ? null : HtmlCompat.fromHtml(context.getString(i10, Arrays.copyOf(new Object[]{this.f19118e}, 1)), 63);
                return spannedFromHtml == null ? "" : spannedFromHtml;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment$o$b */
        /* JADX INFO: compiled from: FilterDetailsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LD4/g;", "Le7/E;", "a", "(LD4/g;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<Buttons3, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ FilterDetailsFragment f19119e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ FilterWithMeta f19120i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ Ref f19121j;

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment$o$b$a */
            /* JADX INFO: compiled from: FilterDetailsFragment.kt */
            @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LD4/e;", "Le7/E;", "b", "(LD4/e;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class a extends Lambda implements Function1<Buttons2, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ FilterDetailsFragment f19122e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ FilterWithMeta f19123i;

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ Ref f19124j;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public a(FilterDetailsFragment filterDetailsFragment, FilterWithMeta filterWithMeta, Ref ref) {
                    super(1);
                    this.f19122e = filterDetailsFragment;
                    this.f19123i = filterWithMeta;
                    this.f19124j = ref;
                }

                /* JADX INFO: renamed from: c */
                public static final void m19652c(FilterDetailsFragment this$0, FilterWithMeta filterWithMeta, Ref closeFragment, Dialog dialog, DialogProgressAnimation dialogProgressAnimation) {
                    Intrinsics3.m34267g(this$0, "this$0");
                    Intrinsics3.m34267g(filterWithMeta, "$filterWithMeta");
                    Intrinsics3.m34267g(closeFragment, "$closeFragment");
                    Intrinsics3.m34267g(dialog, "dialog");
                    Intrinsics3.m34267g(dialogProgressAnimation, "<anonymous parameter 1>");
                    this$0.m19598U().m6201h(filterWithMeta);
                    closeFragment.f36704e = true;
                    dialog.dismiss();
                }

                /* JADX INFO: renamed from: b */
                public final void m19653b(Buttons2 negative) {
                    Intrinsics3.m34267g(negative, "$this$negative");
                    negative.getText().m29804h(C7996l.f29011L6);
                    final FilterDetailsFragment filterDetailsFragment = this.f19122e;
                    final FilterWithMeta filterWithMeta = this.f19123i;
                    final Ref ref = this.f19124j;
                    negative.m1757e(new DialogInterface.b() { // from class: X1.g
                        @Override // p539y4.DialogInterface.b
                        /* JADX INFO: renamed from: a */
                        public final void mo699a(DialogInterface dialogInterface, DialogProgressAnimation dialogProgressAnimation) {
                            FilterDetailsFragment.C5426o.b.a.m19652c(filterDetailsFragment, filterWithMeta, ref, (Dialog) dialogInterface, dialogProgressAnimation);
                        }
                    });
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Buttons2 buttons2) {
                    m19653b(buttons2);
                    return Unit.f31232a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(FilterDetailsFragment filterDetailsFragment, FilterWithMeta filterWithMeta, Ref ref) {
                super(1);
                this.f19119e = filterDetailsFragment;
                this.f19120i = filterWithMeta;
                this.f19121j = ref;
            }

            /* JADX INFO: renamed from: a */
            public final void m19650a(Buttons3 buttons) {
                Intrinsics3.m34267g(buttons, "$this$buttons");
                buttons.m1769m(new a(this.f19119e, this.f19120i, this.f19121j));
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Buttons3 buttons3) {
                m19650a(buttons3);
                return Unit.f31232a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5426o(String str, FilterDetailsFragment filterDetailsFragment, FilterWithMeta filterWithMeta) {
            super(1);
            this.f19115e = str;
            this.f19116i = filterDetailsFragment;
            this.f19117j = filterWithMeta;
        }

        /* JADX INFO: renamed from: c */
        public static final void m19647c(Ref closeFragment, FilterDetailsFragment this$0, Dialog it) {
            Intrinsics3.m34267g(closeFragment, "$closeFragment");
            Intrinsics3.m34267g(this$0, "this$0");
            Intrinsics3.m34267g(it, "it");
            if (closeFragment.f36704e) {
                FragmentExtensions.m23999h(this$0);
            }
        }

        /* JADX INFO: renamed from: b */
        public final void m19648b(DefaultDialogPackager defaultDialog) {
            Intrinsics3.m34267g(defaultDialog, "$this$defaultDialog");
            final Ref ref = new Ref();
            defaultDialog.getTitle().m29804h(C7996l.f29095N6);
            defaultDialog.m1281o().m1317i(new a(this.f19115e));
            defaultDialog.m1296A(new b(this.f19116i, this.f19117j, ref));
            final FilterDetailsFragment filterDetailsFragment = this.f19116i;
            defaultDialog.m1289w(new DialogInterface.c() { // from class: X1.f
                @Override // p539y4.DialogInterface.c
                /* JADX INFO: renamed from: a */
                public final void mo698a(DialogInterface dialogInterface) {
                    FilterDetailsFragment.C5426o.m19647c(ref, filterDetailsFragment, (Dialog) dialogInterface);
                }
            });
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(DefaultDialogPackager defaultDialogPackager) {
            m19648b(defaultDialogPackager);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment$p */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m34208d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5427p extends Lambda implements InterfaceC10177a<Links> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f19125e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5427p(String str) {
            super(0);
            this.f19125e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [D1.h, java.lang.Object] */
        @Override // p488t7.InterfaceC10177a
        public final Links invoke() {
            return DI.f41138a.m39276f(Reflection.m34216b(Links.class), this.f19125e);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment$q */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m34208d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5428q extends Lambda implements InterfaceC10177a<LocalizationManager> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f19126e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5428q(String str) {
            super(0);
            this.f19126e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, p0.a] */
        @Override // p488t7.InterfaceC10177a
        public final LocalizationManager invoke() {
            return DI.f41138a.m39276f(Reflection.m34216b(LocalizationManager.class), this.f19126e);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment$r */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m34208d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5429r extends Lambda implements InterfaceC10177a<Localization> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f19127e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5429r(String str) {
            super(0);
            this.f19127e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [F5.f, java.lang.Object] */
        @Override // p488t7.InterfaceC10177a
        public final Localization invoke() {
            return DI.f41138a.m39276f(Reflection.m34216b(Localization.class), this.f19127e);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment$s */
    /* JADX INFO: compiled from: FragmentExtensions.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "T", "Landroidx/lifecycle/ViewModelProvider$Factory;", "invoke", "()Landroidx/lifecycle/ViewModelProvider$Factory;", "v3/r", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5430s extends Lambda implements InterfaceC10177a<ViewModelProvider.Factory> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f19128e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5430s(String str) {
            super(0);
            this.f19128e = str;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final ViewModelProvider.Factory invoke() {
            return new ViewModelFactory(this.f19128e, false);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment$t */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/fragment/app/Fragment;", "invoke", "()Landroidx/fragment/app/Fragment;", "v3/n", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5431t extends Lambda implements InterfaceC10177a<Fragment> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Fragment f19129e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5431t(Fragment fragment) {
            super(0);
            this.f19129e = fragment;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final Fragment invoke() {
            return this.f19129e;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment$u */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/ViewModelStoreOwner;", "invoke", "()Landroidx/lifecycle/ViewModelStoreOwner;", "v3/o", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5432u extends Lambda implements InterfaceC10177a<ViewModelStoreOwner> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC10177a f19130e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5432u(InterfaceC10177a interfaceC10177a) {
            super(0);
            this.f19130e = interfaceC10177a;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final ViewModelStoreOwner invoke() {
            return (ViewModelStoreOwner) this.f19130e.invoke();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment$v */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/ViewModelStore;", "invoke", "()Landroidx/lifecycle/ViewModelStore;", "v3/p", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5433v extends Lambda implements InterfaceC10177a<ViewModelStore> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Lazy5 f19131e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5433v(Lazy5 lazy5) {
            super(0);
            this.f19131e = lazy5;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final ViewModelStore invoke() {
            return FragmentViewModelLazy.m40906viewModels$lambda1(this.f19131e).getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment$w */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/viewmodel/CreationExtras;", "invoke", "()Landroidx/lifecycle/viewmodel/CreationExtras;", "v3/q", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5434w extends Lambda implements InterfaceC10177a<CreationExtras> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC10177a f19132e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Lazy5 f19133i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5434w(InterfaceC10177a interfaceC10177a, Lazy5 lazy5) {
            super(0);
            this.f19132e = interfaceC10177a;
            this.f19133i = lazy5;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final CreationExtras invoke() {
            CreationExtras creationExtras;
            InterfaceC10177a interfaceC10177a = this.f19132e;
            if (interfaceC10177a != null && (creationExtras = (CreationExtras) interfaceC10177a.invoke()) != null) {
                return creationExtras;
            }
            ViewModelStoreOwner viewModelStoreOwnerM40906viewModels$lambda1 = FragmentViewModelLazy.m40906viewModels$lambda1(this.f19133i);
            HasDefaultViewModelProviderFactory hasDefaultViewModelProviderFactory = viewModelStoreOwnerM40906viewModels$lambda1 instanceof HasDefaultViewModelProviderFactory ? (HasDefaultViewModelProviderFactory) viewModelStoreOwnerM40906viewModels$lambda1 : null;
            return hasDefaultViewModelProviderFactory != null ? hasDefaultViewModelProviderFactory.getDefaultViewModelCreationExtras() : CreationExtras.Empty.INSTANCE;
        }
    }

    public FilterDetailsFragment() {
        C5430s c5430s = new C5430s(null);
        Lazy5 lazy5M27661a = LazyJVM.m27661a(Lazy7.NONE, new C5432u(new C5431t(this)));
        this.vm = FragmentViewModelLazy.createViewModelLazy(this, Reflection.m34216b(FilterDetailsViewModel.class), new C5433v(lazy5M27661a), new C5434w(null, lazy5M27661a), c5430s);
        DI di = DI.f41138a;
        this.links = LazyJVM.m27662b(new C5427p(null));
        this.localizationManager = LazyJVM.m27662b(new C5428q(null));
        this.localization = LazyJVM.m27662b(new C5429r(null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Q */
    public final Links m19592Q() {
        return (Links) this.links.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: R */
    public final Localization m19593R() {
        return (Localization) this.localization.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: S */
    public final LocalizationManager m19594S() {
        return (LocalizationManager) this.localizationManager.getValue();
    }

    /* JADX INFO: renamed from: W */
    public static final void m19595W(FilterDetailsFragment this$0, View view) {
        Intrinsics3.m34267g(this$0, "this$0");
        FragmentExtensions.m23999h(this$0);
    }

    /* JADX INFO: renamed from: X */
    public static final void m19596X(PopupInterface2 popup, View view) {
        Intrinsics3.m34267g(popup, "$popup");
        popup.show();
    }

    /* JADX INFO: renamed from: T */
    public final boolean m19597T(FilterGroup filterGroup) {
        return filterGroup == FilterGroup.Custom || filterGroup == FilterGroup.Privacy;
    }

    /* JADX INFO: renamed from: U */
    public final FilterDetailsViewModel m19598U() {
        return (FilterDetailsViewModel) this.vm.getValue();
    }

    /* JADX INFO: renamed from: V */
    public final void m19599V(CollapsingView collapsingView, OptionalHolder<FilterDetailsViewModel.Configuration> optionalHolder) {
        String description;
        String name;
        String name2;
        String name3;
        String name4;
        FilterDetailsViewModel.Configuration configurationM1363a = optionalHolder.m1363a();
        if (configurationM1363a == null) {
            return;
        }
        FilterWithMeta filterWithMeta = configurationM1363a.getFilterWithMeta();
        if (filterWithMeta == null) {
            FragmentExtensions.m23999h(this);
            return;
        }
        ImageView imageView = (ImageView) collapsingView.findViewById(C7990f.f27993n1);
        if (imageView != null) {
            imageView.setOnClickListener(new View.OnClickListener() { // from class: X1.b
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    FilterDetailsFragment.m19595W(this.f12040e, view);
                }
            });
        }
        TextView textView = (TextView) collapsingView.findViewById(C7990f.f28133z9);
        if (textView != null) {
            LocalizationInfo filterLocalization = configurationM1363a.getFilterLocalization();
            if (filterLocalization == null || (name4 = filterLocalization.getName()) == null) {
                name4 = filterWithMeta.getFilter().getCh.qos.logback.core.joran.action.Action.NAME_ATTRIBUTE java.lang.String();
            }
            textView.setText(name4);
        }
        TextView textView2 = (TextView) collapsingView.findViewById(C7990f.f27972l2);
        if (textView2 != null) {
            LocalizationInfo filterLocalization2 = configurationM1363a.getFilterLocalization();
            if (filterLocalization2 == null || (name3 = filterLocalization2.getName()) == null) {
                name3 = filterWithMeta.getFilter().getCh.qos.logback.core.joran.action.Action.NAME_ATTRIBUTE java.lang.String();
            }
            textView2.setText(name3);
        }
        ImageView imageView2 = (ImageView) collapsingView.findViewById(C7990f.f27944i7);
        if (imageView2 != null) {
            if (filterWithMeta.getFilter().getGroup() != FilterGroup.Custom) {
                imageView2.setVisibility(8);
            } else {
                imageView2.setVisibility(0);
                final PopupInterface2 popupInterface2M7711a = PopupPackager2.m7711a(imageView2, C7992h.f28480e, new C5423l(imageView2, this, filterWithMeta, configurationM1363a));
                imageView2.setOnClickListener(new View.OnClickListener() { // from class: X1.c
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        FilterDetailsFragment.m19596X(popupInterface2M7711a, view);
                    }
                });
            }
        }
        TextView textView3 = (TextView) collapsingView.findViewById(C7990f.f27990m9);
        LocalizationInfo filterLocalization3 = configurationM1363a.getFilterLocalization();
        if (filterLocalization3 == null || (description = filterLocalization3.getDescription()) == null) {
            description = filterWithMeta.getFilter().getDescription();
        }
        if (description != null) {
            if (textView3 != null) {
                textView3.setText(description);
            }
            if (textView3 != null) {
                VisibilityExtensions.m13036c(textView3);
            }
        } else if (textView3 != null) {
            VisibilityExtensions.m13035b(textView3, false, 1, null);
        }
        ConstructITS constructITS = (ConstructITS) collapsingView.findViewById(C7990f.f27567A6);
        if (constructITS != null) {
            LocalizationInfo filterLocalization4 = configurationM1363a.getFilterLocalization();
            if (filterLocalization4 == null || (name = filterLocalization4.getName()) == null) {
                name = filterWithMeta.getFilter().getCh.qos.logback.core.joran.action.Action.NAME_ATTRIBUTE java.lang.String();
            }
            constructITS.setMiddleTitle(name);
            constructITS.m24350w(filterWithMeta.getMeta().getEnabled(), new C5424m(filterWithMeta));
            LocalizationInfo filterLocalization5 = configurationM1363a.getFilterLocalization();
            if (filterLocalization5 == null || (name2 = filterLocalization5.getName()) == null) {
                name2 = filterWithMeta.getFilter().getCh.qos.logback.core.joran.action.Action.NAME_ATTRIBUTE java.lang.String();
            }
            constructITS.setSwitchTalkback(name2);
            ViewColorStrategyExtensions.m13527h(constructITS, configurationM1363a.getColorStrategy());
        }
    }

    /* JADX INFO: renamed from: Y */
    public final RecyclerAssistant m19600Y(RecyclerView recyclerView, CollapsingView collapsingView, OptionalHolder<FilterDetailsViewModel.Configuration> configurationHolder) {
        return LinearRecyclerPackager2.m8586d(recyclerView, null, new C5425n(configurationHolder, this, collapsingView), 2, null);
    }

    /* JADX INFO: renamed from: Z */
    public final void m19601Z(FilterWithMeta filterWithMeta, LocalizationInfo localization, View sourceView) {
        String str;
        String name;
        FragmentActivity activity = getActivity();
        if (activity == null) {
            return;
        }
        if (localization == null || (name = localization.getName()) == null || (str = (String) StringExtensions3.m39841e(name)) == null) {
            str = filterWithMeta.getFilter().getCh.qos.logback.core.joran.action.Action.NAME_ATTRIBUTE java.lang.String();
        }
        DefaultDialogPackager2.m1302b(activity, "Remove custom filter", null, sourceView, new C5426o(str, this, filterWithMeta), 4, null);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics3.m34267g(inflater, "inflater");
        return inflater.inflate(C7991g.f28193J0, container, false);
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        this.recyclerAssistant = null;
        TransitiveWarningHandler transitiveWarningHandler = this.transitiveWarningHandler;
        if (transitiveWarningHandler != null) {
            transitiveWarningHandler.m104b();
        }
        super.onDestroyView();
    }

    @Override // p152P1.BackButtonTelemetryTrackingFragment, com.adguard.android.p298ui.fragment.BackButtonFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics3.m34267g(view, "view");
        super.onViewCreated(view, savedInstanceState);
        Bundle arguments = getArguments();
        if (arguments == null) {
            FragmentExtensions.m23993b(this, false, null, 3, null);
            return;
        }
        int i10 = arguments.getInt("filter_id");
        RecyclerView recyclerView = (RecyclerView) view.findViewById(C7990f.f27788U7);
        AnimationView animationView = (AnimationView) view.findViewById(C7990f.f28109x7);
        CollapsingView collapsingView = (CollapsingView) view.findViewById(C7990f.f27983m2);
        m19598U().m6198e().observe(getViewLifecycleOwner(), new C5422k(new C5420i(recyclerView)));
        RealTimeLiveData<OptionalHolder<FilterDetailsViewModel.Configuration>> realTimeLiveDataM6197d = m19598U().m6197d();
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics3.m34266f(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        realTimeLiveDataM6197d.observe(viewLifecycleOwner, new C5422k(new C5421j(view, recyclerView, collapsingView, animationView)));
        CollapsingView.FadeStrategy fadeStrategy = CollapsingView.FadeStrategy.FadeInFadeOut;
        collapsingView.m24223i(MapsJVM.m28275e(Tuples3.m27680a(fadeStrategy, CollectionsJVM.m28616e(Integer.valueOf(C7990f.f27972l2)))), MapsJVM.m28275e(Tuples3.m27680a(fadeStrategy, Collections4.m28627p(Integer.valueOf(C7990f.f28133z9), Integer.valueOf(C7990f.f27990m9), Integer.valueOf(C7990f.f27567A6)))));
        m19598U().m6199f(i10);
    }
}
