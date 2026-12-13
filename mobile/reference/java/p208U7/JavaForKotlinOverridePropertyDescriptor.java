package p208U7;

import p098J7.CallableMemberDescriptor;
import p098J7.ClassDescriptor;
import p098J7.PropertyDescriptor2;
import p098J7.SimpleFunctionDescriptor;
import p108K7.Annotations3;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: U7.d, reason: use source file name */
/* JADX INFO: compiled from: JavaForKotlinOverridePropertyDescriptor.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class JavaForKotlinOverridePropertyDescriptor extends JavaPropertyDescriptor {

    /* JADX INFO: renamed from: M */
    public final SimpleFunctionDescriptor f10470M;

    /* JADX INFO: renamed from: N */
    public final SimpleFunctionDescriptor f10471N;

    /* JADX INFO: renamed from: O */
    public final PropertyDescriptor2 f10472O;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public JavaForKotlinOverridePropertyDescriptor(ClassDescriptor ownerDescriptor, SimpleFunctionDescriptor getterMethod, SimpleFunctionDescriptor simpleFunctionDescriptor, PropertyDescriptor2 overriddenProperty) {
        super(ownerDescriptor, Annotations3.f6132a.m7218b(), getterMethod.mo1448k(), getterMethod.getVisibility(), simpleFunctionDescriptor != null, overriddenProperty.getName(), getterMethod.getSource(), null, CallableMemberDescriptor.a.DECLARATION, false, null);
        Intrinsics3.m34267g(ownerDescriptor, "ownerDescriptor");
        Intrinsics3.m34267g(getterMethod, "getterMethod");
        Intrinsics3.m34267g(overriddenProperty, "overriddenProperty");
        this.f10470M = getterMethod;
        this.f10471N = simpleFunctionDescriptor;
        this.f10472O = overriddenProperty;
    }
}
