package androidx.profileinstaller;

/** DexProfileData.java */
class DexProfileData {
    final String apkName;
    int classSetSize;
    int[] classes;
    final long dexChecksum;
    final String dexName;
    final int hotMethodRegionSize;
    long mTypeIdCount;
    final java.util.TreeMap methods;
    final int numMethodIds;

    public DexProfileData(String text, String text2, long value, long value2, int value3, int value4, int value5, int[] array, java.util.TreeMap treeMap) {
        this.apkName = text;
        this.dexName = text2;
        this.dexChecksum = value;
        this.mTypeIdCount = value2;
        this.classSetSize = value3;
        this.hotMethodRegionSize = value4;
        this.numMethodIds = value5;
        this.classes = array;
        this.methods = treeMap;
    }
}
