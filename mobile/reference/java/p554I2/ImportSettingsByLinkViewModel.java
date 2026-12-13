package p554I2;

import androidx.p562lifecycle.ViewModel;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.android.storage.DnsFallbackUpstreamsType;
import com.adguard.android.storage.RoutingMode;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import p020C.Extension;
import p026C5.OptionalHolder;
import p030D.FilterInfo;
import p090J.HttpsFilteringManager;
import p090J.HttpsFilteringSettingsFromLink;
import p323e7.Unit;
import p334f7.Iterables2;
import p343g5.RealTimeLiveData;
import p404m0.DataToImport;
import p404m0.ImpExSettingsByLinkManager;
import p407m3.SerialWorkExecutor;
import p407m3.Threading;
import p407m3.WorkExecutor2;
import p437p0.LocalizationManager;
import p438p1.FilterWithMeta;
import p449q1.LocalizationInfo;
import p488t7.InterfaceC10177a;
import p534y.DnsFilterInfo;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: I2.L, reason: use source file name */
/* JADX INFO: compiled from: ImportSettingsByLinkViewModel.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u001e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001:\u0006%')-\u001a\u001dB'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ#\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J#\u0010\u0016\u001a\u00020\u00152\u0014\u0010\u0014\u001a\u0010\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u0013¢\u0006\u0004\b\u0016\u0010\u0017J\u0015\u0010\u001a\u001a\u00020\u00152\u0006\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u001a\u0010\u001bJ\r\u0010\u001d\u001a\u00020\u001c¢\u0006\u0004\b\u001d\u0010\u001eJ\r\u0010\u001f\u001a\u00020\u0015¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\u001cH\u0002¢\u0006\u0004\b!\u0010\u001eJ\u001b\u0010#\u001a\u00020\u0015*\u00020\"2\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b#\u0010$R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*R\u001d\u00101\u001a\b\u0012\u0004\u0012\u00020,0+8\u0006¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b/\u00100R\u0014\u00104\u001a\u0002028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u00103R\u001a\u00107\u001a\b\u0012\u0004\u0012\u00020\"058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u00106¨\u00068"}, m34209d2 = {"LI2/L;", "Landroidx/lifecycle/ViewModel;", "Lm0/b;", "importSettingsManager", "Lp0/a;", "localizationManager", "LJ/i;", "httpsFilteringManager", "Lm3/N;", "threading", "<init>", "(Lm0/b;Lp0/a;LJ/i;Lm3/N;)V", "", "Lp1/d;", "filters", "", "", IntegerTokenConverter.CONVERTER_KEY, "(Ljava/util/Collection;)Ljava/util/List;", "", "params", "Le7/E;", "l", "(Ljava/util/Map;)V", "Lm0/a;", "dataToImport", "e", "(Lm0/a;)V", "", "f", "()Z", "h", "()V", "g", "LI2/L$f;", "k", "(LI2/L$f;Lm0/a;)V", "a", "Lm0/b;", "b", "Lp0/a;", "c", "LJ/i;", "Lg5/l;", "LI2/L$a;", DateTokenConverter.CONVERTER_KEY, "Lg5/l;", "j", "()Lg5/l;", "liveData", "Lm3/L;", "Lm3/L;", "singleThread", "LC5/b;", "LC5/b;", "configurationHolder", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class ImportSettingsByLinkViewModel extends ViewModel {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final ImpExSettingsByLinkManager importSettingsManager;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final LocalizationManager localizationManager;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final HttpsFilteringManager httpsFilteringManager;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final RealTimeLiveData<a> liveData;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final SerialWorkExecutor singleThread;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final OptionalHolder<f> configurationHolder;

    /* JADX INFO: renamed from: I2.L$a */
    /* JADX INFO: compiled from: ImportSettingsByLinkViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001\u0082\u0001\u0004\u0002\u0003\u0004\u0005¨\u0006\u0006"}, m34209d2 = {"LI2/L$a;", "", "LI2/L$b;", "LI2/L$c;", "LI2/L$e;", "LI2/L$f;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public interface a {
    }

    /* JADX INFO: renamed from: I2.L$b */
    /* JADX INFO: compiled from: ImportSettingsByLinkViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m34209d2 = {"LI2/L$b;", "LI2/L$a;", "<init>", "()V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class b implements a {

        /* JADX INFO: renamed from: a */
        public static final b f3940a = new b();
    }

    /* JADX INFO: renamed from: I2.L$c */
    /* JADX INFO: compiled from: ImportSettingsByLinkViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m34209d2 = {"LI2/L$c;", "LI2/L$a;", "<init>", "()V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class c implements a {

        /* JADX INFO: renamed from: a */
        public static final c f3941a = new c();
    }

    /* JADX INFO: renamed from: I2.L$d */
    /* JADX INFO: compiled from: ImportSettingsByLinkViewModel.kt */
    @Metadata(m34208d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002:\u001b\u0006\t\n\u000b\f\r\u000e\u000f\u0010\u0011\u0012\u0013\u0014\u0015\u0016\u0017\u0018\u0019\u001a\u001b\u001c\u001d\u001e\u001f !\"B\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00028\u0000¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00028\u00008\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b\u0082\u0001\u001b#$%&'()*+,-./0123456789:;<=¨\u0006>"}, m34209d2 = {"LI2/L$d;", "T", "", "value", "<init>", "(Ljava/lang/Object;)V", "a", "Ljava/lang/Object;", "()Ljava/lang/Object;", "b", "c", DateTokenConverter.CONVERTER_KEY, "e", "f", "g", "h", IntegerTokenConverter.CONVERTER_KEY, "j", "k", "l", "m", "n", "o", "p", "q", "r", "s", "t", "u", "v", "w", "x", "y", "z", "A", "LI2/L$d$a;", "LI2/L$d$b;", "LI2/L$d$c;", "LI2/L$d$d;", "LI2/L$d$e;", "LI2/L$d$f;", "LI2/L$d$g;", "LI2/L$d$h;", "LI2/L$d$i;", "LI2/L$d$j;", "LI2/L$d$k;", "LI2/L$d$l;", "LI2/L$d$m;", "LI2/L$d$n;", "LI2/L$d$o;", "LI2/L$d$p;", "LI2/L$d$q;", "LI2/L$d$r;", "LI2/L$d$s;", "LI2/L$d$t;", "LI2/L$d$u;", "LI2/L$d$v;", "LI2/L$d$w;", "LI2/L$d$x;", "LI2/L$d$y;", "LI2/L$d$z;", "LI2/L$d$A;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static abstract class d<T> {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final T value;

        /* JADX INFO: renamed from: I2.L$d$A */
        /* JADX INFO: compiled from: ImportSettingsByLinkViewModel.kt */
        @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m34209d2 = {"LI2/L$d$A;", "LI2/L$d;", "", "value", "<init>", "(I)V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final class A extends d<Integer> {
            public A(int i10) {
                super(Integer.valueOf(i10), null);
            }
        }

        /* JADX INFO: renamed from: I2.L$d$a, reason: case insensitive filesystem */
        /* JADX INFO: compiled from: ImportSettingsByLinkViewModel.kt */
        @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m34209d2 = {"LI2/L$d$a;", "LI2/L$d;", "", "enabled", "<init>", "(Z)V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final class C11799a extends d<Boolean> {
            public C11799a(boolean z9) {
                super(Boolean.valueOf(z9), null);
            }
        }

        /* JADX INFO: renamed from: I2.L$d$b */
        /* JADX INFO: compiled from: ImportSettingsByLinkViewModel.kt */
        @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m34209d2 = {"LI2/L$d$b;", "LI2/L$d;", "", "enabled", "<init>", "(Z)V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final class b extends d<Boolean> {
            public b(boolean z9) {
                super(Boolean.valueOf(z9), null);
            }
        }

        /* JADX INFO: renamed from: I2.L$d$c */
        /* JADX INFO: compiled from: ImportSettingsByLinkViewModel.kt */
        @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m34209d2 = {"LI2/L$d$c;", "LI2/L$d;", "", "enabled", "<init>", "(Z)V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final class c extends d<Boolean> {
            public c(boolean z9) {
                super(Boolean.valueOf(z9), null);
            }
        }

        /* JADX INFO: renamed from: I2.L$d$d, reason: collision with other inner class name */
        /* JADX INFO: compiled from: ImportSettingsByLinkViewModel.kt */
        @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m34209d2 = {"LI2/L$d$d;", "LI2/L$d;", "", "enabled", "<init>", "(Z)V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final class C10913d extends d<Boolean> {
            public C10913d(boolean z9) {
                super(Boolean.valueOf(z9), null);
            }
        }

        /* JADX INFO: renamed from: I2.L$d$e */
        /* JADX INFO: compiled from: ImportSettingsByLinkViewModel.kt */
        @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m34209d2 = {"LI2/L$d$e;", "LI2/L$d;", "", "LD/a;", "filters", "<init>", "(Ljava/util/List;)V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final class e extends d<List<? extends FilterInfo>> {
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public e(List<FilterInfo> filters) {
                super(filters, null);
                Intrinsics3.m34267g(filters, "filters");
            }
        }

        /* JADX INFO: renamed from: I2.L$d$f */
        /* JADX INFO: compiled from: ImportSettingsByLinkViewModel.kt */
        @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m34209d2 = {"LI2/L$d$f;", "LI2/L$d;", "", "value", "<init>", "(Ljava/lang/String;)V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final class f extends d<String> {
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public f(String value) {
                super(value, null);
                Intrinsics3.m34267g(value, "value");
            }
        }

        /* JADX INFO: renamed from: I2.L$d$g */
        /* JADX INFO: compiled from: ImportSettingsByLinkViewModel.kt */
        @Metadata(m34208d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001B#\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0002¢\u0006\u0004\b\u0007\u0010\bR\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\t\u0010\u000b¨\u0006\f"}, m34209d2 = {"LI2/L$d$g;", "LI2/L$d;", "", "Lp1/d;", "filters", "", "localizedFilterNames", "<init>", "(Ljava/util/List;Ljava/util/List;)V", "b", "Ljava/util/List;", "()Ljava/util/List;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final class g extends d<List<? extends FilterWithMeta>> {

            /* JADX INFO: renamed from: b, reason: from kotlin metadata */
            public final List<String> localizedFilterNames;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public g(List<? extends FilterWithMeta> filters, List<String> localizedFilterNames) {
                super(filters, null);
                Intrinsics3.m34267g(filters, "filters");
                Intrinsics3.m34267g(localizedFilterNames, "localizedFilterNames");
                this.localizedFilterNames = localizedFilterNames;
            }

            /* JADX INFO: renamed from: b */
            public final List<String> m5038b() {
                return this.localizedFilterNames;
            }
        }

        /* JADX INFO: renamed from: I2.L$d$h */
        /* JADX INFO: compiled from: ImportSettingsByLinkViewModel.kt */
        @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m34209d2 = {"LI2/L$d$h;", "LI2/L$d;", "", "enabled", "<init>", "(Z)V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final class h extends d<Boolean> {
            public h(boolean z9) {
                super(Boolean.valueOf(z9), null);
            }
        }

        /* JADX INFO: renamed from: I2.L$d$i */
        /* JADX INFO: compiled from: ImportSettingsByLinkViewModel.kt */
        @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m34209d2 = {"LI2/L$d$i;", "LI2/L$d;", "", "enabled", "<init>", "(Z)V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final class i extends d<Boolean> {
            public i(boolean z9) {
                super(Boolean.valueOf(z9), null);
            }
        }

        /* JADX INFO: renamed from: I2.L$d$j */
        /* JADX INFO: compiled from: ImportSettingsByLinkViewModel.kt */
        @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m34209d2 = {"LI2/L$d$j;", "LI2/L$d;", "Lcom/adguard/android/storage/DnsFallbackUpstreamsType;", "type", "<init>", "(Lcom/adguard/android/storage/DnsFallbackUpstreamsType;)V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final class j extends d<DnsFallbackUpstreamsType> {
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public j(DnsFallbackUpstreamsType type) {
                super(type, null);
                Intrinsics3.m34267g(type, "type");
            }
        }

        /* JADX INFO: renamed from: I2.L$d$k */
        /* JADX INFO: compiled from: ImportSettingsByLinkViewModel.kt */
        @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m34209d2 = {"LI2/L$d$k;", "LI2/L$d;", "", "Ly/b;", "filters", "<init>", "(Ljava/util/List;)V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final class k extends d<List<? extends DnsFilterInfo>> {
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public k(List<DnsFilterInfo> filters) {
                super(filters, null);
                Intrinsics3.m34267g(filters, "filters");
            }
        }

        /* JADX INFO: renamed from: I2.L$d$l */
        /* JADX INFO: compiled from: ImportSettingsByLinkViewModel.kt */
        @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m34209d2 = {"LI2/L$d$l;", "LI2/L$d;", "", "enabled", "<init>", "(Z)V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final class l extends d<Boolean> {
            public l(boolean z9) {
                super(Boolean.valueOf(z9), null);
            }
        }

        /* JADX INFO: renamed from: I2.L$d$m */
        /* JADX INFO: compiled from: ImportSettingsByLinkViewModel.kt */
        @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m34209d2 = {"LI2/L$d$m;", "LI2/L$d;", "", "timeout", "<init>", "(J)V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final class m extends d<Long> {
            public m(long j10) {
                super(Long.valueOf(j10), null);
            }
        }

        /* JADX INFO: renamed from: I2.L$d$n */
        /* JADX INFO: compiled from: ImportSettingsByLinkViewModel.kt */
        @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m34209d2 = {"LI2/L$d$n;", "LI2/L$d;", "", "servers", "<init>", "(Ljava/lang/String;)V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final class n extends d<String> {
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public n(String servers) {
                super(servers, null);
                Intrinsics3.m34267g(servers, "servers");
            }
        }

        /* JADX INFO: renamed from: I2.L$d$o */
        /* JADX INFO: compiled from: ImportSettingsByLinkViewModel.kt */
        @Metadata(m34208d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bR\u001f\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\t\u0010\u000b¨\u0006\f"}, m34209d2 = {"LI2/L$d$o;", "LI2/L$d;", "", "enabled", "", "LC/a;", "extensions", "<init>", "(ZLjava/util/List;)V", "b", "Ljava/util/List;", "()Ljava/util/List;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final class o extends d<Boolean> {

            /* JADX INFO: renamed from: b, reason: from kotlin metadata */
            public final List<Extension> extensions;

            public o(boolean z9, List<Extension> list) {
                super(Boolean.valueOf(z9), null);
                this.extensions = list;
            }

            /* JADX INFO: renamed from: b */
            public final List<Extension> m5039b() {
                return this.extensions;
            }
        }

        /* JADX INFO: renamed from: I2.L$d$p */
        /* JADX INFO: compiled from: ImportSettingsByLinkViewModel.kt */
        @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m34209d2 = {"LI2/L$d$p;", "LI2/L$d;", "", "value", "<init>", "(I)V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final class p extends d<Integer> {
            public p(int i10) {
                super(Integer.valueOf(i10), null);
            }
        }

        /* JADX INFO: renamed from: I2.L$d$q */
        /* JADX INFO: compiled from: ImportSettingsByLinkViewModel.kt */
        @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m34209d2 = {"LI2/L$d$q;", "LI2/L$d;", "", "enabled", "<init>", "(Z)V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final class q extends d<Boolean> {
            public q(boolean z9) {
                super(Boolean.valueOf(z9), null);
            }
        }

        /* JADX INFO: renamed from: I2.L$d$r */
        /* JADX INFO: compiled from: ImportSettingsByLinkViewModel.kt */
        @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m34209d2 = {"LI2/L$d$r;", "LI2/L$d;", "", "enabled", "<init>", "(Z)V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final class r extends d<Boolean> {
            public r(boolean z9) {
                super(Boolean.valueOf(z9), null);
            }
        }

        /* JADX INFO: renamed from: I2.L$d$s */
        /* JADX INFO: compiled from: ImportSettingsByLinkViewModel.kt */
        @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m34209d2 = {"LI2/L$d$s;", "LI2/L$d;", "", "enabled", "<init>", "(Z)V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final class s extends d<Boolean> {
            public s(boolean z9) {
                super(Boolean.valueOf(z9), null);
            }
        }

        /* JADX INFO: renamed from: I2.L$d$t */
        /* JADX INFO: compiled from: ImportSettingsByLinkViewModel.kt */
        @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m34209d2 = {"LI2/L$d$t;", "LI2/L$d;", "", "enabled", "<init>", "(Z)V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final class t extends d<Boolean> {
            public t(boolean z9) {
                super(Boolean.valueOf(z9), null);
            }
        }

        /* JADX INFO: renamed from: I2.L$d$u */
        /* JADX INFO: compiled from: ImportSettingsByLinkViewModel.kt */
        @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m34209d2 = {"LI2/L$d$u;", "LI2/L$d;", "", "enabled", "<init>", "(Z)V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final class u extends d<Boolean> {
            public u(boolean z9) {
                super(Boolean.valueOf(z9), null);
            }
        }

        /* JADX INFO: renamed from: I2.L$d$v */
        /* JADX INFO: compiled from: ImportSettingsByLinkViewModel.kt */
        @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m34209d2 = {"LI2/L$d$v;", "LI2/L$d;", "", "enabled", "<init>", "(Z)V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final class v extends d<Boolean> {
            public v(boolean z9) {
                super(Boolean.valueOf(z9), null);
            }
        }

        /* JADX INFO: renamed from: I2.L$d$w */
        /* JADX INFO: compiled from: ImportSettingsByLinkViewModel.kt */
        @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m34209d2 = {"LI2/L$d$w;", "LI2/L$d;", "", "enabled", "<init>", "(Z)V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final class w extends d<Boolean> {
            public w(boolean z9) {
                super(Boolean.valueOf(z9), null);
            }
        }

        /* JADX INFO: renamed from: I2.L$d$x */
        /* JADX INFO: compiled from: ImportSettingsByLinkViewModel.kt */
        @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m34209d2 = {"LI2/L$d$x;", "LI2/L$d;", "", "mode", "<init>", "(Ljava/lang/String;)V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final class x extends d<String> {
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public x(String mode) {
                super(mode, null);
                Intrinsics3.m34267g(mode, "mode");
            }
        }

        /* JADX INFO: renamed from: I2.L$d$y */
        /* JADX INFO: compiled from: ImportSettingsByLinkViewModel.kt */
        @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m34209d2 = {"LI2/L$d$y;", "LI2/L$d;", "", "enabled", "<init>", "(Z)V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final class y extends d<Boolean> {
            public y(boolean z9) {
                super(Boolean.valueOf(z9), null);
            }
        }

        /* JADX INFO: renamed from: I2.L$d$z */
        /* JADX INFO: compiled from: ImportSettingsByLinkViewModel.kt */
        @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m34209d2 = {"LI2/L$d$z;", "LI2/L$d;", "", "enabled", "<init>", "(Z)V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final class z extends d<Boolean> {
            public z(boolean z9) {
                super(Boolean.valueOf(z9), null);
            }
        }

        public /* synthetic */ d(Object obj, DefaultConstructorMarker defaultConstructorMarker) {
            this(obj);
        }

        /* JADX INFO: renamed from: a */
        public final T m5037a() {
            return this.value;
        }

        public d(T t10) {
            this.value = t10;
        }
    }

    /* JADX INFO: renamed from: I2.L$e */
    /* JADX INFO: compiled from: ImportSettingsByLinkViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m34209d2 = {"LI2/L$e;", "LI2/L$a;", "<init>", "()V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class e implements a {

        /* JADX INFO: renamed from: a */
        public static final e f3945a = new e();
    }

    /* JADX INFO: renamed from: I2.L$f */
    /* JADX INFO: compiled from: ImportSettingsByLinkViewModel.kt */
    @Metadata(m34208d1 = {"\u0000è\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tR$\u0010\u0011\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R$\u0010\u0019\u001a\u0004\u0018\u00010\u00128\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R$\u0010!\u001a\u0004\u0018\u00010\u001a8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R$\u0010)\u001a\u0004\u0018\u00010\"8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R$\u00100\u001a\u0004\u0018\u00010*8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\b\u0010+\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R$\u00107\u001a\u0004\u0018\u0001018\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b2\u00103\u001a\u0004\b2\u00104\"\u0004\b5\u00106R$\u0010>\u001a\u0004\u0018\u0001088\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b9\u0010:\u001a\u0004\b#\u0010;\"\u0004\b<\u0010=R$\u0010F\u001a\u0004\u0018\u00010?8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b@\u0010A\u001a\u0004\bB\u0010C\"\u0004\bD\u0010ER$\u0010M\u001a\u0004\u0018\u00010G8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010H\u001a\u0004\bI\u0010J\"\u0004\bK\u0010LR$\u0010T\u001a\u0004\u0018\u00010N8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u0010O\u001a\u0004\bP\u0010Q\"\u0004\bR\u0010SR$\u0010\\\u001a\u0004\u0018\u00010U8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bV\u0010W\u001a\u0004\bX\u0010Y\"\u0004\bZ\u0010[R$\u0010d\u001a\u0004\u0018\u00010]8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b^\u0010_\u001a\u0004\b`\u0010a\"\u0004\bb\u0010cR$\u0010k\u001a\u0004\u0018\u00010e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bf\u0010g\u001a\u0004\b@\u0010h\"\u0004\bi\u0010jR$\u0010r\u001a\u0004\u0018\u00010l8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bm\u0010n\u001a\u0004\b^\u0010o\"\u0004\bp\u0010qR$\u0010x\u001a\u0004\u0018\u00010s8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bP\u0010t\u001a\u0004\b9\u0010u\"\u0004\bv\u0010wR%\u0010\u0080\u0001\u001a\u0004\u0018\u00010y8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bz\u0010{\u001a\u0004\b|\u0010}\"\u0004\b~\u0010\u007fR+\u0010\u0087\u0001\u001a\u0005\u0018\u00010\u0081\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\b\u0082\u0001\u0010\u0083\u0001\u001a\u0005\b\u0013\u0010\u0084\u0001\"\u0006\b\u0085\u0001\u0010\u0086\u0001R*\u0010\u008d\u0001\u001a\u0005\u0018\u00010\u0088\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0005\bI\u0010\u0089\u0001\u001a\u0005\b\u000b\u0010\u008a\u0001\"\u0006\b\u008b\u0001\u0010\u008c\u0001R*\u0010\u0093\u0001\u001a\u0005\u0018\u00010\u008e\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0005\b`\u0010\u008f\u0001\u001a\u0005\b\u0006\u0010\u0090\u0001\"\u0006\b\u0091\u0001\u0010\u0092\u0001R+\u0010\u009a\u0001\u001a\u0005\u0018\u00010\u0094\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\b\u0095\u0001\u0010\u0096\u0001\u001a\u0005\bm\u0010\u0097\u0001\"\u0006\b\u0098\u0001\u0010\u0099\u0001R+\u0010¡\u0001\u001a\u0005\u0018\u00010\u009b\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0005\bX\u0010\u009c\u0001\u001a\u0006\b\u009d\u0001\u0010\u009e\u0001\"\u0006\b\u009f\u0001\u0010 \u0001R*\u0010§\u0001\u001a\u0005\u0018\u00010¢\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0005\bB\u0010£\u0001\u001a\u0005\bz\u0010¤\u0001\"\u0006\b¥\u0001\u0010¦\u0001R*\u0010\u00ad\u0001\u001a\u0005\u0018\u00010¨\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0005\b|\u0010©\u0001\u001a\u0005\bf\u0010ª\u0001\"\u0006\b«\u0001\u0010¬\u0001R+\u0010³\u0001\u001a\u0005\u0018\u00010®\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\b\u0091\u0001\u0010¯\u0001\u001a\u0005\b\u001b\u0010°\u0001\"\u0006\b±\u0001\u0010²\u0001R+\u0010¹\u0001\u001a\u0005\u0018\u00010´\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\b\u008b\u0001\u0010µ\u0001\u001a\u0005\bV\u0010¶\u0001\"\u0006\b·\u0001\u0010¸\u0001R,\u0010¿\u0001\u001a\u0005\u0018\u00010º\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u0085\u0001\u0010»\u0001\u001a\u0006\b\u0095\u0001\u0010¼\u0001\"\u0006\b½\u0001\u0010¾\u0001R,\u0010Å\u0001\u001a\u0005\u0018\u00010À\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b±\u0001\u0010Á\u0001\u001a\u0006\b\u0082\u0001\u0010Â\u0001\"\u0006\bÃ\u0001\u0010Ä\u0001¨\u0006Æ\u0001"}, m34209d2 = {"LI2/L$f;", "LI2/L$a;", "Lm0/a;", "dataToImport", "<init>", "(Lm0/a;)V", "a", "Lm0/a;", "f", "()Lm0/a;", "LI2/L$d$n;", "b", "LI2/L$d$n;", "k", "()LI2/L$d$n;", "L", "(LI2/L$d$n;)V", "dnsServers", "LI2/L$d$k;", "c", "LI2/L$d$k;", "j", "()LI2/L$d$k;", "I", "(LI2/L$d$k;)V", "dnsFilters", "LI2/L$d$l;", DateTokenConverter.CONVERTER_KEY, "LI2/L$d$l;", "getDnsModuleEnabled", "()LI2/L$d$l;", "J", "(LI2/L$d$l;)V", "dnsModuleEnabled", "LI2/L$d$m;", "e", "LI2/L$d$m;", "getDnsRequestTimeout", "()LI2/L$d$m;", "K", "(LI2/L$d$m;)V", "dnsRequestTimeout", "LI2/L$d$j;", "LI2/L$d$j;", "getDnsFallbackUpstreamsType", "()LI2/L$d$j;", "H", "(LI2/L$d$j;)V", "dnsFallbackUpstreamsType", "LI2/L$d$g;", "g", "LI2/L$d$g;", "()LI2/L$d$g;", "E", "(LI2/L$d$g;)V", "defaultFilters", "LI2/L$d$e;", "h", "LI2/L$d$e;", "()LI2/L$d$e;", "C", "(LI2/L$d$e;)V", "customFilters", "LI2/L$d$z;", IntegerTokenConverter.CONVERTER_KEY, "LI2/L$d$z;", "w", "()LI2/L$d$z;", "X", "(LI2/L$d$z;)V", "stealthModeEnabled", "LI2/L$d$v;", "LI2/L$d$v;", "s", "()LI2/L$d$v;", "T", "(LI2/L$d$v;)V", "protectFromDpi", "LI2/L$d$s;", "LI2/L$d$s;", "p", "()LI2/L$d$s;", "Q", "(LI2/L$d$s;)V", "hideSearchQuery", "LI2/L$d$y;", "l", "LI2/L$d$y;", "v", "()LI2/L$d$y;", "W", "(LI2/L$d$y;)V", "sendDoNotTrackSignals", "LI2/L$d$w;", "m", "LI2/L$d$w;", "t", "()LI2/L$d$w;", "U", "(LI2/L$d$w;)V", "removeXClientDataHeader", "LI2/L$d$i;", "n", "LI2/L$d$i;", "()LI2/L$d$i;", "G", "(LI2/L$d$i;)V", "disableThirdPartyRequestsAuthorization", "LI2/L$d$p;", "o", "LI2/L$d$p;", "()LI2/L$d$p;", "N", "(LI2/L$d$p;)V", "firstPartyCookieValue", "LI2/L$d$h;", "LI2/L$d$h;", "()LI2/L$d$h;", "F", "(LI2/L$d$h;)V", "disableCacheForThirdPartyRequests", "LI2/L$d$A;", "q", "LI2/L$d$A;", "x", "()LI2/L$d$A;", "Y", "(LI2/L$d$A;)V", "thirdPartyCookieValue", "LI2/L$d$c;", "r", "LI2/L$d$c;", "()LI2/L$d$c;", "A", "(LI2/L$d$c;)V", "blockWebRtc", "LI2/L$d$b;", "LI2/L$d$b;", "()LI2/L$d$b;", "z", "(LI2/L$d$b;)V", "blockPushApi", "LI2/L$d$a;", "LI2/L$d$a;", "()LI2/L$d$a;", "y", "(LI2/L$d$a;)V", "blockLocation", "LI2/L$d$r;", "u", "LI2/L$d$r;", "()LI2/L$d$r;", "P", "(LI2/L$d$r;)V", "hideRefererFromThirdParties", "LI2/L$d$f;", "LI2/L$d$f;", "getCustomReferer", "()LI2/L$d$f;", "D", "(LI2/L$d$f;)V", "customReferer", "LI2/L$d$t;", "LI2/L$d$t;", "()LI2/L$d$t;", "R", "(LI2/L$d$t;)V", "hideUserAgent", "LI2/L$d$q;", "LI2/L$d$q;", "()LI2/L$d$q;", "O", "(LI2/L$d$q;)V", "hideIpAddress", "LI2/L$d$d;", "LI2/L$d$d;", "()LI2/L$d$d;", "B", "(LI2/L$d$d;)V", "browsingSecurity", "LI2/L$d$o;", "LI2/L$d$o;", "()LI2/L$d$o;", "M", "(LI2/L$d$o;)V", "extensionsEnabled", "LI2/L$d$x;", "LI2/L$d$x;", "()LI2/L$d$x;", "V", "(LI2/L$d$x;)V", "routingMode", "LI2/L$d$u;", "LI2/L$d$u;", "()LI2/L$d$u;", "S", "(LI2/L$d$u;)V", "httpsFilteringEnabled", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class f implements a {

        /* JADX INFO: renamed from: A, reason: from kotlin metadata */
        public d.x routingMode;

        /* JADX INFO: renamed from: B, reason: from kotlin metadata */
        public d.u httpsFilteringEnabled;

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final DataToImport dataToImport;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public d.n dnsServers;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        public d.k dnsFilters;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        public d.l dnsModuleEnabled;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        public d.m dnsRequestTimeout;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata */
        public d.j dnsFallbackUpstreamsType;

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        public d.g defaultFilters;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata */
        public d.e customFilters;

        /* JADX INFO: renamed from: i, reason: from kotlin metadata */
        public d.z stealthModeEnabled;

        /* JADX INFO: renamed from: j, reason: from kotlin metadata */
        public d.v protectFromDpi;

        /* JADX INFO: renamed from: k, reason: from kotlin metadata */
        public d.s hideSearchQuery;

        /* JADX INFO: renamed from: l, reason: from kotlin metadata */
        public d.y sendDoNotTrackSignals;

        /* JADX INFO: renamed from: m, reason: from kotlin metadata */
        public d.w removeXClientDataHeader;

        /* JADX INFO: renamed from: n, reason: from kotlin metadata */
        public d.i disableThirdPartyRequestsAuthorization;

        /* JADX INFO: renamed from: o, reason: from kotlin metadata */
        public d.p firstPartyCookieValue;

        /* JADX INFO: renamed from: p, reason: from kotlin metadata */
        public d.h disableCacheForThirdPartyRequests;

        /* JADX INFO: renamed from: q, reason: from kotlin metadata */
        public d.A thirdPartyCookieValue;

        /* JADX INFO: renamed from: r, reason: from kotlin metadata */
        public d.c blockWebRtc;

        /* JADX INFO: renamed from: s, reason: from kotlin metadata */
        public d.b blockPushApi;

        /* JADX INFO: renamed from: t, reason: from kotlin metadata */
        public d.C11799a blockLocation;

        /* JADX INFO: renamed from: u, reason: from kotlin metadata */
        public d.r hideRefererFromThirdParties;

        /* JADX INFO: renamed from: v, reason: from kotlin metadata */
        public d.f customReferer;

        /* JADX INFO: renamed from: w, reason: from kotlin metadata */
        public d.t hideUserAgent;

        /* JADX INFO: renamed from: x, reason: from kotlin metadata */
        public d.q hideIpAddress;

        /* JADX INFO: renamed from: y, reason: from kotlin metadata */
        public d.C10913d browsingSecurity;

        /* JADX INFO: renamed from: z, reason: from kotlin metadata */
        public d.o extensionsEnabled;

        public f(DataToImport dataToImport) {
            Intrinsics3.m34267g(dataToImport, "dataToImport");
            this.dataToImport = dataToImport;
        }

        /* JADX INFO: renamed from: A */
        public final void m5040A(d.c cVar) {
            this.blockWebRtc = cVar;
        }

        /* JADX INFO: renamed from: B */
        public final void m5041B(d.C10913d c10913d) {
            this.browsingSecurity = c10913d;
        }

        /* JADX INFO: renamed from: C */
        public final void m5042C(d.e eVar) {
            this.customFilters = eVar;
        }

        /* JADX INFO: renamed from: D */
        public final void m5043D(d.f fVar) {
            this.customReferer = fVar;
        }

        /* JADX INFO: renamed from: E */
        public final void m5044E(d.g gVar) {
            this.defaultFilters = gVar;
        }

        /* JADX INFO: renamed from: F */
        public final void m5045F(d.h hVar) {
            this.disableCacheForThirdPartyRequests = hVar;
        }

        /* JADX INFO: renamed from: G */
        public final void m5046G(d.i iVar) {
            this.disableThirdPartyRequestsAuthorization = iVar;
        }

        /* JADX INFO: renamed from: H */
        public final void m5047H(d.j jVar) {
            this.dnsFallbackUpstreamsType = jVar;
        }

        /* JADX INFO: renamed from: I */
        public final void m5048I(d.k kVar) {
            this.dnsFilters = kVar;
        }

        /* JADX INFO: renamed from: J */
        public final void m5049J(d.l lVar) {
            this.dnsModuleEnabled = lVar;
        }

        /* JADX INFO: renamed from: K */
        public final void m5050K(d.m mVar) {
            this.dnsRequestTimeout = mVar;
        }

        /* JADX INFO: renamed from: L */
        public final void m5051L(d.n nVar) {
            this.dnsServers = nVar;
        }

        /* JADX INFO: renamed from: M */
        public final void m5052M(d.o oVar) {
            this.extensionsEnabled = oVar;
        }

        /* JADX INFO: renamed from: N */
        public final void m5053N(d.p pVar) {
            this.firstPartyCookieValue = pVar;
        }

        /* JADX INFO: renamed from: O */
        public final void m5054O(d.q qVar) {
            this.hideIpAddress = qVar;
        }

        /* JADX INFO: renamed from: P */
        public final void m5055P(d.r rVar) {
            this.hideRefererFromThirdParties = rVar;
        }

        /* JADX INFO: renamed from: Q */
        public final void m5056Q(d.s sVar) {
            this.hideSearchQuery = sVar;
        }

        /* JADX INFO: renamed from: R */
        public final void m5057R(d.t tVar) {
            this.hideUserAgent = tVar;
        }

        /* JADX INFO: renamed from: S */
        public final void m5058S(d.u uVar) {
            this.httpsFilteringEnabled = uVar;
        }

        /* JADX INFO: renamed from: T */
        public final void m5059T(d.v vVar) {
            this.protectFromDpi = vVar;
        }

        /* JADX INFO: renamed from: U */
        public final void m5060U(d.w wVar) {
            this.removeXClientDataHeader = wVar;
        }

        /* JADX INFO: renamed from: V */
        public final void m5061V(d.x xVar) {
            this.routingMode = xVar;
        }

        /* JADX INFO: renamed from: W */
        public final void m5062W(d.y yVar) {
            this.sendDoNotTrackSignals = yVar;
        }

        /* JADX INFO: renamed from: X */
        public final void m5063X(d.z zVar) {
            this.stealthModeEnabled = zVar;
        }

        /* JADX INFO: renamed from: Y */
        public final void m5064Y(d.A a10) {
            this.thirdPartyCookieValue = a10;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final d.C11799a getBlockLocation() {
            return this.blockLocation;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final d.b getBlockPushApi() {
            return this.blockPushApi;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final d.c getBlockWebRtc() {
            return this.blockWebRtc;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final d.C10913d getBrowsingSecurity() {
            return this.browsingSecurity;
        }

        /* JADX INFO: renamed from: e, reason: from getter */
        public final d.e getCustomFilters() {
            return this.customFilters;
        }

        /* JADX INFO: renamed from: f, reason: from getter */
        public final DataToImport getDataToImport() {
            return this.dataToImport;
        }

        /* JADX INFO: renamed from: g, reason: from getter */
        public final d.g getDefaultFilters() {
            return this.defaultFilters;
        }

        /* JADX INFO: renamed from: h, reason: from getter */
        public final d.h getDisableCacheForThirdPartyRequests() {
            return this.disableCacheForThirdPartyRequests;
        }

        /* JADX INFO: renamed from: i, reason: from getter */
        public final d.i getDisableThirdPartyRequestsAuthorization() {
            return this.disableThirdPartyRequestsAuthorization;
        }

        /* JADX INFO: renamed from: j, reason: from getter */
        public final d.k getDnsFilters() {
            return this.dnsFilters;
        }

        /* JADX INFO: renamed from: k, reason: from getter */
        public final d.n getDnsServers() {
            return this.dnsServers;
        }

        /* JADX INFO: renamed from: l, reason: from getter */
        public final d.o getExtensionsEnabled() {
            return this.extensionsEnabled;
        }

        /* JADX INFO: renamed from: m, reason: from getter */
        public final d.p getFirstPartyCookieValue() {
            return this.firstPartyCookieValue;
        }

        /* JADX INFO: renamed from: n, reason: from getter */
        public final d.q getHideIpAddress() {
            return this.hideIpAddress;
        }

        /* JADX INFO: renamed from: o, reason: from getter */
        public final d.r getHideRefererFromThirdParties() {
            return this.hideRefererFromThirdParties;
        }

        /* JADX INFO: renamed from: p, reason: from getter */
        public final d.s getHideSearchQuery() {
            return this.hideSearchQuery;
        }

        /* JADX INFO: renamed from: q, reason: from getter */
        public final d.t getHideUserAgent() {
            return this.hideUserAgent;
        }

        /* JADX INFO: renamed from: r, reason: from getter */
        public final d.u getHttpsFilteringEnabled() {
            return this.httpsFilteringEnabled;
        }

        /* JADX INFO: renamed from: s, reason: from getter */
        public final d.v getProtectFromDpi() {
            return this.protectFromDpi;
        }

        /* JADX INFO: renamed from: t, reason: from getter */
        public final d.w getRemoveXClientDataHeader() {
            return this.removeXClientDataHeader;
        }

        /* JADX INFO: renamed from: u, reason: from getter */
        public final d.x getRoutingMode() {
            return this.routingMode;
        }

        /* JADX INFO: renamed from: v, reason: from getter */
        public final d.y getSendDoNotTrackSignals() {
            return this.sendDoNotTrackSignals;
        }

        /* JADX INFO: renamed from: w, reason: from getter */
        public final d.z getStealthModeEnabled() {
            return this.stealthModeEnabled;
        }

        /* JADX INFO: renamed from: x, reason: from getter */
        public final d.A getThirdPartyCookieValue() {
            return this.thirdPartyCookieValue;
        }

        /* JADX INFO: renamed from: y */
        public final void m5089y(d.C11799a c11799a) {
            this.blockLocation = c11799a;
        }

        /* JADX INFO: renamed from: z */
        public final void m5090z(d.b bVar) {
            this.blockPushApi = bVar;
        }
    }

    /* JADX INFO: renamed from: I2.L$g */
    /* JADX INFO: compiled from: ImportSettingsByLinkViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class g extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ DataToImport f3974e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ ImportSettingsByLinkViewModel f3975i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(DataToImport dataToImport, ImportSettingsByLinkViewModel importSettingsByLinkViewModel) {
            super(0);
            this.f3974e = dataToImport;
            this.f3975i = importSettingsByLinkViewModel;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            if (Intrinsics3.m34262b(this.f3974e.getHttpsFilteringSettingsFromLink().getHttpsFilteringEnabled(), Boolean.TRUE) && !this.f3975i.m5032g()) {
                this.f3975i.m5034j().postValue(c.f3941a);
            } else {
                this.f3975i.importSettingsManager.mo34859c(this.f3974e);
                this.f3975i.m5034j().postValue(e.f3945a);
            }
        }
    }

    /* JADX INFO: renamed from: I2.L$h */
    /* JADX INFO: compiled from: ImportSettingsByLinkViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class h extends Lambda implements InterfaceC10177a<Boolean> {
        public h() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final Boolean invoke() {
            return Boolean.valueOf(ImportSettingsByLinkViewModel.this.m5032g());
        }
    }

    /* JADX INFO: renamed from: I2.L$i */
    /* JADX INFO: compiled from: ImportSettingsByLinkViewModel.kt */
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
            DataToImport dataToImport;
            f fVar = (f) ImportSettingsByLinkViewModel.this.configurationHolder.m1363a();
            HttpsFilteringSettingsFromLink httpsFilteringSettingsFromLink = (fVar == null || (dataToImport = fVar.getDataToImport()) == null) ? null : dataToImport.getHttpsFilteringSettingsFromLink();
            if (httpsFilteringSettingsFromLink == null) {
                return;
            }
            httpsFilteringSettingsFromLink.m6679b(Boolean.FALSE);
        }
    }

    /* JADX INFO: renamed from: I2.L$j */
    /* JADX INFO: compiled from: ImportSettingsByLinkViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class j extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Map<String, String> f3978e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ ImportSettingsByLinkViewModel f3979i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(Map<String, String> map, ImportSettingsByLinkViewModel importSettingsByLinkViewModel) {
            super(0);
            this.f3978e = map;
            this.f3979i = importSettingsByLinkViewModel;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            Map<String, String> map = this.f3978e;
            if (map == null) {
                this.f3979i.m5034j().postValue(this.f3979i.configurationHolder.m1363a());
                return;
            }
            DataToImport dataToImportMo34858b = this.f3979i.importSettingsManager.mo34858b(map);
            if (dataToImportMo34858b == null) {
                this.f3979i.m5034j().postValue(b.f3940a);
                return;
            }
            f fVar = new f(dataToImportMo34858b);
            this.f3979i.m5035k(fVar, dataToImportMo34858b);
            this.f3979i.configurationHolder.m1367e(fVar);
            this.f3979i.m5034j().postValue(fVar);
        }
    }

    public ImportSettingsByLinkViewModel(ImpExSettingsByLinkManager importSettingsManager, LocalizationManager localizationManager, HttpsFilteringManager httpsFilteringManager, Threading threading) {
        Intrinsics3.m34267g(importSettingsManager, "importSettingsManager");
        Intrinsics3.m34267g(localizationManager, "localizationManager");
        Intrinsics3.m34267g(httpsFilteringManager, "httpsFilteringManager");
        Intrinsics3.m34267g(threading, "threading");
        this.importSettingsManager = importSettingsManager;
        this.localizationManager = localizationManager;
        this.httpsFilteringManager = httpsFilteringManager;
        this.liveData = new RealTimeLiveData<>();
        this.singleThread = threading.mo34954b("import-settings-by-link-vm");
        this.configurationHolder = new OptionalHolder<>(null, 1, null);
    }

    /* JADX INFO: renamed from: i */
    private final List<String> m5029i(Collection<? extends FilterWithMeta> filters) {
        String name;
        ArrayList arrayList = new ArrayList(Iterables2.m28635x(filters, 10));
        for (FilterWithMeta filterWithMeta : filters) {
            LocalizationInfo localizationInfoMo37175P0 = this.localizationManager.mo37175P0(filterWithMeta.m37226b());
            if (localizationInfoMo37175P0 == null || (name = localizationInfoMo37175P0.getName()) == null) {
                name = filterWithMeta.getFilter().getCh.qos.logback.core.joran.action.Action.NAME_ATTRIBUTE java.lang.String();
            }
            arrayList.add(name);
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: e */
    public final void m5030e(DataToImport dataToImport) {
        Intrinsics3.m34267g(dataToImport, "dataToImport");
        this.singleThread.mo34931d(new g(dataToImport, this));
    }

    /* JADX INFO: renamed from: f */
    public final boolean m5031f() {
        return ((Boolean) WorkExecutor2.m34992a(this.singleThread, new h()).m35048c()).booleanValue();
    }

    /* JADX INFO: renamed from: g */
    public final boolean m5032g() {
        return this.httpsFilteringManager.mo6546B4().m6683d();
    }

    /* JADX INFO: renamed from: h */
    public final void m5033h() {
        this.singleThread.mo34931d(new i());
    }

    /* JADX INFO: renamed from: j */
    public final RealTimeLiveData<a> m5034j() {
        return this.liveData;
    }

    /* JADX INFO: renamed from: k */
    public final void m5035k(f fVar, DataToImport dataToImport) {
        List<FilterWithMeta> listM1563l = dataToImport.getFilteringSettings().m1563l();
        fVar.m5044E(listM1563l != null ? new d.g(listM1563l, m5029i(listM1563l)) : null);
        List<FilterInfo> listM1557f = dataToImport.getFilteringSettings().m1557f();
        fVar.m5042C(listM1557f != null ? new d.e(listM1557f) : null);
        Boolean stealthModeEnabled = dataToImport.getFilteringSettings().getStealthModeEnabled();
        fVar.m5063X(stealthModeEnabled != null ? new d.z(stealthModeEnabled.booleanValue()) : null);
        String dnsServer = dataToImport.getDnsSettings().getDnsServer();
        fVar.m5051L(dnsServer != null ? new d.n(dnsServer) : null);
        List<DnsFilterInfo> listM40262b = dataToImport.getDnsSettings().m40262b();
        fVar.m5048I(listM40262b != null ? new d.k(listM40262b) : null);
        Boolean browsingSecurityEnabled = dataToImport.getFilteringSettings().getBrowsingSecurityEnabled();
        fVar.m5041B(browsingSecurityEnabled != null ? new d.C10913d(browsingSecurityEnabled.booleanValue()) : null);
        Long dnsTimeout = dataToImport.getDnsSettings().getDnsTimeout();
        fVar.m5050K(dnsTimeout != null ? new d.m(dnsTimeout.longValue()) : null);
        DnsFallbackUpstreamsType fallbackUpstreamsType = dataToImport.getDnsSettings().getFallbackUpstreamsType();
        fVar.m5047H(fallbackUpstreamsType != null ? new d.j(fallbackUpstreamsType) : null);
        Boolean dnsModuleEnabled = dataToImport.getDnsSettings().getDnsModuleEnabled();
        fVar.m5049J(dnsModuleEnabled != null ? new d.l(dnsModuleEnabled.booleanValue()) : null);
        Boolean protectFromDpi = dataToImport.getFilteringSettings().getProtectFromDpi();
        fVar.m5059T(protectFromDpi != null ? new d.v(protectFromDpi.booleanValue()) : null);
        Boolean hideSearchQuery = dataToImport.getFilteringSettings().getHideSearchQuery();
        fVar.m5056Q(hideSearchQuery != null ? new d.s(hideSearchQuery.booleanValue()) : null);
        Boolean sendDoNotTrackSignals = dataToImport.getFilteringSettings().getSendDoNotTrackSignals();
        fVar.m5062W(sendDoNotTrackSignals != null ? new d.y(sendDoNotTrackSignals.booleanValue()) : null);
        Boolean removeXClientDataHeader = dataToImport.getFilteringSettings().getRemoveXClientDataHeader();
        fVar.m5060U(removeXClientDataHeader != null ? new d.w(removeXClientDataHeader.booleanValue()) : null);
        Boolean disableThirdPartyRequestsAuthorization = dataToImport.getFilteringSettings().getDisableThirdPartyRequestsAuthorization();
        fVar.m5046G(disableThirdPartyRequestsAuthorization != null ? new d.i(disableThirdPartyRequestsAuthorization.booleanValue()) : null);
        Integer firstPartyCookieValue = dataToImport.getFilteringSettings().getFirstPartyCookieValue();
        fVar.m5053N(firstPartyCookieValue != null ? new d.p(firstPartyCookieValue.intValue()) : null);
        Boolean disableCacheForThirdPartyRequests = dataToImport.getFilteringSettings().getDisableCacheForThirdPartyRequests();
        fVar.m5045F(disableCacheForThirdPartyRequests != null ? new d.h(disableCacheForThirdPartyRequests.booleanValue()) : null);
        Integer thirdPartyCookieValue = dataToImport.getFilteringSettings().getThirdPartyCookieValue();
        fVar.m5064Y(thirdPartyCookieValue != null ? new d.A(thirdPartyCookieValue.intValue()) : null);
        Boolean blockWebRtc = dataToImport.getFilteringSettings().getBlockWebRtc();
        fVar.m5040A(blockWebRtc != null ? new d.c(blockWebRtc.booleanValue()) : null);
        Boolean blockPushApi = dataToImport.getFilteringSettings().getBlockPushApi();
        fVar.m5090z(blockPushApi != null ? new d.b(blockPushApi.booleanValue()) : null);
        Boolean blockLocation = dataToImport.getFilteringSettings().getBlockLocation();
        fVar.m5089y(blockLocation != null ? new d.C11799a(blockLocation.booleanValue()) : null);
        Boolean hideRefererFromThirdParties = dataToImport.getFilteringSettings().getHideRefererFromThirdParties();
        fVar.m5055P(hideRefererFromThirdParties != null ? new d.r(hideRefererFromThirdParties.booleanValue()) : null);
        String customReferer = dataToImport.getFilteringSettings().getCustomReferer();
        fVar.m5043D(customReferer != null ? new d.f(customReferer) : null);
        Boolean hideUserAgent = dataToImport.getFilteringSettings().getHideUserAgent();
        fVar.m5057R(hideUserAgent != null ? new d.t(hideUserAgent.booleanValue()) : null);
        Boolean hideIpAddress = dataToImport.getFilteringSettings().getHideIpAddress();
        fVar.m5054O(hideIpAddress != null ? new d.q(hideIpAddress.booleanValue()) : null);
        Boolean extensionsEnabled = dataToImport.getExtensionsSettings().getExtensionsEnabled();
        fVar.m5052M(extensionsEnabled != null ? new d.o(extensionsEnabled.booleanValue(), dataToImport.getExtensionsSettings().m1078a()) : null);
        RoutingMode routingMode = dataToImport.getProtectionSettings().getRoutingMode();
        fVar.m5061V(routingMode != null ? new d.x(routingMode.name()) : null);
        Boolean httpsFilteringEnabled = dataToImport.getHttpsFilteringSettingsFromLink().getHttpsFilteringEnabled();
        fVar.m5058S(httpsFilteringEnabled != null ? new d.u(httpsFilteringEnabled.booleanValue()) : null);
    }

    /* JADX INFO: renamed from: l */
    public final void m5036l(Map<String, String> params) {
        this.singleThread.mo34931d(new j(params, this));
    }
}
