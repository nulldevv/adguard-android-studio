package p233X2;

import androidx.annotation.StringRes;
import androidx.core.app.NotificationCompat;
import androidx.p562lifecycle.ViewModel;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.android.management.filtering.FilteringManager;
import com.adguard.android.storage.RoutingMode;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import p032D1.Links;
import p081I0.OutboundProxy;
import p081I0.OutboundProxyManager;
import p139N8.StringsJVM;
import p235X4.ColorStrategy;
import p235X4.ViewColorStrategyExtensions;
import p241Y0.ProtectionSettingsManager;
import p315e.C7996l;
import p323e7.NoWhenBranchMatchedException;
import p323e7.Unit;
import p334f7.Iterables2;
import p334f7.MapsJVM;
import p343g5.RealTimeLiveData;
import p407m3.Bus;
import p407m3.SerialWorkExecutor;
import p407m3.Threading;
import p440p3.Subscription2;
import p488t7.InterfaceC10177a;
import p517w3.PrivateDnsConflict;
import p517w3.PrivateDnsConflict2;
import p517w3.PrivateDnsConflictManager;
import p534y.DnsFilteringManager;
import p552z7._Ranges;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.FunctionReferenceImpl;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: X2.b, reason: use source file name */
/* JADX INFO: compiled from: UserRulesEditorViewModel.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\u008a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001:\u0001*BG\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u0016H\u0014¢\u0006\u0004\b\u001e\u0010\u001fJ\u0015\u0010\"\u001a\u00020\u00162\u0006\u0010!\u001a\u00020 ¢\u0006\u0004\b\"\u0010#J#\u0010&\u001a\u00020\u00162\u0006\u0010!\u001a\u00020 2\n\b\u0002\u0010%\u001a\u0004\u0018\u00010$H\u0002¢\u0006\u0004\b&\u0010'R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010/R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u00101R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u00103R\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u00105R\u001d\u0010:\u001a\b\u0012\u0004\u0012\u000207068\u0006¢\u0006\f\n\u0004\b\u001c\u00108\u001a\u0004\b4\u00109R\u0018\u0010<\u001a\u0004\u0018\u00010 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010;R\u0014\u0010?\u001a\u00020=8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010>R$\u0010D\u001a\u0012\u0012\u0004\u0012\u00020A0@j\b\u0012\u0004\u0012\u00020A`B8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010C¨\u0006E"}, m34209d2 = {"LX2/b;", "Landroidx/lifecycle/ViewModel;", "LD1/h;", "links", "Lcom/adguard/android/management/filtering/a;", "filteringManager", "Ly/c;", "dnsFilteringManager", "LI0/d;", "outboundProxyManager", "Lw3/f;", "privateDnsConflictManager", "LY0/c;", "protectionSettingsManager", "Lm3/e;", "bus", "Lm3/N;", "threading", "<init>", "(LD1/h;Lcom/adguard/android/management/filtering/a;Ly/c;LI0/d;Lw3/f;LY0/c;Lm3/e;Lm3/N;)V", "Lw3/e;", NotificationCompat.CATEGORY_EVENT, "Le7/E;", IntegerTokenConverter.CONVERTER_KEY, "(Lw3/e;)V", "", "rule", "", "h", "(Ljava/lang/String;)Z", "onCleared", "()V", "LX2/a;", "type", "j", "(LX2/a;)V", "Lw3/c;", "privateDnsConflict", "k", "(LX2/a;Lw3/c;)V", "a", "LD1/h;", "b", "Lcom/adguard/android/management/filtering/a;", "c", "Ly/c;", DateTokenConverter.CONVERTER_KEY, "LI0/d;", "e", "Lw3/f;", "f", "LY0/c;", "g", "Lm3/e;", "Lg5/l;", "LX2/b$b;", "Lg5/l;", "()Lg5/l;", "configurationLiveData", "LX2/a;", "userRulesType", "Lm3/L;", "Lm3/L;", "singleThread", "Ljava/util/ArrayList;", "Lp3/a;", "Lkotlin/collections/ArrayList;", "Ljava/util/ArrayList;", "subscriptions", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class UserRulesEditorViewModel extends ViewModel {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Links links;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final FilteringManager filteringManager;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final DnsFilteringManager dnsFilteringManager;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final OutboundProxyManager outboundProxyManager;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final PrivateDnsConflictManager privateDnsConflictManager;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final ProtectionSettingsManager protectionSettingsManager;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public final Bus bus;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public final RealTimeLiveData<b> configurationLiveData;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public UserFilterType userRulesType;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final SerialWorkExecutor singleThread;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public final ArrayList<Subscription2> subscriptions;

    /* JADX INFO: renamed from: X2.b$a */
    /* JADX INFO: compiled from: UserRulesEditorViewModel.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class a extends FunctionReferenceImpl implements Function1<PrivateDnsConflict2, Unit> {
        public a(Object obj) {
            super(1, obj, UserRulesEditorViewModel.class, "onPrivateDnsConflict", "onPrivateDnsConflict(Lcom/adguard/mobile/multikit/common/dns/privatedns/PrivateDnsConflictEvent;)V", 0);
        }

        /* JADX INFO: renamed from: b */
        public final void m13417b(PrivateDnsConflict2 p10) {
            Intrinsics3.m34267g(p10, "p0");
            ((UserRulesEditorViewModel) this.receiver).m13412i(p10);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(PrivateDnsConflict2 privateDnsConflict2) {
            m13417b(privateDnsConflict2);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: X2.b$b */
    /* JADX INFO: compiled from: UserRulesEditorViewModel.kt */
    @Metadata(m34208d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0014\u0018\u00002\u00020\u0001BS\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007\u0012\u0018\u0010\u000b\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0007\u0012\u0004\u0012\u00020\n0\t\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0011\u001a\u0004\b\u0015\u0010\u0013R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00078\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0019\u001a\u0004\b\u0010\u0010\u001aR)\u0010\u000b\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0007\u0012\u0004\u0012\u00020\n0\t8\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001e\u001a\u0004\b\u0014\u0010\u001f¨\u0006 "}, m34209d2 = {"LX2/b$b;", "", "", "fragmentTitle", "fragmentSummary", "", "redirectToKbLink", "", "allRules", "Lkotlin/Function1;", "Le7/E;", "setAllRules", "LX4/a;", "colorStrategy", "<init>", "(IILjava/lang/String;Ljava/util/List;Lkotlin/jvm/functions/Function1;LX4/a;)V", "a", "I", DateTokenConverter.CONVERTER_KEY, "()I", "b", "c", "Ljava/lang/String;", "e", "()Ljava/lang/String;", "Ljava/util/List;", "()Ljava/util/List;", "Lkotlin/jvm/functions/Function1;", "f", "()Lkotlin/jvm/functions/Function1;", "LX4/a;", "()LX4/a;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class b {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final int fragmentTitle;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public final int fragmentSummary;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        public final String redirectToKbLink;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        public final List<String> allRules;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        public final Function1<List<String>, Unit> setAllRules;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata */
        public final ColorStrategy colorStrategy;

        /* JADX WARN: Multi-variable type inference failed */
        public b(@StringRes int i10, @StringRes int i11, String redirectToKbLink, List<String> allRules, Function1<? super List<String>, Unit> setAllRules, ColorStrategy colorStrategy) {
            Intrinsics3.m34267g(redirectToKbLink, "redirectToKbLink");
            Intrinsics3.m34267g(allRules, "allRules");
            Intrinsics3.m34267g(setAllRules, "setAllRules");
            Intrinsics3.m34267g(colorStrategy, "colorStrategy");
            this.fragmentTitle = i10;
            this.fragmentSummary = i11;
            this.redirectToKbLink = redirectToKbLink;
            this.allRules = allRules;
            this.setAllRules = setAllRules;
            this.colorStrategy = colorStrategy;
        }

        /* JADX INFO: renamed from: a */
        public final List<String> m13418a() {
            return this.allRules;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final ColorStrategy getColorStrategy() {
            return this.colorStrategy;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final int getFragmentSummary() {
            return this.fragmentSummary;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final int getFragmentTitle() {
            return this.fragmentTitle;
        }

        /* JADX INFO: renamed from: e, reason: from getter */
        public final String getRedirectToKbLink() {
            return this.redirectToKbLink;
        }

        /* JADX INFO: renamed from: f */
        public final Function1<List<String>, Unit> m13423f() {
            return this.setAllRules;
        }
    }

    /* JADX INFO: renamed from: X2.b$c */
    /* JADX INFO: compiled from: UserRulesEditorViewModel.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class c {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f12097a;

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
            f12097a = iArr;
        }
    }

    /* JADX INFO: renamed from: X2.b$d */
    /* JADX INFO: compiled from: UserRulesEditorViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class d extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ PrivateDnsConflict2 f12099i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(PrivateDnsConflict2 privateDnsConflict2) {
            super(0);
            this.f12099i = privateDnsConflict2;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            UserFilterType userFilterType = UserRulesEditorViewModel.this.userRulesType;
            UserFilterType userFilterType2 = UserFilterType.DnsFilter;
            if (userFilterType != userFilterType2) {
                return;
            }
            UserRulesEditorViewModel.this.m13416k(userFilterType2, this.f12099i.getConflict());
        }
    }

    /* JADX INFO: renamed from: X2.b$e */
    /* JADX INFO: compiled from: UserRulesEditorViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class e extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ UserFilterType f12101i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(UserFilterType userFilterType) {
            super(0);
            this.f12101i = userFilterType;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            UserRulesEditorViewModel.m13413l(UserRulesEditorViewModel.this, this.f12101i, null, 2, null);
        }
    }

    /* JADX INFO: renamed from: X2.b$f */
    /* JADX INFO: compiled from: UserRulesEditorViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"", "", "rules", "Le7/E;", "invoke", "(Ljava/util/List;)V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class f extends Lambda implements Function1<List<? extends String>, Unit> {
        public f() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(List<? extends String> list) {
            invoke2((List<String>) list);
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(List<String> rules) {
            Intrinsics3.m34267g(rules, "rules");
            HashSet hashSet = new HashSet();
            ArrayList arrayList = new ArrayList();
            UserRulesEditorViewModel userRulesEditorViewModel = UserRulesEditorViewModel.this;
            for (String str : rules) {
                if (userRulesEditorViewModel.m13411h(str)) {
                    arrayList.add(str);
                } else {
                    String lowerCase = str.toLowerCase(Locale.ROOT);
                    Intrinsics3.m34266f(lowerCase, "toLowerCase(...)");
                    if (hashSet.add(lowerCase)) {
                        arrayList.add(str);
                    }
                }
            }
            UserRulesEditorViewModel userRulesEditorViewModel2 = UserRulesEditorViewModel.this;
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : arrayList) {
                if (!userRulesEditorViewModel2.m13411h((String) obj)) {
                    arrayList2.add(obj);
                }
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap(_Ranges.m40819c(MapsJVM.m28274d(Iterables2.m28635x(arrayList2, 10)), 16));
            for (Object obj2 : arrayList2) {
                String lowerCase2 = ((String) obj2).toLowerCase(Locale.ROOT);
                Intrinsics3.m34266f(lowerCase2, "toLowerCase(...)");
                linkedHashMap.put(lowerCase2, obj2);
            }
            List<String> listMo16525c = UserRulesEditorViewModel.this.filteringManager.mo16525c();
            ArrayList<String> arrayList3 = new ArrayList();
            for (Object obj3 : listMo16525c) {
                String lowerCase3 = ((String) obj3).toLowerCase(Locale.ROOT);
                Intrinsics3.m34266f(lowerCase3, "toLowerCase(...)");
                if (linkedHashMap.containsKey(lowerCase3)) {
                    arrayList3.add(obj3);
                }
            }
            ArrayList arrayList4 = new ArrayList(Iterables2.m28635x(arrayList3, 10));
            for (String str2 : arrayList3) {
                String lowerCase4 = str2.toLowerCase(Locale.ROOT);
                Intrinsics3.m34266f(lowerCase4, "toLowerCase(...)");
                String str3 = (String) linkedHashMap.get(lowerCase4);
                if (str3 != null) {
                    str2 = str3;
                }
                arrayList4.add(str2);
            }
            UserRulesEditorViewModel.this.filteringManager.mo16520b1(arrayList, arrayList4);
        }
    }

    /* JADX INFO: renamed from: X2.b$g */
    /* JADX INFO: compiled from: UserRulesEditorViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"", "", "rules", "Le7/E;", "invoke", "(Ljava/util/List;)V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class g extends Lambda implements Function1<List<? extends String>, Unit> {
        public g() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(List<? extends String> list) {
            invoke2((List<String>) list);
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(List<String> rules) {
            Intrinsics3.m34267g(rules, "rules");
            HashSet hashSet = new HashSet();
            ArrayList arrayList = new ArrayList();
            UserRulesEditorViewModel userRulesEditorViewModel = UserRulesEditorViewModel.this;
            for (String str : rules) {
                if (userRulesEditorViewModel.m13411h(str)) {
                    arrayList.add(str);
                } else {
                    String lowerCase = str.toLowerCase(Locale.ROOT);
                    Intrinsics3.m34266f(lowerCase, "toLowerCase(...)");
                    if (hashSet.add(lowerCase)) {
                        arrayList.add(str);
                    }
                }
            }
            UserRulesEditorViewModel userRulesEditorViewModel2 = UserRulesEditorViewModel.this;
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : arrayList) {
                if (!userRulesEditorViewModel2.m13411h((String) obj)) {
                    arrayList2.add(obj);
                }
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap(_Ranges.m40819c(MapsJVM.m28274d(Iterables2.m28635x(arrayList2, 10)), 16));
            for (Object obj2 : arrayList2) {
                String lowerCase2 = ((String) obj2).toLowerCase(Locale.ROOT);
                Intrinsics3.m34266f(lowerCase2, "toLowerCase(...)");
                linkedHashMap.put(lowerCase2, obj2);
            }
            List<String> listMo40086c = UserRulesEditorViewModel.this.dnsFilteringManager.mo40086c();
            ArrayList<String> arrayList3 = new ArrayList();
            for (Object obj3 : listMo40086c) {
                String lowerCase3 = ((String) obj3).toLowerCase(Locale.ROOT);
                Intrinsics3.m34266f(lowerCase3, "toLowerCase(...)");
                if (linkedHashMap.containsKey(lowerCase3)) {
                    arrayList3.add(obj3);
                }
            }
            ArrayList arrayList4 = new ArrayList(Iterables2.m28635x(arrayList3, 10));
            for (String str2 : arrayList3) {
                String lowerCase4 = str2.toLowerCase(Locale.ROOT);
                Intrinsics3.m34266f(lowerCase4, "toLowerCase(...)");
                String str3 = (String) linkedHashMap.get(lowerCase4);
                if (str3 != null) {
                    str2 = str3;
                }
                arrayList4.add(str2);
            }
            UserRulesEditorViewModel.this.dnsFilteringManager.mo40084b1(arrayList, arrayList4);
        }
    }

    public UserRulesEditorViewModel(Links links, FilteringManager filteringManager, DnsFilteringManager dnsFilteringManager, OutboundProxyManager outboundProxyManager, PrivateDnsConflictManager privateDnsConflictManager, ProtectionSettingsManager protectionSettingsManager, Bus bus, Threading threading) {
        Intrinsics3.m34267g(links, "links");
        Intrinsics3.m34267g(filteringManager, "filteringManager");
        Intrinsics3.m34267g(dnsFilteringManager, "dnsFilteringManager");
        Intrinsics3.m34267g(outboundProxyManager, "outboundProxyManager");
        Intrinsics3.m34267g(privateDnsConflictManager, "privateDnsConflictManager");
        Intrinsics3.m34267g(protectionSettingsManager, "protectionSettingsManager");
        Intrinsics3.m34267g(bus, "bus");
        Intrinsics3.m34267g(threading, "threading");
        this.links = links;
        this.filteringManager = filteringManager;
        this.dnsFilteringManager = dnsFilteringManager;
        this.outboundProxyManager = outboundProxyManager;
        this.privateDnsConflictManager = privateDnsConflictManager;
        this.protectionSettingsManager = protectionSettingsManager;
        this.bus = bus;
        this.configurationLiveData = new RealTimeLiveData<>();
        this.singleThread = threading.mo34954b("user-rules-editor-view-model");
        ArrayList<Subscription2> arrayList = new ArrayList<>();
        this.subscriptions = arrayList;
        arrayList.add(bus.mo35002b(Reflection.m34216b(PrivateDnsConflict2.class), false, false, true, new a(this)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h */
    public final boolean m13411h(String rule) {
        return StringsJVM.m8988K(rule, "!", false, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i */
    public final void m13412i(PrivateDnsConflict2 event) {
        this.singleThread.mo34931d(new d(event));
    }

    /* JADX INFO: renamed from: l */
    public static /* synthetic */ void m13413l(UserRulesEditorViewModel userRulesEditorViewModel, UserFilterType userFilterType, PrivateDnsConflict privateDnsConflict, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            privateDnsConflict = null;
        }
        userRulesEditorViewModel.m13416k(userFilterType, privateDnsConflict);
    }

    /* JADX INFO: renamed from: g */
    public final RealTimeLiveData<b> m13414g() {
        return this.configurationLiveData;
    }

    /* JADX INFO: renamed from: j */
    public final void m13415j(UserFilterType type) {
        Intrinsics3.m34267g(type, "type");
        this.singleThread.mo34931d(new e(type));
    }

    /* JADX INFO: renamed from: k */
    public final void m13416k(UserFilterType type, PrivateDnsConflict privateDnsConflict) {
        b bVar;
        boolean z9;
        OutboundProxy.Settings settings;
        this.userRulesType = type;
        int i10 = c.f12097a[type.ordinal()];
        if (i10 == 1) {
            bVar = new b(C7996l.f30594wF, C7996l.f30551vF, this.links.mo1641c(), this.filteringManager.mo16515a(), new f(), ViewColorStrategyExtensions.m13529j(this.filteringManager.mo16530d()));
        } else {
            if (i10 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            OutboundProxy outboundProxyMo4578h5 = this.outboundProxyManager.mo4578h5();
            boolean z10 = outboundProxyMo4578h5 != null && (settings = outboundProxyMo4578h5.getSettings()) != null && settings.getFakeDnsEnabled() && this.outboundProxyManager.mo4575f0();
            boolean z11 = this.protectionSettingsManager.mo13726w3() == RoutingMode.ManualProxy;
            boolean zMo40089d2 = this.dnsFilteringManager.mo40089d2();
            if (privateDnsConflict == null) {
                privateDnsConflict = PrivateDnsConflictManager.a.m39504a(this.privateDnsConflictManager, false, 1, null);
            }
            if (privateDnsConflict instanceof PrivateDnsConflict.None) {
                z9 = false;
            } else {
                if (!(privateDnsConflict instanceof PrivateDnsConflict.Detected)) {
                    throw new NoWhenBranchMatchedException();
                }
                z9 = true;
            }
            bVar = new b(C7996l.f28584B5, C7996l.f28541A5, this.links.mo1630T(), this.dnsFilteringManager.mo40081a(), new g(), ViewColorStrategyExtensions.m13529j((z10 || z11 || z9 || !zMo40089d2) ? false : true));
        }
        this.configurationLiveData.postValue(bVar);
    }

    @Override // androidx.p562lifecycle.ViewModel
    public void onCleared() {
        super.onCleared();
        Bus.a.m35008c(this.bus, this.subscriptions, false, 2, null);
    }
}
