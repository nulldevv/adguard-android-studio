package p461r2;

import p139N8.Strings2;
import p557N4.AbstractC1350S;
import p557N4.SearchHandlers;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function2;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: r2.c, reason: use source file name */
/* JADX INFO: compiled from: SearchQueryNormalization.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\"\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0015\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a/\u0010\n\u001a\u00020\t*\u00020\u00042\u001c\u0010\b\u001a\u0018\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0006\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, m34209d2 = {"", "query", "b", "(Ljava/lang/String;)Ljava/lang/String;", "LN4/U;", "Lkotlin/Function2;", "LN4/S;", "", "matcher", "Le7/E;", "a", "(LN4/U;Lkotlin/jvm/functions/Function2;)V", "base_mobileRelease"}, m34210k = 2, m34211mv = {1, 9, 0})
public final class SearchQueryNormalization {

    /* JADX INFO: renamed from: r2.c$a */
    /* JADX INFO: compiled from: SearchQueryNormalization.kt */
    @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u0006\u0012\u0002\b\u00030\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"LN4/S;", "", "query", "", "a", "(LN4/S;Ljava/lang/String;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class a extends Lambda implements Function2<AbstractC1350S<?>, String, Boolean> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Function2<AbstractC1350S<?>, String, Boolean> f39537e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(Function2<? super AbstractC1350S<?>, ? super String, Boolean> function2) {
            super(2);
            this.f39537e = function2;
        }

        @Override // p568kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean mo40893invoke(AbstractC1350S<?> filter, String query) {
            Intrinsics3.m34267g(filter, "$this$filter");
            Intrinsics3.m34267g(query, "query");
            return this.f39537e.mo40893invoke(filter, SearchQueryNormalization.m37726b(query));
        }
    }

    /* JADX INFO: renamed from: a */
    public static final void m37725a(SearchHandlers searchHandlers, Function2<? super AbstractC1350S<?>, ? super String, Boolean> matcher) {
        Intrinsics3.m34267g(searchHandlers, "<this>");
        Intrinsics3.m34267g(matcher, "matcher");
        searchHandlers.m8666b(new a(matcher));
    }

    /* JADX INFO: renamed from: b */
    public static final String m37726b(String query) {
        Intrinsics3.m34267g(query, "query");
        return Strings2.m9047d1(query, ' ');
    }
}
