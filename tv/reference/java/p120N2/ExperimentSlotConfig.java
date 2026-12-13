package p120N2;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p386n6.Collections5;
import p386n6.Iterables2;
import p386n6._Collections;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: N2.c, reason: use source file name */
/* JADX INFO: compiled from: ExperimentSlotConfig.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0010 \n\u0002\b\u0006\u0018\u0000 \u001f2\u00020\u0001:\u0001\u000fB3\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\f\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000f\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u000e\u001a\u00020\u0006¢\u0006\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0011\u001a\u0004\b\u0015\u0010\u0013R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\u0011\u001a\u0004\b\u0016\u0010\u0013R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0017\u0010\u0019R\u001d\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00020\u001a8\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u0014\u0010\u001d¨\u0006 "}, m19802d2 = {"LN2/c;", "", "LN2/g;", "experiment1", "experiment2", "experiment3", "", "version", "<init>", "(LN2/g;LN2/g;LN2/g;I)V", "", "experimentName", "c", "(Ljava/lang/String;)I", "slot", "a", "(I)LN2/g;", "LN2/g;", "getExperiment1", "()LN2/g;", "b", "getExperiment2", "getExperiment3", DateTokenConverter.CONVERTER_KEY, "I", "()I", "", "e", "Ljava/util/List;", "()Ljava/util/List;", "experiments", "f", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class ExperimentSlotConfig {

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final ProductExperiment experiment1;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final ProductExperiment experiment2;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final ProductExperiment experiment3;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final int version;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final List<ProductExperiment> experiments;

    /* JADX INFO: renamed from: N2.c$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: ExperimentSlotConfig.kt */
    @Metadata(m19801d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\t\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\t\u0010\n¨\u0006\u000b"}, m19802d2 = {"LN2/c$a;", "", "<init>", "()V", "", "slot", "", "a", "(I)Ljava/lang/String;", "MAX_EXPERIMENT_SLOTS", "I", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class Companion {
        public Companion() {
        }

        /* JADX INFO: renamed from: a */
        public final String m4521a(int slot) {
            return "experiment_" + slot;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public ExperimentSlotConfig(ProductExperiment productExperiment, ProductExperiment productExperiment2, ProductExperiment productExperiment3, int i9) {
        this.experiment1 = productExperiment;
        this.experiment2 = productExperiment2;
        this.experiment3 = productExperiment3;
        this.version = i9;
        List<ProductExperiment> listM22330r = Collections5.m22330r(productExperiment, productExperiment2, productExperiment3);
        this.experiments = listM22330r;
        ArrayList arrayList = new ArrayList(Iterables2.m22336x(listM22330r, 10));
        Iterator<T> it = listM22330r.iterator();
        while (it.hasNext()) {
            arrayList.add(((ProductExperiment) it.next()).getExperimentName());
        }
        for (ProductExperiment productExperiment4 : this.experiments) {
            if (!productExperiment4.mo4531c().contains(productExperiment4.getDefaultVariant())) {
                throw new IllegalArgumentException(("defaultVariant must be one of variants for " + productExperiment4.getExperimentName()).toString());
            }
        }
        if (_Collections.m21907c0(arrayList).size() != arrayList.size()) {
            throw new IllegalArgumentException("Experiment names must be unique".toString());
        }
    }

    /* JADX INFO: renamed from: a */
    public final ProductExperiment m4517a(int slot) {
        if (slot == 1) {
            return this.experiment1;
        }
        if (slot == 2) {
            return this.experiment2;
        }
        if (slot != 3) {
            return null;
        }
        return this.experiment3;
    }

    /* JADX INFO: renamed from: b */
    public final List<ProductExperiment> m4518b() {
        return this.experiments;
    }

    /* JADX INFO: renamed from: c */
    public final int m4519c(String experimentName) {
        Intrinsics.m19859f(experimentName, "experimentName");
        ProductExperiment productExperiment = this.experiment1;
        if (Intrinsics.m19854a(productExperiment != null ? productExperiment.getExperimentName() : null, experimentName)) {
            return 1;
        }
        ProductExperiment productExperiment2 = this.experiment2;
        if (Intrinsics.m19854a(productExperiment2 != null ? productExperiment2.getExperimentName() : null, experimentName)) {
            return 2;
        }
        ProductExperiment productExperiment3 = this.experiment3;
        return Intrinsics.m19854a(productExperiment3 != null ? productExperiment3.getExperimentName() : null, experimentName) ? 3 : -1;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final int getVersion() {
        return this.version;
    }
}
