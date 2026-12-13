package p010B;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import java.util.Set;
import p104K3.ProductExperiment;
import p104K3.ProductExperimentVariant;
import p334f7.Sets2;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: renamed from: B.a, reason: use source file name */
/* JADX INFO: compiled from: HomeBasicLevelExperiment.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 \u00072\u00020\u0001:\u0001\u0005B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\t\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR \u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000b0\n8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0013\u001a\u00020\u000b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u0011\u001a\u0004\b\u0005\u0010\u0012¨\u0006\u0014"}, m34209d2 = {"LB/a;", "LK3/g;", "<init>", "()V", "", "a", "Ljava/lang/String;", DateTokenConverter.CONVERTER_KEY, "()Ljava/lang/String;", "experimentName", "", "LK3/h;", "b", "Ljava/util/Set;", "c", "()Ljava/util/Set;", "variants", "LK3/h;", "()LK3/h;", "defaultVariant", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class HomeBasicLevelExperiment implements ProductExperiment {

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: e */
    public static final ProductExperimentVariant f432e = new ProductExperimentVariant("a_def");

    /* JADX INFO: renamed from: f */
    public static final ProductExperimentVariant f433f = new ProductExperimentVariant("b");

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final String experimentName = "AG-57632-home-screen-protection-level";

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final Set<ProductExperimentVariant> variants;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final ProductExperimentVariant defaultVariant;

    /* JADX INFO: renamed from: B.a$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: HomeBasicLevelExperiment.kt */
    @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, m34209d2 = {"LB/a$a;", "", "<init>", "()V", "LK3/h;", "variantB", "LK3/h;", "a", "()LK3/h;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class Companion {
        public Companion() {
        }

        /* JADX INFO: renamed from: a */
        public final ProductExperimentVariant m617a() {
            return HomeBasicLevelExperiment.f433f;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public HomeBasicLevelExperiment() {
        ProductExperimentVariant productExperimentVariant = f432e;
        this.variants = Sets2.m28326i(productExperimentVariant, f433f);
        this.defaultVariant = productExperimentVariant;
    }

    @Override // p104K3.ProductExperiment
    /* JADX INFO: renamed from: a, reason: from getter */
    public ProductExperimentVariant getDefaultVariant() {
        return this.defaultVariant;
    }

    @Override // p104K3.ProductExperiment
    /* JADX INFO: renamed from: b */
    public ProductExperimentVariant mo614b(String str) {
        return ProductExperiment.a.m7176a(this, str);
    }

    @Override // p104K3.ProductExperiment
    /* JADX INFO: renamed from: c */
    public Set<ProductExperimentVariant> mo615c() {
        return this.variants;
    }

    @Override // p104K3.ProductExperiment
    /* JADX INFO: renamed from: d, reason: from getter */
    public String getExperimentName() {
        return this.experimentName;
    }
}
