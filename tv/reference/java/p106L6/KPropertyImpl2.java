package p106L6;

import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import p062G7.DeserializedMemberDescriptor4;
import p080I7.TypeUtils;
import p115M6.Caller2;
import p115M6.CallerImpl;
import p115M6.InternalUnderlyingValOfInlineClass;
import p115M6.ThrowingCaller;
import p115M6.ValueClassAwareCaller2;
import p160R6.DeclarationDescriptor;
import p160R6.DescriptorVisibilities;
import p160R6.PropertyDescriptor2;
import p376m6.NoWhenBranchMatchedException;
import p397o7.JvmProtoBuf;
import p407p7.JvmProtoBufUtil;
import p457u7.DescriptorUtils;
import p457u7.inlineClassesUtils;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: L6.B, reason: use source file name */
/* JADX INFO: compiled from: KPropertyImpl.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m19801d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u001a'\u0010\u0004\u001a\u0006\u0012\u0002\b\u00030\u0003*\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u0013\u0010\u0007\u001a\u00020\u0001*\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\b\"\"\u0010\f\u001a\u0004\u0018\u00010\t*\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00008@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000b¨\u0006\r"}, m19802d2 = {"LL6/A$a;", "", "isGetter", "LM6/e;", "b", "(LL6/A$a;Z)LM6/e;", "LR6/V;", "g", "(LR6/V;)Z", "", "f", "(LL6/A$a;)Ljava/lang/Object;", "boundReceiver", "kotlin-reflection"}, m19803k = 2, m19804mv = {1, 9, 0})
public final class KPropertyImpl2 {
    /* JADX WARN: Code duplicated, block: B:13:0x003d  */
    /* JADX INFO: renamed from: b */
    public static final Caller2<?> m3706b(KPropertyImpl.a<?, ?> aVar, boolean z9) {
        RuntimeTypeMapper3.e eVarM3831c;
        Method methodM3823c;
        Caller2 aVar2;
        JvmProtoBuf.c cVarM22797C;
        Caller2 cVar;
        Method methodM4247l;
        if (KDeclarationContainerImpl.INSTANCE.m3913a().m7021e(aVar.mo2459n().getSignature())) {
            return ThrowingCaller.f3500a;
        }
        RuntimeTypeMapper4 runtimeTypeMapper4M3757f = RuntimeTypeMapper.f3074a.m3757f(aVar.mo2459n().mo3695J());
        if (runtimeTypeMapper4M3757f instanceof RuntimeTypeMapper4.c) {
            RuntimeTypeMapper4.c cVar2 = (RuntimeTypeMapper4.c) runtimeTypeMapper4M3757f;
            JvmProtoBuf.d dVarM3828f = cVar2.getSignature();
            if (z9) {
                if (dVarM3828f.m22801G()) {
                    cVarM22797C = dVarM3828f.m22796B();
                } else {
                    cVarM22797C = null;
                }
            } else if (dVarM3828f.m22802H()) {
                cVarM22797C = dVarM3828f.m22797C();
            } else {
                cVarM22797C = null;
            }
            Method methodM3898A = cVarM22797C != null ? aVar.mo2459n().getContainer().m3898A(cVar2.getNameResolver().getString(cVarM22797C.m22770x()), cVar2.getNameResolver().getString(cVarM22797C.m22769w())) : null;
            if (methodM3898A != null) {
                if (!Modifier.isStatic(methodM3898A.getModifiers())) {
                    cVar = aVar.mo3687I() ? new CallerImpl.h.a(methodM3898A, m3710f(aVar)) : new CallerImpl.h.e(methodM3898A);
                } else if (m3708d(aVar)) {
                    cVar = aVar.mo3687I() ? new CallerImpl.h.b(methodM3898A) : new CallerImpl.h.f(methodM3898A);
                } else {
                    cVar = aVar.mo3687I() ? new CallerImpl.h.c(methodM3898A, m3710f(aVar)) : new CallerImpl.h.g(methodM3898A);
                }
                aVar2 = cVar;
            } else if (inlineClassesUtils.m25336e(aVar.mo2459n().mo3695J()) && Intrinsics.m19854a(aVar.mo2459n().mo3695J().getVisibility(), DescriptorVisibilities.f5125d)) {
                Class<?> clsM4254s = ValueClassAwareCaller2.m4254s(aVar.mo2459n().mo3695J().mo1806b());
                if (clsM4254s == null || (methodM4247l = ValueClassAwareCaller2.m4247l(clsM4254s, aVar.mo2459n().mo3695J())) == null) {
                    throw new KotlinReflectionInternalError("Underlying property of inline class " + aVar.mo2459n() + " should have a field");
                }
                aVar2 = aVar.mo3687I() ? new InternalUnderlyingValOfInlineClass.a(methodM4247l, m3710f(aVar)) : new InternalUnderlyingValOfInlineClass.b(methodM4247l);
            } else {
                Field fieldM3693O = aVar.mo2459n().m3693O();
                if (fieldM3693O == null) {
                    throw new KotlinReflectionInternalError("No accessors or field is found for property " + aVar.mo2459n());
                }
                aVar2 = m3707c(aVar, z9, fieldM3693O);
            }
        } else if (runtimeTypeMapper4M3757f instanceof RuntimeTypeMapper4.a) {
            aVar2 = m3707c(aVar, z9, ((RuntimeTypeMapper4.a) runtimeTypeMapper4M3757f).getField());
        } else {
            if (!(runtimeTypeMapper4M3757f instanceof RuntimeTypeMapper4.b)) {
                if (!(runtimeTypeMapper4M3757f instanceof RuntimeTypeMapper4.d)) {
                    throw new NoWhenBranchMatchedException();
                }
                if (z9) {
                    eVarM3831c = ((RuntimeTypeMapper4.d) runtimeTypeMapper4M3757f).getGetterSignature();
                } else {
                    eVarM3831c = ((RuntimeTypeMapper4.d) runtimeTypeMapper4M3757f).getSetterSignature();
                    if (eVarM3831c == null) {
                        throw new KotlinReflectionInternalError("No setter found for property " + aVar.mo2459n());
                    }
                }
                Method methodM3898A2 = aVar.mo2459n().getContainer().m3898A(eVarM3831c.m3819c(), eVarM3831c.m3818b());
                if (methodM3898A2 != null) {
                    Modifier.isStatic(methodM3898A2.getModifiers());
                    return aVar.mo3687I() ? new CallerImpl.h.a(methodM3898A2, m3710f(aVar)) : new CallerImpl.h.e(methodM3898A2);
                }
                throw new KotlinReflectionInternalError("No accessor found for property " + aVar.mo2459n());
            }
            if (z9) {
                methodM3823c = ((RuntimeTypeMapper4.b) runtimeTypeMapper4M3757f).getGetterMethod();
            } else {
                RuntimeTypeMapper4.b bVar = (RuntimeTypeMapper4.b) runtimeTypeMapper4M3757f;
                methodM3823c = bVar.getSetterMethod();
                if (methodM3823c == null) {
                    throw new KotlinReflectionInternalError("No source found for setter of Java method property: " + bVar.getGetterMethod());
                }
            }
            aVar2 = aVar.mo3687I() ? new CallerImpl.h.a(methodM3823c, m3710f(aVar)) : new CallerImpl.h.e(methodM3823c);
        }
        return ValueClassAwareCaller2.m4244i(aVar2, aVar.mo3695J(), false, 2, null);
    }

    /* JADX INFO: renamed from: c */
    public static final CallerImpl<Field> m3707c(KPropertyImpl.a<?, ?> aVar, boolean z9, Field field) {
        CallerImpl<Field> aVar2;
        if (m3711g(aVar.mo2459n().mo3695J()) || !Modifier.isStatic(field.getModifiers())) {
            if (!z9) {
                aVar2 = aVar.mo3687I() ? new CallerImpl.g.a(field, m3709e(aVar), m3710f(aVar)) : new CallerImpl.g.c(field, m3709e(aVar));
            } else {
                if (!aVar.mo3687I()) {
                    return new CallerImpl.f.c(field);
                }
                aVar2 = new CallerImpl.f.a(field, m3710f(aVar));
            }
        } else if (m3708d(aVar)) {
            if (z9) {
                return aVar.mo3687I() ? new CallerImpl.f.b(field) : new CallerImpl.f.d(field);
            }
            aVar2 = aVar.mo3687I() ? new CallerImpl.g.b(field, m3709e(aVar)) : new CallerImpl.g.d(field, m3709e(aVar));
        } else {
            if (z9) {
                return new CallerImpl.f.e(field);
            }
            aVar2 = new CallerImpl.g.e(field, m3709e(aVar));
        }
        return aVar2;
    }

    /* JADX INFO: renamed from: d */
    public static final boolean m3708d(KPropertyImpl.a<?, ?> aVar) {
        return aVar.mo2459n().mo3695J().getAnnotations().mo1765T(C7932N.m3774l());
    }

    /* JADX INFO: renamed from: e */
    public static final boolean m3709e(KPropertyImpl.a<?, ?> aVar) {
        return !TypeUtils.m2807l(aVar.mo2459n().mo3695J().getType());
    }

    /* JADX INFO: renamed from: f */
    public static final Object m3710f(KPropertyImpl.a<?, ?> aVar) {
        Intrinsics.m19859f(aVar, "<this>");
        return aVar.mo2459n().m3689K();
    }

    /* JADX INFO: renamed from: g */
    public static final boolean m3711g(PropertyDescriptor2 propertyDescriptor2) {
        DeclarationDescriptor declarationDescriptorMo1806b = propertyDescriptor2.mo1806b();
        Intrinsics.m19858e(declarationDescriptorMo1806b, "getContainingDeclaration(...)");
        if (!DescriptorUtils.m25329x(declarationDescriptorMo1806b)) {
            return false;
        }
        DeclarationDescriptor declarationDescriptorMo1806b2 = declarationDescriptorMo1806b.mo1806b();
        return !(DescriptorUtils.m25295C(declarationDescriptorMo1806b2) || DescriptorUtils.m25325t(declarationDescriptorMo1806b2)) || ((propertyDescriptor2 instanceof DeserializedMemberDescriptor4) && JvmProtoBufUtil.m23222f(((DeserializedMemberDescriptor4) propertyDescriptor2).mo1767A()));
    }
}
