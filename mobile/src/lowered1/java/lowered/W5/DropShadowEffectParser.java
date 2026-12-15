package lowered.W5;

/** DropShadowEffectParser.java (W5.k) */
public final class DropShadowEffectParser {
    /** LX5/c$a; */
    public static Object f;
    /** LX5/c$a; */
    public static Object g;
    /** LS5/a; */
    public Object a;
    /** LS5/b; */
    public Object b;
    /** LS5/b; */
    public Object c;
    /** LS5/b; */
    public Object d;
    /** LS5/b; */
    public Object e;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "ef";
        o0 = new api.java.lang.String[] {(api.java.lang.String) o0};
        o0 = api.X5.JsonReader$a.a(o0);
        api.W5.DropShadowEffectParser.f = o0;
        o0 = "nm";
        o1 = "v";
        o0 = new api.java.lang.String[] {(api.java.lang.String) o0, (api.java.lang.String) o1};
        o0 = api.X5.JsonReader$a.a(o0);
        api.W5.DropShadowEffectParser.g = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** a(LX5/c;Lcom/airbnb/lottie/h;)V */
    public static void a(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o3 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.X5.JsonReader) arg1).m();
                    o0 = "";
                case 1:
                    i1 = ((api.X5.JsonReader) arg1).p();
                    if (i1 == 0) { block = 29; continue; }
                case 2:
                    o1 = api.W5.DropShadowEffectParser.g;
                    i1 = ((api.X5.JsonReader) arg1).R(o1);
                    if (i1 == 0) { block = 28; continue; }
                case 3:
                    i2 = 1;
                    if (i1 == i2) { block = 5; continue; }
                case 4:
                    ((api.X5.JsonReader) arg1).X();
                    ((api.X5.JsonReader) arg1).x();
                    block = 1; continue;
                case 5:
                    ((api.java.lang.String) o0).$hashCode();
                    i1 = ((api.java.lang.String) o0).$hashCode();
                    i3 = 0;
                    o3 = null;
                    i4 = -1;
                    switch (i1) {
                        case 353103893: block = 18; continue;
                        case 397447147: block = 16; continue;
                        case 1041377119: block = 13; continue;
                        case 1379387491: block = 10; continue;
                        case 1383710113: block = 7; continue;
                    }
                case 6:
                    i2 = i4;
                    block = 21; continue;
                case 7:
                    o1 = "Softness";
                    i1 = ((api.java.lang.String) o0).$equals(o1);
                    if (i1 != 0) { block = 9; continue; }
                case 8:
                    block = 6; continue;
                case 9:
                    i2 = 4;
                    block = 21; continue;
                case 10:
                    o1 = "Shadow Color";
                    i1 = ((api.java.lang.String) o0).$equals(o1);
                    if (i1 != 0) { block = 12; continue; }
                case 11:
                    block = 6; continue;
                case 12:
                    i2 = 3;
                    block = 21; continue;
                case 13:
                    o1 = "Direction";
                    i1 = ((api.java.lang.String) o0).$equals(o1);
                    if (i1 != 0) { block = 15; continue; }
                case 14:
                    block = 6; continue;
                case 15:
                    i2 = 2;
                    block = 21; continue;
                case 16:
                    o1 = "Opacity";
                    i1 = ((api.java.lang.String) o0).$equals(o1);
                    if (i1 != 0) { block = 21; continue; }
                case 17:
                    block = 6; continue;
                case 18:
                    o1 = "Distance";
                    i1 = ((api.java.lang.String) o0).$equals(o1);
                    if (i1 != 0) { block = 20; continue; }
                case 19:
                    block = 6; continue;
                case 20:
                    i2 = i3;
                case 21:
                    switch (i2) {
                        case 0: block = 27; continue;
                        case 1: block = 26; continue;
                        case 2: block = 25; continue;
                        case 3: block = 24; continue;
                        case 4: block = 23; continue;
                    }
                case 22:
                    ((api.X5.JsonReader) arg1).x();
                    block = 1; continue;
                case 23:
                    o1 = api.W5.AnimatableValueParser.e(arg1, arg2);
                    ((api.W5.DropShadowEffectParser) self).e = o1;
                    block = 1; continue;
                case 24:
                    o1 = api.W5.AnimatableValueParser.c(arg1, arg2);
                    ((api.W5.DropShadowEffectParser) self).a = o1;
                    block = 1; continue;
                case 25:
                    o1 = api.W5.AnimatableValueParser.f(arg1, arg2, i3);
                    ((api.W5.DropShadowEffectParser) self).c = o1;
                    block = 1; continue;
                case 26:
                    o1 = api.W5.AnimatableValueParser.f(arg1, arg2, i3);
                    ((api.W5.DropShadowEffectParser) self).b = o1;
                    block = 1; continue;
                case 27:
                    o1 = api.W5.AnimatableValueParser.e(arg1, arg2);
                    ((api.W5.DropShadowEffectParser) self).d = o1;
                    block = 1; continue;
                case 28:
                    o0 = ((api.X5.JsonReader) arg1).s();
                    block = 1; continue;
                case 29:
                    ((api.X5.JsonReader) arg1).k();
                    return;
            }
        }
    }

    /** b(LX5/c;Lcom/airbnb/lottie/h;)LW5/j; */
    public static Object b(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.X5.JsonReader) arg1).p();
                    if (i0 == 0) { block = 7; continue; }
                case 1:
                    o0 = api.W5.DropShadowEffectParser.f;
                    i0 = ((api.X5.JsonReader) arg1).R(o0);
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    ((api.X5.JsonReader) arg1).X();
                    ((api.X5.JsonReader) arg1).x();
                    block = 0; continue;
                case 3:
                    ((api.X5.JsonReader) arg1).i();
                case 4:
                    i0 = ((api.X5.JsonReader) arg1).p();
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    ((api.W5.DropShadowEffectParser) self).a(arg1, arg2);
                    block = 4; continue;
                case 6:
                    ((api.X5.JsonReader) arg1).n();
                    block = 0; continue;
                case 7:
                    o2 = ((api.W5.DropShadowEffectParser) self).a;
                    if (o2 == null) { block = 13; continue; }
                case 8:
                    o3 = ((api.W5.DropShadowEffectParser) self).b;
                    if (o3 == null) { block = 13; continue; }
                case 9:
                    o4 = ((api.W5.DropShadowEffectParser) self).c;
                    if (o4 == null) { block = 13; continue; }
                case 10:
                    o5 = ((api.W5.DropShadowEffectParser) self).d;
                    if (o5 == null) { block = 13; continue; }
                case 11:
                    o6 = ((api.W5.DropShadowEffectParser) self).e;
                    if (o6 == null) { block = 13; continue; }
                case 12:
                    arg1 = api.W5.DropShadowEffect.$allocate();
                    o1 = arg1;
                    ((api.W5.DropShadowEffect) o1).$init(o2, o3, o4, o5, o6);
                    return arg1;
                case 13:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }
}
