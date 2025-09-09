package testUtilities;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.apache.logging.log4j.core.LoggerContext;

import java.io.File;

public class LoggerHelper {
    private static boolean root = false;

    public static Logger getLogger(final Class<?> classs) {
        if (root) {
            return LogManager.getLogger(classs);
        }
        LoggerContext context = (LoggerContext) LogManager.getContext(true);
        File file = new File("log4j2.xml");
        context.setConfigLocation(file.toURI());
        root = true;
        return LogManager.getLogger(classs);

    }
}