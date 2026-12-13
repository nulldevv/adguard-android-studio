package p511L3;

import android.view.View;
import p016B6.InterfaceC0121o;
import p362l2.C6506f;
import p376m6.Unit;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: L3.b, reason: use source file name */
/* JADX INFO: compiled from: RecyclerEntities.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m19802d2 = {"LL3/b;", "LL3/p;", "<init>", "()V", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class RecyclerEntities extends RecyclerEntities3<RecyclerEntities> {

    /* JADX INFO: renamed from: L3.b$a */
    /* JADX INFO: compiled from: RecyclerEntities.kt */
    @Metadata(m19801d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m19802d2 = {"LL3/v$a;", "LL3/v;", "Landroid/view/View;", "<anonymous parameter 0>", "LL3/n$b;", "LL3/n;", "<anonymous parameter 1>", "Lm6/E;", "a", "(LL3/v$a;Landroid/view/View;LL3/n$b;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class a extends Lambda implements InterfaceC0121o<UniversalViewHolder.a, View, RecyclerAdapter.b, Unit> {

        /* JADX INFO: renamed from: e */
        public static final a f2886e = new a();

        public a() {
            super(3);
        }

        /* JADX INFO: renamed from: a */
        public final void m3533a(UniversalViewHolder.a aVar, View view, RecyclerAdapter.b bVar) {
            Intrinsics.m19859f(aVar, "$this$null");
            Intrinsics.m19859f(view, "<anonymous parameter 0>");
            Intrinsics.m19859f(bVar, "<anonymous parameter 1>");
        }

        @Override // p016B6.InterfaceC0121o
        public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, View view, RecyclerAdapter.b bVar) {
            m3533a(aVar, view, bVar);
            return Unit.f18551a;
        }
    }

    /* JADX INFO: renamed from: L3.b$b */
    /* JADX INFO: compiled from: RecyclerEntities.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"LL3/b;", "it", "", "a", "(LL3/b;)Ljava/lang/Boolean;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class b extends Lambda implements Function1<RecyclerEntities, Boolean> {

        /* JADX INFO: renamed from: e */
        public static final b f2887e = new b();

        public b() {
            super(1);
        }

        @Override // p522kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(RecyclerEntities it) {
            Intrinsics.m19859f(it, "it");
            return Boolean.TRUE;
        }
    }

    /* JADX INFO: renamed from: L3.b$c */
    /* JADX INFO: compiled from: RecyclerEntities.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"LL3/b;", "it", "", "a", "(LL3/b;)Ljava/lang/Boolean;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class c extends Lambda implements Function1<RecyclerEntities, Boolean> {

        /* JADX INFO: renamed from: e */
        public static final c f2888e = new c();

        public c() {
            super(1);
        }

        @Override // p522kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(RecyclerEntities it) {
            Intrinsics.m19859f(it, "it");
            return Boolean.TRUE;
        }
    }

    public RecyclerEntities() {
        super(C6506f.f17074b, a.f2886e, null, b.f2887e, c.f2888e, false, 4, null);
    }
}
