package p557N4;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.util.List;
import p323e7.Unit;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.functions.Function2;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: N4.U, reason: use source file name */
/* JADX INFO: compiled from: SearchHandlers.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\t\b\u0017\u0018\u00002\u00020\u0001B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003J+\u0010\n\u001a\u00020\t2\u001c\u0010\b\u001a\u0018\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0005\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0004¢\u0006\u0004\b\n\u0010\u000bJ-\u0010\u0010\u001a\u00020\t2\n\u0010\f\u001a\u0006\u0012\u0002\b\u00030\u00052\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\t0\r¢\u0006\u0004\b\u0010\u0010\u0011J+\u0010\u0013\u001a\u00020\t2\u001c\u0010\b\u001a\u0018\u0012\u000e\u0012\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00050\u0012\u0012\u0004\u0012\u00020\t0\r¢\u0006\u0004\b\u0013\u0010\u0014J!\u0010\u0016\u001a\u00020\t2\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\t0\r¢\u0006\u0004\b\u0016\u0010\u0014R8\u0010\u001b\u001a\u0018\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0005\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u00048\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u000bR$\u0010\"\u001a\u0004\u0018\u00010\u001c8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R:\u0010(\u001a\u001a\u0012\u000e\u0012\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00050\u0012\u0012\u0004\u0012\u00020\t\u0018\u00010\r8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010\u0014R$\u0010/\u001a\u0004\u0018\u00010)8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010*\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R:\u00101\u001a\u001a\u0012\u000e\u0012\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00050\u0012\u0012\u0004\u0012\u00020\t\u0018\u00010\r8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010$\u001a\u0004\b#\u0010&\"\u0004\b0\u0010\u0014¨\u00062"}, m34209d2 = {"LN4/U;", "", "<init>", "()V", "Lkotlin/Function2;", "LN4/S;", "", "", "lambda", "Le7/E;", "b", "(Lkotlin/jvm/functions/Function2;)V", "placeholderEntity", "Lkotlin/Function1;", "LN4/L;", "block", "h", "(LN4/S;Lkotlin/jvm/functions/Function1;)V", "", IntegerTokenConverter.CONVERTER_KEY, "(Lkotlin/jvm/functions/Function1;)V", "LN4/V;", "a", "Lkotlin/jvm/functions/Function2;", DateTokenConverter.CONVERTER_KEY, "()Lkotlin/jvm/functions/Function2;", "setFilterLambda", "filterLambda", "LN4/h;", "LN4/h;", "e", "()LN4/h;", "setPlaceholderHandler", "(LN4/h;)V", "placeholderHandler", "c", "Lkotlin/jvm/functions/Function1;", "f", "()Lkotlin/jvm/functions/Function1;", "setPostProcessingLambda", "postProcessingLambda", "LN4/j;", "LN4/j;", "g", "()LN4/j;", "setTransformHandler", "(LN4/j;)V", "transformHandler", "setBeforeStockSavingLambda", "beforeStockSavingLambda", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public class SearchHandlers {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public Function2<? super AbstractC1350S<?>, ? super String, Boolean> filterLambda = a.f7476e;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public PlaceholderHandler2 placeholderHandler;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public Function1<? super List<AbstractC1350S<?>>, Unit> postProcessingLambda;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public SearchTransformHandlers2 transformHandler;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public Function1<? super List<AbstractC1350S<?>>, Unit> beforeStockSavingLambda;

    /* JADX INFO: renamed from: N4.U$a */
    /* JADX INFO: compiled from: SearchHandlers.kt */
    @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u0006\u0012\u0002\b\u00030\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"LN4/S;", "", "it", "", "a", "(LN4/S;Ljava/lang/String;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class a extends Lambda implements Function2<AbstractC1350S<?>, String, Boolean> {

        /* JADX INFO: renamed from: e */
        public static final a f7476e = new a();

        public a() {
            super(2);
        }

        @Override // p568kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean mo40893invoke(AbstractC1350S<?> abstractC1350S, String it) {
            Intrinsics3.m34267g(abstractC1350S, "$this$null");
            Intrinsics3.m34267g(it, "it");
            return Boolean.TRUE;
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m8665a(Function1<? super SearchTransformHandlers, Unit> lambda) {
        Intrinsics3.m34267g(lambda, "lambda");
        SearchTransformHandlers2 searchTransformHandlers2 = new SearchTransformHandlers2();
        lambda.invoke(searchTransformHandlers2);
        this.transformHandler = searchTransformHandlers2;
    }

    /* JADX INFO: renamed from: b */
    public final void m8666b(Function2<? super AbstractC1350S<?>, ? super String, Boolean> lambda) {
        Intrinsics3.m34267g(lambda, "lambda");
        this.filterLambda = lambda;
    }

    /* JADX INFO: renamed from: c */
    public final Function1<List<AbstractC1350S<?>>, Unit> m8667c() {
        return this.beforeStockSavingLambda;
    }

    /* JADX INFO: renamed from: d */
    public final Function2<AbstractC1350S<?>, String, Boolean> m8668d() {
        return this.filterLambda;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final PlaceholderHandler2 getPlaceholderHandler() {
        return this.placeholderHandler;
    }

    /* JADX INFO: renamed from: f */
    public final Function1<List<AbstractC1350S<?>>, Unit> m8670f() {
        return this.postProcessingLambda;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final SearchTransformHandlers2 getTransformHandler() {
        return this.transformHandler;
    }

    /* JADX INFO: renamed from: h */
    public final void m8672h(AbstractC1350S<?> placeholderEntity, Function1<? super PlaceholderHandler, Unit> block) {
        Intrinsics3.m34267g(placeholderEntity, "placeholderEntity");
        Intrinsics3.m34267g(block, "block");
        PlaceholderHandler2 placeholderHandler2 = new PlaceholderHandler2(placeholderEntity);
        block.invoke(placeholderHandler2);
        this.placeholderHandler = placeholderHandler2;
    }

    /* JADX INFO: renamed from: i */
    public final void m8673i(Function1<? super List<AbstractC1350S<?>>, Unit> lambda) {
        Intrinsics3.m34267g(lambda, "lambda");
        this.postProcessingLambda = lambda;
    }
}
