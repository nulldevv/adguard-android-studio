package p251b2;

import android.os.Bundle;
import androidx.p516lifecycle.ViewModel;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.android.management.filtering.FilteringManager;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import p016B6.InterfaceC0107a;
import p197V7.StringsJVM;
import p261c2.UserFilterType;
import p376m6.NoWhenBranchMatchedException;
import p376m6.Unit;
import p386n6.Iterables2;
import p402p2.SerialWorkExecutor;
import p402p2.Threading;
import p402p2.WorkExecutor2;
import p456u6.EnumEntries;
import p456u6.EnumEntries2;
import p469w.DnsFilteringManager;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: b2.d, reason: use source file name */
/* JADX INFO: compiled from: TvAddUserRuleViewModel.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001:\u0001!B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\u000f\u001a\u00020\u000e2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\u0014\u0010\u0015J\r\u0010\u0016\u001a\u00020\u0013¢\u0006\u0004\b\u0016\u0010\u0017J;\u0010\u001c\u001a\u00020\u000e2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\n0\u00182\u0012\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00130\u001aH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001f\u0010 R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R(\u0010*\u001a\u0004\u0018\u00010\u00112\b\u0010%\u001a\u0004\u0018\u00010\u00118\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)R\u0014\u0010-\u001a\u00020+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010,¨\u0006."}, m19802d2 = {"Lb2/d;", "Landroidx/lifecycle/ViewModel;", "Lcom/adguard/android/management/filtering/a;", "filteringManager", "Lw/b;", "dnsFilteringManager", "Lp2/M;", "threading", "<init>", "(Lcom/adguard/android/management/filtering/a;Lw/b;Lp2/M;)V", "", "rule", "Lc2/a;", "type", "Lb2/d$a;", "e", "(Ljava/lang/String;Lc2/a;)Lb2/d$a;", "Landroid/os/Bundle;", "bundle", "Lm6/E;", IntegerTokenConverter.CONVERTER_KEY, "(Landroid/os/Bundle;)V", "f", "()V", "", "allRules", "Lkotlin/Function1;", "addRule", DateTokenConverter.CONVERTER_KEY, "(Ljava/lang/String;Ljava/util/List;Lkotlin/jvm/functions/Function1;)Lb2/d$a;", "", "h", "(Ljava/lang/String;)Z", "a", "Lcom/adguard/android/management/filtering/a;", "b", "Lw/b;", "<set-?>", "c", "Landroid/os/Bundle;", "g", "()Landroid/os/Bundle;", "savedInstanceState", "Lp2/K;", "Lp2/K;", "singleThread", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class TvAddUserRuleViewModel extends ViewModel {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final FilteringManager filteringManager;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final DnsFilteringManager dnsFilteringManager;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public Bundle savedInstanceState;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final SerialWorkExecutor singleThread;

    /* JADX INFO: renamed from: b2.d$a */
    /* JADX INFO: compiled from: TvAddUserRuleViewModel.kt */
    @Metadata(m19801d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, m19802d2 = {"Lb2/d$a;", "", "<init>", "()V", "a", "b", "Lb2/d$a$a;", "Lb2/d$a$b;", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static abstract class a {

        /* JADX INFO: renamed from: b2.d$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: TvAddUserRuleViewModel.kt */
        @Metadata(m19801d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0006B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b¨\u0006\t"}, m19802d2 = {"Lb2/d$a$a;", "Lb2/d$a;", "Lb2/d$a$a$a;", "reason", "<init>", "(Lb2/d$a$a$a;)V", "a", "Lb2/d$a$a$a;", "()Lb2/d$a$a$a;", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
        public static final class C7755a extends a {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata */
            public final EnumC7756a reason;

            /* JADX INFO: renamed from: b2.d$a$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: TvAddUserRuleViewModel.kt */
            @Metadata(m19801d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, m19802d2 = {"Lb2/d$a$a$a;", "", "<init>", "(Ljava/lang/String;I)V", "Empty", "Duplicate", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
            public enum EnumC7756a {
                Empty,
                Duplicate;

                private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntries2.m25252a(values());

                public static EnumEntries<EnumC7756a> getEntries() {
                    return $ENTRIES;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C7755a(EnumC7756a reason) {
                super(null);
                Intrinsics.m19859f(reason, "reason");
                this.reason = reason;
            }

            /* JADX INFO: renamed from: a, reason: from getter */
            public final EnumC7756a getReason() {
                return this.reason;
            }
        }

        /* JADX INFO: renamed from: b2.d$a$b */
        /* JADX INFO: compiled from: TvAddUserRuleViewModel.kt */
        @Metadata(m19801d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m19802d2 = {"Lb2/d$a$b;", "Lb2/d$a;", "<init>", "()V", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
        public static final class b extends a {

            /* JADX INFO: renamed from: a */
            public static final b f7978a = new b();

            public b() {
                super(null);
            }
        }

        public a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: b2.d$b */
    /* JADX INFO: compiled from: TvAddUserRuleViewModel.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lb2/d$a;", "a", "()Lb2/d$a;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class b extends Lambda implements InterfaceC0107a<a> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ UserFilterType f7979e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ TvAddUserRuleViewModel f7980i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ String f7981j;

        /* JADX INFO: renamed from: b2.d$b$a */
        /* JADX INFO: compiled from: TvAddUserRuleViewModel.kt */
        @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"", "it", "Lm6/E;", "a", "(Ljava/lang/String;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<String, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ TvAddUserRuleViewModel f7982e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(TvAddUserRuleViewModel tvAddUserRuleViewModel) {
                super(1);
                this.f7982e = tvAddUserRuleViewModel;
            }

            /* JADX INFO: renamed from: a */
            public final void m9762a(String it) {
                Intrinsics.m19859f(it, "it");
                this.f7982e.filteringManager.mo10497t(it);
            }

            @Override // p522kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(String str) {
                m9762a(str);
                return Unit.f18551a;
            }
        }

        /* JADX INFO: renamed from: b2.d$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: TvAddUserRuleViewModel.kt */
        @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"", "it", "Lm6/E;", "a", "(Ljava/lang/String;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class C7757b extends Lambda implements Function1<String, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ TvAddUserRuleViewModel f7983e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C7757b(TvAddUserRuleViewModel tvAddUserRuleViewModel) {
                super(1);
                this.f7983e = tvAddUserRuleViewModel;
            }

            /* JADX INFO: renamed from: a */
            public final void m9763a(String it) {
                Intrinsics.m19859f(it, "it");
                this.f7983e.dnsFilteringManager.mo25506t(it);
            }

            @Override // p522kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(String str) {
                m9763a(str);
                return Unit.f18551a;
            }
        }

        /* JADX INFO: renamed from: b2.d$b$c */
        /* JADX INFO: compiled from: TvAddUserRuleViewModel.kt */
        @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
        public /* synthetic */ class c {

            /* JADX INFO: renamed from: a */
            public static final /* synthetic */ int[] f7984a;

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
                f7984a = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(UserFilterType userFilterType, TvAddUserRuleViewModel tvAddUserRuleViewModel, String str) {
            super(0);
            this.f7979e = userFilterType;
            this.f7980i = tvAddUserRuleViewModel;
            this.f7981j = str;
        }

        @Override // p016B6.InterfaceC0107a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final a invoke() {
            int i9 = c.f7984a[this.f7979e.ordinal()];
            if (i9 == 1) {
                TvAddUserRuleViewModel tvAddUserRuleViewModel = this.f7980i;
                return tvAddUserRuleViewModel.m9754d(this.f7981j, tvAddUserRuleViewModel.filteringManager.mo10484a(), new a(this.f7980i));
            }
            if (i9 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            TvAddUserRuleViewModel tvAddUserRuleViewModel2 = this.f7980i;
            return tvAddUserRuleViewModel2.m9754d(this.f7981j, tvAddUserRuleViewModel2.dnsFilteringManager.mo25496a(), new C7757b(this.f7980i));
        }
    }

    public TvAddUserRuleViewModel(FilteringManager filteringManager, DnsFilteringManager dnsFilteringManager, Threading threading) {
        Intrinsics.m19859f(filteringManager, "filteringManager");
        Intrinsics.m19859f(dnsFilteringManager, "dnsFilteringManager");
        Intrinsics.m19859f(threading, "threading");
        this.filteringManager = filteringManager;
        this.dnsFilteringManager = dnsFilteringManager;
        this.singleThread = threading.mo22973b("tv-add-user-rule-view-model");
    }

    /* JADX INFO: renamed from: d */
    public final a m9754d(String rule, List<String> allRules, Function1<? super String, Unit> addRule) {
        if (rule == null || StringsJVM.m7143y(rule)) {
            return new a.C7755a(a.C7755a.EnumC7756a.Empty);
        }
        String lowerCase = rule.toLowerCase(Locale.ROOT);
        Intrinsics.m19858e(lowerCase, "toLowerCase(...)");
        ArrayList arrayList = new ArrayList(Iterables2.m22336x(allRules, 10));
        Iterator<T> it = allRules.iterator();
        while (it.hasNext()) {
            String lowerCase2 = ((String) it.next()).toLowerCase(Locale.ROOT);
            Intrinsics.m19858e(lowerCase2, "toLowerCase(...)");
            arrayList.add(lowerCase2);
        }
        if (arrayList.contains(lowerCase) && !m9758h(rule)) {
            return new a.C7755a(a.C7755a.EnumC7756a.Duplicate);
        }
        addRule.invoke(rule);
        return a.b.f7978a;
    }

    /* JADX INFO: renamed from: e */
    public final a m9755e(String rule, UserFilterType type) {
        Intrinsics.m19859f(type, "type");
        return (a) WorkExecutor2.m23010a(this.singleThread, new b(type, this, rule)).m23065c();
    }

    /* JADX INFO: renamed from: f */
    public final void m9756f() {
        this.savedInstanceState = null;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final Bundle getSavedInstanceState() {
        return this.savedInstanceState;
    }

    /* JADX INFO: renamed from: h */
    public final boolean m9758h(String rule) {
        return StringsJVM.m7134K(rule, "!", false, 2, null);
    }

    /* JADX INFO: renamed from: i */
    public final void m9759i(Bundle bundle) {
        this.savedInstanceState = bundle;
    }
}
