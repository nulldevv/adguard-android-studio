package p315e;

import p323e7.Lazy5;
import p323e7.LazyJVM;
import p407m3.C9593m;
import p488t7.InterfaceC10177a;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Lambda;
import p569l3.Function2;

/* JADX INFO: renamed from: e.a, reason: use source file name */
/* JADX INFO: compiled from: AdguardApplication.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0006\"\u001b\u0010\u0005\u001a\u00020\u00008BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0001\u0010\u0002\u001a\u0004\b\u0003\u0010\u0004¨\u0006\u0006"}, m34209d2 = {"Lm3/m;", "a", "Le7/g;", "b", "()Lm3/m;", "processThreading", "base_mobileRelease"}, m34210k = 2, m34211mv = {1, 9, 0})
public final class AdguardApplication2 {

    /* JADX INFO: renamed from: a */
    public static final Lazy5 f27265a = LazyJVM.m27662b(a.f27266e);

    /* JADX INFO: renamed from: e.a$a */
    /* JADX INFO: compiled from: AdguardApplication.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Lm3/m;", "a", "()Lm3/m;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class a extends Lambda implements InterfaceC10177a<C9593m> {

        /* JADX INFO: renamed from: e */
        public static final a f27266e = new a();

        public a() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final C9593m invoke() {
            return new C9593m(Function2.m34361a());
        }
    }

    /* JADX INFO: renamed from: b */
    public static final C9593m m27549b() {
        return (C9593m) f27265a.getValue();
    }
}
