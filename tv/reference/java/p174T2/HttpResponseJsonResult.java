package p174T2;

import p238a3.JsonDeserializable;
import p238a3.JsonSerializer2;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: T2.m, reason: use source file name */
/* JADX INFO: compiled from: HttpResponseJsonResult.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000\u0018\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a3\u0010\u0007\u001a\u0004\u0018\u00018\u0000\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u00020\u00022\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u00032\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m19802d2 = {"", "T", "LT2/l;", "La3/a;", "deserializable", "La3/c;", "jsonSerializer", "a", "(LT2/l;La3/a;La3/c;)Ljava/lang/Object;", "common_release"}, m19803k = 2, m19804mv = {1, 9, 0})
public final class HttpResponseJsonResult {

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: T2.m$a */
    /* JADX INFO: compiled from: HttpResponseJsonResult.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\u0010\u0004\u001a\u0004\u0018\u00018\u0000\"\b\b\u0000\u0010\u0001*\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m19802d2 = {"", "T", "", "it", "a", "(Ljava/lang/String;)Ljava/lang/Object;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class a<T> extends Lambda implements Function1<String, T> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ JsonSerializer2 f5450e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ JsonDeserializable<T> f5451i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(JsonSerializer2 jsonSerializer2, JsonDeserializable<T> jsonDeserializable) {
            super(1);
            this.f5450e = jsonSerializer2;
            this.f5451i = jsonDeserializable;
        }

        @Override // p522kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final T invoke(String it) {
            Intrinsics.m19859f(it, "it");
            return (T) this.f5450e.mo8706a(it, this.f5451i);
        }
    }

    /* JADX INFO: renamed from: a */
    public static final <T> T m6282a(HttpResponse httpResponse, JsonDeserializable<T> deserializable, JsonSerializer2 jsonSerializer) {
        Intrinsics.m19859f(httpResponse, "<this>");
        Intrinsics.m19859f(deserializable, "deserializable");
        Intrinsics.m19859f(jsonSerializer, "jsonSerializer");
        return (T) httpResponse.m6279f(new a(jsonSerializer, deserializable));
    }
}
