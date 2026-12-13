package p342j2;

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
import p003A2.BundleExtensions;
import p016B6.InterfaceC0107a;
import p197V7.StringsJVM;
import p201W2.PackageManagerWrapper;
import p376m6.NoWhenBranchMatchedException;
import p376m6.Unit;
import p402p2.Bus;
import p402p2.KitReportingExecution;
import p402p2.SerialWorkExecutor;
import p402p2.Threading;
import p509F2.Logger2;
import p509F2.LoggerFactory;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.functions.Function2;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.FunctionReferenceImpl;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;
import p522kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: j2.b, reason: use source file name */
/* JADX INFO: compiled from: IntegrationEmbryo.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0005\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\b&\u0018\u0000 P2\u00020\u0001:\u0001QBG\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u0006\u0012\u000e\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\n\u0012\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H$¢\u0006\u0004\b\u0015\u0010\u0016J\u0019\u0010\u001a\u001a\u00020\u00192\b\b\u0001\u0010\u0018\u001a\u00020\u0017H$¢\u0006\u0004\b\u001a\u0010\u001bJ\u0019\u0010\u001c\u001a\u00020\u00142\b\b\u0001\u0010\u0018\u001a\u00020\u0017H$¢\u0006\u0004\b\u001c\u0010\u001dJ!\u0010\u001f\u001a\u00020\u00142\b\b\u0001\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001e\u001a\u00020\u0019H$¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010\"\u001a\u00020!H\u0004¢\u0006\u0004\b\"\u0010#J\u000f\u0010$\u001a\u00020\u000bH\u0004¢\u0006\u0004\b$\u0010%J\u000f\u0010&\u001a\u00020\u0011H\u0004¢\u0006\u0004\b&\u0010\u0013J\u000f\u0010(\u001a\u00020'H\u0004¢\u0006\u0004\b(\u0010)J\u0019\u0010,\u001a\u0004\u0018\u00010+2\u0006\u0010*\u001a\u00020\u0006H\u0004¢\u0006\u0004\b,\u0010-J'\u00100\u001a\u00020\u00142\u0006\u0010*\u001a\u00020\u00062\u0006\u0010.\u001a\u00020\u000b2\u0006\u0010/\u001a\u00020\u0006H\u0004¢\u0006\u0004\b0\u00101J\u0013\u00104\u001a\u000203*\u000202H\u0004¢\u0006\u0004\b4\u00105R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u00107R\u001a\u0010\u0005\u001a\u00020\u00048\u0004X\u0084\u0004¢\u0006\f\n\u0004\b8\u00109\u001a\u0004\b:\u0010;R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u0010=R\u0014\u0010\b\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b>\u0010=R\u0014\u0010\t\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b?\u0010=R\u001c\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b@\u0010AR\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bB\u0010CR\u001a\u0010I\u001a\u00020D8\u0004X\u0084\u0004¢\u0006\f\n\u0004\bE\u0010F\u001a\u0004\bG\u0010HR\u001a\u0010O\u001a\u00020J8\u0004X\u0084\u0004¢\u0006\f\n\u0004\bK\u0010L\u001a\u0004\bM\u0010N¨\u0006R"}, m19802d2 = {"Lj2/b;", "", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "Lp2/e;", "bus", "", "anotherAppPackage", "prefixForSingleThread", "nameOfObjectToLog", "Lkotlin/Function0;", "", "getCachedIntegrationState", "Lp2/M;", "threading", "<init>", "(Landroid/content/Context;Lp2/e;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;LB6/a;Lp2/M;)V", "Lj2/d;", "D0", "()Lj2/d;", "Lm6/E;", "b2", "()V", "", "query", "Landroid/os/Bundle;", "f2", "(B)Landroid/os/Bundle;", "e2", "(B)V", "bundle", "c2", "(BLandroid/os/Bundle;)V", "Lj2/c;", "X1", "()Lj2/c;", "U1", "()Z", "g2", "Lcom/adguard/kit/integration/a;", "T1", "()Lcom/adguard/kit/integration/a;", "packageName", "", "Y1", "(Ljava/lang/String;)Ljava/lang/Integer;", "appReplaced", "action", "d2", "(Ljava/lang/String;ZLjava/lang/String;)V", "Lcom/adguard/kit/integration/Megazord;", "Lj2/g;", "S1", "(Lcom/adguard/kit/integration/Megazord;)Lj2/g;", "c", "Landroid/content/Context;", DateTokenConverter.CONVERTER_KEY, "Lp2/e;", "V1", "()Lp2/e;", "e", "Ljava/lang/String;", "f", "g", "h", "LB6/a;", IntegerTokenConverter.CONVERTER_KEY, "Lp2/M;", "Lp2/K;", "j", "Lp2/K;", "a2", "()Lp2/K;", "singleThread", "Lcom/adguard/kit/integration/b;", "k", "Lcom/adguard/kit/integration/b;", "W1", "()Lcom/adguard/kit/integration/b;", "connection", "l", "b", "android_apps_integration_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public abstract class IntegrationEmbryo {

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: m */
    public static final Logger2 f16136m = LoggerFactory.f1319a.m1582b(Reflection.m19809b(IntegrationEmbryo.class));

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
    public final InterfaceC0107a<Boolean> getCachedIntegrationState;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final Threading threading;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final SerialWorkExecutor singleThread;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public final MegazordConnection connection;

    /* JADX INFO: renamed from: j2.b$a */
    /* JADX INFO: compiled from: IntegrationEmbryo.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class a extends Lambda implements InterfaceC0107a<Unit> {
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
            IntegrationEmbryo.m18752Z1().info(IntegrationEmbryo.this.nameOfObjectToLog + " is initializing...");
            IntegrationEmbryo.this.mo15590b2();
            IntegrationEmbryo.this.m18764g2();
            IntegrationEmbryo.m18752Z1().info(IntegrationEmbryo.this.nameOfObjectToLog + " is initialized");
        }
    }

    /* JADX INFO: renamed from: j2.b$b, reason: from kotlin metadata */
    /* JADX INFO: compiled from: IntegrationEmbryo.kt */
    @Metadata(m19801d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R \u0010\u0005\u001a\u00020\u00048\u0004X\u0085\u0004¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u0012\u0004\b\t\u0010\u0003\u001a\u0004\b\u0007\u0010\b¨\u0006\n"}, m19802d2 = {"Lj2/b$b;", "", "<init>", "()V", "LF2/n;", "LOG", "LF2/n;", "a", "()LF2/n;", "getLOG$annotations", "android_apps_integration_release"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class Companion {
        public Companion() {
        }

        /* JADX INFO: renamed from: a */
        public final Logger2 m18765a() {
            return IntegrationEmbryo.f16136m;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: j2.b$c */
    /* JADX INFO: compiled from: IntegrationEmbryo.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public /* synthetic */ class c extends FunctionReferenceImpl implements InterfaceC0107a<Listener2> {
        public c(Object obj) {
            super(0, obj, IntegrationEmbryo.class, "createListener", "createListener()Lcom/adguard/kit/integration/Listener;", 0);
        }

        @Override // p016B6.InterfaceC0107a
        /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
        public final Listener2 invoke() {
            return ((IntegrationEmbryo) this.receiver).m18756T1();
        }
    }

    /* JADX INFO: renamed from: j2.b$d */
    /* JADX INFO: compiled from: IntegrationEmbryo.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public /* synthetic */ class d extends FunctionReferenceImpl implements Function1<Byte, Bundle> {
        public d(Object obj) {
            super(1, obj, IntegrationEmbryo.class, "provideBundleSync", "provideBundleSync(B)Landroid/os/Bundle;", 0);
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Bundle invoke(Byte b9) {
            return m18767t(b9.byteValue());
        }

        /* JADX INFO: renamed from: t */
        public final Bundle m18767t(byte b9) {
            return ((IntegrationEmbryo) this.receiver).mo15593f2(b9);
        }
    }

    /* JADX INFO: renamed from: j2.b$e */
    /* JADX INFO: compiled from: IntegrationEmbryo.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public /* synthetic */ class e extends FunctionReferenceImpl implements Function1<Byte, Unit> {
        public e(Object obj) {
            super(1, obj, IntegrationEmbryo.class, "onQueryDataChanged", "onQueryDataChanged(B)V", 0);
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Byte b9) {
            m18768t(b9.byteValue());
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: t */
        public final void m18768t(byte b9) {
            ((IntegrationEmbryo) this.receiver).mo15592e2(b9);
        }
    }

    /* JADX INFO: renamed from: j2.b$f */
    /* JADX INFO: compiled from: IntegrationEmbryo.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public /* synthetic */ class f extends FunctionReferenceImpl implements Function2<Byte, Bundle, Unit> {
        public f(Object obj) {
            super(2, obj, IntegrationEmbryo.class, "onBundleReceived", "onBundleReceived(BLandroid/os/Bundle;)V", 0);
        }

        @Override // p522kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ Unit mo26418invoke(Byte b9, Bundle bundle) {
            m18769t(b9.byteValue(), bundle);
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: t */
        public final void m18769t(byte b9, Bundle p9) {
            Intrinsics.m19859f(p9, "p1");
            ((IntegrationEmbryo) this.receiver).mo15591c2(b9, p9);
        }
    }

    /* JADX INFO: renamed from: j2.b$g */
    /* JADX INFO: compiled from: IntegrationEmbryo.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class g extends Lambda implements InterfaceC0107a<Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f16147e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ IntegrationEmbryo f16148i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ boolean f16149j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ String f16150k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(String str, IntegrationEmbryo integrationEmbryo, boolean z9, String str2) {
            super(0);
            this.f16147e = str;
            this.f16148i = integrationEmbryo;
            this.f16149j = z9;
            this.f16150k = str2;
        }

        @Override // p016B6.InterfaceC0107a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            IntegrationEmbryo.m18752Z1().info("Request 'react to package event' is starting to process...");
            if (!Intrinsics.m19854a(this.f16147e, this.f16148i.anotherAppPackage)) {
                IntegrationEmbryo.m18752Z1().info("We're not interested in this package, do nothing");
            } else if (this.f16149j) {
                IntegrationEmbryo.m18752Z1().info("App is being reinstalled, do nothing");
            } else if (Intrinsics.m19854a(this.f16150k, "android.intent.action.PACKAGE_ADDED")) {
                this.f16148i.m18764g2();
            }
        }
    }

    /* JADX INFO: renamed from: j2.b$h */
    /* JADX INFO: compiled from: IntegrationEmbryo.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lj2/d;", "a", "()Lj2/d;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class h extends Lambda implements InterfaceC0107a<IntegrationInfo> {
        public h() {
            super(0);
        }

        @Override // p016B6.InterfaceC0107a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final IntegrationInfo invoke() {
            IntegrationEmbryo.m18752Z1().info("Request 'synchronize integration state' is starting to process...");
            return IntegrationEmbryo.this.m18764g2();
        }
    }

    public IntegrationEmbryo(Context context, Bus bus, String anotherAppPackage, String prefixForSingleThread, String nameOfObjectToLog, InterfaceC0107a<Boolean> getCachedIntegrationState, Threading threading) {
        Intrinsics.m19859f(context, "context");
        Intrinsics.m19859f(bus, "bus");
        Intrinsics.m19859f(anotherAppPackage, "anotherAppPackage");
        Intrinsics.m19859f(prefixForSingleThread, "prefixForSingleThread");
        Intrinsics.m19859f(nameOfObjectToLog, "nameOfObjectToLog");
        Intrinsics.m19859f(getCachedIntegrationState, "getCachedIntegrationState");
        Intrinsics.m19859f(threading, "threading");
        this.context = context;
        this.bus = bus;
        this.anotherAppPackage = anotherAppPackage;
        this.prefixForSingleThread = prefixForSingleThread;
        this.nameOfObjectToLog = nameOfObjectToLog;
        this.getCachedIntegrationState = getCachedIntegrationState;
        this.threading = threading;
        SerialWorkExecutor serialWorkExecutorMo22973b = threading.mo22973b(prefixForSingleThread);
        this.singleThread = serialWorkExecutorMo22973b;
        this.connection = new MegazordConnection(context, bus, new c(this), threading);
        f16136m.info(nameOfObjectToLog + " is preparing to initialize...");
        serialWorkExecutorMo22973b.mo22949a(new a());
    }

    /* JADX INFO: renamed from: Z1 */
    public static final Logger2 m18752Z1() {
        return INSTANCE.m18765a();
    }

    /* JADX INFO: renamed from: D0 */
    public final IntegrationInfo m18754D0() {
        f16136m.info("Request 'synchronize integration state' received");
        return (IntegrationInfo) KitReportingExecution.m23081a(this.singleThread, new h());
    }

    /* JADX INFO: renamed from: S1 */
    public final MegazordWrapper m18755S1(Megazord megazord) {
        Intrinsics.m19859f(megazord, "<this>");
        return new MegazordWrapper(megazord);
    }

    /* JADX INFO: renamed from: T1 */
    public final Listener2 m18756T1() {
        return new Listener2(this.prefixForSingleThread, new d(this), new e(this), new f(this), this.threading);
    }

    /* JADX INFO: renamed from: U1 */
    public final boolean m18757U1() {
        ActivityInfo[] activityInfoArr;
        Logger2 logger2 = f16136m;
        try {
            PackageInfo packageInfo = this.context.getPackageManager().getPackageInfo(this.anotherAppPackage, 2);
            if (packageInfo == null || (activityInfoArr = packageInfo.receivers) == null) {
                logger2.info("No receivers in the AdGuard application");
                return false;
            }
            for (ActivityInfo activityInfo : activityInfoArr) {
                String name = activityInfo.name;
                Intrinsics.m19858e(name, "name");
                if (StringsJVM.m7140v(name, "IntegrationReceiver", true)) {
                    f16136m.info("IntegrationReceiver not found in AdGuard, it can't support integration");
                    return false;
                }
            }
            f16136m.info("IntegrationReceiver found in AdGuard, so it supports integration");
            return true;
        } catch (Throwable unused) {
            logger2.error("The error occurred while checking AdGuard supports integration or not");
            return false;
        }
    }

    /* JADX INFO: renamed from: V1, reason: from getter */
    public final Bus getBus() {
        return this.bus;
    }

    /* JADX INFO: renamed from: W1, reason: from getter */
    public final MegazordConnection getConnection() {
        return this.connection;
    }

    /* JADX INFO: renamed from: X1 */
    public final IntegrationExistence m18760X1() {
        if (!PackageManagerWrapper.f6089a.m7317j(this.context, this.anotherAppPackage)) {
            return IntegrationExistence.a.f16153b;
        }
        Integer numM18761Y1 = m18761Y1(this.anotherAppPackage);
        if (numM18761Y1 == null) {
            return m18757U1() ? IntegrationExistence.e.f16157b : IntegrationExistence.b.f16154b;
        }
        String packageName = this.context.getPackageName();
        Intrinsics.m19858e(packageName, "getPackageName(...)");
        Integer numM18761Y2 = m18761Y1(packageName);
        if (numM18761Y2 != null) {
            if (Intrinsics.m19854a(numM18761Y2, numM18761Y1)) {
                return IntegrationExistence.d.f16156b;
            }
            return numM18761Y2.intValue() > numM18761Y1.intValue() ? IntegrationExistence.e.f16157b : IntegrationExistence.f.f16158b;
        }
        Logger2 logger2 = f16136m;
        IntegrationExistence.c cVar = IntegrationExistence.c.f16155b;
        logger2.error("Integration version for our app is not found, very strange, let's answer '" + cVar.getExplanation() + "'");
        return cVar;
    }

    /* JADX INFO: renamed from: Y1 */
    public final Integer m18761Y1(String packageName) {
        Intrinsics.m19859f(packageName, "packageName");
        Logger2 logger2 = f16136m;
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

    /* JADX INFO: renamed from: a2, reason: from getter */
    public final SerialWorkExecutor getSingleThread() {
        return this.singleThread;
    }

    /* JADX INFO: renamed from: b2 */
    public abstract void mo15590b2();

    /* JADX INFO: renamed from: c2 */
    public abstract void mo15591c2(byte query, Bundle bundle);

    /* JADX INFO: renamed from: d2 */
    public final void m18763d2(String packageName, boolean appReplaced, String action) {
        Intrinsics.m19859f(packageName, "packageName");
        Intrinsics.m19859f(action, "action");
        f16136m.info("Request 'react to package event' received, packageName: " + packageName + "; appReplaced: " + appReplaced + "; action: " + action);
        this.singleThread.mo22949a(new g(packageName, this, appReplaced, action));
    }

    /* JADX INFO: renamed from: e2 */
    public abstract void mo15592e2(byte query);

    /* JADX INFO: renamed from: f2 */
    public abstract Bundle mo15593f2(byte query);

    /* JADX INFO: renamed from: g2 */
    public final IntegrationInfo m18764g2() {
        IntegrationInfo integrationInfo;
        MegazordWrapper megazordWrapperM18755S1;
        IntegrationInfo integrationInfo2;
        Logger2 logger2 = f16136m;
        logger2.info("Request 'synchronize integration state internal' received, let's do it");
        IntegrationExistence integrationExistenceM18760X1 = m18760X1();
        if (integrationExistenceM18760X1 instanceof IntegrationExistence.d) {
            integrationInfo = null;
        } else if (integrationExistenceM18760X1 instanceof IntegrationExistence.f) {
            integrationInfo = IntegrationInfo.i.f16167b;
        } else if (integrationExistenceM18760X1 instanceof IntegrationExistence.e) {
            integrationInfo = IntegrationInfo.h.f16166b;
        } else if (integrationExistenceM18760X1 instanceof IntegrationExistence.c) {
            integrationInfo = IntegrationInfo.f.f16164b;
        } else if (integrationExistenceM18760X1 instanceof IntegrationExistence.b) {
            integrationInfo = IntegrationInfo.e.f16163b;
        } else {
            if (!(integrationExistenceM18760X1 instanceof IntegrationExistence.a)) {
                throw new NoWhenBranchMatchedException();
            }
            integrationInfo = IntegrationInfo.a.f16160b;
        }
        if (integrationInfo != null) {
            logger2.info("'" + integrationExistenceM18760X1.getExplanation() + "', do nothing");
            return integrationInfo;
        }
        Megazord megazordM11793m = this.connection.m11793m();
        if (megazordM11793m == null || (megazordWrapperM18755S1 = m18755S1(megazordM11793m)) == null) {
            IntegrationInfo.b bVar = new IntegrationInfo.b("Megazord not found, do nothing");
            logger2.warn(bVar.getExplanation());
            return bVar;
        }
        Boolean boolM70b = BundleExtensions.m70b(megazordWrapperM18755S1.m18775a((byte) 0), BundleKey.IntegrationEnabled.getKey());
        if (boolM70b == null) {
            Boolean boolInvoke = this.getCachedIntegrationState.invoke();
            if (Intrinsics.m19854a(boolInvoke, Boolean.TRUE)) {
                integrationInfo2 = IntegrationInfo.d.f16162b;
            } else if (Intrinsics.m19854a(boolInvoke, Boolean.FALSE)) {
                integrationInfo2 = IntegrationInfo.c.f16161b;
            } else {
                integrationInfo2 = IntegrationInfo.g.f16165b;
                logger2.warn("Cached state doesn't contain info about the integration state");
            }
        } else if (Intrinsics.m19854a(boolM70b, Boolean.TRUE)) {
            integrationInfo2 = IntegrationInfo.d.f16162b;
        } else {
            if (!Intrinsics.m19854a(boolM70b, Boolean.FALSE)) {
                throw new NoWhenBranchMatchedException();
            }
            integrationInfo2 = IntegrationInfo.c.f16161b;
        }
        logger2.info("Integration state synchronization is finished");
        return integrationInfo2;
    }
}
