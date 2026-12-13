package p104K3;

import ch.qos.logback.core.joran.action.Action;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import java.util.Iterator;
import java.util.Set;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: K3.g, reason: use source file name */
/* JADX INFO: compiled from: ProductExperiment.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\"\n\u0002\b\u0007\bf\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\t\u001a\u00020\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\bR\u001a\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00040\n8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\fR\u0014\u0010\u0010\u001a\u00020\u00048&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, m34209d2 = {"LK3/g;", "", "", Action.NAME_ATTRIBUTE, "LK3/h;", "b", "(Ljava/lang/String;)LK3/h;", DateTokenConverter.CONVERTER_KEY, "()Ljava/lang/String;", "experimentName", "", "c", "()Ljava/util/Set;", "variants", "a", "()LK3/h;", "defaultVariant", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public interface ProductExperiment {

    /* JADX INFO: renamed from: K3.g$a */
    /* JADX INFO: compiled from: ProductExperiment.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class a {
        /* JADX INFO: renamed from: a */
        public static ProductExperimentVariant m7176a(ProductExperiment productExperiment, String name) {
            Object next;
            Intrinsics3.m34267g(name, "name");
            Iterator<T> it = productExperiment.mo615c().iterator();
            while (it.hasNext()) {
                next = it.next();
                if (Intrinsics3.m34262b(((ProductExperimentVariant) next).getName(), name)) {
                    return (ProductExperimentVariant) next;
                }
            }
            next = null;
            return (ProductExperimentVariant) next;
        }
    }

    /* JADX INFO: renamed from: a */
    ProductExperimentVariant mo613a();

    /* JADX INFO: renamed from: b */
    ProductExperimentVariant mo614b(String name);

    /* JADX INFO: renamed from: c */
    Set<ProductExperimentVariant> mo615c();

    /* JADX INFO: renamed from: d */
    String mo616d();
}
