package lowered.com.google.android.material.internal;

/** com.google.android.material.internal.NavigationMenuPresenter$NormalViewHolder */
public final class NavigationMenuPresenter$NormalViewHolder {

    /** <init>(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/view/View$OnClickListener;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0;
        i0 = api.com.google.android.material.R$layout.design_navigation_item;
        i1 = 0;
        o1 = null;
        arg1 = ((api.android.view.LayoutInflater) arg1).inflate(i0, arg2, i1);
        ((api.com.google.android.material.internal.NavigationMenuPresenter$ViewHolder) self).$init(arg1);
        arg1 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) self).itemView;
        ((api.android.view.View) arg1).setOnClickListener(arg3);
        return;
    }
}
