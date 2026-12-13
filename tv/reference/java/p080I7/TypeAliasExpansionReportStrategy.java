package p080I7;

import p160R6.TypeAliasDescriptor;
import p160R6.TypeParameterDescriptor;
import p169S6.AnnotationDescriptor;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: I7.a0, reason: use source file name */
/* JADX INFO: compiled from: TypeAliasExpansionReportStrategy.kt */
/* JADX INFO: loaded from: classes3.dex */
public interface TypeAliasExpansionReportStrategy {

    /* JADX INFO: renamed from: I7.a0$a */
    /* JADX INFO: compiled from: TypeAliasExpansionReportStrategy.kt */
    public static final class a implements TypeAliasExpansionReportStrategy {

        /* JADX INFO: renamed from: a */
        public static final a f2249a = new a();

        @Override // p080I7.TypeAliasExpansionReportStrategy
        /* JADX INFO: renamed from: a */
        public void mo2609a(TypeAliasDescriptor typeAlias, TypeParameterDescriptor typeParameterDescriptor, KotlinType2 substitutedArgument) {
            Intrinsics.m19859f(typeAlias, "typeAlias");
            Intrinsics.m19859f(substitutedArgument, "substitutedArgument");
        }

        @Override // p080I7.TypeAliasExpansionReportStrategy
        /* JADX INFO: renamed from: b */
        public void mo2610b(TypeAliasDescriptor typeAlias) {
            Intrinsics.m19859f(typeAlias, "typeAlias");
        }

        @Override // p080I7.TypeAliasExpansionReportStrategy
        /* JADX INFO: renamed from: c */
        public void mo2611c(TypeSubstitutor substitutor, KotlinType2 unsubstitutedArgument, KotlinType2 argument, TypeParameterDescriptor typeParameter) {
            Intrinsics.m19859f(substitutor, "substitutor");
            Intrinsics.m19859f(unsubstitutedArgument, "unsubstitutedArgument");
            Intrinsics.m19859f(argument, "argument");
            Intrinsics.m19859f(typeParameter, "typeParameter");
        }

        @Override // p080I7.TypeAliasExpansionReportStrategy
        /* JADX INFO: renamed from: d */
        public void mo2612d(AnnotationDescriptor annotation) {
            Intrinsics.m19859f(annotation, "annotation");
        }
    }

    /* JADX INFO: renamed from: a */
    void mo2609a(TypeAliasDescriptor typeAliasDescriptor, TypeParameterDescriptor typeParameterDescriptor, KotlinType2 kotlinType2);

    /* JADX INFO: renamed from: b */
    void mo2610b(TypeAliasDescriptor typeAliasDescriptor);

    /* JADX INFO: renamed from: c */
    void mo2611c(TypeSubstitutor typeSubstitutor, KotlinType2 kotlinType2, KotlinType2 kotlinType3, TypeParameterDescriptor typeParameterDescriptor);

    /* JADX INFO: renamed from: d */
    void mo2612d(AnnotationDescriptor annotationDescriptor);
}
