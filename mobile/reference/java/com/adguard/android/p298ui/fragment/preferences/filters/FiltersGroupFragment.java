package com.adguard.android.p298ui.fragment.preferences.filters;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.Spanned;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.URLUtil;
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
import com.adguard.android.p298ui.fragment.preferences.filters.FiltersGroupFragment;
import com.adguard.mobile.multikit.common.p300ui.extension.FragmentExtensions;
import com.adguard.mobile.multikit.common.p300ui.view.construct.ConstructCTI;
import com.adguard.mobile.multikit.common.p300ui.view.construct.ConstructITDS;
import com.adguard.mobile.multikit.common.p300ui.view.construct.ConstructITI;
import com.adguard.mobile.multikit.common.p300ui.view.construct.ConstructLEIT;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import kotlin.AsyncLoggerDecorator;
import kotlin.LoggerFactory;
import p003A2.TransitiveWarningBundle;
import p003A2.TransitiveWarningHandler;
import p025C4.MessageViewPackager;
import p025C4.SceneDialogPackager2;
import p025C4.SceneDialogPackager3;
import p026C5.C0280c;
import p026C5.Holder;
import p026C5.OptionalHolder;
import p030D.FilterInfo;
import p030D.FilterInfoEvent;
import p030D.FilterRemovalResult;
import p032D1.Links;
import p035D4.DialogProgressAnimation;
import p045E4.ActButtons;
import p045E4.ActButtons3;
import p045E4.ActViewConfiguration2;
import p045E4.ActViewConfiguration3;
import p055F4.DefaultActPackager;
import p055F4.SceneStartPackager;
import p056F5.Localization;
import p139N8.StringsJVM;
import p232X1.AddCustomFilterEvent;
import p235X4.ColorStrategy;
import p235X4.ViewColorStrategyExtensions;
import p255Z4.NavigationFragment;
import p264a3.DateFormatter;
import p315e.C7989e;
import p315e.C7990f;
import p315e.C7991g;
import p315e.C7996l;
import p323e7.Lazy5;
import p323e7.Lazy7;
import p323e7.LazyJVM;
import p323e7.Tuples3;
import p323e7.Unit;
import p334f7.Collections4;
import p334f7.CollectionsJVM;
import p334f7.Iterables2;
import p334f7._Collections;
import p337g.DialogExtensions;
import p343g5.FileManagerWrapper;
import p343g5.Navigation2;
import p343g5.RealTimeLiveData;
import p407m3.Bus;
import p407m3.ChannelExtensions;
import p407m3.Threading;
import p437p0.LocalizationManager;
import p438p1.Filter2;
import p438p1.FilterWithMeta;
import p440p3.Subscription2;
import p442p5.StartImage;
import p483t2.FilterGroupExtensions;
import p488t7.InterfaceC10177a;
import p488t7.InterfaceC10191o;
import p494u2.RelatedToAnnoyanceFiltersConsent;
import p494u2.RelatedToAnnoyanceFiltersConsentExtensions4;
import p506v3.DI;
import p506v3.ViewModelFactory;
import p528x3.StringExtensions3;
import p530x5.Countable;
import p539y4.DialogInterface;
import p539y4.RequestResult3;
import p539y4.SceneDialog;
import p544z.EventName2;
import p544z.EventRefererPage;
import p554I2.FiltersGroupViewModel;
import p557N4.AbstractC1350S;
import p557N4.C1333A;
import p557N4.C1379q;
import p557N4.DividerHandlers;
import p557N4.LinearRecyclerPackager;
import p557N4.LinearRecyclerPackager2;
import p557N4.PlaceholderHandler;
import p557N4.RecyclerAdapter;
import p557N4.RecyclerAssistant;
import p557N4.SwipeHandlerGroups;
import p557N4.SwipeHandlers2;
import p557N4.SwipeHandlers5;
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
import p568kotlin.jvm.internal.Ref2;
import p568kotlin.jvm.internal.Ref4;
import p568kotlin.jvm.internal.Reflection;
import p568kotlin.reflect.KClass;

