package ch.qos.logback.core.joran.spi;

import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

public class DefaultNestedComponentRegistry {
    Map defaultComponentMap = new HashMap();

    private Class oneShotFind(Class type, String text) {
        HostClassAndPropertyDouble hostClassAndPropertyDouble = new HostClassAndPropertyDouble(type, text);
        return (Class)this.defaultComponentMap.get(hostClassAndPropertyDouble);
    }

    public void add(Class type, String text, Class type2) {
        HostClassAndPropertyDouble hostClassAndPropertyDouble = new HostClassAndPropertyDouble(type, text.toLowerCase(Locale.US));
        this.defaultComponentMap.put(hostClassAndPropertyDouble, type2);
    }

    public Class findDefaultComponentType(Class superclass, String text) {
        text = text.toLowerCase(Locale.US);

        while (superclass != null) {
            Class type = this.oneShotFind(superclass, text);
            if (type != null) {
                return type;
            }

            superclass = superclass.getSuperclass();
        }

        return null;
    }
}
