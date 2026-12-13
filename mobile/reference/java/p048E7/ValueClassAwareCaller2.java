package p048E7;

import ch.qos.logback.core.CoreConstants;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import p009A8.KotlinType2;
import p009A8.KotlinType4;
import p009A8.TypeSubstitution4;
import p009A8.TypeUtils;
import p038D7.C11746N;
import p038D7.KotlinReflectionInternalError;
import p068G7.KotlinBuiltIns;
import p098J7.CallableMemberDescriptor;
import p098J7.ClassDescriptor;
import p098J7.ClassifierDescriptor;
import p098J7.ConstructorDescriptor;
import p098J7.DeclarationDescriptor;
import p098J7.MultiFieldValueClassRepresentation;
import p098J7.PropertyDescriptor2;
import p098J7.ReceiverParameterDescriptor;
import p098J7.ValueParameterDescriptor;
import p098J7.VariableDescriptor;
import p323e7.Tuples;
import p334f7.CollectionsJVM;
import p334f7.Iterables2;
import p334f7.MutableCollections;
import p357h8.ClassMapperLite;
import p368i8.ClassId;
import p368i8.Name2;
import p412m8.inlineClassesUtils;
import p456q8.DescriptorUtils2;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: E7.k, reason: use source file name */
/* JADX INFO: compiled from: ValueClassAwareCaller.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a'\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\n\u0010\u000b\u001a\u001f\u0010\f\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\f\u0010\r\u001a/\u0010\u0014\u001a\u00020\u0013*\u0006\u0012\u0002\b\u00030\u000e2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0014\u0010\u0015\u001a1\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\b2\u0006\u0010\u0007\u001a\u00020\u00062\u0012\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00110\u0016H\u0002¢\u0006\u0004\b\u001a\u0010\u001b\u001a=\u0010\u001e\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e\"\n\b\u0000\u0010\u001d*\u0004\u0018\u00010\u001c*\b\u0012\u0004\u0012\u00028\u00000\u000e2\u0006\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\u0012\u001a\u00020\u0011H\u0000¢\u0006\u0004\b\u001e\u0010\u001f\u001a\u0013\u0010 \u001a\u00020\u0011*\u00020\u0006H\u0002¢\u0006\u0004\b \u0010!\u001a\u001f\u0010#\u001a\u00020\t*\u0006\u0012\u0002\b\u00030\"2\u0006\u0010\u0007\u001a\u00020\u0006H\u0000¢\u0006\u0004\b#\u0010$\u001a\u001f\u0010%\u001a\u00020\t*\u0006\u0012\u0002\b\u00030\"2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b%\u0010$\u001a\u0019\u0010&\u001a\b\u0012\u0002\b\u0003\u0018\u00010\"*\u00020\u0019H\u0002¢\u0006\u0004\b&\u0010'\u001a\u001b\u0010)\u001a\b\u0012\u0002\b\u0003\u0018\u00010\"*\u0004\u0018\u00010(H\u0000¢\u0006\u0004\b)\u0010*\u001a\u001f\u0010,\u001a\u0004\u0018\u00010+*\u0004\u0018\u00010+2\u0006\u0010\u0007\u001a\u00020\u0006H\u0000¢\u0006\u0004\b,\u0010-\"\u001a\u00100\u001a\u0004\u0018\u00010\u0019*\u00020\u00068BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b.\u0010/¨\u00061"}, m34209d2 = {"LJ7/h;", "", "t", "(LJ7/h;)Ljava/lang/String;", "LA8/O;", "type", "LJ7/b;", "descriptor", "", "Ljava/lang/reflect/Method;", "o", "(LA8/O;LJ7/b;)Ljava/util/List;", "m", "(LA8/O;)Ljava/util/List;", "LE7/e;", "", "expectedArgsSize", "", "isDefault", "Le7/E;", "f", "(LE7/e;ILJ7/b;Z)V", "Lkotlin/Function1;", "LJ7/e;", "isSpecificClass", "LA8/G;", "q", "(LJ7/b;Lkotlin/jvm/functions/Function1;)Ljava/util/List;", "Ljava/lang/reflect/Member;", "M", "h", "(LE7/e;LJ7/b;Z)LE7/e;", "p", "(LJ7/b;)Z", "Ljava/lang/Class;", "l", "(Ljava/lang/Class;LJ7/b;)Ljava/lang/reflect/Method;", "j", "r", "(LA8/G;)Ljava/lang/Class;", "LJ7/m;", "s", "(LJ7/m;)Ljava/lang/Class;", "", "g", "(Ljava/lang/Object;LJ7/b;)Ljava/lang/Object;", "getExpectedReceiverType", "(Lorg/jetbrains/kotlin/descriptors/CallableMemberDescriptor;)Lorg/jetbrains/kotlin/types/KotlinType;", "expectedReceiverType", "kotlin-reflection"}, m34210k = 2, m34211mv = {1, 9, 0})
public final class ValueClassAwareCaller2 {
    /* JADX INFO: renamed from: f */
    public static final void m3040f(Caller2<?> caller2, int i10, CallableMemberDescriptor callableMemberDescriptor, boolean z9) {
        if (Caller3.m3022a(caller2) == i10) {
            return;
        }
        throw new KotlinReflectionInternalError("Inconsistent number of parameters in the descriptor and Java reflection object: " + Caller3.m3022a(caller2) + " != " + i10 + "\nCalling: " + callableMemberDescriptor + "\nParameter types: " + caller2.mo2998a() + ")\nDefault: " + z9);
    }

    /* JADX INFO: renamed from: g */
    public static final Object m3041g(Object obj, CallableMemberDescriptor descriptor) {
        KotlinType2 kotlinType2M3045k;
        Class<?> clsM3052r;
        Method methodM3046l;
        Intrinsics3.m34267g(descriptor, "descriptor");
        return (((descriptor instanceof PropertyDescriptor2) && inlineClassesUtils.m35209e((VariableDescriptor) descriptor)) || (kotlinType2M3045k = m3045k(descriptor)) == null || (clsM3052r = m3052r(kotlinType2M3045k)) == null || (methodM3046l = m3046l(clsM3052r, descriptor)) == null) ? obj : methodM3046l.invoke(obj, null);
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0058  */
    /* JADX WARN: Code duplicated, block: B:23:0x0062  */
    /* JADX WARN: Code duplicated, block: B:28:0x007c  */
    /* JADX WARN: Code duplicated, block: B:31:0x0084  */
    /* JADX WARN: Code duplicated, block: B:36:0x008a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:37:? A[LOOP:0: B:21:0x005c->B:37:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: h */
    public static final <M extends Member> Caller2<M> m3042h(Caller2<? extends M> caller2, CallableMemberDescriptor descriptor, boolean z9) {
        List<ValueParameterDescriptor> listMo1444i;
        Iterator<T> it;
        KotlinType2 type;
        KotlinType2 returnType;
        Intrinsics3.m34267g(caller2, "<this>");
        Intrinsics3.m34267g(descriptor, "descriptor");
        if (!inlineClassesUtils.m35205a(descriptor)) {
            List<ReceiverParameterDescriptor> listMo1447j0 = descriptor.mo1447j0();
            Intrinsics3.m34266f(listMo1447j0, "getContextReceiverParameters(...)");
            if ((listMo1447j0 instanceof Collection) && listMo1447j0.isEmpty()) {
                listMo1444i = descriptor.mo1444i();
                Intrinsics3.m34266f(listMo1444i, "getValueParameters(...)");
                if (!(listMo1444i instanceof Collection)) {
                    it = listMo1444i.iterator();
                    while (it.hasNext()) {
                        type = ((ValueParameterDescriptor) it.next()).getType();
                        Intrinsics3.m34266f(type, "getType(...)");
                        if (inlineClassesUtils.m35212h(type)) {
                        }
                    }
                    returnType = descriptor.getReturnType();
                    if (returnType != null) {
                    }
                }
                it = listMo1444i.iterator();
                while (it.hasNext()) {
                    type = ((ValueParameterDescriptor) it.next()).getType();
                    Intrinsics3.m34266f(type, "getType(...)");
                    if (inlineClassesUtils.m35212h(type)) {
                    }
                }
                returnType = descriptor.getReturnType();
                if (returnType != null) {
                }
            }
            Iterator<T> it2 = listMo1447j0.iterator();
            while (it2.hasNext()) {
                KotlinType2 type2 = ((ReceiverParameterDescriptor) it2.next()).getType();
                Intrinsics3.m34266f(type2, "getType(...)");
                if (inlineClassesUtils.m35212h(type2)) {
                }
            }
            listMo1444i = descriptor.mo1444i();
            Intrinsics3.m34266f(listMo1444i, "getValueParameters(...)");
            if (!(listMo1444i instanceof Collection) && listMo1444i.isEmpty()) {
                returnType = descriptor.getReturnType();
                return returnType != null ? caller2 : caller2;
            }
            it = listMo1444i.iterator();
            while (it.hasNext()) {
                type = ((ValueParameterDescriptor) it.next()).getType();
                Intrinsics3.m34266f(type, "getType(...)");
                if (inlineClassesUtils.m35212h(type)) {
                }
            }
            returnType = descriptor.getReturnType();
            if ((returnType != null || !inlineClassesUtils.m35207c(returnType)) && !m3050p(descriptor)) {
            }
        }
        return new ValueClassAwareCaller(descriptor, caller2, z9);
    }

    /* JADX INFO: renamed from: i */
    public static /* synthetic */ Caller2 m3043i(Caller2 caller2, CallableMemberDescriptor callableMemberDescriptor, boolean z9, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z9 = false;
        }
        return m3042h(caller2, callableMemberDescriptor, z9);
    }

    /* JADX INFO: renamed from: j */
    public static final Method m3044j(Class<?> cls, CallableMemberDescriptor callableMemberDescriptor) {
        try {
            Method declaredMethod = cls.getDeclaredMethod("box-impl", m3046l(cls, callableMemberDescriptor).getReturnType());
            Intrinsics3.m34264d(declaredMethod);
            return declaredMethod;
        } catch (NoSuchMethodException unused) {
            throw new KotlinReflectionInternalError("No box method found in inline class: " + cls + " (calling " + callableMemberDescriptor + CoreConstants.RIGHT_PARENTHESIS_CHAR);
        }
    }

    /* JADX INFO: renamed from: k */
    public static final KotlinType2 m3045k(CallableMemberDescriptor callableMemberDescriptor) {
        ReceiverParameterDescriptor receiverParameterDescriptorMo1442e0 = callableMemberDescriptor.mo1442e0();
        ReceiverParameterDescriptor receiverParameterDescriptorMo1439Z = callableMemberDescriptor.mo1439Z();
        if (receiverParameterDescriptorMo1442e0 != null) {
            return receiverParameterDescriptorMo1442e0.getType();
        }
        if (receiverParameterDescriptorMo1439Z != null) {
            if (callableMemberDescriptor instanceof ConstructorDescriptor) {
                return receiverParameterDescriptorMo1439Z.getType();
            }
            DeclarationDescriptor declarationDescriptorMo1427b = callableMemberDescriptor.mo1427b();
            ClassDescriptor classDescriptor = declarationDescriptorMo1427b instanceof ClassDescriptor ? (ClassDescriptor) declarationDescriptorMo1427b : null;
            if (classDescriptor != null) {
                return classDescriptor.mo6912r();
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: l */
    public static final Method m3046l(Class<?> cls, CallableMemberDescriptor descriptor) {
        Intrinsics3.m34267g(cls, "<this>");
        Intrinsics3.m34267g(descriptor, "descriptor");
        try {
            Method declaredMethod = cls.getDeclaredMethod("unbox-impl", null);
            Intrinsics3.m34264d(declaredMethod);
            return declaredMethod;
        } catch (NoSuchMethodException unused) {
            throw new KotlinReflectionInternalError("No unbox method found in inline class: " + cls + " (calling " + descriptor + CoreConstants.RIGHT_PARENTHESIS_CHAR);
        }
    }

    /* JADX INFO: renamed from: m */
    public static final List<Method> m3047m(KotlinType4 type) {
        Intrinsics3.m34267g(type, "type");
        List<String> listM3048n = m3048n(TypeSubstitution4.m528a(type));
        if (listM3048n == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(Iterables2.m28635x(listM3048n, 10));
        Iterator<T> it = listM3048n.iterator();
        while (it.hasNext()) {
            arrayList.add("unbox-impl-" + ((String) it.next()));
        }
        ClassifierDescriptor classifierDescriptorMo290r = type.mo253J0().mo290r();
        Intrinsics3.m34265e(classifierDescriptorMo290r, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
        Class<?> clsM1937s = C11746N.m1937s((ClassDescriptor) classifierDescriptorMo290r);
        Intrinsics3.m34264d(clsM1937s);
        ArrayList arrayList2 = new ArrayList(Iterables2.m28635x(arrayList, 10));
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            arrayList2.add(clsM1937s.getDeclaredMethod((String) it2.next(), null));
        }
        return arrayList2;
    }

    /* JADX INFO: renamed from: n */
    public static final List<String> m3048n(KotlinType4 kotlinType4) {
        Collection collectionM28616e;
        if (!inlineClassesUtils.m35213i(kotlinType4)) {
            return null;
        }
        ClassifierDescriptor classifierDescriptorMo290r = kotlinType4.mo253J0().mo290r();
        Intrinsics3.m34265e(classifierDescriptorMo290r, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
        MultiFieldValueClassRepresentation<KotlinType4> multiFieldValueClassRepresentationM37644q = DescriptorUtils2.m37644q((ClassDescriptor) classifierDescriptorMo290r);
        Intrinsics3.m34264d(multiFieldValueClassRepresentationM37644q);
        Collection<Tuples> collectionMo6867b = multiFieldValueClassRepresentationM37644q.mo6867b();
        ArrayList arrayList = new ArrayList();
        for (Tuples tuples : collectionMo6867b) {
            Name2 name2 = (Name2) tuples.m27664a();
            List<String> listM3048n = m3048n((KotlinType4) tuples.m27665b());
            if (listM3048n != null) {
                collectionM28616e = new ArrayList(Iterables2.m28635x(listM3048n, 10));
                Iterator<T> it = listM3048n.iterator();
                while (it.hasNext()) {
                    collectionM28616e.add(name2.m29902f() + CoreConstants.DASH_CHAR + ((String) it.next()));
                }
            } else {
                collectionM28616e = CollectionsJVM.m28616e(name2.m29902f());
            }
            MutableCollections.m28640C(arrayList, collectionM28616e);
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: o */
    public static final List<Method> m3049o(KotlinType4 kotlinType4, CallableMemberDescriptor callableMemberDescriptor) {
        Method methodM3046l;
        List<Method> listM3047m = m3047m(kotlinType4);
        if (listM3047m != null) {
            return listM3047m;
        }
        Class<?> clsM3052r = m3052r(kotlinType4);
        if (clsM3052r == null || (methodM3046l = m3046l(clsM3052r, callableMemberDescriptor)) == null) {
            return null;
        }
        return CollectionsJVM.m28616e(methodM3046l);
    }

    /* JADX INFO: renamed from: p */
    public static final boolean m3050p(CallableMemberDescriptor callableMemberDescriptor) {
        KotlinType2 kotlinType2M3045k = m3045k(callableMemberDescriptor);
        return kotlinType2M3045k != null && inlineClassesUtils.m35212h(kotlinType2M3045k);
    }

    /* JADX INFO: renamed from: q */
    public static final List<KotlinType2> m3051q(CallableMemberDescriptor callableMemberDescriptor, Function1<? super ClassDescriptor, Boolean> function1) {
        ArrayList arrayList = new ArrayList();
        ReceiverParameterDescriptor receiverParameterDescriptorMo1442e0 = callableMemberDescriptor.mo1442e0();
        KotlinType2 type = receiverParameterDescriptorMo1442e0 != null ? receiverParameterDescriptorMo1442e0.getType() : null;
        if (type != null) {
            arrayList.add(type);
        } else if (callableMemberDescriptor instanceof ConstructorDescriptor) {
            ClassDescriptor classDescriptorMo6939z = ((ConstructorDescriptor) callableMemberDescriptor).mo6939z();
            Intrinsics3.m34266f(classDescriptorMo6939z, "getConstructedClass(...)");
            if (classDescriptorMo6939z.mo4423K()) {
                DeclarationDescriptor declarationDescriptorMo1427b = classDescriptorMo6939z.mo1427b();
                Intrinsics3.m34265e(declarationDescriptorMo1427b, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
                arrayList.add(((ClassDescriptor) declarationDescriptorMo1427b).mo6912r());
            }
        } else {
            DeclarationDescriptor declarationDescriptorMo1427b2 = callableMemberDescriptor.mo1427b();
            Intrinsics3.m34266f(declarationDescriptorMo1427b2, "getContainingDeclaration(...)");
            if ((declarationDescriptorMo1427b2 instanceof ClassDescriptor) && function1.invoke(declarationDescriptorMo1427b2).booleanValue()) {
                arrayList.add(((ClassDescriptor) declarationDescriptorMo1427b2).mo6912r());
            }
        }
        List<ValueParameterDescriptor> listMo1444i = callableMemberDescriptor.mo1444i();
        Intrinsics3.m34266f(listMo1444i, "getValueParameters(...)");
        Iterator<T> it = listMo1444i.iterator();
        while (it.hasNext()) {
            arrayList.add(((ValueParameterDescriptor) it.next()).getType());
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: r */
    public static final Class<?> m3052r(KotlinType2 kotlinType2) {
        Class<?> clsM3053s = m3053s(kotlinType2.mo253J0().mo290r());
        if (clsM3053s == null) {
            return null;
        }
        if (!TypeUtils.m580l(kotlinType2)) {
            return clsM3053s;
        }
        KotlinType2 kotlinType2M35215k = inlineClassesUtils.m35215k(kotlinType2);
        if (kotlinType2M35215k == null || TypeUtils.m580l(kotlinType2M35215k) || KotlinBuiltIns.m3951s0(kotlinType2M35215k)) {
            return null;
        }
        return clsM3053s;
    }

    /* JADX INFO: renamed from: s */
    public static final Class<?> m3053s(DeclarationDescriptor declarationDescriptor) {
        if (!(declarationDescriptor instanceof ClassDescriptor) || !inlineClassesUtils.m35206b(declarationDescriptor)) {
            return null;
        }
        ClassDescriptor classDescriptor = (ClassDescriptor) declarationDescriptor;
        Class<?> clsM1937s = C11746N.m1937s(classDescriptor);
        if (clsM1937s != null) {
            return clsM1937s;
        }
        throw new KotlinReflectionInternalError("Class object for the class " + classDescriptor.getName() + " cannot be found (classId=" + DescriptorUtils2.m37638k((ClassifierDescriptor) declarationDescriptor) + CoreConstants.RIGHT_PARENTHESIS_CHAR);
    }

    /* JADX INFO: renamed from: t */
    public static final String m3054t(ClassifierDescriptor classifierDescriptor) {
        Intrinsics3.m34267g(classifierDescriptor, "<this>");
        ClassId classIdM37638k = DescriptorUtils2.m37638k(classifierDescriptor);
        Intrinsics3.m34264d(classIdM37638k);
        String strM29855c = classIdM37638k.m29855c();
        Intrinsics3.m34266f(strM29855c, "asString(...)");
        return ClassMapperLite.m29605b(strM29855c);
    }
}
