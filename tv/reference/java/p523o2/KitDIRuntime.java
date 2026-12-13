package p523o2;

import p016B6.InterfaceC0107a;
import p444t4.C7193w;
import p492y2.DIRuntime;
import p494y4.C7577c;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.functions.Function2;
import p522kotlin.jvm.internal.FunctionReferenceImpl;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: o2.a, reason: use source file name */
/* JADX INFO: compiled from: KitDIRuntime.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0005\"\u0017\u0010\u0004\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\b\u0001\u0010\u0002\u001a\u0004\b\u0001\u0010\u0003¨\u0006\u0005"}, m19802d2 = {"Ly2/h;", "a", "Ly2/h;", "()Ly2/h;", "kitDIRuntime", "common_release"}, m19803k = 2, m19804mv = {1, 9, 0})
public final class KitDIRuntime {

    /* JADX INFO: renamed from: a */
    public static final DIRuntime f18984a;

    /* JADX INFO: renamed from: o2.a$a */
    /* JADX INFO: compiled from: KitDIRuntime.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u000e\u0010\u0003\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00000\u0002H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m19802d2 = {"", "lock", "Lkotlin/Function0;", "block", "a", "(Ljava/lang/Object;LB6/a;)Ljava/lang/Object;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class a extends Lambda implements Function2<Object, InterfaceC0107a<? extends Object>, Object> {

        /* JADX INFO: renamed from: e */
        public static final a f18985e = new a();

        public a() {
            super(2);
        }

        @Override // p522kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object mo26418invoke(Object lock, InterfaceC0107a<? extends Object> block) {
            Object objInvoke;
            Intrinsics.m19859f(lock, "lock");
            Intrinsics.m19859f(block, "block");
            synchronized (lock) {
                objInvoke = block.invoke();
            }
            return objInvoke;
        }
    }

    /* JADX INFO: renamed from: o2.a$b */
    /* JADX INFO: compiled from: KitDIRuntime.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public /* synthetic */ class b extends FunctionReferenceImpl implements Function1<Object, Integer> {

        /* JADX INFO: renamed from: e */
        public static final b f18986e = new b();

        public b() {
            super(1, C7193w.class, "getTypeHash", "getTypeHash(Ljava/lang/Object;)I", 1);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p522kotlin.jvm.functions.Function1
        public final Integer invoke(Object p9) {
            Intrinsics.m19859f(p9, "p0");
            return Integer.valueOf(C7193w.m24767a(p9));
        }
    }

    /* JADX INFO: renamed from: o2.a$c */
    /* JADX INFO: compiled from: KitDIRuntime.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00000\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"", "value", "Lkotlin/Function0;", "a", "(Ljava/lang/Object;)LB6/a;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class c extends Lambda implements Function1<Object, InterfaceC0107a<? extends Object>> {

        /* JADX INFO: renamed from: e */
        public static final c f18987e = new c();

        /* JADX INFO: renamed from: o2.a$c$a */
        /* JADX INFO: compiled from: KitDIRuntime.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0000\n\u0000\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\n¢\u0006\u0002\b\u0002"}, m19802d2 = {"<anonymous>", "", "invoke"}, m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
        public static final class a extends Lambda implements InterfaceC0107a<Object> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ C7577c<Object> f18988e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(C7577c<Object> c7577c) {
                super(0);
                this.f18988e = c7577c;
            }

            @Override // p016B6.InterfaceC0107a
            public final Object invoke() {
                return this.f18988e.m26201a();
            }
        }

        public c() {
            super(1);
        }

        @Override // p522kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC0107a<Object> invoke(Object value) {
            Intrinsics.m19859f(value, "value");
            return new a(new C7577c(value));
        }
    }

    static {
        DIRuntime dIRuntime = new DIRuntime(a.f18985e, b.f18986e, c.f18987e);
        KitLogging.m22537a();
        f18984a = dIRuntime;
    }

    /* JADX INFO: renamed from: a */
    public static final DIRuntime m22527a() {
        return f18984a;
    }
}
