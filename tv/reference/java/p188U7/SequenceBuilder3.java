package p188U7;

import java.util.Iterator;
import p376m6.Unit;
import p426r6.Continuation;
import p436s6.IntrinsicsJvm;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function2;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: U7.l, reason: use source file name */
/* JADX INFO: compiled from: SequenceBuilder.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m19801d1 = {"\u00000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010(\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\u001aG\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007\"\u0004\b\u0000\u0010\u00002*\b\u0001\u0010\u0006\u001a$\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0001H\u0007¢\u0006\u0004\b\b\u0010\t\u001aG\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\n\"\u0004\b\u0000\u0010\u00002*\b\u0001\u0010\u0006\u001a$\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0001H\u0007¢\u0006\u0004\b\u000b\u0010\f*\f\b\u0002\u0010\u000e\"\u00020\r2\u00020\r¨\u0006\u000f"}, m19802d2 = {"T", "Lkotlin/Function2;", "LU7/j;", "Lr6/d;", "Lm6/E;", "", "block", "LU7/h;", "b", "(Lkotlin/jvm/functions/Function2;)LU7/h;", "", "a", "(Lkotlin/jvm/functions/Function2;)Ljava/util/Iterator;", "", "State", "kotlin-stdlib"}, m19803k = 5, m19804mv = {1, 9, 0}, m19807xs = "kotlin/sequences/SequencesKt")
public class SequenceBuilder3 {

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: U7.l$a */
    /* JADX INFO: compiled from: Sequences.kt */
    @Metadata(m19801d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010(\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u0016\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096\u0002¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m19802d2 = {"U7/l$a", "LU7/h;", "", "iterator", "()Ljava/util/Iterator;", "kotlin-stdlib"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class a<T> implements Sequence2<T> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Function2 f5890a;

        public a(Function2 function2) {
            this.f5890a = function2;
        }

        @Override // p188U7.Sequence2
        public Iterator<T> iterator() {
            return SequenceBuilder3.m6895a(this.f5890a);
        }
    }

    /* JADX INFO: renamed from: a */
    public static <T> Iterator<T> m6895a(Function2<? super SequenceBuilder2<? super T>, ? super Continuation<? super Unit>, ? extends Object> block) {
        Intrinsics.m19859f(block, "block");
        SequenceBuilder sequenceBuilder = new SequenceBuilder();
        sequenceBuilder.m6867k(IntrinsicsJvm.m23914b(block, sequenceBuilder, sequenceBuilder));
        return sequenceBuilder;
    }

    /* JADX INFO: renamed from: b */
    public static <T> Sequence2<T> m6896b(Function2<? super SequenceBuilder2<? super T>, ? super Continuation<? super Unit>, ? extends Object> block) {
        Intrinsics.m19859f(block, "block");
        return new a(block);
    }
}
