package p080I7;

import java.util.List;
import p160R6.ClassifierDescriptor;
import p160R6.TypeParameterDescriptor;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: I7.E, reason: use source file name */
/* JADX INFO: compiled from: TypeSubstitution.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class TypeSubstitution extends TypeSubstitution3 {

    /* JADX INFO: renamed from: c */
    public final TypeParameterDescriptor[] f2193c;

    /* JADX INFO: renamed from: d */
    public final TypeProjection[] f2194d;

    /* JADX INFO: renamed from: e */
    public final boolean f2195e;

    public /* synthetic */ TypeSubstitution(TypeParameterDescriptor[] typeParameterDescriptorArr, TypeProjection[] typeProjectionArr, boolean z9, int i9, DefaultConstructorMarker defaultConstructorMarker) {
        this(typeParameterDescriptorArr, typeProjectionArr, (i9 & 4) != 0 ? false : z9);
    }

    @Override // p080I7.TypeSubstitution3
    /* JADX INFO: renamed from: b */
    public boolean mo2507b() {
        return this.f2195e;
    }

    @Override // p080I7.TypeSubstitution3
    /* JADX INFO: renamed from: e */
    public TypeProjection mo2508e(KotlinType2 key) {
        Intrinsics.m19859f(key, "key");
        ClassifierDescriptor classifierDescriptorMo1837q = key.mo2485J0().mo1837q();
        TypeParameterDescriptor typeParameterDescriptor = classifierDescriptorMo1837q instanceof TypeParameterDescriptor ? (TypeParameterDescriptor) classifierDescriptorMo1837q : null;
        if (typeParameterDescriptor == null) {
            return null;
        }
        int iMo5793f = typeParameterDescriptor.mo5793f();
        TypeParameterDescriptor[] typeParameterDescriptorArr = this.f2193c;
        if (iMo5793f >= typeParameterDescriptorArr.length || !Intrinsics.m19854a(typeParameterDescriptorArr[iMo5793f].mo1811h(), typeParameterDescriptor.mo1811h())) {
            return null;
        }
        return this.f2194d[iMo5793f];
    }

    @Override // p080I7.TypeSubstitution3
    /* JADX INFO: renamed from: f */
    public boolean mo2509f() {
        return this.f2194d.length == 0;
    }

    /* JADX INFO: renamed from: i */
    public final TypeProjection[] m2510i() {
        return this.f2194d;
    }

    /* JADX INFO: renamed from: j */
    public final TypeParameterDescriptor[] m2511j() {
        return this.f2193c;
    }

    public TypeSubstitution(TypeParameterDescriptor[] parameters, TypeProjection[] arguments, boolean z9) {
        Intrinsics.m19859f(parameters, "parameters");
        Intrinsics.m19859f(arguments, "arguments");
        this.f2193c = parameters;
        this.f2194d = arguments;
        this.f2195e = z9;
        int length = parameters.length;
        int length2 = arguments.length;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public TypeSubstitution(List<? extends TypeParameterDescriptor> parameters, List<? extends TypeProjection> argumentsList) {
        this((TypeParameterDescriptor[]) parameters.toArray(new TypeParameterDescriptor[0]), (TypeProjection[]) argumentsList.toArray(new TypeProjection[0]), false, 4, null);
        Intrinsics.m19859f(parameters, "parameters");
        Intrinsics.m19859f(argumentsList, "argumentsList");
    }
}
