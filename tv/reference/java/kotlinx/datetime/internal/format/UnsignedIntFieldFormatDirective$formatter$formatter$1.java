package kotlinx.datetime.internal.format;

import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: Add missing generic type declarations: [Target] */
/* JADX INFO: compiled from: FieldFormatDirective.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
public /* synthetic */ class UnsignedIntFieldFormatDirective$formatter$formatter$1<Target> extends FunctionReferenceImpl implements Function1<Target, Integer> {
    public UnsignedIntFieldFormatDirective$formatter$formatter$1(Object obj) {
        super(1, obj, FieldSpec3.class, "getterNotNull", "getterNotNull(Ljava/lang/Object;)Ljava/lang/Object;", 0);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // p522kotlin.jvm.functions.Function1
    public final Integer invoke(Target target) {
        return (Integer) ((FieldSpec3) this.receiver).getterNotNull(target);
    }
}
