package com.google.android.material.color;

import android.system.Os;
import java.io.FileDescriptor;

/** R8$$SyntheticClass */
public final class a {
    private a() {}

    public static FileDescriptor a(String text, int number) throws android.system.ErrnoException {
        return Os.memfd_create(text, number);
    }
}
