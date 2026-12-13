package p569l3;

import kotlin.Logger2;
import kotlin.LoggerFactory;
import p164Q3.HttpClient;
import p164Q3.HttpRequestExecutor;
import p174R3.DefaultHttpClient;
import p323e7.Unit;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: l3.d, reason: use source file name */
/* JADX INFO: compiled from: KitHttpClient.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"LQ3/i;", "executor", "LQ3/a;", "a", "(LQ3/i;)LQ3/a;", "common_release"}, m34210k = 2, m34211mv = {1, 9, 0})
public final class KitHttpClient {

    /* JADX INFO: renamed from: l3.d$a */
    /* JADX INFO: compiled from: KitHttpClient.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "it", "Le7/E;", "a", "(Ljava/lang/String;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class a extends Lambda implements Function1<String, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Logger2 f36958e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Logger2 logger2) {
            super(1);
            this.f36958e = logger2;
        }

        /* JADX INFO: renamed from: a */
        public final void m34357a(String it) {
            Intrinsics3.m34267g(it, "it");
            this.f36958e.warn(it);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(String str) {
            m34357a(str);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: a */
    public static final HttpClient m34356a(HttpRequestExecutor executor) {
        Intrinsics3.m34267g(executor, "executor");
        return new DefaultHttpClient(executor, new a(LoggerFactory.f756a.m1215b(Reflection.m34216b(DefaultHttpClient.class))));
    }
}
