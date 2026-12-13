package p522kotlin.jvm.internal;

import p079I6.KDeclarationContainer;
import p079I6.KFunction;
import p079I6.KProperty2;
import p079I6.KProperty3;
import p079I6.KProperty5;
import p079I6.KProperty6;
import p522kotlin.reflect.KClass;

/* JADX INFO: renamed from: kotlin.jvm.internal.H, reason: use source file name */
/* JADX INFO: compiled from: ReflectionFactory.java */
/* JADX INFO: loaded from: classes2.dex */
public class ReflectionFactory {
    /* JADX INFO: renamed from: b */
    public KClass mo3734b(Class cls) {
        return new ClassReference(cls);
    }

    /* JADX INFO: renamed from: c */
    public KDeclarationContainer mo3735c(Class cls, String str) {
        return new PackageReference(cls, str);
    }

    /* JADX INFO: renamed from: h */
    public String mo3740h(FunctionBase functionBase) {
        String string = functionBase.getClass().getGenericInterfaces()[0].toString();
        return string.startsWith("kotlin.jvm.functions.") ? string.substring(21) : string;
    }

    /* JADX INFO: renamed from: i */
    public String mo3741i(Lambda lambda) {
        return mo3740h(lambda);
    }

    /* JADX INFO: renamed from: a */
    public KFunction mo3733a(FunctionReference functionReference) {
        return functionReference;
    }

    /* JADX INFO: renamed from: d */
    public KProperty2 mo3736d(MutablePropertyReference0 mutablePropertyReference0) {
        return mutablePropertyReference0;
    }

    /* JADX INFO: renamed from: e */
    public KProperty3 mo3737e(MutablePropertyReference1 mutablePropertyReference1) {
        return mutablePropertyReference1;
    }

    /* JADX INFO: renamed from: f */
    public KProperty5 mo3738f(PropertyReference0 propertyReference0) {
        return propertyReference0;
    }

    /* JADX INFO: renamed from: g */
    public KProperty6 mo3739g(PropertyReference1 propertyReference1) {
        return propertyReference1;
    }
}
