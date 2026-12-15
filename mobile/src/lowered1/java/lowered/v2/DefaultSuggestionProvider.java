package lowered.v2;

/** DefaultSuggestionProvider.kt (v2.i) */
public final class DefaultSuggestionProvider {
    /** Lv2/i$a; */
    public static Object c;
    /** Lv2/z; */
    public Object fetcher;
    /** LN8/k; */
    public Object brokenCharsRegex;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.v2.DefaultSuggestionProvider$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.v2.DefaultSuggestionProvider$a) o0).$init(o1);
        api.v2.DefaultSuggestionProvider.c = o0;
        return;
    }

    /** <init>(Lv2/z;)V */
    public static void initialize(Object self, Object fetcher) throws Throwable {
        Object o0 = null;
        o0 = "fetcher";
        api.kotlin.jvm.internal.Intrinsics.g(fetcher, o0);
        ((api.java.lang.Object) self).$init();
        ((api.v2.DefaultSuggestionProvider) self).fetcher = fetcher;
        fetcher = api.N8.Regex$k.$allocate();
        o0 = "[^\\u0009\\u000a\\u000d\\u0020-\\uD7FF\\uE000-\\uFFFD]|[\\uD83D\\uFFFD\\uFE0F\\u203C\\u3010\\u3011\\u300A\\u166D\\u200C\\u202A\\u202C\\u2049\\u20E3\\u300B\\u300C\\u3030\\u065F\\u0099\\u0F3A\\u0F3B\\uF610\\uFFFC]|\ue000|\ue001";
        ((api.N8.Regex$k) fetcher).$init(o0);
        ((api.v2.DefaultSuggestionProvider) self).brokenCharsRegex = fetcher;
        return;
    }

    /** a(Lcom/adguard/android/model/private_browser/SearchEngine;Ljava/lang/String;)Ljava/util/List; */
    public static Object a(Object self, Object searchEngine, Object searchQuery) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "searchEngine";
                    api.kotlin.jvm.internal.Intrinsics.g(searchEngine, o0);
                    o0 = "searchQuery";
                    api.kotlin.jvm.internal.Intrinsics.g(searchQuery, o0);
                    o0 = ((api.v2.DefaultSuggestionProvider) self).d(searchEngine, searchQuery);
                    o1 = ((api.v2.DefaultSuggestionProvider) self).fetcher;
                    o0 = ((api.v2.SuggestionFetcher) o1).a(searchEngine, o0);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    searchEngine = api.f7.q.m();
                    return searchEngine;
                case 2:
                    searchEngine = ((api.v2.DefaultSuggestionProvider) self).c(searchEngine, o0, searchQuery);
                    searchEngine = ((api.v2.DefaultSuggestionProvider) self).b(searchEngine);
                    return searchEngine;
            }
        }
    }

    /** b(Ljava/util/List;)Ljava/util/List; */
    public static Object b(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.util.ArrayList.$allocate();
                    i1 = 10;
                    i1 = api.f7.q.x(arg1, i1);
                    ((api.java.util.ArrayList) o0).$init(i1);
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) arg1).next();
                    o1 = bridge.Runtime.cast(o1, api.java.lang.String.class);
                    o2 = ((api.v2.DefaultSuggestionProvider) self).brokenCharsRegex;
                    o3 = "";
                    o1 = ((api.N8.Regex$k) o2).f(o1, o3);
                    ((api.java.util.Collection) o0).add(o1);
                    block = 1; continue;
                case 3:
                    return o0;
            }
        }
    }

    /** c(Lcom/adguard/android/model/private_browser/SearchEngine;Lv2/B;Ljava/lang/String;)Ljava/util/List; */
    public static Object c(Object self, Object searchEngine, Object arg2, Object searchQuery) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.v2.DefaultSuggestionProvider$b.a;
                    i1 = ((api.java.lang.Enum) searchEngine).ordinal();
                    i1 = ((int[]) o0)[i1];
                    i2 = 0;
                    o2 = null;
                    switch (i1) {
                        case 1: block = 17; continue;
                        case 2: block = 12; continue;
                        case 3: block = 7; continue;
                        case 4: block = 2; continue;
                        case 5: block = 2; continue;
                        case 6: block = 2; continue;
                    }
                case 1:
                    searchEngine = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) searchEngine).$init();
                    throw (Throwable) searchEngine;
                case 2:
                    i1 = (arg2 instanceof api.v2.GeneralSuggestionResponse ? 1 : 0);
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    o2 = arg2;
                    o2 = bridge.Runtime.cast(o2, api.v2.GeneralSuggestionResponse.class);
                case 4:
                    if (o2 == null) { block = 6; continue; }
                case 5:
                    arg2 = ((api.v2.GeneralSuggestionResponse) o2).a();
                    if (arg2 != null) { block = 22; continue; }
                case 6:
                    arg2 = api.f7.q.m();
                    block = 22; continue;
                case 7:
                    i1 = (arg2 instanceof api.v2.DuckDuckGoSuggestionResponse ? 1 : 0);
                    if (i1 == 0) { block = 9; continue; }
                case 8:
                    o2 = arg2;
                    o2 = bridge.Runtime.cast(o2, api.v2.DuckDuckGoSuggestionResponse.class);
                case 9:
                    if (o2 == null) { block = 11; continue; }
                case 10:
                    arg2 = ((api.v2.DuckDuckGoSuggestionResponse) o2).a();
                    if (arg2 != null) { block = 22; continue; }
                case 11:
                    arg2 = api.f7.q.m();
                    block = 22; continue;
                case 12:
                    i1 = (arg2 instanceof api.v2.BingSuggestionResponse ? 1 : 0);
                    if (i1 == 0) { block = 14; continue; }
                case 13:
                    o2 = arg2;
                    o2 = bridge.Runtime.cast(o2, api.v2.BingSuggestionResponse.class);
                case 14:
                    if (o2 == null) { block = 16; continue; }
                case 15:
                    arg2 = ((api.v2.BingSuggestionResponse) o2).a();
                    if (arg2 != null) { block = 22; continue; }
                case 16:
                    arg2 = api.f7.q.m();
                    block = 22; continue;
                case 17:
                    i1 = (arg2 instanceof api.v2.BaiduSuggestionResponse ? 1 : 0);
                    if (i1 == 0) { block = 19; continue; }
                case 18:
                    o2 = arg2;
                    o2 = bridge.Runtime.cast(o2, api.v2.BaiduSuggestionResponse.class);
                case 19:
                    if (o2 == null) { block = 21; continue; }
                case 20:
                    arg2 = ((api.v2.BaiduSuggestionResponse) o2).a();
                    if (arg2 != null) { block = 22; continue; }
                case 21:
                    arg2 = api.f7.q.m();
                case 22:
                    iA1 = ((api.java.lang.Enum) searchEngine).ordinal();
                    iA1 = ((int[]) o0)[iA1];
                    switch (iA1) {
                        case 1: block = 37; continue;
                        case 2: block = 28; continue;
                        case 3: block = 24; continue;
                        case 4: block = 24; continue;
                        case 5: block = 24; continue;
                        case 6: block = 24; continue;
                    }
                case 23:
                    searchEngine = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) searchEngine).$init();
                    throw (Throwable) searchEngine;
                case 24:
                    searchEngine = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) searchEngine).$init();
                    arg2 = ((api.java.lang.Iterable) arg2).iterator();
                case 25:
                    i0 = ((api.java.util.Iterator) arg2).hasNext();
                    if (i0 == 0) { block = 45; continue; }
                case 26:
                    o0 = ((api.java.util.Iterator) arg2).next();
                    i1 = (o0 instanceof api.java.lang.String ? 1 : 0);
                    if (i1 == 0) { block = 25; continue; }
                case 27:
                    ((api.java.util.Collection) searchEngine).add(o0);
                    block = 25; continue;
                case 28:
                    searchEngine = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) searchEngine).$init();
                    arg2 = ((api.java.lang.Iterable) arg2).iterator();
                case 29:
                    i0 = ((api.java.util.Iterator) arg2).hasNext();
                    if (i0 == 0) { block = 32; continue; }
                case 30:
                    o0 = ((api.java.util.Iterator) arg2).next();
                    i1 = (o0 instanceof api.v2.BingSuggestionResponse$b ? 1 : 0);
                    if (i1 == 0) { block = 29; continue; }
                case 31:
                    ((api.java.util.Collection) searchEngine).add(o0);
                    block = 29; continue;
                case 32:
                    arg2 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) arg2).$init();
                    searchEngine = ((api.java.lang.Iterable) searchEngine).iterator();
                case 33:
                    i0 = ((api.java.util.Iterator) searchEngine).hasNext();
                    if (i0 == 0) { block = 36; continue; }
                case 34:
                    o0 = ((api.java.util.Iterator) searchEngine).next();
                    o0 = bridge.Runtime.cast(o0, api.v2.BingSuggestionResponse$b.class);
                    o0 = ((api.v2.BingSuggestionResponse$b) o0).a();
                    if (o0 == null) { block = 33; continue; }
                case 35:
                    ((api.java.util.Collection) arg2).add(o0);
                    block = 33; continue;
                case 36:
                    searchEngine = arg2;
                    block = 45; continue;
                case 37:
                    searchEngine = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) searchEngine).$init();
                    arg2 = ((api.java.lang.Iterable) arg2).iterator();
                case 38:
                    i0 = ((api.java.util.Iterator) arg2).hasNext();
                    if (i0 == 0) { block = 41; continue; }
                case 39:
                    o0 = ((api.java.util.Iterator) arg2).next();
                    i1 = (o0 instanceof api.v2.BaiduSuggestionResponse$b ? 1 : 0);
                    if (i1 == 0) { block = 38; continue; }
                case 40:
                    ((api.java.util.Collection) searchEngine).add(o0);
                    block = 38; continue;
                case 41:
                    arg2 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) arg2).$init();
                    searchEngine = ((api.java.lang.Iterable) searchEngine).iterator();
                case 42:
                    i0 = ((api.java.util.Iterator) searchEngine).hasNext();
                    if (i0 == 0) { block = 36; continue; }
                case 43:
                    o0 = ((api.java.util.Iterator) searchEngine).next();
                    o0 = bridge.Runtime.cast(o0, api.v2.BaiduSuggestionResponse$b.class);
                    o0 = ((api.v2.BaiduSuggestionResponse$b) o0).a();
                    if (o0 == null) { block = 42; continue; }
                case 44:
                    ((api.java.util.Collection) arg2).add(o0);
                    block = 42; continue;
                case 45:
                    arg2 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) arg2).$init();
                    searchEngine = ((api.java.lang.Iterable) searchEngine).iterator();
                case 46:
                    i0 = ((api.java.util.Iterator) searchEngine).hasNext();
                    if (i0 == 0) { block = 50; continue; }
                case 47:
                    o0 = ((api.java.util.Iterator) searchEngine).next();
                    o1 = o0;
                    o1 = bridge.Runtime.cast(o1, api.java.lang.String.class);
                    i2 = api.kotlin.jvm.internal.Intrinsics.b(o1, searchQuery);
                    if (i2 != 0) { block = 46; continue; }
                case 48:
                    i1 = ((api.java.lang.CharSequence) o1).length();
                    if (i1 <= 0) { block = 46; continue; }
                case 49:
                    ((api.java.util.Collection) arg2).add(o0);
                    block = 46; continue;
                case 50:
                    iA1 = 3;
                    searchEngine = api.f7.q.U0(arg2, iA1);
                    return searchEngine;
            }
        }
    }

    /** d(Lcom/adguard/android/model/private_browser/SearchEngine;Ljava/lang/String;)Ljava/lang/String; */
    public static Object d(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.v2.DefaultSuggestionProvider$b.a;
                    iA1 = ((api.java.lang.Enum) arg1).ordinal();
                    iA1 = ((int[]) o0)[iA1];
                    switch (iA1) {
                        case 1: block = 7; continue;
                        case 2: block = 6; continue;
                        case 3: block = 5; continue;
                        case 4: block = 4; continue;
                        case 5: block = 3; continue;
                        case 6: block = 2; continue;
                    }
                case 1:
                    arg1 = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) arg1).$init();
                    throw (Throwable) arg1;
                case 2:
                    arg1 = api.android.net.Uri.encode(arg2);
                    arg2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg2).$init();
                    o0 = "https://search.yahoo.com/sugg/gossip/gossip-us-ura/?output=fxjson&command=";
                    ((api.java.lang.StringBuilder) arg2).append(o0);
                    ((api.java.lang.StringBuilder) arg2).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) arg2).$toString();
                    block = 8; continue;
                case 3:
                    arg1 = api.android.net.Uri.encode(arg2);
                    arg2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg2).$init();
                    o0 = "https://yandex.ru/suggest/suggest-ya.cgi?v=4&n=10&part=";
                    ((api.java.lang.StringBuilder) arg2).append(o0);
                    ((api.java.lang.StringBuilder) arg2).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) arg2).$toString();
                    block = 8; continue;
                case 4:
                    arg1 = api.android.net.Uri.encode(arg2);
                    arg2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg2).$init();
                    o0 = "https://google.com/complete/search?client=chrome&q=";
                    ((api.java.lang.StringBuilder) arg2).append(o0);
                    ((api.java.lang.StringBuilder) arg2).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) arg2).$toString();
                    block = 8; continue;
                case 5:
                    arg1 = api.android.net.Uri.encode(arg2);
                    arg2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg2).$init();
                    o0 = "https://duckduckgo.com/ac/?q=";
                    ((api.java.lang.StringBuilder) arg2).append(o0);
                    ((api.java.lang.StringBuilder) arg2).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) arg2).$toString();
                    block = 8; continue;
                case 6:
                    arg1 = api.android.net.Uri.encode(arg2);
                    arg2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg2).$init();
                    o0 = "https://www.bing.com/AS/Suggestions?qry=";
                    ((api.java.lang.StringBuilder) arg2).append(o0);
                    ((api.java.lang.StringBuilder) arg2).append(arg1);
                    arg1 = "&csr=1&cvid=0";
                    ((api.java.lang.StringBuilder) arg2).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) arg2).$toString();
                    block = 8; continue;
                case 7:
                    arg1 = api.android.net.Uri.encode(arg2);
                    arg2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg2).$init();
                    o0 = "https://www.baidu.com/sugrec?json=1&prod=pc&wd=";
                    ((api.java.lang.StringBuilder) arg2).append(o0);
                    ((api.java.lang.StringBuilder) arg2).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) arg2).$toString();
                case 8:
                    return arg1;
            }
        }
    }
}
