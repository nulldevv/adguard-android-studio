package p308d3;

import java.util.EnumSet;
import java.util.Iterator;

/* JADX INFO: renamed from: d3.a, reason: use source file name */
/* JADX INFO: compiled from: ResourceType.java */
/* JADX INFO: loaded from: classes2.dex */
public enum ResourceType {
    ANY(0),
    OTHER(1),
    IMAGE(2),
    SCRIPT(4),
    STYLESHEET(8),
    OBJECT(16),
    XML_HTTP_REQUEST(32),
    MEDIA(64),
    FONT(128),
    DOCUMENT(256),
    WEBSOCKET(512),
    PING(1024),
    SUBDOCUMENT(2048);

    private final int flagValue;

    ResourceType(int i10) {
        this.flagValue = i10;
    }

    public static ResourceType fromMask(int i10) {
        if (i10 == 0) {
            return ANY;
        }
        for (ResourceType resourceType : values()) {
            if ((resourceType.flagValue & i10) != 0) {
                return resourceType;
            }
        }
        throw new IllegalArgumentException("fromMask() was given unknown mask " + i10);
    }

    public static int getMask(EnumSet<ResourceType> enumSet) {
        Iterator<ResourceType> it = enumSet.iterator();
        int flagValue = 0;
        while (it.hasNext()) {
            flagValue |= it.next().getFlagValue();
        }
        return flagValue;
    }

    public static EnumSet<ResourceType> toEnumSet(int i10) {
        EnumSet<ResourceType> enumSetNoneOf = EnumSet.noneOf(ResourceType.class);
        for (ResourceType resourceType : values()) {
            int i11 = resourceType.flagValue;
            if (i11 != 0 && (i11 & i10) != 0) {
                enumSetNoneOf.add(resourceType);
            }
        }
        return enumSetNoneOf;
    }

    public int getFlagValue() {
        return this.flagValue;
    }
}
