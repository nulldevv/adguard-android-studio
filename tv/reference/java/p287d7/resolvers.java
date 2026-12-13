package p287d7;

import java.util.Map;
import p071H7.storage4;
import p160R6.DeclarationDescriptor;
import p160R6.TypeParameterDescriptor;
import p170S7.collections;
import p297e7.LazyJavaTypeParameterDescriptor;
import p327h7.InterfaceC5548y;
import p327h7.InterfaceC5549z;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: d7.h, reason: use source file name */
/* JADX INFO: compiled from: resolvers.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class resolvers implements resolvers2 {

    /* JADX INFO: renamed from: a */
    public final context6 f12182a;

    /* JADX INFO: renamed from: b */
    public final DeclarationDescriptor f12183b;

    /* JADX INFO: renamed from: c */
    public final int f12184c;

    /* JADX INFO: renamed from: d */
    public final Map<InterfaceC5548y, Integer> f12185d;

    /* JADX INFO: renamed from: e */
    public final storage4<InterfaceC5548y, LazyJavaTypeParameterDescriptor> f12186e;

    /* JADX INFO: renamed from: d7.h$a */
    /* JADX INFO: compiled from: resolvers.kt */
    public static final class a extends Lambda implements Function1<InterfaceC5548y, LazyJavaTypeParameterDescriptor> {
        public a() {
            super(1);
        }

        @Override // p522kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final LazyJavaTypeParameterDescriptor invoke(InterfaceC5548y typeParameter) {
            Intrinsics.m19859f(typeParameter, "typeParameter");
            Integer num = (Integer) resolvers.this.f12185d.get(typeParameter);
            if (num == null) {
                return null;
            }
            resolvers resolversVar = resolvers.this;
            return new LazyJavaTypeParameterDescriptor(context3.m14372h(context3.m14366b(resolversVar.f12182a, resolversVar), resolversVar.f12183b.getAnnotations()), typeParameter, resolversVar.f12184c + num.intValue(), resolversVar.f12183b);
        }
    }

    public resolvers(context6 c9, DeclarationDescriptor containingDeclaration, InterfaceC5549z typeParameterOwner, int i9) {
        Intrinsics.m19859f(c9, "c");
        Intrinsics.m19859f(containingDeclaration, "containingDeclaration");
        Intrinsics.m19859f(typeParameterOwner, "typeParameterOwner");
        this.f12182a = c9;
        this.f12183b = containingDeclaration;
        this.f12184c = i9;
        this.f12185d = collections.m6157d(typeParameterOwner.getTypeParameters());
        this.f12186e = c9.m14416e().mo2310i(new a());
    }

    @Override // p287d7.resolvers2
    /* JADX INFO: renamed from: a */
    public TypeParameterDescriptor mo14423a(InterfaceC5548y javaTypeParameter) {
        Intrinsics.m19859f(javaTypeParameter, "javaTypeParameter");
        LazyJavaTypeParameterDescriptor lazyJavaTypeParameterDescriptorInvoke = this.f12186e.invoke(javaTypeParameter);
        return lazyJavaTypeParameterDescriptorInvoke != null ? lazyJavaTypeParameterDescriptorInvoke : this.f12182a.m14417f().mo14423a(javaTypeParameter);
    }
}
