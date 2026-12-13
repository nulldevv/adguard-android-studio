package p120M;

import java.util.List;
import p110L.Category;
import p110L.DataToImpEx;
import p568kotlin.Metadata;

/* JADX INFO: renamed from: M.a, reason: use source file name */
/* JADX INFO: compiled from: CategorizationAssistant.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\bf\u0018\u00002\u00020\u0001J\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0006\u0010\u0007J%\u0010\n\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u00022\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H&¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, m34209d2 = {"LM/a;", "", "LL/d;", "data", "", "LL/a;", "b", "(LL/d;)Ljava/util/List;", "oldData", "enabledCategories", "a", "(LL/d;Ljava/util/List;)LL/d;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public interface CategorizationAssistant {
    /* JADX INFO: renamed from: a */
    DataToImpEx mo7729a(DataToImpEx oldData, List<? extends Category> enabledCategories);

    /* JADX INFO: renamed from: b */
    List<Category> mo7730b(DataToImpEx data);
}
