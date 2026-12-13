package org.example;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Arrays;

public class LoggingInvocationHandler implements InvocationHandler {
    private final Object target;

    public LoggingInvocationHandler(Object target) {
        if (target == null) {
            throw new IllegalArgumentException("Target must not be null");
        }
        this.target = target;
    }

    @Override
    public Object invoke(Object proxy, Method method, Object[] args) throws Throwable {
        Method targetMethod = target.getClass().getMethod(
                method.getName(), method.getParameterTypes());

        if (targetMethod.isAnnotationPresent(Log.class)) {
            System.out.println("executed method: " + targetMethod.getName()
                    + ", param: " + Arrays.toString(args));
        }

        try {
            return targetMethod.invoke(target, args);
        } catch (InvocationTargetException exception) {
            throw exception.getCause();
        }
    }
}
