package lowered.com.fasterxml.jackson.databind.node;

/** NodeSerialization.java (com.fasterxml.jackson.databind.node.NodeSerialization) */
public final class NodeSerialization {
    public static final long serialVersionUID = 1L;
    /** [B */
    public byte[] json;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** <init>([B)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.com.fasterxml.jackson.databind.node.NodeSerialization) self).json = arg1;
        return;
    }

    /** from(Ljava/lang/Object;)Lcom/fasterxml/jackson/databind/node/NodeSerialization; */
    public static Object from(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = api.com.fasterxml.jackson.databind.node.NodeSerialization.$allocate();
                        o1 = api.com.fasterxml.jackson.databind.node.InternalNodeMapper.valueToBytes(arg1);
                        ((api.com.fasterxml.jackson.databind.node.NodeSerialization) o0).$init(o1);
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    return o0;
                case 2:
                    o0 = caughtError;
                    o1 = api.java.lang.IllegalArgumentException.$allocate();
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "Failed to JDK serialize `";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    arg1 = ((api.java.lang.Object) arg1).$getClass();
                    arg1 = ((api.java.lang.Class) arg1).getSimpleName();
                    ((api.java.lang.StringBuilder) o2).append(arg1);
                    arg1 = "` value: ";
                    ((api.java.lang.StringBuilder) o2).append(arg1);
                    arg1 = ((api.java.lang.Throwable) o0).getMessage();
                    ((api.java.lang.StringBuilder) o2).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.java.lang.IllegalArgumentException) o1).$init(arg1, o0);
                    throw (Throwable) o1;
            }
        }
    }

    /** readExternal(Ljava/io/ObjectInput;)V */
    public static void readExternal(Object self, Object arg1) throws Throwable {
        Object o1 = null, o2 = null;
        int i0 = 0, i2 = 0;
        i0 = ((api.java.io.DataInput) arg1).readInt();
        o1 = new byte[i0];
        ((api.com.fasterxml.jackson.databind.node.NodeSerialization) self).json = o1;
        i2 = 0;
        o2 = null;
        ((api.java.io.DataInput) arg1).readFully(o1, i2, i0);
        return;
    }

    /** readResolve()Ljava/lang/Object; */
    public static Object readResolve(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = ((api.com.fasterxml.jackson.databind.node.NodeSerialization) self).json;
                        o0 = api.com.fasterxml.jackson.databind.node.InternalNodeMapper.bytesToNode(o0);
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    return o0;
                case 2:
                    o0 = caughtError;
                    o1 = api.java.lang.IllegalArgumentException.$allocate();
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "Failed to JDK deserialize `JsonNode` value: ";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    o3 = ((api.java.lang.Throwable) o0).getMessage();
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    o2 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.java.lang.IllegalArgumentException) o1).$init(o2, o0);
                    throw (Throwable) o1;
            }
        }
    }

    /** writeExternal(Ljava/io/ObjectOutput;)V */
    public static void writeExternal(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.com.fasterxml.jackson.databind.node.NodeSerialization) self).json;
        i0 = java.lang.reflect.Array.getLength(o0);
        ((api.java.io.DataOutput) arg1).writeInt(i0);
        o0 = ((api.com.fasterxml.jackson.databind.node.NodeSerialization) self).json;
        ((api.java.io.ObjectOutput) arg1).write(o0);
        return;
    }
}
