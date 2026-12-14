package lowered.androidx.core.content;

/** androidx.core.content.ContentValuesKt */
public final class ContentValuesKt {

    /** contentValuesOf([Lm6/n;)Landroid/content/ContentValues; */
    public static Object contentValuesOf(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0, i2 = 0, i5 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.android.content.ContentValues.$allocate();
                    i1 = java.lang.reflect.Array.getLength(arg1);
                    ((api.android.content.ContentValues) o0).$init(i1);
                    i1 = java.lang.reflect.Array.getLength(arg1);
                    i2 = 0;
                    o2 = null;
                case 1:
                    if (i2 >= i1) { block = 24; continue; }
                case 2:
                    o3 = ((Object[]) arg1)[i2];
                    o4 = ((api.m6.n) o3).a();
                    o4 = bridge.Runtime.cast(o4, api.java.lang.String.class);
                    o3 = ((api.m6.n) o3).b();
                    if (o3 != null) { block = 4; continue; }
                case 3:
                    ((api.android.content.ContentValues) o0).putNull(o4);
                    block = 22; continue;
                case 4:
                    i5 = (o3 instanceof api.java.lang.String ? 1 : 0);
                    if (i5 == 0) { block = 6; continue; }
                case 5:
                    o3 = bridge.Runtime.cast(o3, api.java.lang.String.class);
                    ((api.android.content.ContentValues) o0).put(o4, o3);
                    block = 22; continue;
                case 6:
                    i5 = (o3 instanceof api.java.lang.Integer ? 1 : 0);
                    if (i5 == 0) { block = 8; continue; }
                case 7:
                    o3 = bridge.Runtime.cast(o3, api.java.lang.Integer.class);
                    ((api.android.content.ContentValues) o0).put$2(o4, o3);
                    block = 22; continue;
                case 8:
                    i5 = (o3 instanceof api.java.lang.Long ? 1 : 0);
                    if (i5 == 0) { block = 10; continue; }
                case 9:
                    o3 = bridge.Runtime.cast(o3, api.java.lang.Long.class);
                    ((api.android.content.ContentValues) o0).put$3(o4, o3);
                    block = 22; continue;
                case 10:
                    i5 = (o3 instanceof api.java.lang.Boolean ? 1 : 0);
                    if (i5 == 0) { block = 12; continue; }
                case 11:
                    o3 = bridge.Runtime.cast(o3, api.java.lang.Boolean.class);
                    ((api.android.content.ContentValues) o0).put$4(o4, o3);
                    block = 22; continue;
                case 12:
                    i5 = (o3 instanceof api.java.lang.Float ? 1 : 0);
                    if (i5 == 0) { block = 14; continue; }
                case 13:
                    o3 = bridge.Runtime.cast(o3, api.java.lang.Float.class);
                    ((api.android.content.ContentValues) o0).put$5(o4, o3);
                    block = 22; continue;
                case 14:
                    i5 = (o3 instanceof api.java.lang.Double ? 1 : 0);
                    if (i5 == 0) { block = 16; continue; }
                case 15:
                    o3 = bridge.Runtime.cast(o3, api.java.lang.Double.class);
                    ((api.android.content.ContentValues) o0).put$6(o4, o3);
                    block = 22; continue;
                case 16:
                    i5 = (o3 instanceof byte[] ? 1 : 0);
                    if (i5 == 0) { block = 18; continue; }
                case 17:
                    o3 = bridge.Runtime.cast(o3, byte[].class);
                    ((api.android.content.ContentValues) o0).put$7(o4, o3);
                    block = 22; continue;
                case 18:
                    i5 = (o3 instanceof api.java.lang.Byte ? 1 : 0);
                    if (i5 == 0) { block = 20; continue; }
                case 19:
                    o3 = bridge.Runtime.cast(o3, api.java.lang.Byte.class);
                    ((api.android.content.ContentValues) o0).put$8(o4, o3);
                    block = 22; continue;
                case 20:
                    i5 = (o3 instanceof api.java.lang.Short ? 1 : 0);
                    if (i5 == 0) { block = 23; continue; }
                case 21:
                    o3 = bridge.Runtime.cast(o3, api.java.lang.Short.class);
                    ((api.android.content.ContentValues) o0).put$9(o4, o3);
                case 22:
                    i2 = i2 + 1;
                    block = 1; continue;
                case 23:
                    arg1 = ((api.java.lang.Object) o3).$getClass();
                    arg1 = ((api.java.lang.Class) arg1).getCanonicalName();
                    o0 = api.java.lang.IllegalArgumentException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Illegal value type ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    arg1 = " for key \"";
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    ((api.java.lang.StringBuilder) o1).append(o4);
                    iA0 = 34;
                    ((api.java.lang.StringBuilder) o1).append$2(iA0);
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.IllegalArgumentException) o0).$init(arg1);
                    throw (Throwable) o0;
                case 24:
                    return o0;
            }
        }
    }
}
