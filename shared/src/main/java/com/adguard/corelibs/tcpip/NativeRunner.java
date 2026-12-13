package com.adguard.corelibs.tcpip;

import java.nio.channels.SelectionKey;
import java.nio.channels.Selector;
import java.nio.channels.spi.AbstractSelectableChannel;
import java.nio.channels.spi.AbstractSelector;
import java.util.Set;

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

        @Override
        public void implCloseSelector() {
            throw new UnsupportedOperationException();
        }

        @Override
        public Set<SelectionKey> keys() {
            throw new UnsupportedOperationException();
        }

        @Override
        public SelectionKey register(AbstractSelectableChannel abstractSelectableChannel, int i, Object obj) {
            throw new UnsupportedOperationException();
        }

        @Override
        public int select(long j) {
            throw new UnsupportedOperationException();
        }

        @Override
        public int selectNow() {
            throw new UnsupportedOperationException();
        }

        @Override
        public Set<SelectionKey> selectedKeys() {
            throw new UnsupportedOperationException();
        }

        @Override
        public Selector wakeup() {
            this.nativeRunnable.handleInterruptedException();
            return this;
        }

        @Override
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
