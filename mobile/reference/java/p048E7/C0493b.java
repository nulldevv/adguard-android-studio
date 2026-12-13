package p048E7;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.util.List;
import java.util.Map;
import p323e7.Lazy5;

/* JADX INFO: renamed from: E7.b */
/* JADX INFO: loaded from: classes3.dex */
public class C0493b implements InvocationHandler {

    /* JADX INFO: renamed from: a */
    public final Class f1913a;

    /* JADX INFO: renamed from: b */
    public final Map f1914b;

    /* JADX INFO: renamed from: c */
    public final Lazy5 f1915c;

    /* JADX INFO: renamed from: d */
    public final Lazy5 f1916d;

    /* JADX INFO: renamed from: e */
    public final List f1917e;

    public C0493b(Class cls, Map map, Lazy5 lazy5, Lazy5 lazy6, List list) {
        this.f1913a = cls;
        this.f1914b = map;
        this.f1915c = lazy5;
        this.f1916d = lazy6;
        this.f1917e = list;
    }

    @Override // java.lang.reflect.InvocationHandler
    public Object invoke(Object obj, Method method, Object[] objArr) {
        return AnnotationConstructorCaller2.m3009i(this.f1913a, this.f1914b, this.f1915c, this.f1916d, this.f1917e, obj, method, objArr);
    }
}
