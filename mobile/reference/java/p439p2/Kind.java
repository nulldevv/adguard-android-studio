package p439p2;

import android.content.Context;
import android.net.Uri;
import androidx.annotation.StringRes;
import androidx.core.app.NotificationCompat;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.util.List;
import p315e.C7996l;
import p323e7.Unit;
import p334f7.Collections4;
import p407m3.Bus;
import p440p3.Subscription2;
import p448q0.LogDataManager;
import p488t7.InterfaceC10191o;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Reflection;
import p568kotlin.reflect.KClass;

/* JADX INFO: renamed from: p2.b, reason: use source file name */
/* JADX INFO: compiled from: Kind.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0012\u0019BY\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0004\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0001\u0010\b\u001a\u00020\u0006\u0012\b\b\u0001\u0010\t\u001a\u00020\u0006\u0012\b\b\u0001\u0010\n\u001a\u00020\u0006\u0012\b\b\u0001\u0010\u000b\u001a\u00020\u0006\u0012\b\b\u0001\u0010\f\u001a\u00020\u0006¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000fH&¢\u0006\u0004\b\u0012\u0010\u0013J'\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u0016H&¢\u0006\u0004\b\u0019\u0010\u001aJU\u0010#\u001a\b\u0012\u0004\u0012\u00020\"0!2\u0006\u0010\u001c\u001a\u00020\u001b2\u0012\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00180\u001d2\"\u0010 \u001a\u001e\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u0011\u0012\u0006\u0012\u0004\u0018\u00010\u0016\u0012\u0004\u0012\u00020\u00180\u001fH&¢\u0006\u0004\b#\u0010$R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010%\u001a\u0004\b&\u0010'R\u001b\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010(\u001a\u0004\b)\u0010*R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.R\u0017\u0010\b\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b&\u0010,\u001a\u0004\b/\u0010.R\u0017\u0010\t\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b0\u0010,\u001a\u0004\b1\u0010.R\u0017\u0010\n\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b-\u0010,\u001a\u0004\b+\u0010.R\u0017\u0010\u000b\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b)\u0010,\u001a\u0004\b2\u0010.R\u0017\u0010\f\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b1\u0010,\u001a\u0004\b0\u0010.\u0082\u0001\u000234¨\u00065"}, m34209d2 = {"Lp2/b;", "", "", "disablesSourceView", "Lkotlin/reflect/KClass;", "resultEventClass", "", "progressMessageRes", "shareTitleRes", "shareErrorRes", "actionRes", "successRes", "failureRes", "<init>", "(ZLkotlin/reflect/KClass;IIIIII)V", "Lq0/a;", "manager", "", "a", "(Lq0/a;)Ljava/lang/String;", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "Landroid/net/Uri;", "uri", "Le7/E;", "b", "(Lq0/a;Landroid/content/Context;Landroid/net/Uri;)V", "Lm3/e;", "bus", "Lkotlin/Function1;", "onProgress", "Lkotlin/Function3;", "onResult", "", "Lp3/a;", "k", "(Lm3/e;Lkotlin/jvm/functions/Function1;Lt7/o;)Ljava/util/List;", "Z", DateTokenConverter.CONVERTER_KEY, "()Z", "Lkotlin/reflect/KClass;", "g", "()Lkotlin/reflect/KClass;", "c", "I", "f", "()I", IntegerTokenConverter.CONVERTER_KEY, "e", "h", "j", "Lp2/b$a;", "Lp2/b$b;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public abstract class Kind {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final boolean disablesSourceView;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final KClass<?> resultEventClass;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final int progressMessageRes;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final int shareTitleRes;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final int shareErrorRes;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final int actionRes;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public final int successRes;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public final int failureRes;

    /* JADX INFO: renamed from: p2.b$a */
    /* JADX INFO: compiled from: Kind.kt */
    @Metadata(m34208d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0000\n\u0002\b\u0004\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ'\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJU\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u00182\u0006\u0010\u0011\u001a\u00020\u00102\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\r0\u00122\"\u0010\u0017\u001a\u001e\u0012\u0004\u0012\u00020\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0012\u0004\u0012\u00020\r0\u0015H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001e\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u001a\u0010\"\u001a\u00020\u00162\b\u0010!\u001a\u0004\u0018\u00010 HÖ\u0003¢\u0006\u0004\b\"\u0010#¨\u0006$"}, m34209d2 = {"Lp2/b$a;", "Lp2/b;", "<init>", "()V", "Lq0/a;", "manager", "", "a", "(Lq0/a;)Ljava/lang/String;", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "Landroid/net/Uri;", "uri", "Le7/E;", "b", "(Lq0/a;Landroid/content/Context;Landroid/net/Uri;)V", "Lm3/e;", "bus", "Lkotlin/Function1;", "", "onProgress", "Lkotlin/Function3;", "", "onResult", "", "Lp3/a;", "k", "(Lm3/e;Lkotlin/jvm/functions/Function1;Lt7/o;)Ljava/util/List;", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final /* data */ class a extends Kind {

        /* JADX INFO: renamed from: i */
        public static final a f39117i = new a();

        /* JADX INFO: renamed from: p2.b$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Kind.kt */
        @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lq0/a$f;", NotificationCompat.CATEGORY_EVENT, "Le7/E;", "a", "(Lq0/a$f;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class C11673a extends Lambda implements Function1<LogDataManager.f, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ Function1<Integer, Unit> f39118e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public C11673a(Function1<? super Integer, Unit> function1) {
                super(1);
                this.f39118e = function1;
            }

            /* JADX INFO: renamed from: a */
            public final void m37239a(LogDataManager.f event) {
                Intrinsics3.m34267g(event, "event");
                this.f39118e.invoke(Integer.valueOf(event.getPercentage()));
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(LogDataManager.f fVar) {
                m37239a(fVar);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: p2.b$a$b */
        /* JADX INFO: compiled from: Kind.kt */
        @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lq0/a$e;", NotificationCompat.CATEGORY_EVENT, "Le7/E;", "a", "(Lq0/a$e;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<LogDataManager.e, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ InterfaceC10191o<Boolean, String, Uri, Unit> f39119e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ Bus f39120i;

            /* JADX INFO: renamed from: p2.b$a$b$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: Kind.kt */
            @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
            public /* synthetic */ class C11674a {

                /* JADX INFO: renamed from: a */
                public static final /* synthetic */ int[] f39121a;

                static {
                    int[] iArr = new int[LogDataManager.e.values().length];
                    try {
                        iArr[LogDataManager.e.Success.ordinal()] = 1;
                    } catch (NoSuchFieldError unused) {
                    }
                    try {
                        iArr[LogDataManager.e.Fail.ordinal()] = 2;
                    } catch (NoSuchFieldError unused2) {
                    }
                    try {
                        iArr[LogDataManager.e.Final.ordinal()] = 3;
                    } catch (NoSuchFieldError unused3) {
                    }
                    f39121a = iArr;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public b(InterfaceC10191o<? super Boolean, ? super String, ? super Uri, Unit> interfaceC10191o, Bus bus) {
                super(1);
                this.f39119e = interfaceC10191o;
                this.f39120i = bus;
            }

            /* JADX INFO: renamed from: a */
            public final void m37240a(LogDataManager.e event) {
                Intrinsics3.m34267g(event, "event");
                int i10 = C11674a.f39121a[event.ordinal()];
                if (i10 == 1) {
                    this.f39119e.invoke(Boolean.TRUE, event.getDatabasePath(), event.getUri());
                } else if (i10 == 2) {
                    this.f39119e.invoke(Boolean.FALSE, null, null);
                } else {
                    if (i10 != 3) {
                        return;
                    }
                    this.f39120i.mo35004d(a.f39117i.m37234g());
                }
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(LogDataManager.e eVar) {
                m37240a(eVar);
                return Unit.f31232a;
            }
        }

        public a() {
            super(false, Reflection.m34216b(LogDataManager.e.class), C7996l.f29076Mo, C7996l.f29118No, C7996l.f29160Oo, C7996l.f28992Ko, C7996l.f29202Po, C7996l.f29034Lo, null);
        }

        @Override // p439p2.Kind
        /* JADX INFO: renamed from: a */
        public String mo37228a(LogDataManager manager) {
            Intrinsics3.m34267g(manager, "manager");
            return "adguard_db_" + System.currentTimeMillis() + ".zip";
        }

        @Override // p439p2.Kind
        /* JADX INFO: renamed from: b */
        public void mo37229b(LogDataManager manager, Context context, Uri uri) {
            Intrinsics3.m34267g(manager, "manager");
            Intrinsics3.m34267g(context, "context");
            Intrinsics3.m34267g(uri, "uri");
            manager.m37342k(context, uri);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof a);
        }

        public int hashCode() {
            return 1687059263;
        }

        @Override // p439p2.Kind
        /* JADX INFO: renamed from: k */
        public List<Subscription2> mo37238k(Bus bus, Function1<? super Integer, Unit> onProgress, InterfaceC10191o<? super Boolean, ? super String, ? super Uri, Unit> onResult) {
            Intrinsics3.m34267g(bus, "bus");
            Intrinsics3.m34267g(onProgress, "onProgress");
            Intrinsics3.m34267g(onResult, "onResult");
            return Collections4.m28627p(bus.mo35002b(Reflection.m34216b(LogDataManager.f.class), true, true, true, new C11673a(onProgress)), bus.mo35002b(Reflection.m34216b(LogDataManager.e.class), true, true, true, new b(onResult, bus)));
        }

        public String toString() {
            return "Database";
        }
    }

    /* JADX INFO: renamed from: p2.b$b */
    /* JADX INFO: compiled from: Kind.kt */
    @Metadata(m34208d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0000\n\u0002\b\u0004\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ'\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJU\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u00182\u0006\u0010\u0011\u001a\u00020\u00102\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\r0\u00122\"\u0010\u0017\u001a\u001e\u0012\u0004\u0012\u00020\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0012\u0004\u0012\u00020\r0\u0015H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001e\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u001a\u0010\"\u001a\u00020\u00162\b\u0010!\u001a\u0004\u0018\u00010 HÖ\u0003¢\u0006\u0004\b\"\u0010#¨\u0006$"}, m34209d2 = {"Lp2/b$b;", "Lp2/b;", "<init>", "()V", "Lq0/a;", "manager", "", "a", "(Lq0/a;)Ljava/lang/String;", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "Landroid/net/Uri;", "uri", "Le7/E;", "b", "(Lq0/a;Landroid/content/Context;Landroid/net/Uri;)V", "Lm3/e;", "bus", "Lkotlin/Function1;", "", "onProgress", "Lkotlin/Function3;", "", "onResult", "", "Lp3/a;", "k", "(Lm3/e;Lkotlin/jvm/functions/Function1;Lt7/o;)Ljava/util/List;", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final /* data */ class b extends Kind {

        /* JADX INFO: renamed from: i */
        public static final b f39122i = new b();

        /* JADX INFO: renamed from: p2.b$b$a */
        /* JADX INFO: compiled from: Kind.kt */
        @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lq0/a$j;", NotificationCompat.CATEGORY_EVENT, "Le7/E;", "a", "(Lq0/a$j;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<LogDataManager.j, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ Function1<Integer, Unit> f39123e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public a(Function1<? super Integer, Unit> function1) {
                super(1);
                this.f39123e = function1;
            }

            /* JADX INFO: renamed from: a */
            public final void m37241a(LogDataManager.j event) {
                Intrinsics3.m34267g(event, "event");
                this.f39123e.invoke(Integer.valueOf(event.getPercentage()));
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(LogDataManager.j jVar) {
                m37241a(jVar);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: p2.b$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Kind.kt */
        @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lq0/a$i;", NotificationCompat.CATEGORY_EVENT, "Le7/E;", "a", "(Lq0/a$i;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class C11675b extends Lambda implements Function1<LogDataManager.i, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ InterfaceC10191o<Boolean, String, Uri, Unit> f39124e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ Bus f39125i;

            /* JADX INFO: renamed from: p2.b$b$b$a */
            /* JADX INFO: compiled from: Kind.kt */
            @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
            public /* synthetic */ class a {

                /* JADX INFO: renamed from: a */
                public static final /* synthetic */ int[] f39126a;

                static {
                    int[] iArr = new int[LogDataManager.i.values().length];
                    try {
                        iArr[LogDataManager.i.Success.ordinal()] = 1;
                    } catch (NoSuchFieldError unused) {
                    }
                    try {
                        iArr[LogDataManager.i.Fail.ordinal()] = 2;
                    } catch (NoSuchFieldError unused2) {
                    }
                    try {
                        iArr[LogDataManager.i.Final.ordinal()] = 3;
                    } catch (NoSuchFieldError unused3) {
                    }
                    f39126a = iArr;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public C11675b(InterfaceC10191o<? super Boolean, ? super String, ? super Uri, Unit> interfaceC10191o, Bus bus) {
                super(1);
                this.f39124e = interfaceC10191o;
                this.f39125i = bus;
            }

            /* JADX INFO: renamed from: a */
            public final void m37242a(LogDataManager.i event) {
                Intrinsics3.m34267g(event, "event");
                int i10 = a.f39126a[event.ordinal()];
                if (i10 == 1) {
                    this.f39124e.invoke(Boolean.TRUE, event.getLogsPath(), event.getUri());
                } else if (i10 == 2) {
                    this.f39124e.invoke(Boolean.FALSE, null, null);
                } else {
                    if (i10 != 3) {
                        return;
                    }
                    this.f39125i.mo35004d(b.f39122i.m37234g());
                }
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(LogDataManager.i iVar) {
                m37242a(iVar);
                return Unit.f31232a;
            }
        }

        public b() {
            super(true, Reflection.m34216b(LogDataManager.i.class), C7996l.f30001ih, C7996l.f30043jh, C7996l.f30086kh, C7996l.f29915gh, C7996l.f30129lh, C7996l.f29958hh, null);
        }

        @Override // p439p2.Kind
        /* JADX INFO: renamed from: a */
        public String mo37228a(LogDataManager manager) {
            Intrinsics3.m34267g(manager, "manager");
            return manager.m37345o();
        }

        @Override // p439p2.Kind
        /* JADX INFO: renamed from: b */
        public void mo37229b(LogDataManager manager, Context context, Uri uri) {
            Intrinsics3.m34267g(manager, "manager");
            Intrinsics3.m34267g(context, "context");
            Intrinsics3.m34267g(uri, "uri");
            LogDataManager.m37337m(manager, context, uri, null, 4, null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof b);
        }

        public int hashCode() {
            return 62632307;
        }

        @Override // p439p2.Kind
        /* JADX INFO: renamed from: k */
        public List<Subscription2> mo37238k(Bus bus, Function1<? super Integer, Unit> onProgress, InterfaceC10191o<? super Boolean, ? super String, ? super Uri, Unit> onResult) {
            Intrinsics3.m34267g(bus, "bus");
            Intrinsics3.m34267g(onProgress, "onProgress");
            Intrinsics3.m34267g(onResult, "onResult");
            return Collections4.m28627p(bus.mo35002b(Reflection.m34216b(LogDataManager.j.class), true, true, true, new a(onProgress)), bus.mo35002b(Reflection.m34216b(LogDataManager.i.class), true, true, true, new C11675b(onResult, bus)));
        }

        public String toString() {
            return "Logs";
        }
    }

    public /* synthetic */ Kind(boolean z9, KClass kClass, int i10, int i11, int i12, int i13, int i14, int i15, DefaultConstructorMarker defaultConstructorMarker) {
        this(z9, kClass, i10, i11, i12, i13, i14, i15);
    }

    /* JADX INFO: renamed from: a */
    public abstract String mo37228a(LogDataManager manager);

    /* JADX INFO: renamed from: b */
    public abstract void mo37229b(LogDataManager manager, Context context, Uri uri);

    /* JADX INFO: renamed from: c, reason: from getter */
    public final int getActionRes() {
        return this.actionRes;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final boolean getDisablesSourceView() {
        return this.disablesSourceView;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final int getFailureRes() {
        return this.failureRes;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final int getProgressMessageRes() {
        return this.progressMessageRes;
    }

    /* JADX INFO: renamed from: g */
    public final KClass<?> m37234g() {
        return this.resultEventClass;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final int getShareErrorRes() {
        return this.shareErrorRes;
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final int getShareTitleRes() {
        return this.shareTitleRes;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final int getSuccessRes() {
        return this.successRes;
    }

    /* JADX INFO: renamed from: k */
    public abstract List<Subscription2> mo37238k(Bus bus, Function1<? super Integer, Unit> onProgress, InterfaceC10191o<? super Boolean, ? super String, ? super Uri, Unit> onResult);

    public Kind(boolean z9, KClass<?> kClass, @StringRes int i10, @StringRes int i11, @StringRes int i12, @StringRes int i13, @StringRes int i14, @StringRes int i15) {
        this.disablesSourceView = z9;
        this.resultEventClass = kClass;
        this.progressMessageRes = i10;
        this.shareTitleRes = i11;
        this.shareErrorRes = i12;
        this.actionRes = i13;
        this.successRes = i14;
        this.failureRes = i15;
    }
}
