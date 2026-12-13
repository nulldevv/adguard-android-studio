package p098J7;

import ch.qos.logback.core.CoreConstants;
import java.util.List;
import java.util.Map;
import p049E8.InterfaceC0512j;
import p323e7.Tuples;
import p334f7.Maps2;
import p368i8.Name2;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: J7.I, reason: use source file name */
/* JADX INFO: compiled from: MultiFieldValueClassRepresentation.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class MultiFieldValueClassRepresentation<Type extends InterfaceC0512j> extends ValueClassRepresentation<Type> {

    /* JADX INFO: renamed from: a */
    public final List<Tuples<Name2, Type>> f5832a;

    /* JADX INFO: renamed from: b */
    public final Map<Name2, Type> f5833b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public MultiFieldValueClassRepresentation(List<? extends Tuples<Name2, ? extends Type>> underlyingPropertyNamesToTypes) {
        super(null);
        Intrinsics3.m34267g(underlyingPropertyNamesToTypes, "underlyingPropertyNamesToTypes");
        this.f5832a = underlyingPropertyNamesToTypes;
        Map<Name2, Type> mapM28289s = Maps2.m28289s(mo6867b());
        if (mapM28289s.size() != mo6867b().size()) {
            throw new IllegalArgumentException("Some properties have the same names".toString());
        }
        this.f5833b = mapM28289s;
    }

    @Override // p098J7.ValueClassRepresentation
    /* JADX INFO: renamed from: a */
    public boolean mo6866a(Name2 name) {
        Intrinsics3.m34267g(name, "name");
        return this.f5833b.containsKey(name);
    }

    @Override // p098J7.ValueClassRepresentation
    /* JADX INFO: renamed from: b */
    public List<Tuples<Name2, Type>> mo6867b() {
        return this.f5832a;
    }

    public String toString() {
        return "MultiFieldValueClassRepresentation(underlyingPropertyNamesToTypes=" + mo6867b() + CoreConstants.RIGHT_PARENTHESIS_CHAR;
    }
}
