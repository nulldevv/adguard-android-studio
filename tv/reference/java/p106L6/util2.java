package p106L6;

import p160R6.FunctionDescriptor;
import p160R6.PropertyDescriptor2;
import p187U6.DeclarationDescriptorVisitorEmptyBodies;
import p376m6.Unit;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: L6.e, reason: use source file name */
/* JADX INFO: compiled from: util.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m19801d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0010\u0018\u00002\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J#\u0010\u000b\u001a\u0006\u0012\u0002\b\u00030\u00022\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u000b\u0010\fJ#\u0010\u000e\u001a\u0006\u0012\u0002\b\u00030\u00022\u0006\u0010\t\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, m19802d2 = {"LL6/e;", "LU6/l;", "LL6/j;", "Lm6/E;", "LL6/n;", "container", "<init>", "(LL6/n;)V", "LR6/y;", "descriptor", "data", "visitFunctionDescriptor", "(Lorg/jetbrains/kotlin/descriptors/FunctionDescriptor;Lm6/E;)LL6/j;", "LR6/V;", "visitPropertyDescriptor", "(Lorg/jetbrains/kotlin/descriptors/PropertyDescriptor;Lm6/E;)LL6/j;", "a", "LL6/n;", "kotlin-reflection"}, m19803k = 1, m19804mv = {1, 9, 0})
public class util2 extends DeclarationDescriptorVisitorEmptyBodies<KCallableImpl<?>, Unit> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final KDeclarationContainerImpl container;

    public util2(KDeclarationContainerImpl container) {
        Intrinsics.m19859f(container, "container");
        this.container = container;
    }

    @Override // p187U6.DeclarationDescriptorVisitorEmptyBodies, p160R6.DeclarationDescriptorVisitor
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public KCallableImpl<?> mo3795a(FunctionDescriptor descriptor, Unit data) {
        Intrinsics.m19859f(descriptor, "descriptor");
        Intrinsics.m19859f(data, "data");
        return new KFunctionImpl(this.container, descriptor);
    }

    @Override // p187U6.DeclarationDescriptorVisitorEmptyBodies, p160R6.DeclarationDescriptorVisitor
    /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
    public KCallableImpl<?> mo3796f(PropertyDescriptor2 descriptor, Unit data) {
        Intrinsics.m19859f(descriptor, "descriptor");
        Intrinsics.m19859f(data, "data");
        int i9 = (descriptor.mo3433b0() != null ? 1 : 0) + (descriptor.mo3436h0() != null ? 1 : 0);
        if (descriptor.mo3435f0()) {
            if (i9 == 0) {
                return new KProperty0Impl(this.container, descriptor);
            }
            if (i9 == 1) {
                return new KProperty1Impl(this.container, descriptor);
            }
            if (i9 == 2) {
                return new KProperty2Impl(this.container, descriptor);
            }
        } else {
            if (i9 == 0) {
                return new KProperty0Impl2(this.container, descriptor);
            }
            if (i9 == 1) {
                return new KProperty1Impl2(this.container, descriptor);
            }
            if (i9 == 2) {
                return new KProperty2Impl3(this.container, descriptor);
            }
        }
        throw new KotlinReflectionInternalError("Unsupported property: " + descriptor);
    }
}
