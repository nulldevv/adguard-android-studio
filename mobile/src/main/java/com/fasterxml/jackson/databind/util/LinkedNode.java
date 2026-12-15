package com.fasterxml.jackson.databind.util;

public final class LinkedNode {
    private LinkedNode next;
    private final Object value;

    public LinkedNode(Object value, LinkedNode next) {
        this.value = value;
        this.next = next;
    }

    public static boolean contains(LinkedNode linkedNode, Object value) {
        while (linkedNode != null) {
            if (linkedNode.value() == value) {
                return true;
            }

            linkedNode = linkedNode.next();
        }

        return false;
    }

    public void linkNext(LinkedNode next) {
        if (this.next == null) {
            this.next = next;
        } else {
            throw new IllegalStateException();
        }
    }

    public LinkedNode next() {
        return this.next;
    }

    public Object value() {
        return this.value;
    }
}
