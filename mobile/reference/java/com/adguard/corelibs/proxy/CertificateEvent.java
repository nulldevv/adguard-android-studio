package com.adguard.corelibs.proxy;

import android.annotation.SuppressLint;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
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

        Action(int i10) {
            this.code = i10;
        }

        public static Action getByCode(int i10) {
            return lookup.get(Integer.valueOf(i10));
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

        Type(int i10) {
            this.code = i10;
        }

        public static Type getByCode(int i10) {
            return lookup.get(Integer.valueOf(i10));
        }

        public int getCode() {
            return this.code;
        }
    }

    public CertificateEvent(long j10, int i10, String str) {
        this.sessionId = j10;
        this.type = Type.getByCode(i10);
        this.domain = str;
    }
}
