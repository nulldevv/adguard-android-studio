package p038D7;

import p098J7.FunctionDescriptor;
import p098J7.PropertyDescriptor2;
import p128M7.DeclarationDescriptorVisitorEmptyBodies;
import p323e7.Unit;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: D7.e, reason: use source file name */
/* JADX INFO: compiled from: util.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0010\u0018\u00002\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J#\u0010\u000b\u001a\u0006\u0012\u0002\b\u00030\u00022\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u000b\u0010\fJ#\u0010\u000e\u001a\u0006\u0012\u0002\b\u00030\u00022\u0006\u0010\t\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, m34209d2 = {"LD7/e;", "LM7/l;", "LD7/j;", "Le7/E;", "LD7/n;", "container", "<init>", "(LD7/n;)V", "LJ7/y;", "descriptor", "data", "visitFunctionDescriptor", "(Lorg/jetbrains/kotlin/descriptors/FunctionDescriptor;Le7/E;)LD7/j;", "LJ7/V;", "visitPropertyDescriptor", "(Lorg/jetbrains/kotlin/descriptors/PropertyDescriptor;Le7/E;)LD7/j;", "a", "LD7/n;", "kotlin-reflection"}, m34210k = 1, m34211mv = {1, 9, 0})
public class util2 extends DeclarationDescriptorVisitorEmptyBodies<KCallableImpl<?>, Unit> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final KDeclarationContainerImpl container;

    public util2(KDeclarationContainerImpl container) {
        Intrinsics3.m34267g(container, "container");
        this.container = container;
    }

    @Override // p128M7.DeclarationDescriptorVisitorEmptyBodies, p098J7.DeclarationDescriptorVisitor
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public KCallableImpl<?> mo1952l(FunctionDescriptor descriptor, Unit data) {
        Intrinsics3.m34267g(descriptor, "descriptor");
        Intrinsics3.m34267g(data, "data");
        return new KFunctionImpl(this.container, descriptor);
    }

    @Override // p128M7.DeclarationDescriptorVisitorEmptyBodies, p098J7.DeclarationDescriptorVisitor
    /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
    public KCallableImpl<?> mo1951h(PropertyDescriptor2 descriptor, Unit data) {
        Intrinsics3.m34267g(descriptor, "descriptor");
        Intrinsics3.m34267g(data, "data");
        int i10 = (descriptor.mo1439Z() != null ? 1 : 0) + (descriptor.mo1442e0() != null ? 1 : 0);
        if (descriptor.mo1440c0()) {
            if (i10 == 0) {
                return new KProperty0Impl(this.container, descriptor);
            }
            if (i10 == 1) {
                return new KProperty1Impl(this.container, descriptor);
            }
            if (i10 == 2) {
                return new KProperty2Impl(this.container, descriptor);
            }
        } else {
            if (i10 == 0) {
                return new KProperty0Impl2(this.container, descriptor);
            }
            if (i10 == 1) {
                return new KProperty1Impl2(this.container, descriptor);
            }
            if (i10 == 2) {
                return new KProperty2Impl3(this.container, descriptor);
            }
        }
        throw new KotlinReflectionInternalError("Unsupported property: " + descriptor);
    }
}
