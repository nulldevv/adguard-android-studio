package p523o2;

import p174T2.HttpClient;
import p174T2.HttpRequestExecutor;
import p183U2.DefaultHttpClient;
import p376m6.Unit;
import p509F2.Logger2;
import p509F2.LoggerFactory;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;
import p522kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: o2.d, reason: use source file name */
/* JADX INFO: compiled from: KitHttpClient.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m19802d2 = {"LT2/i;", "executor", "LT2/a;", "a", "(LT2/i;)LT2/a;", "common_release"}, m19803k = 2, m19804mv = {1, 9, 0})
public final class KitHttpClient {

    /* JADX INFO: renamed from: o2.d$a */
    /* JADX INFO: compiled from: KitHttpClient.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"", "it", "Lm6/E;", "a", "(Ljava/lang/String;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class a extends Lambda implements Function1<String, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Logger2 f18992e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Logger2 logger2) {
            super(1);
            this.f18992e = logger2;
        }

        /* JADX INFO: renamed from: a */
        public final void m22536a(String it) {
            Intrinsics.m19859f(it, "it");
            this.f18992e.warn(it);
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(String str) {
            m22536a(str);
            return Unit.f18551a;
        }
    }

    /* JADX INFO: renamed from: a */
    public static final HttpClient m22535a(HttpRequestExecutor executor) {
        Intrinsics.m19859f(executor, "executor");
        return new DefaultHttpClient(executor, new a(LoggerFactory.f1319a.m1582b(Reflection.m19809b(DefaultHttpClient.class))));
    }
}
