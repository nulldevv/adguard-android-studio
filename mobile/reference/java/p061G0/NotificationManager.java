package p061G0;

import android.app.NotificationChannel;
import android.content.Context;
import android.widget.Toast;
import androidx.annotation.StringRes;
import androidx.core.app.NotificationCompat;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.util.Iterator;
import kotlin.AsyncLoggerDecorator;
import kotlin.Logger2;
import kotlin.LoggerFactory;
import p023C2.LocaleSwitchAssistant3;
import p095J4.NotificationBuilderPackager;
import p315e.C7986b;
import p315e.C7989e;
import p320e4.StorageChanged;
import p323e7.Unit;
import p334f7.Sets2;
import p385k3.AndroidVersion;
import p407m3.Bus;
import p407m3.SerialWorkExecutor2;
import p407m3.Threading;
import p488t7.InterfaceC10177a;
import p493u1.SystemLocaleChangeReceiver;
import p530x5.Threader;
import p546z1.StorageKey2;
import p558S4.BaseNotificationManager;
import p558S4.ChannelInfo2;
import p558S4.NotificationId;
import p558S4.NotificationSupportEmbryo;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.FunctionReferenceImpl;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: G0.c, reason: use source file name */
/* JADX INFO: compiled from: NotificationManager.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\r\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 A2\u00020\u0001:\u0005GHIJKB/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0014¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u000eH\u0014¢\u0006\u0004\b\u0011\u0010\u0010J\u001f\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014H\u0014¢\u0006\u0004\b\u0016\u0010\u0017J!\u0010\u001c\u001a\u00020\u000e2\b\b\u0001\u0010\u0019\u001a\u00020\u00182\b\b\u0002\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b\u001c\u0010\u001dJ\u001f\u0010 \u001a\u00020\u000e2\u0006\u0010\u001f\u001a\u00020\u001e2\b\b\u0002\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b \u0010!J\r\u0010\"\u001a\u00020\u000e¢\u0006\u0004\b\"\u0010\u0010J\r\u0010#\u001a\u00020\u001a¢\u0006\u0004\b#\u0010$J\r\u0010%\u001a\u00020\u001a¢\u0006\u0004\b%\u0010$J\u0017\u0010(\u001a\u00020\u000e2\u0006\u0010'\u001a\u00020&H\u0002¢\u0006\u0004\b(\u0010)J\u0017\u0010+\u001a\u00020\u000e2\u0006\u0010'\u001a\u00020*H\u0002¢\u0006\u0004\b+\u0010,J3\u00103\u001a\u00020\u000e2\u0006\u0010.\u001a\u00020-2\f\u00101\u001a\b\u0012\u0004\u0012\u0002000/2\f\u00102\u001a\b\u0012\u0004\u0012\u00020\u000e0/H\u0002¢\u0006\u0004\b3\u00104R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u00106R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u00108R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u0010:R\u001a\u0010?\u001a\u0002008\u0016X\u0096D¢\u0006\f\n\u0004\b;\u0010<\u001a\u0004\b=\u0010>R\u001a\u0010B\u001a\u0002008\u0016X\u0096D¢\u0006\f\n\u0004\b@\u0010<\u001a\u0004\bA\u0010>R\u001a\u0010F\u001a\b\u0012\u0004\u0012\u00020D0C8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u0010E¨\u0006L"}, m34209d2 = {"LG0/c;", "LS4/b;", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "LC2/c;", "localeSwitchAssistant", "Lm3/e;", "bus", "Lx5/u;", "threader", "Lm3/N;", "threading", "<init>", "(Landroid/content/Context;LC2/c;Lm3/e;Lx5/u;Lm3/N;)V", "Le7/E;", IntegerTokenConverter.CONVERTER_KEY, "()V", "z", "LJ4/a;", "packager", "LS4/c;", "info", "h", "(LJ4/a;LS4/c;)V", "", "stringId", "", "longLength", "N", "(IZ)V", "", "text", "O", "(Ljava/lang/CharSequence;Z)V", "H", "I", "()Z", "L", "Le4/b;", NotificationCompat.CATEGORY_EVENT, "J", "(Le4/b;)V", "Lu1/f$b;", "K", "(Lu1/f$b;)V", "LC3/n;", "logger", "Lkotlin/Function0;", "", "messageGetter", "block", "M", "(LC3/n;Lt7/a;Lt7/a;)V", "l", "LC2/c;", "m", "Lm3/e;", "n", "Lm3/N;", "o", "Ljava/lang/String;", "q", "()Ljava/lang/String;", "notificationCancelledAction", "p", "r", "notificationCancelledExtra", "LS4/g;", "LG0/a;", "LS4/g;", "notificationSupportEmbryo", "a", "b", "c", DateTokenConverter.CONVERTER_KEY, "e", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class NotificationManager extends BaseNotificationManager {

    /* JADX INFO: renamed from: s */
    public static final AsyncLoggerDecorator f2465s = new AsyncLoggerDecorator(LoggerFactory.f756a.m1215b(Reflection.m34216b(NotificationManager.class)));

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public final LocaleSwitchAssistant3 localeSwitchAssistant;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public final Bus bus;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public final Threading threading;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public final String notificationCancelledAction;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    public final String notificationCancelledExtra;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    public final NotificationSupportEmbryo<ChannelInfo> notificationSupportEmbryo;

    /* JADX INFO: renamed from: G0.c$b */
    /* JADX INFO: compiled from: NotificationManager.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m34209d2 = {"LG0/c$b;", "LS4/e;", "<init>", "()V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class b extends NotificationId {

        /* JADX INFO: renamed from: b */
        public static final b f2472b = new b();

        public b() {
            super(2707);
        }
    }

    /* JADX INFO: renamed from: G0.c$c */
    /* JADX INFO: compiled from: NotificationManager.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m34209d2 = {"LG0/c$c;", "LS4/e;", "<init>", "()V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class c extends NotificationId {

        /* JADX INFO: renamed from: b */
        public static final c f2473b = new c();

        public c() {
            super(2305);
        }
    }

    /* JADX INFO: renamed from: G0.c$d */
    /* JADX INFO: compiled from: NotificationManager.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m34209d2 = {"LG0/c$d;", "LS4/e;", "<init>", "()V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class d extends NotificationId {

        /* JADX INFO: renamed from: b */
        public static final d f2474b = new d();

        public d() {
            super(2705);
        }
    }

    /* JADX INFO: renamed from: G0.c$e */
    /* JADX INFO: compiled from: NotificationManager.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m34209d2 = {"LG0/c$e;", "LS4/e;", "<init>", "()V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class e extends NotificationId {

        /* JADX INFO: renamed from: b */
        public static final e f2475b = new e();

        public e() {
            super(2706);
        }
    }

    /* JADX INFO: renamed from: G0.c$f */
    /* JADX INFO: compiled from: NotificationManager.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class f extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Logger2 f2476e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ InterfaceC10177a<String> f2477i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ InterfaceC10177a<Unit> f2478j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(Logger2 logger2, InterfaceC10177a<String> interfaceC10177a, InterfaceC10177a<Unit> interfaceC10177a2) {
            super(0);
            this.f2476e = logger2;
            this.f2477i = interfaceC10177a;
            this.f2478j = interfaceC10177a2;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            Logger2 logger2 = this.f2476e;
            InterfaceC10177a<String> interfaceC10177a = this.f2477i;
            try {
                this.f2478j.invoke();
            } catch (Throwable th) {
                logger2.error(interfaceC10177a.invoke(), th);
            }
        }
    }

    /* JADX INFO: renamed from: G0.c$g */
    /* JADX INFO: compiled from: NotificationManager.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class g extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ int f2480i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ boolean f2481j;

        /* JADX INFO: renamed from: G0.c$g$a */
        /* JADX INFO: compiled from: NotificationManager.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m34209d2 = {"<anonymous>", "", "invoke"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
        public static final class a extends Lambda implements InterfaceC10177a<String> {

            /* JADX INFO: renamed from: e */
            public static final a f2482e = new a();

            public a() {
                super(0);
            }

            @Override // p488t7.InterfaceC10177a
            public final String invoke() {
                return "The error occurred while toast preparing to show with ID";
            }
        }

        /* JADX INFO: renamed from: G0.c$g$b */
        /* JADX INFO: compiled from: NotificationManager.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements InterfaceC10177a<Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ int f2483e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ boolean f2484i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ Context f2485j;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(int i10, boolean z9, Context context) {
                super(0);
                this.f2483e = i10;
                this.f2484i = z9;
                this.f2485j = context;
            }

            @Override // p488t7.InterfaceC10177a
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f31232a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                NotificationManager.f2465s.info("Request 'show a toast' received, the string ID: " + this.f2483e + ", long length: " + this.f2484i);
                int i10 = this.f2483e;
                if (i10 != 0) {
                    Toast.makeText(this.f2485j, i10, this.f2484i ? 1 : 0).show();
                } else {
                    NotificationManager.f2465s.warn("Can't show a toast, the string ID equals to unknown");
                }
            }
        }

        /* JADX INFO: renamed from: G0.c$g$c */
        /* JADX INFO: compiled from: NotificationManager.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Landroid/content/Context;", "a", "()Landroid/content/Context;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class c extends Lambda implements InterfaceC10177a<Context> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ NotificationManager f2486e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(NotificationManager notificationManager) {
                super(0);
                this.f2486e = notificationManager;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Context invoke() {
                return this.f2486e.getLocalContext();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(int i10, boolean z9) {
            super(0);
            this.f2480i = i10;
            this.f2481j = z9;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            NotificationManager notificationManager = NotificationManager.this;
            NotificationManager.this.m3673M(NotificationManager.f2465s, a.f2482e, new b(this.f2480i, this.f2481j, (Context) notificationManager.m10790j(new c(notificationManager))));
        }
    }

    /* JADX INFO: renamed from: G0.c$h */
    /* JADX INFO: compiled from: NotificationManager.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class h extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ boolean f2488i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ CharSequence f2489j;

        /* JADX INFO: renamed from: G0.c$h$a */
        /* JADX INFO: compiled from: NotificationManager.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m34209d2 = {"<anonymous>", "", "invoke"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
        public static final class a extends Lambda implements InterfaceC10177a<String> {

            /* JADX INFO: renamed from: e */
            public static final a f2490e = new a();

            public a() {
                super(0);
            }

            @Override // p488t7.InterfaceC10177a
            public final String invoke() {
                return "The error occurred while toast preparing to show with text";
            }
        }

        /* JADX INFO: renamed from: G0.c$h$b */
        /* JADX INFO: compiled from: NotificationManager.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements InterfaceC10177a<Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ boolean f2491e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ CharSequence f2492i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ Context f2493j;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(boolean z9, CharSequence charSequence, Context context) {
                super(0);
                this.f2491e = z9;
                this.f2492i = charSequence;
                this.f2493j = context;
            }

            @Override // p488t7.InterfaceC10177a
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f31232a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                NotificationManager.f2465s.info("Request 'show a toast' received, long length: " + this.f2491e + ", text: [" + ((Object) this.f2492i) + "]");
                Toast.makeText(this.f2493j, this.f2492i, this.f2491e ? 1 : 0).show();
            }
        }

        /* JADX INFO: renamed from: G0.c$h$c */
        /* JADX INFO: compiled from: NotificationManager.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Landroid/content/Context;", "a", "()Landroid/content/Context;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class c extends Lambda implements InterfaceC10177a<Context> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ NotificationManager f2494e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(NotificationManager notificationManager) {
                super(0);
                this.f2494e = notificationManager;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Context invoke() {
                return this.f2494e.getLocalContext();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(boolean z9, CharSequence charSequence) {
            super(0);
            this.f2488i = z9;
            this.f2489j = charSequence;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            NotificationManager notificationManager = NotificationManager.this;
            NotificationManager.this.m3673M(NotificationManager.f2465s, a.f2490e, new b(this.f2488i, this.f2489j, (Context) notificationManager.m10790j(new c(notificationManager))));
        }
    }

    /* JADX INFO: renamed from: G0.c$i */
    /* JADX INFO: compiled from: NotificationManager.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class i extends FunctionReferenceImpl implements Function1<StorageChanged, Unit> {
        public i(Object obj) {
            super(1, obj, NotificationManager.class, "onStorageChanged", "onStorageChanged(Lcom/adguard/mobile/multikit/common/storage/StorageChanged;)V", 0);
        }

        /* JADX INFO: renamed from: b */
        public final void m3683b(StorageChanged p10) {
            Intrinsics3.m34267g(p10, "p0");
            ((NotificationManager) this.receiver).m3670J(p10);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(StorageChanged storageChanged) {
            m3683b(storageChanged);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: G0.c$j */
    /* JADX INFO: compiled from: NotificationManager.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class j extends FunctionReferenceImpl implements Function1<SystemLocaleChangeReceiver.SystemLocaleChangedEvent, Unit> {
        public j(Object obj) {
            super(1, obj, NotificationManager.class, "onSystemLocaleChangedEvent", "onSystemLocaleChangedEvent(Lcom/adguard/android/receiver/SystemLocaleChangeReceiver$SystemLocaleChangedEvent;)V", 0);
        }

        /* JADX INFO: renamed from: b */
        public final void m3684b(SystemLocaleChangeReceiver.SystemLocaleChangedEvent p10) {
            Intrinsics3.m34267g(p10, "p0");
            ((NotificationManager) this.receiver).m3671K(p10);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(SystemLocaleChangeReceiver.SystemLocaleChangedEvent systemLocaleChangedEvent) {
            m3684b(systemLocaleChangedEvent);
            return Unit.f31232a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NotificationManager(Context context, LocaleSwitchAssistant3 localeSwitchAssistant, Bus bus, Threader threader, Threading threading) {
        super(context, threader, threading);
        Intrinsics3.m34267g(context, "context");
        Intrinsics3.m34267g(localeSwitchAssistant, "localeSwitchAssistant");
        Intrinsics3.m34267g(bus, "bus");
        Intrinsics3.m34267g(threader, "threader");
        Intrinsics3.m34267g(threading, "threading");
        this.localeSwitchAssistant = localeSwitchAssistant;
        this.bus = bus;
        this.threading = threading;
        this.notificationCancelledAction = "com.adguard.android.manager.notification.NOTIFICATION_CANCELLED";
        this.notificationCancelledExtra = "notification_id_extra";
        this.notificationSupportEmbryo = new NotificationSupportEmbryo<>(ChannelInfo.values());
        m10798t();
    }

    /* JADX INFO: renamed from: P */
    public static /* synthetic */ void m3666P(NotificationManager notificationManager, int i10, boolean z9, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            z9 = false;
        }
        notificationManager.m3674N(i10, z9);
    }

    /* JADX INFO: renamed from: Q */
    public static /* synthetic */ void m3667Q(NotificationManager notificationManager, CharSequence charSequence, boolean z9, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z9 = false;
        }
        notificationManager.m3675O(charSequence, z9);
    }

    /* JADX INFO: renamed from: H */
    public final void m3668H() {
        Iterator it = Sets2.m28326i(d.f2474b, e.f2475b, c.f2473b).iterator();
        while (it.hasNext()) {
            m10791k((NotificationId) it.next());
        }
    }

    /* JADX INFO: renamed from: I */
    public final boolean m3669I() {
        return m10797s().areNotificationsEnabled();
    }

    /* JADX INFO: renamed from: J */
    public final void m3670J(StorageChanged event) {
        if (event.getStorageKey() == StorageKey2.LanguageCode) {
            m10803y(this.localeSwitchAssistant.m1093i(getLocalContext()));
            m10801w();
        }
    }

    /* JADX INFO: renamed from: K */
    public final void m3671K(SystemLocaleChangeReceiver.SystemLocaleChangedEvent event) {
        m10803y(this.localeSwitchAssistant.m1093i(getLocalContext()));
        m10801w();
    }

    /* JADX INFO: renamed from: L */
    public final boolean m3672L() {
        NotificationChannel notificationChannel = m10797s().getNotificationChannel(ChannelInfo.Protection.getId());
        return (notificationChannel == null || notificationChannel.getImportance() == 0) ? false : true;
    }

    /* JADX INFO: renamed from: M */
    public final void m3673M(Logger2 logger, InterfaceC10177a<String> messageGetter, InterfaceC10177a<Unit> block) {
        SerialWorkExecutor2.m34952a(this.threading.mo34953a(), new f(logger, messageGetter, block));
    }

    /* JADX INFO: renamed from: N */
    public final void m3674N(@StringRes int stringId, boolean longLength) {
        this.threading.getBackground().mo34931d(new g(stringId, longLength));
    }

    /* JADX INFO: renamed from: O */
    public final void m3675O(CharSequence text, boolean longLength) {
        Intrinsics3.m34267g(text, "text");
        this.threading.getBackground().mo34931d(new h(longLength, text));
    }

    @Override // p558S4.BaseNotificationManager
    /* JADX INFO: renamed from: h */
    public void mo3676h(NotificationBuilderPackager packager, ChannelInfo2 info) {
        int i10;
        Intrinsics3.m34267g(packager, "packager");
        Intrinsics3.m34267g(info, "info");
        if (packager.getSmallIcon() == 0) {
            if (info == ChannelInfo.Firewall) {
                i10 = C7989e.f27317B;
            } else {
                i10 = info == ChannelInfo.AppConflict ? C7989e.f27332E : C7989e.f27555z;
            }
            packager.m6850w(i10);
        }
        if (packager.getAndroidx.constraintlayout.core.motion.utils.TypedValues.Custom.S_COLOR java.lang.String().m1363a() == null) {
            if (info == ChannelInfo.AppConflict) {
                packager.getAndroidx.constraintlayout.core.motion.utils.TypedValues.Custom.S_COLOR java.lang.String().m29800g(C7986b.f27303x);
            } else {
                if (AndroidVersion.f36465a.m33751h()) {
                    return;
                }
                packager.getAndroidx.constraintlayout.core.motion.utils.TypedValues.Custom.S_COLOR java.lang.String().m29800g(C7986b.f27267A);
            }
        }
    }

    @Override // p558S4.BaseNotificationManager
    /* JADX INFO: renamed from: i */
    public void mo3677i() {
        m10803y(this.localeSwitchAssistant.m1093i(getLocalContext()));
        this.notificationSupportEmbryo.m10824b(m10797s());
        this.notificationSupportEmbryo.m10823a(getLocalContext(), m10797s());
    }

    @Override // p558S4.BaseNotificationManager
    /* JADX INFO: renamed from: q, reason: from getter */
    public String getNotificationCancelledAction() {
        return this.notificationCancelledAction;
    }

    @Override // p558S4.BaseNotificationManager
    /* JADX INFO: renamed from: r, reason: from getter */
    public String getNotificationCancelledExtra() {
        return this.notificationCancelledExtra;
    }

    @Override // p558S4.BaseNotificationManager
    /* JADX INFO: renamed from: z */
    public void mo3680z() {
        this.bus.mo35002b(Reflection.m34216b(StorageChanged.class), true, false, true, new i(this));
        this.bus.mo35002b(Reflection.m34216b(SystemLocaleChangeReceiver.SystemLocaleChangedEvent.class), true, false, true, new j(this));
        f2465s.info("Notification manager is initialized");
    }
}
