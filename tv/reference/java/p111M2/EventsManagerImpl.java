package p111M2;

import androidx.core.app.NotificationCompat;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.util.Map;
import p016B6.InterfaceC0107a;
import p120N2.ExperimentSource;
import p120N2.SessionStartResponse;
import p376m6.Unit;
import p402p2.SerialWorkExecutor;
import p402p2.Threading;
import p482x2.BaseDataModel;
import p509F2.Logger2;
import p509F2.LoggerFactory;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;
import p522kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: M2.t, reason: use source file name */
/* JADX INFO: compiled from: EventsManagerImpl.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\u0018\u0000 A2\u00020\u0001:\u0002\u00185BI\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\f\u001a\u00020\n\u0012\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r¢\u0006\u0004\b\u0010\u0010\u0011B3\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u0010\u0010\u0014J\u0017\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0019\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u001f\u0010 J\u0019\u0010#\u001a\u0004\u0018\u00010\"2\u0006\u0010!\u001a\u00020\u001eH\u0002¢\u0006\u0004\b#\u0010$J\u0017\u0010'\u001a\u00020\u00172\u0006\u0010&\u001a\u00020%H\u0002¢\u0006\u0004\b'\u0010(J#\u0010+\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u00152\b\u0010*\u001a\u0004\u0018\u00010)H\u0002¢\u0006\u0004\b+\u0010,J'\u0010.\u001a\u00020-2\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00152\n\b\u0002\u0010*\u001a\u0004\u0018\u00010)H\u0002¢\u0006\u0004\b.\u0010/J\u0013\u00101\u001a\u000200*\u00020\u000eH\u0002¢\u0006\u0004\b1\u00102R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u00103R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u00104R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u00106R\u0016\u0010\t\u001a\u0004\u0018\u00010\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u00108R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u0010:R\u0014\u0010\f\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u0010:R\u001a\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u0010=R\u0016\u0010@\u001a\u00020\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b>\u0010?¨\u0006B"}, m19802d2 = {"LM2/t;", "LM2/s;", "LM2/u;", "propertiesProvider", "LM2/r;", "dataSource", "LM2/w;", "sender", "LN2/d;", "experimentSource", "Lp2/K;", "processingThread", "senderThread", "Lx2/a;", "LM2/h;", "propertiesModel", "<init>", "(LM2/u;LM2/r;LM2/w;LN2/d;Lp2/K;Lp2/K;Lx2/a;)V", "Lp2/M;", "threading", "(LM2/u;LM2/r;LM2/w;Lp2/M;LN2/d;)V", "LM2/b;", NotificationCompat.CATEGORY_EVENT, "Lm6/E;", "b", "(LM2/b;)V", "a", "()V", "", "checkPermissions", "LM2/t$c;", "r", "(Z)LM2/t$c;", "request", "LN2/i;", "t", "(LM2/t$c;)LN2/i;", "LM2/i;", "type", "s", "(LM2/i;)V", "LM2/g;", "pageView", "q", "(LM2/b;LM2/g;)V", "LM2/c;", "o", "(LM2/b;LM2/g;)LM2/c;", "LM2/d;", "u", "(LM2/h;)LM2/d;", "LM2/u;", "LM2/r;", "c", "LM2/w;", DateTokenConverter.CONVERTER_KEY, "LN2/d;", "e", "Lp2/K;", "f", "g", "Lx2/a;", "h", "Z", "sessionStartRequested", IntegerTokenConverter.CONVERTER_KEY, "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class EventsManagerImpl implements EventsManager {

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: j */
    public static final Logger2 f3332j = LoggerFactory.f1319a.m1582b(Reflection.m19809b(EventsManager.class));

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final EventsPropertiesProvider propertiesProvider;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final EventsDataSource dataSource;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final EventsSender sender;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final ExperimentSource experimentSource;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final SerialWorkExecutor processingThread;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final SerialWorkExecutor senderThread;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public final BaseDataModel<EventPropertiesBundle> propertiesModel;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public boolean sessionStartRequested;

    /* JADX INFO: renamed from: M2.t$a */
    /* JADX INFO: compiled from: EventsManagerImpl.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"LM2/i;", "type", "Lm6/E;", "a", "(LM2/i;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class a extends Lambda implements Function1<EventPropertiesRecalculationType, Unit> {
        public a() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m4062a(EventPropertiesRecalculationType type) {
            Intrinsics.m19859f(type, "type");
            EventsManagerImpl.this.m4059s(type);
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(EventPropertiesRecalculationType eventPropertiesRecalculationType) {
            m4062a(eventPropertiesRecalculationType);
            return Unit.f18551a;
        }
    }

    /* JADX INFO: renamed from: M2.t$b, reason: from kotlin metadata */
    /* JADX INFO: compiled from: EventsManagerImpl.kt */
    @Metadata(m19801d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, m19802d2 = {"LM2/t$b;", "", "<init>", "()V", "LF2/n;", "LOG", "LF2/n;", "a", "()LF2/n;", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class Companion {
        public Companion() {
        }

        /* JADX INFO: renamed from: a */
        public final Logger2 m4063a() {
            return EventsManagerImpl.f3332j;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: M2.t$c */
    /* JADX INFO: compiled from: EventsManagerImpl.kt */
    @Metadata(m19801d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\b\u0002\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR#\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0012\u001a\u0004\b\u000b\u0010\u0013¨\u0006\u0014"}, m19802d2 = {"LM2/t$c;", "", "LN2/d;", "source", "", "", "tests", "LM2/c;", "eventInfo", "<init>", "(LN2/d;Ljava/util/Map;LM2/c;)V", "a", "LN2/d;", "b", "()LN2/d;", "Ljava/util/Map;", "c", "()Ljava/util/Map;", "LM2/c;", "()LM2/c;", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class c {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final ExperimentSource source;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public final Map<String, String> tests;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        public final EventInfo eventInfo;

        public c(ExperimentSource source, Map<String, String> tests, EventInfo eventInfo) {
            Intrinsics.m19859f(source, "source");
            Intrinsics.m19859f(tests, "tests");
            Intrinsics.m19859f(eventInfo, "eventInfo");
            this.source = source;
            this.tests = tests;
            this.eventInfo = eventInfo;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final EventInfo getEventInfo() {
            return this.eventInfo;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final ExperimentSource getSource() {
            return this.source;
        }

        /* JADX INFO: renamed from: c */
        public final Map<String, String> m4066c() {
            return this.tests;
        }
    }

    /* JADX INFO: renamed from: M2.t$d */
    /* JADX INFO: compiled from: EventsManagerImpl.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class d extends Lambda implements InterfaceC0107a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ EventInfo f3346i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(EventInfo eventInfo) {
            super(0);
            this.f3346i = eventInfo;
        }

        @Override // p016B6.InterfaceC0107a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            EventsManagerImpl.this.sender.mo4073a(this.f3346i);
        }
    }

    /* JADX INFO: renamed from: M2.t$e */
    /* JADX INFO: compiled from: EventsManagerImpl.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class e extends Lambda implements InterfaceC0107a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ EventEntity f3348i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(EventEntity eventEntity) {
            super(0);
            this.f3348i = eventEntity;
        }

        @Override // p016B6.InterfaceC0107a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            if (EventsManagerImpl.this.dataSource.mo4039h()) {
                EventsManagerImpl.this.m4057q(this.f3348i, null);
                return;
            }
            EventsManagerImpl.INSTANCE.m4063a().debug("Skip sending event with name=" + this.f3348i.getCh.qos.logback.core.joran.action.Action.NAME_ATTRIBUTE java.lang.String() + ", permission restricted by user");
        }
    }

    /* JADX INFO: renamed from: M2.t$f */
    /* JADX INFO: compiled from: EventsManagerImpl.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class f extends Lambda implements InterfaceC0107a<Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ EventPropertiesRecalculationType f3349e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ EventsManagerImpl f3350i;

        /* JADX INFO: renamed from: M2.t$f$a */
        /* JADX INFO: compiled from: EventsManagerImpl.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u00002\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m19802d2 = {"LM2/h;", "<anonymous parameter 0>", "a", "(LM2/h;)LM2/h;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<EventPropertiesBundle, EventPropertiesBundle> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ EventsManagerImpl f3351e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(EventsManagerImpl eventsManagerImpl) {
                super(1);
                this.f3351e = eventsManagerImpl;
            }

            @Override // p522kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final EventPropertiesBundle invoke(EventPropertiesBundle eventPropertiesBundle) {
                return this.f3351e.propertiesProvider.mo4069a();
            }
        }

        /* JADX INFO: renamed from: M2.t$f$b */
        /* JADX INFO: compiled from: EventsManagerImpl.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u00002\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m19802d2 = {"LM2/h;", "current", "a", "(LM2/h;)LM2/h;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<EventPropertiesBundle, EventPropertiesBundle> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ EventsManagerImpl f3352e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(EventsManagerImpl eventsManagerImpl) {
                super(1);
                this.f3352e = eventsManagerImpl;
            }

            @Override // p522kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final EventPropertiesBundle invoke(EventPropertiesBundle eventPropertiesBundle) {
                EventPropertiesBundle eventPropertiesBundleMo4070b;
                return (eventPropertiesBundle == null || (eventPropertiesBundleMo4070b = this.f3352e.propertiesProvider.mo4070b(eventPropertiesBundle)) == null) ? this.f3352e.propertiesProvider.mo4069a() : eventPropertiesBundleMo4070b;
            }
        }

        /* JADX INFO: renamed from: M2.t$f$c */
        /* JADX INFO: compiled from: EventsManagerImpl.kt */
        @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
        public /* synthetic */ class c {

            /* JADX INFO: renamed from: a */
            public static final /* synthetic */ int[] f3353a;

            static {
                int[] iArr = new int[EventPropertiesRecalculationType.values().length];
                try {
                    iArr[EventPropertiesRecalculationType.Init.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[EventPropertiesRecalculationType.Dynamic.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[EventPropertiesRecalculationType.Licensing.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[EventPropertiesRecalculationType.Storage.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                f3353a = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(EventPropertiesRecalculationType eventPropertiesRecalculationType, EventsManagerImpl eventsManagerImpl) {
            super(0);
            this.f3349e = eventPropertiesRecalculationType;
            this.f3350i = eventsManagerImpl;
        }

        @Override // p016B6.InterfaceC0107a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            int i9 = c.f3353a[this.f3349e.ordinal()];
            if (i9 == 1) {
                this.f3350i.propertiesModel.m25731g(new a(this.f3350i)).m25742a();
            } else if (i9 == 2 || i9 == 3 || i9 == 4) {
                this.f3350i.propertiesModel.m25731g(new b(this.f3350i)).m25742a();
            }
        }
    }

    /* JADX INFO: renamed from: M2.t$g */
    /* JADX INFO: compiled from: EventsManagerImpl.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class g extends Lambda implements InterfaceC0107a<Unit> {

        /* JADX INFO: renamed from: M2.t$g$a */
        /* JADX INFO: compiled from: EventsManagerImpl.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC0107a<Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ EventsManagerImpl f3355e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ c f3356i;

            /* JADX INFO: renamed from: M2.t$g$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: EventsManagerImpl.kt */
            @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
            public static final class C7699a extends Lambda implements InterfaceC0107a<Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ c f3357e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ SessionStartResponse f3358i;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C7699a(c cVar, SessionStartResponse sessionStartResponse) {
                    super(0);
                    this.f3357e = cVar;
                    this.f3358i = sessionStartResponse;
                }

                @Override // p016B6.InterfaceC0107a
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.f18551a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    this.f3357e.getSource().mo4513b(this.f3358i);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(EventsManagerImpl eventsManagerImpl, c cVar) {
                super(0);
                this.f3355e = eventsManagerImpl;
                this.f3356i = cVar;
            }

            @Override // p016B6.InterfaceC0107a
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f18551a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                SessionStartResponse sessionStartResponseM4060t = this.f3355e.m4060t(this.f3356i);
                if (sessionStartResponseM4060t == null) {
                    return;
                }
                this.f3355e.processingThread.mo22949a(new C7699a(this.f3356i, sessionStartResponseM4060t));
            }
        }

        public g() {
            super(0);
        }

        @Override // p016B6.InterfaceC0107a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            c cVarM4058r = EventsManagerImpl.this.m4058r(true);
            if (cVarM4058r == null) {
                return;
            }
            EventsManagerImpl.this.senderThread.mo22949a(new a(EventsManagerImpl.this, cVarM4058r));
        }
    }

    public EventsManagerImpl(EventsPropertiesProvider eventsPropertiesProvider, EventsDataSource eventsDataSource, EventsSender eventsSender, ExperimentSource experimentSource, SerialWorkExecutor serialWorkExecutor, SerialWorkExecutor serialWorkExecutor2, BaseDataModel<EventPropertiesBundle> baseDataModel) {
        this.propertiesProvider = eventsPropertiesProvider;
        this.dataSource = eventsDataSource;
        this.sender = eventsSender;
        this.experimentSource = experimentSource;
        this.processingThread = serialWorkExecutor;
        this.senderThread = serialWorkExecutor2;
        this.propertiesModel = baseDataModel;
        eventsPropertiesProvider.mo4071c(new a());
        m4059s(EventPropertiesRecalculationType.Init);
    }

    /* JADX INFO: renamed from: p */
    public static /* synthetic */ EventInfo m4055p(EventsManagerImpl eventsManagerImpl, EventEntity eventEntity, EventPageView eventPageView, int i9, Object obj) {
        if ((i9 & 1) != 0) {
            eventEntity = null;
        }
        if ((i9 & 2) != 0) {
            eventPageView = null;
        }
        return eventsManagerImpl.m4056o(eventEntity, eventPageView);
    }

    @Override // p111M2.EventsManager
    /* JADX INFO: renamed from: a */
    public void mo4041a() {
        this.processingThread.mo22949a(new g());
    }

    @Override // p111M2.EventsManager
    /* JADX INFO: renamed from: b */
    public void mo4042b(EventEntity event) {
        Intrinsics.m19859f(event, "event");
        this.processingThread.mo22949a(new e(event));
    }

    /* JADX INFO: renamed from: o */
    public final EventInfo m4056o(EventEntity event, EventPageView pageView) {
        EventPropertiesBundle eventPropertiesBundle = this.propertiesModel.get();
        return new EventInfo(this.dataSource.mo4037f(), this.dataSource.getAppType(), this.dataSource.getVersion(), this.dataSource.mo4038g(), pageView, event, eventPropertiesBundle != null ? m4061u(eventPropertiesBundle) : null);
    }

    /* JADX INFO: renamed from: q */
    public final void m4057q(EventEntity event, EventPageView pageView) {
        this.senderThread.mo22949a(new d(m4056o(event, pageView)));
    }

    /* JADX INFO: renamed from: r */
    public final c m4058r(boolean checkPermissions) {
        ExperimentSource experimentSource = this.experimentSource;
        if (experimentSource == null) {
            return null;
        }
        if (this.sessionStartRequested) {
            f3332j.debug("Session-start already requested in this process, skipping experiment resolution");
            return null;
        }
        if (checkPermissions && !this.dataSource.mo4039h()) {
            f3332j.debug("Telemetry disabled, skipping experiment resolution");
            return null;
        }
        this.sessionStartRequested = true;
        Map<String, String> mapMo4514c = experimentSource.mo4514c();
        f3332j.info("Requesting experiment resolution: " + mapMo4514c + " (count=" + mapMo4514c.size() + ")");
        return new c(experimentSource, mapMo4514c, m4055p(this, null, null, 3, null));
    }

    /* JADX INFO: renamed from: s */
    public final void m4059s(EventPropertiesRecalculationType type) {
        this.processingThread.mo22949a(new f(type, this));
    }

    /* JADX INFO: renamed from: t */
    public final SessionStartResponse m4060t(c request) {
        try {
            SessionStartResponse sessionStartResponseMo4074b = this.sender.mo4074b(request.getEventInfo(), request.m4066c());
            f3332j.info("Session-start response: " + sessionStartResponseMo4074b.m4535a().size() + " version(s)");
            return sessionStartResponseMo4074b;
        } catch (Throwable th) {
            f3332j.error("Session-start request failed, using defaults", th);
            return null;
        }
    }

    /* JADX INFO: renamed from: u */
    public final EventInfoProperties m4061u(EventPropertiesBundle eventPropertiesBundle) {
        String strMo4034a = this.dataSource.mo4034a();
        String strMo4035b = this.dataSource.mo4035b();
        Boolean loggedIn = eventPropertiesBundle.getLoggedIn();
        EventLicenseStatus licenseStatus = eventPropertiesBundle.getLicenseStatus();
        EventSubscriptionDuration subscriptionDuration = eventPropertiesBundle.getSubscriptionDuration();
        EventTheme eventThemeMo4036e = this.dataSource.mo4036e();
        EventAppExclusions appExclusions = eventPropertiesBundle.getAppExclusions();
        EventWebsiteExclusions websiteExclusions = eventPropertiesBundle.getWebsiteExclusions();
        EventKillSwitch killSwitch = eventPropertiesBundle.getKillSwitch();
        EventRetentionCohort retentionCohort = eventPropertiesBundle.getRetentionCohort();
        String operatingMode = eventPropertiesBundle.getOperatingMode();
        ExperimentSource experimentSource = this.experimentSource;
        String strMo4512a = experimentSource != null ? experimentSource.mo4512a(1) : null;
        ExperimentSource experimentSource2 = this.experimentSource;
        String strMo4512a2 = experimentSource2 != null ? experimentSource2.mo4512a(2) : null;
        ExperimentSource experimentSource3 = this.experimentSource;
        return new EventInfoProperties(strMo4034a, strMo4035b, loggedIn, licenseStatus, subscriptionDuration, eventThemeMo4036e, appExclusions, websiteExclusions, killSwitch, retentionCohort, operatingMode, strMo4512a, strMo4512a2, experimentSource3 != null ? experimentSource3.mo4512a(3) : null);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public EventsManagerImpl(EventsPropertiesProvider propertiesProvider, EventsDataSource dataSource, EventsSender sender, Threading threading, ExperimentSource experimentSource) {
        this(propertiesProvider, dataSource, sender, experimentSource, threading.mo22973b("events-manager"), threading.mo22973b("events-sender"), new BaseDataModel("event-properties", threading.mo22973b("data-model-calculate-event-properties")));
        Intrinsics.m19859f(propertiesProvider, "propertiesProvider");
        Intrinsics.m19859f(dataSource, "dataSource");
        Intrinsics.m19859f(sender, "sender");
        Intrinsics.m19859f(threading, "threading");
    }
}
