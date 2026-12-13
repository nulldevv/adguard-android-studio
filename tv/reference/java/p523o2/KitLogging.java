package p523o2;

import p016B6.InterfaceC0107a;
import p079I6.KFunction;
import p376m6.Unit;
import p402p2.SerialWorkExecutor;
import p402p2.Threading;
import p492y2.DI;
import p492y2.DIDependencyNotFoundException;
import p492y2.DIRuntimeNotInstalledException;
import p509F2.LoggingRuntime;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.FunctionReferenceImpl;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;
import p522kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: o2.e, reason: use source file name */
/* JADX INFO: compiled from: KitLogging.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u000f\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0001\u0010\u0002\"4\u0010\u0007\u001a\"\u0012\u001e\u0012\u001c\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00000\u0003\u0012\u0004\u0012\u00020\u0000\u0018\u00010\u0004j\u0004\u0018\u0001`\u00050\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0001\u0010\u0006¨\u0006\b"}, m19802d2 = {"Lm6/E;", "a", "()V", "Lkotlin/Function0;", "Lkotlin/Function1;", "Lcom/adguard/mobile/multikit/common/logger/LogDispatch;", "LB6/a;", "kitLoggingDispatcher", "common_release"}, m19803k = 2, m19804mv = {1, 9, 0})
public final class KitLogging {

    /* JADX INFO: renamed from: a */
    public static final InterfaceC0107a<Function1<InterfaceC0107a<Unit>, Unit>> f18993a = a.f18994e;

    /* JADX INFO: renamed from: o2.e$a */
    /* JADX INFO: compiled from: KitLogging.kt */
    @Metadata(m19801d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u0016\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u0001\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Lkotlin/reflect/KFunction1;", "Lkotlin/Function0;", "Lm6/E;", "a", "()LI6/f;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class a extends Lambda implements InterfaceC0107a<KFunction<? extends Unit>> {

        /* JADX INFO: renamed from: e */
        public static final a f18994e = new a();

        /* JADX INFO: renamed from: o2.e$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: KitLogging.kt */
        @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
        public /* synthetic */ class C7840a extends FunctionReferenceImpl implements Function1<InterfaceC0107a<? extends Unit>, Unit> {
            public C7840a(Object obj) {
                super(1, obj, SerialWorkExecutor.class, "execute", "execute(Lkotlin/jvm/functions/Function0;)V", 0);
            }

            @Override // p522kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC0107a<? extends Unit> interfaceC0107a) {
                m22539t(interfaceC0107a);
                return Unit.f18551a;
            }

            /* JADX INFO: renamed from: t */
            public final void m22539t(InterfaceC0107a<Unit> p9) {
                Intrinsics.m19859f(p9, "p0");
                ((SerialWorkExecutor) this.receiver).mo22949a(p9);
            }
        }

        public a() {
            super(0);
        }

        @Override // p016B6.InterfaceC0107a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final KFunction<Unit> invoke() {
            try {
                return new C7840a(((Threading) DI.f21784a.m26163f(Reflection.m19809b(Threading.class), null)).mo22973b("async-logger"));
            } catch (DIDependencyNotFoundException | DIRuntimeNotInstalledException unused) {
                return null;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static final void m22537a() {
        LoggingRuntime.f1333a.m1605b(f18993a);
    }
}
