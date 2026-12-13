package p121N3;

import android.content.Context;
import ch.qos.logback.core.CoreConstants;
import java.util.List;
import p376m6.Tuples;
import p511L3.RecyclerEntities3;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.functions.Function2;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: N3.b, reason: use source file name */
/* JADX INFO: compiled from: StrategicDividerDecoration.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B½\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0018\u0010\u0007\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0002\b\u0003\u0018\u00010\u00060\u0004\u0012\u001c\b\u0002\u0010\n\u001a\u0016\u0012\u0010\u0012\u000e\u0012\n\b\u0001\u0012\u0006\u0012\u0002\b\u00030\u00060\t\u0018\u00010\b\u0012\u001c\b\u0002\u0010\u000b\u001a\u0016\u0012\u0010\u0012\u000e\u0012\n\b\u0001\u0012\u0006\u0012\u0002\b\u00030\u00060\t\u0018\u00010\b\u00124\b\u0002\u0010\r\u001a.\u0012(\u0012&\u0012\u0010\u0012\u000e\u0012\n\b\u0001\u0012\u0006\u0012\u0002\b\u00030\u00060\t\u0012\u0010\u0012\u000e\u0012\n\b\u0001\u0012\u0006\u0012\u0002\b\u00030\u00060\t0\f\u0018\u00010\b\u0012 \b\u0002\u0010\u0010\u001a\u001a\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0006\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, m19802d2 = {"LN3/b;", "LN3/a;", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "Lkotlin/Function1;", "", "LL3/p;", "getEntityForView", "", "Ljava/lang/Class;", "hideUnderEntityTypesList", "hideOnEntityTypesList", "Lm6/n;", "hideBetweenEntityTypesList", "Lkotlin/Function2;", "", "hideIfLambda", "<init>", "(Landroid/content/Context;Lkotlin/jvm/functions/Function1;Ljava/util/List;Ljava/util/List;Ljava/util/List;Lkotlin/jvm/functions/Function2;)V", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class StrategicDividerDecoration extends DividerDecoration2 {

    /* JADX INFO: renamed from: N3.b$a */
    /* JADX INFO: compiled from: StrategicDividerDecoration.kt */
    @Metadata(m19801d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u0006\u0012\u0002\b\u00030\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m19802d2 = {"LL3/p;", "", "position", "", "a", "(LL3/p;I)Ljava/lang/Boolean;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class a extends Lambda implements Function2<RecyclerEntities3<?>, Integer, Boolean> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ List<Class<? extends RecyclerEntities3<?>>> f3796e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Function1<Integer, RecyclerEntities3<?>> f3797i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ Function2<RecyclerEntities3<?>, Integer, Boolean> f3798j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ List<Class<? extends RecyclerEntities3<?>>> f3799k;

        /* JADX INFO: renamed from: l */
        public final /* synthetic */ List<Tuples<Class<? extends RecyclerEntities3<?>>, Class<? extends RecyclerEntities3<?>>>> f3800l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(List<? extends Class<? extends RecyclerEntities3<?>>> list, Function1<? super Integer, ? extends RecyclerEntities3<?>> function1, Function2<? super RecyclerEntities3<?>, ? super Integer, Boolean> function2, List<? extends Class<? extends RecyclerEntities3<?>>> list2, List<? extends Tuples<? extends Class<? extends RecyclerEntities3<?>>, ? extends Class<? extends RecyclerEntities3<?>>>> list3) {
            super(2);
            this.f3796e = list;
            this.f3797i = function1;
            this.f3798j = function2;
            this.f3799k = list2;
            this.f3800l = list3;
        }

        /* JADX INFO: renamed from: a */
        public final Boolean m4539a(RecyclerEntities3<?> hideIf, int i9) {
            Intrinsics.m19859f(hideIf, "$this$hideIf");
            Class<?> cls = hideIf.getClass();
            List<Class<? extends RecyclerEntities3<?>>> list = this.f3796e;
            if (list != null && list.contains(cls)) {
                return Boolean.TRUE;
            }
            RecyclerEntities3<?> recyclerEntities3Invoke = this.f3797i.invoke(Integer.valueOf(i9 + 1));
            if (recyclerEntities3Invoke != null) {
                List<Class<? extends RecyclerEntities3<?>>> list2 = this.f3799k;
                List<Tuples<Class<? extends RecyclerEntities3<?>>, Class<? extends RecyclerEntities3<?>>>> list3 = this.f3800l;
                Class<?> cls2 = recyclerEntities3Invoke.getClass();
                if (list2 != null && list2.contains(cls2)) {
                    return Boolean.TRUE;
                }
                if ((list3 != null && list3.contains(new Tuples(cls, cls2))) || (list3 != null && list3.contains(new Tuples(cls2, cls)))) {
                    return Boolean.TRUE;
                }
            }
            Function2<RecyclerEntities3<?>, Integer, Boolean> function2 = this.f3798j;
            return (function2 == null || !function2.mo26418invoke(hideIf, Integer.valueOf(i9)).booleanValue()) ? Boolean.FALSE : Boolean.TRUE;
        }

        @Override // p522kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ Boolean mo26418invoke(RecyclerEntities3<?> recyclerEntities3, Integer num) {
            return m4539a(recyclerEntities3, num.intValue());
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StrategicDividerDecoration(Context context, Function1<? super Integer, ? extends RecyclerEntities3<?>> getEntityForView, List<? extends Class<? extends RecyclerEntities3<?>>> list, List<? extends Class<? extends RecyclerEntities3<?>>> list2, List<? extends Tuples<? extends Class<? extends RecyclerEntities3<?>>, ? extends Class<? extends RecyclerEntities3<?>>>> list3, Function2<? super RecyclerEntities3<?>, ? super Integer, Boolean> function2) {
        super(context, getEntityForView, new a(list, getEntityForView, function2, list2, list3));
        Intrinsics.m19859f(context, "context");
        Intrinsics.m19859f(getEntityForView, "getEntityForView");
    }
}
