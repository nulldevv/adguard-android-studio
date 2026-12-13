package p523o2;

import p376m6.Unit;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: o2.f, reason: use source file name and from Kotlin metadata */
/* JADX INFO: compiled from: KitUncaughtErrorHandler.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\")\u0010\u0007\u001a\u0014\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00008\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0004\u0010\u0006¨\u0006\b"}, m19802d2 = {"Lkotlin/Function2;", "", "", "Lm6/E;", "a", "Lkotlin/jvm/functions/Function2;", "()Lkotlin/jvm/functions/Function2;", "kitUncaughtErrorHandler", "common_release"}, m19803k = 2, m19804mv = {1, 9, 0})
public final class Function2 {

    /* JADX INFO: renamed from: a */
    public static final p522kotlin.jvm.functions.Function2<Throwable, String, Unit> f18995a = a.f18996e;

    /* JADX INFO: renamed from: o2.f$a */
    /* JADX INFO: compiled from: KitUncaughtErrorHandler.kt */
    @Metadata(m19801d1 = {"\u0000\u0014\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m19802d2 = {"", "failure", "", "<anonymous parameter 1>", "Lm6/E;", "a", "(Ljava/lang/Throwable;Ljava/lang/String;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class a extends Lambda implements p522kotlin.jvm.functions.Function2<Throwable, String, Unit> {

        /* JADX INFO: renamed from: e */
        public static final a f18996e = new a();

        public a() {
            super(2);
        }

        /* JADX INFO: renamed from: a */
        public final void m22541a(Throwable failure, String str) {
            Intrinsics.m19859f(failure, "failure");
            Intrinsics.m19859f(str, "<anonymous parameter 1>");
            C6789g.m22542a(failure);
        }

        @Override // p522kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ Unit mo26418invoke(Throwable th, String str) {
            m22541a(th, str);
            return Unit.f18551a;
        }
    }

    /* JADX INFO: renamed from: a */
    public static final p522kotlin.jvm.functions.Function2<Throwable, String, Unit> m22540a() {
        return f18995a;
    }
}
