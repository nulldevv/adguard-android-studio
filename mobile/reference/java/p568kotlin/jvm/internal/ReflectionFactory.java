package p568kotlin.jvm.internal;

import p008A7.KDeclarationContainer;
import p008A7.KFunction;
import p008A7.KProperty2;
import p008A7.KProperty3;
import p008A7.KProperty5;
import p008A7.KProperty6;
import p568kotlin.reflect.KClass;

/* JADX INFO: renamed from: kotlin.jvm.internal.I, reason: use source file name */
/* JADX INFO: compiled from: ReflectionFactory.java */
/* JADX INFO: loaded from: classes3.dex */
public class ReflectionFactory {
    /* JADX INFO: renamed from: b */
    public KClass mo1890b(Class cls) {
        return new ClassReference(cls);
    }

    /* JADX INFO: renamed from: c */
    public KDeclarationContainer mo1891c(Class cls, String str) {
        return new PackageReference(cls, str);
    }

    /* JADX INFO: renamed from: h */
    public String mo1896h(FunctionBase functionBase) {
        String string = functionBase.getClass().getGenericInterfaces()[0].toString();
        return string.startsWith("kotlin.jvm.functions.") ? string.substring(21) : string;
    }

    /* JADX INFO: renamed from: i */
    public String mo1897i(Lambda lambda) {
        return mo1896h(lambda);
    }

    /* JADX INFO: renamed from: a */
    public KFunction mo1889a(FunctionReference functionReference) {
        return functionReference;
    }

    /* JADX INFO: renamed from: d */
    public KProperty2 mo1892d(MutablePropertyReference0 mutablePropertyReference0) {
        return mutablePropertyReference0;
    }

    /* JADX INFO: renamed from: e */
    public KProperty3 mo1893e(MutablePropertyReference1 mutablePropertyReference1) {
        return mutablePropertyReference1;
    }

    /* JADX INFO: renamed from: f */
    public KProperty5 mo1894f(PropertyReference0 propertyReference0) {
        return propertyReference0;
    }

    /* JADX INFO: renamed from: g */
    public KProperty6 mo1895g(PropertyReference1 propertyReference1) {
        return propertyReference1;
    }
}
