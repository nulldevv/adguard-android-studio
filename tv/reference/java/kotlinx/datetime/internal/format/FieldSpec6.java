package kotlinx.datetime.internal.format;

import ch.qos.logback.core.joran.action.Action;
import p079I6.KProperty3;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: kotlinx.datetime.internal.format.PropertyAccessor, reason: use source file name */
/* JADX INFO: compiled from: FieldSpec.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m19801d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0003B\u001d\u0012\u0014\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0006\u0012\u0004\u0018\u00018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J!\u0010\n\u001a\u0004\u0018\u00018\u00012\u0006\u0010\b\u001a\u00028\u00002\u0006\u0010\t\u001a\u00028\u0001H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0019\u0010\f\u001a\u0004\u0018\u00018\u00012\u0006\u0010\b\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\f\u0010\rR\"\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0006\u0012\u0004\u0018\u00018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u000eR\u0014\u0010\u0012\u001a\u00020\u000f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, m19802d2 = {"Lkotlinx/datetime/internal/format/PropertyAccessor;", "Object", "Field", "Lkotlinx/datetime/internal/format/Accessor;", "LI6/i;", "property", "<init>", "(LI6/i;)V", "container", "newValue", "trySetWithoutReassigning", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "getter", "(Ljava/lang/Object;)Ljava/lang/Object;", "LI6/i;", "", "getName", "()Ljava/lang/String;", Action.NAME_ATTRIBUTE, "kotlinx-datetime"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class FieldSpec6<Object, Field> implements FieldSpec3<Object, Field> {
    private final KProperty3<Object, Field> property;

    public FieldSpec6(KProperty3<Object, Field> property) {
        Intrinsics.m19859f(property, "property");
        this.property = property;
    }

    @Override // kotlinx.datetime.internal.format.parser.AssignableField
    public String getName() {
        return this.property.getName();
    }

    @Override // kotlinx.datetime.internal.format.FieldSpec3
    public Field getter(Object container) {
        return this.property.get(container);
    }

    @Override // kotlinx.datetime.internal.format.FieldSpec3
    public Field getterNotNull(Object object) {
        return (Field) FieldSpec3.DefaultImpls.getterNotNull(this, object);
    }

    @Override // kotlinx.datetime.internal.format.parser.AssignableField
    public Field trySetWithoutReassigning(Object container, Field newValue) {
        Field field = this.property.get(container);
        if (field == null) {
            this.property.set(container, newValue);
        } else if (!Intrinsics.m19854a(field, newValue)) {
            return field;
        }
        return null;
    }
}
