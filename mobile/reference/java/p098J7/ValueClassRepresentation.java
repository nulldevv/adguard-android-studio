package p098J7;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p049E8.InterfaceC0512j;
import p323e7.NoWhenBranchMatchedException;
import p323e7.Tuples;
import p323e7.Tuples3;
import p334f7.Iterables2;
import p368i8.Name2;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: J7.i0, reason: use source file name */
/* JADX INFO: compiled from: ValueClassRepresentation.kt */
/* JADX INFO: loaded from: classes3.dex */
public abstract class ValueClassRepresentation<Type extends InterfaceC0512j> {
    public ValueClassRepresentation() {
    }

    /* JADX INFO: renamed from: a */
    public abstract boolean mo6866a(Name2 name2);

    /* JADX INFO: renamed from: b */
    public abstract List<Tuples<Name2, Type>> mo6867b();

    /* JADX INFO: renamed from: c */
    public final <Other extends InterfaceC0512j> ValueClassRepresentation<Other> m6929c(Function1<? super Type, ? extends Other> transform) {
        Intrinsics3.m34267g(transform, "transform");
        if (this instanceof InlineClassRepresentation) {
            InlineClassRepresentation inlineClassRepresentation = (InlineClassRepresentation) this;
            return new InlineClassRepresentation(inlineClassRepresentation.m6996d(), transform.invoke(inlineClassRepresentation.m6997e()));
        }
        if (!(this instanceof MultiFieldValueClassRepresentation)) {
            throw new NoWhenBranchMatchedException();
        }
        List<Tuples<Name2, Type>> listMo6867b = mo6867b();
        ArrayList arrayList = new ArrayList(Iterables2.m28635x(listMo6867b, 10));
        Iterator<T> it = listMo6867b.iterator();
        while (it.hasNext()) {
            Tuples tuples = (Tuples) it.next();
            arrayList.add(Tuples3.m27680a((Name2) tuples.m27664a(), transform.invoke((InterfaceC0512j) tuples.m27665b())));
        }
        return new MultiFieldValueClassRepresentation(arrayList);
    }

    public /* synthetic */ ValueClassRepresentation(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
