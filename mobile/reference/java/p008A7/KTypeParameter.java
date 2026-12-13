package p008A7;

import ch.qos.logback.core.joran.action.Action;
import java.util.List;
import p568kotlin.Metadata;

/* JADX INFO: renamed from: A7.o, reason: use source file name */
/* JADX INFO: compiled from: KTypeParameter.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\bg\u0018\u00002\u00020\u0001R\u0014\u0010\u0005\u001a\u00020\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068&X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0014\u0010\u000e\u001a\u00020\u000b8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\r¨\u0006\u000f"}, m34209d2 = {"LA7/o;", "LA7/d;", "", "getName", "()Ljava/lang/String;", Action.NAME_ATTRIBUTE, "", "LA7/n;", "getUpperBounds", "()Ljava/util/List;", "upperBounds", "LA7/q;", "n", "()LA7/q;", "variance", "kotlin-stdlib"}, m34210k = 1, m34211mv = {1, 9, 0})
public interface KTypeParameter extends KClassifier {
    String getName();

    List<KType> getUpperBounds();

    /* JADX INFO: renamed from: n */
    KVariance mo230n();
}
