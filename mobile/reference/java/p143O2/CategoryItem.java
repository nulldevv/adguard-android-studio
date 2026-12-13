package p143O2;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import p110L.Category;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: O2.a, reason: use source file name and from toString */
/* JADX INFO: compiled from: CategoryItem.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0015\b\u0086\b\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\n\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\fJP\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\n\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0015\u001a\u00020\u00042\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u001b\u001a\u0004\b\u001e\u0010\u001dR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001f\u001a\u0004\b \u0010!R\u0019\u0010\t\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\"\u0010\u001f\u001a\u0004\b#\u0010!R\u0017\u0010\n\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001b\u001a\u0004\b\"\u0010\u001d¨\u0006$"}, m34209d2 = {"LO2/a;", "", "LL/a;", "category", "", "checked", "enabled", "", "extensionsCount", "firewallRulesCount", "dependsOnFiltersCategory", "<init>", "(LL/a;ZZLjava/lang/Integer;Ljava/lang/Integer;Z)V", "a", "(LL/a;ZZLjava/lang/Integer;Ljava/lang/Integer;Z)LO2/a;", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "LL/a;", "c", "()LL/a;", "b", "Z", DateTokenConverter.CONVERTER_KEY, "()Z", "f", "Ljava/lang/Integer;", "g", "()Ljava/lang/Integer;", "e", "h", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final /* data */ class CategoryItem {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public final Category category;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public final boolean checked;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    public final boolean enabled;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    public final Integer extensionsCount;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    public final Integer firewallRulesCount;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
    public final boolean dependsOnFiltersCategory;

    public CategoryItem(Category category, boolean z9, boolean z10, Integer num, Integer num2, boolean z11) {
        Intrinsics3.m34267g(category, "category");
        this.category = category;
        this.checked = z9;
        this.enabled = z10;
        this.extensionsCount = num;
        this.firewallRulesCount = num2;
        this.dependsOnFiltersCategory = z11;
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ CategoryItem m9124b(CategoryItem categoryItem, Category category, boolean z9, boolean z10, Integer num, Integer num2, boolean z11, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            category = categoryItem.category;
        }
        if ((i10 & 2) != 0) {
            z9 = categoryItem.checked;
        }
        boolean z12 = z9;
        if ((i10 & 4) != 0) {
            z10 = categoryItem.enabled;
        }
        boolean z13 = z10;
        if ((i10 & 8) != 0) {
            num = categoryItem.extensionsCount;
        }
        Integer num3 = num;
        if ((i10 & 16) != 0) {
            num2 = categoryItem.firewallRulesCount;
        }
        Integer num4 = num2;
        if ((i10 & 32) != 0) {
            z11 = categoryItem.dependsOnFiltersCategory;
        }
        return categoryItem.m9125a(category, z12, z13, num3, num4, z11);
    }

    /* JADX INFO: renamed from: a */
    public final CategoryItem m9125a(Category category, boolean checked, boolean enabled, Integer extensionsCount, Integer firewallRulesCount, boolean dependsOnFiltersCategory) {
        Intrinsics3.m34267g(category, "category");
        return new CategoryItem(category, checked, enabled, extensionsCount, firewallRulesCount, dependsOnFiltersCategory);
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final Category getCategory() {
        return this.category;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final boolean getChecked() {
        return this.checked;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final boolean getDependsOnFiltersCategory() {
        return this.dependsOnFiltersCategory;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CategoryItem)) {
            return false;
        }
        CategoryItem categoryItem = (CategoryItem) other;
        return this.category == categoryItem.category && this.checked == categoryItem.checked && this.enabled == categoryItem.enabled && Intrinsics3.m34262b(this.extensionsCount, categoryItem.extensionsCount) && Intrinsics3.m34262b(this.firewallRulesCount, categoryItem.firewallRulesCount) && this.dependsOnFiltersCategory == categoryItem.dependsOnFiltersCategory;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final boolean getEnabled() {
        return this.enabled;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final Integer getExtensionsCount() {
        return this.extensionsCount;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final Integer getFirewallRulesCount() {
        return this.firewallRulesCount;
    }

    public int hashCode() {
        int iHashCode = ((((this.category.hashCode() * 31) + Boolean.hashCode(this.checked)) * 31) + Boolean.hashCode(this.enabled)) * 31;
        Integer num = this.extensionsCount;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.firewallRulesCount;
        return ((iHashCode2 + (num2 != null ? num2.hashCode() : 0)) * 31) + Boolean.hashCode(this.dependsOnFiltersCategory);
    }

    public String toString() {
        return "CategoryItem(category=" + this.category + ", checked=" + this.checked + ", enabled=" + this.enabled + ", extensionsCount=" + this.extensionsCount + ", firewallRulesCount=" + this.firewallRulesCount + ", dependsOnFiltersCategory=" + this.dependsOnFiltersCategory + ")";
    }
}
