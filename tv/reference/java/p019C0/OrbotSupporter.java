package p019C0;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import androidx.core.app.NotificationCompat;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import com.adguard.corelibs.network.OutboundProxyMode;
import p012B2.ReceiverExtensions;
import p402p2.Bus;
import p456u6.EnumEntries;
import p456u6.EnumEntries2;
import p509F2.AsyncLoggerDecorator;
import p509F2.LoggerFactory;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;
import p522kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: C0.b, reason: use source file name */
/* JADX INFO: compiled from: OrbotSupporter.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \t2\u00020\u0001:\u0003\u0016\u0014\u001bB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\t\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ#\u0010\r\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJG\u0010\u0014\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u000f*\u00020\u000b2\u0014\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u00102\u0014\u0010\u0013\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00018\u0000\u0012\u0004\u0012\u00020\u00120\u0010H\u0002¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0018R$\u0010\u001e\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u00198\u0002@BX\u0082\u000e¢\u0006\f\n\u0004\b\u001b\u0010\u001c\"\u0004\b\u001b\u0010\u001d¨\u0006\u001f"}, m19802d2 = {"LC0/b;", "Landroid/content/BroadcastReceiver;", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "Lp2/e;", "bus", "<init>", "(Landroid/content/Context;Lp2/e;)V", "Lm6/E;", DateTokenConverter.CONVERTER_KEY, "()V", "Landroid/content/Intent;", "intent", "onReceive", "(Landroid/content/Context;Landroid/content/Intent;)V", "T", "Lkotlin/Function1;", "getExtra", "", "message", "b", "(Landroid/content/Intent;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "a", "Landroid/content/Context;", "Lp2/e;", "LC0/b$c;", "value", "c", "LC0/b$c;", "(LC0/b$c;)V", "orbotState", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class OrbotSupporter extends BroadcastReceiver {

    /* JADX INFO: renamed from: e */
    public static final AsyncLoggerDecorator f366e = new AsyncLoggerDecorator(LoggerFactory.f1319a.m1582b(Reflection.m19809b(OrbotSupporter.class)));

    /* JADX INFO: renamed from: f */
    public static String f367f = "STARTS_DISABLED";

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Context context;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final Bus bus;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public c orbotState;

    /* JADX INFO: renamed from: C0.b$c */
    /* JADX INFO: compiled from: OrbotSupporter.kt */
    @Metadata(m19801d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u000e\b\u0086\u0081\u0002\u0018\u0000 \t2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\nB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\bj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000f¨\u0006\u0010"}, m19802d2 = {"LC0/b$c;", "", "", NotificationCompat.CATEGORY_STATUS, "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "Ljava/lang/String;", "getStatus", "()Ljava/lang/String;", "Companion", "a", "Stopped", "Starting", "Started", "Stopping", "Unavailable", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public enum c {
        Stopped("OFF"),
        Starting("STARTING"),
        Started("ON"),
        Stopping("STOPPING"),
        Unavailable(OrbotSupporter.f367f);

        private final String status;
        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntries2.m25252a(values());

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);

        /* JADX INFO: renamed from: C0.b$c$a, reason: from kotlin metadata */
        /* JADX INFO: compiled from: OrbotSupporter.kt */
        @Metadata(m19801d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0005*\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m19802d2 = {"LC0/b$c$a;", "", "<init>", "()V", "", "LC0/b$c;", "a", "(Ljava/lang/String;)LC0/b$c;", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
        public static final class Companion {
            public Companion() {
            }

            /* JADX INFO: renamed from: a */
            public final c m486a(String str) {
                for (c cVar : c.values()) {
                    if (Intrinsics.m19854a(cVar.getStatus(), str)) {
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

    /* JADX INFO: renamed from: C0.b$d */
    /* JADX INFO: compiled from: OrbotSupporter.kt */
    @Metadata(m19801d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m19802d2 = {"Landroid/content/Intent;", "", "a", "(Landroid/content/Intent;)Ljava/lang/String;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class d extends Lambda implements Function1<Intent, String> {

        /* JADX INFO: renamed from: e */
        public static final d f375e = new d();

        public d() {
            super(1);
        }

        @Override // p522kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke(Intent getExtraAndLog) {
            Intrinsics.m19859f(getExtraAndLog, "$this$getExtraAndLog");
            return getExtraAndLog.getStringExtra("org.torproject.android.intent.extra.HTTP_PROXY_HOST");
        }
    }

    /* JADX INFO: renamed from: C0.b$e */
    /* JADX INFO: compiled from: OrbotSupporter.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0010\u000e\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u00002\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m19802d2 = {"", "it", "a", "(Ljava/lang/String;)Ljava/lang/String;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class e extends Lambda implements Function1<String, String> {

        /* JADX INFO: renamed from: e */
        public static final e f376e = new e();

        public e() {
            super(1);
        }

        @Override // p522kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke(String str) {
            return "Received HTTP proxy host: " + str;
        }
    }

    /* JADX INFO: renamed from: C0.b$f */
    /* JADX INFO: compiled from: OrbotSupporter.kt */
    @Metadata(m19801d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m19802d2 = {"Landroid/content/Intent;", "", "a", "(Landroid/content/Intent;)Ljava/lang/Integer;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class f extends Lambda implements Function1<Intent, Integer> {

        /* JADX INFO: renamed from: e */
        public static final f f377e = new f();

        public f() {
            super(1);
        }

        @Override // p522kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Integer invoke(Intent getExtraAndLog) {
            Intrinsics.m19859f(getExtraAndLog, "$this$getExtraAndLog");
            return Integer.valueOf(getExtraAndLog.getIntExtra("org.torproject.android.intent.extra.HTTP_PROXY_PORT", 0));
        }
    }

    /* JADX INFO: renamed from: C0.b$g */
    /* JADX INFO: compiled from: OrbotSupporter.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"", "it", "", "a", "(Ljava/lang/Integer;)Ljava/lang/String;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class g extends Lambda implements Function1<Integer, String> {

        /* JADX INFO: renamed from: e */
        public static final g f378e = new g();

        public g() {
            super(1);
        }

        @Override // p522kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke(Integer num) {
            return "Received HTTP proxy port: " + num;
        }
    }

    /* JADX INFO: renamed from: C0.b$h */
    /* JADX INFO: compiled from: OrbotSupporter.kt */
    @Metadata(m19801d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m19802d2 = {"Landroid/content/Intent;", "", "a", "(Landroid/content/Intent;)Ljava/lang/String;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class h extends Lambda implements Function1<Intent, String> {

        /* JADX INFO: renamed from: e */
        public static final h f379e = new h();

        public h() {
            super(1);
        }

        @Override // p522kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke(Intent getExtraAndLog) {
            Intrinsics.m19859f(getExtraAndLog, "$this$getExtraAndLog");
            return getExtraAndLog.getStringExtra("org.torproject.android.intent.extra.SOCKS_PROXY_HOST");
        }
    }

    /* JADX INFO: renamed from: C0.b$i */
    /* JADX INFO: compiled from: OrbotSupporter.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0010\u000e\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u00002\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m19802d2 = {"", "it", "a", "(Ljava/lang/String;)Ljava/lang/String;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class i extends Lambda implements Function1<String, String> {

        /* JADX INFO: renamed from: e */
        public static final i f380e = new i();

        public i() {
            super(1);
        }

        @Override // p522kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke(String str) {
            return "Received SOCKS proxy host: " + str;
        }
    }

    /* JADX INFO: renamed from: C0.b$j */
    /* JADX INFO: compiled from: OrbotSupporter.kt */
    @Metadata(m19801d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m19802d2 = {"Landroid/content/Intent;", "", "a", "(Landroid/content/Intent;)Ljava/lang/Integer;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class j extends Lambda implements Function1<Intent, Integer> {

        /* JADX INFO: renamed from: e */
        public static final j f381e = new j();

        public j() {
            super(1);
        }

        @Override // p522kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Integer invoke(Intent getExtraAndLog) {
            Intrinsics.m19859f(getExtraAndLog, "$this$getExtraAndLog");
            return Integer.valueOf(getExtraAndLog.getIntExtra("org.torproject.android.intent.extra.SOCKS_PROXY_PORT", 0));
        }
    }

    /* JADX INFO: renamed from: C0.b$k */
    /* JADX INFO: compiled from: OrbotSupporter.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"", "it", "", "a", "(Ljava/lang/Integer;)Ljava/lang/String;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class k extends Lambda implements Function1<Integer, String> {

        /* JADX INFO: renamed from: e */
        public static final k f382e = new k();

        public k() {
            super(1);
        }

        @Override // p522kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke(Integer num) {
            return "Received SOCKS proxy port: " + num;
        }
    }

    /* JADX INFO: renamed from: C0.b$l */
    /* JADX INFO: compiled from: OrbotSupporter.kt */
    @Metadata(m19801d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m19802d2 = {"Landroid/content/Intent;", "", "a", "(Landroid/content/Intent;)Ljava/lang/String;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class l extends Lambda implements Function1<Intent, String> {

        /* JADX INFO: renamed from: e */
        public static final l f383e = new l();

        public l() {
            super(1);
        }

        @Override // p522kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke(Intent getExtraAndLog) {
            Intrinsics.m19859f(getExtraAndLog, "$this$getExtraAndLog");
            return getExtraAndLog.getStringExtra("org.torproject.android.intent.extra.STATUS");
        }
    }

    /* JADX INFO: renamed from: C0.b$m */
    /* JADX INFO: compiled from: OrbotSupporter.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0010\u000e\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u00002\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m19802d2 = {"", "it", "a", "(Ljava/lang/String;)Ljava/lang/String;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class m extends Lambda implements Function1<String, String> {

        /* JADX INFO: renamed from: e */
        public static final m f384e = new m();

        public m() {
            super(1);
        }

        @Override // p522kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke(String str) {
            return "Received status: " + str;
        }
    }

    public OrbotSupporter(Context context, Bus bus) {
        Intrinsics.m19859f(context, "context");
        Intrinsics.m19859f(bus, "bus");
        this.context = context;
        this.bus = bus;
        this.orbotState = c.Started;
        ReceiverExtensions.m287a(context, this, new IntentFilter("org.torproject.android.intent.action.STATUS"), true);
        f366e.info("OrbotSupporter is initialized");
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [T, java.lang.Object] */
    /* JADX INFO: renamed from: b */
    public final <T> T m483b(Intent intent, Function1<? super Intent, ? extends T> function1, Function1<? super T, String> function2) {
        T tInvoke = function1.invoke(intent);
        f366e.debug(function2.invoke(tInvoke));
        return tInvoke;
    }

    /* JADX INFO: renamed from: c */
    public final void m484c(c cVar) {
        this.orbotState = cVar;
        this.bus.mo23020b(Reflection.m19809b(c.class), cVar);
    }

    /* JADX INFO: renamed from: d */
    public final void m485d() {
        this.context.sendBroadcast(new Intent("org.torproject.android.intent.action.START").setPackage("org.torproject.android").putExtra("org.torproject.android.intent.extra.PACKAGE_NAME", this.context.getPackageName()));
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        if (context == null || intent == null) {
            return;
        }
        AsyncLoggerDecorator asyncLoggerDecorator = f366e;
        asyncLoggerDecorator.info("Start handling intent...");
        String str = (String) m483b(intent, h.f379e, i.f380e);
        Integer num = (Integer) m483b(intent, j.f381e, k.f382e);
        String str2 = (String) m483b(intent, d.f375e, e.f376e);
        Integer num2 = (Integer) m483b(intent, f.f377e, g.f378e);
        String str3 = (String) m483b(intent, l.f383e, m.f384e);
        if (str != null && num != null && num.intValue() > 0) {
            this.bus.mo23020b(Reflection.m19809b(b.class), new b(OutboundProxyMode.SOCKS5, str, num, false, 8, null));
        } else if (str2 != null && num2 != null && num2.intValue() > 0) {
            this.bus.mo23020b(Reflection.m19809b(b.class), new b(OutboundProxyMode.HTTP_CONNECT, str2, num2, false, 8, null));
        } else if (Intrinsics.m19854a(str3, c.Unavailable.getStatus())) {
            this.bus.mo23020b(Reflection.m19809b(b.class), new b(null, null, null, false));
        }
        c cVarM486a = c.INSTANCE.m486a(str3);
        if (cVarM486a != null) {
            m484c(cVarM486a);
            return;
        }
        asyncLoggerDecorator.debug("Status is not valid: " + str3);
    }

    /* JADX INFO: renamed from: C0.b$b */
    /* JADX INFO: compiled from: OrbotSupporter.kt */
    @Metadata(m19801d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0014\u0018\u00002\u00020\u0001B/\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, m19802d2 = {"LC0/b$b;", "", "Lcom/adguard/corelibs/network/OutboundProxyMode;", "mode", "", "host", "", "port", "", "available", "<init>", "(Lcom/adguard/corelibs/network/OutboundProxyMode;Ljava/lang/String;Ljava/lang/Integer;Z)V", "a", "Lcom/adguard/corelibs/network/OutboundProxyMode;", "getMode", "()Lcom/adguard/corelibs/network/OutboundProxyMode;", "b", "Ljava/lang/String;", "getHost", "()Ljava/lang/String;", "c", "Ljava/lang/Integer;", "getPort", "()Ljava/lang/Integer;", DateTokenConverter.CONVERTER_KEY, "Z", "getAvailable", "()Z", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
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

        public /* synthetic */ b(OutboundProxyMode outboundProxyMode, String str, Integer num, boolean z9, int i9, DefaultConstructorMarker defaultConstructorMarker) {
            this(outboundProxyMode, str, num, (i9 & 8) != 0 ? true : z9);
        }
    }
}
