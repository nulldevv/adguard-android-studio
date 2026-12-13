package p120N2;

import ch.qos.logback.core.joran.action.Action;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import java.util.Iterator;
import java.util.Set;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: N2.g, reason: use source file name */
/* JADX INFO: compiled from: ProductExperiment.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\"\n\u0002\b\u0007\bf\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\t\u001a\u00020\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\bR\u001a\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00040\n8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\fR\u0014\u0010\u0010\u001a\u00020\u00048&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, m19802d2 = {"LN2/g;", "", "", Action.NAME_ATTRIBUTE, "LN2/h;", "b", "(Ljava/lang/String;)LN2/h;", DateTokenConverter.CONVERTER_KEY, "()Ljava/lang/String;", "experimentName", "", "c", "()Ljava/util/Set;", "variants", "a", "()LN2/h;", "defaultVariant", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public interface ProductExperiment {

    /* JADX INFO: renamed from: N2.g$a */
    /* JADX INFO: compiled from: ProductExperiment.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public static final class a {
        /* JADX INFO: renamed from: a */
        public static ProductExperimentVariant m4533a(ProductExperiment productExperiment, String name) {
            Object next;
            Intrinsics.m19859f(name, "name");
            Iterator<T> it = productExperiment.mo4531c().iterator();
            while (it.hasNext()) {
                next = it.next();
                if (Intrinsics.m19854a(((ProductExperimentVariant) next).getName(), name)) {
                    return (ProductExperimentVariant) next;
                }
            }
            next = null;
            return (ProductExperimentVariant) next;
        }
    }

    /* JADX INFO: renamed from: a */
    ProductExperimentVariant mo4529a();

    /* JADX INFO: renamed from: b */
    ProductExperimentVariant mo4530b(String name);

    /* JADX INFO: renamed from: c */
    Set<ProductExperimentVariant> mo4531c();

    /* JADX INFO: renamed from: d */
    String mo4532d();
}
