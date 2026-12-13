package p160R6;

import ch.qos.logback.core.CoreConstants;
import java.util.List;
import p116M7.InterfaceC1001j;
import p376m6.Tuples;
import p376m6.Tuples3;
import p386n6.CollectionsJVM;
import p417q7.Name2;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: R6.z, reason: use source file name */
/* JADX INFO: compiled from: InlineClassRepresentation.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class InlineClassRepresentation<Type extends InterfaceC1001j> extends ValueClassRepresentation<Type> {

    /* JADX INFO: renamed from: a */
    public final Name2 f5142a;

    /* JADX INFO: renamed from: b */
    public final Type f5143b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InlineClassRepresentation(Name2 underlyingPropertyName, Type underlyingType) {
        super(null);
        Intrinsics.m19859f(underlyingPropertyName, "underlyingPropertyName");
        Intrinsics.m19859f(underlyingType, "underlyingType");
        this.f5142a = underlyingPropertyName;
        this.f5143b = underlyingType;
    }

    @Override // p160R6.ValueClassRepresentation
    /* JADX INFO: renamed from: a */
    public boolean mo5754a(Name2 name) {
        Intrinsics.m19859f(name, "name");
        return Intrinsics.m19854a(this.f5142a, name);
    }

    @Override // p160R6.ValueClassRepresentation
    /* JADX INFO: renamed from: b */
    public List<Tuples<Name2, Type>> mo5755b() {
        return CollectionsJVM.m22317e(Tuples3.m21624a(this.f5142a, this.f5143b));
    }

    /* JADX INFO: renamed from: d */
    public final Name2 m5875d() {
        return this.f5142a;
    }

    /* JADX INFO: renamed from: e */
    public final Type m5876e() {
        return this.f5143b;
    }

    public String toString() {
        return "InlineClassRepresentation(underlyingPropertyName=" + this.f5142a + ", underlyingType=" + this.f5143b + CoreConstants.RIGHT_PARENTHESIS_CHAR;
    }
}
