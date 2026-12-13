package p319e3;

import android.content.Context;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageInfo;
import android.os.Bundle;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.kit.integration.Listener2;
import com.adguard.kit.integration.Megazord;
import com.adguard.kit.integration.MegazordConnection;
import kotlin.Logger2;
import kotlin.LoggerFactory;
import p139N8.StringsJVM;
import p194T3.PackageManagerWrapper;
import p323e7.NoWhenBranchMatchedException;
import p323e7.Unit;
import p407m3.Bus;
import p407m3.KitReportingExecution;
import p407m3.SerialWorkExecutor;
import p407m3.Threading;
import p488t7.InterfaceC10177a;
import p528x3.BundleExtensions;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.functions.Function2;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.FunctionReferenceImpl;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: e3.b, reason: use source file name */
/* JADX INFO: compiled from: IntegrationEmbryo.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0005\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\b&\u0018\u0000 P2\u00020\u0001:\u0001QBG\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u0006\u0012\u000e\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\n\u0012\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H$¢\u0006\u0004\b\u0015\u0010\u0016J\u0019\u0010\u001a\u001a\u00020\u00192\b\b\u0001\u0010\u0018\u001a\u00020\u0017H$¢\u0006\u0004\b\u001a\u0010\u001bJ\u0019\u0010\u001c\u001a\u00020\u00142\b\b\u0001\u0010\u0018\u001a\u00020\u0017H$¢\u0006\u0004\b\u001c\u0010\u001dJ!\u0010\u001f\u001a\u00020\u00142\b\b\u0001\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001e\u001a\u00020\u0019H$¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010\"\u001a\u00020!H\u0004¢\u0006\u0004\b\"\u0010#J\u000f\u0010$\u001a\u00020\u000bH\u0004¢\u0006\u0004\b$\u0010%J\u000f\u0010&\u001a\u00020\u0011H\u0004¢\u0006\u0004\b&\u0010\u0013J\u000f\u0010(\u001a\u00020'H\u0004¢\u0006\u0004\b(\u0010)J\u0019\u0010,\u001a\u0004\u0018\u00010+2\u0006\u0010*\u001a\u00020\u0006H\u0004¢\u0006\u0004\b,\u0010-J'\u00100\u001a\u00020\u00142\u0006\u0010*\u001a\u00020\u00062\u0006\u0010.\u001a\u00020\u000b2\u0006\u0010/\u001a\u00020\u0006H\u0004¢\u0006\u0004\b0\u00101J\u0013\u00104\u001a\u000203*\u000202H\u0004¢\u0006\u0004\b4\u00105R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u00107R\u001a\u0010\u0005\u001a\u00020\u00048\u0004X\u0084\u0004¢\u0006\f\n\u0004\b8\u00109\u001a\u0004\b:\u0010;R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u0010=R\u0014\u0010\b\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b>\u0010=R\u0014\u0010\t\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b?\u0010=R\u001c\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b@\u0010AR\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bB\u0010CR\u001a\u0010I\u001a\u00020D8\u0004X\u0084\u0004¢\u0006\f\n\u0004\bE\u0010F\u001a\u0004\bG\u0010HR\u001a\u0010O\u001a\u00020J8\u0004X\u0084\u0004¢\u0006\f\n\u0004\bK\u0010L\u001a\u0004\bM\u0010N¨\u0006R"}, m34209d2 = {"Le3/b;", "", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "Lm3/e;", "bus", "", "anotherAppPackage", "prefixForSingleThread", "nameOfObjectToLog", "Lkotlin/Function0;", "", "getCachedIntegrationState", "Lm3/N;", "threading", "<init>", "(Landroid/content/Context;Lm3/e;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lt7/a;Lm3/N;)V", "Le3/d;", "d5", "()Le3/d;", "Le7/E;", "o7", "()V", "", "query", "Landroid/os/Bundle;", "wb", "(B)Landroid/os/Bundle;", "fa", "(B)V", "bundle", "C7", "(BLandroid/os/Bundle;)V", "Le3/c;", "S2", "()Le3/c;", "c2", "()Z", "xb", "Lcom/adguard/kit/integration/a;", "K1", "()Lcom/adguard/kit/integration/a;", "packageName", "", "A5", "(Ljava/lang/String;)Ljava/lang/Integer;", "appReplaced", "action", "T9", "(Ljava/lang/String;ZLjava/lang/String;)V", "Lcom/adguard/kit/integration/Megazord;", "Le3/g;", "U0", "(Lcom/adguard/kit/integration/Megazord;)Le3/g;", "c", "Landroid/content/Context;", DateTokenConverter.CONVERTER_KEY, "Lm3/e;", "e2", "()Lm3/e;", "e", "Ljava/lang/String;", "f", "g", "h", "Lt7/a;", IntegerTokenConverter.CONVERTER_KEY, "Lm3/N;", "Lm3/L;", "j", "Lm3/L;", "N6", "()Lm3/L;", "singleThread", "Lcom/adguard/kit/integration/b;", "k", "Lcom/adguard/kit/integration/b;", "O2", "()Lcom/adguard/kit/integration/b;", "connection", "l", "b", "android_apps_integration_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public abstract class IntegrationEmbryo {

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: m */
    public static final Logger2 f31160m = LoggerFactory.f756a.m1215b(Reflection.m34216b(IntegrationEmbryo.class));

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final Context context;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final Bus bus;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final String anotherAppPackage;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final String prefixForSingleThread;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public final String nameOfObjectToLog;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public final InterfaceC10177a<Boolean> getCachedIntegrationState;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final Threading threading;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final SerialWorkExecutor singleThread;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public final MegazordConnection connection;

    /* JADX INFO: renamed from: e3.b$a */
    /* JADX INFO: compiled from: IntegrationEmbryo.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class a extends Lambda implements InterfaceC10177a<Unit> {
        public a() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            IntegrationEmbryo.m27579s6().info(IntegrationEmbryo.this.nameOfObjectToLog + " is initializing...");
            IntegrationEmbryo.this.mo27593o7();
            IntegrationEmbryo.this.m27595xb();
            IntegrationEmbryo.m27579s6().info(IntegrationEmbryo.this.nameOfObjectToLog + " is initialized");
        }
    }

    /* JADX INFO: renamed from: e3.b$b, reason: from kotlin metadata */
    /* JADX INFO: compiled from: IntegrationEmbryo.kt */
    @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R \u0010\u0005\u001a\u00020\u00048\u0004X\u0085\u0004¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u0012\u0004\b\t\u0010\u0003\u001a\u0004\b\u0007\u0010\b¨\u0006\n"}, m34209d2 = {"Le3/b$b;", "", "<init>", "()V", "LC3/n;", "LOG", "LC3/n;", "a", "()LC3/n;", "getLOG$annotations", "android_apps_integration_release"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class Companion {
        public Companion() {
        }

        /* JADX INFO: renamed from: a */
        public final Logger2 m27596a() {
            return IntegrationEmbryo.f31160m;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: e3.b$c */
    /* JADX INFO: compiled from: IntegrationEmbryo.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class c extends FunctionReferenceImpl implements InterfaceC10177a<Listener2> {
        public c(Object obj) {
            super(0, obj, IntegrationEmbryo.class, "createListener", "createListener()Lcom/adguard/kit/integration/Listener;", 0);
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final Listener2 invoke() {
            return ((IntegrationEmbryo) this.receiver).m27583K1();
        }
    }

    /* JADX INFO: renamed from: e3.b$d */
    /* JADX INFO: compiled from: IntegrationEmbryo.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class d extends FunctionReferenceImpl implements Function1<Byte, Bundle> {
        public d(Object obj) {
            super(1, obj, IntegrationEmbryo.class, "provideBundleSync", "provideBundleSync(B)Landroid/os/Bundle;", 0);
        }

        /* JADX INFO: renamed from: b */
        public final Bundle m27598b(byte b10) {
            return ((IntegrationEmbryo) this.receiver).mo27594wb(b10);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Bundle invoke(Byte b10) {
            return m27598b(b10.byteValue());
        }
    }

    /* JADX INFO: renamed from: e3.b$e */
    /* JADX INFO: compiled from: IntegrationEmbryo.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class e extends FunctionReferenceImpl implements Function1<Byte, Unit> {
        public e(Object obj) {
            super(1, obj, IntegrationEmbryo.class, "onQueryDataChanged", "onQueryDataChanged(B)V", 0);
        }

        /* JADX INFO: renamed from: b */
        public final void m27599b(byte b10) {
            ((IntegrationEmbryo) this.receiver).mo27592fa(b10);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Byte b10) {
            m27599b(b10.byteValue());
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: e3.b$f */
    /* JADX INFO: compiled from: IntegrationEmbryo.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class f extends FunctionReferenceImpl implements Function2<Byte, Bundle, Unit> {
        public f(Object obj) {
            super(2, obj, IntegrationEmbryo.class, "onBundleReceived", "onBundleReceived(BLandroid/os/Bundle;)V", 0);
        }

        /* JADX INFO: renamed from: b */
        public final void m27600b(byte b10, Bundle p10) {
            Intrinsics3.m34267g(p10, "p1");
            ((IntegrationEmbryo) this.receiver).mo27582C7(b10, p10);
        }

        @Override // p568kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ Unit mo40893invoke(Byte b10, Bundle bundle) {
            m27600b(b10.byteValue(), bundle);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: e3.b$g */
    /* JADX INFO: compiled from: IntegrationEmbryo.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class g extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f31171e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ IntegrationEmbryo f31172i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ boolean f31173j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ String f31174k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(String str, IntegrationEmbryo integrationEmbryo, boolean z9, String str2) {
            super(0);
            this.f31171e = str;
            this.f31172i = integrationEmbryo;
            this.f31173j = z9;
            this.f31174k = str2;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            IntegrationEmbryo.m27579s6().info("Request 'react to package event' is starting to process...");
            if (!Intrinsics3.m34262b(this.f31171e, this.f31172i.anotherAppPackage)) {
                IntegrationEmbryo.m27579s6().info("We're not interested in this package, do nothing");
            } else if (this.f31173j) {
                IntegrationEmbryo.m27579s6().info("App is being reinstalled, do nothing");
            } else if (Intrinsics3.m34262b(this.f31174k, "android.intent.action.PACKAGE_ADDED")) {
                this.f31172i.m27595xb();
            }
        }
    }

    /* JADX INFO: renamed from: e3.b$h */
    /* JADX INFO: compiled from: IntegrationEmbryo.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le3/d;", "a", "()Le3/d;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class h extends Lambda implements InterfaceC10177a<IntegrationInfo> {
        public h() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final IntegrationInfo invoke() {
            IntegrationEmbryo.m27579s6().info("Request 'synchronize integration state' is starting to process...");
            return IntegrationEmbryo.this.m27595xb();
        }
    }

    public IntegrationEmbryo(Context context, Bus bus, String anotherAppPackage, String prefixForSingleThread, String nameOfObjectToLog, InterfaceC10177a<Boolean> getCachedIntegrationState, Threading threading) {
        Intrinsics3.m34267g(context, "context");
        Intrinsics3.m34267g(bus, "bus");
        Intrinsics3.m34267g(anotherAppPackage, "anotherAppPackage");
        Intrinsics3.m34267g(prefixForSingleThread, "prefixForSingleThread");
        Intrinsics3.m34267g(nameOfObjectToLog, "nameOfObjectToLog");
        Intrinsics3.m34267g(getCachedIntegrationState, "getCachedIntegrationState");
        Intrinsics3.m34267g(threading, "threading");
        this.context = context;
        this.bus = bus;
        this.anotherAppPackage = anotherAppPackage;
        this.prefixForSingleThread = prefixForSingleThread;
        this.nameOfObjectToLog = nameOfObjectToLog;
        this.getCachedIntegrationState = getCachedIntegrationState;
        this.threading = threading;
        SerialWorkExecutor serialWorkExecutorMo34954b = threading.mo34954b(prefixForSingleThread);
        this.singleThread = serialWorkExecutorMo34954b;
        this.connection = new MegazordConnection(context, bus, new c(this), threading);
        f31160m.info(nameOfObjectToLog + " is preparing to initialize...");
        serialWorkExecutorMo34954b.mo34931d(new a());
    }

    /* JADX INFO: renamed from: s6 */
    public static final Logger2 m27579s6() {
        return INSTANCE.m27596a();
    }

    /* JADX INFO: renamed from: A5 */
    public final Integer m27581A5(String packageName) {
        Intrinsics3.m34267g(packageName, "packageName");
        Logger2 logger2 = f31160m;
        try {
            Integer numValueOf = Integer.valueOf(this.context.getPackageManager().getApplicationInfo(packageName, 128).metaData.getInt("com.adguard.integration.version", -1));
            if (numValueOf.intValue() == -1) {
                return null;
            }
            return numValueOf;
        } catch (Throwable unused) {
            logger2.error("The error occurred while getting the integration version for '" + packageName + "'");
            return null;
        }
    }

    /* JADX INFO: renamed from: C7 */
    public abstract void mo27582C7(byte query, Bundle bundle);

    /* JADX INFO: renamed from: K1 */
    public final Listener2 m27583K1() {
        return new Listener2(this.prefixForSingleThread, new d(this), new e(this), new f(this), this.threading);
    }

    /* JADX INFO: renamed from: N6, reason: from getter */
    public final SerialWorkExecutor getSingleThread() {
        return this.singleThread;
    }

    /* JADX INFO: renamed from: O2, reason: from getter */
    public final MegazordConnection getConnection() {
        return this.connection;
    }

    /* JADX INFO: renamed from: S2 */
    public final IntegrationExistence m27586S2() {
        if (!PackageManagerWrapper.f9981a.m11488j(this.context, this.anotherAppPackage)) {
            return IntegrationExistence.a.f31177b;
        }
        Integer numM27581A5 = m27581A5(this.anotherAppPackage);
        if (numM27581A5 == null) {
            return m27589c2() ? IntegrationExistence.e.f31181b : IntegrationExistence.b.f31178b;
        }
        String packageName = this.context.getPackageName();
        Intrinsics3.m34266f(packageName, "getPackageName(...)");
        Integer numM27581A6 = m27581A5(packageName);
        if (numM27581A6 != null) {
            if (Intrinsics3.m34262b(numM27581A6, numM27581A5)) {
                return IntegrationExistence.d.f31180b;
            }
            return numM27581A6.intValue() > numM27581A5.intValue() ? IntegrationExistence.e.f31181b : IntegrationExistence.f.f31182b;
        }
        Logger2 logger2 = f31160m;
        IntegrationExistence.c cVar = IntegrationExistence.c.f31179b;
        logger2.error("Integration version for our app is not found, very strange, let's answer '" + cVar.getExplanation() + "'");
        return cVar;
    }

    /* JADX INFO: renamed from: T9 */
    public final void m27587T9(String packageName, boolean appReplaced, String action) {
        Intrinsics3.m34267g(packageName, "packageName");
        Intrinsics3.m34267g(action, "action");
        f31160m.info("Request 'react to package event' received, packageName: " + packageName + "; appReplaced: " + appReplaced + "; action: " + action);
        this.singleThread.mo34931d(new g(packageName, this, appReplaced, action));
    }

    /* JADX INFO: renamed from: U0 */
    public final MegazordWrapper m27588U0(Megazord megazord) {
        Intrinsics3.m34267g(megazord, "<this>");
        return new MegazordWrapper(megazord);
    }

    /* JADX INFO: renamed from: c2 */
    public final boolean m27589c2() {
        ActivityInfo[] activityInfoArr;
        Logger2 logger2 = f31160m;
        try {
            PackageInfo packageInfo = this.context.getPackageManager().getPackageInfo(this.anotherAppPackage, 2);
            if (packageInfo == null || (activityInfoArr = packageInfo.receivers) == null) {
                logger2.info("No receivers in the AdGuard application");
                return false;
            }
            for (ActivityInfo activityInfo : activityInfoArr) {
                String name = activityInfo.name;
                Intrinsics3.m34266f(name, "name");
                if (StringsJVM.m8994v(name, "IntegrationReceiver", true)) {
                    f31160m.info("IntegrationReceiver not found in AdGuard, it can't support integration");
                    return false;
                }
            }
            f31160m.info("IntegrationReceiver found in AdGuard, so it supports integration");
            return true;
        } catch (Throwable unused) {
            logger2.error("The error occurred while checking AdGuard supports integration or not");
            return false;
        }
    }

    /* JADX INFO: renamed from: d5 */
    public final IntegrationInfo m27590d5() {
        f31160m.info("Request 'synchronize integration state' received");
        return (IntegrationInfo) KitReportingExecution.m35064a(this.singleThread, new h());
    }

    /* JADX INFO: renamed from: e2, reason: from getter */
    public final Bus getBus() {
        return this.bus;
    }

    /* JADX INFO: renamed from: fa */
    public abstract void mo27592fa(byte query);

    /* JADX INFO: renamed from: o7 */
    public abstract void mo27593o7();

    /* JADX INFO: renamed from: wb */
    public abstract Bundle mo27594wb(byte query);

    /* JADX INFO: renamed from: xb */
    public final IntegrationInfo m27595xb() {
        IntegrationInfo integrationInfo;
        MegazordWrapper megazordWrapperM27588U0;
        IntegrationInfo integrationInfo2;
        Logger2 logger2 = f31160m;
        logger2.info("Request 'synchronize integration state internal' received, let's do it");
        IntegrationExistence integrationExistenceM27586S2 = m27586S2();
        if (integrationExistenceM27586S2 instanceof IntegrationExistence.d) {
            integrationInfo = null;
        } else if (integrationExistenceM27586S2 instanceof IntegrationExistence.f) {
            integrationInfo = IntegrationInfo.i.f31191b;
        } else if (integrationExistenceM27586S2 instanceof IntegrationExistence.e) {
            integrationInfo = IntegrationInfo.h.f31190b;
        } else if (integrationExistenceM27586S2 instanceof IntegrationExistence.c) {
            integrationInfo = IntegrationInfo.f.f31188b;
        } else if (integrationExistenceM27586S2 instanceof IntegrationExistence.b) {
            integrationInfo = IntegrationInfo.e.f31187b;
        } else {
            if (!(integrationExistenceM27586S2 instanceof IntegrationExistence.a)) {
                throw new NoWhenBranchMatchedException();
            }
            integrationInfo = IntegrationInfo.a.f31184b;
        }
        if (integrationInfo != null) {
            logger2.info("'" + integrationExistenceM27586S2.getExplanation() + "', do nothing");
            return integrationInfo;
        }
        Megazord megazordM23716m = this.connection.m23716m();
        if (megazordM23716m == null || (megazordWrapperM27588U0 = m27588U0(megazordM23716m)) == null) {
            IntegrationInfo.b bVar = new IntegrationInfo.b("Megazord not found, do nothing");
            logger2.warn(bVar.getExplanation());
            return bVar;
        }
        Boolean boolM39796b = BundleExtensions.m39796b(megazordWrapperM27588U0.m27606a((byte) 0), BundleKey.IntegrationEnabled.getKey());
        if (boolM39796b == null) {
            Boolean boolInvoke = this.getCachedIntegrationState.invoke();
            if (Intrinsics3.m34262b(boolInvoke, Boolean.TRUE)) {
                integrationInfo2 = IntegrationInfo.d.f31186b;
            } else if (Intrinsics3.m34262b(boolInvoke, Boolean.FALSE)) {
                integrationInfo2 = IntegrationInfo.c.f31185b;
            } else {
                integrationInfo2 = IntegrationInfo.g.f31189b;
                logger2.warn("Cached state doesn't contain info about the integration state");
            }
        } else if (Intrinsics3.m34262b(boolM39796b, Boolean.TRUE)) {
            integrationInfo2 = IntegrationInfo.d.f31186b;
        } else {
            if (!Intrinsics3.m34262b(boolM39796b, Boolean.FALSE)) {
                throw new NoWhenBranchMatchedException();
            }
            integrationInfo2 = IntegrationInfo.c.f31185b;
        }
        logger2.info("Integration state synchronization is finished");
        return integrationInfo2;
    }
}
