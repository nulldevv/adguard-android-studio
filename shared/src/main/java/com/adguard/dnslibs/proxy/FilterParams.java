package com.adguard.dnslibs.proxy;

import java.util.Objects;

public class FilterParams {
    private String data;
    private int id;
    private boolean inMemory;

    public FilterParams() {
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        FilterParams filterParams = (FilterParams) obj;
        return this.id == filterParams.id && this.inMemory == filterParams.inMemory && Objects.equals(this.data, filterParams.data);
    }

    public String getData() {
        return this.data;
    }

    public int getId() {
        return this.id;
    }

    public int hashCode() {
        return Objects.hash(Integer.valueOf(this.id), this.data, Boolean.valueOf(this.inMemory));
    }

    public boolean isInMemory() {
        return this.inMemory;
    }

    public void setData(String data) {
        this.data = data;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setInMemory(boolean inMemory) {
        this.inMemory = inMemory;
    }

    public FilterParams(int id, String data, boolean inMemory) {
        this.id = id;
        this.data = data;
        this.inMemory = inMemory;
    }
}
