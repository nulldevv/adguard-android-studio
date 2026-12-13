package p009A8;

import p098J7.TypeAliasDescriptor;
import p098J7.TypeParameterDescriptor;
import p108K7.AnnotationDescriptor;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: A8.a0, reason: use source file name */
/* JADX INFO: compiled from: TypeAliasExpansionReportStrategy.kt */
/* JADX INFO: loaded from: classes3.dex */
public interface TypeAliasExpansionReportStrategy {

    /* JADX INFO: renamed from: A8.a0$a */
    /* JADX INFO: compiled from: TypeAliasExpansionReportStrategy.kt */
    public static final class a implements TypeAliasExpansionReportStrategy {

        /* JADX INFO: renamed from: a */
        public static final a f332a = new a();

        @Override // p009A8.TypeAliasExpansionReportStrategy
        /* JADX INFO: renamed from: a */
        public void mo379a(TypeAliasDescriptor typeAlias) {
            Intrinsics3.m34267g(typeAlias, "typeAlias");
        }

        @Override // p009A8.TypeAliasExpansionReportStrategy
        /* JADX INFO: renamed from: b */
        public void mo380b(TypeSubstitutor substitutor, KotlinType2 unsubstitutedArgument, KotlinType2 argument, TypeParameterDescriptor typeParameter) {
            Intrinsics3.m34267g(substitutor, "substitutor");
            Intrinsics3.m34267g(unsubstitutedArgument, "unsubstitutedArgument");
            Intrinsics3.m34267g(argument, "argument");
            Intrinsics3.m34267g(typeParameter, "typeParameter");
        }

        @Override // p009A8.TypeAliasExpansionReportStrategy
        /* JADX INFO: renamed from: c */
        public void mo381c(AnnotationDescriptor annotation) {
            Intrinsics3.m34267g(annotation, "annotation");
        }

        @Override // p009A8.TypeAliasExpansionReportStrategy
        /* JADX INFO: renamed from: d */
        public void mo382d(TypeAliasDescriptor typeAlias, TypeParameterDescriptor typeParameterDescriptor, KotlinType2 substitutedArgument) {
            Intrinsics3.m34267g(typeAlias, "typeAlias");
            Intrinsics3.m34267g(substitutedArgument, "substitutedArgument");
        }
    }

    /* JADX INFO: renamed from: a */
    void mo379a(TypeAliasDescriptor typeAliasDescriptor);

    /* JADX INFO: renamed from: b */
    void mo380b(TypeSubstitutor typeSubstitutor, KotlinType2 kotlinType2, KotlinType2 kotlinType3, TypeParameterDescriptor typeParameterDescriptor);

    /* JADX INFO: renamed from: c */
    void mo381c(AnnotationDescriptor annotationDescriptor);

    /* JADX INFO: renamed from: d */
    void mo382d(TypeAliasDescriptor typeAliasDescriptor, TypeParameterDescriptor typeParameterDescriptor, KotlinType2 kotlinType2);
}
