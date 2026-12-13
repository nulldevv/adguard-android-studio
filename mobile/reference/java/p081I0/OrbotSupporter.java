package p081I0;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.Uri;
import androidx.core.app.NotificationCompat;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import com.adguard.corelibs.network.OutboundProxyMode;
import kotlin.AsyncLoggerDecorator;
import kotlin.LoggerFactory;
import p194T3.PackageManagerWrapper;
import p343g5.Navigation2;
import p407m3.Bus;
import p411m7.EnumEntries;
import p411m7.EnumEntries2;
import p538y3.ReceiverExtensions;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: I0.b, reason: use source file name */
/* JADX INFO: compiled from: OrbotSupporter.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000  2\u00020\u0001:\u0003\u001a\u0018\fB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\t\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\r\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000e\u001a\u00020\u000b¢\u0006\u0004\b\u000e\u0010\rJ#\u0010\u0011\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012JG\u0010\u0018\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u0013*\u00020\u000f2\u0014\u0010\u0015\u001a\u0010\u0012\u0004\u0012\u00020\u000f\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u00142\u0014\u0010\u0017\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00018\u0000\u0012\u0004\u0012\u00020\u00160\u0014H\u0002¢\u0006\u0004\b\u0018\u0010\u0019R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u001cR$\u0010\"\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001d8\u0002@BX\u0082\u000e¢\u0006\f\n\u0004\b\f\u0010\u001f\"\u0004\b \u0010!¨\u0006#"}, m34209d2 = {"LI0/b;", "Landroid/content/BroadcastReceiver;", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "Lm3/e;", "bus", "<init>", "(Landroid/content/Context;Lm3/e;)V", "Le7/E;", "e", "()V", "", "c", "()Z", "f", "Landroid/content/Intent;", "intent", "onReceive", "(Landroid/content/Context;Landroid/content/Intent;)V", "T", "Lkotlin/Function1;", "getExtra", "", "message", "b", "(Landroid/content/Intent;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "a", "Landroid/content/Context;", "Lm3/e;", "LI0/b$c;", "value", "LI0/b$c;", DateTokenConverter.CONVERTER_KEY, "(LI0/b$c;)V", "orbotState", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class OrbotSupporter extends BroadcastReceiver {

    /* JADX INFO: renamed from: e */
    public static final AsyncLoggerDecorator f3387e = new AsyncLoggerDecorator(LoggerFactory.f756a.m1215b(Reflection.m34216b(OrbotSupporter.class)));

    /* JADX INFO: renamed from: f */
    public static String f3388f = "STARTS_DISABLED";

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Context context;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final Bus bus;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public c orbotState;

    /* JADX INFO: renamed from: I0.b$c */
    /* JADX INFO: compiled from: OrbotSupporter.kt */
    @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u000e\b\u0086\u0081\u0002\u0018\u0000 \t2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\nB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\bj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000f¨\u0006\u0010"}, m34209d2 = {"LI0/b$c;", "", "", NotificationCompat.CATEGORY_STATUS, "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "Ljava/lang/String;", "getStatus", "()Ljava/lang/String;", "Companion", "a", "Stopped", "Starting", "Started", "Stopping", "Unavailable", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public enum c {
        Stopped("OFF"),
        Starting("STARTING"),
        Started("ON"),
        Stopping("STOPPING"),
        Unavailable(OrbotSupporter.f3388f);

        private final String status;
        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntries2.m35125a(values());

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);

        /* JADX INFO: renamed from: I0.b$c$a, reason: from kotlin metadata */
        /* JADX INFO: compiled from: OrbotSupporter.kt */
        @Metadata(m34208d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0005*\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m34209d2 = {"LI0/b$c$a;", "", "<init>", "()V", "", "LI0/b$c;", "a", "(Ljava/lang/String;)LI0/b$c;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final class Companion {
            public Companion() {
            }

            /* JADX INFO: renamed from: a */
            public final c m4518a(String str) {
                for (c cVar : c.values()) {
                    if (Intrinsics3.m34262b(cVar.getStatus(), str)) {
                        return cVar;
                    }
                }
                return null;
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }
        }

        c(String str) {
            this.status = str;
        }

        public static EnumEntries<c> getEntries() {
            return $ENTRIES;
        }

        public final String getStatus() {
            return this.status;
        }
    }

    /* JADX INFO: renamed from: I0.b$d */
    /* JADX INFO: compiled from: OrbotSupporter.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"Landroid/content/Intent;", "", "a", "(Landroid/content/Intent;)Ljava/lang/String;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class d extends Lambda implements Function1<Intent, String> {

        /* JADX INFO: renamed from: e */
        public static final d f3396e = new d();

        public d() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke(Intent getExtraAndLog) {
            Intrinsics3.m34267g(getExtraAndLog, "$this$getExtraAndLog");
            return getExtraAndLog.getStringExtra("org.torproject.android.intent.extra.HTTP_PROXY_HOST");
        }
    }

    /* JADX INFO: renamed from: I0.b$e */
    /* JADX INFO: compiled from: OrbotSupporter.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0010\u000e\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u00002\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"", "it", "a", "(Ljava/lang/String;)Ljava/lang/String;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class e extends Lambda implements Function1<String, String> {

        /* JADX INFO: renamed from: e */
        public static final e f3397e = new e();

        public e() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke(String str) {
            return "Received HTTP proxy host: " + str;
        }
    }

    /* JADX INFO: renamed from: I0.b$f */
    /* JADX INFO: compiled from: OrbotSupporter.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"Landroid/content/Intent;", "", "a", "(Landroid/content/Intent;)Ljava/lang/Integer;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class f extends Lambda implements Function1<Intent, Integer> {

        /* JADX INFO: renamed from: e */
        public static final f f3398e = new f();

        public f() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Integer invoke(Intent getExtraAndLog) {
            Intrinsics3.m34267g(getExtraAndLog, "$this$getExtraAndLog");
            return Integer.valueOf(getExtraAndLog.getIntExtra("org.torproject.android.intent.extra.HTTP_PROXY_PORT", 0));
        }
    }

    /* JADX INFO: renamed from: I0.b$g */
    /* JADX INFO: compiled from: OrbotSupporter.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "it", "", "a", "(Ljava/lang/Integer;)Ljava/lang/String;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class g extends Lambda implements Function1<Integer, String> {

        /* JADX INFO: renamed from: e */
        public static final g f3399e = new g();

        public g() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke(Integer num) {
            return "Received HTTP proxy port: " + num;
        }
    }

    /* JADX INFO: renamed from: I0.b$h */
    /* JADX INFO: compiled from: OrbotSupporter.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"Landroid/content/Intent;", "", "a", "(Landroid/content/Intent;)Ljava/lang/String;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class h extends Lambda implements Function1<Intent, String> {

        /* JADX INFO: renamed from: e */
        public static final h f3400e = new h();

        public h() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke(Intent getExtraAndLog) {
            Intrinsics3.m34267g(getExtraAndLog, "$this$getExtraAndLog");
            return getExtraAndLog.getStringExtra("org.torproject.android.intent.extra.SOCKS_PROXY_HOST");
        }
    }

    /* JADX INFO: renamed from: I0.b$i */
    /* JADX INFO: compiled from: OrbotSupporter.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0010\u000e\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u00002\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"", "it", "a", "(Ljava/lang/String;)Ljava/lang/String;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class i extends Lambda implements Function1<String, String> {

        /* JADX INFO: renamed from: e */
        public static final i f3401e = new i();

        public i() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke(String str) {
            return "Received SOCKS proxy host: " + str;
        }
    }

    /* JADX INFO: renamed from: I0.b$j */
    /* JADX INFO: compiled from: OrbotSupporter.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"Landroid/content/Intent;", "", "a", "(Landroid/content/Intent;)Ljava/lang/Integer;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class j extends Lambda implements Function1<Intent, Integer> {

        /* JADX INFO: renamed from: e */
        public static final j f3402e = new j();

        public j() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Integer invoke(Intent getExtraAndLog) {
            Intrinsics3.m34267g(getExtraAndLog, "$this$getExtraAndLog");
            return Integer.valueOf(getExtraAndLog.getIntExtra("org.torproject.android.intent.extra.SOCKS_PROXY_PORT", 0));
        }
    }

    /* JADX INFO: renamed from: I0.b$k */
    /* JADX INFO: compiled from: OrbotSupporter.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "it", "", "a", "(Ljava/lang/Integer;)Ljava/lang/String;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class k extends Lambda implements Function1<Integer, String> {

        /* JADX INFO: renamed from: e */
        public static final k f3403e = new k();

        public k() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke(Integer num) {
            return "Received SOCKS proxy port: " + num;
        }
    }

    /* JADX INFO: renamed from: I0.b$l */
    /* JADX INFO: compiled from: OrbotSupporter.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"Landroid/content/Intent;", "", "a", "(Landroid/content/Intent;)Ljava/lang/String;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class l extends Lambda implements Function1<Intent, String> {

        /* JADX INFO: renamed from: e */
        public static final l f3404e = new l();

        public l() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke(Intent getExtraAndLog) {
            Intrinsics3.m34267g(getExtraAndLog, "$this$getExtraAndLog");
            return getExtraAndLog.getStringExtra("org.torproject.android.intent.extra.STATUS");
        }
    }

    /* JADX INFO: renamed from: I0.b$m */
    /* JADX INFO: compiled from: OrbotSupporter.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0010\u000e\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u00002\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"", "it", "a", "(Ljava/lang/String;)Ljava/lang/String;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class m extends Lambda implements Function1<String, String> {

        /* JADX INFO: renamed from: e */
        public static final m f3405e = new m();

        public m() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke(String str) {
            return "Received status: " + str;
        }
    }

    public OrbotSupporter(Context context, Bus bus) {
        Intrinsics3.m34267g(context, "context");
        Intrinsics3.m34267g(bus, "bus");
        this.context = context;
        this.bus = bus;
        this.orbotState = c.Started;
        ReceiverExtensions.m40381a(context, this, new IntentFilter("org.torproject.android.intent.action.STATUS"), true);
        f3387e.info("OrbotSupporter is initialized");
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [T, java.lang.Object] */
    /* JADX INFO: renamed from: b */
    public final <T> T m4509b(Intent intent, Function1<? super Intent, ? extends T> function1, Function1<? super T, String> function2) {
        T tInvoke = function1.invoke(intent);
        f3387e.debug(function2.invoke(tInvoke));
        return tInvoke;
    }

    /* JADX INFO: renamed from: c */
    public final boolean m4510c() {
        return PackageManagerWrapper.f9981a.m11488j(this.context, "org.torproject.android");
    }

    /* JADX INFO: renamed from: d */
    public final void m4511d(c cVar) {
        this.orbotState = cVar;
        this.bus.mo35001a(Reflection.m34216b(c.class), cVar);
    }

    /* JADX INFO: renamed from: e */
    public final void m4512e() {
        this.context.sendBroadcast(new Intent("org.torproject.android.intent.action.START").setPackage("org.torproject.android").putExtra("org.torproject.android.intent.extra.PACKAGE_NAME", this.context.getPackageName()));
    }

    /* JADX INFO: renamed from: f */
    public final boolean m4513f() {
        try {
            if (PackageManagerWrapper.f9981a.m11488j(this.context, "org.fdroid.fdroid")) {
                Navigation2 navigation2 = Navigation2.f32346a;
                Intent intent = new Intent("android.intent.action.VIEW").setData(Uri.parse("https://f-droid.org/repository/browse/?fdid=org.torproject.android")).setPackage("org.fdroid.fdroid");
                Intrinsics3.m34266f(intent, "setPackage(...)");
                this.context.startActivity(navigation2.m29037a(intent, this.context));
            } else {
                Navigation2.m29026D(Navigation2.f32346a, this.context, "org.torproject.android", null, 4, null);
            }
            return true;
        } catch (Throwable th) {
            f3387e.warn("Failed to open market app to install Orbot with", th);
            return false;
        }
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        if (context == null || intent == null) {
            return;
        }
        AsyncLoggerDecorator asyncLoggerDecorator = f3387e;
        asyncLoggerDecorator.info("Start handling intent...");
        String str = (String) m4509b(intent, h.f3400e, i.f3401e);
        Integer num = (Integer) m4509b(intent, j.f3402e, k.f3403e);
        String str2 = (String) m4509b(intent, d.f3396e, e.f3397e);
        Integer num2 = (Integer) m4509b(intent, f.f3398e, g.f3399e);
        String str3 = (String) m4509b(intent, l.f3404e, m.f3405e);
        if (str != null && num != null && num.intValue() > 0) {
            this.bus.mo35001a(Reflection.m34216b(b.class), new b(OutboundProxyMode.SOCKS5, str, num, false, 8, null));
        } else if (str2 != null && num2 != null && num2.intValue() > 0) {
            this.bus.mo35001a(Reflection.m34216b(b.class), new b(OutboundProxyMode.HTTP_CONNECT, str2, num2, false, 8, null));
        } else if (Intrinsics3.m34262b(str3, c.Unavailable.getStatus())) {
            this.bus.mo35001a(Reflection.m34216b(b.class), new b(null, null, null, false));
        }
        c cVarM4518a = c.INSTANCE.m4518a(str3);
        if (cVarM4518a != null) {
            m4511d(cVarM4518a);
            return;
        }
        asyncLoggerDecorator.debug("Status is not valid: " + str3);
    }

    /* JADX INFO: renamed from: I0.b$b */
    /* JADX INFO: compiled from: OrbotSupporter.kt */
    @Metadata(m34208d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0010\u0018\u00002\u00020\u0001B/\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0016\u001a\u0004\b\f\u0010\u0017¨\u0006\u0018"}, m34209d2 = {"LI0/b$b;", "", "Lcom/adguard/corelibs/network/OutboundProxyMode;", "mode", "", "host", "", "port", "", "available", "<init>", "(Lcom/adguard/corelibs/network/OutboundProxyMode;Ljava/lang/String;Ljava/lang/Integer;Z)V", "a", "Lcom/adguard/corelibs/network/OutboundProxyMode;", "c", "()Lcom/adguard/corelibs/network/OutboundProxyMode;", "b", "Ljava/lang/String;", "()Ljava/lang/String;", "Ljava/lang/Integer;", DateTokenConverter.CONVERTER_KEY, "()Ljava/lang/Integer;", "Z", "()Z", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class b {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final OutboundProxyMode mode;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public final String host;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        public final Integer port;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        public final boolean available;

        public b(OutboundProxyMode outboundProxyMode, String str, Integer num, boolean z9) {
            this.mode = outboundProxyMode;
            this.host = str;
            this.port = num;
            this.available = z9;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final boolean getAvailable() {
            return this.available;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getHost() {
            return this.host;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final OutboundProxyMode getMode() {
            return this.mode;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final Integer getPort() {
            return this.port;
        }

        public /* synthetic */ b(OutboundProxyMode outboundProxyMode, String str, Integer num, boolean z9, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this(outboundProxyMode, str, num, (i10 & 8) != 0 ? true : z9);
        }
    }
}
