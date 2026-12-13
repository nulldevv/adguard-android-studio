package p505v2;

import android.net.Uri;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import com.adguard.android.model.private_browser.SearchEngine;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p139N8.Regex4;
import p323e7.NoWhenBranchMatchedException;
import p334f7.Collections4;
import p334f7.Iterables2;
import p334f7._Collections;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: v2.i, reason: use source file name */
/* JADX INFO: compiled from: DefaultSuggestionProvider.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u000f2\u00020\u0001:\u0001\u000bB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J%\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\b0\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ-\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\b0\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\b0\n*\b\u0012\u0004\u0012\u00020\b0\nH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u001b\u0010\u0014\u001a\u00020\b*\u00020\u00062\u0006\u0010\u0013\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0016R\u0014\u0010\u0019\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0018¨\u0006\u001a"}, m34209d2 = {"Lv2/i;", "Lv2/A;", "Lv2/z;", "fetcher", "<init>", "(Lv2/z;)V", "Lcom/adguard/android/model/private_browser/SearchEngine;", "searchEngine", "", "searchQuery", "", "a", "(Lcom/adguard/android/model/private_browser/SearchEngine;Ljava/lang/String;)Ljava/util/List;", "Lv2/B;", "result", "c", "(Lcom/adguard/android/model/private_browser/SearchEngine;Lv2/B;Ljava/lang/String;)Ljava/util/List;", "b", "(Ljava/util/List;)Ljava/util/List;", "input", DateTokenConverter.CONVERTER_KEY, "(Lcom/adguard/android/model/private_browser/SearchEngine;Ljava/lang/String;)Ljava/lang/String;", "Lv2/z;", "LN8/k;", "LN8/k;", "brokenCharsRegex", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class DefaultSuggestionProvider implements SuggestionProvider {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final SuggestionFetcher fetcher;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final Regex4 brokenCharsRegex;

    /* JADX INFO: renamed from: v2.i$b */
    /* JADX INFO: compiled from: DefaultSuggestionProvider.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f41049a;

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
            f41049a = iArr;
        }
    }

    public DefaultSuggestionProvider(SuggestionFetcher fetcher) {
        Intrinsics3.m34267g(fetcher, "fetcher");
        this.fetcher = fetcher;
        this.brokenCharsRegex = new Regex4("[^\\u0009\\u000a\\u000d\\u0020-\\uD7FF\\uE000-\\uFFFD]|[\\uD83D\\uFFFD\\uFE0F\\u203C\\u3010\\u3011\\u300A\\u166D\\u200C\\u202A\\u202C\\u2049\\u20E3\\u300B\\u300C\\u3030\\u065F\\u0099\\u0F3A\\u0F3B\\uF610\\uFFFC]|\ue000|\ue001");
    }

    @Override // p505v2.SuggestionProvider
    /* JADX INFO: renamed from: a */
    public List<String> mo39146a(SearchEngine searchEngine, String searchQuery) {
        Intrinsics3.m34267g(searchEngine, "searchEngine");
        Intrinsics3.m34267g(searchQuery, "searchQuery");
        SuggestionResponse suggestionResponseMo39197a = this.fetcher.mo39197a(searchEngine, m39200d(searchEngine, searchQuery));
        return suggestionResponseMo39197a == null ? Collections4.m28624m() : m39198b(m39199c(searchEngine, suggestionResponseMo39197a, searchQuery));
    }

    /* JADX INFO: renamed from: b */
    public final List<String> m39198b(List<String> list) {
        ArrayList arrayList = new ArrayList(Iterables2.m28635x(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(this.brokenCharsRegex.m8872f((String) it.next(), ""));
        }
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:72:0x0110  */
    /* JADX WARN: Code duplicated, block: B:85:0x011d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:88:0x010a A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX INFO: renamed from: c */
    public final List<String> m39199c(SearchEngine searchEngine, SuggestionResponse result, String searchQuery) {
        Iterable iterableM28624m;
        ArrayList arrayList;
        ArrayList arrayList2;
        String str;
        int[] iArr = b.f41049a;
        switch (iArr[searchEngine.ordinal()]) {
            case 1:
                BaiduSuggestionResponse baiduSuggestionResponse = result instanceof BaiduSuggestionResponse ? (BaiduSuggestionResponse) result : null;
                if (baiduSuggestionResponse == null || (iterableM28624m = baiduSuggestionResponse.m39147a()) == null) {
                    iterableM28624m = Collections4.m28624m();
                }
                break;
            case 2:
                BingSuggestionResponse bingSuggestionResponse = result instanceof BingSuggestionResponse ? (BingSuggestionResponse) result : null;
                if (bingSuggestionResponse == null || (iterableM28624m = bingSuggestionResponse.m39152a()) == null) {
                    iterableM28624m = Collections4.m28624m();
                }
                break;
            case 3:
                DuckDuckGoSuggestionResponse duckDuckGoSuggestionResponse = result instanceof DuckDuckGoSuggestionResponse ? (DuckDuckGoSuggestionResponse) result : null;
                if (duckDuckGoSuggestionResponse == null || (iterableM28624m = duckDuckGoSuggestionResponse.m39201a()) == null) {
                    iterableM28624m = Collections4.m28624m();
                }
                break;
            case 4:
            case 5:
            case 6:
                GeneralSuggestionResponse generalSuggestionResponse = result instanceof GeneralSuggestionResponse ? (GeneralSuggestionResponse) result : null;
                if (generalSuggestionResponse == null || (iterableM28624m = generalSuggestionResponse.m39205a()) == null) {
                    iterableM28624m = Collections4.m28624m();
                }
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        switch (iArr[searchEngine.ordinal()]) {
            case 1:
                ArrayList arrayList3 = new ArrayList();
                for (Object obj : iterableM28624m) {
                    if (obj instanceof BaiduSuggestionResponse.Suggestion) {
                        arrayList3.add(obj);
                    }
                }
                arrayList = new ArrayList();
                Iterator it = arrayList3.iterator();
                while (it.hasNext()) {
                    String suggestion = ((BaiduSuggestionResponse.Suggestion) it.next()).getSuggestion();
                    if (suggestion != null) {
                        arrayList.add(suggestion);
                    }
                }
                arrayList2 = arrayList;
                ArrayList arrayList4 = new ArrayList();
                for (Object obj2 : arrayList2) {
                    str = (String) obj2;
                    if (Intrinsics3.m34262b(str, searchQuery) && str.length() > 0) {
                        arrayList4.add(obj2);
                    }
                }
                return _Collections.m28187U0(arrayList4, 3);
            case 2:
                ArrayList arrayList5 = new ArrayList();
                for (Object obj3 : iterableM28624m) {
                    if (obj3 instanceof BingSuggestionResponse.Suggestion) {
                        arrayList5.add(obj3);
                    }
                }
                arrayList = new ArrayList();
                Iterator it2 = arrayList5.iterator();
                while (it2.hasNext()) {
                    String suggestion2 = ((BingSuggestionResponse.Suggestion) it2.next()).getSuggestion();
                    if (suggestion2 != null) {
                        arrayList.add(suggestion2);
                    }
                }
                arrayList2 = arrayList;
                ArrayList arrayList6 = new ArrayList();
                while (r4.hasNext()) {
                    str = (String) obj2;
                    if (Intrinsics3.m34262b(str, searchQuery)) {
                    }
                }
                return _Collections.m28187U0(arrayList6, 3);
            case 3:
            case 4:
            case 5:
            case 6:
                arrayList2 = new ArrayList();
                for (Object obj4 : iterableM28624m) {
                    if (obj4 instanceof String) {
                        arrayList2.add(obj4);
                    }
                }
                ArrayList arrayList7 = new ArrayList();
                while (r4.hasNext()) {
                    str = (String) obj2;
                    if (Intrinsics3.m34262b(str, searchQuery)) {
                    }
                }
                return _Collections.m28187U0(arrayList7, 3);
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    /* JADX INFO: renamed from: d */
    public final String m39200d(SearchEngine searchEngine, String str) {
        switch (b.f41049a[searchEngine.ordinal()]) {
            case 1:
                return "https://www.baidu.com/sugrec?json=1&prod=pc&wd=" + Uri.encode(str);
            case 2:
                return "https://www.bing.com/AS/Suggestions?qry=" + Uri.encode(str) + "&csr=1&cvid=0";
            case 3:
                return "https://duckduckgo.com/ac/?q=" + Uri.encode(str);
            case 4:
                return "https://google.com/complete/search?client=chrome&q=" + Uri.encode(str);
            case 5:
                return "https://yandex.ru/suggest/suggest-ya.cgi?v=4&n=10&part=" + Uri.encode(str);
            case 6:
                return "https://search.yahoo.com/sugg/gossip/gossip-us-ura/?output=fxjson&command=" + Uri.encode(str);
            default:
                throw new NoWhenBranchMatchedException();
        }
    }
}
