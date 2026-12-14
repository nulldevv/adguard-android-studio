package com.fasterxml.jackson.databind;

/** Module.java */
public abstract class Module implements com.fasterxml.jackson.core.Versioned {
    public Module() {}

    public Iterable getDependencies() {
        java.util.List list = java.util.Collections.emptyList();
        return list;
    }

    public abstract String getModuleName();

    public Object getTypeId() {
        Class type = this.getClass();
        String text = type.getName();
        return text;
    }

    public abstract void setupModule(com.fasterxml.jackson.databind.Module$SetupContext setupContext);

    public abstract com.fasterxml.jackson.core.Version version();
}
