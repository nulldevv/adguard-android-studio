package p569l3;

import p323e7.Unit;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: l3.f, reason: use source file name and from Kotlin metadata */
/* JADX INFO: compiled from: KitUncaughtErrorHandler.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\")\u0010\u0007\u001a\u0014\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00008\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0004\u0010\u0006¨\u0006\b"}, m34209d2 = {"Lkotlin/Function2;", "", "", "Le7/E;", "a", "Lkotlin/jvm/functions/Function2;", "()Lkotlin/jvm/functions/Function2;", "kitUncaughtErrorHandler", "common_release"}, m34210k = 2, m34211mv = {1, 9, 0})
public final class Function2 {

    /* JADX INFO: renamed from: a */
    public static final p568kotlin.jvm.functions.Function2<Throwable, String, Unit> f36961a = a.f36962e;

    /* JADX INFO: renamed from: l3.f$a */
    /* JADX INFO: compiled from: KitUncaughtErrorHandler.kt */
    @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m34209d2 = {"", "failure", "", "<anonymous parameter 1>", "Le7/E;", "a", "(Ljava/lang/Throwable;Ljava/lang/String;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class a extends Lambda implements p568kotlin.jvm.functions.Function2<Throwable, String, Unit> {

        /* JADX INFO: renamed from: e */
        public static final a f36962e = new a();

        public a() {
            super(2);
        }

        /* JADX INFO: renamed from: a */
        public final void m34362a(Throwable failure, String str) {
            Intrinsics3.m34267g(failure, "failure");
            Intrinsics3.m34267g(str, "<anonymous parameter 1>");
            C9491g.m34363a(failure);
        }

        @Override // p568kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ Unit mo40893invoke(Throwable th, String str) {
            m34362a(th, str);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: a */
    public static final p568kotlin.jvm.functions.Function2<Throwable, String, Unit> m34361a() {
        return f36961a;
    }
}
