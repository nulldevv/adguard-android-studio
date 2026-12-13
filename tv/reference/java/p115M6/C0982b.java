package p115M6;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.util.List;
import java.util.Map;
import p376m6.Lazy5;

/* JADX INFO: renamed from: M6.b */
/* JADX INFO: loaded from: classes3.dex */
public class C0982b implements InvocationHandler {

    /* JADX INFO: renamed from: a */
    public final Class f3473a;

    /* JADX INFO: renamed from: b */
    public final Map f3474b;

    /* JADX INFO: renamed from: c */
    public final Lazy5 f3475c;

    /* JADX INFO: renamed from: d */
    public final Lazy5 f3476d;

    /* JADX INFO: renamed from: e */
    public final List f3477e;

    public C0982b(Class cls, Map map, Lazy5 lazy5, Lazy5 lazy6, List list) {
        this.f3473a = cls;
        this.f3474b = map;
        this.f3475c = lazy5;
        this.f3476d = lazy6;
        this.f3477e = list;
    }

    @Override // java.lang.reflect.InvocationHandler
    public Object invoke(Object obj, Method method, Object[] objArr) {
        return AnnotationConstructorCaller2.m4210i(this.f3473a, this.f3474b, this.f3475c, this.f3476d, this.f3477e, obj, method, objArr);
    }
}
