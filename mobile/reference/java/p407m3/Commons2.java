package p407m3;

import p157P6.Scheduler2;
import p294c7.Schedulers2;
import p323e7.Lazy5;
import p323e7.LazyJVM;
import p488t7.InterfaceC10177a;
import p506v3.DI;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: m3.j, reason: use source file name */
/* JADX INFO: compiled from: Commons.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\"\u001b\u0010\u0004\u001a\u00020\u00008@X\u0080\u0084\u0002¢\u0006\f\n\u0004\b\u0001\u0010\u0002\u001a\u0004\b\u0001\u0010\u0003\"\u001a\u0010\t\u001a\u00020\u00058\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b¨\u0006\n"}, m34209d2 = {"LP6/g;", "a", "Le7/g;", "()LP6/g;", "scheduler", "Lm3/r;", "b", "Lm3/r;", "()Lm3/r;", "terminator", "common_release"}, m34210k = 2, m34211mv = {1, 9, 0})
public final class Commons2 {

    /* JADX INFO: renamed from: a */
    public static final Lazy5 f37309a = LazyJVM.m27662b(a.f37311e);

    /* JADX INFO: renamed from: b */
    public static final Commons3 f37310b = new Commons3();

    /* JADX INFO: renamed from: m3.j$a */
    /* JADX INFO: compiled from: Commons.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"LP6/g;", "a", "()LP6/g;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class a extends Lambda implements InterfaceC10177a<Scheduler2> {

        /* JADX INFO: renamed from: e */
        public static final a f37311e = new a();

        public a() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Scheduler2 invoke() {
            return Schedulers2.m16384a(JavaExecutorServiceView2.m35063a(((Threading) DI.f41138a.m39276f(Reflection.m34216b(Threading.class), null)).mo34955c("butlers-scheduler", 3)));
        }
    }

    /* JADX INFO: renamed from: a */
    public static final Scheduler2 m35023a() {
        return (Scheduler2) f37309a.getValue();
    }

    /* JADX INFO: renamed from: b */
    public static final Commons3 m35024b() {
        return f37310b;
    }
}
