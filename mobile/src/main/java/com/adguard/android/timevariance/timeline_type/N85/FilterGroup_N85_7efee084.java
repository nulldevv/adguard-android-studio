package com.adguard.android.timevariance.timeline_type.N85;

public enum FilterGroup_N85_7efee084 implements x5.e {
    Ads(1),
    Privacy(2),
    Social(3),
    Annoyances(4),
    Security(5),
    Language(7),
    Other(6),
    Custom(-1);

    private static final m7.a $ENTRIES = m7.b.a(values());
    private final int code;

    FilterGroup_N85_7efee084(int code) {
        this.code = code;
    }

    public static m7.a getEntries() {
        return $ENTRIES;
    }

    @Override
    public int getCode() {
        return code;
    }

    public final String toJsonString() {
        return name();
    }

    public static final a Companion = new a(null);

    public static final class a {
        public a() {}

        public a(kotlin.jvm.internal.h marker) {
            this();
        }

        public final FilterGroup_N85_7efee084 a(String name) {
            for (FilterGroup_N85_7efee084 group : values()) {
                if (group.name().equals(name)) return group;
            }
            return Other;
        }
    }
}
