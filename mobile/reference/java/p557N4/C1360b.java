package p557N4;

import android.view.View;
import p323e7.Unit;
import p363i3.C8500g;
import p488t7.InterfaceC10191o;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: N4.b */
/* JADX INFO: compiled from: RecyclerEntities.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m34209d2 = {"LN4/b;", "LN4/S;", "<init>", "()V", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class C1360b extends AbstractC1350S<C1360b> {

    /* JADX INFO: renamed from: N4.b$a */
    /* JADX INFO: compiled from: RecyclerEntities.kt */
    @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"LN4/e0$a;", "LN4/e0;", "Landroid/view/View;", "<anonymous parameter 0>", "LN4/P$b;", "LN4/P;", "<anonymous parameter 1>", "Le7/E;", "a", "(LN4/e0$a;Landroid/view/View;LN4/P$b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class a extends Lambda implements InterfaceC10191o<UniversalViewHolder.a, View, RecyclerAdapter.b, Unit> {

        /* JADX INFO: renamed from: e */
        public static final a f7549e = new a();

        public a() {
            super(3);
        }

        /* JADX INFO: renamed from: a */
        public final void m8753a(UniversalViewHolder.a aVar, View view, RecyclerAdapter.b bVar) {
            Intrinsics3.m34267g(aVar, "$this$null");
            Intrinsics3.m34267g(view, "<anonymous parameter 0>");
            Intrinsics3.m34267g(bVar, "<anonymous parameter 1>");
        }

        @Override // p488t7.InterfaceC10191o
        public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, View view, RecyclerAdapter.b bVar) {
            m8753a(aVar, view, bVar);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: N4.b$b */
    /* JADX INFO: compiled from: RecyclerEntities.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"LN4/b;", "it", "", "a", "(LN4/b;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class b extends Lambda implements Function1<C1360b, Boolean> {

        /* JADX INFO: renamed from: e */
        public static final b f7550e = new b();

        public b() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(C1360b it) {
            Intrinsics3.m34267g(it, "it");
            return Boolean.TRUE;
        }
    }

    /* JADX INFO: renamed from: N4.b$c */
    /* JADX INFO: compiled from: RecyclerEntities.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"LN4/b;", "it", "", "a", "(LN4/b;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class c extends Lambda implements Function1<C1360b, Boolean> {

        /* JADX INFO: renamed from: e */
        public static final c f7551e = new c();

        public c() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(C1360b it) {
            Intrinsics3.m34267g(it, "it");
            return Boolean.TRUE;
        }
    }

    public C1360b() {
        super(C8500g.f33275b, a.f7549e, null, b.f7550e, c.f7551e, false, 4, null);
    }
}
