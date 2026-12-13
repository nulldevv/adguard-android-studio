package p569l3;

import p026C5.C0280c;
import p488t7.InterfaceC10177a;
import p506v3.DIRuntime;
import p530x5.C10623x;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.functions.Function2;
import p568kotlin.jvm.internal.FunctionReferenceImpl;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: l3.a, reason: use source file name */
/* JADX INFO: compiled from: KitDIRuntime.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0005\"\u0017\u0010\u0004\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\b\u0001\u0010\u0002\u001a\u0004\b\u0001\u0010\u0003¨\u0006\u0005"}, m34209d2 = {"Lv3/h;", "a", "Lv3/h;", "()Lv3/h;", "kitDIRuntime", "common_release"}, m34210k = 2, m34211mv = {1, 9, 0})
public final class KitDIRuntime {

    /* JADX INFO: renamed from: a */
    public static final DIRuntime f36950a;

    /* JADX INFO: renamed from: l3.a$a */
    /* JADX INFO: compiled from: KitDIRuntime.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u000e\u0010\u0003\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00000\u0002H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"", "lock", "Lkotlin/Function0;", "block", "a", "(Ljava/lang/Object;Lt7/a;)Ljava/lang/Object;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class a extends Lambda implements Function2<Object, InterfaceC10177a<? extends Object>, Object> {

        /* JADX INFO: renamed from: e */
        public static final a f36951e = new a();

        public a() {
            super(2);
        }

        @Override // p568kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object mo40893invoke(Object lock, InterfaceC10177a<? extends Object> block) {
            Object objInvoke;
            Intrinsics3.m34267g(lock, "lock");
            Intrinsics3.m34267g(block, "block");
            synchronized (lock) {
                objInvoke = block.invoke();
            }
            return objInvoke;
        }
    }

    /* JADX INFO: renamed from: l3.a$b */
    /* JADX INFO: compiled from: KitDIRuntime.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class b extends FunctionReferenceImpl implements Function1<Object, Integer> {

        /* JADX INFO: renamed from: e */
        public static final b f36952e = new b();

        public b() {
            super(1, C10623x.class, "getTypeHash", "getTypeHash(Ljava/lang/Object;)I", 1);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p568kotlin.jvm.functions.Function1
        public final Integer invoke(Object p10) {
            Intrinsics3.m34267g(p10, "p0");
            return Integer.valueOf(C10623x.m39962a(p10));
        }
    }

    /* JADX INFO: renamed from: l3.a$c */
    /* JADX INFO: compiled from: KitDIRuntime.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00000\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "value", "Lkotlin/Function0;", "a", "(Ljava/lang/Object;)Lt7/a;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class c extends Lambda implements Function1<Object, InterfaceC10177a<? extends Object>> {

        /* JADX INFO: renamed from: e */
        public static final c f36953e = new c();

        /* JADX INFO: renamed from: l3.a$c$a */
        /* JADX INFO: compiled from: KitDIRuntime.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0000\n\u0000\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\n¢\u0006\u0002\b\u0002"}, m34209d2 = {"<anonymous>", "", "invoke"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
        public static final class a extends Lambda implements InterfaceC10177a<Object> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ C0280c<Object> f36954e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(C0280c<Object> c0280c) {
                super(0);
                this.f36954e = c0280c;
            }

            @Override // p488t7.InterfaceC10177a
            public final Object invoke() {
                return this.f36954e.m1369a();
            }
        }

        public c() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC10177a<Object> invoke(Object value) {
            Intrinsics3.m34267g(value, "value");
            return new a(new C0280c(value));
        }
    }

    static {
        DIRuntime dIRuntime = new DIRuntime(a.f36951e, b.f36952e, c.f36953e);
        KitLogging.m34358a();
        f36950a = dIRuntime;
    }

    /* JADX INFO: renamed from: a */
    public static final DIRuntime m34348a() {
        return f36950a;
    }
}
