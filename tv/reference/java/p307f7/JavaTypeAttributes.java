package p307f7;

import ch.qos.logback.core.CoreConstants;
import java.util.Set;
import p080I7.ErasureTypeAttributes;
import p080I7.KotlinType4;
import p080I7.TypeUsage;
import p160R6.TypeParameterDescriptor;
import p386n6.SetsJVM;
import p386n6._Sets;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: f7.a, reason: use source file name */
/* JADX INFO: compiled from: JavaTypeAttributes.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class JavaTypeAttributes extends ErasureTypeAttributes {

    /* JADX INFO: renamed from: d */
    public final TypeUsage f13230d;

    /* JADX INFO: renamed from: e */
    public final JavaTypeFlexibility f13231e;

    /* JADX INFO: renamed from: f */
    public final boolean f13232f;

    /* JADX INFO: renamed from: g */
    public final boolean f13233g;

    /* JADX INFO: renamed from: h */
    public final Set<TypeParameterDescriptor> f13234h;

    /* JADX INFO: renamed from: i */
    public final KotlinType4 f13235i;

    public /* synthetic */ JavaTypeAttributes(TypeUsage typeUsage, JavaTypeFlexibility javaTypeFlexibility, boolean z9, boolean z10, Set set, KotlinType4 kotlinType4, int i9, DefaultConstructorMarker defaultConstructorMarker) {
        this(typeUsage, (i9 & 2) != 0 ? JavaTypeFlexibility.INFLEXIBLE : javaTypeFlexibility, (i9 & 4) != 0 ? false : z9, (i9 & 8) != 0 ? false : z10, (i9 & 16) != 0 ? null : set, (i9 & 32) != 0 ? null : kotlinType4);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: f */
    public static /* synthetic */ JavaTypeAttributes m14934f(JavaTypeAttributes javaTypeAttributes, TypeUsage typeUsage, JavaTypeFlexibility javaTypeFlexibility, boolean z9, boolean z10, Set set, KotlinType4 kotlinType4, int i9, Object obj) {
        if ((i9 & 1) != 0) {
            typeUsage = javaTypeAttributes.f13230d;
        }
        if ((i9 & 2) != 0) {
            javaTypeFlexibility = javaTypeAttributes.f13231e;
        }
        JavaTypeFlexibility javaTypeFlexibility2 = javaTypeFlexibility;
        if ((i9 & 4) != 0) {
            z9 = javaTypeAttributes.f13232f;
        }
        boolean z11 = z9;
        if ((i9 & 8) != 0) {
            z10 = javaTypeAttributes.f13233g;
        }
        boolean z12 = z10;
        if ((i9 & 16) != 0) {
            set = javaTypeAttributes.f13234h;
        }
        Set set2 = set;
        if ((i9 & 32) != 0) {
            kotlinType4 = javaTypeAttributes.f13235i;
        }
        return javaTypeAttributes.m14935e(typeUsage, javaTypeFlexibility2, z11, z12, set2, kotlinType4);
    }

    @Override // p080I7.ErasureTypeAttributes
    /* JADX INFO: renamed from: a */
    public KotlinType4 mo2833a() {
        return this.f13235i;
    }

    @Override // p080I7.ErasureTypeAttributes
    /* JADX INFO: renamed from: b */
    public TypeUsage mo2834b() {
        return this.f13230d;
    }

    @Override // p080I7.ErasureTypeAttributes
    /* JADX INFO: renamed from: c */
    public Set<TypeParameterDescriptor> mo2835c() {
        return this.f13234h;
    }

    /* JADX INFO: renamed from: e */
    public final JavaTypeAttributes m14935e(TypeUsage howThisTypeIsUsed, JavaTypeFlexibility flexibility, boolean z9, boolean z10, Set<? extends TypeParameterDescriptor> set, KotlinType4 kotlinType4) {
        Intrinsics.m19859f(howThisTypeIsUsed, "howThisTypeIsUsed");
        Intrinsics.m19859f(flexibility, "flexibility");
        return new JavaTypeAttributes(howThisTypeIsUsed, flexibility, z9, z10, set, kotlinType4);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof JavaTypeAttributes)) {
            return false;
        }
        JavaTypeAttributes javaTypeAttributes = (JavaTypeAttributes) obj;
        return Intrinsics.m19854a(javaTypeAttributes.mo2833a(), mo2833a()) && javaTypeAttributes.mo2834b() == mo2834b() && javaTypeAttributes.f13231e == this.f13231e && javaTypeAttributes.f13232f == this.f13232f && javaTypeAttributes.f13233g == this.f13233g;
    }

    /* JADX INFO: renamed from: g */
    public final JavaTypeFlexibility m14936g() {
        return this.f13231e;
    }

    /* JADX INFO: renamed from: h */
    public final boolean m14937h() {
        return this.f13233g;
    }

    @Override // p080I7.ErasureTypeAttributes
    public int hashCode() {
        KotlinType4 kotlinType4Mo2833a = mo2833a();
        int iHashCode = kotlinType4Mo2833a != null ? kotlinType4Mo2833a.hashCode() : 0;
        int iHashCode2 = iHashCode + (iHashCode * 31) + mo2834b().hashCode();
        int iHashCode3 = iHashCode2 + (iHashCode2 * 31) + this.f13231e.hashCode();
        int i9 = iHashCode3 + (iHashCode3 * 31) + (this.f13232f ? 1 : 0);
        return i9 + (i9 * 31) + (this.f13233g ? 1 : 0);
    }

    /* JADX INFO: renamed from: i */
    public final boolean m14938i() {
        return this.f13232f;
    }

    /* JADX INFO: renamed from: j */
    public final JavaTypeAttributes m14939j(boolean z9) {
        return m14934f(this, null, null, z9, false, null, null, 59, null);
    }

    /* JADX INFO: renamed from: k */
    public JavaTypeAttributes m14940k(KotlinType4 kotlinType4) {
        return m14934f(this, null, null, false, false, null, kotlinType4, 31, null);
    }

    /* JADX INFO: renamed from: l */
    public final JavaTypeAttributes m14941l(JavaTypeFlexibility flexibility) {
        Intrinsics.m19859f(flexibility, "flexibility");
        return m14934f(this, null, flexibility, false, false, null, null, 61, null);
    }

    @Override // p080I7.ErasureTypeAttributes
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public JavaTypeAttributes mo2836d(TypeParameterDescriptor typeParameter) {
        Intrinsics.m19859f(typeParameter, "typeParameter");
        return m14934f(this, null, null, false, false, mo2835c() != null ? _Sets.m22038m(mo2835c(), typeParameter) : SetsJVM.m22028c(typeParameter), null, 47, null);
    }

    public String toString() {
        return "JavaTypeAttributes(howThisTypeIsUsed=" + this.f13230d + ", flexibility=" + this.f13231e + ", isRaw=" + this.f13232f + ", isForAnnotationParameter=" + this.f13233g + ", visitedTypeParameters=" + this.f13234h + ", defaultType=" + this.f13235i + CoreConstants.RIGHT_PARENTHESIS_CHAR;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public JavaTypeAttributes(TypeUsage howThisTypeIsUsed, JavaTypeFlexibility flexibility, boolean z9, boolean z10, Set<? extends TypeParameterDescriptor> set, KotlinType4 kotlinType4) {
        super(howThisTypeIsUsed, set, kotlinType4);
        Intrinsics.m19859f(howThisTypeIsUsed, "howThisTypeIsUsed");
        Intrinsics.m19859f(flexibility, "flexibility");
        this.f13230d = howThisTypeIsUsed;
        this.f13231e = flexibility;
        this.f13232f = z9;
        this.f13233g = z10;
        this.f13234h = set;
        this.f13235i = kotlinType4;
    }
}
