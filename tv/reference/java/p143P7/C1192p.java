package p143P7;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import p026C7.ImplicitClassReceiver;
import p026C7.ReceiverValue;
import p080I7.KotlinType2;
import p080I7.KotlinType4;
import p125N7.TypeUtils2;
import p133O6.KotlinBuiltIns;
import p160R6.ClassDescriptor;
import p160R6.ClassifierDescriptor;
import p160R6.DeclarationDescriptor;
import p160R6.FunctionDescriptor;
import p160R6.ReceiverParameterDescriptor;
import p160R6.TypeAliasDescriptor;
import p160R6.ValueParameterDescriptor;
import p160R6.descriptorUtil;
import p160R6.findClassInModule;
import p386n6.Collections5;
import p386n6._Collections;
import p417q7.ClassId;
import p417q7.Name2;
import p447t7.DescriptorRenderer2;
import p457u7.inlineClassesUtils;
import p497y7.DescriptorUtils2;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: P7.p */
/* JADX INFO: compiled from: modifierChecks.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class C1192p extends AbstractC1178b {

    /* JADX INFO: renamed from: a */
    public static final C1192p f4509a = new C1192p();

    /* JADX INFO: renamed from: b */
    public static final List<C1184h> f4510b;

    /* JADX INFO: renamed from: P7.p$a */
    /* JADX INFO: compiled from: modifierChecks.kt */
    public static final class a extends Lambda implements Function1<FunctionDescriptor, String> {

        /* JADX INFO: renamed from: e */
        public static final a f4511e = new a();

        public a() {
            super(1);
        }

        @Override // p522kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke(FunctionDescriptor $receiver) {
            Intrinsics.m19859f($receiver, "$this$$receiver");
            List<ValueParameterDescriptor> listMo3437i = $receiver.mo3437i();
            Intrinsics.m19858e(listMo3437i, "getValueParameters(...)");
            ValueParameterDescriptor valueParameterDescriptor = (ValueParameterDescriptor) _Collections.m21936z0(listMo3437i);
            boolean z9 = false;
            if (valueParameterDescriptor != null && !DescriptorUtils2.m26255c(valueParameterDescriptor) && valueParameterDescriptor.mo5815g0() == null) {
                z9 = true;
            }
            C1192p c1192p = C1192p.f4509a;
            if (z9) {
                return null;
            }
            return "last parameter should not have a default value or be a vararg";
        }
    }

    /* JADX INFO: renamed from: P7.p$b */
    /* JADX INFO: compiled from: modifierChecks.kt */
    public static final class b extends Lambda implements Function1<FunctionDescriptor, String> {

        /* JADX INFO: renamed from: e */
        public static final b f4512e = new b();

        public b() {
            super(1);
        }

        /* JADX INFO: renamed from: b */
        public static final boolean m5289b(DeclarationDescriptor declarationDescriptor) {
            return (declarationDescriptor instanceof ClassDescriptor) && KotlinBuiltIns.m4870a0((ClassDescriptor) declarationDescriptor);
        }

        /* JADX WARN: Code duplicated, block: B:16:0x004b  */
        /* JADX WARN: Code duplicated, block: B:17:0x004d  */
        @Override // p522kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke(FunctionDescriptor $receiver) {
            boolean z9;
            Intrinsics.m19859f($receiver, "$this$$receiver");
            C1192p c1192p = C1192p.f4509a;
            DeclarationDescriptor declarationDescriptorMo1806b = $receiver.mo1806b();
            Intrinsics.m19858e(declarationDescriptorMo1806b, "getContainingDeclaration(...)");
            if (m5289b(declarationDescriptorMo1806b)) {
                z9 = true;
            } else {
                Collection<? extends FunctionDescriptor> collectionMo3434e = $receiver.mo3434e();
                Intrinsics.m19858e(collectionMo3434e, "getOverriddenDescriptors(...)");
                if (!collectionMo3434e.isEmpty()) {
                    Iterator<T> it = collectionMo3434e.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            DeclarationDescriptor declarationDescriptorMo1806b2 = ((FunctionDescriptor) it.next()).mo1806b();
                            Intrinsics.m19858e(declarationDescriptorMo1806b2, "getContainingDeclaration(...)");
                            if (m5289b(declarationDescriptorMo1806b2)) {
                            }
                        } else if (descriptorUtil.m5840c($receiver)) {
                            z9 = false;
                        }
                        z9 = true;
                    }
                } else if (descriptorUtil.m5840c($receiver)) {
                    z9 = false;
                } else {
                    z9 = true;
                }
            }
            if (z9) {
                return null;
            }
            StringBuilder sb = new StringBuilder();
            sb.append("must override ''equals()'' in Any");
            DeclarationDescriptor declarationDescriptorMo1806b3 = $receiver.mo1806b();
            Intrinsics.m19858e(declarationDescriptorMo1806b3, "getContainingDeclaration(...)");
            if (inlineClassesUtils.m25338g(declarationDescriptorMo1806b3)) {
                DescriptorRenderer2 descriptorRenderer2 = DescriptorRenderer2.f20822i;
                DeclarationDescriptor declarationDescriptorMo1806b4 = $receiver.mo1806b();
                Intrinsics.m19857d(declarationDescriptorMo1806b4, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
                KotlinType4 kotlinType4Mo1936r = ((ClassDescriptor) declarationDescriptorMo1806b4).mo1936r();
                Intrinsics.m19858e(kotlinType4Mo1936r, "getDefaultType(...)");
                sb.append(" or define ''equals(other: " + descriptorRenderer2.mo24807w(TypeUtils2.m4689y(kotlinType4Mo1936r)) + "): Boolean''");
            }
            String string = sb.toString();
            Intrinsics.m19858e(string, "toString(...)");
            return string;
        }
    }

    /* JADX INFO: renamed from: P7.p$c */
    /* JADX INFO: compiled from: modifierChecks.kt */
    public static final class c extends Lambda implements Function1<FunctionDescriptor, String> {

        /* JADX INFO: renamed from: e */
        public static final c f4513e = new c();

        public c() {
            super(1);
        }

        /* JADX WARN: Code duplicated, block: B:11:0x0028  */
        /* JADX WARN: Code duplicated, block: B:14:0x0030  */
        @Override // p522kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke(FunctionDescriptor $receiver) {
            boolean z9;
            Intrinsics.m19859f($receiver, "$this$$receiver");
            ReceiverParameterDescriptor receiverParameterDescriptorMo3433b0 = $receiver.mo3433b0();
            if (receiverParameterDescriptorMo3433b0 == null) {
                receiverParameterDescriptorMo3433b0 = $receiver.mo3436h0();
            }
            C1192p c1192p = C1192p.f4509a;
            if (receiverParameterDescriptorMo3433b0 == null) {
                z9 = false;
            } else {
                KotlinType2 returnType = $receiver.getReturnType();
                if (returnType != null) {
                    KotlinType2 type = receiverParameterDescriptorMo3433b0.getType();
                    Intrinsics.m19858e(type, "getType(...)");
                    if (!TypeUtils2.m4682r(returnType, type)) {
                        if (c1192p.m5287d($receiver, receiverParameterDescriptorMo3433b0)) {
                            z9 = false;
                        }
                    }
                } else if (c1192p.m5287d($receiver, receiverParameterDescriptorMo3433b0)) {
                    z9 = false;
                }
                z9 = true;
            }
            if (z9) {
                return null;
            }
            return "receiver must be a supertype of the return type";
        }
    }

    static {
        Name2 name2 = OperatorNameConventions.f4549k;
        AbstractC1187k.b bVar = AbstractC1187k.b.f4501b;
        C1184h c1184h = new C1184h(name2, new InterfaceC1182f[]{bVar, new AbstractC1196t.a(1)}, (Function1) null, 4, (DefaultConstructorMarker) null);
        C1184h c1184h2 = new C1184h(OperatorNameConventions.f4550l, new InterfaceC1182f[]{bVar, new AbstractC1196t.a(2)}, a.f4511e);
        Name2 name3 = OperatorNameConventions.f4540b;
        C1189m c1189m = C1189m.f4503a;
        AbstractC1196t.a aVar = new AbstractC1196t.a(2);
        C1186j c1186j = C1186j.f4497a;
        C1184h c1184h3 = new C1184h(name3, new InterfaceC1182f[]{bVar, c1189m, aVar, c1186j}, (Function1) null, 4, (DefaultConstructorMarker) null);
        C1184h c1184h4 = new C1184h(OperatorNameConventions.f4541c, new InterfaceC1182f[]{bVar, c1189m, new AbstractC1196t.a(3), c1186j}, (Function1) null, 4, (DefaultConstructorMarker) null);
        C1184h c1184h5 = new C1184h(OperatorNameConventions.f4542d, new InterfaceC1182f[]{bVar, c1189m, new AbstractC1196t.b(2), c1186j}, (Function1) null, 4, (DefaultConstructorMarker) null);
        C1184h c1184h6 = new C1184h(OperatorNameConventions.f4547i, new InterfaceC1182f[]{bVar}, (Function1) null, 4, (DefaultConstructorMarker) null);
        Name2 name4 = OperatorNameConventions.f4546h;
        AbstractC1196t.d dVar = AbstractC1196t.d.f4581b;
        AbstractC1194r.a aVar2 = AbstractC1194r.a.f4568d;
        C1184h c1184h7 = new C1184h(name4, new InterfaceC1182f[]{bVar, dVar, c1189m, aVar2}, (Function1) null, 4, (DefaultConstructorMarker) null);
        Name2 name5 = OperatorNameConventions.f4548j;
        AbstractC1196t.c cVar = AbstractC1196t.c.f4580b;
        f4510b = Collections5.m22328p(c1184h, c1184h2, c1184h3, c1184h4, c1184h5, c1184h6, c1184h7, new C1184h(name5, new InterfaceC1182f[]{bVar, cVar}, (Function1) null, 4, (DefaultConstructorMarker) null), new C1184h(OperatorNameConventions.f4551m, new InterfaceC1182f[]{bVar, cVar}, (Function1) null, 4, (DefaultConstructorMarker) null), new C1184h(OperatorNameConventions.f4552n, new InterfaceC1182f[]{bVar, cVar, aVar2}, (Function1) null, 4, (DefaultConstructorMarker) null), new C1184h(OperatorNameConventions.f4522I, new InterfaceC1182f[]{bVar, dVar, c1189m}, (Function1) null, 4, (DefaultConstructorMarker) null), new C1184h(OperatorNameConventions.f4523J, new InterfaceC1182f[]{bVar, dVar, c1189m}, (Function1) null, 4, (DefaultConstructorMarker) null), new C1184h(OperatorNameConventions.f4543e, new InterfaceC1182f[]{AbstractC1187k.a.f4500b}, b.f4512e), new C1184h(OperatorNameConventions.f4545g, new InterfaceC1182f[]{bVar, AbstractC1194r.b.f4570d, dVar, c1189m}, (Function1) null, 4, (DefaultConstructorMarker) null), new C1184h(OperatorNameConventions.f4532S, new InterfaceC1182f[]{bVar, dVar, c1189m}, (Function1) null, 4, (DefaultConstructorMarker) null), new C1184h(OperatorNameConventions.f4531R, new InterfaceC1182f[]{bVar, cVar}, (Function1) null, 4, (DefaultConstructorMarker) null), new C1184h(Collections5.m22328p(OperatorNameConventions.f4562x, OperatorNameConventions.f4563y), new InterfaceC1182f[]{bVar}, c.f4513e), new C1184h(OperatorNameConventions.f4535V, new InterfaceC1182f[]{bVar, AbstractC1194r.c.f4572d, dVar, c1189m}, (Function1) null, 4, (DefaultConstructorMarker) null), new C1184h(OperatorNameConventions.f4554p, new InterfaceC1182f[]{bVar, cVar}, (Function1) null, 4, (DefaultConstructorMarker) null));
    }

    @Override // p143P7.AbstractC1178b
    /* JADX INFO: renamed from: b */
    public List<C1184h> mo5264b() {
        return f4510b;
    }

    /* JADX INFO: renamed from: d */
    public final boolean m5287d(FunctionDescriptor functionDescriptor, ReceiverParameterDescriptor receiverParameterDescriptor) {
        ClassId classIdM26263k;
        KotlinType2 returnType;
        ReceiverValue value = receiverParameterDescriptor.getValue();
        Intrinsics.m19858e(value, "getValue(...)");
        if (!(value instanceof ImplicitClassReceiver)) {
            return false;
        }
        ClassDescriptor classDescriptorMo677p = ((ImplicitClassReceiver) value).mo677p();
        if (!classDescriptorMo677p.mo1790I() || (classIdM26263k = DescriptorUtils2.m26263k(classDescriptorMo677p)) == null) {
            return false;
        }
        ClassifierDescriptor classifierDescriptorM5867b = findClassInModule.m5867b(DescriptorUtils2.m26268p(classDescriptorMo677p), classIdM26263k);
        TypeAliasDescriptor typeAliasDescriptor = classifierDescriptorM5867b instanceof TypeAliasDescriptor ? (TypeAliasDescriptor) classifierDescriptorM5867b : null;
        if (typeAliasDescriptor == null || (returnType = functionDescriptor.getReturnType()) == null) {
            return false;
        }
        return TypeUtils2.m4682r(returnType, typeAliasDescriptor.mo1932T());
    }
}
