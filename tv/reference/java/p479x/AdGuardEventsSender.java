package p479x;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import java.util.Locale;
import java.util.Map;
import p003A2.HttpResponseExtensions;
import p003A2.StringExtensions;
import p111M2.EventEntity;
import p111M2.EventInfo;
import p111M2.EventInfoProperties;
import p111M2.EventLicenseStatus;
import p111M2.EventRetentionCohort;
import p111M2.EventSubscriptionDuration;
import p111M2.EventTheme;
import p111M2.EventUserAgent;
import p111M2.EventUserAgentDevice;
import p111M2.EventUserAgentOs;
import p111M2.EventsSender;
import p120N2.SessionStartResponse;
import p174T2.HttpClient;
import p174T2.HttpRequestBuilder;
import p174T2.HttpResponse;
import p238a3.JsonSerializer2;
import p303f3.DeserializedJsonView;
import p376m6.Unit;
import p431s1.Links;
import p441t1.DevSettingsStorage;
import p489y.EventEntity2;
import p489y.EventInfo2;
import p489y.EventInfoProperties2;
import p489y.EventUserAgent2;
import p489y.EventUserAgentDevice2;
import p489y.EventUserAgentOs2;
import p489y.SessionStartRequestDto;
import p489y.SessionStartResponseDto;
import p509F2.Logger2;
import p509F2.LoggerFactory;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;
import p522kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: x.c, reason: use source file name */
/* JADX INFO: compiled from: AdGuardEventsSender.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000\u0086\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000  2\u00020\u0001:\u0001\u000fB'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J+\u0010\u0015\u001a\u00020\u00142\u0006\u0010\r\u001a\u00020\f2\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00120\u0011H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0013\u0010\u0019\u001a\u00020\u0018*\u00020\u0017H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0013\u0010\u001c\u001a\u00020\u001b*\u00020\fH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u0013\u0010 \u001a\u00020\u001f*\u00020\u001eH\u0002¢\u0006\u0004\b \u0010!J\u0013\u0010$\u001a\u00020#*\u00020\"H\u0002¢\u0006\u0004\b$\u0010%J\u0013\u0010(\u001a\u00020'*\u00020&H\u0002¢\u0006\u0004\b(\u0010)J\u0013\u0010,\u001a\u00020+*\u00020*H\u0002¢\u0006\u0004\b,\u0010-R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010.R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010/R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u00100R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u00101¨\u00062"}, m19802d2 = {"Lx/c;", "LM2/w;", "Lt1/e;", "storage", "Ls1/h;", "links", "LT2/a;", "httpClient", "La3/c;", "jsonSerializer", "<init>", "(Lt1/e;Ls1/h;LT2/a;La3/c;)V", "LM2/c;", "eventInfo", "Lm6/E;", "a", "(LM2/c;)V", "", "", "tests", "LN2/i;", "b", "(LM2/c;Ljava/util/Map;)LN2/i;", "LM2/b;", "Ly/a;", "c", "(LM2/b;)Ly/a;", "Ly/b;", DateTokenConverter.CONVERTER_KEY, "(LM2/c;)Ly/b;", "LM2/d;", "Ly/c;", "e", "(LM2/d;)Ly/c;", "LM2/o;", "Ly/f;", "g", "(LM2/o;)Ly/f;", "LM2/p;", "Ly/g;", "h", "(LM2/p;)Ly/g;", "LM2/n;", "Ly/e;", "f", "(LM2/n;)Ly/e;", "Lt1/e;", "Ls1/h;", "LT2/a;", "La3/c;", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class AdGuardEventsSender implements EventsSender {

    /* JADX INFO: renamed from: f */
    public static final Logger2 f21331f = LoggerFactory.f1319a.m1582b(Reflection.m19809b(AdGuardEventsSender.class));

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final DevSettingsStorage storage;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final Links links;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final HttpClient httpClient;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final JsonSerializer2 jsonSerializer;

    /* JADX INFO: renamed from: x.c$b */
    /* JADX INFO: compiled from: AdGuardEventsSender.kt */
    @Metadata(m19801d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m19802d2 = {"LT2/h;", "Lm6/E;", "a", "(LT2/h;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class b extends Lambda implements Function1<HttpRequestBuilder, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f21336e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(String str) {
            super(1);
            this.f21336e = str;
        }

        /* JADX INFO: renamed from: a */
        public final void m25709a(HttpRequestBuilder post) {
            Intrinsics.m19859f(post, "$this$post");
            post.m6258h(this.f21336e);
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(HttpRequestBuilder httpRequestBuilder) {
            m25709a(httpRequestBuilder);
            return Unit.f18551a;
        }
    }

    /* JADX INFO: renamed from: x.c$c */
    /* JADX INFO: compiled from: AdGuardEventsSender.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Lf3/a;", "it", "Ly/i;", "a", "(Lf3/a;)Ly/i;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class c extends Lambda implements Function1<DeserializedJsonView, SessionStartResponseDto> {

        /* JADX INFO: renamed from: e */
        public static final c f21337e = new c();

        public c() {
            super(1);
        }

        @Override // p522kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final SessionStartResponseDto invoke(DeserializedJsonView it) {
            Intrinsics.m19859f(it, "it");
            return SessionStartResponseDto.INSTANCE.mo7a(it);
        }
    }

    /* JADX INFO: renamed from: x.c$d */
    /* JADX INFO: compiled from: AdGuardEventsSender.kt */
    @Metadata(m19801d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m19802d2 = {"LT2/h;", "Lm6/E;", "a", "(LT2/h;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class d extends Lambda implements Function1<HttpRequestBuilder, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f21338e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(String str) {
            super(1);
            this.f21338e = str;
        }

        /* JADX INFO: renamed from: a */
        public final void m25711a(HttpRequestBuilder post) {
            Intrinsics.m19859f(post, "$this$post");
            post.m6258h(this.f21338e);
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(HttpRequestBuilder httpRequestBuilder) {
            m25711a(httpRequestBuilder);
            return Unit.f18551a;
        }
    }

    public AdGuardEventsSender(DevSettingsStorage storage, Links links, HttpClient httpClient, JsonSerializer2 jsonSerializer) {
        Intrinsics.m19859f(storage, "storage");
        Intrinsics.m19859f(links, "links");
        Intrinsics.m19859f(httpClient, "httpClient");
        Intrinsics.m19859f(jsonSerializer, "jsonSerializer");
        this.storage = storage;
        this.links = links;
        this.httpClient = httpClient;
        this.jsonSerializer = jsonSerializer;
    }

    @Override // p111M2.EventsSender
    /* JADX INFO: renamed from: a */
    public void mo4073a(EventInfo eventInfo) {
        Intrinsics.m19859f(eventInfo, "eventInfo");
        String strMo8708c = this.jsonSerializer.mo8708c(m25704d(eventInfo));
        if (strMo8708c == null) {
            f21331f.warn("Couldn't serialize event: " + eventInfo);
            return;
        }
        Links links = this.links;
        String strM109d = StringExtensions.m109d(this.storage.mo24466c());
        if (strM109d == null) {
            strM109d = this.links.mo15075p();
        }
        HttpResponseExtensions.m92a(this.httpClient.mo6221b(links.mo15065f(strM109d), new b(strMo8708c)), f21331f);
    }

    @Override // p111M2.EventsSender
    /* JADX INFO: renamed from: b */
    public SessionStartResponse mo4074b(EventInfo eventInfo, Map<String, String> tests) {
        Intrinsics.m19859f(eventInfo, "eventInfo");
        Intrinsics.m19859f(tests, "tests");
        Links links = this.links;
        String strM109d = StringExtensions.m109d(this.storage.mo24466c());
        if (strM109d == null) {
            strM109d = this.links.mo15075p();
        }
        String strMo15063d = links.mo15063d(strM109d);
        String syntheticId = eventInfo.getSyntheticId();
        String appType = eventInfo.getAppType();
        String version = eventInfo.getVersion();
        EventUserAgent2 eventUserAgent2M25706f = m25706f(eventInfo.getUserAgent());
        EventInfoProperties properties = eventInfo.getProperties();
        String strMo8708c = this.jsonSerializer.mo8708c(new SessionStartRequestDto(syntheticId, appType, version, eventUserAgent2M25706f, properties != null ? m25705e(properties) : null, tests));
        if (strMo8708c == null) {
            throw new IllegalStateException("Failed to serialize session start request");
        }
        HttpResponse httpResponseMo6221b = this.httpClient.mo6221b(strMo15063d, new d(strMo8708c));
        HttpResponseExtensions.m92a(httpResponseMo6221b, f21331f);
        String strM6274a = httpResponseMo6221b.m6274a();
        if (strM6274a == null) {
            throw new IllegalStateException("Couldn't get response for session start request");
        }
        SessionStartResponseDto sessionStartResponseDto = (SessionStartResponseDto) this.jsonSerializer.mo8707b(strM6274a, c.f21337e);
        if (sessionStartResponseDto != null) {
            return sessionStartResponseDto.m26135a();
        }
        throw new IllegalStateException("Failed to deserialize session start response: " + strM6274a);
    }

    /* JADX INFO: renamed from: c */
    public final EventEntity2 m25703c(EventEntity eventEntity) {
        return new EventEntity2(eventEntity.getCh.qos.logback.core.joran.action.Action.NAME_ATTRIBUTE java.lang.String(), eventEntity.getRefererPageName());
    }

    /* JADX INFO: renamed from: d */
    public final EventInfo2 m25704d(EventInfo eventInfo) {
        String syntheticId = eventInfo.getSyntheticId();
        String appType = eventInfo.getAppType();
        String version = eventInfo.getVersion();
        EventUserAgent2 eventUserAgent2M25706f = m25706f(eventInfo.getUserAgent());
        eventInfo.m3999c();
        EventEntity eventEntity = eventInfo.getAndroidx.core.app.NotificationCompat.CATEGORY_EVENT java.lang.String();
        EventEntity2 eventEntity2M25703c = eventEntity != null ? m25703c(eventEntity) : null;
        EventInfoProperties properties = eventInfo.getProperties();
        return new EventInfo2(syntheticId, appType, version, eventUserAgent2M25706f, null, eventEntity2M25703c, properties != null ? m25705e(properties) : null);
    }

    /* JADX INFO: renamed from: e */
    public final EventInfoProperties2 m25705e(EventInfoProperties eventInfoProperties) {
        String str;
        String str2;
        String str3;
        String str4;
        String strName;
        String strName2;
        String strName3;
        String strName4;
        String appLocale = eventInfoProperties.getAppLocale();
        String systemLocale = eventInfoProperties.getSystemLocale();
        EventLicenseStatus licenseStatus = eventInfoProperties.getLicenseStatus();
        if (licenseStatus == null || (strName4 = licenseStatus.name()) == null) {
            str = null;
        } else {
            String upperCase = strName4.toUpperCase(Locale.ROOT);
            Intrinsics.m19858e(upperCase, "toUpperCase(...)");
            str = upperCase;
        }
        EventSubscriptionDuration subscriptionDuration = eventInfoProperties.getSubscriptionDuration();
        if (subscriptionDuration == null || (strName3 = subscriptionDuration.name()) == null) {
            str2 = null;
        } else {
            String upperCase2 = strName3.toUpperCase(Locale.ROOT);
            Intrinsics.m19858e(upperCase2, "toUpperCase(...)");
            str2 = upperCase2;
        }
        EventTheme theme = eventInfoProperties.getTheme();
        if (theme == null || (strName2 = theme.name()) == null) {
            str3 = null;
        } else {
            String upperCase3 = strName2.toUpperCase(Locale.ROOT);
            Intrinsics.m19858e(upperCase3, "toUpperCase(...)");
            str3 = upperCase3;
        }
        EventRetentionCohort retentionCohort = eventInfoProperties.getRetentionCohort();
        if (retentionCohort == null || (strName = retentionCohort.name()) == null) {
            str4 = null;
        } else {
            String upperCase4 = strName.toUpperCase(Locale.ROOT);
            Intrinsics.m19858e(upperCase4, "toUpperCase(...)");
            str4 = upperCase4;
        }
        return new EventInfoProperties2(appLocale, systemLocale, str, str2, str3, str4, eventInfoProperties.getExperiment1(), eventInfoProperties.getExperiment2(), eventInfoProperties.getExperiment3());
    }

    /* JADX INFO: renamed from: f */
    public final EventUserAgent2 m25706f(EventUserAgent eventUserAgent) {
        EventUserAgentDevice device = eventUserAgent.getDevice();
        return new EventUserAgent2(device != null ? m25707g(device) : null, m25708h(eventUserAgent.getOs()));
    }

    /* JADX INFO: renamed from: g */
    public final EventUserAgentDevice2 m25707g(EventUserAgentDevice eventUserAgentDevice) {
        return new EventUserAgentDevice2(eventUserAgentDevice.getBrand(), eventUserAgentDevice.getModel());
    }

    /* JADX INFO: renamed from: h */
    public final EventUserAgentOs2 m25708h(EventUserAgentOs eventUserAgentOs) {
        return new EventUserAgentOs2(eventUserAgentOs.getCh.qos.logback.core.joran.action.Action.NAME_ATTRIBUTE java.lang.String(), eventUserAgentOs.getPlatform(), eventUserAgentOs.getVersion());
    }
}
