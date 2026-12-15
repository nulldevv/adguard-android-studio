package androidx.constraintlayout.core.motion.utils;

/** TypedValues.java */
public interface TypedValues$Custom {
    String[] KEY_WORDS = new String[]{"float", "color", "string", "boolean", "dimension", "refrence"};
    String S_BOOLEAN = "boolean";
    String S_COLOR = "color";
    String S_DIMENSION = "dimension";
    String S_FLOAT = "float";
    String S_INT = "integer";
    String S_REFERENCE = "refrence";
    String S_STRING = "string";
    int TYPE_BOOLEAN = 904;
    int TYPE_COLOR = 902;
    int TYPE_DIMENSION = 905;
    int TYPE_FLOAT = 901;
    int TYPE_INT = 900;
    int TYPE_REFERENCE = 906;
    int TYPE_STRING = 903;

    static int getId(String text) {
        byte octet;
        label47: {
            text.hashCode();
            switch (text.hashCode()) {
                case -1095013018:
                    if (text.equals("dimension")) {
                        octet = 0;
                        break label47;
                    }
                    break;
                case -891985903:
                    if (text.equals("string")) {
                        octet = 1;
                        break label47;
                    }
                    break;
                case -710953590:
                    if (text.equals("refrence")) {
                        octet = 2;
                        break label47;
                    }
                    break;
                case 64711720:
                    if (text.equals("boolean")) {
                        octet = 3;
                        break label47;
                    }
                    break;
                case 94842723:
                    if (text.equals("color")) {
                        octet = 4;
                        break label47;
                    }
                    break;
                case 97526364:
                    if (text.equals("float")) {
                        octet = 5;
                        break label47;
                    }
                    break;
                case 1958052158:
                    if (text.equals("integer")) {
                        octet = 6;
                        break label47;
                    }
            }

            octet = -1;
        }

        switch (octet) {
            case 0:
                return 905;
            case 1:
                return 903;
            case 2:
                return 906;
            case 3:
                return 904;
            case 4:
                return 902;
            case 5:
                return 901;
            case 6:
                return 900;
            default:
                return -1;
        }
    }
}
