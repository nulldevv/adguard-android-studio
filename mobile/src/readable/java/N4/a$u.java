package N4;

import kotlin.jvm.functions.Function1;

/** AbstractRecyclerPackager.kt */
@kotlin.Metadata(
    d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u0005\"\f\b\u0000\u0010\u0002*\u00020\u0000*\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\n\u00a2\u0006\u0004\b\u0006\u0010\u0007"},
    d2 = {"Lcom/adguard/mobile/multikit/common/ui/dsl/recycler/layoutmanager/a;", "Landroidx/recyclerview/widget/RecyclerView$LayoutManager;", "T", "", "position", "", "a", "(I)Ljava/lang/Boolean;"},
    k = 3,
    mv = {1, 9, 0}
)
public final class a$u extends kotlin.jvm.internal.r implements Function1 {
    public final N4.P$d e;
    public final Function1 i;

    public a$u(N4.P$d value, Function1 action) {
        super(1);
        this.e = value;
        this.i = action;
    }

    public final Boolean a(int number) {
        S value = this.e.t(number);
        if (value != null) {
            Function1 action = this.i;
            Boolean value2;
            if (action != null) {
                value2 = (Boolean)action.invoke(value);
            } else {
                value2 = null;
            }

            if (value2 != null) {
                boolean flag = value2;
                return flag;
            }
        }

        boolean flag2 = true;
        return flag2;
    }

    public Object invoke(Object value) {
        return this.a(((Number)value).intValue());
    }
}
