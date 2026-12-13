package p402p2;

import p016B6.InterfaceC0107a;
import p213X5.Scheduler2;
import p356k6.Schedulers2;
import p376m6.Lazy5;
import p376m6.LazyJVM;
import p492y2.DI;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Lambda;
import p522kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: p2.i, reason: use source file name */
/* JADX INFO: compiled from: Commons.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\"\u001b\u0010\u0004\u001a\u00020\u00008@X\u0080\u0084\u0002¢\u0006\f\n\u0004\b\u0001\u0010\u0002\u001a\u0004\b\u0001\u0010\u0003\"\u001a\u0010\t\u001a\u00020\u00058\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b¨\u0006\n"}, m19802d2 = {"LX5/g;", "a", "Lm6/g;", "()LX5/g;", "scheduler", "Lp2/q;", "b", "Lp2/q;", "()Lp2/q;", "terminator", "common_release"}, m19803k = 2, m19804mv = {1, 9, 0})
public final class Commons4 {

    /* JADX INFO: renamed from: a */
    public static final Lazy5 f19374a = LazyJVM.m21605a(a.f19376e);

    /* JADX INFO: renamed from: b */
    public static final Commons5 f19375b = new Commons5();

    /* JADX INFO: renamed from: p2.i$a */
    /* JADX INFO: compiled from: Commons.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"LX5/g;", "a", "()LX5/g;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class a extends Lambda implements InterfaceC0107a<Scheduler2> {

        /* JADX INFO: renamed from: e */
        public static final a f19376e = new a();

        public a() {
            super(0);
        }

        @Override // p016B6.InterfaceC0107a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Scheduler2 invoke() {
            return Schedulers2.m19754a(JavaExecutorServiceView2.m23080a(((Threading) DI.f21784a.m26163f(Reflection.m19809b(Threading.class), null)).mo22974c("butlers-scheduler", 3)));
        }
    }

    /* JADX INFO: renamed from: a */
    public static final Scheduler2 m23040a() {
        return (Scheduler2) f19374a.getValue();
    }

    /* JADX INFO: renamed from: b */
    public static final Commons5 m23041b() {
        return f19375b;
    }
}
