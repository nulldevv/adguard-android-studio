package androidx.lifecycle.viewmodel;

import androidx.lifecycle.viewmodel.CreationExtras$Empty;
import androidx.lifecycle.viewmodel.CreationExtras$Key;
import kotlin.jvm.internal.h;
import kotlin.jvm.internal.p;

/** CreationExtras.kt */
@kotlin.Metadata(
    d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0001\u00a2\u0006\u0004\b\u0003\u0010\u0004J,\u0010\n\u001a\u00020\t\"\u0004\b\u0000\u0010\u00052\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u00062\u0006\u0010\b\u001a\u00028\u0000H\u0086\u0002\u00a2\u0006\u0004\b\n\u0010\u000bJ&\u0010\f\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u00052\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006H\u0096\u0002\u00a2\u0006\u0004\b\f\u0010\r\u00a8\u0006\u000e"},
    d2 = {"Landroidx/lifecycle/viewmodel/MutableCreationExtras;", "Landroidx/lifecycle/viewmodel/CreationExtras;", "initialExtras", "<init>", "(Landroidx/lifecycle/viewmodel/CreationExtras;)V", "T", "Landroidx/lifecycle/viewmodel/CreationExtras$Key;", "key", "t", "Lm6/E;", "set", "(Landroidx/lifecycle/viewmodel/CreationExtras$Key;Ljava/lang/Object;)V", "get", "(Landroidx/lifecycle/viewmodel/CreationExtras$Key;)Ljava/lang/Object;", "lifecycle-viewmodel_release"},
    k = 1,
    mv = {1, 8, 0}
)
public final class MutableCreationExtras extends CreationExtras {
    public MutableCreationExtras() {
        this(null, 1, null);
    }

    public MutableCreationExtras(CreationExtras initialExtras) {
        p.f(initialExtras, "initialExtras");
        this.getMap$lifecycle_viewmodel_release().putAll(initialExtras.getMap$lifecycle_viewmodel_release());
    }

    public MutableCreationExtras(CreationExtras creationExtras, int number, h value) {
        this((CreationExtras)((number & 1) != 0 ? CreationExtras$Empty.INSTANCE : creationExtras));
    }

    public Object get(CreationExtras$Key key) {
        p.f(key, "key");
        return this.getMap$lifecycle_viewmodel_release().get(key);
    }

    public final void set(CreationExtras$Key key, Object value) {
        p.f(key, "key");
        this.getMap$lifecycle_viewmodel_release().put(key, value);
    }
}
