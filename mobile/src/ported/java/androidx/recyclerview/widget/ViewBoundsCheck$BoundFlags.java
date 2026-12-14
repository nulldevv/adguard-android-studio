package androidx.recyclerview.widget;

/** ViewBoundsCheck.java */
class ViewBoundsCheck$BoundFlags {
    int mBoundFlags;
    int mChildEnd;
    int mChildStart;
    int mRvEnd;
    int mRvStart;

    public ViewBoundsCheck$BoundFlags() {
        this.mBoundFlags = 0;
    }

    public void addFlags(int value) {
        int value2 = this.mBoundFlags;
        int value3 = (value | value2);
        this.mBoundFlags = value3;
    }

    public boolean boundsMatch() {
        int value = this.mBoundFlags;
        int value2 = (value & 7);
        if (value2 == 0) {
            int value3 = this.mBoundFlags;
            int value4 = (value3 & 112);
            if (value4 == 0) {
                int value5 = this.mBoundFlags;
                int value6 = (value5 & 1792);
                if (value6 == 0) {
                    int value7 = this.mBoundFlags;
                    int value8 = (value7 & 28672);
                    if (value8 == 0) {
                        return true;
                    }
                    int value9 = this.mChildEnd;
                    int value10 = this.mRvEnd;
                    int value11 = this.compare(value9, value10);
                    int value12 = (value11 << 12);
                    int value13 = (value7 & value12);
                    if (value13 != 0) {
                        return true;
                    }
                    return false;
                }
                int value14 = this.mChildEnd;
                int value15 = this.mRvStart;
                int value16 = this.compare(value14, value15);
                int value17 = (value16 << 8);
                int value18 = (value5 & value17);
                if (value18 != 0) {
                    int value19 = this.mBoundFlags;
                    int value20 = (value19 & 28672);
                    if (value20 == 0) {
                        return true;
                    }
                    int value21 = this.mChildEnd;
                    int value22 = this.mRvEnd;
                    int value23 = this.compare(value21, value22);
                    int value24 = (value23 << 12);
                    int value25 = (value19 & value24);
                    if (value25 != 0) {
                        return true;
                    }
                    return false;
                }
                return false;
            }
            int value26 = this.mChildStart;
            int value27 = this.mRvEnd;
            int value28 = this.compare(value26, value27);
            int value29 = (value28 << 4);
            int value30 = (value3 & value29);
            if (value30 != 0) {
                int value31 = this.mBoundFlags;
                int value32 = (value31 & 1792);
                if (value32 == 0) {
                    int value33 = this.mBoundFlags;
                    int value34 = (value33 & 28672);
                    if (value34 == 0) {
                        return true;
                    }
                    int value35 = this.mChildEnd;
                    int value36 = this.mRvEnd;
                    int value37 = this.compare(value35, value36);
                    int value38 = (value37 << 12);
                    int value39 = (value33 & value38);
                    if (value39 != 0) {
                        return true;
                    }
                    return false;
                }
                int value40 = this.mChildEnd;
                int value41 = this.mRvStart;
                int value42 = this.compare(value40, value41);
                int value43 = (value42 << 8);
                int value44 = (value31 & value43);
                if (value44 != 0) {
                    int value45 = this.mBoundFlags;
                    int value46 = (value45 & 28672);
                    if (value46 == 0) {
                        return true;
                    }
                    int value47 = this.mChildEnd;
                    int value48 = this.mRvEnd;
                    int value49 = this.compare(value47, value48);
                    int value50 = (value49 << 12);
                    int value51 = (value45 & value50);
                    if (value51 != 0) {
                        return true;
                    }
                    return false;
                }
                return false;
            }
            return false;
        }
        int value52 = this.mChildStart;
        int value53 = this.mRvStart;
        int value54 = this.compare(value52, value53);
        int value55 = (value & value54);
        if (value55 != 0) {
            int value56 = this.mBoundFlags;
            int value57 = (value56 & 112);
            if (value57 == 0) {
                int value58 = this.mBoundFlags;
                int value59 = (value58 & 1792);
                if (value59 == 0) {
                    int value60 = this.mBoundFlags;
                    int value61 = (value60 & 28672);
                    if (value61 == 0) {
                        return true;
                    }
                    int value62 = this.mChildEnd;
                    int value63 = this.mRvEnd;
                    int value64 = this.compare(value62, value63);
                    int value65 = (value64 << 12);
                    int value66 = (value60 & value65);
                    if (value66 != 0) {
                        return true;
                    }
                    return false;
                }
                int value67 = this.mChildEnd;
                int value68 = this.mRvStart;
                int value69 = this.compare(value67, value68);
                int value70 = (value69 << 8);
                int value71 = (value58 & value70);
                if (value71 != 0) {
                    int value72 = this.mBoundFlags;
                    int value73 = (value72 & 28672);
                    if (value73 == 0) {
                        return true;
                    }
                    int value74 = this.mChildEnd;
                    int value75 = this.mRvEnd;
                    int value76 = this.compare(value74, value75);
                    int value77 = (value76 << 12);
                    int value78 = (value72 & value77);
                    if (value78 != 0) {
                        return true;
                    }
                    return false;
                }
                return false;
            }
            int value79 = this.mChildStart;
            int value80 = this.mRvEnd;
            int value81 = this.compare(value79, value80);
            int value82 = (value81 << 4);
            int value83 = (value56 & value82);
            if (value83 != 0) {
                int value84 = this.mBoundFlags;
                int value85 = (value84 & 1792);
                if (value85 == 0) {
                    int value86 = this.mBoundFlags;
                    int value87 = (value86 & 28672);
                    if (value87 == 0) {
                        return true;
                    }
                    int value88 = this.mChildEnd;
                    int value89 = this.mRvEnd;
                    int value90 = this.compare(value88, value89);
                    int value91 = (value90 << 12);
                    int value92 = (value86 & value91);
                    if (value92 != 0) {
                        return true;
                    }
                    return false;
                }
                int value93 = this.mChildEnd;
                int value94 = this.mRvStart;
                int value95 = this.compare(value93, value94);
                int value96 = (value95 << 8);
                int value97 = (value84 & value96);
                if (value97 != 0) {
                    int value98 = this.mBoundFlags;
                    int value99 = (value98 & 28672);
                    if (value99 == 0) {
                        return true;
                    }
                    int value100 = this.mChildEnd;
                    int value101 = this.mRvEnd;
                    int value102 = this.compare(value100, value101);
                    int value103 = (value102 << 12);
                    int value104 = (value98 & value103);
                    if (value104 != 0) {
                        return true;
                    }
                    return false;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    public int compare(int value, int value2) {
        if (value <= value2) {
            if (value != value2) {
                return 4;
            }
            return 2;
        }
        return 1;
    }

    public void resetFlags() {
        this.mBoundFlags = 0;
    }

    public void setBounds(int value, int value2, int value3, int value4) {
        this.mRvStart = value;
        this.mRvEnd = value2;
        this.mChildStart = value3;
        this.mChildEnd = value4;
    }
}
