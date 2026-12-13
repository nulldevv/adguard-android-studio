package p505v2;

import com.adguard.android.model.private_browser.SearchEngine;
import p164Q3.HttpClient;
import p164Q3.HttpResponse;
import p164Q3.HttpResponseJsonResult;
import p234X3.JsonSerializer2;
import p323e7.NoWhenBranchMatchedException;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: v2.h, reason: use source file name */
/* JADX INFO: compiled from: DefaultSuggestionFetcher.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J!\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, m34209d2 = {"Lv2/h;", "Lv2/z;", "LQ3/a;", "httpClient", "LX3/c;", "jsonSerializer", "<init>", "(LQ3/a;LX3/c;)V", "Lcom/adguard/android/model/private_browser/SearchEngine;", "searchEngine", "", "url", "Lv2/B;", "a", "(Lcom/adguard/android/model/private_browser/SearchEngine;Ljava/lang/String;)Lv2/B;", "LQ3/a;", "b", "LX3/c;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class DefaultSuggestionFetcher implements SuggestionFetcher {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final HttpClient httpClient;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final JsonSerializer2 jsonSerializer;

    /* JADX INFO: renamed from: v2.h$a */
    /* JADX INFO: compiled from: DefaultSuggestionFetcher.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f41045a;

        static {
            int[] iArr = new int[SearchEngine.values().length];
            try {
                iArr[SearchEngine.Baidu.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[SearchEngine.Bing.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[SearchEngine.DuckDuckGo.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[SearchEngine.Google.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[SearchEngine.Yandex.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[SearchEngine.Yahoo.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            f41045a = iArr;
        }
    }

    public DefaultSuggestionFetcher(HttpClient httpClient, JsonSerializer2 jsonSerializer) {
        Intrinsics3.m34267g(httpClient, "httpClient");
        Intrinsics3.m34267g(jsonSerializer, "jsonSerializer");
        this.httpClient = httpClient;
        this.jsonSerializer = jsonSerializer;
    }

    @Override // p505v2.SuggestionFetcher
    /* JADX INFO: renamed from: a */
    public SuggestionResponse mo39197a(SearchEngine searchEngine, String url) {
        Intrinsics3.m34267g(searchEngine, "searchEngine");
        Intrinsics3.m34267g(url, "url");
        HttpResponse httpResponseM10166f = HttpClient.a.m10166f(this.httpClient, url, null, 2, null);
        switch (a.f41045a[searchEngine.ordinal()]) {
            case 1:
                return (SuggestionResponse) HttpResponseJsonResult.m10219a(httpResponseM10166f, BaiduSuggestionResponse.INSTANCE, this.jsonSerializer);
            case 2:
                return (SuggestionResponse) HttpResponseJsonResult.m10219a(httpResponseM10166f, BingSuggestionResponse.INSTANCE, this.jsonSerializer);
            case 3:
                return (SuggestionResponse) HttpResponseJsonResult.m10219a(httpResponseM10166f, DuckDuckGoSuggestionResponse.INSTANCE, this.jsonSerializer);
            case 4:
            case 5:
            case 6:
                return (SuggestionResponse) HttpResponseJsonResult.m10219a(httpResponseM10166f, GeneralSuggestionResponse.INSTANCE, this.jsonSerializer);
            default:
                throw new NoWhenBranchMatchedException();
        }
    }
}
