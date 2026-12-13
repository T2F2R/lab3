package org.example;

import java.lang.reflect.Proxy;

public final class LoggingProxy {
    private LoggingProxy() {
    }

    public static <T> T createProxy(T target, Class<T> interfaceType) {
        if (target == null || interfaceType == null) {
            throw new IllegalArgumentException("Target and interface type must not be null");
        }
        if (!interfaceType.isInterface() || !interfaceType.isInstance(target)) {
            throw new IllegalArgumentException("Target must implement the given interface");
        }

        Object proxy = Proxy.newProxyInstance(
                interfaceType.getClassLoader(),
                new Class<?>[] { interfaceType },
                new LoggingInvocationHandler(target));
        return interfaceType.cast(proxy);
    }
}
