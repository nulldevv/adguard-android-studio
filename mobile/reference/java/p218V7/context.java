package p218V7;

import p098J7.ClassOrPackageFragmentDescriptor;
import p098J7.DeclarationDescriptor;
import p108K7.Annotations3;
import p188S7.JavaTypeQualifiersByElementType;
import p258Z7.InterfaceC2700z;
import p323e7.Lazy5;
import p323e7.Lazy7;
import p323e7.LazyJVM;
import p488t7.InterfaceC10177a;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: V7.a, reason: use source file name */
/* JADX INFO: compiled from: context.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class context {

    /* JADX INFO: renamed from: V7.a$a */
    /* JADX INFO: compiled from: context.kt */
    public static final class a extends Lambda implements InterfaceC10177a<JavaTypeQualifiersByElementType> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ context4 f11249e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ ClassOrPackageFragmentDescriptor f11250i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(context4 context4Var, ClassOrPackageFragmentDescriptor classOrPackageFragmentDescriptor) {
            super(0);
            this.f11249e = context4Var;
            this.f11250i = classOrPackageFragmentDescriptor;
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final JavaTypeQualifiersByElementType invoke() {
            return context.m12711g(this.f11249e, this.f11250i.getAnnotations());
        }
    }

    /* JADX INFO: renamed from: V7.a$b */
    /* JADX INFO: compiled from: context.kt */
    public static final class b extends Lambda implements InterfaceC10177a<JavaTypeQualifiersByElementType> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ context4 f11251e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Annotations3 f11252i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(context4 context4Var, Annotations3 annotations3) {
            super(0);
            this.f11251e = context4Var;
            this.f11252i = annotations3;
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final JavaTypeQualifiersByElementType invoke() {
            return context.m12711g(this.f11251e, this.f11252i);
        }
    }

    /* JADX INFO: renamed from: a */
    public static final context4 m12705a(context4 context4Var, DeclarationDescriptor declarationDescriptor, InterfaceC2700z interfaceC2700z, int i10, Lazy5<JavaTypeQualifiersByElementType> lazy5) {
        return new context4(context4Var.m12752a(), interfaceC2700z != null ? new resolvers(context4Var, declarationDescriptor, interfaceC2700z, i10) : context4Var.m12757f(), lazy5);
    }

    /* JADX INFO: renamed from: b */
    public static final context4 m12706b(context4 context4Var, resolvers2 typeParameterResolver) {
        Intrinsics3.m34267g(context4Var, "<this>");
        Intrinsics3.m34267g(typeParameterResolver, "typeParameterResolver");
        return new context4(context4Var.m12752a(), typeParameterResolver, context4Var.m12754c());
    }

    /* JADX INFO: renamed from: c */
    public static final context4 m12707c(context4 context4Var, ClassOrPackageFragmentDescriptor containingDeclaration, InterfaceC2700z interfaceC2700z, int i10) {
        Intrinsics3.m34267g(context4Var, "<this>");
        Intrinsics3.m34267g(containingDeclaration, "containingDeclaration");
        return m12705a(context4Var, containingDeclaration, interfaceC2700z, i10, LazyJVM.m27661a(Lazy7.NONE, new a(context4Var, containingDeclaration)));
    }

    /* JADX INFO: renamed from: d */
    public static /* synthetic */ context4 m12708d(context4 context4Var, ClassOrPackageFragmentDescriptor classOrPackageFragmentDescriptor, InterfaceC2700z interfaceC2700z, int i10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            interfaceC2700z = null;
        }
        if ((i11 & 4) != 0) {
            i10 = 0;
        }
        return m12707c(context4Var, classOrPackageFragmentDescriptor, interfaceC2700z, i10);
    }

    /* JADX INFO: renamed from: e */
    public static final context4 m12709e(context4 context4Var, DeclarationDescriptor containingDeclaration, InterfaceC2700z typeParameterOwner, int i10) {
        Intrinsics3.m34267g(context4Var, "<this>");
        Intrinsics3.m34267g(containingDeclaration, "containingDeclaration");
        Intrinsics3.m34267g(typeParameterOwner, "typeParameterOwner");
        return m12705a(context4Var, containingDeclaration, typeParameterOwner, i10, context4Var.m12754c());
    }

    /* JADX INFO: renamed from: f */
    public static /* synthetic */ context4 m12710f(context4 context4Var, DeclarationDescriptor declarationDescriptor, InterfaceC2700z interfaceC2700z, int i10, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            i10 = 0;
        }
        return m12709e(context4Var, declarationDescriptor, interfaceC2700z, i10);
    }

    /* JADX INFO: renamed from: g */
    public static final JavaTypeQualifiersByElementType m12711g(context4 context4Var, Annotations3 additionalAnnotations) {
        Intrinsics3.m34267g(context4Var, "<this>");
        Intrinsics3.m34267g(additionalAnnotations, "additionalAnnotations");
        return context4Var.m12752a().m12716a().m10916c(context4Var.m12753b(), additionalAnnotations);
    }

    /* JADX INFO: renamed from: h */
    public static final context4 m12712h(context4 context4Var, Annotations3 additionalAnnotations) {
        Intrinsics3.m34267g(context4Var, "<this>");
        Intrinsics3.m34267g(additionalAnnotations, "additionalAnnotations");
        return additionalAnnotations.isEmpty() ? context4Var : new context4(context4Var.m12752a(), context4Var.m12757f(), LazyJVM.m27661a(Lazy7.NONE, new b(context4Var, additionalAnnotations)));
    }

    /* JADX INFO: renamed from: i */
    public static final context4 m12713i(context4 context4Var, context2 components) {
        Intrinsics3.m34267g(context4Var, "<this>");
        Intrinsics3.m34267g(components, "components");
        return new context4(components, context4Var.m12757f(), context4Var.m12754c());
    }
}
