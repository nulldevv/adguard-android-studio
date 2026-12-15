package a4;

import f7.q;
import java.util.List;
import kotlin.jvm.internal.h;
import kotlin.jvm.internal.p;

/** ListSerializer.kt */
@kotlin.Metadata(
    d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0001B\u0017\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\u00a2\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0016\u00a2\u0006\u0004\b\n\u0010\u000bR\u001c\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u00038\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\b\f\u0010\r\u00a8\u0006\u000e"},
    d2 = {"La4/b;", "LX3/b;", "T", "", "items", "<init>", "(Ljava/util/List;)V", "Lc4/b;", "view", "Le7/E;", "serialize", "(Lc4/b;)V", "items", "Ljava/util/List;", "jsoner_release"},
    k = 1,
    mv = {1, 9, 0}
)
public final class b implements X3.b {
    public List items;

    public b() {
        this(null, 1, null);
    }

    public b(List items) {
        p.g(items, "items");
        this.items = items;
    }

    public b(List list, int number, h value) {
        this(((number & 1) != 0 ? q.m() : list));
    }

    public void serialize(c4.b view) {
        p.g(view, "view");
        view.m(this.items);
    }
}
