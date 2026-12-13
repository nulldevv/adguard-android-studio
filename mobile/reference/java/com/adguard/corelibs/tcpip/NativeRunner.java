package com.adguard.corelibs.tcpip;

import java.nio.channels.SelectionKey;
import java.nio.channels.Selector;
import java.nio.channels.spi.AbstractSelectableChannel;
import java.nio.channels.spi.AbstractSelector;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
class NativeRunner {

    public interface NativeRunnable {
        void handleInterruptedException();

        void runNative();
    }

    public static class RunningSelector extends AbstractSelector {
        private NativeRunnable nativeRunnable;

        public RunningSelector(NativeRunnable nativeRunnable) {
            super(null);
            this.nativeRunnable = nativeRunnable;
        }

        @Override // java.nio.channels.spi.AbstractSelector
        public void implCloseSelector() {
            throw new UnsupportedOperationException();
        }

        @Override // java.nio.channels.Selector
        public Set<SelectionKey> keys() {
            throw new UnsupportedOperationException();
        }

        @Override // java.nio.channels.spi.AbstractSelector
        public SelectionKey register(AbstractSelectableChannel abstractSelectableChannel, int i10, Object obj) {
            throw new UnsupportedOperationException();
        }

        @Override // java.nio.channels.Selector
        public int select(long j10) {
            throw new UnsupportedOperationException();
        }

        @Override // java.nio.channels.Selector
        public int selectNow() {
            throw new UnsupportedOperationException();
        }

        @Override // java.nio.channels.Selector
        public Set<SelectionKey> selectedKeys() {
            throw new UnsupportedOperationException();
        }

        @Override // java.nio.channels.Selector
        public Selector wakeup() {
            this.nativeRunnable.handleInterruptedException();
            return this;
        }

        @Override // java.nio.channels.Selector
        public int select() {
            begin();
            try {
                this.nativeRunnable.runNative();
                return 0;
            } finally {
                end();
            }
        }
    }

    public static void run(NativeRunnable nativeRunnable) {
        new RunningSelector(nativeRunnable).select();
    }
}
