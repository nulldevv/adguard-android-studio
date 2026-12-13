package p160R6;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p116M7.InterfaceC1001j;
import p376m6.NoWhenBranchMatchedException;
import p376m6.Tuples;
import p376m6.Tuples3;
import p386n6.Iterables2;
import p417q7.Name2;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: R6.i0, reason: use source file name */
/* JADX INFO: compiled from: ValueClassRepresentation.kt */
/* JADX INFO: loaded from: classes3.dex */
public abstract class ValueClassRepresentation<Type extends InterfaceC1001j> {
    public ValueClassRepresentation() {
    }

    /* JADX INFO: renamed from: a */
    public abstract boolean mo5754a(Name2 name2);

    /* JADX INFO: renamed from: b */
    public abstract List<Tuples<Name2, Type>> mo5755b();

    /* JADX INFO: renamed from: c */
    public final <Other extends InterfaceC1001j> ValueClassRepresentation<Other> m5808c(Function1<? super Type, ? extends Other> transform) {
        Intrinsics.m19859f(transform, "transform");
        if (this instanceof InlineClassRepresentation) {
            InlineClassRepresentation inlineClassRepresentation = (InlineClassRepresentation) this;
            return new InlineClassRepresentation(inlineClassRepresentation.m5875d(), transform.invoke(inlineClassRepresentation.m5876e()));
        }
        if (!(this instanceof MultiFieldValueClassRepresentation)) {
            throw new NoWhenBranchMatchedException();
        }
        List<Tuples<Name2, Type>> listMo5755b = mo5755b();
        ArrayList arrayList = new ArrayList(Iterables2.m22336x(listMo5755b, 10));
        Iterator<T> it = listMo5755b.iterator();
        while (it.hasNext()) {
            Tuples tuples = (Tuples) it.next();
            arrayList.add(Tuples3.m21624a((Name2) tuples.m21608a(), transform.invoke((InterfaceC1001j) tuples.m21609b())));
        }
        return new MultiFieldValueClassRepresentation(arrayList);
    }

    public /* synthetic */ ValueClassRepresentation(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
