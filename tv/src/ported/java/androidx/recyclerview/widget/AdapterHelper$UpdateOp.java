package androidx.recyclerview.widget;

/** AdapterHelper.java */
class AdapterHelper$UpdateOp {
    static final int ADD = 1;
    static final int MOVE = 8;
    static final int POOL_SIZE = 30;
    static final int REMOVE = 2;
    static final int UPDATE = 4;
    int cmd;
    int itemCount;
    Object payload;
    int positionStart;

    public AdapterHelper$UpdateOp(int value, int value2, int value3, Object object) {
        this.cmd = value;
        this.positionStart = value2;
        this.itemCount = value3;
        this.payload = object;
    }

    public String cmdToString() {
        int value = this.cmd;
        if (value == 1) {
            return "add";
        }
        if (value == 2) {
            return "rm";
        }
        if (value == 4) {
            return "up";
        }
        if (value == 8) {
            return "mv";
        }
        return "??";
    }

    public boolean equals(Object object) {
        if (this != object) {
            if (object == null) {
                return false;
            }
            Class type = this.getClass();
            Class type2 = object.getClass();
            if (type == type2) {
                androidx.recyclerview.widget.AdapterHelper$UpdateOp updateOp = (androidx.recyclerview.widget.AdapterHelper$UpdateOp) object;
                int value = this.cmd;
                int value2 = updateOp.cmd;
                if (value == value2) {
                    if (value != 8) {
                        int value3 = this.itemCount;
                        int value4 = updateOp.itemCount;
                        if (value3 == value4) {
                            int value5 = this.positionStart;
                            int value6 = updateOp.positionStart;
                            if (value5 == value6) {
                                Object object2 = this.payload;
                                if (object2 == null) {
                                    Object object3 = updateOp.payload;
                                    if (object3 == null) {
                                        return true;
                                    }
                                    return false;
                                }
                                Object object4 = updateOp.payload;
                                boolean flag = object2.equals(object4);
                                if (flag) {
                                    return true;
                                }
                                return false;
                            }
                            return false;
                        }
                        return false;
                    }
                    int value7 = this.itemCount;
                    int value8 = this.positionStart;
                    int value9 = (value7 - value8);
                    int value10 = Math.abs(value9);
                    if (value10 != 1) {
                        int value11 = this.itemCount;
                        int value12 = updateOp.itemCount;
                        if (value11 == value12) {
                            int value13 = this.positionStart;
                            int value14 = updateOp.positionStart;
                            if (value13 == value14) {
                                Object object5 = this.payload;
                                if (object5 == null) {
                                    Object object6 = updateOp.payload;
                                    if (object6 == null) {
                                        return true;
                                    }
                                    return false;
                                }
                                Object object7 = updateOp.payload;
                                boolean flag2 = object5.equals(object7);
                                if (flag2) {
                                    return true;
                                }
                                return false;
                            }
                            return false;
                        }
                        return false;
                    }
                    int value15 = this.itemCount;
                    int value16 = updateOp.positionStart;
                    if (value15 != value16) {
                        int value17 = this.itemCount;
                        int value18 = updateOp.itemCount;
                        if (value17 == value18) {
                            int value19 = this.positionStart;
                            int value20 = updateOp.positionStart;
                            if (value19 == value20) {
                                Object object8 = this.payload;
                                if (object8 == null) {
                                    Object object9 = updateOp.payload;
                                    if (object9 == null) {
                                        return true;
                                    }
                                    return false;
                                }
                                Object object10 = updateOp.payload;
                                boolean flag3 = object8.equals(object10);
                                if (flag3) {
                                    return true;
                                }
                                return false;
                            }
                            return false;
                        }
                        return false;
                    }
                    int value21 = this.positionStart;
                    int value22 = updateOp.itemCount;
                    if (value21 != value22) {
                        int value23 = this.itemCount;
                        int value24 = updateOp.itemCount;
                        if (value23 == value24) {
                            int value25 = this.positionStart;
                            int value26 = updateOp.positionStart;
                            if (value25 == value26) {
                                Object object11 = this.payload;
                                if (object11 == null) {
                                    Object object12 = updateOp.payload;
                                    if (object12 == null) {
                                        return true;
                                    }
                                    return false;
                                }
                                Object object13 = updateOp.payload;
                                boolean flag4 = object11.equals(object13);
                                if (flag4) {
                                    return true;
                                }
                                return false;
                            }
                            return false;
                        }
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

    public int hashCode() {
        int value = this.cmd;
        int value2 = (value * 31);
        int value3 = this.positionStart;
        int value4 = (value2 + value3);
        int value5 = (value4 * 31);
        int value6 = this.itemCount;
        return (value5 + value6);
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        int value = System.identityHashCode((Object) this);
        String text = Integer.toHexString(value);
        stringBuilder.append(text);
        stringBuilder.append("[");
        String text2 = this.cmdToString();
        stringBuilder.append(text2);
        stringBuilder.append(",s:");
        int value2 = this.positionStart;
        stringBuilder.append(value2);
        stringBuilder.append("c:");
        int value3 = this.itemCount;
        stringBuilder.append(value3);
        stringBuilder.append(",p:");
        Object object = this.payload;
        stringBuilder.append(object);
        stringBuilder.append("]");
        return stringBuilder.toString();
    }
}
