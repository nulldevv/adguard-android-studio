package p171R0;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.util.Date;
import kotlin.Logger2;
import kotlin.LoggerFactory;
import p032D1.Configurations;
import p032D1.Links;
import p056F5.Localization;
import p164Q3.HttpClient;
import p164Q3.HttpRequestBuilder;
import p164Q3.HttpResponse;
import p164Q3.HttpResponseJsonResult;
import p181S0.PromotionResponse;
import p234X3.JsonSerializer2;
import p262a1.SettingsManager;
import p323e7.Unit;
import p374j3.CacheBox;
import p374j3.CacheExpire;
import p488t7.InterfaceC10177a;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: R0.d, reason: use source file name */
/* JADX INFO: compiled from: PromotionManagerImpl.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 (2\u00020\u0001:\u0001\u0013B?\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0011\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0011\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0002¢\u0006\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0018R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010#R\u001a\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00150$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&¨\u0006)"}, m34209d2 = {"LR0/d;", "LR0/c;", "LD1/h;", "links", "La1/a;", "settingsManager", "LD1/a;", "configurations", "LF5/f;", "localization", "LR0/b;", "campaignFactory", "LQ3/a;", "httpClient", "LX3/c;", "jsonSerializer", "<init>", "(LD1/h;La1/a;LD1/a;LF5/f;LR0/b;LQ3/a;LX3/c;)V", "LR0/a;", "a", "()LR0/a;", "LS0/b;", "g", "()LS0/b;", "LD1/h;", "b", "La1/a;", "c", "LD1/a;", DateTokenConverter.CONVERTER_KEY, "LF5/f;", "e", "LR0/b;", "f", "LQ3/a;", "LX3/c;", "Lj3/a;", "h", "Lj3/a;", "campaignResponseCache", IntegerTokenConverter.CONVERTER_KEY, "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class PromotionManagerImpl implements PromotionManager {

    /* JADX INFO: renamed from: j */
    public static final Logger2 f8731j = LoggerFactory.f756a.m1215b(Reflection.m34216b(PromotionManagerImpl.class));

    /* JADX INFO: renamed from: k */
    public static final CacheExpire.a f8732k = new CacheExpire.a(600000);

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

    /* JADX INFO: renamed from: R0.d$b */
    /* JADX INFO: compiled from: PromotionManagerImpl.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"LS0/b;", "a", "()LS0/b;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class b extends Lambda implements InterfaceC10177a<PromotionResponse> {
        public b() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final PromotionResponse invoke() {
            try {
                return PromotionManagerImpl.this.m10274g();
            } catch (Throwable th) {
                PromotionManagerImpl.f8731j.warn("The promotion campaign cannot be requested, let's show no campaign", th);
                return null;
            }
        }
    }

    /* JADX INFO: renamed from: R0.d$c */
    /* JADX INFO: compiled from: PromotionManagerImpl.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LQ3/h;", "Le7/E;", "a", "(LQ3/h;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class c extends Lambda implements Function1<HttpRequestBuilder, Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ String f8743i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(String str) {
            super(1);
            this.f8743i = str;
        }

        /* JADX INFO: renamed from: a */
        public final void m10276a(HttpRequestBuilder get) {
            Intrinsics3.m34267g(get, "$this$get");
            get.m10192e(PromotionManagerImpl.this.links.mo1635Y());
            get.m10200m("app_id", PromotionManagerImpl.this.settingsManager.mo14248I4());
            get.m10200m("app_version", PromotionManagerImpl.this.configurations.getAppVersion());
            get.m10200m("locale", this.f8743i);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(HttpRequestBuilder httpRequestBuilder) {
            m10276a(httpRequestBuilder);
            return Unit.f31232a;
        }
    }

    public PromotionManagerImpl(Links links, SettingsManager settingsManager, Configurations configurations, Localization localization, PromotionCampaignFactory campaignFactory, HttpClient httpClient, JsonSerializer2 jsonSerializer) {
        Intrinsics3.m34267g(links, "links");
        Intrinsics3.m34267g(settingsManager, "settingsManager");
        Intrinsics3.m34267g(configurations, "configurations");
        Intrinsics3.m34267g(localization, "localization");
        Intrinsics3.m34267g(campaignFactory, "campaignFactory");
        Intrinsics3.m34267g(httpClient, "httpClient");
        Intrinsics3.m34267g(jsonSerializer, "jsonSerializer");
        this.links = links;
        this.settingsManager = settingsManager;
        this.configurations = configurations;
        this.localization = localization;
        this.campaignFactory = campaignFactory;
        this.httpClient = httpClient;
        this.jsonSerializer = jsonSerializer;
        this.campaignResponseCache = new CacheBox<>(f8732k, true, false, new b(), 4, null);
    }

    @Override // p171R0.PromotionManager
    /* JADX INFO: renamed from: a */
    public PromotionCampaign mo10268a() {
        return this.campaignFactory.m10267b(this.campaignResponseCache.m33053b(), new Date());
    }

    /* JADX INFO: renamed from: g */
    public final PromotionResponse m10274g() {
        String strM3185c = this.localization.m3187a().m3185c();
        Logger2 logger2 = f8731j;
        logger2.info("Let's request the active promotion campaign for the '" + strM3185c + "' locale");
        HttpResponse httpResponseMo10160d = this.httpClient.mo10160d(this.links.mo1658o(), new c(strM3185c));
        logger2.info("The promotion request is answered with the response code " + httpResponseMo10160d.getStatusCode());
        int statusCode = httpResponseMo10160d.getStatusCode();
        if (statusCode != 200) {
            if (statusCode != 204) {
                return null;
            }
            return PromotionResponse.b.f8972b;
        }
        PromotionResponse promotionResponse = (PromotionResponse) HttpResponseJsonResult.m10219a(httpResponseMo10160d, PromotionResponse.INSTANCE, this.jsonSerializer);
        if (!(promotionResponse instanceof PromotionResponse.Success)) {
            return promotionResponse;
        }
        logger2.info("The promotion campaign '" + ((PromotionResponse.Success) promotionResponse).getName() + "' is received");
        return promotionResponse;
    }
}
