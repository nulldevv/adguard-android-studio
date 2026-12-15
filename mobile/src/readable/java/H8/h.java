package h8;

import g8.a$e$c;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.p;

/** JvmNameResolver.kt */
public final class h {
    private h() {}

    public static final List a(List list) {
        p.g(list, "<this>");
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
