package p128O1;

import p197V7.Regex4;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: O1.b, reason: use source file name */
/* JADX INFO: compiled from: DefaultSuggestionProvider.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \f2\u00020\u0001:\u0001\u0006B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u0014\u0010\u000b\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\n¨\u0006\r"}, m19802d2 = {"LO1/b;", "LO1/d;", "LO1/c;", "fetcher", "<init>", "(LO1/c;)V", "a", "LO1/c;", "LV7/k;", "b", "LV7/k;", "brokenCharsRegex", "c", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class DefaultSuggestionProvider implements SuggestionProvider {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final SuggestionFetcher fetcher;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final Regex4 brokenCharsRegex;

    public DefaultSuggestionProvider(SuggestionFetcher fetcher) {
        Intrinsics.m19859f(fetcher, "fetcher");
        this.fetcher = fetcher;
        this.brokenCharsRegex = new Regex4("[^\\u0009\\u000a\\u000d\\u0020-\\uD7FF\\uE000-\\uFFFD]|[\\uD83D\\uFFFD\\uFE0F\\u203C\\u3010\\u3011\\u300A\\u166D\\u200C\\u202A\\u202C\\u2049\\u20E3\\u300B\\u300C\\u3030\\u065F\\u0099\\u0F3A\\u0F3B\\uF610\\uFFFC]|\ue000|\ue001");
    }
}
