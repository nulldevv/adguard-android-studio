package p544z;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.util.Locale;
import java.util.Map;
import kotlin.Logger2;
import kotlin.LoggerFactory;
import p000A.EventEntity;
import p000A.EventInfo;
import p000A.EventInfoProperties;
import p000A.EventPageView;
import p000A.EventUserAgent;
import p000A.EventUserAgentDevice;
import p000A.EventUserAgentOs;
import p000A.SessionStartRequestDto;
import p000A.SessionStartResponseDto;
import p032D1.Links;
import p042E1.DevSettingsStorage;
import p094J3.EventEntity2;
import p094J3.EventInfo2;
import p094J3.EventInfoProperties2;
import p094J3.EventLicenseStatus;
import p094J3.EventPageView2;
import p094J3.EventRetentionCohort;
import p094J3.EventSubscriptionDuration;
import p094J3.EventTheme;
import p094J3.EventUserAgent2;
import p094J3.EventUserAgentDevice2;
import p094J3.EventUserAgentOs2;
import p094J3.EventsSender;
import p104K3.SessionStartResponse;
import p164Q3.HttpClient;
import p164Q3.HttpRequestBuilder;
import p164Q3.HttpResponse;
import p234X3.JsonSerializer2;
import p291c4.DeserializedJsonView;
import p323e7.Unit;
import p528x3.HttpResponseExtensions;
import p528x3.StringExtensions3;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: z.c, reason: use source file name */
/* JADX INFO: compiled from: AdGuardEventsSender.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000\u0092\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000  2\u00020\u0001:\u0001\u000fB'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J+\u0010\u0015\u001a\u00020\u00142\u0006\u0010\r\u001a\u00020\f2\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00120\u0011H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0013\u0010\u0019\u001a\u00020\u0018*\u00020\u0017H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0013\u0010\u001c\u001a\u00020\u001b*\u00020\fH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u0013\u0010 \u001a\u00020\u001f*\u00020\u001eH\u0002¢\u0006\u0004\b \u0010!J\u0013\u0010$\u001a\u00020#*\u00020\"H\u0002¢\u0006\u0004\b$\u0010%J\u0013\u0010(\u001a\u00020'*\u00020&H\u0002¢\u0006\u0004\b(\u0010)J\u0013\u0010,\u001a\u00020+*\u00020*H\u0002¢\u0006\u0004\b,\u0010-J\u0013\u00100\u001a\u00020/*\u00020.H\u0002¢\u0006\u0004\b0\u00101R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u00102R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u00103R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u00104R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u00105¨\u00066"}, m34209d2 = {"Lz/c;", "LJ3/x;", "LE1/e;", "storage", "LD1/h;", "links", "LQ3/a;", "httpClient", "LX3/c;", "jsonSerializer", "<init>", "(LE1/e;LD1/h;LQ3/a;LX3/c;)V", "LJ3/c;", "eventInfo", "Le7/E;", "a", "(LJ3/c;)V", "", "", "tests", "LK3/i;", "b", "(LJ3/c;Ljava/util/Map;)LK3/i;", "LJ3/b;", "LA/a;", "c", "(LJ3/b;)LA/a;", "LA/b;", DateTokenConverter.CONVERTER_KEY, "(LJ3/c;)LA/b;", "LJ3/d;", "LA/c;", "e", "(LJ3/d;)LA/c;", "LJ3/h;", "LA/d;", "f", "(LJ3/h;)LA/d;", "LJ3/p;", "LA/f;", "h", "(LJ3/p;)LA/f;", "LJ3/q;", "LA/g;", IntegerTokenConverter.CONVERTER_KEY, "(LJ3/q;)LA/g;", "LJ3/o;", "LA/e;", "g", "(LJ3/o;)LA/e;", "LE1/e;", "LD1/h;", "LQ3/a;", "LX3/c;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class AdGuardEventsSender implements EventsSender {

    /* JADX INFO: renamed from: f */
    public static final Logger2 f42250f = LoggerFactory.f756a.m1215b(Reflection.m34216b(AdGuardEventsSender.class));

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final DevSettingsStorage storage;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final Links links;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final HttpClient httpClient;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final JsonSerializer2 jsonSerializer;

    /* JADX INFO: renamed from: z.c$b */
    /* JADX INFO: compiled from: AdGuardEventsSender.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LQ3/h;", "Le7/E;", "a", "(LQ3/h;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class b extends Lambda implements Function1<HttpRequestBuilder, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f42255e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(String str) {
            super(1);
            this.f42255e = str;
        }

        /* JADX INFO: renamed from: a */
        public final void m40601a(HttpRequestBuilder post) {
            Intrinsics3.m34267g(post, "$this$post");
            post.m10195h(this.f42255e);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(HttpRequestBuilder httpRequestBuilder) {
            m40601a(httpRequestBuilder);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: z.c$c */
    /* JADX INFO: compiled from: AdGuardEventsSender.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lc4/a;", "it", "LA/i;", "a", "(Lc4/a;)LA/i;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class c extends Lambda implements Function1<DeserializedJsonView, SessionStartResponseDto> {

        /* JADX INFO: renamed from: e */
        public static final c f42256e = new c();

        public c() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final SessionStartResponseDto invoke(DeserializedJsonView it) {
            Intrinsics3.m34267g(it, "it");
            return SessionStartResponseDto.INSTANCE.mo0a(it);
        }
    }

    /* JADX INFO: renamed from: z.c$d */
    /* JADX INFO: compiled from: AdGuardEventsSender.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LQ3/h;", "Le7/E;", "a", "(LQ3/h;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class d extends Lambda implements Function1<HttpRequestBuilder, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f42257e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(String str) {
            super(1);
            this.f42257e = str;
        }

        /* JADX INFO: renamed from: a */
        public final void m40603a(HttpRequestBuilder post) {
            Intrinsics3.m34267g(post, "$this$post");
            post.m10195h(this.f42257e);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(HttpRequestBuilder httpRequestBuilder) {
            m40603a(httpRequestBuilder);
            return Unit.f31232a;
        }
    }

    public AdGuardEventsSender(DevSettingsStorage storage, Links links, HttpClient httpClient, JsonSerializer2 jsonSerializer) {
        Intrinsics3.m34267g(storage, "storage");
        Intrinsics3.m34267g(links, "links");
        Intrinsics3.m34267g(httpClient, "httpClient");
        Intrinsics3.m34267g(jsonSerializer, "jsonSerializer");
        this.storage = storage;
        this.links = links;
        this.httpClient = httpClient;
        this.jsonSerializer = jsonSerializer;
    }

    @Override // p094J3.EventsSender
    /* JADX INFO: renamed from: a */
    public void mo6825a(EventInfo2 eventInfo) {
        Intrinsics3.m34267g(eventInfo, "eventInfo");
        String strMo13518c = this.jsonSerializer.mo13518c(m40595d(eventInfo));
        if (strMo13518c == null) {
            f42250f.warn("Couldn't serialize event: " + eventInfo);
            return;
        }
        Links links = this.links;
        String strM39840d = StringExtensions3.m39840d(this.storage.mo2533c());
        if (strM39840d == null) {
            strM39840d = this.links.getExample();
        }
        HttpResponseExtensions.m39822a(this.httpClient.mo10158b(links.mo1655l(strM39840d), new b(strMo13518c)), f42250f);
    }

    @Override // p094J3.EventsSender
    /* JADX INFO: renamed from: b */
    public SessionStartResponse mo6826b(EventInfo2 eventInfo, Map<String, String> tests) {
        Intrinsics3.m34267g(eventInfo, "eventInfo");
        Intrinsics3.m34267g(tests, "tests");
        Links links = this.links;
        String strM39840d = StringExtensions3.m39840d(this.storage.mo2533c());
        if (strM39840d == null) {
            strM39840d = this.links.getExample();
        }
        String strMo1653j = links.mo1653j(strM39840d);
        String syntheticId = eventInfo.getSyntheticId();
        String appType = eventInfo.getAppType();
        String version = eventInfo.getVersion();
        EventUserAgent eventUserAgentM40598g = m40598g(eventInfo.getUserAgent());
        EventInfoProperties2 properties = eventInfo.getProperties();
        String strMo13518c = this.jsonSerializer.mo13518c(new SessionStartRequestDto(syntheticId, appType, version, eventUserAgentM40598g, properties != null ? m40596e(properties) : null, tests));
        if (strMo13518c == null) {
            throw new IllegalStateException("Failed to serialize session start request");
        }
        HttpResponse httpResponseMo10158b = this.httpClient.mo10158b(strMo1653j, new d(strMo13518c));
        HttpResponseExtensions.m39822a(httpResponseMo10158b, f42250f);
        String strM10211a = httpResponseMo10158b.m10211a();
        if (strM10211a == null) {
            throw new IllegalStateException("Couldn't get response for session start request");
        }
        SessionStartResponseDto sessionStartResponseDto = (SessionStartResponseDto) this.jsonSerializer.mo13516a(strM10211a, c.f42256e);
        if (sessionStartResponseDto != null) {
            return sessionStartResponseDto.m10a();
        }
        throw new IllegalStateException("Failed to deserialize session start response: " + strM10211a);
    }

    /* JADX INFO: renamed from: c */
    public final EventEntity m40594c(EventEntity2 eventEntity2) {
        return new EventEntity(eventEntity2.getCh.qos.logback.core.joran.action.Action.NAME_ATTRIBUTE java.lang.String(), eventEntity2.getRefererPageName());
    }

    /* JADX INFO: renamed from: d */
    public final EventInfo m40595d(EventInfo2 eventInfo2) {
        String syntheticId = eventInfo2.getSyntheticId();
        String appType = eventInfo2.getAppType();
        String version = eventInfo2.getVersion();
        EventUserAgent eventUserAgentM40598g = m40598g(eventInfo2.getUserAgent());
        EventPageView2 pageView = eventInfo2.getPageView();
        EventPageView eventPageViewM40597f = pageView != null ? m40597f(pageView) : null;
        EventEntity2 eventEntity2 = eventInfo2.getAndroidx.core.app.NotificationCompat.CATEGORY_EVENT java.lang.String();
        EventEntity eventEntityM40594c = eventEntity2 != null ? m40594c(eventEntity2) : null;
        EventInfoProperties2 properties = eventInfo2.getProperties();
        return new EventInfo(syntheticId, appType, version, eventUserAgentM40598g, eventPageViewM40597f, eventEntityM40594c, properties != null ? m40596e(properties) : null);
    }

    /* JADX INFO: renamed from: e */
    public final EventInfoProperties m40596e(EventInfoProperties2 eventInfoProperties2) {
        String str;
        String str2;
        String str3;
        String str4;
        String strName;
        String strName2;
        String strName3;
        String strName4;
        String appLocale = eventInfoProperties2.getAppLocale();
        String systemLocale = eventInfoProperties2.getSystemLocale();
        EventLicenseStatus licenseStatus = eventInfoProperties2.getLicenseStatus();
        if (licenseStatus == null || (strName4 = licenseStatus.name()) == null) {
            str = null;
        } else {
            String upperCase = strName4.toUpperCase(Locale.ROOT);
            Intrinsics3.m34266f(upperCase, "toUpperCase(...)");
            str = upperCase;
        }
        EventSubscriptionDuration subscriptionDuration = eventInfoProperties2.getSubscriptionDuration();
        if (subscriptionDuration == null || (strName3 = subscriptionDuration.name()) == null) {
            str2 = null;
        } else {
            String upperCase2 = strName3.toUpperCase(Locale.ROOT);
            Intrinsics3.m34266f(upperCase2, "toUpperCase(...)");
            str2 = upperCase2;
        }
        EventTheme theme = eventInfoProperties2.getTheme();
        if (theme == null || (strName2 = theme.name()) == null) {
            str3 = null;
        } else {
            String upperCase3 = strName2.toUpperCase(Locale.ROOT);
            Intrinsics3.m34266f(upperCase3, "toUpperCase(...)");
            str3 = upperCase3;
        }
        EventRetentionCohort retentionCohort = eventInfoProperties2.getRetentionCohort();
        if (retentionCohort == null || (strName = retentionCohort.name()) == null) {
            str4 = null;
        } else {
            String upperCase4 = strName.toUpperCase(Locale.ROOT);
            Intrinsics3.m34266f(upperCase4, "toUpperCase(...)");
            str4 = upperCase4;
        }
        return new EventInfoProperties(appLocale, systemLocale, str, str2, str3, str4, eventInfoProperties2.getExperiment1(), eventInfoProperties2.getExperiment2(), eventInfoProperties2.getExperiment3());
    }

    /* JADX INFO: renamed from: f */
    public final EventPageView m40597f(EventPageView2 eventPageView2) {
        return new EventPageView(eventPageView2.getCh.qos.logback.core.joran.action.Action.NAME_ATTRIBUTE java.lang.String(), eventPageView2.getRefererPageName());
    }

    /* JADX INFO: renamed from: g */
    public final EventUserAgent m40598g(EventUserAgent2 eventUserAgent2) {
        EventUserAgentDevice2 device = eventUserAgent2.getDevice();
        return new EventUserAgent(device != null ? m40599h(device) : null, m40600i(eventUserAgent2.getOs()));
    }

    /* JADX INFO: renamed from: h */
    public final EventUserAgentDevice m40599h(EventUserAgentDevice2 eventUserAgentDevice2) {
        return new EventUserAgentDevice(eventUserAgentDevice2.getBrand(), eventUserAgentDevice2.getModel());
    }

    /* JADX INFO: renamed from: i */
    public final EventUserAgentOs m40600i(EventUserAgentOs2 eventUserAgentOs2) {
        return new EventUserAgentOs(eventUserAgentOs2.getCh.qos.logback.core.joran.action.Action.NAME_ATTRIBUTE java.lang.String(), eventUserAgentOs2.getPlatform(), eventUserAgentOs2.getVersion());
    }
}
