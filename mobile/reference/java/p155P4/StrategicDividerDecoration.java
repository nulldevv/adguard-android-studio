package p155P4;

import android.content.Context;
import ch.qos.logback.core.CoreConstants;
import java.util.List;
import p323e7.Tuples;
import p557N4.AbstractC1350S;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.functions.Function2;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: P4.b, reason: use source file name */
/* JADX INFO: compiled from: StrategicDividerDecoration.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B½\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0018\u0010\u0007\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0002\b\u0003\u0018\u00010\u00060\u0004\u0012\u001c\b\u0002\u0010\n\u001a\u0016\u0012\u0010\u0012\u000e\u0012\n\b\u0001\u0012\u0006\u0012\u0002\b\u00030\u00060\t\u0018\u00010\b\u0012\u001c\b\u0002\u0010\u000b\u001a\u0016\u0012\u0010\u0012\u000e\u0012\n\b\u0001\u0012\u0006\u0012\u0002\b\u00030\u00060\t\u0018\u00010\b\u00124\b\u0002\u0010\r\u001a.\u0012(\u0012&\u0012\u0010\u0012\u000e\u0012\n\b\u0001\u0012\u0006\u0012\u0002\b\u00030\u00060\t\u0012\u0010\u0012\u000e\u0012\n\b\u0001\u0012\u0006\u0012\u0002\b\u00030\u00060\t0\f\u0018\u00010\b\u0012 \b\u0002\u0010\u0010\u001a\u001a\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0006\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, m34209d2 = {"LP4/b;", "LP4/a;", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "Lkotlin/Function1;", "", "LN4/S;", "getEntityForView", "", "Ljava/lang/Class;", "hideUnderEntityTypesList", "hideOnEntityTypesList", "Le7/n;", "hideBetweenEntityTypesList", "Lkotlin/Function2;", "", "hideIfLambda", "<init>", "(Landroid/content/Context;Lkotlin/jvm/functions/Function1;Ljava/util/List;Ljava/util/List;Ljava/util/List;Lkotlin/jvm/functions/Function2;)V", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class StrategicDividerDecoration extends DividerDecoration2 {

    /* JADX INFO: renamed from: P4.b$a */
    /* JADX INFO: compiled from: StrategicDividerDecoration.kt */
    @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u0006\u0012\u0002\b\u00030\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"LN4/S;", "", "position", "", "a", "(LN4/S;I)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class a extends Lambda implements Function2<AbstractC1350S<?>, Integer, Boolean> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ List<Class<? extends AbstractC1350S<?>>> f8326e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Function1<Integer, AbstractC1350S<?>> f8327i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ Function2<AbstractC1350S<?>, Integer, Boolean> f8328j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ List<Class<? extends AbstractC1350S<?>>> f8329k;

        /* JADX INFO: renamed from: l */
        public final /* synthetic */ List<Tuples<Class<? extends AbstractC1350S<?>>, Class<? extends AbstractC1350S<?>>>> f8330l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(List<? extends Class<? extends AbstractC1350S<?>>> list, Function1<? super Integer, ? extends AbstractC1350S<?>> function1, Function2<? super AbstractC1350S<?>, ? super Integer, Boolean> function2, List<? extends Class<? extends AbstractC1350S<?>>> list2, List<? extends Tuples<? extends Class<? extends AbstractC1350S<?>>, ? extends Class<? extends AbstractC1350S<?>>>> list3) {
            super(2);
            this.f8326e = list;
            this.f8327i = function1;
            this.f8328j = function2;
            this.f8329k = list2;
            this.f8330l = list3;
        }

        /* JADX INFO: renamed from: a */
        public final Boolean m9611a(AbstractC1350S<?> hideIf, int i10) {
            Intrinsics3.m34267g(hideIf, "$this$hideIf");
            Class<?> cls = hideIf.getClass();
            List<Class<? extends AbstractC1350S<?>>> list = this.f8326e;
            if (list != null && list.contains(cls)) {
                return Boolean.TRUE;
            }
            AbstractC1350S<?> abstractC1350SInvoke = this.f8327i.invoke(Integer.valueOf(i10 + 1));
            if (abstractC1350SInvoke != null) {
                List<Class<? extends AbstractC1350S<?>>> list2 = this.f8329k;
                List<Tuples<Class<? extends AbstractC1350S<?>>, Class<? extends AbstractC1350S<?>>>> list3 = this.f8330l;
                Class<?> cls2 = abstractC1350SInvoke.getClass();
                if (list2 != null && list2.contains(cls2)) {
                    return Boolean.TRUE;
                }
                if ((list3 != null && list3.contains(new Tuples(cls, cls2))) || (list3 != null && list3.contains(new Tuples(cls2, cls)))) {
                    return Boolean.TRUE;
                }
            }
            Function2<AbstractC1350S<?>, Integer, Boolean> function2 = this.f8328j;
            return (function2 == null || !function2.mo40893invoke(hideIf, Integer.valueOf(i10)).booleanValue()) ? Boolean.FALSE : Boolean.TRUE;
        }

        @Override // p568kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ Boolean mo40893invoke(AbstractC1350S<?> abstractC1350S, Integer num) {
            return m9611a(abstractC1350S, num.intValue());
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StrategicDividerDecoration(Context context, Function1<? super Integer, ? extends AbstractC1350S<?>> getEntityForView, List<? extends Class<? extends AbstractC1350S<?>>> list, List<? extends Class<? extends AbstractC1350S<?>>> list2, List<? extends Tuples<? extends Class<? extends AbstractC1350S<?>>, ? extends Class<? extends AbstractC1350S<?>>>> list3, Function2<? super AbstractC1350S<?>, ? super Integer, Boolean> function2) {
        super(context, getEntityForView, new a(list, getEntityForView, function2, list2, list3));
        Intrinsics3.m34267g(context, "context");
        Intrinsics3.m34267g(getEntityForView, "getEntityForView");
    }
}
