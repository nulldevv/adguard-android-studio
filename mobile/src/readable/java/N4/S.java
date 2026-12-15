package N4;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.h;
import kotlin.jvm.internal.p;
import t7.a;
import t7.o;

/** RecyclerEntities.kt */
@kotlin.Metadata(
    d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0018\b&\u0018\u0000*\u000e\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00002\u00020\u0002B\u0085\u0001\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0003\u0012&\u0010\f\u001a\"\u0012\b\u0012\u00060\u0006R\u00020\u0007\u0012\u0004\u0012\u00020\b\u0012\b\u0012\u00060\tR\u00020\n\u0012\u0004\u0012\u00020\u000b0\u0005\u0012\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\r\u0012\u0016\b\u0002\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000f\u0012\u0016\b\u0002\u0010\u0012\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000f\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0010\u00a2\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0004\u001a\u00020\u00038\u0006\u00a2\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R7\u0010\f\u001a\"\u0012\b\u0012\u00060\u0006R\u00020\u0007\u0012\u0004\u0012\u00020\b\u0012\b\u0012\u00060\tR\u00020\n\u0012\u0004\u0012\u00020\u000b0\u00058\u0006\u00a2\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u001f\u0010\u000e\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\r8\u0006\u00a2\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R%\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000f8\u0006\u00a2\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b\"\u0010$R%\u0010\u0012\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000f8\u0006\u00a2\u0006\f\n\u0004\b\u001c\u0010#\u001a\u0004\b\u001e\u0010$R\u0017\u0010\u0013\u001a\u00020\u00108\u0006\u00a2\u0006\f\n\u0004\b \u0010%\u001a\u0004\b&\u0010'\u00a8\u0006("},
    d2 = {"LN4/S;", "T", "", "", "itemLayoutId", "Lkotlin/Function3;", "LN4/e0$a;", "LN4/e0;", "Landroid/view/View;", "LN4/P$b;", "LN4/P;", "Le7/E;", "bindViewHolder", "Lkotlin/Function0;", "copy", "Lkotlin/Function1;", "", "areItemsTheSame", "areContentsTheSame", "isVisibleForTalkBack", "<init>", "(ILt7/o;Lt7/a;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Z)V", "a", "I", "g", "()I", "bindViewHolder", "Lt7/o;", "e", "()Lt7/o;", "c", "Lt7/a;", "f", "()Lt7/a;", "d", "Lkotlin/jvm/functions/Function1;", "()Lkotlin/jvm/functions/Function1;", "Z", "h", "()Z", "common_release"},
    k = 1,
    mv = {1, 9, 0}
)
public abstract class S {
    public final int a;
    public final o bindViewHolder;
    public final a c;
    public final Function1 d;
    public final Function1 e;
    public final boolean f;

    public S(int itemLayoutId, o bindViewHolder, a copy, Function1 areItemsTheSame, Function1 areContentsTheSame, boolean isVisibleForTalkBack) {
        p.g(bindViewHolder, "bindViewHolder");
        this.a = itemLayoutId;
        this.bindViewHolder = bindViewHolder;
        this.c = copy;
        this.d = areItemsTheSame;
        this.e = areContentsTheSame;
        this.f = isVisibleForTalkBack;
    }

    public S(int number, o value, a value2, Function1 action, Function1 action2, boolean flag, int number2, h value3) {
        this(number, value, ((number2 & 4) != 0 ? null : value2), ((number2 & 8) != 0 ? null : action), ((number2 & 16) != 0 ? null : action2), ((number2 & 32) != 0 ? true : flag));
    }

    public final Function1 c() {
        return this.e;
    }

    public final Function1 d() {
        return this.d;
    }

    public final o e() {
        return this.bindViewHolder;
    }

    public final a f() {
        return this.c;
    }

    public final int g() {
        return this.a;
    }

    public final boolean h() {
        return this.f;
    }
}
