package p098J7;

import ch.qos.logback.core.CoreConstants;
import java.util.List;
import p049E8.InterfaceC0512j;
import p323e7.Tuples;
import p323e7.Tuples3;
import p334f7.CollectionsJVM;
import p368i8.Name2;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: J7.z, reason: use source file name */
/* JADX INFO: compiled from: InlineClassRepresentation.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class InlineClassRepresentation<Type extends InterfaceC0512j> extends ValueClassRepresentation<Type> {

    /* JADX INFO: renamed from: a */
    public final Name2 f5905a;

    /* JADX INFO: renamed from: b */
    public final Type f5906b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InlineClassRepresentation(Name2 underlyingPropertyName, Type underlyingType) {
        super(null);
        Intrinsics3.m34267g(underlyingPropertyName, "underlyingPropertyName");
        Intrinsics3.m34267g(underlyingType, "underlyingType");
        this.f5905a = underlyingPropertyName;
        this.f5906b = underlyingType;
    }

    @Override // p098J7.ValueClassRepresentation
    /* JADX INFO: renamed from: a */
    public boolean mo6866a(Name2 name) {
        Intrinsics3.m34267g(name, "name");
        return Intrinsics3.m34262b(this.f5905a, name);
    }

    @Override // p098J7.ValueClassRepresentation
    /* JADX INFO: renamed from: b */
    public List<Tuples<Name2, Type>> mo6867b() {
        return CollectionsJVM.m28616e(Tuples3.m27680a(this.f5905a, this.f5906b));
    }

    /* JADX INFO: renamed from: d */
    public final Name2 m6996d() {
        return this.f5905a;
    }

    /* JADX INFO: renamed from: e */
    public final Type m6997e() {
        return this.f5906b;
    }

    public String toString() {
        return "InlineClassRepresentation(underlyingPropertyName=" + this.f5905a + ", underlyingType=" + this.f5906b + CoreConstants.RIGHT_PARENTHESIS_CHAR;
    }
}
