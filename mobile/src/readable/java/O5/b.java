package O5;

import O5.u;
import Y5.h;
import android.graphics.Path;
import java.util.ArrayList;
import java.util.List;

/** CompoundTrimPathContent.java */
public class b {
    public final List a = new ArrayList();

    public void a(u u2) {
        this.a.add(u2);
    }

    public void b(Path path2) {
        for (int i3 = this.a.size() - 1; i3 >= 0; --i3) {
            h.b(path2, (u)this.a.get(i3));
        }
    }
}
