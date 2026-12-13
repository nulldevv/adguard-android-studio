package p104K3;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p334f7.Collections4;
import p334f7.Iterables2;
import p334f7._Collections;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: K3.c, reason: use source file name */
/* JADX INFO: compiled from: ExperimentSlotConfig.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0011\n\u0002\u0010 \n\u0002\b\u0005\u0018\u0000  2\u00020\u0001:\u0001\u000eB3\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\f\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000e\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0011\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0010\u001a\u00020\u0006¢\u0006\u0004\b\u0011\u0010\u0012R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0013\u001a\u0004\b\u0016\u0010\u0015R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0013\u001a\u0004\b\u0018\u0010\u0015R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\f\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u001d\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00020\u001c8\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001d\u001a\u0004\b\u0017\u0010\u001e¨\u0006!"}, m34209d2 = {"LK3/c;", "", "LK3/g;", "experiment1", "experiment2", "experiment3", "", "version", "<init>", "(LK3/g;LK3/g;LK3/g;I)V", "", "experimentName", DateTokenConverter.CONVERTER_KEY, "(Ljava/lang/String;)I", "a", "(Ljava/lang/String;)LK3/g;", "slot", "b", "(I)LK3/g;", "LK3/g;", "getExperiment1", "()LK3/g;", "getExperiment2", "c", "getExperiment3", "I", "e", "()I", "", "Ljava/util/List;", "()Ljava/util/List;", "experiments", "f", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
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

    /* JADX INFO: renamed from: K3.c$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: ExperimentSlotConfig.kt */
    @Metadata(m34208d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\t\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\t\u0010\n¨\u0006\u000b"}, m34209d2 = {"LK3/c$a;", "", "<init>", "()V", "", "slot", "", "a", "(I)Ljava/lang/String;", "MAX_EXPERIMENT_SLOTS", "I", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class Companion {
        public Companion() {
        }

        /* JADX INFO: renamed from: a */
        public final String m7168a(int slot) {
            return "experiment_" + slot;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public ExperimentSlotConfig(ProductExperiment productExperiment, ProductExperiment productExperiment2, ProductExperiment productExperiment3, int i10) {
        this.experiment1 = productExperiment;
        this.experiment2 = productExperiment2;
        this.experiment3 = productExperiment3;
        this.version = i10;
        List<ProductExperiment> listM28629r = Collections4.m28629r(productExperiment, productExperiment2, productExperiment3);
        this.experiments = listM28629r;
        ArrayList arrayList = new ArrayList(Iterables2.m28635x(listM28629r, 10));
        Iterator<T> it = listM28629r.iterator();
        while (it.hasNext()) {
            arrayList.add(((ProductExperiment) it.next()).getExperimentName());
        }
        for (ProductExperiment productExperiment4 : this.experiments) {
            if (!productExperiment4.mo615c().contains(productExperiment4.getDefaultVariant())) {
                throw new IllegalArgumentException(("defaultVariant must be one of variants for " + productExperiment4.getExperimentName()).toString());
            }
        }
        if (_Collections.m28199c0(arrayList).size() != arrayList.size()) {
            throw new IllegalArgumentException("Experiment names must be unique".toString());
        }
    }

    /* JADX INFO: renamed from: a */
    public final ProductExperiment m7163a(String experimentName) {
        Object next;
        Intrinsics3.m34267g(experimentName, "experimentName");
        Iterator<T> it = this.experiments.iterator();
        while (it.hasNext()) {
            next = it.next();
            if (Intrinsics3.m34262b(((ProductExperiment) next).getExperimentName(), experimentName)) {
                return (ProductExperiment) next;
            }
        }
        next = null;
        return (ProductExperiment) next;
    }

    /* JADX INFO: renamed from: b */
    public final ProductExperiment m7164b(int slot) {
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

    /* JADX INFO: renamed from: c */
    public final List<ProductExperiment> m7165c() {
        return this.experiments;
    }

    /* JADX INFO: renamed from: d */
    public final int m7166d(String experimentName) {
        Intrinsics3.m34267g(experimentName, "experimentName");
        ProductExperiment productExperiment = this.experiment1;
        if (Intrinsics3.m34262b(productExperiment != null ? productExperiment.getExperimentName() : null, experimentName)) {
            return 1;
        }
        ProductExperiment productExperiment2 = this.experiment2;
        if (Intrinsics3.m34262b(productExperiment2 != null ? productExperiment2.getExperimentName() : null, experimentName)) {
            return 2;
        }
        ProductExperiment productExperiment3 = this.experiment3;
        return Intrinsics3.m34262b(productExperiment3 != null ? productExperiment3.getExperimentName() : null, experimentName) ? 3 : -1;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final int getVersion() {
        return this.version;
    }
}
