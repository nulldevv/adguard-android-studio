package p158P7;

import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import p258Z7.InterfaceC2675a;
import p258Z7.InterfaceC2683i;
import p258Z7.javaTypes4;
import p258Z7.javaTypes6;
import p334f7.Collections4;
import p334f7.Iterables2;
import p368i8.FqName;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: P7.n, reason: use source file name */
/* JADX INFO: compiled from: ReflectJavaClassifierType.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class ReflectJavaClassifierType extends ReflectJavaType implements javaTypes4 {

    /* JADX INFO: renamed from: b */
    public final Type f8447b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC2683i f8448c;

    public ReflectJavaClassifierType(Type reflectType) {
        InterfaceC2683i reflectJavaClass2;
        Intrinsics3.m34267g(reflectType, "reflectType");
        this.f8447b = reflectType;
        Type typeMo9707Q = mo9707Q();
        if (typeMo9707Q instanceof Class) {
            reflectJavaClass2 = new ReflectJavaClass2((Class) typeMo9707Q);
        } else if (typeMo9707Q instanceof TypeVariable) {
            reflectJavaClass2 = new ReflectJavaTypeParameter((TypeVariable) typeMo9707Q);
        } else {
            if (!(typeMo9707Q instanceof ParameterizedType)) {
                throw new IllegalStateException("Not a classifier type (" + typeMo9707Q.getClass() + "): " + typeMo9707Q);
            }
            Type rawType = ((ParameterizedType) typeMo9707Q).getRawType();
            Intrinsics3.m34265e(rawType, "null cannot be cast to non-null type java.lang.Class<*>");
            reflectJavaClass2 = new ReflectJavaClass2((Class) rawType);
        }
        this.f8448c = reflectJavaClass2;
    }

    @Override // p258Z7.javaTypes4
    /* JADX INFO: renamed from: A */
    public String mo9787A() {
        throw new UnsupportedOperationException("Type not found: " + mo9707Q());
    }

    @Override // p258Z7.javaTypes4
    /* JADX INFO: renamed from: F */
    public List<javaTypes6> mo9788F() {
        List<Type> listM9732c = reflectClassUtil.m9732c(mo9707Q());
        ReflectJavaType.a aVar = ReflectJavaType.f8459a;
        ArrayList arrayList = new ArrayList(Iterables2.m28635x(listM9732c, 10));
        Iterator<T> it = listM9732c.iterator();
        while (it.hasNext()) {
            arrayList.add(aVar.m9814a((Type) it.next()));
        }
        return arrayList;
    }

    @Override // p158P7.ReflectJavaType
    /* JADX INFO: renamed from: Q */
    public Type mo9707Q() {
        return this.f8447b;
    }

    @Override // p258Z7.javaTypes4
    /* JADX INFO: renamed from: e */
    public InterfaceC2683i mo9789e() {
        return this.f8448c;
    }

    @Override // p158P7.ReflectJavaType, p258Z7.InterfaceC2678d
    /* JADX INFO: renamed from: f */
    public InterfaceC2675a mo9700f(FqName fqName) {
        Intrinsics3.m34267g(fqName, "fqName");
        return null;
    }

    @Override // p258Z7.InterfaceC2678d
    public Collection<InterfaceC2675a> getAnnotations() {
        return Collections4.m28624m();
    }

    @Override // p258Z7.InterfaceC2678d
    /* JADX INFO: renamed from: o */
    public boolean mo9701o() {
        return false;
    }

    @Override // p258Z7.javaTypes4
    /* JADX INFO: renamed from: r */
    public String mo9790r() {
        return mo9707Q().toString();
    }

    @Override // p258Z7.javaTypes4
    /* JADX INFO: renamed from: z */
    public boolean mo9791z() {
        Type typeMo9707Q = mo9707Q();
        if (!(typeMo9707Q instanceof Class)) {
            return false;
        }
        TypeVariable[] typeParameters = ((Class) typeMo9707Q).getTypeParameters();
        Intrinsics3.m34266f(typeParameters, "getTypeParameters(...)");
        return (typeParameters.length == 0) ^ true;
    }
}
