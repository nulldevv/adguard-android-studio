package com.adguard.corelibs.proxy;

import android.annotation.SuppressLint;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class CertificateEvent {
    public String domain;
    public long sessionId;
    public Type type;

    public enum Action {
        ADD_EXCEPTION(0),
        IGNORE(1);


        @SuppressLint({"UseSparseArrays"})
        private static Map<Integer, Action> lookup = new HashMap();
        private final int code;

        static {
            for (Action action : values()) {
                lookup.put(Integer.valueOf(action.code), action);
            }
        }

        Action(int i9) {
            this.code = i9;
        }

        public static Action getByCode(int i9) {
            return lookup.get(Integer.valueOf(i9));
        }

        public int getCode() {
            return this.code;
        }
    }

    public enum Type {
        EV_CERT(0),
        UNKNOWN_CA(1);


        @SuppressLint({"UseSparseArrays"})
        private static Map<Integer, Type> lookup = new HashMap();
        private final int code;

        static {
            for (Type type : values()) {
                lookup.put(Integer.valueOf(type.code), type);
            }
        }

        Type(int i9) {
            this.code = i9;
        }

        public static Type getByCode(int i9) {
            return lookup.get(Integer.valueOf(i9));
        }

        public int getCode() {
            return this.code;
        }
    }

    public CertificateEvent(long j9, int i9, String str) {
        this.sessionId = j9;
        this.type = Type.getByCode(i9);
        this.domain = str;
    }
}
