package p499z;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import java.util.Set;
import p120N2.ProductExperiment;
import p120N2.ProductExperimentVariant;
import p386n6.Sets2;
import p522kotlin.Metadata;

/* JADX INFO: renamed from: z.a, reason: use source file name */
/* JADX INFO: compiled from: HomeBasicLevelExperiment.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 \u00072\u00020\u0001:\u0001\u0005B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\t\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR \u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000b0\n8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0013\u001a\u00020\u000b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u0011\u001a\u0004\b\u0005\u0010\u0012¨\u0006\u0014"}, m19802d2 = {"Lz/a;", "LN2/g;", "<init>", "()V", "", "a", "Ljava/lang/String;", DateTokenConverter.CONVERTER_KEY, "()Ljava/lang/String;", "experimentName", "", "LN2/h;", "b", "Ljava/util/Set;", "c", "()Ljava/util/Set;", "variants", "LN2/h;", "()LN2/h;", "defaultVariant", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class HomeBasicLevelExperiment implements ProductExperiment {

    /* JADX INFO: renamed from: e */
    public static final ProductExperimentVariant f21875e = new ProductExperimentVariant("a_def");

    /* JADX INFO: renamed from: f */
    public static final ProductExperimentVariant f21876f = new ProductExperimentVariant("b");

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final String experimentName = "AG-57632-home-screen-protection-level";

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final Set<ProductExperimentVariant> variants;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final ProductExperimentVariant defaultVariant;

    public HomeBasicLevelExperiment() {
        ProductExperimentVariant productExperimentVariant = f21875e;
        this.variants = Sets2.m22034i(productExperimentVariant, f21876f);
        this.defaultVariant = productExperimentVariant;
    }

    @Override // p120N2.ProductExperiment
    /* JADX INFO: renamed from: a, reason: from getter */
    public ProductExperimentVariant getDefaultVariant() {
        return this.defaultVariant;
    }

    @Override // p120N2.ProductExperiment
    /* JADX INFO: renamed from: b */
    public ProductExperimentVariant mo4530b(String str) {
        return ProductExperiment.a.m4533a(this, str);
    }

    @Override // p120N2.ProductExperiment
    /* JADX INFO: renamed from: c */
    public Set<ProductExperimentVariant> mo4531c() {
        return this.variants;
    }

    @Override // p120N2.ProductExperiment
    /* JADX INFO: renamed from: d, reason: from getter */
    public String getExperimentName() {
        return this.experimentName;
    }
}
