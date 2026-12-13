package p094J3;

import androidx.core.app.NotificationCompat;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.util.Map;
import kotlin.Logger2;
import kotlin.LoggerFactory;
import p104K3.ExperimentSource;
import p104K3.SessionStartResponse;
import p323e7.Unit;
import p407m3.SerialWorkExecutor;
import p407m3.Threading;
import p488t7.InterfaceC10177a;
import p495u3.BaseDataModel;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: J3.u, reason: use source file name */
/* JADX INFO: compiled from: EventsManagerImpl.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\u0018\u0000 B2\u00020\u0001:\u0002\u0018\u001cBI\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\f\u001a\u00020\n\u0012\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r¢\u0006\u0004\b\u0010\u0010\u0011B3\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u0010\u0010\u0014J\u0017\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001c\u001a\u00020\u00172\u0006\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u0019\u0010#\u001a\u0004\u0018\u00010\"2\u0006\u0010!\u001a\u00020 H\u0002¢\u0006\u0004\b#\u0010$J\u0019\u0010'\u001a\u0004\u0018\u00010&2\u0006\u0010%\u001a\u00020\"H\u0002¢\u0006\u0004\b'\u0010(J\u0017\u0010+\u001a\u00020\u00172\u0006\u0010*\u001a\u00020)H\u0002¢\u0006\u0004\b+\u0010,J#\u0010-\u001a\u00020\u00172\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0002¢\u0006\u0004\b-\u0010.J'\u00100\u001a\u00020/2\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0002¢\u0006\u0004\b0\u00101J\u0013\u00103\u001a\u000202*\u00020\u000eH\u0002¢\u0006\u0004\b3\u00104R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u00105R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u00106R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u00107R\u0016\u0010\t\u001a\u0004\u0018\u00010\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u00109R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u0010;R\u0014\u0010\f\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u0010;R\u001a\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u0010>R\u0016\u0010A\u001a\u00020 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b?\u0010@¨\u0006C"}, m34209d2 = {"LJ3/u;", "LJ3/t;", "LJ3/v;", "propertiesProvider", "LJ3/s;", "dataSource", "LJ3/x;", "sender", "LK3/d;", "experimentSource", "Lm3/L;", "processingThread", "senderThread", "Lu3/a;", "LJ3/i;", "propertiesModel", "<init>", "(LJ3/v;LJ3/s;LJ3/x;LK3/d;Lm3/L;Lm3/L;Lu3/a;)V", "Lm3/N;", "threading", "(LJ3/v;LJ3/s;LJ3/x;Lm3/N;LK3/d;)V", "LJ3/h;", "pageView", "Le7/E;", "b", "(LJ3/h;)V", "LJ3/b;", NotificationCompat.CATEGORY_EVENT, "c", "(LJ3/b;)V", "a", "()V", "", "checkPermissions", "LJ3/u$c;", "s", "(Z)LJ3/u$c;", "request", "LK3/i;", "u", "(LJ3/u$c;)LK3/i;", "LJ3/j;", "type", "t", "(LJ3/j;)V", "r", "(LJ3/b;LJ3/h;)V", "LJ3/c;", "p", "(LJ3/b;LJ3/h;)LJ3/c;", "LJ3/d;", "v", "(LJ3/i;)LJ3/d;", "LJ3/v;", "LJ3/s;", "LJ3/x;", DateTokenConverter.CONVERTER_KEY, "LK3/d;", "e", "Lm3/L;", "f", "g", "Lu3/a;", "h", "Z", "sessionStartRequested", IntegerTokenConverter.CONVERTER_KEY, "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class EventsManagerImpl implements EventsManager {

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: j */
    public static final Logger2 f5770j = LoggerFactory.f756a.m1215b(Reflection.m34216b(EventsManager.class));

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

    /* JADX INFO: renamed from: J3.u$a */
    /* JADX INFO: compiled from: EventsManagerImpl.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"LJ3/j;", "type", "Le7/E;", "a", "(LJ3/j;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class a extends Lambda implements Function1<EventPropertiesRecalculationType, Unit> {
        public a() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m6814a(EventPropertiesRecalculationType type) {
            Intrinsics3.m34267g(type, "type");
            EventsManagerImpl.this.m6811t(type);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(EventPropertiesRecalculationType eventPropertiesRecalculationType) {
            m6814a(eventPropertiesRecalculationType);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: J3.u$b, reason: from kotlin metadata */
    /* JADX INFO: compiled from: EventsManagerImpl.kt */
    @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, m34209d2 = {"LJ3/u$b;", "", "<init>", "()V", "LC3/n;", "LOG", "LC3/n;", "a", "()LC3/n;", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class Companion {
        public Companion() {
        }

        /* JADX INFO: renamed from: a */
        public final Logger2 m6815a() {
            return EventsManagerImpl.f5770j;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: J3.u$c */
    /* JADX INFO: compiled from: EventsManagerImpl.kt */
    @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\b\u0002\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR#\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0012\u001a\u0004\b\u000b\u0010\u0013¨\u0006\u0014"}, m34209d2 = {"LJ3/u$c;", "", "LK3/d;", "source", "", "", "tests", "LJ3/c;", "eventInfo", "<init>", "(LK3/d;Ljava/util/Map;LJ3/c;)V", "a", "LK3/d;", "b", "()LK3/d;", "Ljava/util/Map;", "c", "()Ljava/util/Map;", "LJ3/c;", "()LJ3/c;", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class c {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final ExperimentSource source;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public final Map<String, String> tests;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        public final EventInfo2 eventInfo;

        public c(ExperimentSource source, Map<String, String> tests, EventInfo2 eventInfo) {
            Intrinsics3.m34267g(source, "source");
            Intrinsics3.m34267g(tests, "tests");
            Intrinsics3.m34267g(eventInfo, "eventInfo");
            this.source = source;
            this.tests = tests;
            this.eventInfo = eventInfo;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final EventInfo2 getEventInfo() {
            return this.eventInfo;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final ExperimentSource getSource() {
            return this.source;
        }

        /* JADX INFO: renamed from: c */
        public final Map<String, String> m6818c() {
            return this.tests;
        }
    }

    /* JADX INFO: renamed from: J3.u$d */
    /* JADX INFO: compiled from: EventsManagerImpl.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class d extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ EventInfo2 f5784i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(EventInfo2 eventInfo2) {
            super(0);
            this.f5784i = eventInfo2;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            EventsManagerImpl.this.sender.mo6825a(this.f5784i);
        }
    }

    /* JADX INFO: renamed from: J3.u$e */
    /* JADX INFO: compiled from: EventsManagerImpl.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class e extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ EventEntity2 f5786i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(EventEntity2 eventEntity2) {
            super(0);
            this.f5786i = eventEntity2;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            if (EventsManagerImpl.this.dataSource.mo6790f()) {
                EventsManagerImpl.this.m6809r(this.f5786i, null);
                return;
            }
            EventsManagerImpl.INSTANCE.m6815a().debug("Skip sending event with name=" + this.f5786i.getCh.qos.logback.core.joran.action.Action.NAME_ATTRIBUTE java.lang.String() + ", permission restricted by user");
        }
    }

    /* JADX INFO: renamed from: J3.u$f */
    /* JADX INFO: compiled from: EventsManagerImpl.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class f extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ EventPageView2 f5788i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(EventPageView2 eventPageView2) {
            super(0);
            this.f5788i = eventPageView2;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            if (EventsManagerImpl.this.dataSource.mo6790f()) {
                EventsManagerImpl.this.m6809r(null, this.f5788i);
                return;
            }
            EventsManagerImpl.INSTANCE.m6815a().debug("Skip sending page view for page=" + this.f5788i.getCh.qos.logback.core.joran.action.Action.NAME_ATTRIBUTE java.lang.String() + ", permission restricted by user");
        }
    }

    /* JADX INFO: renamed from: J3.u$g */
    /* JADX INFO: compiled from: EventsManagerImpl.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class g extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ EventPropertiesRecalculationType f5789e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ EventsManagerImpl f5790i;

        /* JADX INFO: renamed from: J3.u$g$a */
        /* JADX INFO: compiled from: EventsManagerImpl.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u00002\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LJ3/i;", "<anonymous parameter 0>", "a", "(LJ3/i;)LJ3/i;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<EventPropertiesBundle, EventPropertiesBundle> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ EventsManagerImpl f5791e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(EventsManagerImpl eventsManagerImpl) {
                super(1);
                this.f5791e = eventsManagerImpl;
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final EventPropertiesBundle invoke(EventPropertiesBundle eventPropertiesBundle) {
                return this.f5791e.propertiesProvider.mo6822b();
            }
        }

        /* JADX INFO: renamed from: J3.u$g$b */
        /* JADX INFO: compiled from: EventsManagerImpl.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u00002\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LJ3/i;", "current", "a", "(LJ3/i;)LJ3/i;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<EventPropertiesBundle, EventPropertiesBundle> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ EventsManagerImpl f5792e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(EventsManagerImpl eventsManagerImpl) {
                super(1);
                this.f5792e = eventsManagerImpl;
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final EventPropertiesBundle invoke(EventPropertiesBundle eventPropertiesBundle) {
                EventPropertiesBundle eventPropertiesBundleMo6821a;
                return (eventPropertiesBundle == null || (eventPropertiesBundleMo6821a = this.f5792e.propertiesProvider.mo6821a(eventPropertiesBundle)) == null) ? this.f5792e.propertiesProvider.mo6822b() : eventPropertiesBundleMo6821a;
            }
        }

        /* JADX INFO: renamed from: J3.u$g$c */
        /* JADX INFO: compiled from: EventsManagerImpl.kt */
        @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
        public /* synthetic */ class c {

            /* JADX INFO: renamed from: a */
            public static final /* synthetic */ int[] f5793a;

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
                f5793a = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(EventPropertiesRecalculationType eventPropertiesRecalculationType, EventsManagerImpl eventsManagerImpl) {
            super(0);
            this.f5789e = eventPropertiesRecalculationType;
            this.f5790i = eventsManagerImpl;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            int i10 = c.f5793a[this.f5789e.ordinal()];
            if (i10 == 1) {
                this.f5790i.propertiesModel.m38318k(new a(this.f5790i)).m38326a();
            } else if (i10 == 2 || i10 == 3 || i10 == 4) {
                this.f5790i.propertiesModel.m38318k(new b(this.f5790i)).m38326a();
            }
        }
    }

    /* JADX INFO: renamed from: J3.u$h */
    /* JADX INFO: compiled from: EventsManagerImpl.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class h extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: J3.u$h$a */
        /* JADX INFO: compiled from: EventsManagerImpl.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10177a<Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ EventsManagerImpl f5795e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ c f5796i;

            /* JADX INFO: renamed from: J3.u$h$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: EventsManagerImpl.kt */
            @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class C10937a extends Lambda implements InterfaceC10177a<Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ c f5797e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ SessionStartResponse f5798i;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C10937a(c cVar, SessionStartResponse sessionStartResponse) {
                    super(0);
                    this.f5797e = cVar;
                    this.f5798i = sessionStartResponse;
                }

                @Override // p488t7.InterfaceC10177a
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.f31232a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    this.f5797e.getSource().mo7159c(this.f5798i);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(EventsManagerImpl eventsManagerImpl, c cVar) {
                super(0);
                this.f5795e = eventsManagerImpl;
                this.f5796i = cVar;
            }

            @Override // p488t7.InterfaceC10177a
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f31232a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                SessionStartResponse sessionStartResponseM6812u = this.f5795e.m6812u(this.f5796i);
                if (sessionStartResponseM6812u == null) {
                    return;
                }
                this.f5795e.processingThread.mo34931d(new C10937a(this.f5796i, sessionStartResponseM6812u));
            }
        }

        public h() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            c cVarM6810s = EventsManagerImpl.this.m6810s(true);
            if (cVarM6810s == null) {
                return;
            }
            EventsManagerImpl.this.senderThread.mo34931d(new a(EventsManagerImpl.this, cVarM6810s));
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
        eventsPropertiesProvider.mo6823c(new a());
        m6811t(EventPropertiesRecalculationType.Init);
    }

    /* JADX INFO: renamed from: q */
    public static /* synthetic */ EventInfo2 m6807q(EventsManagerImpl eventsManagerImpl, EventEntity2 eventEntity2, EventPageView2 eventPageView2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            eventEntity2 = null;
        }
        if ((i10 & 2) != 0) {
            eventPageView2 = null;
        }
        return eventsManagerImpl.m6808p(eventEntity2, eventPageView2);
    }

    @Override // p094J3.EventsManager
    /* JADX INFO: renamed from: a */
    public void mo6792a() {
        this.processingThread.mo34931d(new h());
    }

    @Override // p094J3.EventsManager
    /* JADX INFO: renamed from: b */
    public void mo6793b(EventPageView2 pageView) {
        Intrinsics3.m34267g(pageView, "pageView");
        this.processingThread.mo34931d(new f(pageView));
    }

    @Override // p094J3.EventsManager
    /* JADX INFO: renamed from: c */
    public void mo6794c(EventEntity2 event) {
        Intrinsics3.m34267g(event, "event");
        this.processingThread.mo34931d(new e(event));
    }

    /* JADX INFO: renamed from: p */
    public final EventInfo2 m6808p(EventEntity2 event, EventPageView2 pageView) {
        EventPropertiesBundle eventPropertiesBundle = this.propertiesModel.get();
        return new EventInfo2(this.dataSource.mo6787c(), this.dataSource.getAppType(), this.dataSource.getVersion(), this.dataSource.mo6788d(), pageView, event, eventPropertiesBundle != null ? m6813v(eventPropertiesBundle) : null);
    }

    /* JADX INFO: renamed from: r */
    public final void m6809r(EventEntity2 event, EventPageView2 pageView) {
        this.senderThread.mo34931d(new d(m6808p(event, pageView)));
    }

    /* JADX INFO: renamed from: s */
    public final c m6810s(boolean checkPermissions) {
        ExperimentSource experimentSource = this.experimentSource;
        if (experimentSource == null) {
            return null;
        }
        if (this.sessionStartRequested) {
            f5770j.debug("Session-start already requested in this process, skipping experiment resolution");
            return null;
        }
        if (checkPermissions && !this.dataSource.mo6790f()) {
            f5770j.debug("Telemetry disabled, skipping experiment resolution");
            return null;
        }
        this.sessionStartRequested = true;
        Map<String, String> mapMo7158b = experimentSource.mo7158b();
        f5770j.info("Requesting experiment resolution: " + mapMo7158b + " (count=" + mapMo7158b.size() + ")");
        return new c(experimentSource, mapMo7158b, m6807q(this, null, null, 3, null));
    }

    /* JADX INFO: renamed from: t */
    public final void m6811t(EventPropertiesRecalculationType type) {
        this.processingThread.mo34931d(new g(type, this));
    }

    /* JADX INFO: renamed from: u */
    public final SessionStartResponse m6812u(c request) {
        try {
            SessionStartResponse sessionStartResponseMo6826b = this.sender.mo6826b(request.getEventInfo(), request.m6818c());
            f5770j.info("Session-start response: " + sessionStartResponseMo6826b.m7178a().size() + " version(s)");
            return sessionStartResponseMo6826b;
        } catch (Throwable th) {
            f5770j.error("Session-start request failed, using defaults", th);
            return null;
        }
    }

    /* JADX INFO: renamed from: v */
    public final EventInfoProperties2 m6813v(EventPropertiesBundle eventPropertiesBundle) {
        String strMo6785a = this.dataSource.mo6785a();
        String strMo6786b = this.dataSource.mo6786b();
        Boolean loggedIn = eventPropertiesBundle.getLoggedIn();
        EventLicenseStatus licenseStatus = eventPropertiesBundle.getLicenseStatus();
        EventSubscriptionDuration subscriptionDuration = eventPropertiesBundle.getSubscriptionDuration();
        EventTheme eventThemeMo6789e = this.dataSource.mo6789e();
        EventAppExclusions appExclusions = eventPropertiesBundle.getAppExclusions();
        EventWebsiteExclusions websiteExclusions = eventPropertiesBundle.getWebsiteExclusions();
        EventKillSwitch killSwitch = eventPropertiesBundle.getKillSwitch();
        EventRetentionCohort retentionCohort = eventPropertiesBundle.getRetentionCohort();
        String operatingMode = eventPropertiesBundle.getOperatingMode();
        ExperimentSource experimentSource = this.experimentSource;
        String strMo7157a = experimentSource != null ? experimentSource.mo7157a(1) : null;
        ExperimentSource experimentSource2 = this.experimentSource;
        String strMo7157a2 = experimentSource2 != null ? experimentSource2.mo7157a(2) : null;
        ExperimentSource experimentSource3 = this.experimentSource;
        return new EventInfoProperties2(strMo6785a, strMo6786b, loggedIn, licenseStatus, subscriptionDuration, eventThemeMo6789e, appExclusions, websiteExclusions, killSwitch, retentionCohort, operatingMode, strMo7157a, strMo7157a2, experimentSource3 != null ? experimentSource3.mo7157a(3) : null);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public EventsManagerImpl(EventsPropertiesProvider propertiesProvider, EventsDataSource dataSource, EventsSender sender, Threading threading, ExperimentSource experimentSource) {
        this(propertiesProvider, dataSource, sender, experimentSource, threading.mo34954b("events-manager"), threading.mo34954b("events-sender"), new BaseDataModel("event-properties", threading.mo34954b("data-model-calculate-event-properties")));
        Intrinsics3.m34267g(propertiesProvider, "propertiesProvider");
        Intrinsics3.m34267g(dataSource, "dataSource");
        Intrinsics3.m34267g(sender, "sender");
        Intrinsics3.m34267g(threading, "threading");
    }
}
