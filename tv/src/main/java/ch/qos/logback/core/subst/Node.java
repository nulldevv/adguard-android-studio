package ch.qos.logback.core.subst;

import ch.qos.logback.core.subst.Node$1;
import ch.qos.logback.core.subst.Node$Type;
import java.io.PrintStream;

public class Node {
    Object defaultPart;
    Node next;
    Object payload;
    Node$Type type;

    public Node(Node$Type node$Type, Object object) {
        this.type = node$Type;
        this.payload = object;
    }

    public Node(Node$Type node$Type, Object object, Object object2) {
        this.type = node$Type;
        this.payload = object;
        this.defaultPart = object2;
    }

    public void append(Node node) {
        if (node == null) {
            return;
        }
        Node node2 = this;
        while (true) {
            Node node3;
            if ((node3 = node2.next) == null) {
                node2.next = node;
                return;
            }
            node2 = node3;
        }
    }

    public void dump() {
        PrintStream printStream = System.out;
        printStream.print(this.toString());
        printStream.print(" -> ");
        Node node = this.next;
        if (node != null) {
            node.dump();
        } else {
            printStream.print(" null");
        }
    }

    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (object != null && this.getClass() == object.getClass()) {
            object = (Node)object;
            if (this.type != ((Node)object).type) {
                return false;
            }
            Object object2 = this.payload;
            if (object2 != null ? !object2.equals(((Node)object).payload) : ((Node)object).payload != null) {
                return false;
            }
            object2 = this.defaultPart;
            if (object2 != null ? !object2.equals(((Node)object).defaultPart) : ((Node)object).defaultPart != null) {
                return false;
            }
            object2 = this.next;
            object = ((Node)object).next;
            return !(object2 != null ? !((Node)object2).equals(object) : object != null);
        }
        return false;
    }

    public int hashCode() {
        Object object = this.type;
        int n2 = 0;
        int n3 = object != null ? object.hashCode() : 0;
        object = this.payload;
        int n4 = object != null ? object.hashCode() : 0;
        object = this.defaultPart;
        int n5 = object != null ? object.hashCode() : 0;
        object = this.next;
        if (object != null) {
            n2 = ((Node)object).hashCode();
        }
        return ((n3 * 31 + n4) * 31 + n5) * 31 + n2;
    }

    public void recursive(Node node, StringBuilder stringBuilder) {
        while (node != null) {
            stringBuilder.append(node.toString());
            stringBuilder.append(" --> ");
            node = node.next;
        }
        stringBuilder.append("null ");
    }

    public void setNext(Node node) {
        this.next = node;
    }

    public String toString() {
        int n2 = Node$1.$SwitchMap$ch$qos$logback$core$subst$Node$Type[this.type.ordinal()];
        if (n2 != 1) {
            if (n2 != 2) {
                return null;
            }
            Object object = new StringBuilder();
            StringBuilder stringBuilder = new StringBuilder();
            Object object2 = this.defaultPart;
            if (object2 != null) {
                this.recursive((Node)object2, stringBuilder);
            }
            this.recursive((Node)this.payload, (StringBuilder)object);
            object2 = new StringBuilder();
            ((StringBuilder)object2).append("Node{type=");
            ((StringBuilder)object2).append((Object)this.type);
            ((StringBuilder)object2).append(", payload='");
            ((StringBuilder)object2).append(((StringBuilder)object).toString());
            ((StringBuilder)object2).append("'");
            object = object2 = ((StringBuilder)object2).toString();
            if (this.defaultPart != null) {
                object = new StringBuilder();
                ((StringBuilder)object).append((String)object2);
                ((StringBuilder)object).append(", defaultPart=");
                ((StringBuilder)object).append(stringBuilder.toString());
                object = ((StringBuilder)object).toString();
            }
            object2 = new StringBuilder();
            ((StringBuilder)object2).append((String)object);
            ((StringBuilder)object2).append('}');
            return ((StringBuilder)object2).toString();
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Node{type=");
        stringBuilder.append((Object)this.type);
        stringBuilder.append(", payload='");
        stringBuilder.append(this.payload);
        stringBuilder.append("'}");
        return stringBuilder.toString();
    }
}
