package p090K;

import java.util.List;
import p081J.Category;
import p081J.DataToImpEx;
import p522kotlin.Metadata;

/* JADX INFO: renamed from: K.a, reason: use source file name */
/* JADX INFO: compiled from: CategorizationAssistant.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\bf\u0018\u00002\u00020\u0001J\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0006\u0010\u0007J%\u0010\n\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u00022\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H&¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, m19802d2 = {"LK/a;", "", "LJ/c;", "data", "", "LJ/a;", "b", "(LJ/c;)Ljava/util/List;", "oldData", "enabledCategories", "a", "(LJ/c;Ljava/util/List;)LJ/c;", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public interface CategorizationAssistant {
    /* JADX INFO: renamed from: a */
    DataToImpEx mo3174a(DataToImpEx oldData, List<? extends Category> enabledCategories);

    /* JADX INFO: renamed from: b */
    List<Category> mo3175b(DataToImpEx data);
}
