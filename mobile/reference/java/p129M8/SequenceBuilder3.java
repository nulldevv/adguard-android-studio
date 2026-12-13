package p129M8;

import java.util.Iterator;
import p323e7.Unit;
import p378j7.Continuation;
import p389k7.IntrinsicsJvm;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function2;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: M8.l, reason: use source file name */
/* JADX INFO: compiled from: SequenceBuilder.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u00000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010(\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\u001aG\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007\"\u0004\b\u0000\u0010\u00002*\b\u0001\u0010\u0006\u001a$\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0001H\u0007¢\u0006\u0004\b\b\u0010\t\u001aG\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\n\"\u0004\b\u0000\u0010\u00002*\b\u0001\u0010\u0006\u001a$\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0001H\u0007¢\u0006\u0004\b\u000b\u0010\f*\f\b\u0002\u0010\u000e\"\u00020\r2\u00020\r¨\u0006\u000f"}, m34209d2 = {"T", "Lkotlin/Function2;", "LM8/j;", "Lj7/d;", "Le7/E;", "", "block", "LM8/h;", "b", "(Lkotlin/jvm/functions/Function2;)LM8/h;", "", "a", "(Lkotlin/jvm/functions/Function2;)Ljava/util/Iterator;", "", "State", "kotlin-stdlib"}, m34210k = 5, m34211mv = {1, 9, 0}, m34214xs = "kotlin/sequences/SequencesKt")
public class SequenceBuilder3 {

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: M8.l$a */
    /* JADX INFO: compiled from: Sequences.kt */
    @Metadata(m34208d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010(\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u0016\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096\u0002¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"M8/l$a", "LM8/h;", "", "iterator", "()Ljava/util/Iterator;", "kotlin-stdlib"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class a<T> implements Sequence2<T> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Function2 f7087a;

        public a(Function2 function2) {
            this.f7087a = function2;
        }

        @Override // p129M8.Sequence2
        public Iterator<T> iterator() {
            return SequenceBuilder3.m8206a(this.f7087a);
        }
    }

    /* JADX INFO: renamed from: a */
    public static <T> Iterator<T> m8206a(Function2<? super SequenceBuilder2<? super T>, ? super Continuation<? super Unit>, ? extends Object> block) {
        Intrinsics3.m34267g(block, "block");
        SequenceBuilder sequenceBuilder = new SequenceBuilder();
        sequenceBuilder.m8177k(IntrinsicsJvm.m33854b(block, sequenceBuilder, sequenceBuilder));
        return sequenceBuilder;
    }

    /* JADX INFO: renamed from: b */
    public static <T> Sequence2<T> m8207b(Function2<? super SequenceBuilder2<? super T>, ? super Continuation<? super Unit>, ? extends Object> block) {
        Intrinsics3.m34267g(block, "block");
        return new a(block);
    }
}
