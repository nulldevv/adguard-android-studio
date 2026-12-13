package p289e;

import p016B6.InterfaceC0107a;
import p376m6.Lazy5;
import p376m6.LazyJVM;
import p402p2.C6871l;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Lambda;
import p523o2.Function2;

/* JADX INFO: renamed from: e.a, reason: use source file name */
/* JADX INFO: compiled from: AdguardApplication.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0006\"\u001b\u0010\u0005\u001a\u00020\u00008BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0001\u0010\u0002\u001a\u0004\b\u0003\u0010\u0004¨\u0006\u0006"}, m19802d2 = {"Lp2/l;", "a", "Lm6/g;", "b", "()Lp2/l;", "processThreading", "base_tvRelease"}, m19803k = 2, m19804mv = {1, 9, 0})
public final class AdguardApplication2 {

    /* JADX INFO: renamed from: a */
    public static final Lazy5 f12190a = LazyJVM.m21605a(a.f12191e);

    /* JADX INFO: renamed from: e.a$a */
    /* JADX INFO: compiled from: AdguardApplication.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lp2/l;", "a", "()Lp2/l;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class a extends Lambda implements InterfaceC0107a<C6871l> {

        /* JADX INFO: renamed from: e */
        public static final a f12191e = new a();

        public a() {
            super(0);
        }

        @Override // p016B6.InterfaceC0107a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final C6871l invoke() {
            return new C6871l(Function2.m22540a());
        }
    }

    /* JADX INFO: renamed from: b */
    public static final C6871l m14437b() {
        return (C6871l) f12190a.getValue();
    }
}
