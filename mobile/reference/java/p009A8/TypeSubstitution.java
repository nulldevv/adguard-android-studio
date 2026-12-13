package p009A8;

import java.util.List;
import p098J7.ClassifierDescriptor;
import p098J7.TypeParameterDescriptor;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: A8.E, reason: use source file name */
/* JADX INFO: compiled from: TypeSubstitution.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class TypeSubstitution extends TypeSubstitution3 {

    /* JADX INFO: renamed from: c */
    public final TypeParameterDescriptor[] f276c;

    /* JADX INFO: renamed from: d */
    public final TypeProjection[] f277d;

    /* JADX INFO: renamed from: e */
    public final boolean f278e;

    public /* synthetic */ TypeSubstitution(TypeParameterDescriptor[] typeParameterDescriptorArr, TypeProjection[] typeProjectionArr, boolean z9, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(typeParameterDescriptorArr, typeProjectionArr, (i10 & 4) != 0 ? false : z9);
    }

    @Override // p009A8.TypeSubstitution3
    /* JADX INFO: renamed from: b */
    public boolean mo275b() {
        return this.f278e;
    }

    @Override // p009A8.TypeSubstitution3
    /* JADX INFO: renamed from: e */
    public TypeProjection mo276e(KotlinType2 key) {
        Intrinsics3.m34267g(key, "key");
        ClassifierDescriptor classifierDescriptorMo290r = key.mo253J0().mo290r();
        TypeParameterDescriptor typeParameterDescriptor = classifierDescriptorMo290r instanceof TypeParameterDescriptor ? (TypeParameterDescriptor) classifierDescriptorMo290r : null;
        if (typeParameterDescriptor == null) {
            return null;
        }
        int iMo6909f = typeParameterDescriptor.mo6909f();
        TypeParameterDescriptor[] typeParameterDescriptorArr = this.f276c;
        if (iMo6909f >= typeParameterDescriptorArr.length || !Intrinsics3.m34262b(typeParameterDescriptorArr[iMo6909f].mo4437h(), typeParameterDescriptor.mo4437h())) {
            return null;
        }
        return this.f277d[iMo6909f];
    }

    @Override // p009A8.TypeSubstitution3
    /* JADX INFO: renamed from: f */
    public boolean mo277f() {
        return this.f277d.length == 0;
    }

    /* JADX INFO: renamed from: i */
    public final TypeProjection[] m278i() {
        return this.f277d;
    }

    /* JADX INFO: renamed from: j */
    public final TypeParameterDescriptor[] m279j() {
        return this.f276c;
    }

    public TypeSubstitution(TypeParameterDescriptor[] parameters, TypeProjection[] arguments, boolean z9) {
        Intrinsics3.m34267g(parameters, "parameters");
        Intrinsics3.m34267g(arguments, "arguments");
        this.f276c = parameters;
        this.f277d = arguments;
        this.f278e = z9;
        int length = parameters.length;
        int length2 = arguments.length;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public TypeSubstitution(List<? extends TypeParameterDescriptor> parameters, List<? extends TypeProjection> argumentsList) {
        this((TypeParameterDescriptor[]) parameters.toArray(new TypeParameterDescriptor[0]), (TypeProjection[]) argumentsList.toArray(new TypeProjection[0]), false, 4, null);
        Intrinsics3.m34267g(parameters, "parameters");
        Intrinsics3.m34267g(argumentsList, "argumentsList");
    }
}
