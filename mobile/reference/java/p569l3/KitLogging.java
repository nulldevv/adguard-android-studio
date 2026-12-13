package p569l3;

import kotlin.LoggingRuntime;
import p008A7.KFunction;
import p323e7.Unit;
import p407m3.SerialWorkExecutor;
import p407m3.Threading;
import p488t7.InterfaceC10177a;
import p506v3.DI;
import p506v3.DIDependencyNotFoundException;
import p506v3.DIRuntimeNotInstalledException;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.FunctionReferenceImpl;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: l3.e, reason: use source file name */
/* JADX INFO: compiled from: KitLogging.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u000f\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0001\u0010\u0002\"4\u0010\u0007\u001a\"\u0012\u001e\u0012\u001c\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00000\u0003\u0012\u0004\u0012\u00020\u0000\u0018\u00010\u0004j\u0004\u0018\u0001`\u00050\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0001\u0010\u0006¨\u0006\b"}, m34209d2 = {"Le7/E;", "a", "()V", "Lkotlin/Function0;", "Lkotlin/Function1;", "Lcom/adguard/mobile/multikit/common/logger/LogDispatch;", "Lt7/a;", "kitLoggingDispatcher", "common_release"}, m34210k = 2, m34211mv = {1, 9, 0})
public final class KitLogging {

    /* JADX INFO: renamed from: a */
    public static final InterfaceC10177a<Function1<InterfaceC10177a<Unit>, Unit>> f36959a = a.f36960e;

    /* JADX INFO: renamed from: l3.e$a */
    /* JADX INFO: compiled from: KitLogging.kt */
    @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u0016\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u0001\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lkotlin/reflect/KFunction1;", "Lkotlin/Function0;", "Le7/E;", "a", "()LA7/f;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class a extends Lambda implements InterfaceC10177a<KFunction<? extends Unit>> {

        /* JADX INFO: renamed from: e */
        public static final a f36960e = new a();

        /* JADX INFO: renamed from: l3.e$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: KitLogging.kt */
        @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
        public /* synthetic */ class C11611a extends FunctionReferenceImpl implements Function1<InterfaceC10177a<? extends Unit>, Unit> {
            public C11611a(Object obj) {
                super(1, obj, SerialWorkExecutor.class, "execute", "execute(Lkotlin/jvm/functions/Function0;)V", 0);
            }

            /* JADX INFO: renamed from: b */
            public final void m34360b(InterfaceC10177a<Unit> p10) {
                Intrinsics3.m34267g(p10, "p0");
                ((SerialWorkExecutor) this.receiver).mo34931d(p10);
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC10177a<? extends Unit> interfaceC10177a) {
                m34360b(interfaceC10177a);
                return Unit.f31232a;
            }
        }

        public a() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final KFunction<Unit> invoke() {
            try {
                return new C11611a(((Threading) DI.f41138a.m39276f(Reflection.m34216b(Threading.class), null)).mo34954b("async-logger"));
            } catch (DIDependencyNotFoundException | DIRuntimeNotInstalledException unused) {
                return null;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static final void m34358a() {
        LoggingRuntime.f770a.m1238b(f36959a);
    }
}
