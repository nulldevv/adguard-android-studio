package com.fasterxml.jackson.module.paramnames;

import com.fasterxml.jackson.annotation.JsonCreator$Mode;
import com.fasterxml.jackson.databind.Module$SetupContext;
import com.fasterxml.jackson.databind.module.SimpleModule;

public class ParameterNamesModule extends SimpleModule {
    private static final long serialVersionUID = 1L;
    private final JsonCreator$Mode creatorBinding;

    public ParameterNamesModule() {
        super(PackageVersion.VERSION);
        this.creatorBinding = null;
    }

    public ParameterNamesModule(JsonCreator$Mode creatorBinding) {
        super(PackageVersion.VERSION);
        this.creatorBinding = creatorBinding;
    }

    public boolean equals(Object value) {
        boolean flag = this == value;

        return flag;
    }

    public int hashCode() {
        return this.getClass().hashCode();
    }

    public void setupModule(Module$SetupContext setupContext) {
        super.setupModule(setupContext);
        setupContext.insertAnnotationIntrospector(new ParameterNamesAnnotationIntrospector(this.creatorBinding, new ParameterExtractor()));
    }
}
