package B3;

/** SingleChoiceDialogInflater.kt */
public final class u$b extends kotlin.jvm.internal.r implements B6.a {
    public final android.view.ViewGroup e;

    public u$b(android.view.ViewGroup viewGroup) {
        super(0);
        this.e = viewGroup;
    }

    public final androidx.recyclerview.widget.RecyclerView a() {
        android.view.ViewGroup viewGroup = this.e;
        android.content.Context context = ((android.view.View) viewGroup).getContext();
        return new androidx.recyclerview.widget.RecyclerView(context, (android.util.AttributeSet) null);
    }

    public Object invoke() {
        androidx.recyclerview.widget.RecyclerView recyclerView = this.a();
        return recyclerView;
    }
}
