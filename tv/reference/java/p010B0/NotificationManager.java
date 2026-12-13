package p010B0;

import android.content.Context;
import android.widget.Toast;
import androidx.annotation.StringRes;
import androidx.core.app.NotificationCompat;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.util.Iterator;
import p016B6.InterfaceC0107a;
import p085J3.NotificationBuilderPackager;
import p155R1.LocaleSwitchAssistant2;
import p289e.C5307b;
import p289e.C5309d;
import p323h3.StorageChanged;
import p361l1.SystemLocaleChangeReceiver;
import p376m6.Unit;
import p382n2.AndroidVersion;
import p386n6.Sets2;
import p391o1.StorageKey2;
import p402p2.Bus;
import p402p2.SerialWorkExecutor2;
import p402p2.Threading;
import p444t4.Threader;
import p509F2.AsyncLoggerDecorator;
import p509F2.Logger2;
import p509F2.LoggerFactory;
import p512P3.BaseNotificationManager;
import p512P3.ChannelInfo2;
import p512P3.NotificationId;
import p512P3.NotificationSupportEmbryo;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.FunctionReferenceImpl;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;
import p522kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: B0.c, reason: use source file name */
/* JADX INFO: compiled from: NotificationManager.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\r\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 >2\u00020\u0001:\u0005DEFGHB/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0014¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u000eH\u0014¢\u0006\u0004\b\u0011\u0010\u0010J\u001f\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014H\u0014¢\u0006\u0004\b\u0016\u0010\u0017J!\u0010\u001c\u001a\u00020\u000e2\b\b\u0001\u0010\u0019\u001a\u00020\u00182\b\b\u0002\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b\u001c\u0010\u001dJ\u001f\u0010 \u001a\u00020\u000e2\u0006\u0010\u001f\u001a\u00020\u001e2\b\b\u0002\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b \u0010!J\r\u0010\"\u001a\u00020\u000e¢\u0006\u0004\b\"\u0010\u0010J\u0017\u0010%\u001a\u00020\u000e2\u0006\u0010$\u001a\u00020#H\u0002¢\u0006\u0004\b%\u0010&J\u0017\u0010(\u001a\u00020\u000e2\u0006\u0010$\u001a\u00020'H\u0002¢\u0006\u0004\b(\u0010)J3\u00100\u001a\u00020\u000e2\u0006\u0010+\u001a\u00020*2\f\u0010.\u001a\b\u0012\u0004\u0012\u00020-0,2\f\u0010/\u001a\b\u0012\u0004\u0012\u00020\u000e0,H\u0002¢\u0006\u0004\b0\u00101R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u00103R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u00105R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u00107R\u001a\u0010<\u001a\u00020-8\u0016X\u0096D¢\u0006\f\n\u0004\b8\u00109\u001a\u0004\b:\u0010;R\u001a\u0010?\u001a\u00020-8\u0016X\u0096D¢\u0006\f\n\u0004\b=\u00109\u001a\u0004\b>\u0010;R\u001a\u0010C\u001a\b\u0012\u0004\u0012\u00020A0@8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u0010B¨\u0006I"}, m19802d2 = {"LB0/c;", "LP3/b;", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "LR1/b;", "localeSwitchAssistant", "Lp2/e;", "bus", "Lt4/t;", "threader", "Lp2/M;", "threading", "<init>", "(Landroid/content/Context;LR1/b;Lp2/e;Lt4/t;Lp2/M;)V", "Lm6/E;", IntegerTokenConverter.CONVERTER_KEY, "()V", "z", "LJ3/a;", "packager", "LP3/c;", "info", "h", "(LJ3/a;LP3/c;)V", "", "stringId", "", "longLength", "L", "(IZ)V", "", "text", "M", "(Ljava/lang/CharSequence;Z)V", "H", "Lh3/b;", NotificationCompat.CATEGORY_EVENT, "I", "(Lh3/b;)V", "Ll1/f$b;", "J", "(Ll1/f$b;)V", "LF2/n;", "logger", "Lkotlin/Function0;", "", "messageGetter", "block", "K", "(LF2/n;LB6/a;LB6/a;)V", "l", "LR1/b;", "m", "Lp2/e;", "n", "Lp2/M;", "o", "Ljava/lang/String;", "q", "()Ljava/lang/String;", "notificationCancelledAction", "p", "r", "notificationCancelledExtra", "LP3/g;", "LB0/a;", "LP3/g;", "notificationSupportEmbryo", "a", "b", "c", DateTokenConverter.CONVERTER_KEY, "e", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class NotificationManager extends BaseNotificationManager {

    /* JADX INFO: renamed from: s */
    public static final AsyncLoggerDecorator f166s = new AsyncLoggerDecorator(LoggerFactory.f1319a.m1582b(Reflection.m19809b(NotificationManager.class)));

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public final LocaleSwitchAssistant2 localeSwitchAssistant;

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

    /* JADX INFO: renamed from: B0.c$b */
    /* JADX INFO: compiled from: NotificationManager.kt */
    @Metadata(m19801d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m19802d2 = {"LB0/c$b;", "LP3/e;", "<init>", "()V", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class b extends NotificationId {

        /* JADX INFO: renamed from: b */
        public static final b f173b = new b();

        public b() {
            super(2707);
        }
    }

    /* JADX INFO: renamed from: B0.c$c */
    /* JADX INFO: compiled from: NotificationManager.kt */
    @Metadata(m19801d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m19802d2 = {"LB0/c$c;", "LP3/e;", "<init>", "()V", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class c extends NotificationId {

        /* JADX INFO: renamed from: b */
        public static final c f174b = new c();

        public c() {
            super(2305);
        }
    }

    /* JADX INFO: renamed from: B0.c$d */
    /* JADX INFO: compiled from: NotificationManager.kt */
    @Metadata(m19801d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m19802d2 = {"LB0/c$d;", "LP3/e;", "<init>", "()V", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class d extends NotificationId {

        /* JADX INFO: renamed from: b */
        public static final d f175b = new d();

        public d() {
            super(2705);
        }
    }

    /* JADX INFO: renamed from: B0.c$e */
    /* JADX INFO: compiled from: NotificationManager.kt */
    @Metadata(m19801d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m19802d2 = {"LB0/c$e;", "LP3/e;", "<init>", "()V", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class e extends NotificationId {

        /* JADX INFO: renamed from: b */
        public static final e f176b = new e();

        public e() {
            super(2706);
        }
    }

    /* JADX INFO: renamed from: B0.c$f */
    /* JADX INFO: compiled from: NotificationManager.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class f extends Lambda implements InterfaceC0107a<Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Logger2 f177e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ InterfaceC0107a<String> f178i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ InterfaceC0107a<Unit> f179j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(Logger2 logger2, InterfaceC0107a<String> interfaceC0107a, InterfaceC0107a<Unit> interfaceC0107a2) {
            super(0);
            this.f177e = logger2;
            this.f178i = interfaceC0107a;
            this.f179j = interfaceC0107a2;
        }

        @Override // p016B6.InterfaceC0107a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            Logger2 logger2 = this.f177e;
            InterfaceC0107a<String> interfaceC0107a = this.f178i;
            try {
                this.f179j.invoke();
            } catch (Throwable th) {
                logger2.error(interfaceC0107a.invoke(), th);
            }
        }
    }

    /* JADX INFO: renamed from: B0.c$g */
    /* JADX INFO: compiled from: NotificationManager.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class g extends Lambda implements InterfaceC0107a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ int f181i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ boolean f182j;

        /* JADX INFO: renamed from: B0.c$g$a */
        /* JADX INFO: compiled from: NotificationManager.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m19802d2 = {"<anonymous>", "", "invoke"}, m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
        public static final class a extends Lambda implements InterfaceC0107a<String> {

            /* JADX INFO: renamed from: e */
            public static final a f183e = new a();

            public a() {
                super(0);
            }

            @Override // p016B6.InterfaceC0107a
            public final String invoke() {
                return "The error occurred while toast preparing to show with ID";
            }
        }

        /* JADX INFO: renamed from: B0.c$g$b */
        /* JADX INFO: compiled from: NotificationManager.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class b extends Lambda implements InterfaceC0107a<Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ int f184e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ boolean f185i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ Context f186j;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(int i9, boolean z9, Context context) {
                super(0);
                this.f184e = i9;
                this.f185i = z9;
                this.f186j = context;
            }

            @Override // p016B6.InterfaceC0107a
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f18551a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                NotificationManager.f166s.info("Request 'show a toast' received, the string ID: " + this.f184e + ", long length: " + this.f185i);
                int i9 = this.f184e;
                if (i9 != 0) {
                    Toast.makeText(this.f186j, i9, this.f185i ? 1 : 0).show();
                } else {
                    NotificationManager.f166s.warn("Can't show a toast, the string ID equals to unknown");
                }
            }
        }

        /* JADX INFO: renamed from: B0.c$g$c */
        /* JADX INFO: compiled from: NotificationManager.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Landroid/content/Context;", "a", "()Landroid/content/Context;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class c extends Lambda implements InterfaceC0107a<Context> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ NotificationManager f187e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(NotificationManager notificationManager) {
                super(0);
                this.f187e = notificationManager;
            }

            @Override // p016B6.InterfaceC0107a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Context invoke() {
                return this.f187e.getLocalContext();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(int i9, boolean z9) {
            super(0);
            this.f181i = i9;
            this.f182j = z9;
        }

        @Override // p016B6.InterfaceC0107a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            NotificationManager notificationManager = NotificationManager.this;
            NotificationManager.this.m236K(NotificationManager.f166s, a.f183e, new b(this.f181i, this.f182j, (Context) notificationManager.m5094j(new c(notificationManager))));
        }
    }

    /* JADX INFO: renamed from: B0.c$h */
    /* JADX INFO: compiled from: NotificationManager.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class h extends Lambda implements InterfaceC0107a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ boolean f189i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ CharSequence f190j;

        /* JADX INFO: renamed from: B0.c$h$a */
        /* JADX INFO: compiled from: NotificationManager.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m19802d2 = {"<anonymous>", "", "invoke"}, m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
        public static final class a extends Lambda implements InterfaceC0107a<String> {

            /* JADX INFO: renamed from: e */
            public static final a f191e = new a();

            public a() {
                super(0);
            }

            @Override // p016B6.InterfaceC0107a
            public final String invoke() {
                return "The error occurred while toast preparing to show with text";
            }
        }

        /* JADX INFO: renamed from: B0.c$h$b */
        /* JADX INFO: compiled from: NotificationManager.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class b extends Lambda implements InterfaceC0107a<Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ boolean f192e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ CharSequence f193i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ Context f194j;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(boolean z9, CharSequence charSequence, Context context) {
                super(0);
                this.f192e = z9;
                this.f193i = charSequence;
                this.f194j = context;
            }

            @Override // p016B6.InterfaceC0107a
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f18551a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                NotificationManager.f166s.info("Request 'show a toast' received, long length: " + this.f192e + ", text: [" + ((Object) this.f193i) + "]");
                Toast.makeText(this.f194j, this.f193i, this.f192e ? 1 : 0).show();
            }
        }

        /* JADX INFO: renamed from: B0.c$h$c */
        /* JADX INFO: compiled from: NotificationManager.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Landroid/content/Context;", "a", "()Landroid/content/Context;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class c extends Lambda implements InterfaceC0107a<Context> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ NotificationManager f195e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(NotificationManager notificationManager) {
                super(0);
                this.f195e = notificationManager;
            }

            @Override // p016B6.InterfaceC0107a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Context invoke() {
                return this.f195e.getLocalContext();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(boolean z9, CharSequence charSequence) {
            super(0);
            this.f189i = z9;
            this.f190j = charSequence;
        }

        @Override // p016B6.InterfaceC0107a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            NotificationManager notificationManager = NotificationManager.this;
            NotificationManager.this.m236K(NotificationManager.f166s, a.f191e, new b(this.f189i, this.f190j, (Context) notificationManager.m5094j(new c(notificationManager))));
        }
    }

    /* JADX INFO: renamed from: B0.c$i */
    /* JADX INFO: compiled from: NotificationManager.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public /* synthetic */ class i extends FunctionReferenceImpl implements Function1<StorageChanged, Unit> {
        public i(Object obj) {
            super(1, obj, NotificationManager.class, "onStorageChanged", "onStorageChanged(Lcom/adguard/mobile/multikit/common/storage/StorageChanged;)V", 0);
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(StorageChanged storageChanged) {
            m246t(storageChanged);
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: t */
        public final void m246t(StorageChanged p9) {
            Intrinsics.m19859f(p9, "p0");
            ((NotificationManager) this.receiver).m234I(p9);
        }
    }

    /* JADX INFO: renamed from: B0.c$j */
    /* JADX INFO: compiled from: NotificationManager.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public /* synthetic */ class j extends FunctionReferenceImpl implements Function1<SystemLocaleChangeReceiver.SystemLocaleChangedEvent, Unit> {
        public j(Object obj) {
            super(1, obj, NotificationManager.class, "onSystemLocaleChangedEvent", "onSystemLocaleChangedEvent(Lcom/adguard/android/receiver/SystemLocaleChangeReceiver$SystemLocaleChangedEvent;)V", 0);
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(SystemLocaleChangeReceiver.SystemLocaleChangedEvent systemLocaleChangedEvent) {
            m247t(systemLocaleChangedEvent);
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: t */
        public final void m247t(SystemLocaleChangeReceiver.SystemLocaleChangedEvent p9) {
            Intrinsics.m19859f(p9, "p0");
            ((NotificationManager) this.receiver).m235J(p9);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NotificationManager(Context context, LocaleSwitchAssistant2 localeSwitchAssistant, Bus bus, Threader threader, Threading threading) {
        super(context, threader, threading);
        Intrinsics.m19859f(context, "context");
        Intrinsics.m19859f(localeSwitchAssistant, "localeSwitchAssistant");
        Intrinsics.m19859f(bus, "bus");
        Intrinsics.m19859f(threader, "threader");
        Intrinsics.m19859f(threading, "threading");
        this.localeSwitchAssistant = localeSwitchAssistant;
        this.bus = bus;
        this.threading = threading;
        this.notificationCancelledAction = "com.adguard.android.manager.notification.NOTIFICATION_CANCELLED";
        this.notificationCancelledExtra = "notification_id_extra";
        this.notificationSupportEmbryo = new NotificationSupportEmbryo<>(ChannelInfo.values());
        m5102t();
    }

    /* JADX INFO: renamed from: N */
    public static /* synthetic */ void m231N(NotificationManager notificationManager, int i9, boolean z9, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z9 = false;
        }
        notificationManager.m237L(i9, z9);
    }

    /* JADX INFO: renamed from: O */
    public static /* synthetic */ void m232O(NotificationManager notificationManager, CharSequence charSequence, boolean z9, int i9, Object obj) {
        if ((i9 & 2) != 0) {
            z9 = false;
        }
        notificationManager.m238M(charSequence, z9);
    }

    /* JADX INFO: renamed from: H */
    public final void m233H() {
        Iterator it = Sets2.m22034i(d.f175b, e.f176b, c.f174b).iterator();
        while (it.hasNext()) {
            m5095k((NotificationId) it.next());
        }
    }

    /* JADX INFO: renamed from: I */
    public final void m234I(StorageChanged event) {
        if (event.getStorageKey() == StorageKey2.LanguageCode) {
            m5107y(this.localeSwitchAssistant.m5702g(getLocalContext()));
            m5105w();
        }
    }

    /* JADX INFO: renamed from: J */
    public final void m235J(SystemLocaleChangeReceiver.SystemLocaleChangedEvent event) {
        m5107y(this.localeSwitchAssistant.m5702g(getLocalContext()));
        m5105w();
    }

    /* JADX INFO: renamed from: K */
    public final void m236K(Logger2 logger, InterfaceC0107a<String> messageGetter, InterfaceC0107a<Unit> block) {
        SerialWorkExecutor2.m22971a(this.threading.mo22972a(), new f(logger, messageGetter, block));
    }

    /* JADX INFO: renamed from: L */
    public final void m237L(@StringRes int stringId, boolean longLength) {
        this.threading.getBackground().mo22949a(new g(stringId, longLength));
    }

    /* JADX INFO: renamed from: M */
    public final void m238M(CharSequence text, boolean longLength) {
        Intrinsics.m19859f(text, "text");
        this.threading.getBackground().mo22949a(new h(longLength, text));
    }

    @Override // p512P3.BaseNotificationManager
    /* JADX INFO: renamed from: h */
    public void mo239h(NotificationBuilderPackager packager, ChannelInfo2 info) {
        int i9;
        Intrinsics.m19859f(packager, "packager");
        Intrinsics.m19859f(info, "info");
        if (packager.getSmallIcon() == 0) {
            if (info == ChannelInfo.Firewall) {
                i9 = C5309d.f12210d;
            } else {
                i9 = info == ChannelInfo.AppConflict ? C5309d.f12213g : C5309d.f12208b;
            }
            packager.m2941w(i9);
        }
        if (packager.getAndroidx.constraintlayout.core.motion.utils.TypedValues.Custom.S_COLOR java.lang.String().m26196a() == null) {
            if (info == ChannelInfo.AppConflict) {
                packager.getAndroidx.constraintlayout.core.motion.utils.TypedValues.Custom.S_COLOR java.lang.String().m14500f(C5307b.f12197f);
            } else {
                if (AndroidVersion.f18740a.m21835h()) {
                    return;
                }
                packager.getAndroidx.constraintlayout.core.motion.utils.TypedValues.Custom.S_COLOR java.lang.String().m14500f(C5307b.f12198g);
            }
        }
    }

    @Override // p512P3.BaseNotificationManager
    /* JADX INFO: renamed from: i */
    public void mo240i() {
        m5107y(this.localeSwitchAssistant.m5702g(getLocalContext()));
        this.notificationSupportEmbryo.m5128b(m5101s());
        this.notificationSupportEmbryo.m5127a(getLocalContext(), m5101s());
    }

    @Override // p512P3.BaseNotificationManager
    /* JADX INFO: renamed from: q, reason: from getter */
    public String getNotificationCancelledAction() {
        return this.notificationCancelledAction;
    }

    @Override // p512P3.BaseNotificationManager
    /* JADX INFO: renamed from: r, reason: from getter */
    public String getNotificationCancelledExtra() {
        return this.notificationCancelledExtra;
    }

    @Override // p512P3.BaseNotificationManager
    /* JADX INFO: renamed from: z */
    public void mo243z() {
        this.bus.mo23021c(Reflection.m19809b(StorageChanged.class), true, false, true, new i(this));
        this.bus.mo23021c(Reflection.m19809b(SystemLocaleChangeReceiver.SystemLocaleChangedEvent.class), true, false, true, new j(this));
        f166s.info("Notification manager is initialized");
    }
}
