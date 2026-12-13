package p554I2;

import android.graphics.drawable.Drawable;
import android.util.Patterns;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.android.management.filtering.FilteringManager;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Locale;
import p026C5.OptionalHolder;
import p032D1.Links;
import p094J3.EventsManager;
import p100K.IconsProvider;
import p126M5.TelemetryViewModel;
import p139N8.Strings2;
import p139N8.StringsJVM;
import p139N8._Strings;
import p223W2.AppsAndCompaniesStatisticsAssistant;
import p235X4.ColorStrategy;
import p235X4.ViewColorStrategyExtensions;
import p288c1.StatisticsManager;
import p323e7.Tuples;
import p323e7.Tuples3;
import p323e7.Unit;
import p334f7.Iterables2;
import p334f7._Collections;
import p343g5.RealTimeLiveData;
import p407m3.Future;
import p407m3.SerialWorkExecutor;
import p407m3.Threading;
import p407m3.WorkExecutor2;
import p411m7.EnumEntries;
import p411m7.EnumEntries2;
import p482t1.Company;
import p488t7.InterfaceC10177a;
import p528x3.CharSequenceExtensions3;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: I2.g, reason: use source file name */
/* JADX INFO: compiled from: AllowListViewModel.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\u009c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0002Y:B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0013\u001a\u00020\u0010¢\u0006\u0004\b\u0013\u0010\u0012J\u0015\u0010\u0016\u001a\u00020\u00102\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017J%\u0010\u001c\u001a\u00020\u00102\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u001c\u0010\u001dJ-\u0010\"\u001a\b\u0012\u0004\u0012\u00020!0 2\u0006\u0010\u001e\u001a\u00020\u001a2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001a2\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\"\u0010#J\u001d\u0010%\u001a\b\u0012\u0004\u0012\u00020!0 2\b\u0010$\u001a\u0004\u0018\u00010\u001a¢\u0006\u0004\b%\u0010&J)\u0010)\u001a\u00020\u00102\u0006\u0010\u001b\u001a\u00020\u001a2\u0012\u0010(\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00100'¢\u0006\u0004\b)\u0010*J\u001d\u0010+\u001a\u00020\u00102\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b+\u0010,J\r\u0010-\u001a\u00020\u0014¢\u0006\u0004\b-\u0010.J\r\u0010/\u001a\u00020\u0014¢\u0006\u0004\b/\u0010.J\r\u00100\u001a\u00020\u0014¢\u0006\u0004\b0\u0010.J+\u00104\u001a\u00020\u00102\u0006\u00101\u001a\u00020\u001a2\u0014\u00103\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u000102\u0012\u0004\u0012\u00020\u00100'¢\u0006\u0004\b4\u0010*J%\u00108\u001a\u0010\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u000207\u0018\u0001062\u0006\u00105\u001a\u00020\u001aH\u0002¢\u0006\u0004\b8\u00109R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u0010;R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u0010=R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b>\u0010?R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b@\u0010AR#\u0010I\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020D0C0B8\u0006¢\u0006\f\n\u0004\bE\u0010F\u001a\u0004\bG\u0010HR\u001a\u0010L\u001a\b\u0012\u0004\u0012\u00020D0C8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bJ\u0010KR\u0014\u0010O\u001a\u00020M8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010NR\u0014\u0010R\u001a\u00020P8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u0010QR\u0017\u0010V\u001a\b\u0012\u0004\u0012\u00020\u001a0S8F¢\u0006\u0006\u001a\u0004\bT\u0010UR\u0017\u0010X\u001a\b\u0012\u0004\u0012\u00020\u001a0S8F¢\u0006\u0006\u001a\u0004\bW\u0010U¨\u0006Z"}, m34209d2 = {"LI2/g;", "LM5/a;", "Lcom/adguard/android/management/filtering/a;", "filteringManager", "LK/a;", "iconsProvider", "LD1/h;", "links", "Lc1/n;", "statisticsManager", "LJ3/t;", "eventsManager", "Lm3/N;", "threading", "<init>", "(Lcom/adguard/android/management/filtering/a;LK/a;LD1/h;Lc1/n;LJ3/t;Lm3/N;)V", "Le7/E;", "s", "()V", "r", "", "enabled", "v", "(Z)V", "", "idx", "", "rule", "u", "(ILjava/lang/String;Z)V", "oldDomain", "newDomain", "Lm3/s;", "LI2/g$a;", "l", "(Ljava/lang/String;Ljava/lang/String;Z)Lm3/s;", "domain", "h", "(Ljava/lang/String;)Lm3/s;", "Lkotlin/Function1;", "payload", "t", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "w", "(Ljava/lang/String;Z)V", "m", "()Z", "k", "j", "host", "Landroid/graphics/drawable/Drawable;", "block", "q", "serverAddress", "Le7/n;", "Lt1/c;", IntegerTokenConverter.CONVERTER_KEY, "(Ljava/lang/String;)Le7/n;", "b", "Lcom/adguard/android/management/filtering/a;", "c", "LK/a;", DateTokenConverter.CONVERTER_KEY, "LD1/h;", "e", "Lc1/n;", "Lg5/l;", "LC5/b;", "LI2/g$b;", "f", "Lg5/l;", "o", "()Lg5/l;", "configurationLiveData", "g", "LC5/b;", "configurationHolder", "Lm3/L;", "Lm3/L;", "singleThread", "LW2/c;", "LW2/c;", "assistant", "", "n", "()Ljava/util/List;", "allowList", "p", "disabledAllowList", "a", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class AllowListViewModel extends TelemetryViewModel {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final FilteringManager filteringManager;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final IconsProvider iconsProvider;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final Links links;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final StatisticsManager statisticsManager;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final RealTimeLiveData<OptionalHolder<b>> configurationLiveData;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public final OptionalHolder<b> configurationHolder;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public final SerialWorkExecutor singleThread;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final AppsAndCompaniesStatisticsAssistant assistant;

    /* JADX INFO: renamed from: I2.g$a */
    /* JADX INFO: compiled from: AllowListViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, m34209d2 = {"LI2/g$a;", "", "<init>", "(Ljava/lang/String;I)V", "EmptyFieldError", "DuplicateError", "SameValueError", "NotValidError", "Added", "Edited", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public enum a {
        EmptyFieldError,
        DuplicateError,
        SameValueError,
        NotValidError,
        Added,
        Edited;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntries2.m35125a(values());

        public static EnumEntries<a> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: renamed from: I2.g$b */
    /* JADX INFO: compiled from: AllowListViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\b\u0010\nR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\u000b\u0010\r¨\u0006\u000e"}, m34209d2 = {"LI2/g$b;", "", "", "allowListEnabled", "LX4/a;", "colorStrategy", "<init>", "(ZLX4/a;)V", "a", "Z", "()Z", "b", "LX4/a;", "()LX4/a;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class b {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final boolean allowListEnabled;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public final ColorStrategy colorStrategy;

        public b(boolean z9, ColorStrategy colorStrategy) {
            Intrinsics3.m34267g(colorStrategy, "colorStrategy");
            this.allowListEnabled = z9;
            this.colorStrategy = colorStrategy;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final boolean getAllowListEnabled() {
            return this.allowListEnabled;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final ColorStrategy getColorStrategy() {
            return this.colorStrategy;
        }
    }

    /* JADX INFO: renamed from: I2.g$c */
    /* JADX INFO: compiled from: AllowListViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"LI2/g$a;", "a", "()LI2/g$a;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class c extends Lambda implements InterfaceC10177a<a> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f4686e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ AllowListViewModel f4687i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(String str, AllowListViewModel allowListViewModel) {
            super(0);
            this.f4686e = str;
            this.f4687i = allowListViewModel;
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final a invoke() {
            String str = this.f4686e;
            if (str == null || StringsJVM.m8997y(str)) {
                return a.EmptyFieldError;
            }
            if (!Patterns.DOMAIN_NAME.matcher(this.f4686e).matches()) {
                return a.NotValidError;
            }
            List<String> listM5706n = this.f4687i.m5706n();
            ArrayList arrayList = new ArrayList(Iterables2.m28635x(listM5706n, 10));
            Iterator<T> it = listM5706n.iterator();
            while (it.hasNext()) {
                String lowerCase = ((String) it.next()).toLowerCase(Locale.ROOT);
                Intrinsics3.m34266f(lowerCase, "toLowerCase(...)");
                arrayList.add(lowerCase);
            }
            String lowerCase2 = this.f4686e.toLowerCase(Locale.ROOT);
            Intrinsics3.m34266f(lowerCase2, "toLowerCase(...)");
            if (arrayList.contains(lowerCase2)) {
                return a.DuplicateError;
            }
            listM5706n.add(this.f4686e);
            this.f4687i.filteringManager.mo16586v9(_Collections.m28223u0(listM5706n, "\n", null, null, 0, null, null, 62, null));
            return a.Added;
        }
    }

    /* JADX INFO: renamed from: I2.g$d */
    /* JADX INFO: compiled from: AllowListViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class d extends Lambda implements InterfaceC10177a<Boolean> {
        public d() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final Boolean invoke() {
            if (AllowListViewModel.this.filteringManager.mo16471D8().length() == 0) {
                return Boolean.FALSE;
            }
            AllowListViewModel.this.filteringManager.mo16502R1("");
            AllowListViewModel.this.filteringManager.mo16586v9("");
            return Boolean.TRUE;
        }
    }

    /* JADX INFO: renamed from: I2.g$e */
    /* JADX INFO: compiled from: AllowListViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class e extends Lambda implements InterfaceC10177a<Boolean> {
        public e() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final Boolean invoke() {
            if (Intrinsics3.m34262b(AllowListViewModel.this.filteringManager.mo16591x3(), AllowListViewModel.this.filteringManager.mo16471D8())) {
                return Boolean.FALSE;
            }
            AllowListViewModel.this.filteringManager.mo16502R1(AllowListViewModel.this.filteringManager.mo16471D8());
            return Boolean.TRUE;
        }
    }

    /* JADX INFO: renamed from: I2.g$f */
    /* JADX INFO: compiled from: AllowListViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"LI2/g$a;", "a", "()LI2/g$a;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class f extends Lambda implements InterfaceC10177a<a> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f4690e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ String f4691i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ AllowListViewModel f4692j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ boolean f4693k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(String str, String str2, AllowListViewModel allowListViewModel, boolean z9) {
            super(0);
            this.f4690e = str;
            this.f4691i = str2;
            this.f4692j = allowListViewModel;
            this.f4693k = z9;
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final a invoke() {
            String str = this.f4690e;
            if (str == null || StringsJVM.m8997y(str)) {
                return a.EmptyFieldError;
            }
            if (!Patterns.DOMAIN_NAME.matcher(this.f4690e).matches()) {
                return a.NotValidError;
            }
            if (Intrinsics3.m34262b(this.f4690e, this.f4691i)) {
                return a.SameValueError;
            }
            List<String> listM5706n = this.f4692j.m5706n();
            ArrayList arrayList = new ArrayList(Iterables2.m28635x(listM5706n, 10));
            Iterator<T> it = listM5706n.iterator();
            while (it.hasNext()) {
                String lowerCase = ((String) it.next()).toLowerCase(Locale.ROOT);
                Intrinsics3.m34266f(lowerCase, "toLowerCase(...)");
                arrayList.add(lowerCase);
            }
            String lowerCase2 = this.f4690e.toLowerCase(Locale.ROOT);
            Intrinsics3.m34266f(lowerCase2, "toLowerCase(...)");
            if (arrayList.contains(lowerCase2)) {
                return a.DuplicateError;
            }
            try {
                int iIndexOf = listM5706n.indexOf(this.f4691i);
                listM5706n.remove(iIndexOf);
                listM5706n.add(iIndexOf, this.f4690e);
            } catch (Throwable unused) {
                listM5706n.remove(this.f4691i);
                listM5706n.add(this.f4690e);
            }
            if (!this.f4693k) {
                this.f4692j.filteringManager.mo16502R1(_Collections.m28223u0(_Collections.m28175I0(_Collections.m28171E0(this.f4692j.m5708p(), this.f4691i), this.f4690e), "\n", null, null, 0, null, null, 62, null));
            }
            this.f4692j.filteringManager.mo16586v9(_Collections.m28223u0(listM5706n, "\n", null, null, 0, null, null, 62, null));
            return a.Edited;
        }
    }

    /* JADX INFO: renamed from: I2.g$g */
    /* JADX INFO: compiled from: AllowListViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class g extends Lambda implements InterfaceC10177a<Boolean> {
        public g() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final Boolean invoke() {
            if (AllowListViewModel.this.filteringManager.mo16591x3().length() == 0) {
                return Boolean.FALSE;
            }
            AllowListViewModel.this.filteringManager.mo16502R1("");
            return Boolean.TRUE;
        }
    }

    /* JADX INFO: renamed from: I2.g$h */
    /* JADX INFO: compiled from: AllowListViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class h extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ String f4696i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ Function1<Drawable, Unit> f4697j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public h(String str, Function1<? super Drawable, Unit> function1) {
            super(0);
            this.f4696i = str;
            this.f4697j = function1;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            Tuples tuplesM5701i = AllowListViewModel.this.m5701i(this.f4696i);
            if (tuplesM5701i == null) {
                AllowListViewModel.this.iconsProvider.m7005f(this.f4696i, null, this.f4697j);
                return;
            }
            AllowListViewModel allowListViewModel = AllowListViewModel.this;
            Function1<Drawable, Unit> function1 = this.f4697j;
            String str = (String) tuplesM5701i.m27664a();
            allowListViewModel.iconsProvider.m7005f(((Company) tuplesM5701i.m27665b()).getName(), allowListViewModel.assistant.m12866g(str), function1);
        }
    }

    /* JADX INFO: renamed from: I2.g$i */
    /* JADX INFO: compiled from: AllowListViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class i extends Lambda implements InterfaceC10177a<Unit> {
        public i() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            AllowListViewModel.this.m5699s();
        }
    }

    /* JADX INFO: renamed from: I2.g$j */
    /* JADX INFO: compiled from: AllowListViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class j extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ String f4700i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ Function1<Integer, Unit> f4701j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public j(String str, Function1<? super Integer, Unit> function1) {
            super(0);
            this.f4700i = str;
            this.f4701j = function1;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            List<String> listM5706n = AllowListViewModel.this.m5706n();
            int iIndexOf = listM5706n.indexOf(this.f4700i);
            AllowListViewModel.this.filteringManager.mo16586v9(_Collections.m28223u0(_Collections.m28171E0(listM5706n, this.f4700i), "\n", null, null, 0, null, null, 62, null));
            AllowListViewModel.this.filteringManager.mo16502R1(_Collections.m28223u0(_Collections.m28171E0(AllowListViewModel.this.m5708p(), this.f4700i), "\n", null, null, 0, null, null, 62, null));
            this.f4701j.invoke(Integer.valueOf(iIndexOf));
        }
    }

    /* JADX INFO: renamed from: I2.g$k */
    /* JADX INFO: compiled from: AllowListViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class k extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ int f4703i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ String f4704j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ boolean f4705k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public k(int i10, String str, boolean z9) {
            super(0);
            this.f4703i = i10;
            this.f4704j = str;
            this.f4705k = z9;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX WARN: Code duplicated, block: B:6:0x0013  */
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            int size;
            List<String> listM5706n = AllowListViewModel.this.m5706n();
            if (this.f4703i != -1) {
                int size2 = listM5706n.size();
                size = this.f4703i;
                if (size2 <= size) {
                    size = listM5706n.size();
                }
            } else {
                size = listM5706n.size();
            }
            listM5706n.add(size, this.f4704j);
            AllowListViewModel.this.filteringManager.mo16586v9(_Collections.m28223u0(listM5706n, "\n", null, null, 0, null, null, 62, null));
            if (this.f4705k) {
                return;
            }
            AllowListViewModel.this.filteringManager.mo16502R1(_Collections.m28223u0(_Collections.m28175I0(AllowListViewModel.this.m5708p(), this.f4704j), "\n", null, null, 0, null, null, 62, null));
        }
    }

    /* JADX INFO: renamed from: I2.g$l */
    /* JADX INFO: compiled from: AllowListViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class l extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ boolean f4707i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public l(boolean z9) {
            super(0);
            this.f4707i = z9;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            AllowListViewModel.this.filteringManager.mo16479G5(this.f4707i);
            AllowListViewModel.this.m5699s();
        }
    }

    /* JADX INFO: renamed from: I2.g$m */
    /* JADX INFO: compiled from: AllowListViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class m extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ String f4709i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ boolean f4710j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public m(String str, boolean z9) {
            super(0);
            this.f4709i = str;
            this.f4710j = z9;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            List<String> listM5708p = AllowListViewModel.this.m5708p();
            boolean z9 = !listM5708p.contains(this.f4709i);
            boolean z10 = this.f4710j;
            if (z9 == z10) {
                return;
            }
            if (z10) {
                listM5708p.remove(this.f4709i);
            } else {
                listM5708p.add(this.f4709i);
            }
            AllowListViewModel.this.filteringManager.mo16502R1(_Collections.m28223u0(listM5708p, "\n", null, null, 0, null, null, 62, null));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AllowListViewModel(FilteringManager filteringManager, IconsProvider iconsProvider, Links links, StatisticsManager statisticsManager, EventsManager eventsManager, Threading threading) {
        super(eventsManager);
        Intrinsics3.m34267g(filteringManager, "filteringManager");
        Intrinsics3.m34267g(iconsProvider, "iconsProvider");
        Intrinsics3.m34267g(links, "links");
        Intrinsics3.m34267g(statisticsManager, "statisticsManager");
        Intrinsics3.m34267g(eventsManager, "eventsManager");
        Intrinsics3.m34267g(threading, "threading");
        this.filteringManager = filteringManager;
        this.iconsProvider = iconsProvider;
        this.links = links;
        this.statisticsManager = statisticsManager;
        this.configurationLiveData = new RealTimeLiveData<>();
        this.configurationHolder = new OptionalHolder<>(null, 1, null);
        this.singleThread = threading.mo34954b("allow-list-view-model");
        this.assistant = new AppsAndCompaniesStatisticsAssistant(links.mo1619I(), statisticsManager.m16126G());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: s */
    public final void m5699s() {
        boolean zMo16546j = this.filteringManager.mo16546j();
        this.configurationHolder.m1367e(new b(zMo16546j, ViewColorStrategyExtensions.m13529j(zMo16546j)));
        this.configurationLiveData.postValue(this.configurationHolder);
    }

    /* JADX INFO: renamed from: h */
    public final Future<a> m5700h(String domain) {
        return WorkExecutor2.m34992a(this.singleThread, new c(domain, this));
    }

    /* JADX INFO: renamed from: i */
    public final Tuples<String, Company> m5701i(String serverAddress) {
        Character chM8829l1 = _Strings.m8829l1(serverAddress);
        if (chM8829l1 != null && chM8829l1.charValue() == '.') {
            serverAddress = _Strings.m8826i1(serverAddress, 1);
        }
        List listM9001C0 = Strings2.m9001C0(serverAddress, new char[]{CoreConstants.DOT}, false, 0, 6, null);
        ArrayList<String> arrayList = new ArrayList();
        if (!listM9001C0.isEmpty()) {
            ListIterator listIterator = listM9001C0.listIterator(listM9001C0.size());
            while (listIterator.hasPrevious()) {
                String str = (String) listIterator.previous();
                String str2 = (String) _Collections.m28216n0(arrayList);
                if (str2 != null) {
                    arrayList.add(0, str + "." + str2);
                } else {
                    arrayList.add(str);
                }
            }
        }
        for (String str3 : arrayList) {
            Company company = this.statisticsManager.m16126G().get(str3);
            if (company != null) {
                return Tuples3.m27680a(str3, company);
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: j */
    public final boolean m5702j() {
        return ((Boolean) WorkExecutor2.m34992a(this.singleThread, new d()).m35048c()).booleanValue();
    }

    /* JADX INFO: renamed from: k */
    public final boolean m5703k() {
        return ((Boolean) WorkExecutor2.m34992a(this.singleThread, new e()).m35048c()).booleanValue();
    }

    /* JADX INFO: renamed from: l */
    public final Future<a> m5704l(String oldDomain, String newDomain, boolean enabled) {
        Intrinsics3.m34267g(oldDomain, "oldDomain");
        return WorkExecutor2.m34992a(this.singleThread, new f(newDomain, oldDomain, this, enabled));
    }

    /* JADX INFO: renamed from: m */
    public final boolean m5705m() {
        return ((Boolean) WorkExecutor2.m34992a(this.singleThread, new g()).m35048c()).booleanValue();
    }

    /* JADX INFO: renamed from: n */
    public final List<String> m5706n() {
        return CharSequenceExtensions3.m39811e(this.filteringManager.mo16471D8(), "\n", false, 2, null);
    }

    /* JADX INFO: renamed from: o */
    public final RealTimeLiveData<OptionalHolder<b>> m5707o() {
        return this.configurationLiveData;
    }

    /* JADX INFO: renamed from: p */
    public final List<String> m5708p() {
        return CharSequenceExtensions3.m39811e(this.filteringManager.mo16591x3(), "\n", false, 2, null);
    }

    /* JADX INFO: renamed from: q */
    public final void m5709q(String host, Function1<? super Drawable, Unit> block) {
        Intrinsics3.m34267g(host, "host");
        Intrinsics3.m34267g(block, "block");
        this.singleThread.mo34931d(new h(host, block));
    }

    /* JADX INFO: renamed from: r */
    public final void m5710r() {
        this.singleThread.mo34931d(new i());
    }

    /* JADX INFO: renamed from: t */
    public final void m5711t(String rule, Function1<? super Integer, Unit> payload) {
        Intrinsics3.m34267g(rule, "rule");
        Intrinsics3.m34267g(payload, "payload");
        this.singleThread.mo34931d(new j(rule, payload));
    }

    /* JADX INFO: renamed from: u */
    public final void m5712u(int idx, String rule, boolean enabled) {
        Intrinsics3.m34267g(rule, "rule");
        this.singleThread.mo34931d(new k(idx, rule, enabled));
    }

    /* JADX INFO: renamed from: v */
    public final void m5713v(boolean enabled) {
        this.singleThread.mo34931d(new l(enabled));
    }

    /* JADX INFO: renamed from: w */
    public final void m5714w(String rule, boolean enabled) {
        Intrinsics3.m34267g(rule, "rule");
        this.singleThread.mo34931d(new m(rule, enabled));
    }
}
