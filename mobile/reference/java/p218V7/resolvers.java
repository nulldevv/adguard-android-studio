package p218V7;

import java.util.Map;
import p098J7.DeclarationDescriptor;
import p098J7.TypeParameterDescriptor;
import p109K8.collections;
import p228W7.LazyJavaTypeParameterDescriptor;
import p258Z7.InterfaceC2699y;
import p258Z7.InterfaceC2700z;
import p553z8.storage4;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: V7.h, reason: use source file name */
/* JADX INFO: compiled from: resolvers.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class resolvers implements resolvers2 {

    /* JADX INFO: renamed from: a */
    public final context4 f11292a;

    /* JADX INFO: renamed from: b */
    public final DeclarationDescriptor f11293b;

    /* JADX INFO: renamed from: c */
    public final int f11294c;

    /* JADX INFO: renamed from: d */
    public final Map<InterfaceC2699y, Integer> f11295d;

    /* JADX INFO: renamed from: e */
    public final storage4<InterfaceC2699y, LazyJavaTypeParameterDescriptor> f11296e;

    /* JADX INFO: renamed from: V7.h$a */
    /* JADX INFO: compiled from: resolvers.kt */
    public static final class a extends Lambda implements Function1<InterfaceC2699y, LazyJavaTypeParameterDescriptor> {
        public a() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final LazyJavaTypeParameterDescriptor invoke(InterfaceC2699y typeParameter) {
            Intrinsics3.m34267g(typeParameter, "typeParameter");
            Integer num = (Integer) resolvers.this.f11295d.get(typeParameter);
            if (num == null) {
                return null;
            }
            resolvers resolversVar = resolvers.this;
            return new LazyJavaTypeParameterDescriptor(context.m12712h(context.m12706b(resolversVar.f11292a, resolversVar), resolversVar.f11293b.getAnnotations()), typeParameter, resolversVar.f11294c + num.intValue(), resolversVar.f11293b);
        }
    }

    public resolvers(context4 c10, DeclarationDescriptor containingDeclaration, InterfaceC2700z typeParameterOwner, int i10) {
        Intrinsics3.m34267g(c10, "c");
        Intrinsics3.m34267g(containingDeclaration, "containingDeclaration");
        Intrinsics3.m34267g(typeParameterOwner, "typeParameterOwner");
        this.f11292a = c10;
        this.f11293b = containingDeclaration;
        this.f11294c = i10;
        this.f11295d = collections.m7231d(typeParameterOwner.getTypeParameters());
        this.f11296e = c10.m12756e().mo40852i(new a());
    }

    @Override // p218V7.resolvers2
    /* JADX INFO: renamed from: a */
    public TypeParameterDescriptor mo12763a(InterfaceC2699y javaTypeParameter) {
        Intrinsics3.m34267g(javaTypeParameter, "javaTypeParameter");
        LazyJavaTypeParameterDescriptor lazyJavaTypeParameterDescriptorInvoke = this.f11296e.invoke(javaTypeParameter);
        return lazyJavaTypeParameterDescriptorInvoke != null ? lazyJavaTypeParameterDescriptorInvoke : this.f11292a.m12757f().mo12763a(javaTypeParameter);
    }
}
