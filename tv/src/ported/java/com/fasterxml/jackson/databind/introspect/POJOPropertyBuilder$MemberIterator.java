package com.fasterxml.jackson.databind.introspect;

/** POJOPropertyBuilder.java */
public class POJOPropertyBuilder$MemberIterator implements java.util.Iterator {
    private com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder$Linked next;

    public POJOPropertyBuilder$MemberIterator(com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder$Linked linked) {
        this.next = linked;
    }

    public boolean hasNext() {
        com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder$Linked linked = this.next;
        if (linked == null) {
            return false;
        }
        return true;
    }

    public com.fasterxml.jackson.databind.introspect.AnnotatedMember nextTyped() {
        com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder$Linked linked = this.next;
        if (linked == null) {
            java.util.NoSuchElementException noSuchElementException = new java.util.NoSuchElementException();
            throw noSuchElementException;
        }
        Object object = linked.value;
        com.fasterxml.jackson.databind.introspect.AnnotatedMember annotatedMember = (com.fasterxml.jackson.databind.introspect.AnnotatedMember) object;
        com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder$Linked linked2 = linked.next;
        this.next = linked2;
        return annotatedMember;
    }

    public Object next() {
        com.fasterxml.jackson.databind.introspect.AnnotatedMember annotatedMember = this.nextTyped();
        return annotatedMember;
    }

    public void remove() {
        UnsupportedOperationException unsupportedOperationException = new UnsupportedOperationException();
        throw unsupportedOperationException;
    }
}
