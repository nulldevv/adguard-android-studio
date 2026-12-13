package p038D7;

import p008A7.KDeclarationContainer;
import p008A7.KFunction;
import p008A7.KProperty2;
import p008A7.KProperty3;
import p008A7.KProperty5;
import p008A7.KProperty6;
import p028C7.reflectLambda;
import p568kotlin.jvm.internal.CallableReference;
import p568kotlin.jvm.internal.FunctionBase;
import p568kotlin.jvm.internal.FunctionReference;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.MutablePropertyReference0;
import p568kotlin.jvm.internal.MutablePropertyReference1;
import p568kotlin.jvm.internal.PropertyReference0;
import p568kotlin.jvm.internal.PropertyReference1;
import p568kotlin.jvm.internal.ReflectionFactory;
import p568kotlin.reflect.KClass;

/* JADX INFO: renamed from: D7.I, reason: use source file name */
/* JADX INFO: compiled from: ReflectionFactoryImpl.java */
/* JADX INFO: loaded from: classes3.dex */
public class ReflectionFactoryImpl extends ReflectionFactory {
    /* JADX INFO: renamed from: j */
    public static KDeclarationContainerImpl m1888j(CallableReference callableReference) {
        KDeclarationContainer owner = callableReference.getOwner();
        return owner instanceof KDeclarationContainerImpl ? (KDeclarationContainerImpl) owner : EmptyContainerForLocal.f1207k;
    }

    @Override // p568kotlin.jvm.internal.ReflectionFactory
    /* JADX INFO: renamed from: a */
    public KFunction mo1889a(FunctionReference functionReference) {
        return new KFunctionImpl(m1888j(functionReference), functionReference.getCh.qos.logback.core.joran.action.Action.NAME_ATTRIBUTE java.lang.String(), functionReference.getSignature(), functionReference.getBoundReceiver());
    }

    @Override // p568kotlin.jvm.internal.ReflectionFactory
    /* JADX INFO: renamed from: b */
    public KClass mo1890b(Class cls) {
        return caches.m1944a(cls);
    }

    @Override // p568kotlin.jvm.internal.ReflectionFactory
    /* JADX INFO: renamed from: c */
    public KDeclarationContainer mo1891c(Class cls, String str) {
        return caches.m1945b(cls);
    }

    @Override // p568kotlin.jvm.internal.ReflectionFactory
    /* JADX INFO: renamed from: d */
    public KProperty2 mo1892d(MutablePropertyReference0 mutablePropertyReference0) {
        return new KProperty0Impl(m1888j(mutablePropertyReference0), mutablePropertyReference0.getCh.qos.logback.core.joran.action.Action.NAME_ATTRIBUTE java.lang.String(), mutablePropertyReference0.getSignature(), mutablePropertyReference0.getBoundReceiver());
    }

    @Override // p568kotlin.jvm.internal.ReflectionFactory
    /* JADX INFO: renamed from: e */
    public KProperty3 mo1893e(MutablePropertyReference1 mutablePropertyReference1) {
        return new KProperty1Impl(m1888j(mutablePropertyReference1), mutablePropertyReference1.getCh.qos.logback.core.joran.action.Action.NAME_ATTRIBUTE java.lang.String(), mutablePropertyReference1.getSignature(), mutablePropertyReference1.getBoundReceiver());
    }

    @Override // p568kotlin.jvm.internal.ReflectionFactory
    /* JADX INFO: renamed from: f */
    public KProperty5 mo1894f(PropertyReference0 propertyReference0) {
        return new KProperty0Impl2(m1888j(propertyReference0), propertyReference0.getCh.qos.logback.core.joran.action.Action.NAME_ATTRIBUTE java.lang.String(), propertyReference0.getSignature(), propertyReference0.getBoundReceiver());
    }

    @Override // p568kotlin.jvm.internal.ReflectionFactory
    /* JADX INFO: renamed from: g */
    public KProperty6 mo1895g(PropertyReference1 propertyReference1) {
        return new KProperty1Impl2(m1888j(propertyReference1), propertyReference1.getCh.qos.logback.core.joran.action.Action.NAME_ATTRIBUTE java.lang.String(), propertyReference1.getSignature(), propertyReference1.getBoundReceiver());
    }

    @Override // p568kotlin.jvm.internal.ReflectionFactory
    /* JADX INFO: renamed from: h */
    public String mo1896h(FunctionBase functionBase) {
        KFunctionImpl kFunctionImplM1921c;
        KFunction kFunctionM1391a = reflectLambda.m1391a(functionBase);
        return (kFunctionM1391a == null || (kFunctionImplM1921c = C11746N.m1921c(kFunctionM1391a)) == null) ? super.mo1896h(functionBase) : ReflectionObjectRenderer.f1181a.m1902e(kFunctionImplM1921c.mo1851J());
    }

    @Override // p568kotlin.jvm.internal.ReflectionFactory
    /* JADX INFO: renamed from: i */
    public String mo1897i(Lambda lambda) {
        return mo1896h(lambda);
    }
}
