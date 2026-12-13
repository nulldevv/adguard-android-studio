package p360l0;

import android.content.Context;
import android.net.Uri;
import android.os.Build;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.joran.action.Action;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.corelibs.CoreLibs;
import io.sentry.instrumentation.file.SentryFileWriter;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p003A2.CharSequenceExtensions;
import p016B6.InterfaceC0107a;
import p059G4.MarkdownBuilder;
import p063H.CertificateInfo;
import p063H.CertificateState;
import p063H.HttpsFilteringManager;
import p063H.HttpsFilteringState;
import p075I2.ConnectivityManager;
import p081J.Category;
import p081J.StorageImpExManager;
import p238a3.JsonSerializer2;
import p300f0.CollectRequisiteExportResult;
import p300f0.ExportState;
import p300f0.RequisiteForExport;
import p319h.AppsProvider;
import p319h.LoggerConfigurator2;
import p319h.PcapManager;
import p376m6.Lazy5;
import p376m6.LazyJVM;
import p376m6.NoWhenBranchMatchedException;
import p376m6.Unit;
import p386n6.Collections5;
import p386n6.CollectionsJVM;
import p386n6.Iterables2;
import p386n6.Sets2;
import p386n6._Arrays;
import p386n6._Collections;
import p393o3.InterfaceC6790a;
import p393o3.InterfaceC6792c;
import p402p2.Bus;
import p402p2.Threading;
import p416q6.Comparisons3;
import p431s1.Configurations;
import p443t3.InterfaceC7168a;
import p444t4.Threader;
import p453u3.AndroidZipper;
import p453u3.AndroidZipperFactory;
import p453u3.ZipCompression;
import p453u3.Zippable;
import p469w.DnsFilteringManager;
import p484x4.FileType;
import p496y6.Closeable;
import p496y6.Utils4;
import p502z2.PrivateDnsConflictManager;
import p509F2.Logger2;
import p509F2.LoggerFactory;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;
import p522kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: l0.a, reason: use source file name */
/* JADX INFO: compiled from: LogDataManager.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000Ø\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 g2\u00020\u0001:\tS5,3>@FD;B\u0087\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\u0006\u0010\u0019\u001a\u00020\u0018\u0012\u0006\u0010\u001b\u001a\u00020\u001a\u0012\u0006\u0010\u001d\u001a\u00020\u001c\u0012\u0006\u0010\u001f\u001a\u00020\u001e\u0012\u0006\u0010!\u001a\u00020 ¢\u0006\u0004\b\"\u0010#J3\u0010,\u001a\u0004\u0018\u00010+2\b\u0010%\u001a\u0004\u0018\u00010$2\b\b\u0002\u0010'\u001a\u00020&2\u000e\b\u0002\u0010*\u001a\b\u0012\u0004\u0012\u00020)0(¢\u0006\u0004\b,\u0010-J;\u00103\u001a\u0002022\b\u0010%\u001a\u0004\u0018\u00010$2\u0006\u0010/\u001a\u00020.2\n\b\u0002\u00101\u001a\u0004\u0018\u0001002\f\u0010*\u001a\b\u0012\u0004\u0012\u00020)0(H\u0002¢\u0006\u0004\b3\u00104J\u000f\u00105\u001a\u00020&H\u0002¢\u0006\u0004\b5\u00106J\u000f\u00107\u001a\u00020&H\u0002¢\u0006\u0004\b7\u00106J!\u0010;\u001a\u0004\u0018\u00010+2\u0006\u00109\u001a\u0002082\u0006\u0010:\u001a\u00020+H\u0002¢\u0006\u0004\b;\u0010<J\u0013\u0010>\u001a\u00020=*\u00020=H\u0002¢\u0006\u0004\b>\u0010?J\u0013\u0010@\u001a\u00020=*\u00020=H\u0002¢\u0006\u0004\b@\u0010?J/\u0010D\u001a\u00020=*\u00020=2\u0006\u0010A\u001a\u00020&2\u0012\u0010C\u001a\u000e\u0012\u0004\u0012\u00020&\u0012\u0004\u0012\u00020&0BH\u0002¢\u0006\u0004\bD\u0010EJ\u0013\u0010F\u001a\u00020=*\u00020=H\u0002¢\u0006\u0004\bF\u0010?J\u0013\u0010H\u001a\u00020&*\u00020GH\u0002¢\u0006\u0004\bH\u0010IJ\u001f\u0010L\u001a\b\u0012\u0004\u0012\u00020K0J*\b\u0012\u0004\u0012\u00020)0(H\u0002¢\u0006\u0004\bL\u0010MJ\u0013\u0010O\u001a\u00020&*\u00020NH\u0002¢\u0006\u0004\bO\u0010PR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bQ\u0010RR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bS\u0010TR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u0010UR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u0010VR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010WR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u0010XR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b>\u0010YR\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b@\u0010ZR\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bF\u0010[R\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bD\u0010\\R\u0014\u0010\u0017\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u0010]R\u0014\u0010\u0019\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bL\u0010^R\u0014\u0010\u001d\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bO\u0010_R\u0014\u0010\u001f\u001a\u00020\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bH\u0010`R\u0014\u0010!\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\ba\u0010bR\u0014\u0010f\u001a\u00020c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bd\u0010e¨\u0006h"}, m19802d2 = {"Ll0/a;", "", "Ll0/b;", "sections", "LJ/o;", "impExManager", "Lh/m;", "pcapManager", "Ls1/a;", "configurations", "LI2/e;", "connectivityManager", "Lz2/f;", "privateDnsConflictManager", "Lw/b;", "dnsFilteringManager", "LH/g;", "httpsFilteringManager", "Lh/d;", "appsProvider", "Lh/k;", "loggerConfigurator", "Lt3/a;", "fsAdapter", "Lp2/e;", "bus", "Lu3/b;", "zipperFactory", "Lt4/t;", "threader", "La3/c;", "jsonSerializer", "Lp2/M;", "threading", "<init>", "(Ll0/b;LJ/o;Lh/m;Ls1/a;LI2/e;Lz2/f;Lw/b;LH/g;Lh/d;Lh/k;Lt3/a;Lp2/e;Lu3/b;Lt4/t;La3/c;Lp2/M;)V", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "", "fileName", "", "Ll0/a$e;", "exportConfig", "Ljava/io/File;", "e", "(Landroid/content/Context;Ljava/lang/String;Ljava/util/Set;)Ljava/io/File;", "Landroid/net/Uri;", "uri", "Ll0/a$f;", "progressHolder", "Lm6/E;", "f", "(Landroid/content/Context;Landroid/net/Uri;Ll0/a$f;Ljava/util/Set;)V", DateTokenConverter.CONVERTER_KEY, "()Ljava/lang/String;", "c", "Lo3/c;", "originalUrl", "tempDir", "k", "(Lo3/c;Ljava/io/File;)Ljava/io/File;", "LG4/a;", "g", "(LG4/a;)LG4/a;", "h", "title", "", "bundleSection", "j", "(LG4/a;Ljava/lang/String;Ljava/util/Map;)LG4/a;", IntegerTokenConverter.CONVERTER_KEY, "LH/i;", "n", "(LH/i;)Ljava/lang/String;", "", "Ll0/a$k;", "l", "(Ljava/util/Set;)Ljava/util/List;", "Lcom/adguard/corelibs/CoreLibs$Versions;", "m", "(Lcom/adguard/corelibs/CoreLibs$Versions;)Ljava/lang/String;", "a", "Ll0/b;", "b", "LJ/o;", "Lh/m;", "Ls1/a;", "LI2/e;", "Lz2/f;", "Lw/b;", "LH/g;", "Lh/d;", "Lh/k;", "Lt3/a;", "Lp2/e;", "Lt4/t;", "La3/c;", "o", "Lp2/M;", "Lu3/a;", "p", "Lu3/a;", "zipper", "q", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class LogDataManager {

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: r */
    public static final Logger2 f16782r = LoggerFactory.f1319a.m1582b(Reflection.m19809b(LogDataManager.class));

    /* JADX INFO: renamed from: s */
    public static final Lazy5<Pattern> f16783s = LazyJVM.m21605a(c.f16802e);

    /* JADX INFO: renamed from: t */
    public static final Set<e> f16784t = Sets2.m22034i(e.C7821e.f16807a, e.f.f16808a, e.i.f16811a, e.c.f16805a, e.b.f16804a, e.h.f16810a, e.d.f16806a, e.a.f16803a, new e.g(_Arrays.m22171G0(Category.values())));

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final LogDataSections sections;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final StorageImpExManager impExManager;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final PcapManager pcapManager;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final Configurations configurations;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final ConnectivityManager connectivityManager;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final PrivateDnsConflictManager privateDnsConflictManager;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public final DnsFilteringManager dnsFilteringManager;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public final HttpsFilteringManager httpsFilteringManager;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final AppsProvider appsProvider;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final LoggerConfigurator2 loggerConfigurator;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public final InterfaceC7168a fsAdapter;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public final Bus bus;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public final Threader threader;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public final JsonSerializer2 jsonSerializer;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public final Threading threading;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    public final AndroidZipper zipper;

    /* JADX INFO: renamed from: l0.a$a */
    /* JADX INFO: compiled from: LogDataManager.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class a extends Lambda implements InterfaceC0107a<Unit> {

        /* JADX INFO: renamed from: e */
        public static final a f16801e = new a();

        public a() {
            super(0);
        }

        @Override // p016B6.InterfaceC0107a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            LogDataManager.f16782r.info("Log Data manager is initialized");
        }
    }

    /* JADX INFO: renamed from: l0.a$b */
    /* JADX INFO: compiled from: LogDataManager.kt */
    @Metadata(m19801d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bb\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m19802d2 = {"Ll0/a$b;", "Ll0/a$k;", "Lm6/E;", "clear", "()V", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public interface b extends k {
        void clear();
    }

    /* JADX INFO: renamed from: l0.a$c */
    /* JADX INFO: compiled from: LogDataManager.kt */
    @Metadata(m19801d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\n \u0002*\u0004\u0018\u00010\u00010\u0001H\n¢\u0006\u0002\b\u0003"}, m19802d2 = {"<anonymous>", "Ljava/util/regex/Pattern;", "kotlin.jvm.PlatformType", "invoke"}, m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public static final class c extends Lambda implements InterfaceC0107a<Pattern> {

        /* JADX INFO: renamed from: e */
        public static final c f16802e = new c();

        public c() {
            super(0);
        }

        @Override // p016B6.InterfaceC0107a
        public final Pattern invoke() {
            return Pattern.compile("^(set-cookie|cookie|authorization):.*", 2);
        }
    }

    /* JADX INFO: renamed from: l0.a$d, reason: from kotlin metadata */
    /* JADX INFO: compiled from: LogDataManager.kt */
    @Metadata(m19801d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\t\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\bJ\u0017\u0010\n\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\n\u0010\bJ\u0017\u0010\f\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ!\u0010\u0010\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011R#\u0010\u0018\u001a\n \u0013*\u0004\u0018\u00010\u00120\u00128BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0019\u001a\u00020\u000e8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001b\u001a\u00020\u000e8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001b\u0010\u001aR\u0014\u0010\u001c\u001a\u00020\u000e8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001c\u0010\u001aR\u0014\u0010\u001d\u001a\u00020\u000e8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001d\u0010\u001aR\u0014\u0010\u001f\u001a\u00020\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0014\u0010!\u001a\u00020\u000e8\u0002X\u0082T¢\u0006\u0006\n\u0004\b!\u0010\u001aR\u0014\u0010\"\u001a\u00020\u000e8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\"\u0010\u001aR\u0014\u0010#\u001a\u00020\u000e8\u0002X\u0082T¢\u0006\u0006\n\u0004\b#\u0010\u001aR\u0014\u0010$\u001a\u00020\u000e8\u0002X\u0082T¢\u0006\u0006\n\u0004\b$\u0010\u001aR\u0014\u0010%\u001a\u00020\u000e8\u0002X\u0082T¢\u0006\u0006\n\u0004\b%\u0010\u001aR\u0014\u0010&\u001a\u00020\u000e8\u0002X\u0082T¢\u0006\u0006\n\u0004\b&\u0010\u001aR\u0014\u0010'\u001a\u00020\u000e8\u0002X\u0082T¢\u0006\u0006\n\u0004\b'\u0010\u001aR\u0014\u0010(\u001a\u00020\u000e8\u0002X\u0082T¢\u0006\u0006\n\u0004\b(\u0010\u001aR\u001a\u0010*\u001a\u00020)8\u0002X\u0082T¢\u0006\f\n\u0004\b*\u0010+\u0012\u0004\b,\u0010\u0003R\u0014\u0010-\u001a\u00020\u000e8\u0002X\u0082T¢\u0006\u0006\n\u0004\b-\u0010\u001aR\u001a\u00100\u001a\b\u0012\u0004\u0012\u00020/0.8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u00101¨\u00062"}, m19802d2 = {"Ll0/a$d;", "", "<init>", "()V", "Lo3/a;", "fsAdapter", "Lo3/c;", "e", "(Lo3/a;)Lo3/c;", "b", "c", "Lt3/a;", "g", "(Lt3/a;)Lo3/c;", "", "dirName", DateTokenConverter.CONVERTER_KEY, "(Lo3/a;Ljava/lang/String;)Lo3/c;", "Ljava/util/regex/Pattern;", "kotlin.jvm.PlatformType", "SANITIZING_PATTERN$delegate", "Lm6/g;", "f", "()Ljava/util/regex/Pattern;", "SANITIZING_PATTERN", "APPS_NAME", "Ljava/lang/String;", "DUMP_DIR", "EXPORTED_SHARED_PREFS_DIR", "HAR_DIR", "LF2/n;", "LOG", "LF2/n;", "LOGS_DIR", "LOG_FILE_NAME", "PCAP_DIR", "SETTINGS_FILE_NAME", "SHARED_PREFS_DIR", "STATE_NAME", "TEMP_SANITIZED_DIR", "THREAD_DUMP_NAME", "", "ZIP_LEVEL", "I", "getZIP_LEVEL$annotations", "ZIP_SUFFIX", "", "Ll0/a$e;", "defaultExportConfig", "Ljava/util/Set;", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class Companion {
        public Companion() {
        }

        /* JADX INFO: renamed from: b */
        public final InterfaceC6792c m19894b(InterfaceC6790a fsAdapter) {
            Intrinsics.m19859f(fsAdapter, "fsAdapter");
            return m19896d(fsAdapter, "dump");
        }

        /* JADX INFO: renamed from: c */
        public final InterfaceC6792c m19895c(InterfaceC6790a fsAdapter) {
            Intrinsics.m19859f(fsAdapter, "fsAdapter");
            return m19896d(fsAdapter, "har");
        }

        /* JADX INFO: renamed from: d */
        public final InterfaceC6792c m19896d(InterfaceC6790a fsAdapter, String dirName) {
            InterfaceC6792c interfaceC6792cMo22546b;
            InterfaceC6792c interfaceC6792cMo18810e = fsAdapter.mo18810e();
            if (interfaceC6792cMo18810e == null || (interfaceC6792cMo22546b = interfaceC6792cMo18810e.mo22546b(dirName)) == null) {
                return null;
            }
            if (!fsAdapter.mo18833r(interfaceC6792cMo22546b)) {
                fsAdapter.mo18829n(interfaceC6792cMo22546b);
            }
            if (fsAdapter.mo18833r(interfaceC6792cMo22546b)) {
                return interfaceC6792cMo22546b;
            }
            return null;
        }

        /* JADX INFO: renamed from: e */
        public final InterfaceC6792c m19897e(InterfaceC6790a fsAdapter) {
            Intrinsics.m19859f(fsAdapter, "fsAdapter");
            return m19896d(fsAdapter, "pcap");
        }

        /* JADX INFO: renamed from: f */
        public final Pattern m19898f() {
            return (Pattern) LogDataManager.f16783s.getValue();
        }

        /* JADX INFO: renamed from: g */
        public final InterfaceC6792c m19899g(InterfaceC7168a fsAdapter) {
            Intrinsics.m19859f(fsAdapter, "fsAdapter");
            InterfaceC6792c interfaceC6792cMo22546b = fsAdapter.mo18832q().mo22546b("shared_prefs");
            if (fsAdapter.mo18833r(interfaceC6792cMo22546b)) {
                return interfaceC6792cMo22546b;
            }
            return null;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: l0.a$e */
    /* JADX INFO: compiled from: LogDataManager.kt */
    @Metadata(m19801d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\t\u0004\u0005\u0006\u0007\b\t\n\u000b\fB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\t\r\u000e\u000f\u0010\u0011\u0012\u0013\u0014\u0015¨\u0006\u0016"}, m19802d2 = {"Ll0/a$e;", "", "<init>", "()V", "a", "b", "c", DateTokenConverter.CONVERTER_KEY, "e", "f", "g", "h", IntegerTokenConverter.CONVERTER_KEY, "Ll0/a$e$a;", "Ll0/a$e$b;", "Ll0/a$e$c;", "Ll0/a$e$d;", "Ll0/a$e$e;", "Ll0/a$e$f;", "Ll0/a$e$g;", "Ll0/a$e$h;", "Ll0/a$e$i;", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static abstract class e {

        /* JADX INFO: renamed from: l0.a$e$a */
        /* JADX INFO: compiled from: LogDataManager.kt */
        @Metadata(m19801d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m19802d2 = {"Ll0/a$e$a;", "Ll0/a$e;", "<init>", "()V", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
        public static final class a extends e {

            /* JADX INFO: renamed from: a */
            public static final a f16803a = new a();

            public a() {
                super(null);
            }
        }

        /* JADX INFO: renamed from: l0.a$e$b */
        /* JADX INFO: compiled from: LogDataManager.kt */
        @Metadata(m19801d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m19802d2 = {"Ll0/a$e$b;", "Ll0/a$e;", "<init>", "()V", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
        public static final class b extends e {

            /* JADX INFO: renamed from: a */
            public static final b f16804a = new b();

            public b() {
                super(null);
            }
        }

        /* JADX INFO: renamed from: l0.a$e$c */
        /* JADX INFO: compiled from: LogDataManager.kt */
        @Metadata(m19801d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m19802d2 = {"Ll0/a$e$c;", "Ll0/a$e;", "<init>", "()V", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
        public static final class c extends e {

            /* JADX INFO: renamed from: a */
            public static final c f16805a = new c();

            public c() {
                super(null);
            }
        }

        /* JADX INFO: renamed from: l0.a$e$d */
        /* JADX INFO: compiled from: LogDataManager.kt */
        @Metadata(m19801d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m19802d2 = {"Ll0/a$e$d;", "Ll0/a$e;", "<init>", "()V", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
        public static final class d extends e {

            /* JADX INFO: renamed from: a */
            public static final d f16806a = new d();

            public d() {
                super(null);
            }
        }

        /* JADX INFO: renamed from: l0.a$e$e, reason: collision with other inner class name */
        /* JADX INFO: compiled from: LogDataManager.kt */
        @Metadata(m19801d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m19802d2 = {"Ll0/a$e$e;", "Ll0/a$e;", "<init>", "()V", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
        public static final class C7821e extends e {

            /* JADX INFO: renamed from: a */
            public static final C7821e f16807a = new C7821e();

            public C7821e() {
                super(null);
            }
        }

        /* JADX INFO: renamed from: l0.a$e$f */
        /* JADX INFO: compiled from: LogDataManager.kt */
        @Metadata(m19801d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m19802d2 = {"Ll0/a$e$f;", "Ll0/a$e;", "<init>", "()V", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
        public static final class f extends e {

            /* JADX INFO: renamed from: a */
            public static final f f16808a = new f();

            public f() {
                super(null);
            }
        }

        /* JADX INFO: renamed from: l0.a$e$g */
        /* JADX INFO: compiled from: LogDataManager.kt */
        @Metadata(m19801d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0007\u0010\t¨\u0006\n"}, m19802d2 = {"Ll0/a$e$g;", "Ll0/a$e;", "", "LJ/a;", "categories", "<init>", "(Ljava/util/Set;)V", "a", "Ljava/util/Set;", "()Ljava/util/Set;", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
        public static final class g extends e {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata */
            public final Set<Category> categories;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public g(Set<? extends Category> categories) {
                super(null);
                Intrinsics.m19859f(categories, "categories");
                this.categories = categories;
            }

            /* JADX INFO: renamed from: a */
            public final Set<Category> m19900a() {
                return this.categories;
            }
        }

        /* JADX INFO: renamed from: l0.a$e$h */
        /* JADX INFO: compiled from: LogDataManager.kt */
        @Metadata(m19801d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m19802d2 = {"Ll0/a$e$h;", "Ll0/a$e;", "<init>", "()V", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
        public static final class h extends e {

            /* JADX INFO: renamed from: a */
            public static final h f16810a = new h();

            public h() {
                super(null);
            }
        }

        /* JADX INFO: renamed from: l0.a$e$i */
        /* JADX INFO: compiled from: LogDataManager.kt */
        @Metadata(m19801d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m19802d2 = {"Ll0/a$e$i;", "Ll0/a$e;", "<init>", "()V", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
        public static final class i extends e {

            /* JADX INFO: renamed from: a */
            public static final i f16811a = new i();

            public i() {
                super(null);
            }
        }

        public e() {
        }

        public /* synthetic */ e(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: l0.a$f */
    /* JADX INFO: compiled from: LogDataManager.kt */
    @Metadata(m19801d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0002\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m19802d2 = {"Ll0/a$f;", "", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class f {
    }

    /* JADX INFO: renamed from: l0.a$g */
    /* JADX INFO: compiled from: LogDataManager.kt */
    @Metadata(m19801d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\n\u0018\u00002\u00020\u0001B%\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rR\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0014¨\u0006\u0015"}, m19802d2 = {"Ll0/a$g;", "Ll0/a$k;", "", "Lo3/c;", "files", "", Action.KEY_ATTRIBUTE, "Lt3/a;", "fsAdapter", "<init>", "(Ljava/util/List;Ljava/lang/String;Lt3/a;)V", "", "a", "()J", "Ljava/util/List;", "b", "()Ljava/util/List;", "Ljava/lang/String;", "c", "()Ljava/lang/String;", "Lt3/a;", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class g implements k {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final List<InterfaceC6792c> files;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public final String key;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        public final InterfaceC7168a fsAdapter;

        /* JADX WARN: Multi-variable type inference failed */
        public g(List<? extends InterfaceC6792c> files, String key, InterfaceC7168a fsAdapter) {
            Intrinsics.m19859f(files, "files");
            Intrinsics.m19859f(key, "key");
            Intrinsics.m19859f(fsAdapter, "fsAdapter");
            this.files = files;
            this.key = key;
            this.fsAdapter = fsAdapter;
        }

        @Override // p360l0.LogDataManager.k
        /* JADX INFO: renamed from: a */
        public long mo19901a() {
            long jMo18813k;
            long j9 = 0;
            for (InterfaceC6792c interfaceC6792c : this.files) {
                try {
                    jMo18813k = this.fsAdapter.mo18813k(interfaceC6792c);
                } catch (Throwable unused) {
                    LogDataManager.f16782r.error("The error occurred while getting length of file " + interfaceC6792c);
                    jMo18813k = 0L;
                }
                j9 += jMo18813k;
            }
            return j9;
        }

        /* JADX INFO: renamed from: b */
        public final List<InterfaceC6792c> m19902b() {
            return this.files;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final String getKey() {
            return this.key;
        }
    }

    /* JADX INFO: renamed from: l0.a$h */
    /* JADX INFO: compiled from: LogDataManager.kt */
    @Metadata(m19801d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\n\u0018\u00002\u00020\u0001B'\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rR\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0014¨\u0006\u0015"}, m19802d2 = {"Ll0/a$h;", "Ll0/a$k;", "", "Lo3/c;", "files", "", Action.KEY_ATTRIBUTE, "Lt3/a;", "fsAdapter", "<init>", "(Ljava/util/List;Ljava/lang/String;Lt3/a;)V", "", "a", "()J", "Ljava/util/List;", "b", "()Ljava/util/List;", "Ljava/lang/String;", "c", "()Ljava/lang/String;", "Lt3/a;", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class h implements k {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final List<InterfaceC6792c> files;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public final String key;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        public final InterfaceC7168a fsAdapter;

        /* JADX WARN: Multi-variable type inference failed */
        public h(List<? extends InterfaceC6792c> files, String str, InterfaceC7168a fsAdapter) {
            Intrinsics.m19859f(files, "files");
            Intrinsics.m19859f(fsAdapter, "fsAdapter");
            this.files = files;
            this.key = str;
            this.fsAdapter = fsAdapter;
        }

        @Override // p360l0.LogDataManager.k
        /* JADX INFO: renamed from: a */
        public long mo19901a() {
            long jMo18813k;
            long j9 = 0;
            for (InterfaceC6792c interfaceC6792c : this.files) {
                try {
                    jMo18813k = this.fsAdapter.mo18813k(interfaceC6792c);
                } catch (Throwable unused) {
                    LogDataManager.f16782r.error("The error occurred while getting length of file " + interfaceC6792c);
                    jMo18813k = 0L;
                }
                j9 += jMo18813k;
            }
            return j9;
        }

        /* JADX INFO: renamed from: b */
        public final List<InterfaceC6792c> m19904b() {
            return this.files;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final String getKey() {
            return this.key;
        }
    }

    /* JADX INFO: renamed from: l0.a$i */
    /* JADX INFO: compiled from: LogDataManager.kt */
    @Metadata(m19801d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u0015R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0016¨\u0006\u0017"}, m19802d2 = {"Ll0/a$i;", "Ll0/a$b;", "Lo3/c;", "url", "", Action.KEY_ATTRIBUTE, "Lt3/a;", "fsAdapter", "<init>", "(Lo3/c;Ljava/lang/String;Lt3/a;)V", "", "a", "()J", "Lm6/E;", "clear", "()V", "Lo3/c;", "c", "()Lo3/c;", "b", "Ljava/lang/String;", "()Ljava/lang/String;", "Lt3/a;", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class i implements b {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final InterfaceC6792c url;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public final String key;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        public final InterfaceC7168a fsAdapter;

        public i(InterfaceC6792c url, String str, InterfaceC7168a fsAdapter) {
            Intrinsics.m19859f(url, "url");
            Intrinsics.m19859f(fsAdapter, "fsAdapter");
            this.url = url;
            this.key = str;
            this.fsAdapter = fsAdapter;
        }

        @Override // p360l0.LogDataManager.k
        /* JADX INFO: renamed from: a */
        public long mo19901a() {
            try {
                return this.fsAdapter.mo18813k(this.url);
            } catch (Throwable unused) {
                LogDataManager.f16782r.error("The error occurred while getting length of file " + this.url);
                return 0L;
            }
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getKey() {
            return this.key;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final InterfaceC6792c getUrl() {
            return this.url;
        }

        @Override // p360l0.LogDataManager.b
        public void clear() {
            this.fsAdapter.mo18828m(this.url);
        }
    }

    /* JADX INFO: renamed from: l0.a$j */
    /* JADX INFO: compiled from: LogDataManager.kt */
    @Metadata(m19801d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\n\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\n\u001a\u0004\b\r\u0010\f¨\u0006\u000e"}, m19802d2 = {"Ll0/a$j;", "Ll0/a$k;", "", Action.KEY_ATTRIBUTE, TypedValues.Custom.S_STRING, "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "", "a", "()J", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "c", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class j implements k {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final String key;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public final String string;

        public j(String key, String string) {
            Intrinsics.m19859f(key, "key");
            Intrinsics.m19859f(string, "string");
            this.key = key;
            this.string = string;
        }

        @Override // p360l0.LogDataManager.k
        /* JADX INFO: renamed from: a */
        public long mo19901a() {
            return CharSequenceExtensions.m79b(this.string, 0, 0, 3, null);
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getKey() {
            return this.key;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final String getString() {
            return this.string;
        }
    }

    /* JADX INFO: renamed from: l0.a$k */
    /* JADX INFO: compiled from: LogDataManager.kt */
    @Metadata(m19801d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0003\bb\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m19802d2 = {"Ll0/a$k;", "", "", "a", "()J", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public interface k {
        /* JADX INFO: renamed from: a */
        long mo19901a();
    }

    /* JADX INFO: renamed from: l0.a$l */
    /* JADX INFO: compiled from: Comparisons.kt */
    @Metadata(m19801d1 = {"\u0000\f\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0007\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u00002\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00018\u00008\u00002\u000e\u0010\u0003\u001a\n \u0001*\u0004\u0018\u00018\u00008\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m19802d2 = {"T", "kotlin.jvm.PlatformType", "a", "b", "", "compare", "(Ljava/lang/Object;Ljava/lang/Object;)I", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class l<T> implements Comparator {
        @Override // java.util.Comparator
        public final int compare(T t9, T t10) {
            return Comparisons3.m23542d(Long.valueOf(new File(((InterfaceC6792c) t9).mo22545a()).lastModified()), Long.valueOf(new File(((InterfaceC6792c) t10).mo22545a()).lastModified()));
        }
    }

    public LogDataManager(LogDataSections sections, StorageImpExManager impExManager, PcapManager pcapManager, Configurations configurations, ConnectivityManager connectivityManager, PrivateDnsConflictManager privateDnsConflictManager, DnsFilteringManager dnsFilteringManager, HttpsFilteringManager httpsFilteringManager, AppsProvider appsProvider, LoggerConfigurator2 loggerConfigurator, InterfaceC7168a fsAdapter, Bus bus, AndroidZipperFactory zipperFactory, Threader threader, JsonSerializer2 jsonSerializer, Threading threading) {
        Intrinsics.m19859f(sections, "sections");
        Intrinsics.m19859f(impExManager, "impExManager");
        Intrinsics.m19859f(pcapManager, "pcapManager");
        Intrinsics.m19859f(configurations, "configurations");
        Intrinsics.m19859f(connectivityManager, "connectivityManager");
        Intrinsics.m19859f(privateDnsConflictManager, "privateDnsConflictManager");
        Intrinsics.m19859f(dnsFilteringManager, "dnsFilteringManager");
        Intrinsics.m19859f(httpsFilteringManager, "httpsFilteringManager");
        Intrinsics.m19859f(appsProvider, "appsProvider");
        Intrinsics.m19859f(loggerConfigurator, "loggerConfigurator");
        Intrinsics.m19859f(fsAdapter, "fsAdapter");
        Intrinsics.m19859f(bus, "bus");
        Intrinsics.m19859f(zipperFactory, "zipperFactory");
        Intrinsics.m19859f(threader, "threader");
        Intrinsics.m19859f(jsonSerializer, "jsonSerializer");
        Intrinsics.m19859f(threading, "threading");
        this.sections = sections;
        this.impExManager = impExManager;
        this.pcapManager = pcapManager;
        this.configurations = configurations;
        this.connectivityManager = connectivityManager;
        this.privateDnsConflictManager = privateDnsConflictManager;
        this.dnsFilteringManager = dnsFilteringManager;
        this.httpsFilteringManager = httpsFilteringManager;
        this.appsProvider = appsProvider;
        this.loggerConfigurator = loggerConfigurator;
        this.fsAdapter = fsAdapter;
        this.bus = bus;
        this.threader = threader;
        this.jsonSerializer = jsonSerializer;
        this.threading = threading;
        this.zipper = zipperFactory.mo25107a(fsAdapter);
        threading.getBackground().mo22949a(a.f16801e);
    }

    /* JADX INFO: renamed from: c */
    public final String m19881c() {
        List<AppsProvider.d> listMo15267a = this.appsProvider.mo15267a(false);
        MarkdownBuilder markdownBuilderM1735e = new MarkdownBuilder().m1735e("Installed Apps");
        ArrayList arrayList = new ArrayList(Iterables2.m22336x(listMo15267a, 10));
        for (AppsProvider.d dVar : listMo15267a) {
            arrayList.add("app_name: " + dVar.getCh.qos.logback.core.joran.action.Action.NAME_ATTRIBUTE java.lang.String() + ", package_name: " + dVar.getPackageName() + ", uid: " + dVar.getUid());
        }
        return markdownBuilderM1735e.m1736f(arrayList).toString();
    }

    /* JADX INFO: renamed from: d */
    public final String m19882d() {
        SettingsBundleToExportWithLogs settingsBundleToExportWithLogs = new SettingsBundleToExportWithLogs(this.sections, this.jsonSerializer);
        return m19888j(m19888j(m19888j(m19888j(m19888j(m19888j(m19888j(m19888j(m19888j(m19888j(m19888j(m19888j(m19888j(m19888j(m19888j(m19888j(m19888j(m19888j(m19888j(m19888j(m19888j(m19887i(m19886h(m19885g(new MarkdownBuilder()))), "General application Settings", settingsBundleToExportWithLogs.m19953i()), "Dev only", settingsBundleToExportWithLogs.m19946b()), "UI Settings", settingsBundleToExportWithLogs.m19963s()), "Filters", settingsBundleToExportWithLogs.m19951g()), "Filtering settings", settingsBundleToExportWithLogs.m19950f()), "Stealth mode settings", settingsBundleToExportWithLogs.m19962r()), "HTTPS Filtering info", settingsBundleToExportWithLogs.m19954j()), "Outbound Proxy", settingsBundleToExportWithLogs.m19956l()), "Protection settings", settingsBundleToExportWithLogs.m19958n()), "Samsung Pay detection", settingsBundleToExportWithLogs.m19960p()), "App conflicts", settingsBundleToExportWithLogs.m19945a()), "Widgets settings", settingsBundleToExportWithLogs.m19965u()), "VPN service", settingsBundleToExportWithLogs.m19964t()), "Providers", settingsBundleToExportWithLogs.m19959o()), "DNS filtering", settingsBundleToExportWithLogs.m19947c()), "DNS filters", settingsBundleToExportWithLogs.m19948d()), "Userscripts", settingsBundleToExportWithLogs.m19949e()), "Statistics", settingsBundleToExportWithLogs.m19961q()), "Firewall", settingsBundleToExportWithLogs.m19952h()), "Plus settings", settingsBundleToExportWithLogs.m19957m()), "Integration settings", settingsBundleToExportWithLogs.m19955k()).toString();
    }

    /* JADX INFO: renamed from: e */
    public final File m19883e(Context context, String fileName, Set<? extends e> exportConfig) {
        InterfaceC6792c interfaceC6792cMo18810e;
        Intrinsics.m19859f(fileName, "fileName");
        Intrinsics.m19859f(exportConfig, "exportConfig");
        if (context == null || (interfaceC6792cMo18810e = this.fsAdapter.mo18810e()) == null) {
            return null;
        }
        InterfaceC6792c interfaceC6792cMo22546b = interfaceC6792cMo18810e.mo22546b(fileName + "." + FileType.Zip.getExtension());
        if (!this.fsAdapter.mo18833r(interfaceC6792cMo22546b)) {
            this.fsAdapter.mo18825i(interfaceC6792cMo22546b);
        }
        File file = new File(interfaceC6792cMo22546b.mo22545a());
        try {
            m19884f(context, Uri.fromFile(file), null, exportConfig);
            return file;
        } catch (Throwable th) {
            f16782r.error("The error occurred while exporting logs", th);
            return null;
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m19884f(Context context, Uri uri, f progressHolder, Set<? extends e> exportConfig) throws IOException {
        f16782r.info("Logs export is starting...");
        if (context == null) {
            throw new IOException("Context is null");
        }
        File file = new File(context.getCacheDir(), "temp_sanitized_logs");
        if (file.exists()) {
            Utils4.m26241l(file);
        }
        file.mkdirs();
        try {
            List<k> listM19890l = m19890l(exportConfig);
            Iterator<T> it = listM19890l.iterator();
            long jMo19901a = 0;
            while (it.hasNext()) {
                jMo19901a += ((k) it.next()).mo19901a();
            }
            f16782r.info("The log files size in bytes: " + jMo19901a);
            List listM22315c = CollectionsJVM.m22315c();
            for (k kVar : listM19890l) {
                if (kVar instanceof g) {
                    Iterator<T> it2 = ((g) kVar).m19902b().iterator();
                    while (it2.hasNext()) {
                        File fileM19889k = m19889k((InterfaceC6792c) it2.next(), file);
                        if (fileM19889k != null) {
                            String absolutePath = fileM19889k.getAbsolutePath();
                            Intrinsics.m19858e(absolutePath, "getAbsolutePath(...)");
                            listM22315c.add(new Zippable.b(absolutePath, ((g) kVar).getKey() + "/" + fileM19889k.getName()));
                        }
                    }
                } else if (kVar instanceof h) {
                    for (InterfaceC6792c interfaceC6792c : ((h) kVar).m19904b()) {
                        String strMo22547c = interfaceC6792c.mo22547c();
                        if (((h) kVar).getKey() != null) {
                            strMo22547c = ((h) kVar).getKey() + "/" + strMo22547c;
                        }
                        listM22315c.add(new Zippable.b(interfaceC6792c.mo22545a(), strMo22547c));
                    }
                } else if (kVar instanceof i) {
                    String strMo22547c2 = ((i) kVar).getUrl().mo22547c();
                    if (((i) kVar).getKey() != null) {
                        strMo22547c2 = ((i) kVar).getKey() + "/" + strMo22547c2;
                    }
                    listM22315c.add(new Zippable.b(((i) kVar).getUrl().mo22545a(), strMo22547c2));
                } else if (kVar instanceof j) {
                    listM22315c.add(new Zippable.c(((j) kVar).getString(), ((j) kVar).getKey()));
                }
            }
            if (!AndroidZipper.a.m25105a(this.zipper, CollectionsJVM.m22313a(listM22315c), uri, ZipCompression.BestCompression, null, 8, null)) {
                throw new IOException("Failed to create ZIP archive");
            }
            for (k kVar2 : listM19890l) {
                if (kVar2 instanceof b) {
                    ((b) kVar2).clear();
                }
            }
            if (file.exists()) {
                Utils4.m26241l(file);
            }
        } catch (Throwable th) {
            if (file.exists()) {
                Utils4.m26241l(file);
            }
            throw th;
        }
    }

    /* JADX INFO: renamed from: g */
    public final MarkdownBuilder m19885g(MarkdownBuilder markdownBuilder) {
        markdownBuilder.m1735e("Application information");
        String str = "app_version = " + this.configurations.getAppVersion();
        String str2 = "version_title = " + this.configurations.getVersionTitle();
        CoreLibs.Versions coreLibsVersions = CoreLibs.getCoreLibsVersions();
        Intrinsics.m19858e(coreLibsVersions, "getCoreLibsVersions(...)");
        markdownBuilder.m1736f(Collections5.m22328p(str, str2, "core_libs_versions = " + m19891m(coreLibsVersions), "dns_libs_versions = 2.10.2", "multikit_version = 4.0.24"));
        return markdownBuilder;
    }

    /* JADX INFO: renamed from: h */
    public final MarkdownBuilder m19886h(MarkdownBuilder markdownBuilder) {
        markdownBuilder.m1735e("Current device information");
        markdownBuilder.m1736f(Collections5.m22328p("brand = " + Build.BRAND, "manufacturer = " + Build.MANUFACTURER, "model = " + Build.MODEL, "version = " + Build.VERSION.RELEASE));
        markdownBuilder.m1737g("security_patch = " + Build.VERSION.SECURITY_PATCH);
        return markdownBuilder;
    }

    /* JADX INFO: renamed from: i */
    public final MarkdownBuilder m19887i(MarkdownBuilder markdownBuilder) {
        markdownBuilder.m1735e("Environment information");
        markdownBuilder.m1736f(Collections5.m22328p("connectivity_state = " + this.connectivityManager.m2375j().getConnectivityState(), "private_dns = " + PrivateDnsConflictManager.a.m26322a(this.privateDnsConflictManager, false, 1, null).getMessage(), "system_dns = " + _Collections.m21932v0(this.dnsFilteringManager.mo25488I().m25510a(), ", ", null, null, 0, null, null, 62, null), "https_filtering = " + m19892n(this.httpsFilteringManager.mo1984I().getHttpsFilteringState())));
        return markdownBuilder;
    }

    /* JADX INFO: renamed from: j */
    public final MarkdownBuilder m19888j(MarkdownBuilder markdownBuilder, String str, Map<String, String> map) {
        markdownBuilder.m1735e(str);
        ArrayList arrayList = new ArrayList(map.size());
        for (Map.Entry<String, String> entry : map.entrySet()) {
            arrayList.add(((Object) entry.getKey()) + ": " + ((Object) entry.getValue()));
        }
        markdownBuilder.m1736f(arrayList);
        return markdownBuilder;
    }

    /* JADX INFO: renamed from: k */
    public final File m19889k(InterfaceC6792c originalUrl, File tempDir) {
        File file = new File(tempDir, originalUrl.mo22547c());
        Matcher matcher = INSTANCE.m19898f().matcher("");
        Intrinsics.m19858e(matcher, "matcher(...)");
        InputStream inputStreamMo18812h = this.fsAdapter.mo18812h(originalUrl);
        if (inputStreamMo18812h == null) {
            f16782r.warn("Failed to open input stream for " + originalUrl + ", skipping file");
            return null;
        }
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStreamMo18812h));
            try {
                BufferedWriter bufferedWriter = new BufferedWriter(new SentryFileWriter(file));
                while (true) {
                    try {
                        String line = bufferedReader.readLine();
                        if (line == null) {
                            Unit unit = Unit.f18551a;
                            Closeable.m26207a(bufferedWriter, null);
                            Closeable.m26207a(bufferedReader, null);
                            return file;
                        }
                        Intrinsics.m19856c(line);
                        matcher.reset(line);
                        bufferedWriter.write(matcher.replaceAll("$1: [stripped]"));
                        bufferedWriter.newLine();
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            Closeable.m26207a(bufferedWriter, th);
                            throw th2;
                        }
                    }
                    try {
                        throw th;
                    } catch (Throwable th3) {
                        Closeable.m26207a(bufferedReader, th);
                        throw th3;
                    }
                }
            } catch (Throwable th4) {
                throw th4;
            }
        } catch (Exception e9) {
            f16782r.error("Failed to sanitize log file " + originalUrl, e9);
            return null;
        }
    }

    /* JADX INFO: renamed from: l */
    public final List<k> m19890l(Set<? extends e> set) throws IOException {
        k iVar;
        ExportState exportStateMo2882b;
        k jVar;
        List<InterfaceC6792c> listM22325m;
        List<InterfaceC6792c> listM22325m2;
        List listM22325m3;
        List<InterfaceC6792c> listM22325m4;
        ArrayList arrayList = new ArrayList(Iterables2.m22336x(set, 10));
        for (e eVar : set) {
            if (Intrinsics.m19854a(eVar, e.C7821e.f16807a)) {
                InterfaceC6792c interfaceC6792cM15325e = this.loggerConfigurator.m15325e();
                if (interfaceC6792cM15325e == null || (listM22325m4 = this.fsAdapter.mo18808c(interfaceC6792cM15325e)) == null) {
                    listM22325m4 = Collections5.m22325m();
                }
                jVar = new g(listM22325m4, "log", this.fsAdapter);
            } else {
                if (Intrinsics.m19854a(eVar, e.f.f16808a)) {
                    List<String> listM15329b = this.pcapManager.m15329b();
                    ArrayList arrayList2 = new ArrayList(Iterables2.m22336x(listM15329b, 10));
                    Iterator<T> it = listM15329b.iterator();
                    while (it.hasNext()) {
                        arrayList2.add(this.fsAdapter.mo18826j((String) it.next()));
                    }
                    iVar = new h(arrayList2, null, this.fsAdapter);
                } else if (Intrinsics.m19854a(eVar, e.c.f16805a)) {
                    InterfaceC6792c interfaceC6792cM19894b = INSTANCE.m19894b(this.fsAdapter);
                    if (interfaceC6792cM19894b == null || (listM22325m3 = _Collections.m21896V0(_Collections.m21893S0(this.fsAdapter.mo18808c(interfaceC6792cM19894b), new l()), 3)) == null) {
                        listM22325m3 = Collections5.m22325m();
                    }
                    jVar = new h(listM22325m3, "dump", this.fsAdapter);
                } else if (Intrinsics.m19854a(eVar, e.h.f16810a)) {
                    InterfaceC6792c interfaceC6792cM19899g = INSTANCE.m19899g(this.fsAdapter);
                    if (interfaceC6792cM19899g == null || (listM22325m2 = this.fsAdapter.mo18808c(interfaceC6792cM19899g)) == null) {
                        listM22325m2 = Collections5.m22325m();
                    }
                    jVar = new h(listM22325m2, "android preferences", this.fsAdapter);
                } else if (Intrinsics.m19854a(eVar, e.b.f16804a)) {
                    InterfaceC6792c interfaceC6792cM19895c = INSTANCE.m19895c(this.fsAdapter);
                    if (interfaceC6792cM19895c == null || (listM22325m = this.fsAdapter.mo18808c(interfaceC6792cM19895c)) == null) {
                        listM22325m = Collections5.m22325m();
                    }
                    jVar = new h(listM22325m, "har", this.fsAdapter);
                } else if (Intrinsics.m19854a(eVar, e.i.f16811a)) {
                    jVar = new j("state.md", m19882d());
                } else if (Intrinsics.m19854a(eVar, e.d.f16806a)) {
                    jVar = new j("installed_apps.txt", m19881c());
                } else if (Intrinsics.m19854a(eVar, e.a.f16803a)) {
                    jVar = new j("thread_dump.txt", this.threader.mo24718a());
                } else {
                    if (!(eVar instanceof e.g)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    File fileCreateTempFile = File.createTempFile("settings", ".zip");
                    Set<Category> setM19900a = ((e.g) eVar).m19900a();
                    StorageImpExManager storageImpExManager = this.impExManager;
                    Intrinsics.m19856c(fileCreateTempFile);
                    CollectRequisiteExportResult collectRequisiteExportResultMo2881a = storageImpExManager.mo2881a(Uri.fromFile(fileCreateTempFile));
                    Logger2 logger2 = f16782r;
                    logger2.debug("Export requisite collecting result is: " + collectRequisiteExportResultMo2881a.getExplanation());
                    CollectRequisiteExportResult.RequisiteIsCollected requisiteIsCollected = collectRequisiteExportResultMo2881a instanceof CollectRequisiteExportResult.RequisiteIsCollected ? (CollectRequisiteExportResult.RequisiteIsCollected) collectRequisiteExportResultMo2881a : null;
                    if (requisiteIsCollected == null || (exportStateMo2882b = this.impExManager.mo2882b(Uri.fromFile(fileCreateTempFile), new RequisiteForExport(requisiteIsCollected.getRequisite().getStorage(), requisiteIsCollected.getRequisite().getDataToExport(), _Collections.m21906b1(setM19900a)))) == null) {
                        logger2.error("Failed to export settings to the logs");
                    } else {
                        logger2.debug("Storage export result is: " + exportStateMo2882b.getExplanation());
                    }
                    InterfaceC7168a interfaceC7168a = this.fsAdapter;
                    String absolutePath = fileCreateTempFile.getAbsolutePath();
                    Intrinsics.m19858e(absolutePath, "getAbsolutePath(...)");
                    iVar = new i(interfaceC7168a.mo18826j(absolutePath), null, this.fsAdapter);
                }
                jVar = iVar;
            }
            arrayList.add(jVar);
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: m */
    public final String m19891m(CoreLibs.Versions versions) {
        return "[core=" + versions.core + " contentScript=" + versions.contentScript + " scriptletsLibrary=" + versions.scriptletsLibrary + " stealthScript=" + versions.stealthScript + " userScriptWrapper=" + versions.userScriptWrapper + "]";
    }

    /* JADX INFO: renamed from: n */
    public final String m19892n(HttpsFilteringState httpsFilteringState) {
        Date intermediateValidationDate;
        Date personalValidationDate;
        boolean httpsFilteringEnabled = httpsFilteringState.getHttpsFilteringEnabled();
        CertificateInfo certificateInfo = httpsFilteringState.getCertificateInfo();
        Long lValueOf = null;
        CertificateState state = certificateInfo != null ? certificateInfo.getState() : null;
        CertificateInfo certificateInfo2 = httpsFilteringState.getCertificateInfo();
        String personalName = certificateInfo2 != null ? certificateInfo2.getPersonalName() : null;
        CertificateInfo certificateInfo3 = httpsFilteringState.getCertificateInfo();
        Long lValueOf2 = (certificateInfo3 == null || (personalValidationDate = certificateInfo3.getPersonalValidationDate()) == null) ? null : Long.valueOf(personalValidationDate.getTime());
        CertificateInfo certificateInfo4 = httpsFilteringState.getCertificateInfo();
        String intermediateName = certificateInfo4 != null ? certificateInfo4.getIntermediateName() : null;
        CertificateInfo certificateInfo5 = httpsFilteringState.getCertificateInfo();
        if (certificateInfo5 != null && (intermediateValidationDate = certificateInfo5.getIntermediateValidationDate()) != null) {
            lValueOf = Long.valueOf(intermediateValidationDate.getTime());
        }
        return "enabled: " + httpsFilteringEnabled + ", cert_state: " + state + ", personal_name: " + personalName + ", personal_validation_date: " + lValueOf2 + ", intermediate_name: " + intermediateName + ", intermediate_validation_date: " + lValueOf;
    }
}
