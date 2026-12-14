package com.fasterxml.jackson.databind.jsonFormatVisitors;

/** JsonValueFormatVisitor.java */
public interface JsonValueFormatVisitor {
    void enumTypes(java.util.Set set);

    void format(com.fasterxml.jackson.databind.jsonFormatVisitors.JsonValueFormat jsonValueFormat);
}
