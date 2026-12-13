package p164Q3;

import p234X3.JsonDeserializable;
import p234X3.JsonSerializer2;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: Q3.m, reason: use source file name */
/* JADX INFO: compiled from: HttpResponseJsonResult.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\u0018\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a3\u0010\u0007\u001a\u0004\u0018\u00018\u0000\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u00020\u00022\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u00032\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m34209d2 = {"", "T", "LQ3/l;", "LX3/a;", "deserializable", "LX3/c;", "jsonSerializer", "a", "(LQ3/l;LX3/a;LX3/c;)Ljava/lang/Object;", "common_release"}, m34210k = 2, m34211mv = {1, 9, 0})
public final class HttpResponseJsonResult {

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: Q3.m$a */
    /* JADX INFO: compiled from: HttpResponseJsonResult.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\u0010\u0004\u001a\u0004\u0018\u00018\u0000\"\b\b\u0000\u0010\u0001*\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"", "T", "", "it", "a", "(Ljava/lang/String;)Ljava/lang/Object;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class a<T> extends Lambda implements Function1<String, T> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ JsonSerializer2 f8695e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ JsonDeserializable<T> f8696i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(JsonSerializer2 jsonSerializer2, JsonDeserializable<T> jsonDeserializable) {
            super(1);
            this.f8695e = jsonSerializer2;
            this.f8696i = jsonDeserializable;
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final T invoke(String it) {
            Intrinsics3.m34267g(it, "it");
            return (T) this.f8695e.mo13517b(it, this.f8696i);
        }
    }

    /* JADX INFO: renamed from: a */
    public static final <T> T m10219a(HttpResponse httpResponse, JsonDeserializable<T> deserializable, JsonSerializer2 jsonSerializer) {
        Intrinsics3.m34267g(httpResponse, "<this>");
        Intrinsics3.m34267g(deserializable, "deserializable");
        Intrinsics3.m34267g(jsonSerializer, "jsonSerializer");
        return (T) httpResponse.m10216f(new a(jsonSerializer, deserializable));
    }
}
