package p115M6;

import ch.qos.logback.core.CoreConstants;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import p080I7.KotlinType2;
import p080I7.KotlinType4;
import p080I7.TypeSubstitution4;
import p080I7.TypeUtils;
import p106L6.C7932N;
import p106L6.KotlinReflectionInternalError;
import p133O6.KotlinBuiltIns;
import p160R6.CallableMemberDescriptor;
import p160R6.ClassDescriptor;
import p160R6.ClassifierDescriptor;
import p160R6.ConstructorDescriptor;
import p160R6.DeclarationDescriptor;
import p160R6.MultiFieldValueClassRepresentation;
import p160R6.PropertyDescriptor2;
import p160R6.ReceiverParameterDescriptor;
import p160R6.ValueParameterDescriptor;
import p160R6.VariableDescriptor;
import p376m6.Tuples;
import p386n6.CollectionsJVM;
import p386n6.Iterables2;
import p386n6.MutableCollections;
import p407p7.ClassMapperLite;
import p417q7.ClassId;
import p417q7.Name2;
import p457u7.inlineClassesUtils;
import p497y7.DescriptorUtils2;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: M6.k, reason: use source file name */
/* JADX INFO: compiled from: ValueClassAwareCaller.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m19801d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a'\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\n\u0010\u000b\u001a\u001f\u0010\f\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\f\u0010\r\u001a/\u0010\u0014\u001a\u00020\u0013*\u0006\u0012\u0002\b\u00030\u000e2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0014\u0010\u0015\u001a1\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\b2\u0006\u0010\u0007\u001a\u00020\u00062\u0012\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00110\u0016H\u0002¢\u0006\u0004\b\u001a\u0010\u001b\u001a=\u0010\u001e\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e\"\n\b\u0000\u0010\u001d*\u0004\u0018\u00010\u001c*\b\u0012\u0004\u0012\u00028\u00000\u000e2\u0006\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\u0012\u001a\u00020\u0011H\u0000¢\u0006\u0004\b\u001e\u0010\u001f\u001a\u0013\u0010 \u001a\u00020\u0011*\u00020\u0006H\u0002¢\u0006\u0004\b \u0010!\u001a\u001f\u0010#\u001a\u00020\t*\u0006\u0012\u0002\b\u00030\"2\u0006\u0010\u0007\u001a\u00020\u0006H\u0000¢\u0006\u0004\b#\u0010$\u001a\u001f\u0010%\u001a\u00020\t*\u0006\u0012\u0002\b\u00030\"2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b%\u0010$\u001a\u0019\u0010&\u001a\b\u0012\u0002\b\u0003\u0018\u00010\"*\u00020\u0019H\u0002¢\u0006\u0004\b&\u0010'\u001a\u001b\u0010)\u001a\b\u0012\u0002\b\u0003\u0018\u00010\"*\u0004\u0018\u00010(H\u0000¢\u0006\u0004\b)\u0010*\u001a\u001f\u0010,\u001a\u0004\u0018\u00010+*\u0004\u0018\u00010+2\u0006\u0010\u0007\u001a\u00020\u0006H\u0000¢\u0006\u0004\b,\u0010-\"\u001a\u00100\u001a\u0004\u0018\u00010\u0019*\u00020\u00068BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b.\u0010/¨\u00061"}, m19802d2 = {"LR6/h;", "", "t", "(LR6/h;)Ljava/lang/String;", "LI7/O;", "type", "LR6/b;", "descriptor", "", "Ljava/lang/reflect/Method;", "o", "(LI7/O;LR6/b;)Ljava/util/List;", "m", "(LI7/O;)Ljava/util/List;", "LM6/e;", "", "expectedArgsSize", "", "isDefault", "Lm6/E;", "f", "(LM6/e;ILR6/b;Z)V", "Lkotlin/Function1;", "LR6/e;", "isSpecificClass", "LI7/G;", "q", "(LR6/b;Lkotlin/jvm/functions/Function1;)Ljava/util/List;", "Ljava/lang/reflect/Member;", "M", "h", "(LM6/e;LR6/b;Z)LM6/e;", "p", "(LR6/b;)Z", "Ljava/lang/Class;", "l", "(Ljava/lang/Class;LR6/b;)Ljava/lang/reflect/Method;", "j", "r", "(LI7/G;)Ljava/lang/Class;", "LR6/m;", "s", "(LR6/m;)Ljava/lang/Class;", "", "g", "(Ljava/lang/Object;LR6/b;)Ljava/lang/Object;", "getExpectedReceiverType", "(Lorg/jetbrains/kotlin/descriptors/CallableMemberDescriptor;)Lorg/jetbrains/kotlin/types/KotlinType;", "expectedReceiverType", "kotlin-reflection"}, m19803k = 2, m19804mv = {1, 9, 0})
public final class ValueClassAwareCaller2 {
    /* JADX INFO: renamed from: f */
    public static final void m4241f(Caller2<?> caller2, int i9, CallableMemberDescriptor callableMemberDescriptor, boolean z9) {
        if (Caller3.m4223a(caller2) == i9) {
            return;
        }
        throw new KotlinReflectionInternalError("Inconsistent number of parameters in the descriptor and Java reflection object: " + Caller3.m4223a(caller2) + " != " + i9 + "\nCalling: " + callableMemberDescriptor + "\nParameter types: " + caller2.mo4199a() + ")\nDefault: " + z9);
    }

    /* JADX INFO: renamed from: g */
    public static final Object m4242g(Object obj, CallableMemberDescriptor descriptor) {
        KotlinType2 kotlinType2M4246k;
        Class<?> clsM4253r;
        Method methodM4247l;
        Intrinsics.m19859f(descriptor, "descriptor");
        return (((descriptor instanceof PropertyDescriptor2) && inlineClassesUtils.m25336e((VariableDescriptor) descriptor)) || (kotlinType2M4246k = m4246k(descriptor)) == null || (clsM4253r = m4253r(kotlinType2M4246k)) == null || (methodM4247l = m4247l(clsM4253r, descriptor)) == null) ? obj : methodM4247l.invoke(obj, null);
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0058  */
    /* JADX WARN: Code duplicated, block: B:23:0x0062  */
    /* JADX WARN: Code duplicated, block: B:28:0x007c  */
    /* JADX WARN: Code duplicated, block: B:31:0x0084  */
    /* JADX WARN: Code duplicated, block: B:36:0x008a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:37:? A[LOOP:0: B:21:0x005c->B:37:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: h */
    public static final <M extends Member> Caller2<M> m4243h(Caller2<? extends M> caller2, CallableMemberDescriptor descriptor, boolean z9) {
        List<ValueParameterDescriptor> listMo3437i;
        Iterator<T> it;
        KotlinType2 type;
        KotlinType2 returnType;
        Intrinsics.m19859f(caller2, "<this>");
        Intrinsics.m19859f(descriptor, "descriptor");
        if (!inlineClassesUtils.m25332a(descriptor)) {
            List<ReceiverParameterDescriptor> listMo3441m0 = descriptor.mo3441m0();
            Intrinsics.m19858e(listMo3441m0, "getContextReceiverParameters(...)");
            if ((listMo3441m0 instanceof Collection) && listMo3441m0.isEmpty()) {
                listMo3437i = descriptor.mo3437i();
                Intrinsics.m19858e(listMo3437i, "getValueParameters(...)");
                if (!(listMo3437i instanceof Collection)) {
                    it = listMo3437i.iterator();
                    while (it.hasNext()) {
                        type = ((ValueParameterDescriptor) it.next()).getType();
                        Intrinsics.m19858e(type, "getType(...)");
                        if (inlineClassesUtils.m25339h(type)) {
                        }
                    }
                    returnType = descriptor.getReturnType();
                    if (returnType != null) {
                    }
                }
                it = listMo3437i.iterator();
                while (it.hasNext()) {
                    type = ((ValueParameterDescriptor) it.next()).getType();
                    Intrinsics.m19858e(type, "getType(...)");
                    if (inlineClassesUtils.m25339h(type)) {
                    }
                }
                returnType = descriptor.getReturnType();
                if (returnType != null) {
                }
            }
            Iterator<T> it2 = listMo3441m0.iterator();
            while (it2.hasNext()) {
                KotlinType2 type2 = ((ReceiverParameterDescriptor) it2.next()).getType();
                Intrinsics.m19858e(type2, "getType(...)");
                if (inlineClassesUtils.m25339h(type2)) {
                }
            }
            listMo3437i = descriptor.mo3437i();
            Intrinsics.m19858e(listMo3437i, "getValueParameters(...)");
            if (!(listMo3437i instanceof Collection) && listMo3437i.isEmpty()) {
                returnType = descriptor.getReturnType();
                return returnType != null ? caller2 : caller2;
            }
            it = listMo3437i.iterator();
            while (it.hasNext()) {
                type = ((ValueParameterDescriptor) it.next()).getType();
                Intrinsics.m19858e(type, "getType(...)");
                if (inlineClassesUtils.m25339h(type)) {
                }
            }
            returnType = descriptor.getReturnType();
            if ((returnType != null || !inlineClassesUtils.m25334c(returnType)) && !m4251p(descriptor)) {
            }
        }
        return new ValueClassAwareCaller(descriptor, caller2, z9);
    }

    /* JADX INFO: renamed from: i */
    public static /* synthetic */ Caller2 m4244i(Caller2 caller2, CallableMemberDescriptor callableMemberDescriptor, boolean z9, int i9, Object obj) {
        if ((i9 & 2) != 0) {
            z9 = false;
        }
        return m4243h(caller2, callableMemberDescriptor, z9);
    }

    /* JADX INFO: renamed from: j */
    public static final Method m4245j(Class<?> cls, CallableMemberDescriptor callableMemberDescriptor) {
        try {
            Method declaredMethod = cls.getDeclaredMethod("box-impl", m4247l(cls, callableMemberDescriptor).getReturnType());
            Intrinsics.m19856c(declaredMethod);
            return declaredMethod;
        } catch (NoSuchMethodException unused) {
            throw new KotlinReflectionInternalError("No box method found in inline class: " + cls + " (calling " + callableMemberDescriptor + CoreConstants.RIGHT_PARENTHESIS_CHAR);
        }
    }

    /* JADX INFO: renamed from: k */
    public static final KotlinType2 m4246k(CallableMemberDescriptor callableMemberDescriptor) {
        ReceiverParameterDescriptor receiverParameterDescriptorMo3436h0 = callableMemberDescriptor.mo3436h0();
        ReceiverParameterDescriptor receiverParameterDescriptorMo3433b0 = callableMemberDescriptor.mo3433b0();
        if (receiverParameterDescriptorMo3436h0 != null) {
            return receiverParameterDescriptorMo3436h0.getType();
        }
        if (receiverParameterDescriptorMo3433b0 != null) {
            if (callableMemberDescriptor instanceof ConstructorDescriptor) {
                return receiverParameterDescriptorMo3433b0.getType();
            }
            DeclarationDescriptor declarationDescriptorMo1806b = callableMemberDescriptor.mo1806b();
            ClassDescriptor classDescriptor = declarationDescriptorMo1806b instanceof ClassDescriptor ? (ClassDescriptor) declarationDescriptorMo1806b : null;
            if (classDescriptor != null) {
                return classDescriptor.mo1936r();
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: l */
    public static final Method m4247l(Class<?> cls, CallableMemberDescriptor descriptor) {
        Intrinsics.m19859f(cls, "<this>");
        Intrinsics.m19859f(descriptor, "descriptor");
        try {
            Method declaredMethod = cls.getDeclaredMethod("unbox-impl", null);
            Intrinsics.m19856c(declaredMethod);
            return declaredMethod;
        } catch (NoSuchMethodException unused) {
            throw new KotlinReflectionInternalError("No unbox method found in inline class: " + cls + " (calling " + descriptor + CoreConstants.RIGHT_PARENTHESIS_CHAR);
        }
    }

    /* JADX INFO: renamed from: m */
    public static final List<Method> m4248m(KotlinType4 type) {
        Intrinsics.m19859f(type, "type");
        List<String> listM4249n = m4249n(TypeSubstitution4.m2755a(type));
        if (listM4249n == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(Iterables2.m22336x(listM4249n, 10));
        Iterator<T> it = listM4249n.iterator();
        while (it.hasNext()) {
            arrayList.add("unbox-impl-" + ((String) it.next()));
        }
        ClassifierDescriptor classifierDescriptorMo1837q = type.mo2485J0().mo1839w();
        Intrinsics.m19857d(classifierDescriptorMo1837q, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
        Class<?> clsM3781s = C7932N.m3781s((ClassDescriptor) classifierDescriptorMo1837q);
        Intrinsics.m19856c(clsM3781s);
        ArrayList arrayList2 = new ArrayList(Iterables2.m22336x(arrayList, 10));
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            arrayList2.add(clsM3781s.getDeclaredMethod((String) it2.next(), null));
        }
        return arrayList2;
    }

    /* JADX INFO: renamed from: n */
    public static final List<String> m4249n(KotlinType4 kotlinType4) {
        Collection collectionM22317e;
        if (!inlineClassesUtils.m25340i(kotlinType4)) {
            return null;
        }
        ClassifierDescriptor classifierDescriptorMo1837q = kotlinType4.mo2485J0().mo1839w();
        Intrinsics.m19857d(classifierDescriptorMo1837q, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
        MultiFieldValueClassRepresentation<KotlinType4> multiFieldValueClassRepresentationM26269q = DescriptorUtils2.m26269q((ClassDescriptor) classifierDescriptorMo1837q);
        Intrinsics.m19856c(multiFieldValueClassRepresentationM26269q);
        Collection<Tuples> collectionMo5755b = multiFieldValueClassRepresentationM26269q.mo5755b();
        ArrayList arrayList = new ArrayList();
        for (Tuples tuples : collectionMo5755b) {
            Name2 name2 = (Name2) tuples.m21608a();
            List<String> listM4249n = m4249n((KotlinType4) tuples.m21609b());
            if (listM4249n != null) {
                collectionM22317e = new ArrayList(Iterables2.m22336x(listM4249n, 10));
                Iterator<T> it = listM4249n.iterator();
                while (it.hasNext()) {
                    collectionM22317e.add(name2.m23599g() + CoreConstants.DASH_CHAR + ((String) it.next()));
                }
            } else {
                collectionM22317e = CollectionsJVM.m22317e(name2.m23599g());
            }
            MutableCollections.m22341C(arrayList, collectionM22317e);
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: o */
    public static final List<Method> m4250o(KotlinType4 kotlinType4, CallableMemberDescriptor callableMemberDescriptor) {
        Method methodM4247l;
        List<Method> listM4248m = m4248m(kotlinType4);
        if (listM4248m != null) {
            return listM4248m;
        }
        Class<?> clsM4253r = m4253r(kotlinType4);
        if (clsM4253r == null || (methodM4247l = m4247l(clsM4253r, callableMemberDescriptor)) == null) {
            return null;
        }
        return CollectionsJVM.m22317e(methodM4247l);
    }

    /* JADX INFO: renamed from: p */
    public static final boolean m4251p(CallableMemberDescriptor callableMemberDescriptor) {
        KotlinType2 kotlinType2M4246k = m4246k(callableMemberDescriptor);
        return kotlinType2M4246k != null && inlineClassesUtils.m25339h(kotlinType2M4246k);
    }

    /* JADX INFO: renamed from: q */
    public static final List<KotlinType2> m4252q(CallableMemberDescriptor callableMemberDescriptor, Function1<? super ClassDescriptor, Boolean> function1) {
        ArrayList arrayList = new ArrayList();
        ReceiverParameterDescriptor receiverParameterDescriptorMo3436h0 = callableMemberDescriptor.mo3436h0();
        KotlinType2 type = receiverParameterDescriptorMo3436h0 != null ? receiverParameterDescriptorMo3436h0.getType() : null;
        if (type != null) {
            arrayList.add(type);
        } else if (callableMemberDescriptor instanceof ConstructorDescriptor) {
            ClassDescriptor classDescriptorMo5818y = ((ConstructorDescriptor) callableMemberDescriptor).mo5818y();
            Intrinsics.m19858e(classDescriptorMo5818y, "getConstructedClass(...)");
            if (classDescriptorMo5818y.mo1791J()) {
                DeclarationDescriptor declarationDescriptorMo1806b = classDescriptorMo5818y.mo1806b();
                Intrinsics.m19857d(declarationDescriptorMo1806b, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
                arrayList.add(((ClassDescriptor) declarationDescriptorMo1806b).mo1936r());
            }
        } else {
            DeclarationDescriptor declarationDescriptorMo1806b2 = callableMemberDescriptor.mo1806b();
            Intrinsics.m19858e(declarationDescriptorMo1806b2, "getContainingDeclaration(...)");
            if ((declarationDescriptorMo1806b2 instanceof ClassDescriptor) && function1.invoke(declarationDescriptorMo1806b2).booleanValue()) {
                arrayList.add(((ClassDescriptor) declarationDescriptorMo1806b2).mo1936r());
            }
        }
        List<ValueParameterDescriptor> listMo3437i = callableMemberDescriptor.mo3437i();
        Intrinsics.m19858e(listMo3437i, "getValueParameters(...)");
        Iterator<T> it = listMo3437i.iterator();
        while (it.hasNext()) {
            arrayList.add(((ValueParameterDescriptor) it.next()).getType());
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: r */
    public static final Class<?> m4253r(KotlinType2 kotlinType2) {
        Class<?> clsM4254s = m4254s(kotlinType2.mo2485J0().mo1839w());
        if (clsM4254s == null) {
            return null;
        }
        if (!TypeUtils.m2807l(kotlinType2)) {
            return clsM4254s;
        }
        KotlinType2 kotlinType2M25342k = inlineClassesUtils.m25342k(kotlinType2);
        if (kotlinType2M25342k == null || TypeUtils.m2807l(kotlinType2M25342k) || KotlinBuiltIns.m4892s0(kotlinType2M25342k)) {
            return null;
        }
        return clsM4254s;
    }

    /* JADX INFO: renamed from: s */
    public static final Class<?> m4254s(DeclarationDescriptor declarationDescriptor) {
        if (!(declarationDescriptor instanceof ClassDescriptor) || !inlineClassesUtils.m25333b(declarationDescriptor)) {
            return null;
        }
        ClassDescriptor classDescriptor = (ClassDescriptor) declarationDescriptor;
        Class<?> clsM3781s = C7932N.m3781s(classDescriptor);
        if (clsM3781s != null) {
            return clsM3781s;
        }
        throw new KotlinReflectionInternalError("Class object for the class " + classDescriptor.getName() + " cannot be found (classId=" + DescriptorUtils2.m26263k((ClassifierDescriptor) declarationDescriptor) + CoreConstants.RIGHT_PARENTHESIS_CHAR);
    }

    /* JADX INFO: renamed from: t */
    public static final String m4255t(ClassifierDescriptor classifierDescriptor) {
        Intrinsics.m19859f(classifierDescriptor, "<this>");
        ClassId classIdM26263k = DescriptorUtils2.m26263k(classifierDescriptor);
        Intrinsics.m19856c(classIdM26263k);
        String strM23552c = classIdM26263k.m23552c();
        Intrinsics.m19858e(strM23552c, "asString(...)");
        return ClassMapperLite.m23205b(strM23552c);
    }
}
