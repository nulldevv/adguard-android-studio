package p214X6;

import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;
import java.util.Iterator;
import p327h7.InterfaceC5524a;
import p327h7.javaTypes6;
import p417q7.ClassId;
import p417q7.FqName;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: X6.z, reason: use source file name */
/* JADX INFO: compiled from: ReflectJavaType.kt */
/* JADX INFO: loaded from: classes3.dex */
public abstract class ReflectJavaType implements javaTypes6 {

    /* JADX INFO: renamed from: a */
    public static final a f6406a = new a(null);

    /* JADX INFO: renamed from: X6.z$a */
    /* JADX INFO: compiled from: ReflectJavaType.kt */
    public static final class a {
        public a() {
        }

        /* JADX INFO: renamed from: a */
        public final ReflectJavaType m7803a(Type type) {
            ReflectJavaType reflectJavaArrayType;
            Intrinsics.m19859f(type, "type");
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
    public abstract Type mo7696Q();

    public boolean equals(Object obj) {
        return (obj instanceof ReflectJavaType) && Intrinsics.m19854a(mo7696Q(), ((ReflectJavaType) obj).mo7696Q());
    }

    @Override // p327h7.InterfaceC5527d
    /* JADX INFO: renamed from: f */
    public InterfaceC5524a mo7689f(FqName fqName) {
        Object obj;
        Object next;
        ClassId classIdMo7731j;
        Intrinsics.m19859f(fqName, "fqName");
        Iterator<T> it = getAnnotations().iterator();
        do {
            obj = null;
            if (it.hasNext()) {
                next = it.next();
                classIdMo7731j = ((InterfaceC5524a) next).mo7731j();
            }
            return (InterfaceC5524a) obj;
        } while (!Intrinsics.m19854a(classIdMo7731j != null ? classIdMo7731j.m23551b() : null, fqName));
        obj = next;
        return (InterfaceC5524a) obj;
    }

    public int hashCode() {
        return mo7696Q().hashCode();
    }

    public String toString() {
        return getClass().getName() + ": " + mo7696Q();
    }
}
