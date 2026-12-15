package kotlinx.datetime.internal.format;

import A7.i;
import kotlin.jvm.internal.p;
import kotlinx.datetime.internal.format.Accessor$DefaultImpls;

/** FieldSpec.kt */
@kotlin.Metadata(
    d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0003B\u001d\u0012\u0014\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0006\u0012\u0004\u0018\u00018\u00010\u0004\u00a2\u0006\u0004\b\u0006\u0010\u0007J!\u0010\n\u001a\u0004\u0018\u00018\u00012\u0006\u0010\b\u001a\u00028\u00002\u0006\u0010\t\u001a\u00028\u0001H\u0016\u00a2\u0006\u0004\b\n\u0010\u000bJ\u0019\u0010\f\u001a\u0004\u0018\u00018\u00012\u0006\u0010\b\u001a\u00028\u0000H\u0016\u00a2\u0006\u0004\b\f\u0010\rR\"\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0006\u0012\u0004\u0018\u00018\u00010\u00048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\b\u0005\u0010\u000eR\u0014\u0010\u0012\u001a\u00020\u000f8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011\u00a8\u0006\u0013"},
    d2 = {"Lkotlinx/datetime/internal/format/PropertyAccessor;", "Object", "Field", "Lkotlinx/datetime/internal/format/Accessor;", "LA7/i;", "property", "<init>", "(LA7/i;)V", "container", "newValue", "trySetWithoutReassigning", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "getter", "(Ljava/lang/Object;)Ljava/lang/Object;", "LA7/i;", "", "getName", "()Ljava/lang/String;", "name", "kotlinx-datetime"},
    k = 1,
    mv = {1, 9, 0}
)
public final class PropertyAccessor implements Accessor {
    private final i property;

    public PropertyAccessor(i property2) {
        p.g(property2, "property");
        this.property = property2;
    }

    public String getName() {
        return this.property.getName();
    }

    public Object getter(Object container) {
        return this.property.get(container);
    }

    public Object getterNotNull(Object value) {
        return Accessor$DefaultImpls.getterNotNull(this, value);
    }

    public Object trySetWithoutReassigning(Object container, Object newValue) {
        Object value = this.property.get(container);
        if (value == null) {
            this.property.set(container, newValue);
        } else if (!p.b(value, newValue)) {
            return value;
        }

        return null;
    }
}
