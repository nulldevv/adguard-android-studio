package A4;

/** SingleChoiceDialogInflater.kt */
public final class C$b extends kotlin.jvm.internal.r implements t7.a {
    public final android.view.ViewGroup e;

    public C$b(android.view.ViewGroup viewGroup) {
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
