package p266c7;

import p160R6.CallableMemberDescriptor;
import p160R6.ClassDescriptor;
import p160R6.PropertyDescriptor2;
import p160R6.SimpleFunctionDescriptor;
import p169S6.Annotations3;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: c7.d, reason: use source file name */
/* JADX INFO: compiled from: JavaForKotlinOverridePropertyDescriptor.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class JavaForKotlinOverridePropertyDescriptor extends JavaPropertyDescriptor {

    /* JADX INFO: renamed from: M */
    public final SimpleFunctionDescriptor f8547M;

    /* JADX INFO: renamed from: N */
    public final SimpleFunctionDescriptor f8548N;

    /* JADX INFO: renamed from: O */
    public final PropertyDescriptor2 f8549O;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public JavaForKotlinOverridePropertyDescriptor(ClassDescriptor ownerDescriptor, SimpleFunctionDescriptor getterMethod, SimpleFunctionDescriptor simpleFunctionDescriptor, PropertyDescriptor2 overriddenProperty) {
        super(ownerDescriptor, Annotations3.f5341b.m6144b(), getterMethod.mo1813k(), getterMethod.getVisibility(), simpleFunctionDescriptor != null, overriddenProperty.getName(), getterMethod.getSource(), null, CallableMemberDescriptor.a.DECLARATION, false, null);
        Intrinsics.m19859f(ownerDescriptor, "ownerDescriptor");
        Intrinsics.m19859f(getterMethod, "getterMethod");
        Intrinsics.m19859f(overriddenProperty, "overriddenProperty");
        this.f8547M = getterMethod;
        this.f8548N = simpleFunctionDescriptor;
        this.f8549O = overriddenProperty;
    }
}
