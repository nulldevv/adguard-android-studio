package I2;

/** HomeViewModel.kt */
public final class G$j$a$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final I2.G$i e;

    public G$j$a$a(I2.G$i item) {
        super(1);
        this.e = item;
    }

    public final Boolean a(I2.G$i it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        Class type = it.getClass();
        I2.G$i item = this.e;
        Class type2 = item.getClass();
        if (type != type2) {
            return Boolean.valueOf(false);
        }
        return Boolean.valueOf(true);
    }

    public Object invoke(Object object) {
        I2.G$i item = (I2.G$i) object;
        Boolean item2 = this.a(item);
        return item2;
    }
}
