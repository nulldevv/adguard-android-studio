package p557N4;

import java.util.List;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: N4.L, reason: use source file name */
/* JADX INFO: compiled from: PlaceholderHandler.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0017\u0018\u00002\u00020\u0001B\u0015\b\u0004\u0012\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002¢\u0006\u0004\b\u0004\u0010\u0005J+\u0010\u000b\u001a\u00020\n2\u001c\u0010\t\u001a\u0018\u0012\u000e\u0012\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\u0004\b\u000b\u0010\fR\u001e\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u00028\u0014X\u0094\u0004¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\r\u0010\u000fR8\u0010\u0014\u001a\u0018\u0012\u000e\u0012\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00068\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012\"\u0004\b\u0013\u0010\f¨\u0006\u0015"}, m34209d2 = {"LN4/L;", "", "LN4/S;", "placeholderEntity", "<init>", "(LN4/S;)V", "Lkotlin/Function1;", "", "", "lambda", "Le7/E;", "c", "(Lkotlin/jvm/functions/Function1;)V", "a", "LN4/S;", "()LN4/S;", "b", "Lkotlin/jvm/functions/Function1;", "()Lkotlin/jvm/functions/Function1;", "setShowIfLambda", "showIfLambda", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public class PlaceholderHandler {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final AbstractC1350S<?> placeholderEntity;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public Function1<? super List<? extends AbstractC1350S<?>>, Boolean> showIfLambda;

    /* JADX INFO: renamed from: N4.L$a */
    /* JADX INFO: compiled from: PlaceholderHandler.kt */
    @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\u0010\u0010\u0002\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"", "LN4/S;", "it", "", "a", "(Ljava/util/List;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class a extends Lambda implements Function1<List<? extends AbstractC1350S<?>>, Boolean> {

        /* JADX INFO: renamed from: e */
        public static final a f7405e = new a();

        public a() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(List<? extends AbstractC1350S<?>> it) {
            Intrinsics3.m34267g(it, "it");
            return Boolean.valueOf(it.isEmpty());
        }
    }

    public PlaceholderHandler(AbstractC1350S<?> placeholderEntity) {
        Intrinsics3.m34267g(placeholderEntity, "placeholderEntity");
        this.placeholderEntity = placeholderEntity;
        this.showIfLambda = a.f7405e;
    }

    /* JADX INFO: renamed from: a */
    public AbstractC1350S<?> mo8587a() {
        return this.placeholderEntity;
    }

    /* JADX INFO: renamed from: b */
    public final Function1<List<? extends AbstractC1350S<?>>, Boolean> m8588b() {
        return this.showIfLambda;
    }

    /* JADX INFO: renamed from: c */
    public final void m8589c(Function1<? super List<? extends AbstractC1350S<?>>, Boolean> lambda) {
        Intrinsics3.m34267g(lambda, "lambda");
        this.showIfLambda = lambda;
    }
}
