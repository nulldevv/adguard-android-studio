package p238X7;

import ch.qos.logback.core.CoreConstants;
import java.util.Set;
import p009A8.ErasureTypeAttributes;
import p009A8.KotlinType4;
import p009A8.TypeUsage;
import p098J7.TypeParameterDescriptor;
import p334f7.SetsJVM;
import p334f7._Sets;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: X7.a, reason: use source file name */
/* JADX INFO: compiled from: JavaTypeAttributes.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class JavaTypeAttributes extends ErasureTypeAttributes {

    /* JADX INFO: renamed from: d */
    public final TypeUsage f12222d;

    /* JADX INFO: renamed from: e */
    public final JavaTypeFlexibility f12223e;

    /* JADX INFO: renamed from: f */
    public final boolean f12224f;

    /* JADX INFO: renamed from: g */
    public final boolean f12225g;

    /* JADX INFO: renamed from: h */
    public final Set<TypeParameterDescriptor> f12226h;

    /* JADX INFO: renamed from: i */
    public final KotlinType4 f12227i;

    public /* synthetic */ JavaTypeAttributes(TypeUsage typeUsage, JavaTypeFlexibility javaTypeFlexibility, boolean z9, boolean z10, Set set, KotlinType4 kotlinType4, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(typeUsage, (i10 & 2) != 0 ? JavaTypeFlexibility.INFLEXIBLE : javaTypeFlexibility, (i10 & 4) != 0 ? false : z9, (i10 & 8) != 0 ? false : z10, (i10 & 16) != 0 ? null : set, (i10 & 32) != 0 ? null : kotlinType4);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: f */
    public static /* synthetic */ JavaTypeAttributes m13575f(JavaTypeAttributes javaTypeAttributes, TypeUsage typeUsage, JavaTypeFlexibility javaTypeFlexibility, boolean z9, boolean z10, Set set, KotlinType4 kotlinType4, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            typeUsage = javaTypeAttributes.f12222d;
        }
        if ((i10 & 2) != 0) {
            javaTypeFlexibility = javaTypeAttributes.f12223e;
        }
        JavaTypeFlexibility javaTypeFlexibility2 = javaTypeFlexibility;
        if ((i10 & 4) != 0) {
            z9 = javaTypeAttributes.f12224f;
        }
        boolean z11 = z9;
        if ((i10 & 8) != 0) {
            z10 = javaTypeAttributes.f12225g;
        }
        boolean z12 = z10;
        if ((i10 & 16) != 0) {
            set = javaTypeAttributes.f12226h;
        }
        Set set2 = set;
        if ((i10 & 32) != 0) {
            kotlinType4 = javaTypeAttributes.f12227i;
        }
        return javaTypeAttributes.m13576e(typeUsage, javaTypeFlexibility2, z11, z12, set2, kotlinType4);
    }

    @Override // p009A8.ErasureTypeAttributes
    /* JADX INFO: renamed from: a */
    public KotlinType4 mo606a() {
        return this.f12227i;
    }

    @Override // p009A8.ErasureTypeAttributes
    /* JADX INFO: renamed from: b */
    public TypeUsage mo607b() {
        return this.f12222d;
    }

    @Override // p009A8.ErasureTypeAttributes
    /* JADX INFO: renamed from: c */
    public Set<TypeParameterDescriptor> mo608c() {
        return this.f12226h;
    }

    /* JADX INFO: renamed from: e */
    public final JavaTypeAttributes m13576e(TypeUsage howThisTypeIsUsed, JavaTypeFlexibility flexibility, boolean z9, boolean z10, Set<? extends TypeParameterDescriptor> set, KotlinType4 kotlinType4) {
        Intrinsics3.m34267g(howThisTypeIsUsed, "howThisTypeIsUsed");
        Intrinsics3.m34267g(flexibility, "flexibility");
        return new JavaTypeAttributes(howThisTypeIsUsed, flexibility, z9, z10, set, kotlinType4);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof JavaTypeAttributes)) {
            return false;
        }
        JavaTypeAttributes javaTypeAttributes = (JavaTypeAttributes) obj;
        return Intrinsics3.m34262b(javaTypeAttributes.mo606a(), mo606a()) && javaTypeAttributes.mo607b() == mo607b() && javaTypeAttributes.f12223e == this.f12223e && javaTypeAttributes.f12224f == this.f12224f && javaTypeAttributes.f12225g == this.f12225g;
    }

    /* JADX INFO: renamed from: g */
    public final JavaTypeFlexibility m13577g() {
        return this.f12223e;
    }

    /* JADX INFO: renamed from: h */
    public final boolean m13578h() {
        return this.f12225g;
    }

    @Override // p009A8.ErasureTypeAttributes
    public int hashCode() {
        KotlinType4 kotlinType4Mo606a = mo606a();
        int iHashCode = kotlinType4Mo606a != null ? kotlinType4Mo606a.hashCode() : 0;
        int iHashCode2 = iHashCode + (iHashCode * 31) + mo607b().hashCode();
        int iHashCode3 = iHashCode2 + (iHashCode2 * 31) + this.f12223e.hashCode();
        int i10 = iHashCode3 + (iHashCode3 * 31) + (this.f12224f ? 1 : 0);
        return i10 + (i10 * 31) + (this.f12225g ? 1 : 0);
    }

    /* JADX INFO: renamed from: i */
    public final boolean m13579i() {
        return this.f12224f;
    }

    /* JADX INFO: renamed from: j */
    public final JavaTypeAttributes m13580j(boolean z9) {
        return m13575f(this, null, null, z9, false, null, null, 59, null);
    }

    /* JADX INFO: renamed from: k */
    public JavaTypeAttributes m13581k(KotlinType4 kotlinType4) {
        return m13575f(this, null, null, false, false, null, kotlinType4, 31, null);
    }

    /* JADX INFO: renamed from: l */
    public final JavaTypeAttributes m13582l(JavaTypeFlexibility flexibility) {
        Intrinsics3.m34267g(flexibility, "flexibility");
        return m13575f(this, null, flexibility, false, false, null, null, 61, null);
    }

    @Override // p009A8.ErasureTypeAttributes
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public JavaTypeAttributes mo609d(TypeParameterDescriptor typeParameter) {
        Intrinsics3.m34267g(typeParameter, "typeParameter");
        return m13575f(this, null, null, false, false, mo608c() != null ? _Sets.m28330m(mo608c(), typeParameter) : SetsJVM.m28320c(typeParameter), null, 47, null);
    }

    public String toString() {
        return "JavaTypeAttributes(howThisTypeIsUsed=" + this.f12222d + ", flexibility=" + this.f12223e + ", isRaw=" + this.f12224f + ", isForAnnotationParameter=" + this.f12225g + ", visitedTypeParameters=" + this.f12226h + ", defaultType=" + this.f12227i + CoreConstants.RIGHT_PARENTHESIS_CHAR;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public JavaTypeAttributes(TypeUsage howThisTypeIsUsed, JavaTypeFlexibility flexibility, boolean z9, boolean z10, Set<? extends TypeParameterDescriptor> set, KotlinType4 kotlinType4) {
        super(howThisTypeIsUsed, set, kotlinType4);
        Intrinsics3.m34267g(howThisTypeIsUsed, "howThisTypeIsUsed");
        Intrinsics3.m34267g(flexibility, "flexibility");
        this.f12222d = howThisTypeIsUsed;
        this.f12223e = flexibility;
        this.f12224f = z9;
        this.f12225g = z10;
        this.f12226h = set;
        this.f12227i = kotlinType4;
    }
}
