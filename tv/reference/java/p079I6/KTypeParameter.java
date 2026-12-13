package p079I6;

import ch.qos.logback.core.joran.action.Action;
import java.util.List;
import p522kotlin.Metadata;

/* JADX INFO: renamed from: I6.o, reason: use source file name */
/* JADX INFO: compiled from: KTypeParameter.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\bg\u0018\u00002\u00020\u0001R\u0014\u0010\u0005\u001a\u00020\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068&X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0014\u0010\u000e\u001a\u00020\u000b8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\r¨\u0006\u000f"}, m19802d2 = {"LI6/o;", "LI6/d;", "", "getName", "()Ljava/lang/String;", Action.NAME_ATTRIBUTE, "", "LI6/n;", "getUpperBounds", "()Ljava/util/List;", "upperBounds", "LI6/q;", "m", "()LI6/q;", "variance", "kotlin-stdlib"}, m19803k = 1, m19804mv = {1, 9, 0})
public interface KTypeParameter extends KClassifier {
    String getName();

    List<KType> getUpperBounds();

    /* JADX INFO: renamed from: m */
    KVariance mo2462m();
}
