package lowered.androidx.core.content.res;

/** ComplexColorCompat.java (androidx.core.content.res.ComplexColorCompat) */
public final class ComplexColorCompat {
    public static final String LOG_TAG = "ComplexColorCompat";
    public int mColor;
    /** Landroid/content/res/ColorStateList; */
    public Object mColorStateList;
    /** Landroid/graphics/Shader; */
    public Object mShader;

    /** <init>(Landroid/graphics/Shader;Landroid/content/res/ColorStateList;I)V */
    public static void initialize(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.androidx.core.content.res.ComplexColorCompat) self).mShader = arg1;
        ((api.androidx.core.content.res.ComplexColorCompat) self).mColorStateList = arg2;
        ((api.androidx.core.content.res.ComplexColorCompat) self).mColor = arg3;
        return;
    }

    /** createFromXml(Landroid/content/res/Resources;ILandroid/content/res/Resources$Theme;)Landroidx/core/content/res/ComplexColorCompat; */
    public static Object createFromXml(Object arg1, int arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA1 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    oA1 = ((api.android.content.res.Resources) arg1).getXml(arg2);
                    o0 = api.android.util.Xml.asAttributeSet(oA1);
                case 1:
                    i1 = ((api.org.xmlpull.v1.XmlPullParser) oA1).next();
                    i2 = 2;
                    if (i1 == i2) { block = 4; continue; }
                case 2:
                    i3 = 1;
                    if (i1 == i3) { block = 4; continue; }
                case 3:
                    block = 1; continue;
                case 4:
                    if (i1 != i2) { block = 10; continue; }
                case 5:
                    o1 = ((api.org.xmlpull.v1.XmlPullParser) oA1).getName();
                    ((api.java.lang.String) o1).$hashCode();
                    o2 = "gradient";
                    i2 = ((api.java.lang.String) o1).$equals(o2);
                    if (i2 != 0) { block = 9; continue; }
                case 6:
                    o2 = "selector";
                    i2 = ((api.java.lang.String) o1).$equals(o2);
                    if (i2 == 0) { block = 8; continue; }
                case 7:
                    arg1 = api.androidx.core.content.res.ColorStateListInflaterCompat.createFromXmlInner(arg1, oA1, o0, arg3);
                    arg1 = api.androidx.core.content.res.ComplexColorCompat.from(arg1);
                    return arg1;
                case 8:
                    arg1 = api.org.xmlpull.v1.XmlPullParserException.$allocate();
                    arg3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg3).$init();
                    oA1 = ((api.org.xmlpull.v1.XmlPullParser) oA1).getPositionDescription();
                    ((api.java.lang.StringBuilder) arg3).append(oA1);
                    oA1 = ": unsupported complex color tag ";
                    ((api.java.lang.StringBuilder) arg3).append(oA1);
                    ((api.java.lang.StringBuilder) arg3).append(o1);
                    oA1 = ((api.java.lang.StringBuilder) arg3).$toString();
                    ((api.org.xmlpull.v1.XmlPullParserException) arg1).$init(oA1);
                    throw (Throwable) arg1;
                case 9:
                    arg1 = api.androidx.core.content.res.GradientColorInflaterCompat.createFromXmlInner(arg1, oA1, o0, arg3);
                    arg1 = api.androidx.core.content.res.ComplexColorCompat.from$2(arg1);
                    return arg1;
                case 10:
                    arg1 = api.org.xmlpull.v1.XmlPullParserException.$allocate();
                    oA1 = "No start tag found";
                    ((api.org.xmlpull.v1.XmlPullParserException) arg1).$init(oA1);
                    throw (Throwable) arg1;
            }
        }
    }

    /** from(I)Landroidx/core/content/res/ComplexColorCompat; */
    public static Object from(int arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.androidx.core.content.res.ComplexColorCompat.$allocate();
        i1 = 0;
        o1 = null;
        ((api.androidx.core.content.res.ComplexColorCompat) o0).$init(o1, o1, arg1);
        return o0;
    }

    /** from(Landroid/content/res/ColorStateList;)Landroidx/core/content/res/ComplexColorCompat; */
    public static Object from$2(Object arg1) throws Throwable {
        Object o0 = null, o2 = null;
        int i1 = 0, i2 = 0;
        o0 = api.androidx.core.content.res.ComplexColorCompat.$allocate();
        i1 = ((api.android.content.res.ColorStateList) arg1).getDefaultColor();
        i2 = 0;
        o2 = null;
        ((api.androidx.core.content.res.ComplexColorCompat) o0).$init(o2, arg1, i1);
        return o0;
    }

    /** from(Landroid/graphics/Shader;)Landroidx/core/content/res/ComplexColorCompat; */
    public static Object from$3(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0;
        o0 = api.androidx.core.content.res.ComplexColorCompat.$allocate();
        i1 = 0;
        o1 = null;
        i2 = 0;
        o2 = null;
        ((api.androidx.core.content.res.ComplexColorCompat) o0).$init(arg1, o1, i2);
        return o0;
    }

    /** inflate(Landroid/content/res/Resources;ILandroid/content/res/Resources$Theme;)Landroidx/core/content/res/ComplexColorCompat; */
    public static Object inflate(Object arg1, int arg2, Object arg3) throws Throwable {
        Object oA1 = null;
        int iA0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        arg1 = api.androidx.core.content.res.ComplexColorCompat.createFromXml(arg1, arg2, arg3);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    return arg1;
                case 2:
                    arg1 = caughtError;
                    oA1 = "ComplexColorCompat";
                    arg3 = "Failed to inflate ComplexColor.";
                    api.io.sentry.android.core.SentryLogcatAdapter.e(oA1, arg3, arg1);
                    iA0 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** getColor()I */
    public static int getColor(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.core.content.res.ComplexColorCompat) self).mColor;
        return i0;
    }

    /** getShader()Landroid/graphics/Shader; */
    public static Object getShader(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.core.content.res.ComplexColorCompat) self).mShader;
        return o0;
    }

    /** isGradient()Z */
    public static int isGradient(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.core.content.res.ComplexColorCompat) self).mShader;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = 1;
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return i0;
            }
        }
    }

    /** isStateful()Z */
    public static int isStateful(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.core.content.res.ComplexColorCompat) self).mShader;
                    if (o0 != null) { block = 4; continue; }
                case 1:
                    o0 = ((api.androidx.core.content.res.ComplexColorCompat) self).mColorStateList;
                    if (o0 == null) { block = 4; continue; }
                case 2:
                    i0 = ((api.android.content.res.ColorStateList) o0).isStateful();
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    i0 = 1;
                    block = 5; continue;
                case 4:
                    i0 = 0;
                    o0 = null;
                case 5:
                    return i0;
            }
        }
    }

    /** onStateChanged([I)Z */
    public static int onStateChanged(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.core.content.res.ComplexColorCompat) self).isStateful();
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    o0 = ((api.androidx.core.content.res.ComplexColorCompat) self).mColorStateList;
                    i1 = ((api.android.content.res.ColorStateList) o0).getDefaultColor();
                    iA1 = ((api.android.content.res.ColorStateList) o0).getColorForState(arg1, i1);
                    i0 = ((api.androidx.core.content.res.ComplexColorCompat) self).mColor;
                    if (iA1 == i0) { block = 3; continue; }
                case 2:
                    ((api.androidx.core.content.res.ComplexColorCompat) self).mColor = iA1;
                    iA1 = 1;
                    block = 4; continue;
                case 3:
                    iA1 = 0;
                    arg1 = null;
                case 4:
                    return iA1;
            }
        }
    }

    /** setColor(I)V */
    public static void setColor(Object self, int arg1) throws Throwable {
        ((api.androidx.core.content.res.ComplexColorCompat) self).mColor = arg1;
        return;
    }

    /** willDraw()Z */
    public static int willDraw(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.core.content.res.ComplexColorCompat) self).isGradient();
                    if (i0 != 0) { block = 4; continue; }
                case 1:
                    i0 = ((api.androidx.core.content.res.ComplexColorCompat) self).mColor;
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    i0 = 0;
                    o0 = null;
                    block = 5; continue;
                case 4:
                    i0 = 1;
                case 5:
                    return i0;
            }
        }
    }
}
