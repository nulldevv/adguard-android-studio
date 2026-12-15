package androidx.appcompat.app;

import android.util.AttributeSet;
import java.lang.ref.WeakReference;
import java.util.ArrayDeque;
import java.util.Deque;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

class LayoutIncludeDetector {
    private final Deque mXmlParserStack = new ArrayDeque();

    public LayoutIncludeDetector() {
    }

    private static boolean isParserOutdated(XmlPullParser xmlPullParser) {
        boolean flag = true;
        boolean flag2 = flag;
        if (xmlPullParser != null) {
            flag2 = flag;

            int eventType;
            try {
                if (xmlPullParser.getEventType() == 3) {
                    return flag2;
                }

                eventType = xmlPullParser.getEventType();
            } catch (XmlPullParserException xmlPullParserException) {
                return flag;
            }

            if (eventType == 1) {
                flag2 = flag;
            } else {
                flag2 = false;
            }
        }

        return flag2;
    }

    private static XmlPullParser popOutdatedAttrHolders(Deque deque) {
        while (!deque.isEmpty()) {
            XmlPullParser xmlPullParser = (XmlPullParser)((WeakReference)deque.peek()).get();
            if (!isParserOutdated(xmlPullParser)) {
                return xmlPullParser;
            }

            deque.pop();
        }

        return null;
    }

    private static boolean shouldInheritContext(XmlPullParser xmlPullParser, XmlPullParser xmlPullParser2) {
        if (xmlPullParser2 != null && xmlPullParser != xmlPullParser2) {
            try {
                if (xmlPullParser2.getEventType() == 2) {
                    return "include".equals(xmlPullParser2.getName());
                }
            } catch (XmlPullParserException xmlPullParserException) {
            }
        }

        return false;
    }

    public boolean detect(AttributeSet attributeSet) {
        if (attributeSet instanceof XmlPullParser) {
            XmlPullParser xmlPullParser = (XmlPullParser)attributeSet;
            if (xmlPullParser.getDepth() == 1) {
                XmlPullParser xmlPullParser2 = popOutdatedAttrHolders(this.mXmlParserStack);
                this.mXmlParserStack.push(new WeakReference(xmlPullParser));
                if (shouldInheritContext(xmlPullParser, xmlPullParser2)) {
                    return true;
                }
            }
        }

        return false;
    }
}