/* JADX INFO: compiled from: FiltersGroupFragment.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000Ê\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u0000 f2\u00020\u00012\u00020\u0002:\u0005ghijkB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ%\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0010\u001a\u00020\u000f2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011H\u0002¢\u0006\u0004\b\u0015\u0010\u0016JU\u0010\u001f\u001a\u00020\u00072\u0014\u0010\u0018\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u00172\u0018\u0010\u001b\u001a\u0014\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u00070\u00192\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\n2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0002¢\u0006\u0004\b\u001f\u0010 J\u0019\u0010#\u001a\u0004\u0018\u00010\n2\u0006\u0010\"\u001a\u00020!H\u0002¢\u0006\u0004\b#\u0010$J-\u0010+\u001a\u0004\u0018\u00010\u001d2\u0006\u0010&\u001a\u00020%2\b\u0010(\u001a\u0004\u0018\u00010'2\b\u0010*\u001a\u0004\u0018\u00010)H\u0016¢\u0006\u0004\b+\u0010,J!\u0010.\u001a\u00020\u00072\u0006\u0010-\u001a\u00020\u001d2\b\u0010*\u001a\u0004\u0018\u00010)H\u0016¢\u0006\u0004\b.\u0010/J\u000f\u00100\u001a\u00020\u0007H\u0016¢\u0006\u0004\b0\u0010\u0004J\u000f\u00101\u001a\u00020\u0007H\u0016¢\u0006\u0004\b1\u0010\u0004J\u000f\u00102\u001a\u00020\u0007H\u0016¢\u0006\u0004\b2\u0010\u0004R\u001b\u00108\u001a\u0002038BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b4\u00105\u001a\u0004\b6\u00107R\u001b\u0010=\u001a\u0002098BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b:\u00105\u001a\u0004\b;\u0010<R\u001b\u0010B\u001a\u00020>8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b?\u00105\u001a\u0004\b@\u0010AR\u001b\u0010G\u001a\u00020C8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bD\u00105\u001a\u0004\bE\u0010FR\u001b\u0010L\u001a\u00020H8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bI\u00105\u001a\u0004\bJ\u0010KR\u001b\u0010Q\u001a\u00020M8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bN\u00105\u001a\u0004\bO\u0010PR\u0018\u0010U\u001a\u0004\u0018\u00010R8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bS\u0010TR\u0018\u0010X\u001a\u0004\u0018\u00010\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bV\u0010WR\u0018\u0010\\\u001a\u0004\u0018\u00010Y8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bZ\u0010[R$\u0010b\u001a\u0012\u0012\u0004\u0012\u00020^0]j\b\u0012\u0004\u0012\u00020^`_8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b`\u0010aR\u001a\u0010e\u001a\u00020\u001a*\u0004\u0018\u00010Y8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bc\u0010d¨\u0006l"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment;", "LZ4/k;", "Lu2/f;", "<init>", "()V", "LX1/a;", "addCustomFilterEvent", "Le7/E;", "T", "(LX1/a;)V", "", "url", "LD/a;", "U", "(Ljava/lang/String;)LD/a;", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "LC5/b;", "LI2/z$a;", "configurationHolder", "LN4/Q;", "V", "(Landroidx/recyclerview/widget/RecyclerView;LC5/b;)LN4/Q;", "Lkotlin/Function1;", "getFilterInfo", "Lkotlin/Function2;", "", "addFilter", "defaultUrl", "Landroid/view/View;", "sourceView", "W", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Ljava/lang/String;Landroid/view/View;)V", "Lp1/a;", "filter", "M", "(Lp1/a;)Ljava/lang/String;", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onResume", "onPause", "onDestroyView", "Lm3/e;", "j", "Le7/g;", "L", "()Lm3/e;", "bus", "Lm3/N;", "k", "R", "()Lm3/N;", "threading", "LI2/z;", "l", "S", "()LI2/z;", "vm", "LD1/h;", "m", "N", "()LD1/h;", "links", "Lp0/a;", "n", "P", "()Lp0/a;", "localizationManager", "LF5/f;", "o", "O", "()LF5/f;", "localization", "LA2/b;", "p", "LA2/b;", "transitiveWarningHandler", "q", "LN4/Q;", "recyclerAssistant", "Lcom/adguard/android/model/filter/FilterGroup;", "r", "Lcom/adguard/android/model/filter/FilterGroup;", "filterGroup", "Ljava/util/ArrayList;", "Lp3/a;", "Lkotlin/collections/ArrayList;", "s", "Ljava/util/ArrayList;", "subscriptions", "Q", "(Lcom/adguard/android/model/filter/FilterGroup;)Z", "premium", "t", "a", "b", "c", DateTokenConverter.CONVERTER_KEY, "e", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class FiltersGroupFragment extends NavigationFragment implements RelatedToAnnoyanceFiltersConsent {

    /* JADX INFO: renamed from: u */
    public static final AsyncLoggerDecorator f19181u = new AsyncLoggerDecorator(LoggerFactory.f756a.m1215b(Reflection.m34216b(FiltersGroupFragment.class)));

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final Lazy5 bus;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public final Lazy5 threading;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public final Lazy5 vm;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public final Lazy5 links;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public final Lazy5 localizationManager;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public final Lazy5 localization;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    public TransitiveWarningHandler transitiveWarningHandler;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    public RecyclerAssistant recyclerAssistant;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    public FilterGroup filterGroup;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    public final ArrayList<Subscription2> subscriptions;

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$a */
    /* JADX INFO: compiled from: FiltersGroupFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0082\u0004\u0018\u00002\f\u0012\b\u0012\u00060\u0000R\u00020\u00020\u0001B\u0019\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\n¨\u0006\u000b"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment$a;", "LN4/A;", "Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment;", "", "title", "", "fullFunctionalityAvailable", "<init>", "(Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment;IZ)V", "g", "Z", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public final class C5448a extends C1333A<C5448a> {

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        public final boolean fullFunctionalityAvailable;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$a$a */
        /* JADX INFO: compiled from: FiltersGroupFragment.kt */
        @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"LN4/e0$a;", "LN4/e0;", "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;", "view", "LN4/P$b;", "LN4/P;", "<anonymous parameter 1>", "Le7/E;", "b", "(LN4/e0$a;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;LN4/P$b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10191o<UniversalViewHolder.a, ConstructITI, RecyclerAdapter.b, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ int f19194e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ FiltersGroupFragment f19195i;

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$a$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: FiltersGroupFragment.kt */
            @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "url", "LD/a;", "a", "(Ljava/lang/String;)LD/a;"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class C11245a extends Lambda implements Function1<String, FilterInfo> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ FiltersGroupFragment f19196e;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C11245a(FiltersGroupFragment filtersGroupFragment) {
                    super(1);
                    this.f19196e = filtersGroupFragment;
                }

                @Override // p568kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final FilterInfo invoke(String url) {
                    Intrinsics3.m34267g(url, "url");
                    return this.f19196e.m19714U(url);
                }
            }

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$a$a$b */
            /* JADX INFO: compiled from: FiltersGroupFragment.kt */
            @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m34209d2 = {"LD/a;", "filterInfo", "", "trusted", "Le7/E;", "a", "(LD/a;Z)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class b extends Lambda implements Function2<FilterInfo, Boolean, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ FiltersGroupFragment f19197e;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public b(FiltersGroupFragment filtersGroupFragment) {
                    super(2);
                    this.f19197e = filtersGroupFragment;
                }

                /* JADX INFO: renamed from: a */
                public final void m19721a(FilterInfo filterInfo, boolean z9) {
                    Intrinsics3.m34267g(filterInfo, "filterInfo");
                    this.f19197e.m19712S().m6224f(filterInfo, z9);
                }

                @Override // p568kotlin.jvm.functions.Function2
                /* JADX INFO: renamed from: invoke */
                public /* bridge */ /* synthetic */ Unit mo40893invoke(FilterInfo filterInfo, Boolean bool) {
                    m19721a(filterInfo, bool.booleanValue());
                    return Unit.f31232a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(int i10, FiltersGroupFragment filtersGroupFragment) {
                super(3);
                this.f19194e = i10;
                this.f19195i = filtersGroupFragment;
            }

            /* JADX INFO: renamed from: c */
            public static final void m19718c(FiltersGroupFragment this$0, View view) {
                Intrinsics3.m34267g(this$0, "this$0");
                FiltersGroupFragment.m19706X(this$0, new C11245a(this$0), new b(this$0), null, view, 4, null);
            }

            /* JADX INFO: renamed from: b */
            public final void m19719b(UniversalViewHolder.a aVar, ConstructITI view, RecyclerAdapter.b bVar) {
                Intrinsics3.m34267g(aVar, "$this$null");
                Intrinsics3.m34267g(view, "view");
                Intrinsics3.m34267g(bVar, "<anonymous parameter 1>");
                view.setMiddleTitle(this.f19194e);
                StartImage.a.m37260a(view, C7989e.f27438b2, false, 2, null);
                final FiltersGroupFragment filtersGroupFragment = this.f19195i;
                view.setOnClickListener(new View.OnClickListener() { // from class: X1.i
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        FiltersGroupFragment.C5448a.a.m19718c(filtersGroupFragment, view2);
                    }
                });
            }

            @Override // p488t7.InterfaceC10191o
            public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, ConstructITI constructITI, RecyclerAdapter.b bVar) {
                m19719b(aVar, constructITI, bVar);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$a$b */
        /* JADX INFO: compiled from: FiltersGroupFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment$a;", "Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment$a;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<C5448a, Boolean> {

            /* JADX INFO: renamed from: e */
            public static final b f19198e = new b();

            public b() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C5448a it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.TRUE;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$a$c */
        /* JADX INFO: compiled from: FiltersGroupFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment$a;", "Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment$a;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class c extends Lambda implements Function1<C5448a, Boolean> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ boolean f19199e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(boolean z9) {
                super(1);
                this.f19199e = z9;
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C5448a it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.valueOf(this.f19199e == it.fullFunctionalityAvailable);
            }
        }

        public C5448a(int i10, boolean z9) {
            super(C7991g.f28219N2, new a(i10, FiltersGroupFragment.this), null, b.f19198e, new c(z9), false, 36, null);
            this.fullFunctionalityAvailable = z9;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$d */
    /* JADX INFO: compiled from: FiltersGroupFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0082\u0004\u0018\u00002\f\u0012\b\u0012\u00060\u0000R\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment$d;", "LN4/S;", "Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment;", "LI2/z$a;", "configuration", "<init>", "(Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment;LI2/z$a;)V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public final class C5451d extends AbstractC1350S<C5451d> {

        /* JADX INFO: renamed from: g */
        public final /* synthetic */ FiltersGroupFragment f19217g;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$d$a */
        /* JADX INFO: compiled from: FiltersGroupFragment.kt */
        @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"LN4/e0$a;", "LN4/e0;", "Landroid/view/View;", "view", "LN4/P$b;", "LN4/P;", "<anonymous parameter 1>", "Le7/E;", "b", "(LN4/e0$a;Landroid/view/View;LN4/P$b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10191o<UniversalViewHolder.a, View, RecyclerAdapter.b, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ FiltersGroupViewModel.Configuration f19218e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ FiltersGroupFragment f19219i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(FiltersGroupViewModel.Configuration configuration, FiltersGroupFragment filtersGroupFragment) {
                super(3);
                this.f19218e = configuration;
                this.f19219i = filtersGroupFragment;
            }

            /* JADX INFO: renamed from: c */
            public static final void m19734c(FiltersGroupFragment this$0, View view) {
                Intrinsics3.m34267g(this$0, "this$0");
                FragmentExtensions.m23999h(this$0);
            }

            /* JADX INFO: renamed from: b */
            public final void m19735b(UniversalViewHolder.a aVar, View view, RecyclerAdapter.b bVar) {
                Intrinsics3.m34267g(aVar, "$this$null");
                Intrinsics3.m34267g(view, "view");
                Intrinsics3.m34267g(bVar, "<anonymous parameter 1>");
                ImageView imageView = (ImageView) aVar.m8778b(C7990f.f27797V5);
                if (imageView != null) {
                    FiltersGroupViewModel.Configuration configuration = this.f19218e;
                    imageView.setImageResource(FilterGroupExtensions.m38042d(configuration.getFilterGroup()));
                    ViewColorStrategyExtensions.m13526g(imageView, configuration.getColorStrategy());
                }
                TextView textView = (TextView) aVar.m8778b(C7990f.f28133z9);
                if (textView != null) {
                    textView.setText(FilterGroupExtensions.m38041c(this.f19218e.getFilterGroup()));
                }
                TextView textView2 = (TextView) aVar.m8778b(C7990f.f27990m9);
                if (textView2 != null) {
                    textView2.setText(FilterGroupExtensions.m38040b(this.f19218e.getFilterGroup()));
                }
                View viewM8778b = aVar.m8778b(C7990f.f27993n1);
                if (viewM8778b != null) {
                    final FiltersGroupFragment filtersGroupFragment = this.f19219i;
                    viewM8778b.setOnClickListener(new View.OnClickListener() { // from class: X1.k
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            FiltersGroupFragment.C5451d.a.m19734c(filtersGroupFragment, view2);
                        }
                    });
                }
            }

            @Override // p488t7.InterfaceC10191o
            public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, View view, RecyclerAdapter.b bVar) {
                m19735b(aVar, view, bVar);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$d$b */
        /* JADX INFO: compiled from: FiltersGroupFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment$d;", "Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment$d;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<C5451d, Boolean> {

            /* JADX INFO: renamed from: e */
            public static final b f19220e = new b();

            public b() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C5451d it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.TRUE;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$d$c */
        /* JADX INFO: compiled from: FiltersGroupFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment$d;", "Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment$d;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class c extends Lambda implements Function1<C5451d, Boolean> {

            /* JADX INFO: renamed from: e */
            public static final c f19221e = new c();

            public c() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C5451d it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.TRUE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5451d(FiltersGroupFragment filtersGroupFragment, FiltersGroupViewModel.Configuration configuration) {
            super(C7991g.f28452w3, new a(configuration, filtersGroupFragment), null, b.f19220e, c.f19221e, false, 36, null);
            Intrinsics3.m34267g(configuration, "configuration");
            this.f19217g = filtersGroupFragment;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$e */
    /* JADX INFO: compiled from: FiltersGroupFragment.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment$e;", "LN4/S;", "<init>", "()V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class C5452e extends AbstractC1350S<C5452e> {

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$e$a */
        /* JADX INFO: compiled from: FiltersGroupFragment.kt */
        @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"LN4/e0$a;", "LN4/e0;", "Landroid/view/View;", "<anonymous parameter 0>", "LN4/P$b;", "LN4/P;", "<anonymous parameter 1>", "Le7/E;", "a", "(LN4/e0$a;Landroid/view/View;LN4/P$b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10191o<UniversalViewHolder.a, View, RecyclerAdapter.b, Unit> {

            /* JADX INFO: renamed from: e */
            public static final a f19222e = new a();

            public a() {
                super(3);
            }

            /* JADX INFO: renamed from: a */
            public final void m19738a(UniversalViewHolder.a aVar, View view, RecyclerAdapter.b bVar) {
                Intrinsics3.m34267g(aVar, "$this$null");
                Intrinsics3.m34267g(view, "<anonymous parameter 0>");
                Intrinsics3.m34267g(bVar, "<anonymous parameter 1>");
            }

            @Override // p488t7.InterfaceC10191o
            public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, View view, RecyclerAdapter.b bVar) {
                m19738a(aVar, view, bVar);
                return Unit.f31232a;
            }
        }

        public C5452e() {
            super(C7991g.f28459x3, a.f19222e, null, null, null, false, 60, null);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$f */
    /* JADX INFO: compiled from: FiltersGroupFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "url", "LD/a;", "a", "(Ljava/lang/String;)LD/a;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5453f extends Lambda implements Function1<String, FilterInfo> {
        public C5453f() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final FilterInfo invoke(String url) {
            Intrinsics3.m34267g(url, "url");
            return FiltersGroupFragment.this.m19714U(url);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$g */
    /* JADX INFO: compiled from: FiltersGroupFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m34209d2 = {"LD/a;", "filterInfo", "", "trusted", "Le7/E;", "a", "(LD/a;Z)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5454g extends Lambda implements Function2<FilterInfo, Boolean, Unit> {
        public C5454g() {
            super(2);
        }

        /* JADX INFO: renamed from: a */
        public final void m19740a(FilterInfo filterInfo, boolean z9) {
            Intrinsics3.m34267g(filterInfo, "filterInfo");
            FiltersGroupFragment.this.m19712S().m6224f(filterInfo, z9);
        }

        @Override // p568kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ Unit mo40893invoke(FilterInfo filterInfo, Boolean bool) {
            m19740a(filterInfo, bool.booleanValue());
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$h */
    /* JADX INFO: compiled from: FiltersGroupFragment.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class C5455h extends FunctionReferenceImpl implements Function1<AddCustomFilterEvent, Unit> {
        public C5455h(Object obj) {
            super(1, obj, FiltersGroupFragment.class, "onAddCustomFilterEvent", "onAddCustomFilterEvent(Lcom/adguard/android/ui/fragment/preferences/filters/AddCustomFilterEvent;)V", 0);
        }

        /* JADX INFO: renamed from: b */
        public final void m19741b(AddCustomFilterEvent p10) {
            Intrinsics3.m34267g(p10, "p0");
            ((FiltersGroupFragment) this.receiver).m19713T(p10);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(AddCustomFilterEvent addCustomFilterEvent) {
            m19741b(addCustomFilterEvent);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$i */
    /* JADX INFO: compiled from: FiltersGroupFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"LC5/b;", "LI2/z$a;", "it", "Le7/E;", "a", "(LC5/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5456i extends Lambda implements Function1<OptionalHolder<FiltersGroupViewModel.Configuration>, Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ View f19226i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ RecyclerView f19227j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ FilterGroup f19228k;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$i$a */
        /* JADX INFO: compiled from: FiltersGroupFragment.kt */
        @Metadata(m34208d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
        public static final class a extends Lambda implements InterfaceC10177a<Boolean> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ FiltersGroupFragment f19229e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ FilterGroup f19230i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ OptionalHolder<FiltersGroupViewModel.Configuration> f19231j;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(FiltersGroupFragment filtersGroupFragment, FilterGroup filterGroup, OptionalHolder<FiltersGroupViewModel.Configuration> optionalHolder) {
                super(0);
                this.f19229e = filtersGroupFragment;
                this.f19230i = filterGroup;
                this.f19231j = optionalHolder;
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // p488t7.InterfaceC10177a
            public final Boolean invoke() {
                FiltersGroupViewModel.Configuration configurationM1363a;
                return Boolean.valueOf((!this.f19229e.m19703Q(this.f19230i) || (configurationM1363a = this.f19231j.m1363a()) == null || configurationM1363a.getFullFunctionalityAvailable()) ? false : true);
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$i$b */
        /* JADX INFO: compiled from: FiltersGroupFragment.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements InterfaceC10177a<Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ FiltersGroupFragment f19232e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ FilterGroup f19233i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(FiltersGroupFragment filtersGroupFragment, FilterGroup filterGroup) {
                super(0);
                this.f19232e = filtersGroupFragment;
                this.f19233i = filterGroup;
            }

            @Override // p488t7.InterfaceC10177a
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f31232a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                this.f19232e.m19712S().m6242x(this.f19233i);
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$i$c */
        /* JADX INFO: compiled from: FiltersGroupFragment.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class c extends Lambda implements InterfaceC10177a<Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ FiltersGroupFragment f19234e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(FiltersGroupFragment filtersGroupFragment) {
                super(0);
                this.f19234e = filtersGroupFragment;
            }

            @Override // p488t7.InterfaceC10177a
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f31232a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                NavigationFragment.m14042t(this.f19234e, new int[]{C7990f.f27964k5}, C7990f.f28107x5, null, 4, null);
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$i$d */
        /* JADX INFO: compiled from: FiltersGroupFragment.kt */
        @Metadata(m34208d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
        public static final class d extends Lambda implements InterfaceC10177a<Boolean> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ InterfaceC10177a<Boolean> f19235e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ OptionalHolder<FiltersGroupViewModel.Configuration> f19236i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ FilterGroup f19237j;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public d(InterfaceC10177a<Boolean> interfaceC10177a, OptionalHolder<FiltersGroupViewModel.Configuration> optionalHolder, FilterGroup filterGroup) {
                super(0);
                this.f19235e = interfaceC10177a;
                this.f19236i = optionalHolder;
                this.f19237j = filterGroup;
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // p488t7.InterfaceC10177a
            public final Boolean invoke() {
                FiltersGroupViewModel.Configuration configurationM1363a;
                return Boolean.valueOf((this.f19235e.invoke().booleanValue() || (configurationM1363a = this.f19236i.m1363a()) == null || configurationM1363a.getTrackingProtectionEnabled() || !FilteringManager.INSTANCE.m16600g().contains(this.f19237j)) ? false : true);
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$i$e */
        /* JADX INFO: compiled from: FiltersGroupFragment.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class e extends Lambda implements InterfaceC10177a<Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ FiltersGroupFragment f19238e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public e(FiltersGroupFragment filtersGroupFragment) {
                super(0);
                this.f19238e = filtersGroupFragment;
            }

            @Override // p488t7.InterfaceC10177a
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f31232a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                Navigation2.m29032x(Navigation2.f32346a, this.f19238e.getContext(), PromoActivity.class, null, null, null, 0, 60, null);
                this.f19238e.m19712S().m7880a(EventName2.PurchaseClick, EventRefererPage.FullVersionRequiredToastNotification);
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$i$f */
        /* JADX INFO: compiled from: FiltersGroupFragment.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class f extends Lambda implements InterfaceC10177a<Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ FiltersGroupFragment f19239e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public f(FiltersGroupFragment filtersGroupFragment) {
                super(0);
                this.f19239e = filtersGroupFragment;
            }

            @Override // p488t7.InterfaceC10177a
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f31232a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                Navigation2.m29032x(Navigation2.f32346a, this.f19239e.getContext(), PromoActivity.class, null, null, null, 0, 60, null);
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$i$g */
        /* JADX INFO: compiled from: FiltersGroupFragment.kt */
        @Metadata(m34208d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
        public static final class g extends Lambda implements InterfaceC10177a<Boolean> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ InterfaceC10177a<Boolean> f19240e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ FilterGroup f19241i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public g(InterfaceC10177a<Boolean> interfaceC10177a, FilterGroup filterGroup) {
                super(0);
                this.f19240e = interfaceC10177a;
                this.f19241i = filterGroup;
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // p488t7.InterfaceC10177a
            public final Boolean invoke() {
                return Boolean.valueOf(this.f19240e.invoke().booleanValue() && FilteringManager.INSTANCE.m16599f().contains(this.f19241i));
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$i$h */
        /* JADX INFO: compiled from: FiltersGroupFragment.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class h extends Lambda implements InterfaceC10177a<Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ FilterGroup f19242e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ FiltersGroupFragment f19243i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public h(FilterGroup filterGroup, FiltersGroupFragment filtersGroupFragment) {
                super(0);
                this.f19242e = filterGroup;
                this.f19243i = filtersGroupFragment;
            }

            @Override // p488t7.InterfaceC10177a
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f31232a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                if (this.f19242e == FilterGroup.Custom) {
                    this.f19243i.m19712S().m7881b(EventRefererPage.FullVersionRequiredToastNotification, null);
                }
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$i$i */
        /* JADX INFO: compiled from: FiltersGroupFragment.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class i extends Lambda implements InterfaceC10177a<Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ FiltersGroupFragment f19244e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ FilterGroup f19245i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public i(FiltersGroupFragment filtersGroupFragment, FilterGroup filterGroup) {
                super(0);
                this.f19244e = filtersGroupFragment;
                this.f19245i = filterGroup;
            }

            @Override // p488t7.InterfaceC10177a
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f31232a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                this.f19244e.m19712S().m6241w(this.f19245i);
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$i$j */
        /* JADX INFO: compiled from: FiltersGroupFragment.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class j extends Lambda implements InterfaceC10177a<Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ FiltersGroupFragment f19246e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public j(FiltersGroupFragment filtersGroupFragment) {
                super(0);
                this.f19246e = filtersGroupFragment;
            }

            @Override // p488t7.InterfaceC10177a
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f31232a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                NavigationFragment.m14042t(this.f19246e, new int[]{C7990f.f27964k5, C7990f.f27863b4}, C7990f.f27997n5, null, 4, null);
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$i$k */
        /* JADX INFO: compiled from: FiltersGroupFragment.kt */
        @Metadata(m34208d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
        public static final class k extends Lambda implements InterfaceC10177a<Boolean> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ InterfaceC10177a<Boolean> f19247e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ OptionalHolder<FiltersGroupViewModel.Configuration> f19248i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ FilterGroup f19249j;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public k(InterfaceC10177a<Boolean> interfaceC10177a, OptionalHolder<FiltersGroupViewModel.Configuration> optionalHolder, FilterGroup filterGroup) {
                super(0);
                this.f19247e = interfaceC10177a;
                this.f19248i = optionalHolder;
                this.f19249j = filterGroup;
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // p488t7.InterfaceC10177a
            public final Boolean invoke() {
                FiltersGroupViewModel.Configuration configurationM1363a;
                return Boolean.valueOf((this.f19247e.invoke().booleanValue() || (configurationM1363a = this.f19248i.m1363a()) == null || configurationM1363a.getLanguageSpecificAdBlockingEnabled() || this.f19249j != FilterGroup.Language) ? false : true);
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$i$l */
        /* JADX INFO: compiled from: FiltersGroupFragment.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class l extends Lambda implements InterfaceC10177a<Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ FiltersGroupFragment f19250e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ FilterGroup f19251i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public l(FiltersGroupFragment filtersGroupFragment, FilterGroup filterGroup) {
                super(0);
                this.f19250e = filtersGroupFragment;
                this.f19251i = filterGroup;
            }

            @Override // p488t7.InterfaceC10177a
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f31232a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                this.f19250e.m19712S().m6237s(this.f19251i);
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$i$m */
        /* JADX INFO: compiled from: FiltersGroupFragment.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class m extends Lambda implements InterfaceC10177a<Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ FiltersGroupFragment f19252e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public m(FiltersGroupFragment filtersGroupFragment) {
                super(0);
                this.f19252e = filtersGroupFragment;
            }

            @Override // p488t7.InterfaceC10177a
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f31232a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                NavigationFragment.m14042t(this.f19252e, new int[]{C7990f.f27964k5}, C7990f.f27863b4, null, 4, null);
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$i$n */
        /* JADX INFO: compiled from: FiltersGroupFragment.kt */
        @Metadata(m34208d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
        public static final class n extends Lambda implements InterfaceC10177a<Boolean> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ InterfaceC10177a<Boolean> f19253e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ OptionalHolder<FiltersGroupViewModel.Configuration> f19254i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ FilterGroup f19255j;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public n(InterfaceC10177a<Boolean> interfaceC10177a, OptionalHolder<FiltersGroupViewModel.Configuration> optionalHolder, FilterGroup filterGroup) {
                super(0);
                this.f19253e = interfaceC10177a;
                this.f19254i = optionalHolder;
                this.f19255j = filterGroup;
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // p488t7.InterfaceC10177a
            public final Boolean invoke() {
                FiltersGroupViewModel.Configuration configurationM1363a;
                return Boolean.valueOf((this.f19253e.invoke().booleanValue() || (configurationM1363a = this.f19254i.m1363a()) == null || configurationM1363a.getAdBlockingEnabled() || !FilteringManager.INSTANCE.m16594a().contains(this.f19255j)) ? false : true);
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$i$o */
        /* JADX INFO: compiled from: FiltersGroupFragment.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class o extends Lambda implements InterfaceC10177a<Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ FiltersGroupFragment f19256e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ FilterGroup f19257i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public o(FiltersGroupFragment filtersGroupFragment, FilterGroup filterGroup) {
                super(0);
                this.f19256e = filtersGroupFragment;
                this.f19257i = filterGroup;
            }

            @Override // p488t7.InterfaceC10177a
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f31232a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                this.f19256e.m19712S().m6238t(this.f19257i);
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$i$p */
        /* JADX INFO: compiled from: FiltersGroupFragment.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class p extends Lambda implements InterfaceC10177a<Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ FiltersGroupFragment f19258e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public p(FiltersGroupFragment filtersGroupFragment) {
                super(0);
                this.f19258e = filtersGroupFragment;
            }

            @Override // p488t7.InterfaceC10177a
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f31232a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                NavigationFragment.m14042t(this.f19258e, new int[]{C7990f.f27964k5}, C7990f.f27930h4, null, 4, null);
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$i$q */
        /* JADX INFO: compiled from: FiltersGroupFragment.kt */
        @Metadata(m34208d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
        public static final class q extends Lambda implements InterfaceC10177a<Boolean> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ InterfaceC10177a<Boolean> f19259e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ OptionalHolder<FiltersGroupViewModel.Configuration> f19260i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ FilterGroup f19261j;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public q(InterfaceC10177a<Boolean> interfaceC10177a, OptionalHolder<FiltersGroupViewModel.Configuration> optionalHolder, FilterGroup filterGroup) {
                super(0);
                this.f19259e = interfaceC10177a;
                this.f19260i = optionalHolder;
                this.f19261j = filterGroup;
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // p488t7.InterfaceC10177a
            public final Boolean invoke() {
                FiltersGroupViewModel.Configuration configurationM1363a;
                return Boolean.valueOf((this.f19259e.invoke().booleanValue() || (configurationM1363a = this.f19260i.m1363a()) == null || configurationM1363a.getAnnoyancesBlockingEnabled() || !FilteringManager.INSTANCE.m16596c().contains(this.f19261j)) ? false : true);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5456i(View view, RecyclerView recyclerView, FilterGroup filterGroup) {
            super(1);
            this.f19226i = view;
            this.f19227j = recyclerView;
            this.f19228k = filterGroup;
        }

        /* JADX INFO: renamed from: a */
        public final void m19742a(OptionalHolder<FiltersGroupViewModel.Configuration> it) {
            int i10;
            Spanned spannedFromHtml;
            Intrinsics3.m34267g(it, "it");
            RecyclerAssistant recyclerAssistant = FiltersGroupFragment.this.recyclerAssistant;
            if (recyclerAssistant != null) {
                recyclerAssistant.m8658a();
                return;
            }
            a aVar = new a(FiltersGroupFragment.this, this.f19228k, it);
            Context context = this.f19226i.getContext();
            Intrinsics3.m34266f(context, "getContext(...)");
            int i11 = C7996l.f29942h7;
            TransitiveWarningBundle transitiveWarningBundle = new TransitiveWarningBundle((CharSequence) (i11 == 0 ? null : HtmlCompat.fromHtml(context.getString(i11, Arrays.copyOf(new Object[0], 0)), 63)), this.f19226i.getContext().getText(C7996l.f29727c7), (InterfaceC10177a) new i(FiltersGroupFragment.this, this.f19228k), (InterfaceC10177a) new j(FiltersGroupFragment.this), (InterfaceC10177a) new k(aVar, it, this.f19228k), (InterfaceC10177a) null, (InterfaceC10177a) null, 0, true, 0, 736, (DefaultConstructorMarker) null);
            Context context2 = this.f19226i.getContext();
            Intrinsics3.m34266f(context2, "getContext(...)");
            int i12 = C7996l.f29813e7;
            Object[] objArr = new Object[0];
            if (i12 == 0) {
                spannedFromHtml = null;
                i10 = 63;
            } else {
                String string = context2.getString(i12, Arrays.copyOf(objArr, 0));
                i10 = 63;
                spannedFromHtml = HtmlCompat.fromHtml(string, 63);
            }
            TransitiveWarningBundle transitiveWarningBundle2 = new TransitiveWarningBundle((CharSequence) spannedFromHtml, this.f19226i.getContext().getText(C7996l.f29727c7), (InterfaceC10177a) new l(FiltersGroupFragment.this, this.f19228k), (InterfaceC10177a) new m(FiltersGroupFragment.this), (InterfaceC10177a) new n(aVar, it, this.f19228k), (InterfaceC10177a) null, (InterfaceC10177a) null, 0, true, 0, 736, (DefaultConstructorMarker) null);
            Context context3 = this.f19226i.getContext();
            Intrinsics3.m34266f(context3, "getContext(...)");
            int i13 = C7996l.f29856f7;
            TransitiveWarningBundle transitiveWarningBundle3 = new TransitiveWarningBundle((CharSequence) (i13 == 0 ? null : HtmlCompat.fromHtml(context3.getString(i13, Arrays.copyOf(new Object[0], 0)), i10)), this.f19226i.getContext().getText(C7996l.f29727c7), (InterfaceC10177a) new o(FiltersGroupFragment.this, this.f19228k), (InterfaceC10177a) new p(FiltersGroupFragment.this), (InterfaceC10177a) new q(aVar, it, this.f19228k), (InterfaceC10177a) null, (InterfaceC10177a) null, 0, true, 0, 736, (DefaultConstructorMarker) null);
            Context context4 = this.f19226i.getContext();
            Intrinsics3.m34266f(context4, "getContext(...)");
            int i14 = C7996l.f29985i7;
            TransitiveWarningBundle transitiveWarningBundle4 = new TransitiveWarningBundle((CharSequence) (i14 == 0 ? null : HtmlCompat.fromHtml(context4.getString(i14, Arrays.copyOf(new Object[0], 0)), i10)), this.f19226i.getContext().getText(C7996l.f29727c7), (InterfaceC10177a) new b(FiltersGroupFragment.this, this.f19228k), (InterfaceC10177a) new c(FiltersGroupFragment.this), (InterfaceC10177a) new d(aVar, it, this.f19228k), (InterfaceC10177a) null, (InterfaceC10177a) null, 0, true, 0, 736, (DefaultConstructorMarker) null);
            Context context5 = this.f19226i.getContext();
            Intrinsics3.m34266f(context5, "getContext(...)");
            int i15 = C7996l.f29899g7;
            FiltersGroupFragment.this.transitiveWarningHandler = new TransitiveWarningHandler(this.f19226i, Collections4.m28627p(transitiveWarningBundle, transitiveWarningBundle2, transitiveWarningBundle3, transitiveWarningBundle4, new TransitiveWarningBundle((CharSequence) (i15 != 0 ? HtmlCompat.fromHtml(context5.getString(i15, Arrays.copyOf(new Object[0], 0)), i10) : null), this.f19226i.getContext().getText(C7996l.f29770d7), (InterfaceC10177a) new e(FiltersGroupFragment.this), (InterfaceC10177a) new f(FiltersGroupFragment.this), (InterfaceC10177a) new g(aVar, this.f19228k), (InterfaceC10177a) null, (InterfaceC10177a) new h(this.f19228k, FiltersGroupFragment.this), 0, true, 0, 672, (DefaultConstructorMarker) null)));
            FiltersGroupFragment filtersGroupFragment = FiltersGroupFragment.this;
            RecyclerView recyclerView = this.f19227j;
            Intrinsics3.m34266f(recyclerView, "$recyclerView");
            filtersGroupFragment.recyclerAssistant = filtersGroupFragment.m19705V(recyclerView, it);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(OptionalHolder<FiltersGroupViewModel.Configuration> optionalHolder) {
            m19742a(optionalHolder);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$j */
    /* JADX INFO: compiled from: FiltersGroupFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"LI2/z$b;", "kotlin.jvm.PlatformType", "it", "Le7/E;", "a", "(LI2/z$b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5457j extends Lambda implements Function1<FiltersGroupViewModel.b, Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ RecyclerView f19263i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ FilterGroup f19264j;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$j$a */
        /* JADX INFO: compiled from: FiltersGroupFragment.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10177a<Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ FiltersGroupFragment f19265e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ FiltersGroupViewModel.b f19266i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ FilterGroup f19267j;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(FiltersGroupFragment filtersGroupFragment, FiltersGroupViewModel.b bVar, FilterGroup filterGroup) {
                super(0);
                this.f19265e = filtersGroupFragment;
                this.f19266i = bVar;
                this.f19267j = filterGroup;
            }

            @Override // p488t7.InterfaceC10177a
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f31232a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                FiltersGroupViewModel filtersGroupViewModelM19712S = this.f19265e.m19712S();
                List<FilterWithMeta> listM6251a = this.f19266i.m6251a();
                ArrayList arrayList = new ArrayList(Iterables2.m28635x(listM6251a, 10));
                Iterator<T> it = listM6251a.iterator();
                while (it.hasNext()) {
                    arrayList.add(Integer.valueOf(((FilterWithMeta) it.next()).m37226b()));
                }
                filtersGroupViewModelM19712S.m6239u(arrayList);
                List<FilterWithMeta> listM6251a2 = this.f19266i.m6251a();
                FiltersGroupFragment filtersGroupFragment = this.f19265e;
                FilterGroup filterGroup = this.f19267j;
                Iterator<T> it2 = listM6251a2.iterator();
                while (it2.hasNext()) {
                    filtersGroupFragment.m19712S().m6240v(filterGroup, (FilterWithMeta) it2.next(), true);
                }
                FiltersGroupViewModel.b bVar = this.f19266i;
                if (bVar instanceof FiltersGroupViewModel.b.a) {
                    this.f19265e.m19712S().m6238t(this.f19267j);
                } else {
                    boolean z9 = bVar instanceof FiltersGroupViewModel.b.C10928b;
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5457j(RecyclerView recyclerView, FilterGroup filterGroup) {
            super(1);
            this.f19263i = recyclerView;
            this.f19264j = filterGroup;
        }

        /* JADX INFO: renamed from: a */
        public final void m19743a(FiltersGroupViewModel.b bVar) {
            FiltersGroupFragment filtersGroupFragment = FiltersGroupFragment.this;
            C0280c c0280c = new C0280c(filtersGroupFragment.getActivity());
            List<FilterWithMeta> listM6251a = bVar.m6251a();
            String strMo1652i = FiltersGroupFragment.this.m19700N().mo1652i();
            LocalizationManager localizationManagerM19702P = FiltersGroupFragment.this.m19702P();
            RecyclerView recyclerView = this.f19263i;
            Intrinsics3.m34266f(recyclerView, "$recyclerView");
            RelatedToAnnoyanceFiltersConsentExtensions4.m38293e(filtersGroupFragment, c0280c, listM6251a, strMo1652i, localizationManagerM19702P, recyclerView, (64 & 32) != 0 ? RelatedToAnnoyanceFiltersConsentExtensions4.a.f40148e : null, (64 & 64) != 0 ? RelatedToAnnoyanceFiltersConsentExtensions4.b.f40149e : null, new a(FiltersGroupFragment.this, bVar, this.f19264j));
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(FiltersGroupViewModel.b bVar) {
            m19743a(bVar);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$k */
    /* JADX INFO: compiled from: FiltersGroupFragment.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5458k extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ String f19269i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5458k(String str) {
            super(0);
            this.f19269i = str;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            FiltersGroupFragment.this.m19712S().m6234p(this.f19269i);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$l */
    /* JADX INFO: compiled from: FiltersGroupFragment.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class C5459l implements Observer, FunctionAdapter {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Function1 f19270a;

        public C5459l(Function1 function) {
            Intrinsics3.m34267g(function, "function");
            this.f19270a = function;
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof Observer) && (obj instanceof FunctionAdapter)) {
                return Intrinsics3.m34262b(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // p568kotlin.jvm.internal.FunctionAdapter
        public final Function<?> getFunctionDelegate() {
            return this.f19270a;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        @Override // androidx.p562lifecycle.Observer
        public final /* synthetic */ void onChanged(Object obj) {
            this.f19270a.invoke(obj);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$m */
    /* JADX INFO: compiled from: FiltersGroupFragment.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LN4/J;", "Le7/E;", "a", "(LN4/J;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5460m extends Lambda implements Function1<LinearRecyclerPackager, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ OptionalHolder<FiltersGroupViewModel.Configuration> f19271e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ FiltersGroupFragment f19272i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ RecyclerView f19273j;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$m$a */
        /* JADX INFO: compiled from: FiltersGroupFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002*\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "LN4/S;", "Le7/E;", "invoke", "(Ljava/util/List;)V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<List<AbstractC1350S<?>>, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ OptionalHolder<FiltersGroupViewModel.Configuration> f19274e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ FiltersGroupFragment f19275i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(OptionalHolder<FiltersGroupViewModel.Configuration> optionalHolder, FiltersGroupFragment filtersGroupFragment) {
                super(1);
                this.f19274e = optionalHolder;
                this.f19275i = filtersGroupFragment;
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(List<AbstractC1350S<?>> list) {
                invoke2(list);
                return Unit.f31232a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(List<AbstractC1350S<?>> entities) {
                Intrinsics3.m34267g(entities, "$this$entities");
                FiltersGroupViewModel.Configuration configurationM1363a = this.f19274e.m1363a();
                if (configurationM1363a == null) {
                    return;
                }
                TransitiveWarningHandler transitiveWarningHandler = this.f19275i.transitiveWarningHandler;
                if (transitiveWarningHandler != null) {
                    transitiveWarningHandler.m105c();
                }
                entities.add(new C5451d(this.f19275i, configurationM1363a));
                if (configurationM1363a.getFilterGroup() == FilterGroup.Custom) {
                    entities.add(this.f19275i.new C5448a(C7996l.f29599Z6, configurationM1363a.getFullFunctionalityAvailable()));
                }
                List<FilterWithMeta> listM6247e = configurationM1363a.m6247e();
                FiltersGroupFragment filtersGroupFragment = this.f19275i;
                ArrayList arrayList = new ArrayList(Iterables2.m28635x(listM6247e, 10));
                Iterator<T> it = listM6247e.iterator();
                while (it.hasNext()) {
                    arrayList.add(new C5450c(filtersGroupFragment, (FilterWithMeta) it.next(), configurationM1363a.getFullFunctionalityAvailable(), configurationM1363a.getColorStrategy()));
                }
                entities.addAll(arrayList);
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$m$b */
        /* JADX INFO: compiled from: FiltersGroupFragment.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LN4/H;", "Le7/E;", "a", "(LN4/H;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<DividerHandlers, Unit> {

            /* JADX INFO: renamed from: e */
            public static final b f19276e = new b();

            public b() {
                super(1);
            }

            /* JADX INFO: renamed from: a */
            public final void m19745a(DividerHandlers divider) {
                Intrinsics3.m34267g(divider, "$this$divider");
                divider.m8577d().m8766g(CollectionsJVM.m28616e(Reflection.m34216b(C5451d.class)));
                divider.getHideBetweenTypes().m8759g(CollectionsJVM.m28616e(Tuples3.m27680a(Reflection.m34216b(C5448a.class), Reflection.m34216b(C5452e.class))));
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(DividerHandlers dividerHandlers) {
                m19745a(dividerHandlers);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$m$c */
        /* JADX INFO: compiled from: FiltersGroupFragment.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LN4/L;", "Le7/E;", "a", "(LN4/L;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class c extends Lambda implements Function1<PlaceholderHandler, Unit> {

            /* JADX INFO: renamed from: e */
            public static final c f19277e = new c();

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$m$c$a */
            /* JADX INFO: compiled from: FiltersGroupFragment.kt */
            @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\u0010\u0010\u0002\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"", "LN4/S;", "list", "", "a", "(Ljava/util/List;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class a extends Lambda implements Function1<List<? extends AbstractC1350S<?>>, Boolean> {

                /* JADX INFO: renamed from: e */
                public static final a f19278e = new a();

                public a() {
                    super(1);
                }

                @Override // p568kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final Boolean invoke(List<? extends AbstractC1350S<?>> list) {
                    Intrinsics3.m34267g(list, "list");
                    boolean z9 = false;
                    if (list.size() == 2 && (_Collections.m28217o0(list, 0) instanceof C5451d) && (_Collections.m28217o0(list, 1) instanceof C5448a)) {
                        z9 = true;
                    }
                    return Boolean.valueOf(z9);
                }
            }

            public c() {
                super(1);
            }

            /* JADX INFO: renamed from: a */
            public final void m19746a(PlaceholderHandler placeholder) {
                Intrinsics3.m34267g(placeholder, "$this$placeholder");
                placeholder.m8589c(a.f19278e);
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(PlaceholderHandler placeholderHandler) {
                m19746a(placeholderHandler);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$m$d */
        /* JADX INFO: compiled from: FiltersGroupFragment.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LN4/b0;", "Le7/E;", "a", "(LN4/b0;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class d extends Lambda implements Function1<SwipeHandlerGroups, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ RecyclerView f19279e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ FiltersGroupFragment f19280i;

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$m$d$a */
            /* JADX INFO: compiled from: FiltersGroupFragment.kt */
            @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LN4/d0;", "Le7/E;", "a", "(LN4/d0;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class a extends Lambda implements Function1<SwipeHandlers5, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ RecyclerView f19281e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ FiltersGroupFragment f19282i;

                /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$m$d$a$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: FiltersGroupFragment.kt */
                @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u0006\u0012\u0002\b\u00030\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LN4/S;", "", "a", "(LN4/S;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
                public static final class C11247a extends Lambda implements Function1<AbstractC1350S<?>, Boolean> {

                    /* JADX INFO: renamed from: e */
                    public static final C11247a f19283e = new C11247a();

                    public C11247a() {
                        super(1);
                    }

                    @Override // p568kotlin.jvm.functions.Function1
                    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                    public final Boolean invoke(AbstractC1350S<?> swipeIf) {
                        Intrinsics3.m34267g(swipeIf, "$this$swipeIf");
                        return Boolean.valueOf(swipeIf instanceof C5450c);
                    }
                }

                /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$m$d$a$b */
                /* JADX INFO: compiled from: FiltersGroupFragment.kt */
                @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u0006\u0012\u0002\b\u00030\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LN4/S;", "Le7/E;", "a", "(LN4/S;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
                public static final class b extends Lambda implements Function1<AbstractC1350S<?>, Unit> {

                    /* JADX INFO: renamed from: e */
                    public final /* synthetic */ OptionalHolder<CharSequence> f19284e;

                    /* JADX INFO: renamed from: i */
                    public final /* synthetic */ RecyclerView f19285i;

                    /* JADX INFO: renamed from: j */
                    public final /* synthetic */ FiltersGroupFragment f19286j;

                    /* JADX INFO: renamed from: k */
                    public final /* synthetic */ Ref2 f19287k;

                    /* JADX INFO: renamed from: l */
                    public final /* synthetic */ Ref4<String> f19288l;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public b(OptionalHolder<CharSequence> optionalHolder, RecyclerView recyclerView, FiltersGroupFragment filtersGroupFragment, Ref2 ref2, Ref4<String> ref4) {
                        super(1);
                        this.f19284e = optionalHolder;
                        this.f19285i = recyclerView;
                        this.f19286j = filtersGroupFragment;
                        this.f19287k = ref2;
                        this.f19288l = ref4;
                    }

                    /* JADX WARN: Type inference failed for: r10v5, types: [T, java.lang.String] */
                    /* JADX INFO: renamed from: a */
                    public final void m19751a(AbstractC1350S<?> action) {
                        Intrinsics3.m34267g(action, "$this$action");
                        C5450c c5450c = action instanceof C5450c ? (C5450c) action : null;
                        if (c5450c != null) {
                            OptionalHolder<CharSequence> optionalHolder = this.f19284e;
                            RecyclerView recyclerView = this.f19285i;
                            FiltersGroupFragment filtersGroupFragment = this.f19286j;
                            Ref2 ref2 = this.f19287k;
                            Ref4<String> ref4 = this.f19288l;
                            Context context = recyclerView.getContext();
                            Intrinsics3.m34266f(context, "getContext(...)");
                            int i10 = C7996l.f29642a7;
                            optionalHolder.m1367e(i10 != 0 ? HtmlCompat.fromHtml(context.getString(i10, Arrays.copyOf(new Object[]{filtersGroupFragment.m19712S().m6230l(c5450c.getFilterWithMeta().getFilter())}, 1)), 63) : null);
                            FilterRemovalResult filterRemovalResultM6236r = filtersGroupFragment.m19712S().m6236r(c5450c.getFilterWithMeta());
                            ref2.f36705e = filterRemovalResultM6236r.getIndex();
                            ref4.f36707e = filterRemovalResultM6236r.getFilterBody();
                        }
                    }

                    @Override // p568kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(AbstractC1350S<?> abstractC1350S) {
                        m19751a(abstractC1350S);
                        return Unit.f31232a;
                    }
                }

                /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$m$d$a$c */
                /* JADX INFO: compiled from: FiltersGroupFragment.kt */
                @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u0006\u0012\u0002\b\u00030\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LN4/S;", "Le7/E;", "a", "(LN4/S;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
                public static final class c extends Lambda implements Function1<AbstractC1350S<?>, Unit> {

                    /* JADX INFO: renamed from: e */
                    public final /* synthetic */ OptionalHolder<CharSequence> f19289e;

                    /* JADX INFO: renamed from: i */
                    public final /* synthetic */ FiltersGroupFragment f19290i;

                    /* JADX INFO: renamed from: j */
                    public final /* synthetic */ Ref2 f19291j;

                    /* JADX INFO: renamed from: k */
                    public final /* synthetic */ Ref4<String> f19292k;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public c(OptionalHolder<CharSequence> optionalHolder, FiltersGroupFragment filtersGroupFragment, Ref2 ref2, Ref4<String> ref4) {
                        super(1);
                        this.f19289e = optionalHolder;
                        this.f19290i = filtersGroupFragment;
                        this.f19291j = ref2;
                        this.f19292k = ref4;
                    }

                    /* JADX INFO: renamed from: a */
                    public final void m19752a(AbstractC1350S<?> undo) {
                        Intrinsics3.m34267g(undo, "$this$undo");
                        C5450c c5450c = undo instanceof C5450c ? (C5450c) undo : null;
                        if (c5450c != null) {
                            OptionalHolder<CharSequence> optionalHolder = this.f19289e;
                            FiltersGroupFragment filtersGroupFragment = this.f19290i;
                            Ref2 ref2 = this.f19291j;
                            Ref4<String> ref4 = this.f19292k;
                            optionalHolder.m1366d();
                            filtersGroupFragment.m19712S().m6225g(c5450c.getFilterWithMeta(), ref2.f36705e, ref4.f36707e);
                        }
                    }

                    @Override // p568kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(AbstractC1350S<?> abstractC1350S) {
                        m19752a(abstractC1350S);
                        return Unit.f31232a;
                    }
                }

                /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$m$d$a$d, reason: collision with other inner class name */
                /* JADX INFO: compiled from: FiltersGroupFragment.kt */
                @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"Landroid/content/Context;", "", "a", "(Landroid/content/Context;)Ljava/lang/CharSequence;"}, m34210k = 3, m34211mv = {1, 9, 0})
                public static final class C11248d extends Lambda implements Function1<Context, CharSequence> {

                    /* JADX INFO: renamed from: e */
                    public final /* synthetic */ OptionalHolder<CharSequence> f19293e;

                    /* JADX INFO: renamed from: i */
                    public final /* synthetic */ FiltersGroupFragment f19294i;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public C11248d(OptionalHolder<CharSequence> optionalHolder, FiltersGroupFragment filtersGroupFragment) {
                        super(1);
                        this.f19293e = optionalHolder;
                        this.f19294i = filtersGroupFragment;
                    }

                    @Override // p568kotlin.jvm.functions.Function1
                    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                    public final CharSequence invoke(Context set) {
                        Intrinsics3.m34267g(set, "$this$set");
                        CharSequence charSequenceM1363a = this.f19293e.m1363a();
                        return charSequenceM1363a == null ? FragmentExtensions.m23996e(this.f19294i, C7996l.f29685b7, new Object[0], null, 4, null) : charSequenceM1363a;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public a(RecyclerView recyclerView, FiltersGroupFragment filtersGroupFragment) {
                    super(1);
                    this.f19281e = recyclerView;
                    this.f19282i = filtersGroupFragment;
                }

                /* JADX INFO: renamed from: a */
                public final void m19749a(SwipeHandlers5 remove) {
                    Intrinsics3.m34267g(remove, "$this$remove");
                    Ref2 ref2 = new Ref2();
                    ref2.f36705e = -1;
                    Ref4 ref4 = new Ref4();
                    ref4.f36707e = "";
                    OptionalHolder optionalHolder = new OptionalHolder(null, 1, null);
                    remove.m8751i(C11247a.f19283e);
                    remove.m8743a(new b(optionalHolder, this.f19281e, this.f19282i, ref2, ref4));
                    remove.m8752j(new c(optionalHolder, this.f19282i, ref2, ref4));
                    remove.getSnackMessageText().m1367e(new C11248d(optionalHolder, this.f19282i));
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(SwipeHandlers5 swipeHandlers5) {
                    m19749a(swipeHandlers5);
                    return Unit.f31232a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public d(RecyclerView recyclerView, FiltersGroupFragment filtersGroupFragment) {
                super(1);
                this.f19279e = recyclerView;
                this.f19280i = filtersGroupFragment;
            }

            /* JADX INFO: renamed from: a */
            public final void m19748a(SwipeHandlerGroups onSwipe) {
                Intrinsics3.m34267g(onSwipe, "$this$onSwipe");
                onSwipe.m8758c(SwipeHandlers2.Both, new a(this.f19279e, this.f19280i));
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(SwipeHandlerGroups swipeHandlerGroups) {
                m19748a(swipeHandlerGroups);
                return Unit.f31232a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5460m(OptionalHolder<FiltersGroupViewModel.Configuration> optionalHolder, FiltersGroupFragment filtersGroupFragment, RecyclerView recyclerView) {
            super(1);
            this.f19271e = optionalHolder;
            this.f19272i = filtersGroupFragment;
            this.f19273j = recyclerView;
        }

        /* JADX INFO: renamed from: a */
        public final void m19744a(LinearRecyclerPackager linearRecycler) {
            Intrinsics3.m34267g(linearRecycler, "$this$linearRecycler");
            linearRecycler.m8719r(new a(this.f19271e, this.f19272i));
            linearRecycler.m8718q(b.f19276e);
            linearRecycler.m8725x(new C5452e(), c.f19277e);
            FiltersGroupViewModel.Configuration configurationM1363a = this.f19271e.m1363a();
            if ((configurationM1363a != null ? configurationM1363a.getFilterGroup() : null) == FilterGroup.Custom) {
                linearRecycler.m8723v(new d(this.f19273j, this.f19272i));
            }
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(LinearRecyclerPackager linearRecyclerPackager) {
            m19744a(linearRecyclerPackager);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$n */
    /* JADX INFO: compiled from: FiltersGroupFragment.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LC4/h;", "Le7/E;", "c", "(LC4/h;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5461n extends Lambda implements Function1<SceneDialogPackager2, Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ String f19296i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ Function1<String, FilterInfo> f19297j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ Function2<FilterInfo, Boolean, Unit> f19298k;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$n$a */
        /* JADX INFO: compiled from: FiltersGroupFragment.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LF4/d;", "Le7/E;", "a", "(LF4/d;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<SceneStartPackager, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ FiltersGroupFragment f19299e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ int f19300i;

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$n$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: FiltersGroupFragment.kt */
            @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Landroid/view/View;", "it", "", "a", "(Landroid/view/View;)Ljava/lang/Integer;"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class C11249a extends Lambda implements Function1<View, Integer> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ FiltersGroupFragment f19301e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ int f19302i;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C11249a(FiltersGroupFragment filtersGroupFragment, int i10) {
                    super(1);
                    this.f19301e = filtersGroupFragment;
                    this.f19302i = i10;
                }

                @Override // p568kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final Integer invoke(View it) {
                    Intrinsics3.m34267g(it, "it");
                    if (this.f19301e.m19712S().m6235q()) {
                        return Integer.valueOf(this.f19302i);
                    }
                    Navigation2.m29032x(Navigation2.f32346a, this.f19301e.getContext(), PromoActivity.class, null, null, null, 0, 60, null);
                    return null;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(FiltersGroupFragment filtersGroupFragment, int i10) {
                super(1);
                this.f19299e = filtersGroupFragment;
                this.f19300i = i10;
            }

            /* JADX INFO: renamed from: a */
            public final void m19759a(SceneStartPackager onStart) {
                Intrinsics3.m34267g(onStart, "$this$onStart");
                onStart.m3176c(true);
                onStart.m3175b(new C11249a(this.f19299e, this.f19300i));
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(SceneStartPackager sceneStartPackager) {
                m19759a(sceneStartPackager);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$n$b */
        /* JADX INFO: compiled from: FiltersGroupFragment.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LF4/c;", "Le7/E;", "a", "(LF4/c;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<DefaultActPackager, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ FiltersGroupFragment f19303e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ Ref4<Function1<Uri, Unit>> f19304i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ String f19305j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ Ref4<FilterInfo> f19306k;

            /* JADX INFO: renamed from: l */
            public final /* synthetic */ Function1<String, FilterInfo> f19307l;

            /* JADX INFO: renamed from: m */
            public final /* synthetic */ int f19308m;

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$n$b$a */
            /* JADX INFO: compiled from: FiltersGroupFragment.kt */
            @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"LC4/e;", "Ly4/p;", "Le7/E;", "a", "(LC4/e;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class a extends Lambda implements Function1<MessageViewPackager<SceneDialog>, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ FiltersGroupFragment f19309e;

                /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$n$b$a$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: FiltersGroupFragment.kt */
                @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"Landroid/content/Context;", "", "a", "(Landroid/content/Context;)Ljava/lang/CharSequence;"}, m34210k = 3, m34211mv = {1, 9, 0})
                public static final class C11250a extends Lambda implements Function1<Context, CharSequence> {

                    /* JADX INFO: renamed from: e */
                    public final /* synthetic */ FiltersGroupFragment f19310e;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public C11250a(FiltersGroupFragment filtersGroupFragment) {
                        super(1);
                        this.f19310e = filtersGroupFragment;
                    }

                    @Override // p568kotlin.jvm.functions.Function1
                    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                    public final CharSequence invoke(Context context) {
                        Intrinsics3.m34267g(context, "$this$null");
                        int i10 = C7996l.f29857f8;
                        Spanned spannedFromHtml = i10 == 0 ? null : HtmlCompat.fromHtml(context.getString(i10, Arrays.copyOf(new Object[]{this.f19310e.m19700N().mo1632V("add_custom_filter_dialog")}, 1)), 63);
                        return spannedFromHtml == null ? "" : spannedFromHtml;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public a(FiltersGroupFragment filtersGroupFragment) {
                    super(1);
                    this.f19309e = filtersGroupFragment;
                }

                /* JADX INFO: renamed from: a */
                public final void m19762a(MessageViewPackager<SceneDialog> invoke) {
                    Intrinsics3.m34267g(invoke, "$this$invoke");
                    invoke.getText().m29806j(new C11250a(this.f19309e));
                    invoke.m1313h(true);
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(MessageViewPackager<SceneDialog> messageViewPackager) {
                    m19762a(messageViewPackager);
                    return Unit.f31232a;
                }
            }

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$n$b$b, reason: collision with other inner class name */
            /* JADX INFO: compiled from: FiltersGroupFragment.kt */
            @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LE4/e;", "Le7/E;", "b", "(LE4/e;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class C11251b extends Lambda implements Function1<ActViewConfiguration2, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ Ref4<ConstructLEIT> f19311e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ Ref4<Function1<Uri, Unit>> f19312i;

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ String f19313j;

                /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$n$b$b$a */
                /* JADX INFO: compiled from: FiltersGroupFragment.kt */
                @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Landroid/net/Uri;", "it", "Le7/E;", "a", "(Landroid/net/Uri;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
                public static final class a extends Lambda implements Function1<Uri, Unit> {

                    /* JADX INFO: renamed from: e */
                    public final /* synthetic */ ConstructLEIT f19314e;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public a(ConstructLEIT constructLEIT) {
                        super(1);
                        this.f19314e = constructLEIT;
                    }

                    /* JADX INFO: renamed from: a */
                    public final void m19767a(Uri uri) {
                        String string;
                        if (uri == null || (string = uri.toString()) == null) {
                            return;
                        }
                        this.f19314e.setText(string);
                    }

                    @Override // p568kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(Uri uri) {
                        m19767a(uri);
                        return Unit.f31232a;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C11251b(Ref4<ConstructLEIT> ref4, Ref4<Function1<Uri, Unit>> ref5, String str) {
                    super(1);
                    this.f19311e = ref4;
                    this.f19312i = ref5;
                    this.f19313j = str;
                }

                /* JADX INFO: Access modifiers changed from: private */
                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Type inference failed for: r5v4, types: [T, com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$n$b$b$a] */
                /* JADX INFO: renamed from: c */
                public static final void m19765c(Ref4 input, Ref4 textSetter, String str, View view, SceneDialog sceneDialog) {
                    Intrinsics3.m34267g(input, "$input");
                    Intrinsics3.m34267g(textSetter, "$textSetter");
                    Intrinsics3.m34267g(view, "view");
                    Intrinsics3.m34267g(sceneDialog, "<anonymous parameter 1>");
                    T t10 = 0;
                    ConstructLEIT constructLEIT = view instanceof ConstructLEIT ? (ConstructLEIT) view : null;
                    if (constructLEIT != null) {
                        constructLEIT.setHint(C7996l.f29686b8);
                        constructLEIT.setLabelText(C7996l.f29814e8);
                        textSetter.f36707e = new a(constructLEIT);
                        if (str != null) {
                            constructLEIT.setText(str);
                        }
                        t10 = constructLEIT;
                    }
                    input.f36707e = t10;
                }

                /* JADX INFO: renamed from: b */
                public final void m19766b(ActViewConfiguration2 customView) {
                    Intrinsics3.m34267g(customView, "$this$customView");
                    final Ref4<ConstructLEIT> ref4 = this.f19311e;
                    final Ref4<Function1<Uri, Unit>> ref5 = this.f19312i;
                    final String str = this.f19313j;
                    customView.m2894a(new ActViewConfiguration3() { // from class: X1.n
                        @Override // p045E4.ActViewConfiguration3
                        /* JADX INFO: renamed from: a */
                        public final void mo2897a(View view, SceneDialog sceneDialog) {
                            FiltersGroupFragment.C5461n.b.C11251b.m19765c(ref4, ref5, str, view, sceneDialog);
                        }
                    });
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(ActViewConfiguration2 actViewConfiguration2) {
                    m19766b(actViewConfiguration2);
                    return Unit.f31232a;
                }
            }

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$n$b$c */
            /* JADX INFO: compiled from: FiltersGroupFragment.kt */
            @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LE4/b;", "Le7/E;", "a", "(LE4/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class c extends Lambda implements Function1<ActButtons, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ Ref4<ConstructLEIT> f19315e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ FiltersGroupFragment f19316i;

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ Ref4<FilterInfo> f19317j;

                /* JADX INFO: renamed from: k */
                public final /* synthetic */ Function1<String, FilterInfo> f19318k;

                /* JADX INFO: renamed from: l */
                public final /* synthetic */ int f19319l;

                /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$n$b$c$a */
                /* JADX INFO: compiled from: FiltersGroupFragment.kt */
                @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LE4/i;", "Le7/E;", "b", "(LE4/i;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
                public static final class a extends Lambda implements Function1<ActButtons3, Unit> {

                    /* JADX INFO: renamed from: e */
                    public static final a f19320e = new a();

                    public a() {
                        super(1);
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    /* JADX INFO: renamed from: c */
                    public static final void m19770c(SceneDialog dialog, DialogProgressAnimation dialogProgressAnimation) {
                        Intrinsics3.m34267g(dialog, "dialog");
                        Intrinsics3.m34267g(dialogProgressAnimation, "<anonymous parameter 1>");
                        dialog.mo23882h(25);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m19771b(ActButtons3 neutral) {
                        Intrinsics3.m34267g(neutral, "$this$neutral");
                        neutral.getText().m29804h(C7996l.f29600Z7);
                        neutral.m2910d(new DialogInterface.b() { // from class: X1.o
                            @Override // p539y4.DialogInterface.b
                            /* JADX INFO: renamed from: a */
                            public final void mo699a(DialogInterface dialogInterface, DialogProgressAnimation dialogProgressAnimation) {
                                FiltersGroupFragment.C5461n.b.c.a.m19770c((SceneDialog) dialogInterface, dialogProgressAnimation);
                            }
                        });
                    }

                    @Override // p568kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(ActButtons3 actButtons3) {
                        m19771b(actButtons3);
                        return Unit.f31232a;
                    }
                }

                /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$n$b$c$b, reason: collision with other inner class name */
                /* JADX INFO: compiled from: FiltersGroupFragment.kt */
                @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LE4/i;", "Le7/E;", "b", "(LE4/i;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
                public static final class C11252b extends Lambda implements Function1<ActButtons3, Unit> {

                    /* JADX INFO: renamed from: e */
                    public final /* synthetic */ Ref4<ConstructLEIT> f19321e;

                    /* JADX INFO: renamed from: i */
                    public final /* synthetic */ FiltersGroupFragment f19322i;

                    /* JADX INFO: renamed from: j */
                    public final /* synthetic */ Ref4<FilterInfo> f19323j;

                    /* JADX INFO: renamed from: k */
                    public final /* synthetic */ Function1<String, FilterInfo> f19324k;

                    /* JADX INFO: renamed from: l */
                    public final /* synthetic */ int f19325l;

                    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$n$b$c$b$a */
                    /* JADX INFO: compiled from: FiltersGroupFragment.kt */
                    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
                    public static final class a extends Lambda implements InterfaceC10177a<Unit> {

                        /* JADX INFO: renamed from: e */
                        public final /* synthetic */ Ref4<FilterInfo> f19326e;

                        /* JADX INFO: renamed from: i */
                        public final /* synthetic */ Function1<String, FilterInfo> f19327i;

                        /* JADX INFO: renamed from: j */
                        public final /* synthetic */ ConstructLEIT f19328j;

                        /* JADX INFO: renamed from: k */
                        public final /* synthetic */ DialogProgressAnimation f19329k;

                        /* JADX INFO: renamed from: l */
                        public final /* synthetic */ SceneDialog f19330l;

                        /* JADX INFO: renamed from: m */
                        public final /* synthetic */ int f19331m;

                        /* JADX INFO: renamed from: n */
                        public final /* synthetic */ FiltersGroupFragment f19332n;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        public a(Ref4<FilterInfo> ref4, Function1<? super String, FilterInfo> function1, ConstructLEIT constructLEIT, DialogProgressAnimation dialogProgressAnimation, SceneDialog sceneDialog, int i10, FiltersGroupFragment filtersGroupFragment) {
                            super(0);
                            this.f19326e = ref4;
                            this.f19327i = function1;
                            this.f19328j = constructLEIT;
                            this.f19329k = dialogProgressAnimation;
                            this.f19330l = sceneDialog;
                            this.f19331m = i10;
                            this.f19332n = filtersGroupFragment;
                        }

                        /* JADX INFO: renamed from: b */
                        public static final void m19776b(ConstructLEIT inputView) {
                            Intrinsics3.m34267g(inputView, "$inputView");
                            inputView.m24367y(C7996l.f29771d8, 1);
                        }

                        @Override // p488t7.InterfaceC10177a
                        public /* bridge */ /* synthetic */ Unit invoke() {
                            invoke2();
                            return Unit.f31232a;
                        }

                        /* JADX WARN: Type inference failed for: r1v1, types: [T, java.lang.Object] */
                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2() {
                            Ref4<FilterInfo> ref4 = this.f19326e;
                            Function1<String, FilterInfo> function1 = this.f19327i;
                            String trimmedText = this.f19328j.getTrimmedText();
                            if (trimmedText == null) {
                                trimmedText = "";
                            }
                            ref4.f36707e = function1.invoke(trimmedText);
                            this.f19329k.stop();
                            if (this.f19326e.f36707e != null) {
                                this.f19330l.mo23881e(this.f19331m);
                                return;
                            }
                            View view = this.f19332n.getView();
                            if (view != null) {
                                final ConstructLEIT constructLEIT = this.f19328j;
                                view.post(new Runnable() { // from class: X1.q
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        FiltersGroupFragment.C5461n.b.c.C11252b.a.m19776b(constructLEIT);
                                    }
                                });
                            }
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    public C11252b(Ref4<ConstructLEIT> ref4, FiltersGroupFragment filtersGroupFragment, Ref4<FilterInfo> ref5, Function1<? super String, FilterInfo> function1, int i10) {
                        super(1);
                        this.f19321e = ref4;
                        this.f19322i = filtersGroupFragment;
                        this.f19323j = ref5;
                        this.f19324k = function1;
                        this.f19325l = i10;
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX INFO: renamed from: c */
                    public static final void m19773c(Ref4 input, FiltersGroupFragment this$0, Ref4 filterInfo, Function1 getFilterInfo, int i10, SceneDialog dialog, DialogProgressAnimation progress) {
                        Intrinsics3.m34267g(input, "$input");
                        Intrinsics3.m34267g(this$0, "this$0");
                        Intrinsics3.m34267g(filterInfo, "$filterInfo");
                        Intrinsics3.m34267g(getFilterInfo, "$getFilterInfo");
                        Intrinsics3.m34267g(dialog, "dialog");
                        Intrinsics3.m34267g(progress, "progress");
                        ConstructLEIT constructLEIT = (ConstructLEIT) input.f36707e;
                        if (constructLEIT == null) {
                            return;
                        }
                        if (Intrinsics3.m34262b(constructLEIT.getTrimmedText(), "")) {
                            constructLEIT.m24367y(C7996l.f29728c8, 1);
                            return;
                        }
                        String trimmedText = constructLEIT.getTrimmedText();
                        if (!URLUtil.isValidUrl(trimmedText != null ? trimmedText : "")) {
                            constructLEIT.m24367y(C7996l.f29771d8, 1);
                        } else {
                            progress.start();
                            this$0.m19704R().getBackground().mo34931d(new a(filterInfo, getFilterInfo, constructLEIT, progress, dialog, i10, this$0));
                        }
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m19774b(ActButtons3 positive) {
                        Intrinsics3.m34267g(positive, "$this$positive");
                        positive.getText().m29804h(C7996l.f29643a8);
                        final Ref4<ConstructLEIT> ref4 = this.f19321e;
                        final FiltersGroupFragment filtersGroupFragment = this.f19322i;
                        final Ref4<FilterInfo> ref5 = this.f19323j;
                        final Function1<String, FilterInfo> function1 = this.f19324k;
                        final int i10 = this.f19325l;
                        positive.m2910d(new DialogInterface.b() { // from class: X1.p
                            @Override // p539y4.DialogInterface.b
                            /* JADX INFO: renamed from: a */
                            public final void mo699a(DialogInterface dialogInterface, DialogProgressAnimation dialogProgressAnimation) {
                                FiltersGroupFragment.C5461n.b.c.C11252b.m19773c(ref4, filtersGroupFragment, ref5, function1, i10, (SceneDialog) dialogInterface, dialogProgressAnimation);
                            }
                        });
                    }

                    @Override // p568kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(ActButtons3 actButtons3) {
                        m19774b(actButtons3);
                        return Unit.f31232a;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                public c(Ref4<ConstructLEIT> ref4, FiltersGroupFragment filtersGroupFragment, Ref4<FilterInfo> ref5, Function1<? super String, FilterInfo> function1, int i10) {
                    super(1);
                    this.f19315e = ref4;
                    this.f19316i = filtersGroupFragment;
                    this.f19317j = ref5;
                    this.f19318k = function1;
                    this.f19319l = i10;
                }

                /* JADX INFO: renamed from: a */
                public final void m19768a(ActButtons buttons) {
                    Intrinsics3.m34267g(buttons, "$this$buttons");
                    buttons.m2883o(a.f19320e);
                    buttons.m2884q(new C11252b(this.f19315e, this.f19316i, this.f19317j, this.f19318k, this.f19319l));
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(ActButtons actButtons) {
                    m19768a(actButtons);
                    return Unit.f31232a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public b(FiltersGroupFragment filtersGroupFragment, Ref4<Function1<Uri, Unit>> ref4, String str, Ref4<FilterInfo> ref5, Function1<? super String, FilterInfo> function1, int i10) {
                super(1);
                this.f19303e = filtersGroupFragment;
                this.f19304i = ref4;
                this.f19305j = str;
                this.f19306k = ref5;
                this.f19307l = function1;
                this.f19308m = i10;
            }

            /* JADX INFO: renamed from: a */
            public final void m19761a(DefaultActPackager defaultAct) {
                Intrinsics3.m34267g(defaultAct, "$this$defaultAct");
                Ref4 ref4 = new Ref4();
                defaultAct.getTitle().m29804h(C7996l.f30028j8);
                defaultAct.m3169h().m1318j(new a(this.f19303e));
                defaultAct.m3166e(C7991g.f28162E, new C11251b(ref4, this.f19304i, this.f19305j));
                defaultAct.m3165d(new c(ref4, this.f19303e, this.f19306k, this.f19307l, this.f19308m));
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(DefaultActPackager defaultActPackager) {
                m19761a(defaultActPackager);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$n$c */
        /* JADX INFO: compiled from: FiltersGroupFragment.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LF4/c;", "Le7/E;", "a", "(LF4/c;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class c extends Lambda implements Function1<DefaultActPackager, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ Ref4<FilterInfo> f19333e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ FiltersGroupFragment f19334i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ Function2<FilterInfo, Boolean, Unit> f19335j;

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$n$c$a */
            /* JADX INFO: compiled from: FiltersGroupFragment.kt */
            @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LE4/e;", "Le7/E;", "b", "(LE4/e;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class a extends Lambda implements Function1<ActViewConfiguration2, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ Ref4<ConstructLEIT> f19336e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ Ref4<ConstructCTI> f19337i;

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ Ref4<FilterInfo> f19338j;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public a(Ref4<ConstructLEIT> ref4, Ref4<ConstructCTI> ref5, Ref4<FilterInfo> ref6) {
                    super(1);
                    this.f19336e = ref4;
                    this.f19337i = ref5;
                    this.f19338j = ref6;
                }

                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Type inference failed for: r1v2, types: [T, android.view.View] */
                /* JADX WARN: Type inference failed for: r5v2, types: [T, android.view.View] */
                /* JADX INFO: renamed from: c */
                public static final void m19779c(Ref4 input, Ref4 checkBox, Ref4 filterInfo, View v10, SceneDialog sceneDialog) {
                    Intrinsics3.m34267g(input, "$input");
                    Intrinsics3.m34267g(checkBox, "$checkBox");
                    Intrinsics3.m34267g(filterInfo, "$filterInfo");
                    Intrinsics3.m34267g(v10, "v");
                    Intrinsics3.m34267g(sceneDialog, "<anonymous parameter 1>");
                    ?? FindViewById = v10.findViewById(C7990f.f27888d6);
                    ConstructLEIT constructLEIT = (ConstructLEIT) FindViewById;
                    FilterInfo filterInfo2 = (FilterInfo) filterInfo.f36707e;
                    if (filterInfo2 != null) {
                        constructLEIT.setText(filterInfo2.getTitle());
                    }
                    input.f36707e = FindViewById;
                    checkBox.f36707e = v10.findViewById(C7990f.f27861b2);
                }

                /* JADX INFO: renamed from: b */
                public final void m19780b(ActViewConfiguration2 customView) {
                    Intrinsics3.m34267g(customView, "$this$customView");
                    final Ref4<ConstructLEIT> ref4 = this.f19336e;
                    final Ref4<ConstructCTI> ref5 = this.f19337i;
                    final Ref4<FilterInfo> ref6 = this.f19338j;
                    customView.m2894a(new ActViewConfiguration3() { // from class: X1.r
                        @Override // p045E4.ActViewConfiguration3
                        /* JADX INFO: renamed from: a */
                        public final void mo2897a(View view, SceneDialog sceneDialog) {
                            FiltersGroupFragment.C5461n.c.a.m19779c(ref4, ref5, ref6, view, sceneDialog);
                        }
                    });
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(ActViewConfiguration2 actViewConfiguration2) {
                    m19780b(actViewConfiguration2);
                    return Unit.f31232a;
                }
            }

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$n$c$b */
            /* JADX INFO: compiled from: FiltersGroupFragment.kt */
            @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LE4/b;", "Le7/E;", "a", "(LE4/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class b extends Lambda implements Function1<ActButtons, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ Ref4<ConstructLEIT> f19339e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ Ref4<FilterInfo> f19340i;

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ FiltersGroupFragment f19341j;

                /* JADX INFO: renamed from: k */
                public final /* synthetic */ Function2<FilterInfo, Boolean, Unit> f19342k;

                /* JADX INFO: renamed from: l */
                public final /* synthetic */ Ref4<ConstructCTI> f19343l;

                /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$n$c$b$a */
                /* JADX INFO: compiled from: FiltersGroupFragment.kt */
                @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LE4/i;", "Le7/E;", "b", "(LE4/i;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
                public static final class a extends Lambda implements Function1<ActButtons3, Unit> {

                    /* JADX INFO: renamed from: e */
                    public final /* synthetic */ Ref4<ConstructLEIT> f19344e;

                    /* JADX INFO: renamed from: i */
                    public final /* synthetic */ Ref4<FilterInfo> f19345i;

                    /* JADX INFO: renamed from: j */
                    public final /* synthetic */ FiltersGroupFragment f19346j;

                    /* JADX INFO: renamed from: k */
                    public final /* synthetic */ Function2<FilterInfo, Boolean, Unit> f19347k;

                    /* JADX INFO: renamed from: l */
                    public final /* synthetic */ Ref4<ConstructCTI> f19348l;

                    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$n$c$b$a$a, reason: collision with other inner class name */
                    /* JADX INFO: compiled from: FiltersGroupFragment.kt */
                    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "it", "Le7/E;", "a", "(I)V"}, m34210k = 3, m34211mv = {1, 9, 0})
                    public static final class C11253a extends Lambda implements Function1<Integer, Unit> {

                        /* JADX INFO: renamed from: e */
                        public final /* synthetic */ Ref4<ConstructLEIT> f19349e;

                        /* JADX INFO: renamed from: i */
                        public final /* synthetic */ FiltersGroupFragment f19350i;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        public C11253a(Ref4<ConstructLEIT> ref4, FiltersGroupFragment filtersGroupFragment) {
                            super(1);
                            this.f19349e = ref4;
                            this.f19350i = filtersGroupFragment;
                        }

                        /* JADX INFO: renamed from: a */
                        public final void m19785a(int i10) {
                            ConstructLEIT constructLEIT = this.f19349e.f36707e;
                            if (constructLEIT != null) {
                                constructLEIT.m24368z(FragmentExtensions.m23996e(this.f19350i, C7996l.f29346T5, new Object[]{Integer.valueOf(i10)}, null, 4, null), 1);
                            }
                        }

                        @Override // p568kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
                            m19785a(num.intValue());
                            return Unit.f31232a;
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    public a(Ref4<ConstructLEIT> ref4, Ref4<FilterInfo> ref5, FiltersGroupFragment filtersGroupFragment, Function2<? super FilterInfo, ? super Boolean, Unit> function2, Ref4<ConstructCTI> ref6) {
                        super(1);
                        this.f19344e = ref4;
                        this.f19345i = ref5;
                        this.f19346j = filtersGroupFragment;
                        this.f19347k = function2;
                        this.f19348l = ref6;
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX INFO: renamed from: c */
                    public static final void m19783c(Ref4 input, Ref4 filterInfo, FiltersGroupFragment this$0, Function2 addFilter, Ref4 checkBox, SceneDialog dialog, DialogProgressAnimation dialogProgressAnimation) {
                        String strM24363u;
                        Intrinsics3.m34267g(input, "$input");
                        Intrinsics3.m34267g(filterInfo, "$filterInfo");
                        Intrinsics3.m34267g(this$0, "this$0");
                        Intrinsics3.m34267g(addFilter, "$addFilter");
                        Intrinsics3.m34267g(checkBox, "$checkBox");
                        Intrinsics3.m34267g(dialog, "dialog");
                        Intrinsics3.m34267g(dialogProgressAnimation, "<anonymous parameter 1>");
                        ConstructLEIT constructLEIT = (ConstructLEIT) input.f36707e;
                        if (constructLEIT == null || (strM24363u = constructLEIT.m24363u(new C11253a(input, this$0))) == null) {
                            return;
                        }
                        if (StringsJVM.m8997y(strM24363u)) {
                            constructLEIT.m24367y(C7996l.f29728c8, 1);
                            strM24363u = null;
                        }
                        if (strM24363u != null) {
                            FilterInfo filterInfo2 = (FilterInfo) filterInfo.f36707e;
                            if (filterInfo2 != null) {
                                filterInfo2.m1492i(strM24363u);
                                ConstructCTI constructCTI = (ConstructCTI) checkBox.f36707e;
                                addFilter.mo40893invoke(filterInfo2, Boolean.valueOf(constructCTI != null ? constructCTI.isChecked() : false));
                            }
                            dialog.dismiss();
                        }
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m19784b(ActButtons3 positive) {
                        Intrinsics3.m34267g(positive, "$this$positive");
                        positive.getText().m29804h(C7996l.f29900g8);
                        final Ref4<ConstructLEIT> ref4 = this.f19344e;
                        final Ref4<FilterInfo> ref5 = this.f19345i;
                        final FiltersGroupFragment filtersGroupFragment = this.f19346j;
                        final Function2<FilterInfo, Boolean, Unit> function2 = this.f19347k;
                        final Ref4<ConstructCTI> ref6 = this.f19348l;
                        positive.m2910d(new DialogInterface.b() { // from class: X1.s
                            @Override // p539y4.DialogInterface.b
                            /* JADX INFO: renamed from: a */
                            public final void mo699a(DialogInterface dialogInterface, DialogProgressAnimation dialogProgressAnimation) {
                                FiltersGroupFragment.C5461n.c.b.a.m19783c(ref4, ref5, filtersGroupFragment, function2, ref6, (SceneDialog) dialogInterface, dialogProgressAnimation);
                            }
                        });
                    }

                    @Override // p568kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(ActButtons3 actButtons3) {
                        m19784b(actButtons3);
                        return Unit.f31232a;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                public b(Ref4<ConstructLEIT> ref4, Ref4<FilterInfo> ref5, FiltersGroupFragment filtersGroupFragment, Function2<? super FilterInfo, ? super Boolean, Unit> function2, Ref4<ConstructCTI> ref6) {
                    super(1);
                    this.f19339e = ref4;
                    this.f19340i = ref5;
                    this.f19341j = filtersGroupFragment;
                    this.f19342k = function2;
                    this.f19343l = ref6;
                }

                /* JADX INFO: renamed from: a */
                public final void m19781a(ActButtons buttons) {
                    Intrinsics3.m34267g(buttons, "$this$buttons");
                    buttons.m2884q(new a(this.f19339e, this.f19340i, this.f19341j, this.f19342k, this.f19343l));
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(ActButtons actButtons) {
                    m19781a(actButtons);
                    return Unit.f31232a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public c(Ref4<FilterInfo> ref4, FiltersGroupFragment filtersGroupFragment, Function2<? super FilterInfo, ? super Boolean, Unit> function2) {
                super(1);
                this.f19333e = ref4;
                this.f19334i = filtersGroupFragment;
                this.f19335j = function2;
            }

            /* JADX INFO: renamed from: a */
            public final void m19777a(DefaultActPackager defaultAct) {
                Intrinsics3.m34267g(defaultAct, "$this$defaultAct");
                Ref4 ref4 = new Ref4();
                Ref4 ref5 = new Ref4();
                defaultAct.getTitle().m29804h(C7996l.f29943h8);
                defaultAct.m3166e(C7991g.f28378m, new a(ref4, ref5, this.f19333e));
                defaultAct.m3165d(new b(ref4, this.f19333e, this.f19334i, this.f19335j, ref5));
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(DefaultActPackager defaultActPackager) {
                m19777a(defaultActPackager);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$n$d */
        /* JADX INFO: compiled from: FiltersGroupFragment.kt */
        @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
        public /* synthetic */ class d {

            /* JADX INFO: renamed from: a */
            public static final /* synthetic */ int[] f19351a;

            static {
                int[] iArr = new int[RequestResult3.values().length];
                try {
                    iArr[RequestResult3.Granted.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[RequestResult3.DeniedForever.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[RequestResult3.Denied.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                f19351a = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C5461n(String str, Function1<? super String, FilterInfo> function1, Function2<? super FilterInfo, ? super Boolean, Unit> function2) {
            super(1);
            this.f19296i = str;
            this.f19297j = function1;
            this.f19298k = function2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: d */
        public static final void m19756d(Ref4 textSetter, int i10, int i11, Intent intent, Context context, SceneDialog sceneDialog) {
            Function1 function1;
            Intrinsics3.m34267g(textSetter, "$textSetter");
            Intrinsics3.m34267g(context, "<anonymous parameter 3>");
            Intrinsics3.m34267g(sceneDialog, "<anonymous parameter 4>");
            if (i11 == -1) {
                if ((intent != null ? intent.getData() : null) == null || i10 != 25 || (function1 = (Function1) textSetter.f36707e) == null) {
                    return;
                }
                function1.invoke(intent.getData());
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: e */
        public static final void m19757e(SceneDialog dialog, FileManagerWrapper.a aVar, RequestResult3 requestResult) {
            Intrinsics3.m34267g(dialog, "dialog");
            Intrinsics3.m34267g(aVar, "<anonymous parameter 1>");
            Intrinsics3.m34267g(requestResult, "requestResult");
            int i10 = d.f19351a[requestResult.ordinal()];
            if (i10 == 1) {
                dialog.mo23882h(25);
            } else {
                if (i10 != 2) {
                    return;
                }
                DialogExtensions.m28735a(dialog, C7996l.f29986i8, C7996l.f29466W, C7996l.f29304S5);
            }
        }

        /* JADX INFO: renamed from: c */
        public final void m19758c(SceneDialogPackager2 sceneDialog) {
            Intrinsics3.m34267g(sceneDialog, "$this$sceneDialog");
            int iM1333e = sceneDialog.m1333e();
            int iM1333e2 = sceneDialog.m1333e();
            Ref4 ref4 = new Ref4();
            final Ref4 ref5 = new Ref4();
            sceneDialog.m1338j(new a(FiltersGroupFragment.this, iM1333e));
            sceneDialog.m1334f(new DialogInterface.a() { // from class: X1.l
                @Override // p539y4.DialogInterface.a
                /* JADX INFO: renamed from: a */
                public final void mo12847a(int i10, int i11, Intent intent, Context context, DialogInterface dialogInterface) {
                    FiltersGroupFragment.C5461n.m19756d(ref5, i10, i11, intent, context, (SceneDialog) dialogInterface);
                }
            });
            sceneDialog.m1336h(new DialogInterface.e() { // from class: X1.m
                @Override // p539y4.DialogInterface.e
                /* JADX INFO: renamed from: a */
                public final void mo12848a(DialogInterface dialogInterface, FileManagerWrapper.a aVar, RequestResult3 requestResult3) {
                    FiltersGroupFragment.C5461n.m19757e((SceneDialog) dialogInterface, aVar, requestResult3);
                }
            });
            sceneDialog.m1329a(iM1333e, "Import a filter", new b(FiltersGroupFragment.this, ref5, this.f19296i, ref4, this.f19297j, iM1333e2));
            sceneDialog.m1329a(iM1333e2, "New custom filter", new c(ref4, FiltersGroupFragment.this, this.f19298k));
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(SceneDialogPackager2 sceneDialogPackager2) {
            m19758c(sceneDialogPackager2);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$o */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m34208d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5462o extends Lambda implements InterfaceC10177a<Bus> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f19352e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5462o(String str) {
            super(0);
            this.f19352e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, m3.e] */
        @Override // p488t7.InterfaceC10177a
        public final Bus invoke() {
            return DI.f41138a.m39276f(Reflection.m34216b(Bus.class), this.f19352e);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$p */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m34208d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5463p extends Lambda implements InterfaceC10177a<Threading> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f19353e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5463p(String str) {
            super(0);
            this.f19353e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, m3.N] */
        @Override // p488t7.InterfaceC10177a
        public final Threading invoke() {
            return DI.f41138a.m39276f(Reflection.m34216b(Threading.class), this.f19353e);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$q */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m34208d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5464q extends Lambda implements InterfaceC10177a<Links> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f19354e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5464q(String str) {
            super(0);
            this.f19354e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [D1.h, java.lang.Object] */
        @Override // p488t7.InterfaceC10177a
        public final Links invoke() {
            return DI.f41138a.m39276f(Reflection.m34216b(Links.class), this.f19354e);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$r */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m34208d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5465r extends Lambda implements InterfaceC10177a<LocalizationManager> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f19355e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5465r(String str) {
            super(0);
            this.f19355e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, p0.a] */
        @Override // p488t7.InterfaceC10177a
        public final LocalizationManager invoke() {
            return DI.f41138a.m39276f(Reflection.m34216b(LocalizationManager.class), this.f19355e);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$s */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m34208d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5466s extends Lambda implements InterfaceC10177a<Localization> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f19356e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5466s(String str) {
            super(0);
            this.f19356e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [F5.f, java.lang.Object] */
        @Override // p488t7.InterfaceC10177a
        public final Localization invoke() {
            return DI.f41138a.m39276f(Reflection.m34216b(Localization.class), this.f19356e);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$t */
    /* JADX INFO: compiled from: FragmentExtensions.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "T", "Landroidx/lifecycle/ViewModelProvider$Factory;", "invoke", "()Landroidx/lifecycle/ViewModelProvider$Factory;", "v3/r", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5467t extends Lambda implements InterfaceC10177a<ViewModelProvider.Factory> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f19357e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5467t(String str) {
            super(0);
            this.f19357e = str;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final ViewModelProvider.Factory invoke() {
            return new ViewModelFactory(this.f19357e, false);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$u */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/fragment/app/Fragment;", "invoke", "()Landroidx/fragment/app/Fragment;", "v3/n", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5468u extends Lambda implements InterfaceC10177a<Fragment> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Fragment f19358e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5468u(Fragment fragment) {
            super(0);
            this.f19358e = fragment;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final Fragment invoke() {
            return this.f19358e;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$v */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/ViewModelStoreOwner;", "invoke", "()Landroidx/lifecycle/ViewModelStoreOwner;", "v3/o", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5469v extends Lambda implements InterfaceC10177a<ViewModelStoreOwner> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC10177a f19359e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5469v(InterfaceC10177a interfaceC10177a) {
            super(0);
            this.f19359e = interfaceC10177a;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final ViewModelStoreOwner invoke() {
            return (ViewModelStoreOwner) this.f19359e.invoke();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$w */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/ViewModelStore;", "invoke", "()Landroidx/lifecycle/ViewModelStore;", "v3/p", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5470w extends Lambda implements InterfaceC10177a<ViewModelStore> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Lazy5 f19360e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5470w(Lazy5 lazy5) {
            super(0);
            this.f19360e = lazy5;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final ViewModelStore invoke() {
            return FragmentViewModelLazy.m40906viewModels$lambda1(this.f19360e).getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$x */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/viewmodel/CreationExtras;", "invoke", "()Landroidx/lifecycle/viewmodel/CreationExtras;", "v3/q", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5471x extends Lambda implements InterfaceC10177a<CreationExtras> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC10177a f19361e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Lazy5 f19362i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5471x(InterfaceC10177a interfaceC10177a, Lazy5 lazy5) {
            super(0);
            this.f19361e = interfaceC10177a;
            this.f19362i = lazy5;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final CreationExtras invoke() {
            CreationExtras creationExtras;
            InterfaceC10177a interfaceC10177a = this.f19361e;
            if (interfaceC10177a != null && (creationExtras = (CreationExtras) interfaceC10177a.invoke()) != null) {
                return creationExtras;
            }
            ViewModelStoreOwner viewModelStoreOwnerM40906viewModels$lambda1 = FragmentViewModelLazy.m40906viewModels$lambda1(this.f19362i);
            HasDefaultViewModelProviderFactory hasDefaultViewModelProviderFactory = viewModelStoreOwnerM40906viewModels$lambda1 instanceof HasDefaultViewModelProviderFactory ? (HasDefaultViewModelProviderFactory) viewModelStoreOwnerM40906viewModels$lambda1 : null;
            return hasDefaultViewModelProviderFactory != null ? hasDefaultViewModelProviderFactory.getDefaultViewModelCreationExtras() : CreationExtras.Empty.INSTANCE;
        }
    }

    public FiltersGroupFragment() {
        DI di = DI.f41138a;
        this.bus = LazyJVM.m27662b(new C5462o(null));
        this.threading = LazyJVM.m27662b(new C5463p(null));
        C5467t c5467t = new C5467t(null);
        Lazy5 lazy5M27661a = LazyJVM.m27661a(Lazy7.NONE, new C5469v(new C5468u(this)));
        this.vm = FragmentViewModelLazy.createViewModelLazy(this, Reflection.m34216b(FiltersGroupViewModel.class), new C5470w(lazy5M27661a), new C5471x(null, lazy5M27661a), c5467t);
        this.links = LazyJVM.m27662b(new C5464q(null));
        this.localizationManager = LazyJVM.m27662b(new C5465r(null));
        this.localization = LazyJVM.m27662b(new C5466s(null));
        this.subscriptions = new ArrayList<>();
    }

    /* JADX INFO: renamed from: L */
    private final Bus m19699L() {
        return (Bus) this.bus.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: N */
    public final Links m19700N() {
        return (Links) this.links.getValue();
    }

    /* JADX INFO: renamed from: O */
    private final Localization m19701O() {
        return (Localization) this.localization.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: P */
    public final LocalizationManager m19702P() {
        return (LocalizationManager) this.localizationManager.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Q */
    public final boolean m19703Q(FilterGroup filterGroup) {
        return filterGroup == FilterGroup.Custom || filterGroup == FilterGroup.Privacy;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: R */
    public final Threading m19704R() {
        return (Threading) this.threading.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: V */
    public final RecyclerAssistant m19705V(RecyclerView recyclerView, OptionalHolder<FiltersGroupViewModel.Configuration> configurationHolder) {
        return LinearRecyclerPackager2.m8586d(recyclerView, null, new C5460m(configurationHolder, this, recyclerView), 2, null);
    }

    /* JADX INFO: renamed from: X */
    public static /* synthetic */ void m19706X(FiltersGroupFragment filtersGroupFragment, Function1 function1, Function2 function2, String str, View view, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            str = null;
        }
        filtersGroupFragment.m19715W(function1, function2, str, view);
    }

    /* JADX INFO: renamed from: M */
    public final String m19711M(Filter2 filter) {
        String strM23996e;
        String strM14341c;
        String strM23996e2;
        String str = (String) StringExtensions3.m39841e(filter.getVersion());
        String str2 = "";
        if (str == null || (strM23996e = FragmentExtensions.m23996e(this, C7996l.f28673D8, new Object[]{str}, null, 4, null)) == null) {
            strM23996e = "";
        }
        Date lastTimeDownloaded = filter.getLastTimeDownloaded();
        if (lastTimeDownloaded != null && (strM14341c = DateFormatter.m14341c(DateFormatter.f12866a, lastTimeDownloaded, f19181u, m19701O(), null, 4, null)) != null && (strM23996e2 = FragmentExtensions.m23996e(this, C7996l.f28630C8, new Object[]{strM14341c}, null, 4, null)) != null) {
            str2 = strM23996e2;
        }
        return (String) StringExtensions3.m39841e(strM23996e + str2);
    }

    /* JADX INFO: renamed from: S */
    public final FiltersGroupViewModel m19712S() {
        return (FiltersGroupViewModel) this.vm.getValue();
    }

    /* JADX INFO: renamed from: T */
    public final void m19713T(AddCustomFilterEvent addCustomFilterEvent) {
        m19715W(new C5453f(), new C5454g(), addCustomFilterEvent.getUrl(), null);
        m19699L().mo35004d(Reflection.m34216b(AddCustomFilterEvent.class));
    }

    /* JADX INFO: renamed from: U */
    public final FilterInfo m19714U(String url) {
        FilterInfoEvent filterInfoEvent = (FilterInfoEvent) ChannelExtensions.m35016a(m19699L(), m19704R().getBackground(), 100000L, new KClass[]{Reflection.m34216b(FilterInfoEvent.class)}, (496 & 16) != 0 ? null : null, (496 & 32) != 0 ? false : false, (496 & 64) != 0 ? false : false, (496 & 128) != 0 ? null : null, (496 & 256) != 0 ? null : new C5458k(url));
        if (filterInfoEvent != null) {
            return filterInfoEvent.getFilterInfo();
        }
        return null;
    }

    /* JADX INFO: renamed from: W */
    public final void m19715W(Function1<? super String, FilterInfo> getFilterInfo, Function2<? super FilterInfo, ? super Boolean, Unit> addFilter, String defaultUrl, View sourceView) {
        FragmentActivity activity = getActivity();
        if (activity == null) {
            return;
        }
        SceneDialogPackager3.m1345b(activity, "Add a new custom filter", null, sourceView, new C5461n(defaultUrl, getFilterInfo, addFilter), 4, null);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics3.m34267g(inflater, "inflater");
        return inflater.inflate(C7991g.f28217N0, container, false);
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

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        Bus.a.m35008c(m19699L(), this.subscriptions, false, 2, null);
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        FilterGroup filterGroup = this.filterGroup;
        if (filterGroup != null) {
            m19712S().m6232n(filterGroup);
        } else {
            FragmentExtensions.m23999h(this);
        }
        this.subscriptions.add(m19699L().mo35002b(Reflection.m34216b(AddCustomFilterEvent.class), true, true, true, new C5455h(this)));
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics3.m34267g(view, "view");
        super.onViewCreated(view, savedInstanceState);
        FilterGroup.Companion companion = FilterGroup.INSTANCE;
        Bundle arguments = getArguments();
        FilterGroup filterGroup = (FilterGroup) Countable.a.ofOrNull$default(companion, arguments != null ? arguments.getInt("filter_group") : Integer.MIN_VALUE, null, 2, null);
        if (filterGroup == null) {
            FragmentExtensions.m23993b(this, false, null, 3, null);
            return;
        }
        this.filterGroup = filterGroup;
        RecyclerView recyclerView = (RecyclerView) view.findViewById(C7990f.f27675K4);
        RealTimeLiveData<OptionalHolder<FiltersGroupViewModel.Configuration>> realTimeLiveDataM6228j = m19712S().m6228j();
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics3.m34266f(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        realTimeLiveDataM6228j.observe(viewLifecycleOwner, new C5459l(new C5456i(view, recyclerView, filterGroup)));
        m19712S().m6229k().observe(getViewLifecycleOwner(), new C5459l(new C5457j(recyclerView, filterGroup)));
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$c */
    /* JADX INFO: compiled from: FiltersGroupFragment.kt */
    @Metadata(m34208d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\b\u0082\u0004\u0018\u00002\f\u0012\b\u0012\u00060\u0000R\u00020\u00020\u0001B/\b\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fB!\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\rR\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00078\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018¨\u0006\u0019"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment$c;", "LN4/q;", "Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment;", "Lp1/d;", "filterWithMeta", "", "fullFunctionalityAvailable", "LC5/a;", "enabledHolder", "LX4/a;", "colorStrategy", "<init>", "(Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment;Lp1/d;ZLC5/a;LX4/a;)V", "(Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment;Lp1/d;ZLX4/a;)V", "g", "Lp1/d;", "k", "()Lp1/d;", "h", "LC5/a;", "j", "()LC5/a;", IntegerTokenConverter.CONVERTER_KEY, "LX4/a;", "()LX4/a;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public final class C5450c extends C1379q<C5450c> {

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        public final FilterWithMeta filterWithMeta;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata */
        public final Holder<Boolean> enabledHolder;

        /* JADX INFO: renamed from: i, reason: from kotlin metadata */
        public final ColorStrategy colorStrategy;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$c$a */
        /* JADX INFO: compiled from: FiltersGroupFragment.kt */
        @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"LN4/e0$a;", "LN4/e0;", "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITDS;", "view", "LN4/P$b;", "LN4/P;", "<anonymous parameter 1>", "Le7/E;", "b", "(LN4/e0$a;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITDS;LN4/P$b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10191o<UniversalViewHolder.a, ConstructITDS, RecyclerAdapter.b, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ FiltersGroupFragment f19204e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ FilterWithMeta f19205i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ Holder<Boolean> f19206j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ boolean f19207k;

            /* JADX INFO: renamed from: l */
            public final /* synthetic */ ColorStrategy f19208l;

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$c$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: FiltersGroupFragment.kt */
            @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "checked", "Le7/E;", "a", "(Z)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class C11246a extends Lambda implements Function1<Boolean, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ FiltersGroupFragment f19209e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ FilterWithMeta f19210i;

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ boolean f19211j;

                /* JADX INFO: renamed from: k */
                public final /* synthetic */ ConstructITDS f19212k;

                /* JADX INFO: renamed from: l */
                public final /* synthetic */ Holder<Boolean> f19213l;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C11246a(FiltersGroupFragment filtersGroupFragment, FilterWithMeta filterWithMeta, boolean z9, ConstructITDS constructITDS, Holder<Boolean> holder) {
                    super(1);
                    this.f19209e = filtersGroupFragment;
                    this.f19210i = filterWithMeta;
                    this.f19211j = z9;
                    this.f19212k = constructITDS;
                    this.f19213l = holder;
                }

                /* JADX INFO: renamed from: a */
                public final void m19730a(boolean z9) {
                    if (this.f19209e.m19703Q(this.f19210i.getFilter().getGroup()) && !this.f19211j) {
                        this.f19212k.setCheckedQuietly(false);
                        Navigation2.m29032x(Navigation2.f32346a, this.f19209e.getContext(), PromoActivity.class, null, null, null, 0, 60, null);
                        return;
                    }
                    FilterGroup filterGroup = this.f19209e.filterGroup;
                    if (filterGroup != null) {
                        FiltersGroupFragment filtersGroupFragment = this.f19209e;
                        FilterWithMeta filterWithMeta = this.f19210i;
                        Holder<Boolean> holder = this.f19213l;
                        filtersGroupFragment.m19712S().m6240v(filterGroup, filterWithMeta, z9);
                        holder.m1362b(Boolean.valueOf(z9));
                    }
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                    m19730a(bool.booleanValue());
                    return Unit.f31232a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(FiltersGroupFragment filtersGroupFragment, FilterWithMeta filterWithMeta, Holder<Boolean> holder, boolean z9, ColorStrategy colorStrategy) {
                super(3);
                this.f19204e = filtersGroupFragment;
                this.f19205i = filterWithMeta;
                this.f19206j = holder;
                this.f19207k = z9;
                this.f19208l = colorStrategy;
            }

            /* JADX INFO: renamed from: c */
            public static final void m19728c(FiltersGroupFragment this$0, FilterWithMeta filterWithMeta, View view) {
                Intrinsics3.m34267g(this$0, "this$0");
                Intrinsics3.m34267g(filterWithMeta, "$filterWithMeta");
                int i10 = C7990f.f28046s;
                Bundle bundle = new Bundle();
                bundle.putInt("filter_id", filterWithMeta.m37226b());
                Unit unit = Unit.f31232a;
                this$0.m14045o(i10, bundle);
            }

            /* JADX INFO: renamed from: b */
            public final void m19729b(UniversalViewHolder.a aVar, ConstructITDS view, RecyclerAdapter.b bVar) {
                Intrinsics3.m34267g(aVar, "$this$null");
                Intrinsics3.m34267g(view, "view");
                Intrinsics3.m34267g(bVar, "<anonymous parameter 1>");
                String strM6230l = this.f19204e.m19712S().m6230l(this.f19205i.getFilter());
                view.m24275t(strM6230l, this.f19204e.m19711M(this.f19205i.getFilter()));
                boolean z9 = true;
                view.setMiddleTitleSingleLine(true);
                if (!this.f19206j.m1361a().booleanValue() || (this.f19204e.m19703Q(this.f19205i.getFilter().getGroup()) && !this.f19207k)) {
                    z9 = false;
                }
                view.setCheckedQuietly(z9);
                view.setOnSwitchCheckedChangeListener(new C11246a(this.f19204e, this.f19205i, this.f19207k, view, this.f19206j));
                view.setSwitchTalkback(strM6230l);
                final FiltersGroupFragment filtersGroupFragment = this.f19204e;
                final FilterWithMeta filterWithMeta = this.f19205i;
                view.setOnClickListener(new View.OnClickListener() { // from class: X1.j
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        FiltersGroupFragment.C5450c.a.m19728c(filtersGroupFragment, filterWithMeta, view2);
                    }
                });
                ViewColorStrategyExtensions.m13527h(view, this.f19208l);
            }

            @Override // p488t7.InterfaceC10191o
            public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, ConstructITDS constructITDS, RecyclerAdapter.b bVar) {
                m19729b(aVar, constructITDS, bVar);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$c$b */
        /* JADX INFO: compiled from: FiltersGroupFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment$c;", "Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment$c;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<C5450c, Boolean> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ FilterWithMeta f19214e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(FilterWithMeta filterWithMeta) {
                super(1);
                this.f19214e = filterWithMeta;
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C5450c it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.valueOf(it.getFilterWithMeta().m37226b() == this.f19214e.m37226b());
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$c$c */
        /* JADX INFO: compiled from: FiltersGroupFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment$c;", "Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment$c;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class c extends Lambda implements Function1<C5450c, Boolean> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ Holder<Boolean> f19215e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ ColorStrategy f19216i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(Holder<Boolean> holder, ColorStrategy colorStrategy) {
                super(1);
                this.f19215e = holder;
                this.f19216i = colorStrategy;
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C5450c it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.valueOf(it.m19725j().m1361a().booleanValue() == this.f19215e.m1361a().booleanValue() && this.f19216i == it.getColorStrategy());
            }
        }

        public C5450c(FilterWithMeta filterWithMeta, boolean z9, Holder<Boolean> holder, ColorStrategy colorStrategy) {
            super(new a(FiltersGroupFragment.this, filterWithMeta, holder, z9, colorStrategy), null, new b(filterWithMeta), new c(holder, colorStrategy), false, 18, null);
            this.filterWithMeta = filterWithMeta;
            this.enabledHolder = holder;
            this.colorStrategy = colorStrategy;
        }

        /* JADX INFO: renamed from: i, reason: from getter */
        public final ColorStrategy getColorStrategy() {
            return this.colorStrategy;
        }

        /* JADX INFO: renamed from: j */
        public final Holder<Boolean> m19725j() {
            return this.enabledHolder;
        }

        /* JADX INFO: renamed from: k, reason: from getter */
        public final FilterWithMeta getFilterWithMeta() {
            return this.filterWithMeta;
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public C5450c(FiltersGroupFragment filtersGroupFragment, FilterWithMeta filterWithMeta, boolean z9, ColorStrategy colorStrategy) {
            this(filterWithMeta, z9, new Holder(Boolean.valueOf(filterWithMeta.getMeta().getEnabled())), colorStrategy);
            Intrinsics3.m34267g(filterWithMeta, "filterWithMeta");
            Intrinsics3.m34267g(colorStrategy, "colorStrategy");
        }
    }
}
