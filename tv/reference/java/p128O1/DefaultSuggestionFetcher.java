package p128O1;

import p174T2.HttpClient;
import p238a3.JsonSerializer2;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: O1.a, reason: use source file name */
/* JADX INFO: compiled from: DefaultSuggestionFetcher.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000b¨\u0006\f"}, m19802d2 = {"LO1/a;", "LO1/c;", "LT2/a;", "httpClient", "La3/c;", "jsonSerializer", "<init>", "(LT2/a;La3/c;)V", "a", "LT2/a;", "b", "La3/c;", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class DefaultSuggestionFetcher implements SuggestionFetcher {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final HttpClient httpClient;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final JsonSerializer2 jsonSerializer;

    public DefaultSuggestionFetcher(HttpClient httpClient, JsonSerializer2 jsonSerializer) {
        Intrinsics.m19859f(httpClient, "httpClient");
        Intrinsics.m19859f(jsonSerializer, "jsonSerializer");
        this.httpClient = httpClient;
        this.jsonSerializer = jsonSerializer;
    }
}
