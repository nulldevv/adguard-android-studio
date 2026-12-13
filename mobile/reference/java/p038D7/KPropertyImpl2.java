package p038D7;

import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import p009A8.TypeUtils;
import p048E7.Caller2;
import p048E7.CallerImpl;
import p048E7.InternalUnderlyingValOfInlineClass;
import p048E7.ThrowingCaller;
import p048E7.ValueClassAwareCaller2;
import p098J7.DeclarationDescriptor;
import p098J7.DescriptorVisibilities;
import p098J7.PropertyDescriptor2;
import p323e7.NoWhenBranchMatchedException;
import p346g8.JvmProtoBuf;
import p357h8.JvmProtoBufUtil;
import p412m8.DescriptorUtils;
import p412m8.inlineClassesUtils;
import p543y8.DeserializedMemberDescriptor4;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: D7.B, reason: use source file name */
/* JADX INFO: compiled from: KPropertyImpl.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u001a'\u0010\u0004\u001a\u0006\u0012\u0002\b\u00030\u0003*\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u0013\u0010\u0007\u001a\u00020\u0001*\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\b\"\"\u0010\f\u001a\u0004\u0018\u00010\t*\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00008@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000b¨\u0006\r"}, m34209d2 = {"LD7/A$a;", "", "isGetter", "LE7/e;", "b", "(LD7/A$a;Z)LE7/e;", "LJ7/V;", "g", "(LJ7/V;)Z", "", "f", "(LD7/A$a;)Ljava/lang/Object;", "boundReceiver", "kotlin-reflection"}, m34210k = 2, m34211mv = {1, 9, 0})
public final class KPropertyImpl2 {
    /* JADX WARN: Code duplicated, block: B:13:0x003d  */
    /* JADX INFO: renamed from: b */
    public static final Caller2<?> m1862b(KPropertyImpl.a<?, ?> aVar, boolean z9) {
        RuntimeTypeMapper3.e eVarM1987c;
        Method methodM1979c;
        Caller2 aVar2;
        JvmProtoBuf.c cVarM29253C;
        Caller2 cVar;
        Method methodM3046l;
        if (KDeclarationContainerImpl.INSTANCE.m2070a().m8871e(aVar.mo227b().getSignature())) {
            return ThrowingCaller.f1940a;
        }
        RuntimeTypeMapper4 runtimeTypeMapper4M1913f = RuntimeTypeMapper.f1186a.m1913f(aVar.mo227b().mo1851J());
        if (runtimeTypeMapper4M1913f instanceof RuntimeTypeMapper4.c) {
            RuntimeTypeMapper4.c cVar2 = (RuntimeTypeMapper4.c) runtimeTypeMapper4M1913f;
            JvmProtoBuf.d dVarM1984f = cVar2.getSignature();
            if (z9) {
                if (dVarM1984f.m29257G()) {
                    cVarM29253C = dVarM1984f.m29252B();
                } else {
                    cVarM29253C = null;
                }
            } else if (dVarM1984f.m29258H()) {
                cVarM29253C = dVarM1984f.m29253C();
            } else {
                cVarM29253C = null;
            }
            Method methodM2055A = cVarM29253C != null ? aVar.mo227b().getContainer().m2055A(cVar2.getNameResolver().getString(cVarM29253C.m29226x()), cVar2.getNameResolver().getString(cVarM29253C.m29225w())) : null;
            if (methodM2055A != null) {
                if (!Modifier.isStatic(methodM2055A.getModifiers())) {
                    cVar = aVar.mo1843I() ? new CallerImpl.h.a(methodM2055A, m1866f(aVar)) : new CallerImpl.h.e(methodM2055A);
                } else if (m1864d(aVar)) {
                    cVar = aVar.mo1843I() ? new CallerImpl.h.b(methodM2055A) : new CallerImpl.h.f(methodM2055A);
                } else {
                    cVar = aVar.mo1843I() ? new CallerImpl.h.c(methodM2055A, m1866f(aVar)) : new CallerImpl.h.g(methodM2055A);
                }
                aVar2 = cVar;
            } else if (inlineClassesUtils.m35209e(aVar.mo227b().mo1851J()) && Intrinsics3.m34262b(aVar.mo227b().mo1851J().getVisibility(), DescriptorVisibilities.f5888d)) {
                Class<?> clsM3053s = ValueClassAwareCaller2.m3053s(aVar.mo227b().mo1851J().mo1427b());
                if (clsM3053s == null || (methodM3046l = ValueClassAwareCaller2.m3046l(clsM3053s, aVar.mo227b().mo1851J())) == null) {
                    throw new KotlinReflectionInternalError("Underlying property of inline class " + aVar.mo227b() + " should have a field");
                }
                aVar2 = aVar.mo1843I() ? new InternalUnderlyingValOfInlineClass.a(methodM3046l, m1866f(aVar)) : new InternalUnderlyingValOfInlineClass.b(methodM3046l);
            } else {
                Field fieldM1849O = aVar.mo227b().m1849O();
                if (fieldM1849O == null) {
                    throw new KotlinReflectionInternalError("No accessors or field is found for property " + aVar.mo227b());
                }
                aVar2 = m1863c(aVar, z9, fieldM1849O);
            }
        } else if (runtimeTypeMapper4M1913f instanceof RuntimeTypeMapper4.a) {
            aVar2 = m1863c(aVar, z9, ((RuntimeTypeMapper4.a) runtimeTypeMapper4M1913f).getField());
        } else {
            if (!(runtimeTypeMapper4M1913f instanceof RuntimeTypeMapper4.b)) {
                if (!(runtimeTypeMapper4M1913f instanceof RuntimeTypeMapper4.d)) {
                    throw new NoWhenBranchMatchedException();
                }
                if (z9) {
                    eVarM1987c = ((RuntimeTypeMapper4.d) runtimeTypeMapper4M1913f).getGetterSignature();
                } else {
                    eVarM1987c = ((RuntimeTypeMapper4.d) runtimeTypeMapper4M1913f).getSetterSignature();
                    if (eVarM1987c == null) {
                        throw new KotlinReflectionInternalError("No setter found for property " + aVar.mo227b());
                    }
                }
                Method methodM2055A2 = aVar.mo227b().getContainer().m2055A(eVarM1987c.m1975c(), eVarM1987c.m1974b());
                if (methodM2055A2 != null) {
                    Modifier.isStatic(methodM2055A2.getModifiers());
                    return aVar.mo1843I() ? new CallerImpl.h.a(methodM2055A2, m1866f(aVar)) : new CallerImpl.h.e(methodM2055A2);
                }
                throw new KotlinReflectionInternalError("No accessor found for property " + aVar.mo227b());
            }
            if (z9) {
                methodM1979c = ((RuntimeTypeMapper4.b) runtimeTypeMapper4M1913f).getGetterMethod();
            } else {
                RuntimeTypeMapper4.b bVar = (RuntimeTypeMapper4.b) runtimeTypeMapper4M1913f;
                methodM1979c = bVar.getSetterMethod();
                if (methodM1979c == null) {
                    throw new KotlinReflectionInternalError("No source found for setter of Java method property: " + bVar.getGetterMethod());
                }
            }
            aVar2 = aVar.mo1843I() ? new CallerImpl.h.a(methodM1979c, m1866f(aVar)) : new CallerImpl.h.e(methodM1979c);
        }
        return ValueClassAwareCaller2.m3043i(aVar2, aVar.mo1851J(), false, 2, null);
    }

    /* JADX INFO: renamed from: c */
    public static final CallerImpl<Field> m1863c(KPropertyImpl.a<?, ?> aVar, boolean z9, Field field) {
        CallerImpl<Field> aVar2;
        if (m1867g(aVar.mo227b().mo1851J()) || !Modifier.isStatic(field.getModifiers())) {
            if (!z9) {
                aVar2 = aVar.mo1843I() ? new CallerImpl.g.a(field, m1865e(aVar), m1866f(aVar)) : new CallerImpl.g.c(field, m1865e(aVar));
            } else {
                if (!aVar.mo1843I()) {
                    return new CallerImpl.f.c(field);
                }
                aVar2 = new CallerImpl.f.a(field, m1866f(aVar));
            }
        } else if (m1864d(aVar)) {
            if (z9) {
                return aVar.mo1843I() ? new CallerImpl.f.b(field) : new CallerImpl.f.d(field);
            }
            aVar2 = aVar.mo1843I() ? new CallerImpl.g.b(field, m1865e(aVar)) : new CallerImpl.g.d(field, m1865e(aVar));
        } else {
            if (z9) {
                return new CallerImpl.f.e(field);
            }
            aVar2 = new CallerImpl.g.e(field, m1865e(aVar));
        }
        return aVar2;
    }

    /* JADX INFO: renamed from: d */
    public static final boolean m1864d(KPropertyImpl.a<?, ?> aVar) {
        return aVar.mo227b().mo1851J().getAnnotations().mo7215E0(C11746N.m1930l());
    }

    /* JADX INFO: renamed from: e */
    public static final boolean m1865e(KPropertyImpl.a<?, ?> aVar) {
        return !TypeUtils.m580l(aVar.mo227b().mo1851J().getType());
    }

    /* JADX INFO: renamed from: f */
    public static final Object m1866f(KPropertyImpl.a<?, ?> aVar) {
        Intrinsics3.m34267g(aVar, "<this>");
        return aVar.mo227b().m1845K();
    }

    /* JADX INFO: renamed from: g */
    public static final boolean m1867g(PropertyDescriptor2 propertyDescriptor2) {
        DeclarationDescriptor declarationDescriptorMo1427b = propertyDescriptor2.mo1427b();
        Intrinsics3.m34266f(declarationDescriptorMo1427b, "getContainingDeclaration(...)");
        if (!DescriptorUtils.m35202x(declarationDescriptorMo1427b)) {
            return false;
        }
        DeclarationDescriptor declarationDescriptorMo1427b2 = declarationDescriptorMo1427b.mo1427b();
        return !(DescriptorUtils.m35168C(declarationDescriptorMo1427b2) || DescriptorUtils.m35198t(declarationDescriptorMo1427b2)) || ((propertyDescriptor2 instanceof DeserializedMemberDescriptor4) && JvmProtoBufUtil.m29622f(((DeserializedMemberDescriptor4) propertyDescriptor2).mo40451C()));
    }
}
