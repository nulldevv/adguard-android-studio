package p000A;

import android.content.Context;
import android.net.Uri;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.joran.action.Action;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.corelibs.proxy.DownloadHelper;
import com.adguard.corelibs.proxy.userscripts.UserscriptParser;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import p016B6.InterfaceC0107a;
import p075I2.ConnectivityManager;
import p108M.ImpExDataConverter;
import p138P2.BaseUpdatableModule;
import p138P2.UpdateState;
import p144Q.ExtensionsSettingsImpExData;
import p174T2.HttpClient;
import p174T2.HttpResponse;
import p174T2.OutputStreamHttpResponseSink;
import p197V7.StringsJVM;
import p238a3.JsonSerializer2;
import p309g.UserscriptParserExtensions;
import p376m6.Lazy5;
import p376m6.LazyJVM;
import p376m6.Tuples;
import p376m6.Tuples3;
import p376m6.Unit;
import p386n6.Collections5;
import p386n6.Iterables2;
import p386n6._Collections;
import p393o3.InterfaceC6792c;
import p402p2.Bus;
import p402p2.Future;
import p402p2.Threading;
import p402p2.WorkExecutor2;
import p441t1.ExtensionsSettingsStorage;
import p443t3.InterfaceC7168a;
import p444t4.AssetsProvider;
import p444t4.Urlizer;
import p496y6.Closeable;
import p496y6.IOStreams;
import p509F2.Logger2;
import p509F2.LoggerFactory;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.FunctionReferenceImpl;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;
import p522kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: A.h, reason: use source file name */
/* JADX INFO: compiled from: ExtensionsManagerImpl.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000®\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\u0018\u0000 c2\u00020\u00012\u00020\u0002:\u00035deBO\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016J1\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u00172\u0006\u0010\u001b\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ)\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u001c0!2\u0006\u0010\u001f\u001a\u00020\u00172\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u0017H\u0002¢\u0006\u0004\b\"\u0010#J)\u0010(\u001a\u0004\u0018\u00010'2\u0006\u0010\u001f\u001a\u00020\u00172\u0006\u0010$\u001a\u00020\u00172\u0006\u0010&\u001a\u00020%H\u0002¢\u0006\u0004\b(\u0010)J)\u0010*\u001a\u0004\u0018\u00010'2\u0006\u0010\u001f\u001a\u00020\u00172\u0006\u0010$\u001a\u00020\u00172\u0006\u0010&\u001a\u00020%H\u0002¢\u0006\u0004\b*\u0010)J\u0015\u0010,\u001a\b\u0012\u0004\u0012\u00020'0+H\u0002¢\u0006\u0004\b,\u0010-J'\u00101\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u000200\u0012\u0004\u0012\u00020%0/0.0+H\u0016¢\u0006\u0004\b1\u0010-J\u0015\u00102\u001a\b\u0012\u0004\u0012\u00020'0+H\u0016¢\u0006\u0004\b2\u0010-J\u0019\u00105\u001a\u0004\u0018\u0001042\u0006\u00103\u001a\u00020%H\u0016¢\u0006\u0004\b5\u00106J\u000f\u00108\u001a\u000207H\u0016¢\u0006\u0004\b8\u00109R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u0010;R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u0010=R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b>\u0010?R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b@\u0010AR\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bB\u0010CR\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bD\u0010ER\u0014\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bF\u0010GR\u0014\u0010\u0012\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bH\u0010IR\u0014\u0010\u0014\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bJ\u0010KR\u001b\u0010Q\u001a\u00020L8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bM\u0010N\u001a\u0004\bO\u0010PR\u0014\u0010U\u001a\u00020R8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bS\u0010TR<\u0010Z\u001a*\u0012\u0004\u0012\u00020\u0017\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001c0!0Vj\u0014\u0012\u0004\u0012\u00020\u0017\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001c0!`W8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bX\u0010YR$\u0010`\u001a\u00020%2\u0006\u0010[\u001a\u00020%8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b\\\u0010]\"\u0004\b^\u0010_R\u001a\u0010b\u001a\b\u0012\u0004\u0012\u00020'0+8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\ba\u0010-¨\u0006f"}, m19802d2 = {"LA/h;", "LP2/a;", "LA/f;", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "Lt1/n;", "storage", "LI2/e;", "connectivityManager", "Lt3/a;", "fsAdapter", "Lp2/e;", "bus", "LM/b;", "converter", "LT2/a;", "httpClient", "La3/c;", "jsonSerializer", "Lp2/M;", "threading", "<init>", "(Landroid/content/Context;Lt1/n;LI2/e;Lt3/a;Lp2/e;LM/b;LT2/a;La3/c;Lp2/M;)V", "", "version", "urlForUpdate", "downloadUrl", Action.NAME_ATTRIBUTE, "LA/b$c;", "Y1", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)LA/b$c;", "url", "fallbackDomain", "Lp2/r;", "Z1", "(Ljava/lang/String;Ljava/lang/String;)Lp2/r;", "fileName", "", "enabled", "LA/a;", "f2", "(Ljava/lang/String;Ljava/lang/String;Z)LA/a;", "b2", "", "c2", "()Ljava/util/List;", "Lkotlin/Function0;", "Lm6/n;", "LP2/d;", "O0", "I0", "fullFunctionalityAvailable", "LA/f$a;", "b", "(Z)LA/f$a;", "LQ/c;", "X1", "()LQ/c;", "g", "Landroid/content/Context;", "h", "Lt1/n;", IntegerTokenConverter.CONVERTER_KEY, "LI2/e;", "j", "Lt3/a;", "k", "Lp2/e;", "l", "LM/b;", "m", "LT2/a;", "n", "La3/c;", "o", "Lp2/M;", "LA/h$b;", "p", "Lm6/g;", "d2", "()LA/h$b;", "assistant", "Lcom/adguard/corelibs/proxy/userscripts/UserscriptParser;", "q", "Lcom/adguard/corelibs/proxy/userscripts/UserscriptParser;", "parser", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "r", "Ljava/util/HashMap;", "downloadRulesTaskNames", "value", "A", "()Z", "setExtensionsEnabled", "(Z)V", "extensionsEnabled", "e2", "extensions", "s", "c", DateTokenConverter.CONVERTER_KEY, "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class ExtensionsManagerImpl extends BaseUpdatableModule implements ExtensionsManager3 {

    /* JADX INFO: renamed from: t */
    public static final Logger2 f46t = LoggerFactory.f1319a.m1582b(Reflection.m19809b(ExtensionsManager3.class));

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public final Context context;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public final ExtensionsSettingsStorage storage;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final ConnectivityManager connectivityManager;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final InterfaceC7168a fsAdapter;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public final Bus bus;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public final ImpExDataConverter converter;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public final HttpClient httpClient;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public final JsonSerializer2 jsonSerializer;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public final Threading threading;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    public final Lazy5 assistant;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    public final UserscriptParser parser;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    public final HashMap<String, Future<ExtensionDownloader.c>> downloadRulesTaskNames;

    /* JADX INFO: renamed from: A.h$a */
    /* JADX INFO: compiled from: ExtensionsManagerImpl.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class a extends Lambda implements InterfaceC0107a<Unit> {

        /* JADX INFO: renamed from: e */
        public static final a f59e = new a();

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
            ExtensionsManagerImpl.f46t.info("Extensions manager is initialized");
        }
    }

    /* JADX INFO: renamed from: A.h$b */
    /* JADX INFO: compiled from: ExtensionsManagerImpl.kt */
    @Metadata(m19801d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006¨\u0006\b"}, m19802d2 = {"LA/h$b;", "", "<init>", "()V", "", "a", "()Z", "defaultExtensionsEnabled", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class b {
        /* JADX INFO: renamed from: a */
        public final boolean m53a() {
            return true;
        }
    }

    /* JADX INFO: renamed from: A.h$d, reason: from toString */
    /* JADX INFO: compiled from: ExtensionsManagerImpl.kt */
    @Metadata(m19801d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0082\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\nR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0013\u001a\u0004\b\u0015\u0010\nR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0013\u001a\u0004\b\u0012\u0010\nR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0013\u001a\u0004\b\u0016\u0010\n¨\u0006\u0017"}, m19802d2 = {"LA/h$d;", "", "", Action.NAME_ATTRIBUTE, "version", "downloadUrl", "urlForUpdate", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "b", DateTokenConverter.CONVERTER_KEY, "c", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final /* data */ class MetaToUpdate {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final String name;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public final String version;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        public final String downloadUrl;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
        public final String urlForUpdate;

        public MetaToUpdate(String name, String version, String downloadUrl, String urlForUpdate) {
            Intrinsics.m19859f(name, "name");
            Intrinsics.m19859f(version, "version");
            Intrinsics.m19859f(downloadUrl, "downloadUrl");
            Intrinsics.m19859f(urlForUpdate, "urlForUpdate");
            this.name = name;
            this.version = version;
            this.downloadUrl = downloadUrl;
            this.urlForUpdate = urlForUpdate;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getDownloadUrl() {
            return this.downloadUrl;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getName() {
            return this.name;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final String getUrlForUpdate() {
            return this.urlForUpdate;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final String getVersion() {
            return this.version;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof MetaToUpdate)) {
                return false;
            }
            MetaToUpdate metaToUpdate = (MetaToUpdate) other;
            return Intrinsics.m19854a(this.name, metaToUpdate.name) && Intrinsics.m19854a(this.version, metaToUpdate.version) && Intrinsics.m19854a(this.downloadUrl, metaToUpdate.downloadUrl) && Intrinsics.m19854a(this.urlForUpdate, metaToUpdate.urlForUpdate);
        }

        public int hashCode() {
            return (((((this.name.hashCode() * 31) + this.version.hashCode()) * 31) + this.downloadUrl.hashCode()) * 31) + this.urlForUpdate.hashCode();
        }

        public String toString() {
            return "MetaToUpdate(name=" + this.name + ", version=" + this.version + ", downloadUrl=" + this.downloadUrl + ", urlForUpdate=" + this.urlForUpdate + ")";
        }
    }

    /* JADX INFO: renamed from: A.h$e */
    /* JADX INFO: compiled from: ExtensionsManagerImpl.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"LA/h$b;", "a", "()LA/h$b;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class e extends Lambda implements InterfaceC0107a<b> {

        /* JADX INFO: renamed from: e */
        public static final e f64e = new e();

        public e() {
            super(0);
        }

        @Override // p016B6.InterfaceC0107a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final b invoke() {
            return new b();
        }
    }

    /* JADX INFO: renamed from: A.h$f */
    /* JADX INFO: compiled from: ExtensionsManagerImpl.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public /* synthetic */ class f extends FunctionReferenceImpl implements InterfaceC0107a<ExtensionDownloader.c> {
        public f(Object obj) {
            super(0, obj, ExtensionDownloader.class, "execute", "execute()Lcom/adguard/android/management/extensions/ExtensionDownloader$Result;", 0);
        }

        @Override // p016B6.InterfaceC0107a
        /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
        public final ExtensionDownloader.c invoke() {
            return ((ExtensionDownloader) this.receiver).m11b();
        }
    }

    /* JADX INFO: renamed from: A.h$g */
    /* JADX INFO: compiled from: ExtensionsManagerImpl.kt */
    @Metadata(m19801d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Lm6/n;", "LA/e;", "", "invoke", "()Lm6/n;", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class g extends Lambda implements InterfaceC0107a<Tuples<? extends InProgress, ? extends Boolean>> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ MetaToUpdate f66i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ HashMap<String, Boolean> f67j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(MetaToUpdate metaToUpdate, HashMap<String, Boolean> map) {
            super(0);
            this.f66i = metaToUpdate;
            this.f67j = map;
        }

        @Override // p016B6.InterfaceC0107a
        public final Tuples<? extends InProgress, ? extends Boolean> invoke() {
            String source;
            ExtensionDownloader.c cVarM46Y1 = ExtensionsManagerImpl.this.m46Y1(this.f66i.getVersion(), this.f66i.getUrlForUpdate(), this.f66i.getDownloadUrl(), this.f66i.getName());
            if (cVarM46Y1 != null) {
                this.f67j.put(this.f66i.getName(), Boolean.valueOf((cVarM46Y1.getExplanation() != ExtensionDownloader.b.AllOkay || (source = cVarM46Y1.getSource()) == null || StringsJVM.m7143y(source)) ? false : true));
            }
            return Tuples3.m21624a(new InProgress(this.f67j), Boolean.TRUE);
        }
    }

    /* JADX INFO: renamed from: A.h$h */
    /* JADX INFO: compiled from: ExtensionsManagerImpl.kt */
    @Metadata(m19801d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Lm6/n;", "LA/d;", "", "invoke", "()Lm6/n;", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class h extends Lambda implements InterfaceC0107a<Tuples<? extends Finished, ? extends Boolean>> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ HashMap<String, Boolean> f68e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(HashMap<String, Boolean> map) {
            super(0);
            this.f68e = map;
        }

        @Override // p016B6.InterfaceC0107a
        public final Tuples<? extends Finished, ? extends Boolean> invoke() {
            return Tuples3.m21624a(new Finished(this.f68e), Boolean.TRUE);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ExtensionsManagerImpl(Context context, ExtensionsSettingsStorage storage, ConnectivityManager connectivityManager, InterfaceC7168a fsAdapter, Bus bus, ImpExDataConverter converter, HttpClient httpClient, JsonSerializer2 jsonSerializer, Threading threading) {
        super("userscripts", threading);
        Intrinsics.m19859f(context, "context");
        Intrinsics.m19859f(storage, "storage");
        Intrinsics.m19859f(connectivityManager, "connectivityManager");
        Intrinsics.m19859f(fsAdapter, "fsAdapter");
        Intrinsics.m19859f(bus, "bus");
        Intrinsics.m19859f(converter, "converter");
        Intrinsics.m19859f(httpClient, "httpClient");
        Intrinsics.m19859f(jsonSerializer, "jsonSerializer");
        Intrinsics.m19859f(threading, "threading");
        this.context = context;
        this.storage = storage;
        this.connectivityManager = connectivityManager;
        this.fsAdapter = fsAdapter;
        this.bus = bus;
        this.converter = converter;
        this.httpClient = httpClient;
        this.jsonSerializer = jsonSerializer;
        this.threading = threading;
        this.assistant = LazyJVM.m21605a(e.f64e);
        this.parser = new UserscriptParser(new DownloadHelper() { // from class: A.g
            @Override // com.adguard.corelibs.proxy.DownloadHelper
            public final void download(String str, OutputStream outputStream) throws IOException {
                ExtensionsManagerImpl.m42g2(this.f44a, str, outputStream);
            }
        });
        threading.getBackground().mo22949a(a.f59e);
        this.downloadRulesTaskNames = new HashMap<>();
    }

    /* JADX INFO: renamed from: a2 */
    public static /* synthetic */ Future m41a2(ExtensionsManagerImpl extensionsManagerImpl, String str, String str2, int i9, Object obj) {
        if ((i9 & 2) != 0) {
            str2 = null;
        }
        return extensionsManagerImpl.m47Z1(str, str2);
    }

    /* JADX INFO: renamed from: g2 */
    public static final void m42g2(ExtensionsManagerImpl this$0, String str, OutputStream outputStream) throws IOException {
        Intrinsics.m19859f(this$0, "this$0");
        Urlizer urlizer = Urlizer.f20800a;
        Intrinsics.m19856c(str);
        if (!urlizer.m24775h(str)) {
            HttpClient httpClient = this$0.httpClient;
            Intrinsics.m19856c(outputStream);
            HttpResponse httpResponseM6227d = HttpClient.a.m6227d(httpClient, str, new OutputStreamHttpResponseSink(outputStream), null, 4, null);
            HttpResponse httpResponse = httpResponseM6227d.getStatusCode() == 200 ? httpResponseM6227d : null;
            if (httpResponse != null) {
                if (httpResponse.getException() != null) {
                    throw new IOException(httpResponse.getException());
                }
                return;
            } else {
                throw new IOException("Failed to download extension content from " + str);
            }
        }
        Uri uri = Uri.parse(str);
        if (uri == null) {
            throw new IOException("Failed to parse local url " + str);
        }
        InputStream inputStreamMo18809d = this$0.fsAdapter.mo18809d(uri);
        if (inputStreamMo18809d == null) {
            throw new IOException("Failed to open local url " + str);
        }
        try {
            Intrinsics.m19856c(outputStream);
            IOStreams.m26205b(inputStreamMo18809d, outputStream, 0, 2, null);
            Closeable.m26207a(inputStreamMo18809d, null);
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                Closeable.m26207a(inputStreamMo18809d, th);
                throw th2;
            }
        }
    }

    @Override // p000A.ExtensionsManager3
    /* JADX INFO: renamed from: A */
    public boolean mo34A() {
        Boolean boolMo24543A = this.storage.mo24543A();
        return boolMo24543A != null ? boolMo24543A.booleanValue() : m50d2().m53a();
    }

    @Override // p000A.ExtensionsManager3
    /* JADX INFO: renamed from: I0 */
    public List<Extension> mo35I0() {
        List<Extension> listM51e2 = m51e2();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listM51e2) {
            if (((Extension) obj).getEnabled()) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    @Override // p138P2.UpdatableModule
    /* JADX INFO: renamed from: O0 */
    public List<InterfaceC0107a<Tuples<UpdateState, Boolean>>> mo43O0() {
        String version;
        String downloadUrl;
        String strM21e;
        String strM21e2;
        HashMap map = new HashMap();
        List<Extension> listM51e2 = m51e2();
        ArrayList<Extension> arrayList = new ArrayList();
        for (Object obj : listM51e2) {
            Extension extension = (Extension) obj;
            if (extension.getEnabled() && (strM21e2 = extension.getMeta().m21e()) != null && !StringsJVM.m7143y(strM21e2)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (Extension extension2 : arrayList) {
            String name = extension2.getMeta().getName();
            MetaToUpdate metaToUpdate = null;
            if (name != null && (version = extension2.getMeta().getVersion()) != null && (downloadUrl = extension2.getMeta().getDownloadUrl()) != null && (strM21e = extension2.getMeta().m21e()) != null) {
                metaToUpdate = new MetaToUpdate(name, version, downloadUrl, strM21e);
            }
            if (metaToUpdate != null) {
                arrayList2.add(metaToUpdate);
            }
        }
        ArrayList arrayList3 = new ArrayList(Iterables2.m22336x(arrayList2, 10));
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            arrayList3.add(new g((MetaToUpdate) it.next(), map));
        }
        return _Collections.m21883I0(arrayList3, new h(map));
    }

    @Override // p108M.ImpexParamsProvider
    /* JADX INFO: renamed from: X1, reason: merged with bridge method [inline-methods] */
    public ExtensionsSettingsImpExData mo44P1() {
        String name;
        Boolean boolValueOf = Boolean.valueOf(mo34A());
        List<Extension> listM51e2 = m51e2();
        ArrayList arrayList = new ArrayList();
        for (Extension extension : listM51e2) {
            try {
                name = extension.getMeta().getName();
            } catch (Throwable unused) {
                name = null;
            }
            Tuples tuplesM21624a = name != null ? Tuples3.m21624a(extension, name) : null;
            if (tuplesM21624a != null) {
                arrayList.add(tuplesM21624a);
            }
        }
        return new ExtensionsSettingsImpExData(boolValueOf, this.converter.mo3987c(arrayList));
    }

    /* JADX INFO: renamed from: Y1 */
    public final ExtensionDownloader.c m46Y1(String version, String urlForUpdate, String downloadUrl, String name) {
        String strM15009b;
        Logger2 logger2 = f46t;
        logger2.debug("Starting " + name + " downloading");
        Boolean boolM15008a = UserscriptParserExtensions.m15008a(this.parser, version, urlForUpdate);
        if (boolM15008a == null) {
            return new ExtensionDownloader.c(null, ExtensionDownloader.b.FileNotDownloaded, urlForUpdate);
        }
        if (Intrinsics.m19854a(boolM15008a, Boolean.FALSE)) {
            logger2.debug("No updates available for extension " + name);
            return null;
        }
        Intrinsics.m19854a(boolM15008a, Boolean.TRUE);
        ExtensionDownloader.c cVar = (ExtensionDownloader.c) m41a2(this, downloadUrl, null, 2, null).m23065c();
        logger2.debug(cVar.getStateForLog());
        String source = cVar.getSource();
        if (source == null || StringsJVM.m7143y(source) || (strM15009b = UserscriptParserExtensions.m15009b(this.parser, downloadUrl, cVar.getSource(), true, null)) == null) {
            return cVar;
        }
        Extension extensionM8b = Extension.INSTANCE.m8b(this.jsonSerializer, downloadUrl, true, cVar.getSource(), strM15009b, System.currentTimeMillis());
        if (extensionM8b == null) {
            logger2.debug("Can't create an extension from parameters");
            return null;
        }
        this.storage.mo24546c(extensionM8b);
        return cVar;
    }

    /* JADX INFO: renamed from: Z1 */
    public final synchronized Future<ExtensionDownloader.c> m47Z1(String url, String fallbackDomain) {
        Future<ExtensionDownloader.c> futureRemove = this.downloadRulesTaskNames.remove(url);
        if (futureRemove != null) {
            return futureRemove;
        }
        Future<ExtensionDownloader.c> futureM23010a = WorkExecutor2.m23010a(this.threading.getBackground(), new f(new ExtensionDownloader(this.context, url, fallbackDomain, this.fsAdapter, this.httpClient)));
        this.downloadRulesTaskNames.put(url, futureM23010a);
        return futureM23010a;
    }

    @Override // p000A.ExtensionsManager3
    /* JADX INFO: renamed from: b */
    public ExtensionsManager3.ParamsForProtection mo36b(boolean fullFunctionalityAvailable) {
        ExtensionsManager3.ParamsForProtection paramsForProtection = new ExtensionsManager3.ParamsForProtection(mo35I0());
        if (mo34A() && fullFunctionalityAvailable) {
            return paramsForProtection;
        }
        return null;
    }

    /* JADX INFO: renamed from: b2 */
    public final Extension m48b2(String url, String fileName, boolean enabled) {
        Extension extensionM52f2 = m52f2(url, fileName, enabled);
        if (extensionM52f2 == null) {
            return null;
        }
        InterfaceC6792c interfaceC6792cMo22546b = this.fsAdapter.mo18832q().mo22546b("files").mo22546b("userscripts").mo22546b(extensionM52f2.getMeta().getName() + ".meta");
        InterfaceC6792c interfaceC6792cMo22546b2 = this.fsAdapter.mo18832q().mo22546b("files").mo22546b("userscripts").mo22546b(extensionM52f2.getMeta().getName() + ".source");
        if (!this.fsAdapter.mo18833r(interfaceC6792cMo22546b)) {
            this.fsAdapter.mo18825i(interfaceC6792cMo22546b);
        }
        if (!this.fsAdapter.mo18833r(interfaceC6792cMo22546b2)) {
            this.fsAdapter.mo18825i(interfaceC6792cMo22546b2);
        }
        this.fsAdapter.mo18827l(interfaceC6792cMo22546b, extensionM52f2.getMetaInJson());
        this.fsAdapter.mo18827l(interfaceC6792cMo22546b2, extensionM52f2.getSource());
        return extensionM52f2;
    }

    /* JADX INFO: renamed from: c2 */
    public final List<Extension> m49c2() {
        return Collections5.m22330r(m48b2("https://userscripts.adtidy.org/release/adguard-extra/1.0/adguard-extra.user.js", "adguard-extra", true), m48b2("https://userscripts.adtidy.org/release/disable-amp/1.0/disable-amp.user.js", "disable-amp", false));
    }

    /* JADX INFO: renamed from: d2 */
    public final b m50d2() {
        return (b) this.assistant.getValue();
    }

    /* JADX INFO: renamed from: e2 */
    public List<Extension> m51e2() {
        List<Extension> listMo24545b = this.storage.mo24545b();
        if (listMo24545b == null) {
            listMo24545b = m49c2();
            Iterator<T> it = listMo24545b.iterator();
            while (it.hasNext()) {
                ExtensionsSettingsStorage.a.m24547a(this.storage, (Extension) it.next(), 0, 2, null);
            }
        }
        return listMo24545b;
    }

    /* JADX INFO: renamed from: f2 */
    public final Extension m52f2(String url, String fileName, boolean enabled) {
        AssetsProvider assetsProvider = AssetsProvider.f20767a;
        String strM24704d = assetsProvider.m24704d("/preset/userscripts/" + fileName + ".meta");
        if (strM24704d == null) {
            f46t.warn("Failed to read meta for preset extension " + fileName);
            return null;
        }
        String strM24704d2 = assetsProvider.m24704d("/preset/userscripts/" + fileName + ".source");
        if (strM24704d2 == null) {
            f46t.warn("Failed to read source for preset extension " + fileName);
            return null;
        }
        Extension extensionM8b = Extension.INSTANCE.m8b(this.jsonSerializer, url, enabled, strM24704d2, strM24704d, System.currentTimeMillis());
        if (extensionM8b == null) {
            f46t.warn("Failed to initialize preset extension '" + fileName + "'");
        }
        return extensionM8b;
    }
}
