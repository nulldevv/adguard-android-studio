package p160R6;

import ch.qos.logback.core.CoreConstants;
import java.util.List;
import java.util.Map;
import p116M7.InterfaceC1001j;
import p376m6.Tuples;
import p386n6.Maps2;
import p417q7.Name2;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: R6.I, reason: use source file name */
/* JADX INFO: compiled from: MultiFieldValueClassRepresentation.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class MultiFieldValueClassRepresentation<Type extends InterfaceC1001j> extends ValueClassRepresentation<Type> {

    /* JADX INFO: renamed from: a */
    public final List<Tuples<Name2, Type>> f5069a;

    /* JADX INFO: renamed from: b */
    public final Map<Name2, Type> f5070b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public MultiFieldValueClassRepresentation(List<? extends Tuples<Name2, ? extends Type>> underlyingPropertyNamesToTypes) {
        super(null);
        Intrinsics.m19859f(underlyingPropertyNamesToTypes, "underlyingPropertyNamesToTypes");
        this.f5069a = underlyingPropertyNamesToTypes;
        Map<Name2, Type> mapM21997s = Maps2.m21997s(mo5755b());
        if (mapM21997s.size() != mo5755b().size()) {
            throw new IllegalArgumentException("Some properties have the same names".toString());
        }
        this.f5070b = mapM21997s;
    }

    @Override // p160R6.ValueClassRepresentation
    /* JADX INFO: renamed from: a */
    public boolean mo5754a(Name2 name) {
        Intrinsics.m19859f(name, "name");
        return this.f5070b.containsKey(name);
    }

    @Override // p160R6.ValueClassRepresentation
    /* JADX INFO: renamed from: b */
    public List<Tuples<Name2, Type>> mo5755b() {
        return this.f5069a;
    }

    public String toString() {
        return "MultiFieldValueClassRepresentation(underlyingPropertyNamesToTypes=" + mo5755b() + CoreConstants.RIGHT_PARENTHESIS_CHAR;
    }
}
