package p214X6;

import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import p327h7.InterfaceC5524a;
import p327h7.InterfaceC5532i;
import p327h7.javaTypes4;
import p327h7.javaTypes6;
import p386n6.Collections5;
import p386n6.Iterables2;
import p417q7.FqName;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: X6.n, reason: use source file name */
/* JADX INFO: compiled from: ReflectJavaClassifierType.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class ReflectJavaClassifierType extends ReflectJavaType implements javaTypes4 {

    /* JADX INFO: renamed from: b */
    public final Type f6394b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC5532i f6395c;

    public ReflectJavaClassifierType(Type reflectType) {
        InterfaceC5532i reflectJavaClass2;
        Intrinsics.m19859f(reflectType, "reflectType");
        this.f6394b = reflectType;
        Type typeMo7696Q = mo7696Q();
        if (typeMo7696Q instanceof Class) {
            reflectJavaClass2 = new ReflectJavaClass2((Class) typeMo7696Q);
        } else if (typeMo7696Q instanceof TypeVariable) {
            reflectJavaClass2 = new ReflectJavaTypeParameter((TypeVariable) typeMo7696Q);
        } else {
            if (!(typeMo7696Q instanceof ParameterizedType)) {
                throw new IllegalStateException("Not a classifier type (" + typeMo7696Q.getClass() + "): " + typeMo7696Q);
            }
            Type rawType = ((ParameterizedType) typeMo7696Q).getRawType();
            Intrinsics.m19857d(rawType, "null cannot be cast to non-null type java.lang.Class<*>");
            reflectJavaClass2 = new ReflectJavaClass2((Class) rawType);
        }
        this.f6395c = reflectJavaClass2;
    }

    @Override // p327h7.javaTypes4
    /* JADX INFO: renamed from: A */
    public String mo7776A() {
        throw new UnsupportedOperationException("Type not found: " + mo7696Q());
    }

    @Override // p327h7.javaTypes4
    /* JADX INFO: renamed from: F */
    public List<javaTypes6> mo7777F() {
        List<Type> listM7721c = reflectClassUtil.m7721c(mo7696Q());
        ReflectJavaType.a aVar = ReflectJavaType.f6406a;
        ArrayList arrayList = new ArrayList(Iterables2.m22336x(listM7721c, 10));
        Iterator<T> it = listM7721c.iterator();
        while (it.hasNext()) {
            arrayList.add(aVar.m7803a((Type) it.next()));
        }
        return arrayList;
    }

    @Override // p214X6.ReflectJavaType
    /* JADX INFO: renamed from: Q */
    public Type mo7696Q() {
        return this.f6394b;
    }

    @Override // p327h7.javaTypes4
    /* JADX INFO: renamed from: e */
    public InterfaceC5532i mo7778e() {
        return this.f6395c;
    }

    @Override // p214X6.ReflectJavaType, p327h7.InterfaceC5527d
    /* JADX INFO: renamed from: f */
    public InterfaceC5524a mo7689f(FqName fqName) {
        Intrinsics.m19859f(fqName, "fqName");
        return null;
    }

    @Override // p327h7.InterfaceC5527d
    public Collection<InterfaceC5524a> getAnnotations() {
        return Collections5.m22325m();
    }

    @Override // p327h7.InterfaceC5527d
    /* JADX INFO: renamed from: p */
    public boolean mo7690p() {
        return false;
    }

    @Override // p327h7.javaTypes4
    /* JADX INFO: renamed from: r */
    public String mo7779r() {
        return mo7696Q().toString();
    }

    @Override // p327h7.javaTypes4
    /* JADX INFO: renamed from: z */
    public boolean mo7780z() {
        Type typeMo7696Q = mo7696Q();
        if (!(typeMo7696Q instanceof Class)) {
            return false;
        }
        TypeVariable[] typeParameters = ((Class) typeMo7696Q).getTypeParameters();
        Intrinsics.m19858e(typeParameters, "getTypeParameters(...)");
        return (typeParameters.length == 0) ^ true;
    }
}
