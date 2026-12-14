package com.fasterxml.jackson.core;

/** Version.java */
public class Version implements Comparable, java.io.Serializable {
    private static final com.fasterxml.jackson.core.Version UNKNOWN_VERSION;
    private static final long serialVersionUID = 1L;
    protected final String _artifactId;
    protected final String _groupId;
    protected final int _majorVersion;
    protected final int _minorVersion;
    protected final int _patchLevel;
    protected final String _snapshotInfo;

    static {
        com.fasterxml.jackson.core.Version version = new com.fasterxml.jackson.core.Version(0, 0, 0, (String) null, (String) null, (String) null);
        UNKNOWN_VERSION = version;
    }

    public Version(int value, int value2, int value3, String text) {
        this(value, value2, value3, text, (String) null, (String) null);
    }

    public Version(int value, int value2, int value3, String text, String text2, String text3) {
        this._majorVersion = value;
        this._minorVersion = value2;
        this._patchLevel = value3;
        this._snapshotInfo = text;
        if (text2 != null) {
            this._groupId = text2;
            if (text3 != null) {
                this._artifactId = text3;
                return;
            }
            this._artifactId = "";
            return;
        }
        this._groupId = "";
        if (text3 != null) {
            this._artifactId = text3;
            return;
        }
        this._artifactId = "";
    }

    public static com.fasterxml.jackson.core.Version unknownVersion() {
        return com.fasterxml.jackson.core.Version.UNKNOWN_VERSION;
    }

    public int compareTo(com.fasterxml.jackson.core.Version version) {
        if (version != this) {
            String text = this._groupId;
            String text2 = version._groupId;
            int value = text.compareTo(text2);
            if (value != 0) {
                return value;
            }
            String text3 = this._artifactId;
            String text4 = version._artifactId;
            int value2 = text3.compareTo(text4);
            if (value2 != 0) {
                return value2;
            }
            int value3 = this._majorVersion;
            int value4 = version._majorVersion;
            int value5 = (value3 - value4);
            if (value5 != 0) {
                return value5;
            }
            int value6 = this._minorVersion;
            int value7 = version._minorVersion;
            int value8 = (value6 - value7);
            if (value8 != 0) {
                return value8;
            }
            int value9 = this._patchLevel;
            int value10 = version._patchLevel;
            return (value9 - value10);
        }
        return 0;
    }

    public int compareTo(Object object) {
        com.fasterxml.jackson.core.Version version = (com.fasterxml.jackson.core.Version) object;
        return this.compareTo(version);
    }

    public boolean equals(Object object) {
        if (object != this) {
            if (object != null) {
                Class type = object.getClass();
                Class type2 = this.getClass();
                if (type == type2) {
                    com.fasterxml.jackson.core.Version version = (com.fasterxml.jackson.core.Version) object;
                    int value = version._majorVersion;
                    int value2 = this._majorVersion;
                    if (value != value2) {
                        return false;
                    }
                    int value3 = version._minorVersion;
                    int value4 = this._minorVersion;
                    if (value3 != value4) {
                        return false;
                    }
                    int value5 = version._patchLevel;
                    int value6 = this._patchLevel;
                    if (value5 != value6) {
                        return false;
                    }
                    String text = version._artifactId;
                    String text2 = this._artifactId;
                    boolean flag = text.equals((Object) text2);
                    if (!flag) {
                        return false;
                    }
                    String text3 = version._groupId;
                    String text4 = this._groupId;
                    boolean flag2 = text3.equals((Object) text4);
                    if (!flag2) {
                        return false;
                    }
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public String getArtifactId() {
        return this._artifactId;
    }

    public String getGroupId() {
        return this._groupId;
    }

    public int getMajorVersion() {
        return this._majorVersion;
    }

    public int getMinorVersion() {
        return this._minorVersion;
    }

    public int getPatchLevel() {
        return this._patchLevel;
    }

    public int hashCode() {
        String text = this._artifactId;
        int value = text.hashCode();
        String text2 = this._groupId;
        int value2 = text2.hashCode();
        int value3 = this._majorVersion;
        int value4 = (value2 + value3);
        int value5 = this._minorVersion;
        int value6 = (value4 - value5);
        int value7 = this._patchLevel;
        int value8 = (value6 + value7);
        return (value ^ value8);
    }

    public boolean isSnapshot() {
        String text = this._snapshotInfo;
        if (text == null) {
            return false;
        }
        int value = text.length();
        if (value <= 0) {
            return false;
        }
        return true;
    }

    public boolean isUknownVersion() {
        return this.isUnknownVersion();
    }

    public boolean isUnknownVersion() {
        com.fasterxml.jackson.core.Version version = com.fasterxml.jackson.core.Version.UNKNOWN_VERSION;
        if (this != version) {
            return false;
        }
        return true;
    }

    public String toFullString() {
        StringBuilder stringBuilder = new StringBuilder();
        String text = this._groupId;
        stringBuilder.append(text);
        stringBuilder.append((char) 47);
        String text2 = this._artifactId;
        stringBuilder.append(text2);
        stringBuilder.append((char) 47);
        String text3 = this.toString();
        stringBuilder.append(text3);
        return stringBuilder.toString();
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        int value = this._majorVersion;
        stringBuilder.append(value);
        stringBuilder.append((char) 46);
        int value2 = this._minorVersion;
        stringBuilder.append(value2);
        stringBuilder.append((char) 46);
        int value3 = this._patchLevel;
        stringBuilder.append(value3);
        boolean flag = this.isSnapshot();
        if (!flag) {
            return stringBuilder.toString();
        }
        stringBuilder.append((char) 45);
        String text = this._snapshotInfo;
        stringBuilder.append(text);
        return stringBuilder.toString();
    }
}
