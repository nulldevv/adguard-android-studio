package N4;

/** UniversalViewHolder.kt */
public final class e0$a {
    public final N4.e0 a;

    public e0$a(N4.e0 item) {
        this.a = item;
    }

    public final int a() {
        N4.e0 item = this.a;
        return ((androidx.recyclerview.widget.RecyclerView$ViewHolder) item).getAdapterPosition();
    }

    public final android.view.View b(int value) {
        N4.e0 item = this.a;
        java.util.HashMap hashMap = N4.e0.a(item);
        Integer integer = Integer.valueOf(value);
        Object object = hashMap.get((Object) integer);
        android.view.View view = (android.view.View) object;
        if (view == null) {
            N4.e0 item2 = this.a;
            android.view.View view2 = ((androidx.recyclerview.widget.RecyclerView$ViewHolder) item2).itemView;
            android.view.View view3 = view2.findViewById(value);
            if (view3 == null) {
                return null;
            }
            N4.e0 item3 = this.a;
            Integer integer2 = Integer.valueOf(value);
            java.util.HashMap hashMap2 = N4.e0.a(item3);
            ((java.util.Map) hashMap2).put((Object) integer2, (Object) view3);
            return view3;
        }
        return view;
    }
}
