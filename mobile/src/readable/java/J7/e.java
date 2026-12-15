package j7;

import j7.g$b;

/** ContinuationInterceptor.kt */
@kotlin.Metadata(
    d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\bg\u0018\u0000 \n2\u00020\u0001:\u0001\u000bJ)\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\"\u0004\b\u0000\u0010\u00022\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003H&\u00a2\u0006\u0004\b\u0005\u0010\u0006J\u001b\u0010\b\u001a\u00020\u00072\n\u0010\u0004\u001a\u0006\u0012\u0002\b\u00030\u0003H\u0016\u00a2\u0006\u0004\b\b\u0010\t\u00a8\u0006\f"},
    d2 = {"Lj7/e;", "Lj7/g$b;", "T", "Lj7/d;", "continuation", "interceptContinuation", "(Lj7/d;)Lj7/d;", "Le7/E;", "releaseInterceptedContinuation", "(Lj7/d;)V", "h", "b", "kotlin-stdlib"},
    k = 1,
    mv = {1, 9, 0}
)
public interface e extends g$b {
    j7.e$b h = j7.e$b.e;

    d interceptContinuation(d continuation);

    void releaseInterceptedContinuation(d continuation);
}
