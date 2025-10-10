package fr.team92.lpm.tp1.src3;

public enum DefaultFilters implements Filter<Object> {
    ALWAYS_TRUE {
        @Override
        public boolean test(Object message) {
            return true;
        }
    },
    ALWAYS_FALSE {
        @Override
        public boolean test(Object message) {
            return false;
        }
    },
    NOT_NULL {
        @Override
        public boolean test(Object message) {
            return message != null;
        }
    },
    STRING_EMPTY {
        @Override
        public boolean test(Object message) {
            return message instanceof String && ((String) message).isEmpty();
        }
    }
}
