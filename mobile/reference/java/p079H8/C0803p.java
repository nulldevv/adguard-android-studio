package p079H8;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import p009A8.KotlinType2;
import p009A8.KotlinType4;
import p059F8.TypeUtils2;
import p068G7.KotlinBuiltIns;
import p098J7.ClassDescriptor;
import p098J7.ClassifierDescriptor;
import p098J7.DeclarationDescriptor;
import p098J7.FunctionDescriptor;
import p098J7.ReceiverParameterDescriptor;
import p098J7.TypeAliasDescriptor;
import p098J7.ValueParameterDescriptor;
import p098J7.descriptorUtil;
import p098J7.findClassInModule;
import p334f7.Collections4;
import p334f7._Collections;
import p368i8.ClassId;
import p368i8.Name2;
import p401l8.DescriptorRenderer2;
import p412m8.inlineClassesUtils;
import p456q8.DescriptorUtils2;
import p500u8.ImplicitClassReceiver;
import p500u8.ReceiverValue;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: H8.p */
/* JADX INFO: compiled from: modifierChecks.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class C0803p extends AbstractC0789b {

    /* JADX INFO: renamed from: a */
    public static final C0803p f3311a = new C0803p();

    /* JADX INFO: renamed from: b */
    public static final List<C0795h> f3312b;

    /* JADX INFO: renamed from: H8.p$a */
    /* JADX INFO: compiled from: modifierChecks.kt */
    public static final class a extends Lambda implements Function1<FunctionDescriptor, String> {

        /* JADX INFO: renamed from: e */
        public static final a f3313e = new a();

        public a() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke(FunctionDescriptor $receiver) {
            Intrinsics3.m34267g($receiver, "$this$$receiver");
            List<ValueParameterDescriptor> listMo1444i = $receiver.mo1444i();
            Intrinsics3.m34266f(listMo1444i, "getValueParameters(...)");
            ValueParameterDescriptor valueParameterDescriptor = (ValueParameterDescriptor) _Collections.m28227y0(listMo1444i);
            boolean z9 = false;
            if (valueParameterDescriptor != null && !DescriptorUtils2.m37630c(valueParameterDescriptor) && valueParameterDescriptor.mo6935d0() == null) {
                z9 = true;
            }
            C0803p c0803p = C0803p.f3311a;
            if (z9) {
                return null;
            }
            return "last parameter should not have a default value or be a vararg";
        }
    }

    /* JADX INFO: renamed from: H8.p$b */
    /* JADX INFO: compiled from: modifierChecks.kt */
    public static final class b extends Lambda implements Function1<FunctionDescriptor, String> {

        /* JADX INFO: renamed from: e */
        public static final b f3314e = new b();

        public b() {
            super(1);
        }

        /* JADX INFO: renamed from: b */
        public static final boolean m4493b(DeclarationDescriptor declarationDescriptor) {
            return (declarationDescriptor instanceof ClassDescriptor) && KotlinBuiltIns.m3929a0((ClassDescriptor) declarationDescriptor);
        }

        /* JADX WARN: Code duplicated, block: B:16:0x004b  */
        /* JADX WARN: Code duplicated, block: B:17:0x004d  */
        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke(FunctionDescriptor $receiver) {
            boolean z9;
            Intrinsics3.m34267g($receiver, "$this$$receiver");
            C0803p c0803p = C0803p.f3311a;
            DeclarationDescriptor declarationDescriptorMo1427b = $receiver.mo1427b();
            Intrinsics3.m34266f(declarationDescriptorMo1427b, "getContainingDeclaration(...)");
            if (m4493b(declarationDescriptorMo1427b)) {
                z9 = true;
            } else {
                Collection<? extends FunctionDescriptor> collectionMo1441e = $receiver.mo1441e();
                Intrinsics3.m34266f(collectionMo1441e, "getOverriddenDescriptors(...)");
                if (!collectionMo1441e.isEmpty()) {
                    Iterator<T> it = collectionMo1441e.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            DeclarationDescriptor declarationDescriptorMo1427b2 = ((FunctionDescriptor) it.next()).mo1427b();
                            Intrinsics3.m34266f(declarationDescriptorMo1427b2, "getContainingDeclaration(...)");
                            if (m4493b(declarationDescriptorMo1427b2)) {
                            }
                        } else if (descriptorUtil.m6961c($receiver)) {
                            z9 = false;
                        }
                        z9 = true;
                    }
                } else if (descriptorUtil.m6961c($receiver)) {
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
            DeclarationDescriptor declarationDescriptorMo1427b3 = $receiver.mo1427b();
            Intrinsics3.m34266f(declarationDescriptorMo1427b3, "getContainingDeclaration(...)");
            if (inlineClassesUtils.m35211g(declarationDescriptorMo1427b3)) {
                DescriptorRenderer2 descriptorRenderer2 = DescriptorRenderer2.f37028i;
                DeclarationDescriptor declarationDescriptorMo1427b4 = $receiver.mo1427b();
                Intrinsics3.m34265e(declarationDescriptorMo1427b4, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
                KotlinType4 kotlinType4Mo6912r = ((ClassDescriptor) declarationDescriptorMo1427b4).mo6912r();
                Intrinsics3.m34266f(kotlinType4Mo6912r, "getDefaultType(...)");
                sb.append(" or define ''equals(other: " + descriptorRenderer2.mo34408w(TypeUtils2.m3318y(kotlinType4Mo6912r)) + "): Boolean''");
            }
            String string = sb.toString();
            Intrinsics3.m34266f(string, "toString(...)");
            return string;
        }
    }

    /* JADX INFO: renamed from: H8.p$c */
    /* JADX INFO: compiled from: modifierChecks.kt */
    public static final class c extends Lambda implements Function1<FunctionDescriptor, String> {

        /* JADX INFO: renamed from: e */
        public static final c f3315e = new c();

        public c() {
            super(1);
        }

        /* JADX WARN: Code duplicated, block: B:11:0x0028  */
        /* JADX WARN: Code duplicated, block: B:14:0x0030  */
        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke(FunctionDescriptor $receiver) {
            boolean z9;
            Intrinsics3.m34267g($receiver, "$this$$receiver");
            ReceiverParameterDescriptor receiverParameterDescriptorMo1439Z = $receiver.mo1439Z();
            if (receiverParameterDescriptorMo1439Z == null) {
                receiverParameterDescriptorMo1439Z = $receiver.mo1442e0();
            }
            C0803p c0803p = C0803p.f3311a;
            if (receiverParameterDescriptorMo1439Z == null) {
                z9 = false;
            } else {
                KotlinType2 returnType = $receiver.getReturnType();
                if (returnType != null) {
                    KotlinType2 type = receiverParameterDescriptorMo1439Z.getType();
                    Intrinsics3.m34266f(type, "getType(...)");
                    if (!TypeUtils2.m3311r(returnType, type)) {
                        if (c0803p.m4491d($receiver, receiverParameterDescriptorMo1439Z)) {
                            z9 = false;
                        }
                    }
                } else if (c0803p.m4491d($receiver, receiverParameterDescriptorMo1439Z)) {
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
        Name2 name2 = OperatorNameConventions.f3351k;
        AbstractC0798k.b bVar = AbstractC0798k.b.f3303b;
        C0795h c0795h = new C0795h(name2, new InterfaceC0793f[]{bVar, new AbstractC0807t.a(1)}, (Function1) null, 4, (DefaultConstructorMarker) null);
        C0795h c0795h2 = new C0795h(OperatorNameConventions.f3352l, new InterfaceC0793f[]{bVar, new AbstractC0807t.a(2)}, a.f3313e);
        Name2 name3 = OperatorNameConventions.f3342b;
        C0800m c0800m = C0800m.f3305a;
        AbstractC0807t.a aVar = new AbstractC0807t.a(2);
        C0797j c0797j = C0797j.f3299a;
        C0795h c0795h3 = new C0795h(name3, new InterfaceC0793f[]{bVar, c0800m, aVar, c0797j}, (Function1) null, 4, (DefaultConstructorMarker) null);
        C0795h c0795h4 = new C0795h(OperatorNameConventions.f3343c, new InterfaceC0793f[]{bVar, c0800m, new AbstractC0807t.a(3), c0797j}, (Function1) null, 4, (DefaultConstructorMarker) null);
        C0795h c0795h5 = new C0795h(OperatorNameConventions.f3344d, new InterfaceC0793f[]{bVar, c0800m, new AbstractC0807t.b(2), c0797j}, (Function1) null, 4, (DefaultConstructorMarker) null);
        C0795h c0795h6 = new C0795h(OperatorNameConventions.f3349i, new InterfaceC0793f[]{bVar}, (Function1) null, 4, (DefaultConstructorMarker) null);
        Name2 name4 = OperatorNameConventions.f3348h;
        AbstractC0807t.d dVar = AbstractC0807t.d.f3383b;
        AbstractC0805r.a aVar2 = AbstractC0805r.a.f3370d;
        C0795h c0795h7 = new C0795h(name4, new InterfaceC0793f[]{bVar, dVar, c0800m, aVar2}, (Function1) null, 4, (DefaultConstructorMarker) null);
        Name2 name5 = OperatorNameConventions.f3350j;
        AbstractC0807t.c cVar = AbstractC0807t.c.f3382b;
        f3312b = Collections4.m28627p(c0795h, c0795h2, c0795h3, c0795h4, c0795h5, c0795h6, c0795h7, new C0795h(name5, new InterfaceC0793f[]{bVar, cVar}, (Function1) null, 4, (DefaultConstructorMarker) null), new C0795h(OperatorNameConventions.f3353m, new InterfaceC0793f[]{bVar, cVar}, (Function1) null, 4, (DefaultConstructorMarker) null), new C0795h(OperatorNameConventions.f3354n, new InterfaceC0793f[]{bVar, cVar, aVar2}, (Function1) null, 4, (DefaultConstructorMarker) null), new C0795h(OperatorNameConventions.f3324I, new InterfaceC0793f[]{bVar, dVar, c0800m}, (Function1) null, 4, (DefaultConstructorMarker) null), new C0795h(OperatorNameConventions.f3325J, new InterfaceC0793f[]{bVar, dVar, c0800m}, (Function1) null, 4, (DefaultConstructorMarker) null), new C0795h(OperatorNameConventions.f3345e, new InterfaceC0793f[]{AbstractC0798k.a.f3302b}, b.f3314e), new C0795h(OperatorNameConventions.f3347g, new InterfaceC0793f[]{bVar, AbstractC0805r.b.f3372d, dVar, c0800m}, (Function1) null, 4, (DefaultConstructorMarker) null), new C0795h(OperatorNameConventions.f3334S, new InterfaceC0793f[]{bVar, dVar, c0800m}, (Function1) null, 4, (DefaultConstructorMarker) null), new C0795h(OperatorNameConventions.f3333R, new InterfaceC0793f[]{bVar, cVar}, (Function1) null, 4, (DefaultConstructorMarker) null), new C0795h(Collections4.m28627p(OperatorNameConventions.f3364x, OperatorNameConventions.f3365y), new InterfaceC0793f[]{bVar}, c.f3315e), new C0795h(OperatorNameConventions.f3337V, new InterfaceC0793f[]{bVar, AbstractC0805r.c.f3374d, dVar, c0800m}, (Function1) null, 4, (DefaultConstructorMarker) null), new C0795h(OperatorNameConventions.f3356p, new InterfaceC0793f[]{bVar, cVar}, (Function1) null, 4, (DefaultConstructorMarker) null));
    }

    @Override // p079H8.AbstractC0789b
    /* JADX INFO: renamed from: b */
    public List<C0795h> mo4467b() {
        return f3312b;
    }

    /* JADX INFO: renamed from: d */
    public final boolean m4491d(FunctionDescriptor functionDescriptor, ReceiverParameterDescriptor receiverParameterDescriptor) {
        ClassId classIdM37638k;
        KotlinType2 returnType;
        ReceiverValue value = receiverParameterDescriptor.getValue();
        Intrinsics3.m34266f(value, "getValue(...)");
        if (!(value instanceof ImplicitClassReceiver)) {
            return false;
        }
        ClassDescriptor classDescriptorMo38474q = ((ImplicitClassReceiver) value).mo38474q();
        if (!classDescriptorMo38474q.mo1436J() || (classIdM37638k = DescriptorUtils2.m37638k(classDescriptorMo38474q)) == null) {
            return false;
        }
        ClassifierDescriptor classifierDescriptorM6988b = findClassInModule.m6988b(DescriptorUtils2.m37643p(classDescriptorMo38474q), classIdM37638k);
        TypeAliasDescriptor typeAliasDescriptor = classifierDescriptorM6988b instanceof TypeAliasDescriptor ? (TypeAliasDescriptor) classifierDescriptorM6988b : null;
        if (typeAliasDescriptor == null || (returnType = functionDescriptor.getReturnType()) == null) {
            return false;
        }
        return TypeUtils2.m3311r(returnType, typeAliasDescriptor.mo6919S());
    }
}
