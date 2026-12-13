package p287d7;

import p016B6.InterfaceC0107a;
import p160R6.ClassOrPackageFragmentDescriptor;
import p160R6.DeclarationDescriptor;
import p169S6.Annotations3;
import p242a7.JavaTypeQualifiersByElementType;
import p327h7.InterfaceC5549z;
import p376m6.Lazy5;
import p376m6.Lazy7;
import p376m6.LazyJVM;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: d7.a, reason: use source file name */
/* JADX INFO: compiled from: context.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class context3 {

    /* JADX INFO: renamed from: d7.a$a */
    /* JADX INFO: compiled from: context.kt */
    public static final class a extends Lambda implements InterfaceC0107a<JavaTypeQualifiersByElementType> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ context6 f12139e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ ClassOrPackageFragmentDescriptor f12140i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(context6 context6Var, ClassOrPackageFragmentDescriptor classOrPackageFragmentDescriptor) {
            super(0);
            this.f12139e = context6Var;
            this.f12140i = classOrPackageFragmentDescriptor;
        }

        @Override // p016B6.InterfaceC0107a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final JavaTypeQualifiersByElementType invoke() {
            return context3.m14371g(this.f12139e, this.f12140i.getAnnotations());
        }
    }

    /* JADX INFO: renamed from: d7.a$b */
    /* JADX INFO: compiled from: context.kt */
    public static final class b extends Lambda implements InterfaceC0107a<JavaTypeQualifiersByElementType> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ context6 f12141e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Annotations3 f12142i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(context6 context6Var, Annotations3 annotations3) {
            super(0);
            this.f12141e = context6Var;
            this.f12142i = annotations3;
        }

        @Override // p016B6.InterfaceC0107a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final JavaTypeQualifiersByElementType invoke() {
            return context3.m14371g(this.f12141e, this.f12142i);
        }
    }

    /* JADX INFO: renamed from: a */
    public static final context6 m14365a(context6 context6Var, DeclarationDescriptor declarationDescriptor, InterfaceC5549z interfaceC5549z, int i9, Lazy5<JavaTypeQualifiersByElementType> lazy5) {
        return new context6(context6Var.m14412a(), interfaceC5549z != null ? new resolvers(context6Var, declarationDescriptor, interfaceC5549z, i9) : context6Var.m14417f(), lazy5);
    }

    /* JADX INFO: renamed from: b */
    public static final context6 m14366b(context6 context6Var, resolvers2 typeParameterResolver) {
        Intrinsics.m19859f(context6Var, "<this>");
        Intrinsics.m19859f(typeParameterResolver, "typeParameterResolver");
        return new context6(context6Var.m14412a(), typeParameterResolver, context6Var.m14414c());
    }

    /* JADX INFO: renamed from: c */
    public static final context6 m14367c(context6 context6Var, ClassOrPackageFragmentDescriptor containingDeclaration, InterfaceC5549z interfaceC5549z, int i9) {
        Intrinsics.m19859f(context6Var, "<this>");
        Intrinsics.m19859f(containingDeclaration, "containingDeclaration");
        return m14365a(context6Var, containingDeclaration, interfaceC5549z, i9, LazyJVM.m21606b(Lazy7.NONE, new a(context6Var, containingDeclaration)));
    }

    /* JADX INFO: renamed from: d */
    public static /* synthetic */ context6 m14368d(context6 context6Var, ClassOrPackageFragmentDescriptor classOrPackageFragmentDescriptor, InterfaceC5549z interfaceC5549z, int i9, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            interfaceC5549z = null;
        }
        if ((i10 & 4) != 0) {
            i9 = 0;
        }
        return m14367c(context6Var, classOrPackageFragmentDescriptor, interfaceC5549z, i9);
    }

    /* JADX INFO: renamed from: e */
    public static final context6 m14369e(context6 context6Var, DeclarationDescriptor containingDeclaration, InterfaceC5549z typeParameterOwner, int i9) {
        Intrinsics.m19859f(context6Var, "<this>");
        Intrinsics.m19859f(containingDeclaration, "containingDeclaration");
        Intrinsics.m19859f(typeParameterOwner, "typeParameterOwner");
        return m14365a(context6Var, containingDeclaration, typeParameterOwner, i9, context6Var.m14414c());
    }

    /* JADX INFO: renamed from: f */
    public static /* synthetic */ context6 m14370f(context6 context6Var, DeclarationDescriptor declarationDescriptor, InterfaceC5549z interfaceC5549z, int i9, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            i9 = 0;
        }
        return m14369e(context6Var, declarationDescriptor, interfaceC5549z, i9);
    }

    /* JADX INFO: renamed from: g */
    public static final JavaTypeQualifiersByElementType m14371g(context6 context6Var, Annotations3 additionalAnnotations) {
        Intrinsics.m19859f(context6Var, "<this>");
        Intrinsics.m19859f(additionalAnnotations, "additionalAnnotations");
        return context6Var.m14412a().m14376a().m8787c(context6Var.m14413b(), additionalAnnotations);
    }

    /* JADX INFO: renamed from: h */
    public static final context6 m14372h(context6 context6Var, Annotations3 additionalAnnotations) {
        Intrinsics.m19859f(context6Var, "<this>");
        Intrinsics.m19859f(additionalAnnotations, "additionalAnnotations");
        return additionalAnnotations.isEmpty() ? context6Var : new context6(context6Var.m14412a(), context6Var.m14417f(), LazyJVM.m21606b(Lazy7.NONE, new b(context6Var, additionalAnnotations)));
    }

    /* JADX INFO: renamed from: i */
    public static final context6 m14373i(context6 context6Var, context4 components) {
        Intrinsics.m19859f(context6Var, "<this>");
        Intrinsics.m19859f(components, "components");
        return new context6(components, context6Var.m14417f(), context6Var.m14414c());
    }
}
