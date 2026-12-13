package com.adguard.android.p298ui.fragment.preferences;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentViewModelLazy;
import androidx.p562lifecycle.HasDefaultViewModelProviderFactory;
import androidx.p562lifecycle.LifecycleOwner;
import androidx.p562lifecycle.ViewModelProvider;
import androidx.p562lifecycle.ViewModelStore;
import androidx.p562lifecycle.ViewModelStoreOwner;
import androidx.p562lifecycle.viewmodel.CreationExtras;
import androidx.recyclerview.widget.RecyclerView;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.android.p298ui.fragment.preferences.AppLanguageFragment;
import com.adguard.android.storage.Theme;
import com.adguard.mobile.multikit.common.p300ui.extension.FragmentExtensions;
import com.adguard.mobile.multikit.common.p300ui.extension.LifecycleOwnerExtensions2;
import com.adguard.mobile.multikit.common.p300ui.view.collapsing.CollapsingView;
import com.adguard.mobile.multikit.common.p300ui.view.collapsing.CollapsingViewOrchestrator;
import com.adguard.mobile.multikit.common.p300ui.view.construct.ConstructLEIT;
import com.adguard.mobile.multikit.common.p300ui.view.construct.ConstructRTI;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import p023C2.LocaleSwitchAssistant3;
import p033D2.MobileThemeChange;
import p056F5.Localization;
import p093J2.AppLanguageViewModel;
import p132N1.ChangeThemeSupportActivity2;
import p139N8.Strings2;
import p152P1.BackButtonTelemetryTrackingFragment;
import p315e.C7990f;
import p315e.C7991g;
import p315e.C7996l;
import p323e7.Lazy5;
import p323e7.Lazy7;
import p323e7.LazyJVM;
import p323e7.Tuples3;
import p323e7.Unit;
import p334f7.Collections4;
import p334f7.MapsJVM;
import p334f7.Sets2;
import p337g.StringExtenstions;
import p343g5.SoftInputModeAssistant;
import p407m3.Bus;
import p461r2.SearchQueryNormalization;
import p488t7.InterfaceC10177a;
import p488t7.InterfaceC10191o;
import p506v3.DI;
import p506v3.ViewModelFactory;
import p557N4.AbstractC1350S;
import p557N4.C1387y;
import p557N4.LinearRecyclerPackager;
import p557N4.LinearRecyclerPackager2;
import p557N4.PlaceholderHandler;
import p557N4.RecyclerAdapter;
import p557N4.RecyclerAssistant;
import p557N4.SearchHandlers;
import p557N4.UniversalViewHolder;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.functions.Function2;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: compiled from: AppLanguageFragment.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 C2\u00020\u0001:\u0003DEFB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ!\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0014\u0010\u0003J\u001f\u0010\u0019\u001a\u00020\u00182\u0006\u0010\r\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0019\u0010\u001aR\u001b\u0010 \u001a\u00020\u001b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u001b\u0010%\u001a\u00020!8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\"\u0010\u001d\u001a\u0004\b#\u0010$R\u0018\u0010)\u001a\u0004\u0018\u00010&8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010(R\u0018\u0010,\u001a\u0004\u0018\u00010\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010+R\u0018\u00100\u001a\u0004\u0018\u00010-8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010/R\u0018\u00104\u001a\u0004\u0018\u0001018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u00103R\u001b\u00109\u001a\u0002058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b6\u0010\u001d\u001a\u0004\b7\u00108R\u001b\u0010>\u001a\u00020:8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b;\u0010\u001d\u001a\u0004\b<\u0010=R\u0014\u0010B\u001a\u00020?8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b@\u0010A¨\u0006G"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/preferences/AppLanguageFragment;", "LP1/j;", "<init>", "()V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "Le7/E;", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "outState", "onSaveInstanceState", "(Landroid/os/Bundle;)V", "onDestroyView", "Landroidx/recyclerview/widget/RecyclerView;", "LJ2/a$a;", "configuration", "LN4/Q;", "O", "(Landroidx/recyclerview/widget/RecyclerView;LJ2/a$a;)LN4/Q;", "Lm3/e;", "m", "Le7/g;", "A", "()Lm3/e;", "bus", "LC2/c;", "n", "L", "()LC2/c;", "localeSwitchAssistant", "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;", "o", "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;", "searchView", "p", "LN4/Q;", "assistant", "", "q", "Ljava/lang/String;", "cachedLanguageCode", "Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;", "r", "Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;", "collapsingView", "LJ2/a;", "s", "N", "()LJ2/a;", "vm", "LF5/f;", "t", "M", "()LF5/f;", "localization", "Lg5/q;", "u", "Lg5/q;", "softInputModeAssistant", "v", "a", "b", "c", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class AppLanguageFragment extends BackButtonTelemetryTrackingFragment {

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public final Lazy5 bus;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public final Lazy5 localeSwitchAssistant;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public ConstructLEIT searchView;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    public RecyclerAssistant assistant;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    public String cachedLanguageCode;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    public CollapsingView collapsingView;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    public final Lazy5 vm;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    public final Lazy5 localization;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    public final SoftInputModeAssistant softInputModeAssistant;

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.AppLanguageFragment$b */
    /* JADX INFO: compiled from: AppLanguageFragment.kt */
    @Metadata(m34208d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0011\b\u0082\u0004\u0018\u00002\f\u0012\b\u0012\u00060\u0000R\u00020\u00020\u0001B'\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0019¨\u0006\u001a"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/preferences/AppLanguageFragment$b;", "LN4/y;", "Lcom/adguard/android/ui/fragment/preferences/AppLanguageFragment;", "", "languageCode", "", "languageTitleId", "LJ2/a$a;", "configuration", "", "selected", "<init>", "(Lcom/adguard/android/ui/fragment/preferences/AppLanguageFragment;Ljava/lang/String;ILJ2/a$a;Z)V", "g", "Ljava/lang/String;", "j", "()Ljava/lang/String;", "h", "I", "k", "()I", IntegerTokenConverter.CONVERTER_KEY, "LJ2/a$a;", "getConfiguration", "()LJ2/a$a;", "Z", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public final class C5091b extends C1387y<C5091b> {

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        public final String languageCode;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata */
        public final int languageTitleId;

        /* JADX INFO: renamed from: i, reason: from kotlin metadata */
        public final AppLanguageViewModel.Configuration configuration;

        /* JADX INFO: renamed from: j, reason: from kotlin metadata */
        public final boolean selected;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ AppLanguageFragment f17856k;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.AppLanguageFragment$b$a */
        /* JADX INFO: compiled from: AppLanguageFragment.kt */
        @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"LN4/e0$a;", "LN4/e0;", "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructRTI;", "view", "LN4/P$b;", "LN4/P;", "<anonymous parameter 1>", "Le7/E;", "a", "(LN4/e0$a;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructRTI;LN4/P$b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10191o<UniversalViewHolder.a, ConstructRTI, RecyclerAdapter.b, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ String f17857e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ AppLanguageViewModel.Configuration f17858i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ AppLanguageFragment f17859j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ int f17860k;

            /* JADX INFO: renamed from: l */
            public final /* synthetic */ boolean f17861l;

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.AppLanguageFragment$b$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: AppLanguageFragment.kt */
            @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "it", "Le7/E;", "a", "(Z)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class C11172a extends Lambda implements Function1<Boolean, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ String f17862e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ AppLanguageViewModel.Configuration f17863i;

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ AppLanguageFragment f17864j;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C11172a(String str, AppLanguageViewModel.Configuration configuration, AppLanguageFragment appLanguageFragment) {
                    super(1);
                    this.f17862e = str;
                    this.f17863i = configuration;
                    this.f17864j = appLanguageFragment;
                }

                /* JADX INFO: renamed from: a */
                public final void m18817a(boolean z9) {
                    if (Intrinsics3.m34262b(this.f17862e, this.f17863i.getLanguageCode())) {
                        return;
                    }
                    this.f17864j.m18811N().m6732p(this.f17862e);
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                    m18817a(bool.booleanValue());
                    return Unit.f31232a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(String str, AppLanguageViewModel.Configuration configuration, AppLanguageFragment appLanguageFragment, int i10, boolean z9) {
                super(3);
                this.f17857e = str;
                this.f17858i = configuration;
                this.f17859j = appLanguageFragment;
                this.f17860k = i10;
                this.f17861l = z9;
            }

            /* JADX INFO: renamed from: a */
            public final void m18816a(UniversalViewHolder.a aVar, ConstructRTI view, RecyclerAdapter.b bVar) {
                String strM28755d;
                Intrinsics3.m34267g(aVar, "$this$null");
                Intrinsics3.m34267g(view, "view");
                Intrinsics3.m34267g(bVar, "<anonymous parameter 1>");
                if (Intrinsics3.m34262b(this.f17857e, this.f17858i.getDefaultLanguageCode())) {
                    Integer numM6730n = this.f17859j.m18811N().m6730n();
                    if (numM6730n == null || (strM28755d = FragmentExtensions.m23996e(this.f17859j, numM6730n.intValue(), new Object[0], null, 4, null)) == null) {
                        Locale platformLocale = this.f17859j.m18809M().m3188b().getLocale().getPlatformLocale();
                        String displayLanguage = platformLocale.getDisplayLanguage(platformLocale);
                        Intrinsics3.m34266f(displayLanguage, "let(...)");
                        strM28755d = StringExtenstions.m28755d(displayLanguage);
                    }
                    AppLanguageFragment appLanguageFragment = this.f17859j;
                    view.setMiddleTitle(FragmentExtensions.m23996e(appLanguageFragment, C7996l.f30209nb, new Object[]{FragmentExtensions.m23996e(appLanguageFragment, C7996l.f29426V1, new Object[]{strM28755d}, null, 4, null)}, null, 4, null));
                } else {
                    view.setMiddleTitle(this.f17860k);
                }
                view.setCompoundButtonTalkback(this.f17860k);
                view.m24380v(this.f17861l, new C11172a(this.f17857e, this.f17858i, this.f17859j));
            }

            @Override // p488t7.InterfaceC10191o
            public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, ConstructRTI constructRTI, RecyclerAdapter.b bVar) {
                m18816a(aVar, constructRTI, bVar);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.AppLanguageFragment$b$b */
        /* JADX INFO: compiled from: AppLanguageFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/preferences/AppLanguageFragment$b;", "Lcom/adguard/android/ui/fragment/preferences/AppLanguageFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/preferences/AppLanguageFragment$b;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<C5091b, Boolean> {

            /* JADX INFO: renamed from: e */
            public static final b f17865e = new b();

            public b() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C5091b it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.TRUE;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.AppLanguageFragment$b$c */
        /* JADX INFO: compiled from: AppLanguageFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/preferences/AppLanguageFragment$b;", "Lcom/adguard/android/ui/fragment/preferences/AppLanguageFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/preferences/AppLanguageFragment$b;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class c extends Lambda implements Function1<C5091b, Boolean> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ String f17866e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ int f17867i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ boolean f17868j;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(String str, int i10, boolean z9) {
                super(1);
                this.f17866e = str;
                this.f17867i = i10;
                this.f17868j = z9;
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C5091b it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.valueOf(Intrinsics3.m34262b(this.f17866e, it.getLanguageCode()) && this.f17867i == it.getLanguageTitleId() && this.f17868j == it.selected);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5091b(AppLanguageFragment appLanguageFragment, String languageCode, int i10, AppLanguageViewModel.Configuration configuration, boolean z9) {
            super(new a(languageCode, configuration, appLanguageFragment, i10, z9), null, b.f17865e, new c(languageCode, i10, z9), false, 18, null);
            Intrinsics3.m34267g(languageCode, "languageCode");
            Intrinsics3.m34267g(configuration, "configuration");
            this.f17856k = appLanguageFragment;
            this.languageCode = languageCode;
            this.languageTitleId = i10;
            this.configuration = configuration;
            this.selected = z9;
        }

        /* JADX INFO: renamed from: j, reason: from getter */
        public final String getLanguageCode() {
            return this.languageCode;
        }

        /* JADX INFO: renamed from: k, reason: from getter */
        public final int getLanguageTitleId() {
            return this.languageTitleId;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.AppLanguageFragment$c */
    /* JADX INFO: compiled from: AppLanguageFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0082\u0004\u0018\u00002\f\u0012\b\u0012\u00060\u0000R\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/preferences/AppLanguageFragment$c;", "LN4/S;", "Lcom/adguard/android/ui/fragment/preferences/AppLanguageFragment;", "<init>", "(Lcom/adguard/android/ui/fragment/preferences/AppLanguageFragment;)V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public final class C5092c extends AbstractC1350S<C5092c> {

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.AppLanguageFragment$c$a */
        /* JADX INFO: compiled from: AppLanguageFragment.kt */
        @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"LN4/e0$a;", "LN4/e0;", "Landroid/view/View;", "<anonymous parameter 0>", "LN4/P$b;", "LN4/P;", "<anonymous parameter 1>", "Le7/E;", "a", "(LN4/e0$a;Landroid/view/View;LN4/P$b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10191o<UniversalViewHolder.a, View, RecyclerAdapter.b, Unit> {

            /* JADX INFO: renamed from: e */
            public static final a f17870e = new a();

            public a() {
                super(3);
            }

            /* JADX INFO: renamed from: a */
            public final void m18820a(UniversalViewHolder.a aVar, View view, RecyclerAdapter.b bVar) {
                Intrinsics3.m34267g(aVar, "$this$null");
                Intrinsics3.m34267g(view, "<anonymous parameter 0>");
                Intrinsics3.m34267g(bVar, "<anonymous parameter 1>");
            }

            @Override // p488t7.InterfaceC10191o
            public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, View view, RecyclerAdapter.b bVar) {
                m18820a(aVar, view, bVar);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.AppLanguageFragment$c$b */
        /* JADX INFO: compiled from: AppLanguageFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/preferences/AppLanguageFragment$c;", "Lcom/adguard/android/ui/fragment/preferences/AppLanguageFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/preferences/AppLanguageFragment$c;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<C5092c, Boolean> {

            /* JADX INFO: renamed from: e */
            public static final b f17871e = new b();

            public b() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C5092c it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.TRUE;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.AppLanguageFragment$c$c */
        /* JADX INFO: compiled from: AppLanguageFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/preferences/AppLanguageFragment$c;", "Lcom/adguard/android/ui/fragment/preferences/AppLanguageFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/preferences/AppLanguageFragment$c;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class c extends Lambda implements Function1<C5092c, Boolean> {

            /* JADX INFO: renamed from: e */
            public static final c f17872e = new c();

            public c() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C5092c it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.TRUE;
            }
        }

        public C5092c() {
            super(C7991g.f28390n4, a.f17870e, null, b.f17871e, c.f17872e, false, 36, null);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.AppLanguageFragment$d */
    /* JADX INFO: compiled from: AppLanguageFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"LJ2/a$a;", "configuration", "Le7/E;", "b", "(LJ2/a$a;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5093d extends Lambda implements Function1<AppLanguageViewModel.Configuration, Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ RecyclerView f17874i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ View f17875j;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.AppLanguageFragment$d$a */
        /* JADX INFO: compiled from: AppLanguageFragment.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10177a<Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ AppLanguageFragment f17876e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(AppLanguageFragment appLanguageFragment) {
                super(0);
                this.f17876e = appLanguageFragment;
            }

            @Override // p488t7.InterfaceC10177a
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f31232a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                this.f17876e.m18810L().mo1083b();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5093d(RecyclerView recyclerView, View view) {
            super(1);
            this.f17874i = recyclerView;
            this.f17875j = view;
        }

        /* JADX INFO: renamed from: c */
        public static final void m18824c(AppLanguageFragment this$0, AppLanguageViewModel.Configuration configuration) {
            Intrinsics3.m34267g(this$0, "this$0");
            Intrinsics3.m34267g(configuration, "$configuration");
            FragmentActivity activity = this$0.getActivity();
            if (activity == null) {
                return;
            }
            Theme theme = configuration.getTheme();
            boolean highContrastTheme = configuration.getHighContrastTheme();
            MobileThemeChange.m1678b(activity, theme, highContrastTheme, theme, !highContrastTheme, this$0.m18798A(), Sets2.m28322e(ChangeThemeSupportActivity2.SlideWithLine), new a(this$0));
        }

        /* JADX INFO: renamed from: b */
        public final void m18825b(final AppLanguageViewModel.Configuration configuration) {
            Intrinsics3.m34267g(configuration, "configuration");
            RecyclerAssistant recyclerAssistant = AppLanguageFragment.this.assistant;
            if (recyclerAssistant == null) {
                AppLanguageFragment.this.cachedLanguageCode = configuration.getLanguageCode();
                AppLanguageFragment appLanguageFragment = AppLanguageFragment.this;
                RecyclerView recyclerView = this.f17874i;
                Intrinsics3.m34266f(recyclerView, "$recyclerView");
                appLanguageFragment.assistant = appLanguageFragment.m18812O(recyclerView, configuration);
                return;
            }
            final AppLanguageFragment appLanguageFragment2 = AppLanguageFragment.this;
            View view = this.f17875j;
            recyclerAssistant.m8658a();
            if (appLanguageFragment2.cachedLanguageCode != null && !Intrinsics3.m34262b(configuration.getLanguageCode(), appLanguageFragment2.cachedLanguageCode)) {
                view.postDelayed(new Runnable() { // from class: W1.A
                    @Override // java.lang.Runnable
                    public final void run() {
                        AppLanguageFragment.C5093d.m18824c(appLanguageFragment2, configuration);
                    }
                }, 300L);
            }
            appLanguageFragment2.cachedLanguageCode = configuration.getLanguageCode();
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(AppLanguageViewModel.Configuration configuration) {
            m18825b(configuration);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.AppLanguageFragment$e */
    /* JADX INFO: compiled from: AppLanguageFragment.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LN4/J;", "Le7/E;", "a", "(LN4/J;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5094e extends Lambda implements Function1<LinearRecyclerPackager, Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ AppLanguageViewModel.Configuration f17878i;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.AppLanguageFragment$e$a */
        /* JADX INFO: compiled from: AppLanguageFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002*\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "LN4/S;", "Le7/E;", "invoke", "(Ljava/util/List;)V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<List<AbstractC1350S<?>>, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ AppLanguageViewModel.Configuration f17879e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ AppLanguageFragment f17880i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(AppLanguageViewModel.Configuration configuration, AppLanguageFragment appLanguageFragment) {
                super(1);
                this.f17879e = configuration;
                this.f17880i = appLanguageFragment;
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(List<AbstractC1350S<?>> list) {
                invoke2(list);
                return Unit.f31232a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(List<AbstractC1350S<?>> entities) {
                Intrinsics3.m34267g(entities, "$this$entities");
                Map<String, Integer> mapM6736d = this.f17879e.m6736d();
                AppLanguageFragment appLanguageFragment = this.f17880i;
                AppLanguageViewModel.Configuration configuration = this.f17879e;
                ArrayList arrayList = new ArrayList(mapM6736d.size());
                for (Map.Entry<String, Integer> entry : mapM6736d.entrySet()) {
                    arrayList.add(new C5091b(appLanguageFragment, entry.getKey(), entry.getValue().intValue(), configuration, Intrinsics3.m34262b(configuration.getLanguageCode(), entry.getKey())));
                }
                entities.addAll(arrayList);
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.AppLanguageFragment$e$b */
        /* JADX INFO: compiled from: AppLanguageFragment.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LN4/U;", "Le7/E;", "a", "(LN4/U;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<SearchHandlers, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ AppLanguageFragment f17881e;

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.AppLanguageFragment$e$b$a */
            /* JADX INFO: compiled from: AppLanguageFragment.kt */
            @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u0006\u0012\u0002\b\u00030\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"LN4/S;", "", "query", "", "a", "(LN4/S;Ljava/lang/String;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class a extends Lambda implements Function2<AbstractC1350S<?>, String, Boolean> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ AppLanguageFragment f17882e;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public a(AppLanguageFragment appLanguageFragment) {
                    super(2);
                    this.f17882e = appLanguageFragment;
                }

                @Override // p568kotlin.jvm.functions.Function2
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final Boolean mo40893invoke(AbstractC1350S<?> filterWithNormalizedQuery, String query) {
                    Intrinsics3.m34267g(filterWithNormalizedQuery, "$this$filterWithNormalizedQuery");
                    Intrinsics3.m34267g(query, "query");
                    return Boolean.valueOf(filterWithNormalizedQuery instanceof C5091b ? Strings2.m9014N(FragmentExtensions.m23996e(this.f17882e, ((C5091b) filterWithNormalizedQuery).getLanguageTitleId(), new Object[0], null, 4, null), query, true) : false);
                }
            }

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.AppLanguageFragment$e$b$b, reason: collision with other inner class name */
            /* JADX INFO: compiled from: AppLanguageFragment.kt */
            @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LN4/L;", "Le7/E;", "a", "(LN4/L;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class C11173b extends Lambda implements Function1<PlaceholderHandler, Unit> {

                /* JADX INFO: renamed from: e */
                public static final C11173b f17883e = new C11173b();

                public C11173b() {
                    super(1);
                }

                /* JADX INFO: renamed from: a */
                public final void m18829a(PlaceholderHandler placeholder) {
                    Intrinsics3.m34267g(placeholder, "$this$placeholder");
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(PlaceholderHandler placeholderHandler) {
                    m18829a(placeholderHandler);
                    return Unit.f31232a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(AppLanguageFragment appLanguageFragment) {
                super(1);
                this.f17881e = appLanguageFragment;
            }

            /* JADX INFO: renamed from: a */
            public final void m18827a(SearchHandlers search) {
                Intrinsics3.m34267g(search, "$this$search");
                SearchQueryNormalization.m37725a(search, new a(this.f17881e));
                search.m8672h(this.f17881e.new C5092c(), C11173b.f17883e);
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(SearchHandlers searchHandlers) {
                m18827a(searchHandlers);
                return Unit.f31232a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5094e(AppLanguageViewModel.Configuration configuration) {
            super(1);
            this.f17878i = configuration;
        }

        /* JADX INFO: renamed from: a */
        public final void m18826a(LinearRecyclerPackager linearRecycler) {
            Intrinsics3.m34267g(linearRecycler, "$this$linearRecycler");
            linearRecycler.m8719r(new a(this.f17878i, AppLanguageFragment.this));
            ConstructLEIT constructLEIT = AppLanguageFragment.this.searchView;
            if (constructLEIT != null) {
                linearRecycler.m8727z(constructLEIT, new b(AppLanguageFragment.this));
            }
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(LinearRecyclerPackager linearRecyclerPackager) {
            m18826a(linearRecyclerPackager);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.AppLanguageFragment$f */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m34208d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5095f extends Lambda implements InterfaceC10177a<Bus> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f17884e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5095f(String str) {
            super(0);
            this.f17884e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, m3.e] */
        @Override // p488t7.InterfaceC10177a
        public final Bus invoke() {
            return DI.f41138a.m39276f(Reflection.m34216b(Bus.class), this.f17884e);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.AppLanguageFragment$g */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m34208d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5096g extends Lambda implements InterfaceC10177a<LocaleSwitchAssistant3> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f17885e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5096g(String str) {
            super(0);
            this.f17885e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [C2.c, java.lang.Object] */
        @Override // p488t7.InterfaceC10177a
        public final LocaleSwitchAssistant3 invoke() {
            return DI.f41138a.m39276f(Reflection.m34216b(LocaleSwitchAssistant3.class), this.f17885e);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.AppLanguageFragment$h */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m34208d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5097h extends Lambda implements InterfaceC10177a<Localization> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f17886e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5097h(String str) {
            super(0);
            this.f17886e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [F5.f, java.lang.Object] */
        @Override // p488t7.InterfaceC10177a
        public final Localization invoke() {
            return DI.f41138a.m39276f(Reflection.m34216b(Localization.class), this.f17886e);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.AppLanguageFragment$i */
    /* JADX INFO: compiled from: FragmentExtensions.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "T", "Landroidx/lifecycle/ViewModelProvider$Factory;", "invoke", "()Landroidx/lifecycle/ViewModelProvider$Factory;", "v3/r", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5098i extends Lambda implements InterfaceC10177a<ViewModelProvider.Factory> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f17887e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5098i(String str) {
            super(0);
            this.f17887e = str;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final ViewModelProvider.Factory invoke() {
            return new ViewModelFactory(this.f17887e, false);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.AppLanguageFragment$j */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/fragment/app/Fragment;", "invoke", "()Landroidx/fragment/app/Fragment;", "v3/n", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5099j extends Lambda implements InterfaceC10177a<Fragment> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Fragment f17888e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5099j(Fragment fragment) {
            super(0);
            this.f17888e = fragment;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final Fragment invoke() {
            return this.f17888e;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.AppLanguageFragment$k */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/ViewModelStoreOwner;", "invoke", "()Landroidx/lifecycle/ViewModelStoreOwner;", "v3/o", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5100k extends Lambda implements InterfaceC10177a<ViewModelStoreOwner> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC10177a f17889e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5100k(InterfaceC10177a interfaceC10177a) {
            super(0);
            this.f17889e = interfaceC10177a;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final ViewModelStoreOwner invoke() {
            return (ViewModelStoreOwner) this.f17889e.invoke();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.AppLanguageFragment$l */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/ViewModelStore;", "invoke", "()Landroidx/lifecycle/ViewModelStore;", "v3/p", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5101l extends Lambda implements InterfaceC10177a<ViewModelStore> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Lazy5 f17890e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5101l(Lazy5 lazy5) {
            super(0);
            this.f17890e = lazy5;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final ViewModelStore invoke() {
            return FragmentViewModelLazy.m40906viewModels$lambda1(this.f17890e).getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.AppLanguageFragment$m */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/viewmodel/CreationExtras;", "invoke", "()Landroidx/lifecycle/viewmodel/CreationExtras;", "v3/q", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5102m extends Lambda implements InterfaceC10177a<CreationExtras> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC10177a f17891e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Lazy5 f17892i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5102m(InterfaceC10177a interfaceC10177a, Lazy5 lazy5) {
            super(0);
            this.f17891e = interfaceC10177a;
            this.f17892i = lazy5;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final CreationExtras invoke() {
            CreationExtras creationExtras;
            InterfaceC10177a interfaceC10177a = this.f17891e;
            if (interfaceC10177a != null && (creationExtras = (CreationExtras) interfaceC10177a.invoke()) != null) {
                return creationExtras;
            }
            ViewModelStoreOwner viewModelStoreOwnerM40906viewModels$lambda1 = FragmentViewModelLazy.m40906viewModels$lambda1(this.f17892i);
            HasDefaultViewModelProviderFactory hasDefaultViewModelProviderFactory = viewModelStoreOwnerM40906viewModels$lambda1 instanceof HasDefaultViewModelProviderFactory ? (HasDefaultViewModelProviderFactory) viewModelStoreOwnerM40906viewModels$lambda1 : null;
            return hasDefaultViewModelProviderFactory != null ? hasDefaultViewModelProviderFactory.getDefaultViewModelCreationExtras() : CreationExtras.Empty.INSTANCE;
        }
    }

    public AppLanguageFragment() {
        DI di = DI.f41138a;
        this.bus = LazyJVM.m27662b(new C5095f(null));
        this.localeSwitchAssistant = LazyJVM.m27662b(new C5096g(null));
        C5098i c5098i = new C5098i(null);
        Lazy5 lazy5M27661a = LazyJVM.m27661a(Lazy7.NONE, new C5100k(new C5099j(this)));
        this.vm = FragmentViewModelLazy.createViewModelLazy(this, Reflection.m34216b(AppLanguageViewModel.class), new C5101l(lazy5M27661a), new C5102m(null, lazy5M27661a), c5098i);
        this.localization = LazyJVM.m27662b(new C5097h(null));
        this.softInputModeAssistant = new SoftInputModeAssistant(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: A */
    public final Bus m18798A() {
        return (Bus) this.bus.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: M */
    public final Localization m18809M() {
        return (Localization) this.localization.getValue();
    }

    /* JADX INFO: renamed from: L */
    public final LocaleSwitchAssistant3 m18810L() {
        return (LocaleSwitchAssistant3) this.localeSwitchAssistant.getValue();
    }

    /* JADX INFO: renamed from: N */
    public final AppLanguageViewModel m18811N() {
        return (AppLanguageViewModel) this.vm.getValue();
    }

    /* JADX INFO: renamed from: O */
    public final RecyclerAssistant m18812O(RecyclerView view, AppLanguageViewModel.Configuration configuration) {
        return LinearRecyclerPackager2.m8586d(view, null, new C5094e(configuration), 2, null);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics3.m34267g(inflater, "inflater");
        return inflater.inflate(C7991g.f28351i0, container, false);
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        this.collapsingView = null;
        this.assistant = null;
    }

    @Override // androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle outState) {
        Intrinsics3.m34267g(outState, "outState");
        super.onSaveInstanceState(outState);
        CollapsingView collapsingView = this.collapsingView;
        boolean z9 = false;
        if (collapsingView != null && collapsingView.m24229o()) {
            z9 = true;
        }
        outState.putBoolean("IS_COLLAPSING_VIEW_COLLAPSED_KEY", z9);
    }

    @Override // p152P1.BackButtonTelemetryTrackingFragment, com.adguard.android.p298ui.fragment.BackButtonFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        CollapsingView collapsingView;
        Intrinsics3.m34267g(view, "view");
        super.onViewCreated(view, savedInstanceState);
        SoftInputModeAssistant softInputModeAssistant = this.softInputModeAssistant;
        View viewFindViewById = view.findViewById(C7990f.f27788U7);
        Intrinsics3.m34266f(viewFindViewById, "findViewById(...)");
        softInputModeAssistant.m29073A((RecyclerView) viewFindViewById);
        this.searchView = (ConstructLEIT) view.findViewById(C7990f.f28132z8);
        RecyclerView recyclerView = (RecyclerView) view.findViewById(C7990f.f27788U7);
        ConstructLEIT constructLEIT = (ConstructLEIT) view.findViewById(C7990f.f27961k2);
        this.collapsingView = (CollapsingView) view.findViewById(C7990f.f27983m2);
        if (savedInstanceState != null && savedInstanceState.getBoolean("IS_COLLAPSING_VIEW_COLLAPSED_KEY") && (collapsingView = this.collapsingView) != null) {
            collapsingView.setExpanded(false, false);
        }
        AppLanguageViewModel appLanguageViewModelM18811N = m18811N();
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics3.m34266f(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        appLanguageViewModelM18811N.m7886i(LifecycleOwnerExtensions2.m24001a(viewLifecycleOwner), new C5093d(recyclerView, view));
        m18811N().m6731o();
        CollapsingViewOrchestrator collapsingViewOrchestrator = CollapsingViewOrchestrator.f25516a;
        CollapsingView collapsingView2 = this.collapsingView;
        ConstructLEIT constructLEIT2 = this.searchView;
        CollapsingView.FadeStrategy fadeStrategy = CollapsingView.FadeStrategy.FadeInFadeOut;
        collapsingViewOrchestrator.m24242a(collapsingView2, constructLEIT2, constructLEIT, MapsJVM.m28275e(Tuples3.m27680a(fadeStrategy, Collections4.m28627p(Integer.valueOf(C7990f.f28133z9), Integer.valueOf(C7990f.f27797V5), Integer.valueOf(C7990f.f28132z8)))), MapsJVM.m28275e(Tuples3.m27680a(fadeStrategy, Collections4.m28627p(Integer.valueOf(C7990f.f27961k2), Integer.valueOf(C7990f.f27972l2)))));
    }
}
