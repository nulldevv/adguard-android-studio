package p106L6;

import p079I6.KDeclarationContainer;
import p079I6.KFunction;
import p079I6.KProperty2;
import p079I6.KProperty3;
import p079I6.KProperty5;
import p079I6.KProperty6;
import p097K6.reflectLambda;
import p522kotlin.jvm.internal.CallableReference;
import p522kotlin.jvm.internal.FunctionBase;
import p522kotlin.jvm.internal.FunctionReference;
import p522kotlin.jvm.internal.Lambda;
import p522kotlin.jvm.internal.MutablePropertyReference0;
import p522kotlin.jvm.internal.MutablePropertyReference1;
import p522kotlin.jvm.internal.PropertyReference0;
import p522kotlin.jvm.internal.PropertyReference1;
import p522kotlin.jvm.internal.ReflectionFactory;
import p522kotlin.reflect.KClass;

/* JADX INFO: renamed from: L6.I, reason: use source file name */
/* JADX INFO: compiled from: ReflectionFactoryImpl.java */
/* JADX INFO: loaded from: classes3.dex */
public class ReflectionFactoryImpl extends ReflectionFactory {
    /* JADX INFO: renamed from: j */
    public static KDeclarationContainerImpl m3732j(CallableReference callableReference) {
        KDeclarationContainer owner = callableReference.getOwner();
        return owner instanceof KDeclarationContainerImpl ? (KDeclarationContainerImpl) owner : EmptyContainerForLocal.f3095k;
    }

    @Override // p522kotlin.jvm.internal.ReflectionFactory
    /* JADX INFO: renamed from: a */
    public KFunction mo3733a(FunctionReference functionReference) {
        return new KFunctionImpl(m3732j(functionReference), functionReference.getCh.qos.logback.core.joran.action.Action.NAME_ATTRIBUTE java.lang.String(), functionReference.getSignature(), functionReference.getBoundReceiver());
    }

    @Override // p522kotlin.jvm.internal.ReflectionFactory
    /* JADX INFO: renamed from: b */
    public KClass mo3734b(Class cls) {
        return caches.m3788a(cls);
    }

    @Override // p522kotlin.jvm.internal.ReflectionFactory
    /* JADX INFO: renamed from: c */
    public KDeclarationContainer mo3735c(Class cls, String str) {
        return caches.m3789b(cls);
    }

    @Override // p522kotlin.jvm.internal.ReflectionFactory
    /* JADX INFO: renamed from: d */
    public KProperty2 mo3736d(MutablePropertyReference0 mutablePropertyReference0) {
        return new KProperty0Impl(m3732j(mutablePropertyReference0), mutablePropertyReference0.getCh.qos.logback.core.joran.action.Action.NAME_ATTRIBUTE java.lang.String(), mutablePropertyReference0.getSignature(), mutablePropertyReference0.getBoundReceiver());
    }

    @Override // p522kotlin.jvm.internal.ReflectionFactory
    /* JADX INFO: renamed from: e */
    public KProperty3 mo3737e(MutablePropertyReference1 mutablePropertyReference1) {
        return new KProperty1Impl(m3732j(mutablePropertyReference1), mutablePropertyReference1.getCh.qos.logback.core.joran.action.Action.NAME_ATTRIBUTE java.lang.String(), mutablePropertyReference1.getSignature(), mutablePropertyReference1.getBoundReceiver());
    }

    @Override // p522kotlin.jvm.internal.ReflectionFactory
    /* JADX INFO: renamed from: f */
    public KProperty5 mo3738f(PropertyReference0 propertyReference0) {
        return new KProperty0Impl2(m3732j(propertyReference0), propertyReference0.getCh.qos.logback.core.joran.action.Action.NAME_ATTRIBUTE java.lang.String(), propertyReference0.getSignature(), propertyReference0.getBoundReceiver());
    }

    @Override // p522kotlin.jvm.internal.ReflectionFactory
    /* JADX INFO: renamed from: g */
    public KProperty6 mo3739g(PropertyReference1 propertyReference1) {
        return new KProperty1Impl2(m3732j(propertyReference1), propertyReference1.getCh.qos.logback.core.joran.action.Action.NAME_ATTRIBUTE java.lang.String(), propertyReference1.getSignature(), propertyReference1.getBoundReceiver());
    }

    @Override // p522kotlin.jvm.internal.ReflectionFactory
    /* JADX INFO: renamed from: h */
    public String mo3740h(FunctionBase functionBase) {
        KFunctionImpl kFunctionImplM3765c;
        KFunction kFunctionM3389a = reflectLambda.m3389a(functionBase);
        return (kFunctionM3389a == null || (kFunctionImplM3765c = C7932N.m3765c(kFunctionM3389a)) == null) ? super.mo3740h(functionBase) : ReflectionObjectRenderer.f3069a.m3746e(kFunctionImplM3765c.mo3695J());
    }

    @Override // p522kotlin.jvm.internal.ReflectionFactory
    /* JADX INFO: renamed from: i */
    public String mo3741i(Lambda lambda) {
        return mo3740h(lambda);
    }
}
