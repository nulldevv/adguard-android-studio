package p100L0;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import p014B4.Localization;
import p016B6.InterfaceC0107a;
import p109M0.PromotionResponse;
import p174T2.HttpClient;
import p174T2.HttpRequestBuilder;
import p174T2.HttpResponse;
import p174T2.HttpResponseJsonResult;
import p181U0.SettingsManager;
import p238a3.JsonSerializer2;
import p372m2.CacheBox;
import p372m2.CacheExpire;
import p376m6.Unit;
import p431s1.Configurations;
import p431s1.Links;
import p509F2.Logger2;
import p509F2.LoggerFactory;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;
import p522kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: L0.c, reason: use source file name */
/* JADX INFO: compiled from: PromotionManagerImpl.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 &2\u00020\u0001:\u0001\u0015B?\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0011\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0002¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u001fR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u001a\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00120\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$¨\u0006'"}, m19802d2 = {"LL0/c;", "LL0/b;", "Ls1/h;", "links", "LU0/a;", "settingsManager", "Ls1/a;", "configurations", "LB4/f;", "localization", "LL0/a;", "campaignFactory", "LT2/a;", "httpClient", "La3/c;", "jsonSerializer", "<init>", "(Ls1/h;LU0/a;Ls1/a;LB4/f;LL0/a;LT2/a;La3/c;)V", "LM0/b;", "f", "()LM0/b;", "a", "Ls1/h;", "b", "LU0/a;", "c", "Ls1/a;", DateTokenConverter.CONVERTER_KEY, "LB4/f;", "e", "LL0/a;", "LT2/a;", "g", "La3/c;", "Lm2/a;", "h", "Lm2/a;", "campaignResponseCache", IntegerTokenConverter.CONVERTER_KEY, "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class PromotionManagerImpl implements PromotionManager {

    /* JADX INFO: renamed from: j */
    public static final Logger2 f2815j = LoggerFactory.f1319a.m1582b(Reflection.m19809b(PromotionManagerImpl.class));

    /* JADX INFO: renamed from: k */
    public static final CacheExpire.a f2816k = new CacheExpire.a(600000);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Links links;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final SettingsManager settingsManager;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final Configurations configurations;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final Localization localization;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final PromotionCampaignFactory campaignFactory;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final HttpClient httpClient;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public final JsonSerializer2 jsonSerializer;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public final CacheBox<PromotionResponse> campaignResponseCache;

    /* JADX INFO: renamed from: L0.c$b */
    /* JADX INFO: compiled from: PromotionManagerImpl.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"LM0/b;", "a", "()LM0/b;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class b extends Lambda implements InterfaceC0107a<PromotionResponse> {
        public b() {
            super(0);
        }

        @Override // p016B6.InterfaceC0107a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final PromotionResponse invoke() {
            try {
                return PromotionManagerImpl.this.m3480f();
            } catch (Throwable th) {
                PromotionManagerImpl.f2815j.warn("The promotion campaign cannot be requested, let's show no campaign", th);
                return null;
            }
        }
    }

    /* JADX INFO: renamed from: L0.c$c */
    /* JADX INFO: compiled from: PromotionManagerImpl.kt */
    @Metadata(m19801d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m19802d2 = {"LT2/h;", "Lm6/E;", "a", "(LT2/h;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class c extends Lambda implements Function1<HttpRequestBuilder, Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ String f2827i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(String str) {
            super(1);
            this.f2827i = str;
        }

        /* JADX INFO: renamed from: a */
        public final void m3482a(HttpRequestBuilder get) {
            Intrinsics.m19859f(get, "$this$get");
            get.m6255e(PromotionManagerImpl.this.links.mo15055C());
            get.m6263m("app_id", PromotionManagerImpl.this.settingsManager.mo6427A0());
            get.m6263m("app_version", PromotionManagerImpl.this.configurations.getAppVersion());
            get.m6263m("locale", this.f2827i);
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(HttpRequestBuilder httpRequestBuilder) {
            m3482a(httpRequestBuilder);
            return Unit.f18551a;
        }
    }

    public PromotionManagerImpl(Links links, SettingsManager settingsManager, Configurations configurations, Localization localization, PromotionCampaignFactory campaignFactory, HttpClient httpClient, JsonSerializer2 jsonSerializer) {
        Intrinsics.m19859f(links, "links");
        Intrinsics.m19859f(settingsManager, "settingsManager");
        Intrinsics.m19859f(configurations, "configurations");
        Intrinsics.m19859f(localization, "localization");
        Intrinsics.m19859f(campaignFactory, "campaignFactory");
        Intrinsics.m19859f(httpClient, "httpClient");
        Intrinsics.m19859f(jsonSerializer, "jsonSerializer");
        this.links = links;
        this.settingsManager = settingsManager;
        this.configurations = configurations;
        this.localization = localization;
        this.campaignFactory = campaignFactory;
        this.httpClient = httpClient;
        this.jsonSerializer = jsonSerializer;
        this.campaignResponseCache = new CacheBox<>(f2816k, true, false, new b(), 4, null);
    }

    /* JADX INFO: renamed from: f */
    public final PromotionResponse m3480f() {
        String strM368c = this.localization.m369a().m368c();
        Logger2 logger2 = f2815j;
        logger2.info("Let's request the active promotion campaign for the '" + strM368c + "' locale");
        HttpResponse httpResponseMo6223d = this.httpClient.mo6223d(this.links.mo15068i(), new c(strM368c));
        logger2.info("The promotion request is answered with the response code " + httpResponseMo6223d.getStatusCode());
        int statusCode = httpResponseMo6223d.getStatusCode();
        if (statusCode != 200) {
            if (statusCode != 204) {
                return null;
            }
            return PromotionResponse.b.f3267b;
        }
        PromotionResponse promotionResponse = (PromotionResponse) HttpResponseJsonResult.m6282a(httpResponseMo6223d, PromotionResponse.INSTANCE, this.jsonSerializer);
        if (!(promotionResponse instanceof PromotionResponse.Success)) {
            return promotionResponse;
        }
        logger2.info("The promotion campaign '" + ((PromotionResponse.Success) promotionResponse).getName() + "' is received");
        return promotionResponse;
    }
}
