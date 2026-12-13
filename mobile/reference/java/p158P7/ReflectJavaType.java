package p158P7;

import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;
import java.util.Iterator;
import p258Z7.InterfaceC2675a;
import p258Z7.javaTypes6;
import p368i8.ClassId;
import p368i8.FqName;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: P7.z, reason: use source file name */
/* JADX INFO: compiled from: ReflectJavaType.kt */
/* JADX INFO: loaded from: classes3.dex */
public abstract class ReflectJavaType implements javaTypes6 {

    /* JADX INFO: renamed from: a */
    public static final a f8459a = new a(null);

    /* JADX INFO: renamed from: P7.z$a */
    /* JADX INFO: compiled from: ReflectJavaType.kt */
    public static final class a {
        public a() {
        }

        /* JADX INFO: renamed from: a */
        public final ReflectJavaType m9814a(Type type) {
            ReflectJavaType reflectJavaArrayType;
            Intrinsics3.m34267g(type, "type");
            boolean z9 = type instanceof Class;
            if (z9) {
                Class cls = (Class) type;
                if (cls.isPrimitive()) {
                    return new ReflectJavaPrimitiveType(cls);
                }
            }
            if ((type instanceof GenericArrayType) || (z9 && ((Class) type).isArray())) {
                reflectJavaArrayType = new ReflectJavaArrayType(type);
            } else {
                reflectJavaArrayType = type instanceof WildcardType ? new ReflectJavaWildcardType((WildcardType) type) : new ReflectJavaClassifierType(type);
            }
            return reflectJavaArrayType;
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: Q */
    public abstract Type mo9707Q();

    public boolean equals(Object obj) {
        return (obj instanceof ReflectJavaType) && Intrinsics3.m34262b(mo9707Q(), ((ReflectJavaType) obj).mo9707Q());
    }

    @Override // p258Z7.InterfaceC2678d
    /* JADX INFO: renamed from: f */
    public InterfaceC2675a mo9700f(FqName fqName) {
        Object obj;
        Object next;
        ClassId classIdMo9742j;
        Intrinsics3.m34267g(fqName, "fqName");
        Iterator<T> it = getAnnotations().iterator();
        do {
            obj = null;
            if (it.hasNext()) {
                next = it.next();
                classIdMo9742j = ((InterfaceC2675a) next).mo9742j();
            }
            return (InterfaceC2675a) obj;
        } while (!Intrinsics3.m34262b(classIdMo9742j != null ? classIdMo9742j.m29854b() : null, fqName));
        obj = next;
        return (InterfaceC2675a) obj;
    }

    public int hashCode() {
        return mo9707Q().hashCode();
    }

    public String toString() {
        return getClass().getName() + ": " + mo9707Q();
    }
}
