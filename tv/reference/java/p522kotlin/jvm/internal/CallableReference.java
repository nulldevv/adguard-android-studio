package p522kotlin.jvm.internal;

import java.io.Serializable;
import java.lang.annotation.Annotation;
import java.util.List;
import java.util.Map;
import p007A6.KotlinReflectionNotSupportedError;
import p079I6.KCallable;
import p079I6.KDeclarationContainer;
import p079I6.KParameter;
import p079I6.KType;
import p079I6.KTypeParameter;
import p079I6.KVisibility;

/* JADX INFO: renamed from: kotlin.jvm.internal.d, reason: use source file name */
/* JADX INFO: compiled from: CallableReference.java */
/* JADX INFO: loaded from: classes2.dex */
public abstract class CallableReference implements KCallable, Serializable {
    public static final Object NO_RECEIVER = a.f16761e;
    private final boolean isTopLevel;
    private final String name;
    private final Class owner;
    protected final Object receiver;
    private transient KCallable reflected;
    private final String signature;

    /* JADX INFO: renamed from: kotlin.jvm.internal.d$a */
    /* JADX INFO: compiled from: CallableReference.java */
    public static class a implements Serializable {

        /* JADX INFO: renamed from: e */
        public static final a f16761e = new a();
    }

    public CallableReference() {
        this(NO_RECEIVER);
    }

    @Override // p079I6.KCallable
    public Object call(Object... objArr) {
        return getReflected().call(objArr);
    }

    @Override // p079I6.KCallable
    public Object callBy(Map map) {
        return getReflected().callBy(map);
    }

    public KCallable compute() {
        KCallable kCallable = this.reflected;
        if (kCallable != null) {
            return kCallable;
        }
        KCallable kCallableComputeReflected = computeReflected();
        this.reflected = kCallableComputeReflected;
        return kCallableComputeReflected;
    }

    public abstract KCallable computeReflected();

    @Override // p079I6.KAnnotatedElement
    public List<Annotation> getAnnotations() {
        return getReflected().getAnnotations();
    }

    public Object getBoundReceiver() {
        return this.receiver;
    }

    @Override // p079I6.KCallable
    public String getName() {
        return this.name;
    }

    public KDeclarationContainer getOwner() {
        Class cls = this.owner;
        if (cls == null) {
            return null;
        }
        return this.isTopLevel ? Reflection.m19810c(cls) : Reflection.m19809b(cls);
    }

    @Override // p079I6.KCallable
    public List<KParameter> getParameters() {
        return getReflected().getParameters();
    }

    public KCallable getReflected() {
        KCallable kCallableCompute = compute();
        if (kCallableCompute != this) {
            return kCallableCompute;
        }
        throw new KotlinReflectionNotSupportedError();
    }

    @Override // p079I6.KCallable
    public KType getReturnType() {
        return getReflected().getReturnType();
    }

    public String getSignature() {
        return this.signature;
    }

    @Override // p079I6.KCallable
    public List<KTypeParameter> getTypeParameters() {
        return getReflected().getTypeParameters();
    }

    @Override // p079I6.KCallable
    public KVisibility getVisibility() {
        return getReflected().getVisibility();
    }

    @Override // p079I6.KCallable
    public boolean isAbstract() {
        return getReflected().isAbstract();
    }

    @Override // p079I6.KCallable
    public boolean isFinal() {
        return getReflected().isFinal();
    }

    @Override // p079I6.KCallable
    public boolean isOpen() {
        return getReflected().isOpen();
    }

    @Override // p079I6.KCallable
    public boolean isSuspend() {
        return getReflected().isSuspend();
    }

    public CallableReference(Object obj) {
        this(obj, null, null, null, false);
    }

    public CallableReference(Object obj, Class cls, String str, String str2, boolean z9) {
        this.receiver = obj;
        this.owner = cls;
        this.name = str;
        this.signature = str2;
        this.isTopLevel = z9;
    }
}
