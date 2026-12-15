package p7;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.p;
import o7.a$e$c;

/** JvmNameResolver.kt */
public final class h {
    private h() {}

    public static final List a(List list) {
        p.f(list, "<this>");
        ArrayList arrayList = new ArrayList();
        arrayList.ensureCapacity(list.size());

        for (Object elementOfvar4 : list) {
            a$e$c value = (a$e$c) elementOfvar4;
            int number = value.F();

            for (int index = 0; index < number; index++) {
                arrayList.add(value);
            }
        }

        arrayList.trimToSize();
        return arrayList;
    }
}
