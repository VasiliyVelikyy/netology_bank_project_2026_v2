package org.example.util;

import org.hibernate.resource.jdbc.spi.StatementInspector;
import org.springframework.stereotype.Component;

@Component
public class SqlStackTraceInspector implements StatementInspector {
    @Override
    public String inspect(String sql) {
        if (sql.trim().toLowerCase().startsWith("select")) {
            StackTraceElement[] stack = Thread.currentThread().getStackTrace();
            for (var elem : stack) {
                String className = elem.getClassName();
                if (className.startsWith("org.example")) {
                    System.out.println("Sql from " + className + " . " + elem.getMethodName() + " : " + elem.getLineNumber());
                }
            }
        }

        return sql;
    }
}
