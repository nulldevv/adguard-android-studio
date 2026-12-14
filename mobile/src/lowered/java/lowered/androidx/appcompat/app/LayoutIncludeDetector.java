package lowered.androidx.appcompat.app;

/** androidx.appcompat.app.LayoutIncludeDetector */
public final class LayoutIncludeDetector {
    /** Ljava/util/Deque; */
    public Object mXmlParserStack;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        ((api.java.lang.Object) self).$init();
        o0 = api.java.util.ArrayDeque.$allocate();
        ((api.java.util.ArrayDeque) o0).$init();
        ((api.androidx.appcompat.app.LayoutIncludeDetector) self).mXmlParserStack = o0;
        return;
    }

    /** isParserOutdated(Lorg/xmlpull/v1/XmlPullParser;)Z */
    public static int isParserOutdated(Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    if (arg1 == null) { block = 6; continue; }
                case 1:
                    try {
                        i1 = ((api.org.xmlpull.v1.XmlPullParser) arg1).getEventType();
                        i2 = 3;
                        if (i1 == i2) { block = 6; continue; }
                    } catch (caught.api.org.xmlpull.v1.XmlPullParserException error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 2:
                    try {
                        iA0 = ((api.org.xmlpull.v1.XmlPullParser) arg1).getEventType();
                    } catch (caught.api.org.xmlpull.v1.XmlPullParserException error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 3:
                    if (iA0 != i0) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    i0 = 0;
                    o0 = null;
                case 6:
                    return i0;
            }
        }
    }

    /** popOutdatedAttrHolders(Ljava/util/Deque;)Lorg/xmlpull/v1/XmlPullParser; */
    public static Object popOutdatedAttrHolders(Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.util.Collection) arg1).isEmpty();
                    if (i0 != 0) { block = 4; continue; }
                case 1:
                    o0 = ((api.java.util.Deque) arg1).peek();
                    o0 = bridge.Runtime.cast(o0, api.java.lang.ref.WeakReference.class);
                    o0 = ((api.java.lang.ref.Reference) o0).get();
                    o0 = bridge.Runtime.cast(o0, api.org.xmlpull.v1.XmlPullParser.class);
                    i1 = api.androidx.appcompat.app.LayoutIncludeDetector.isParserOutdated(o0);
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    ((api.java.util.Deque) arg1).pop();
                    block = 0; continue;
                case 3:
                    return o0;
                case 4:
                    iA0 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** shouldInheritContext(Lorg/xmlpull/v1/XmlPullParser;Lorg/xmlpull/v1/XmlPullParser;)Z */
    public static int shouldInheritContext(Object arg1, Object arg2) throws Throwable {
        int i0 = 0, iA0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 == null) { block = 5; continue; }
                case 1:
                    if (arg1 == arg2) { block = 5; continue; }
                case 2:
                    try {
                        iA0 = ((api.org.xmlpull.v1.XmlPullParser) arg2).getEventType();
                        i0 = 2;
                        if (iA0 != i0) { block = 5; continue; }
                    } catch (caught.api.org.xmlpull.v1.XmlPullParserException error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 3:
                    try {
                        arg1 = "include";
                        arg2 = ((api.org.xmlpull.v1.XmlPullParser) arg2).getName();
                        iA0 = ((api.java.lang.String) arg1).$equals(arg2);
                    } catch (caught.api.org.xmlpull.v1.XmlPullParserException error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    return iA0;
                case 5:
                    iA0 = 0;
                    arg1 = null;
                    return iA0;
            }
        }
    }

    /** detect(Landroid/util/AttributeSet;)Z */
    public static int detect(Object self, Object arg1) throws Throwable {
        Object o0 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.org.xmlpull.v1.XmlPullParser ? 1 : 0);
                    if (i0 == 0) { block = 4; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.org.xmlpull.v1.XmlPullParser.class);
                    i0 = ((api.org.xmlpull.v1.XmlPullParser) arg1).getDepth();
                    i1 = 1;
                    if (i0 != i1) { block = 4; continue; }
                case 2:
                    o0 = ((api.androidx.appcompat.app.LayoutIncludeDetector) self).mXmlParserStack;
                    o0 = api.androidx.appcompat.app.LayoutIncludeDetector.popOutdatedAttrHolders(o0);
                    o2 = ((api.androidx.appcompat.app.LayoutIncludeDetector) self).mXmlParserStack;
                    o3 = api.java.lang.ref.WeakReference.$allocate();
                    ((api.java.lang.ref.WeakReference) o3).$init(arg1);
                    ((api.java.util.Deque) o2).push(o3);
                    iA1 = api.androidx.appcompat.app.LayoutIncludeDetector.shouldInheritContext(arg1, o0);
                    if (iA1 == 0) { block = 4; continue; }
                case 3:
                    return i1;
                case 4:
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
            }
        }
    }
}
