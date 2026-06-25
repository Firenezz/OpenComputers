package li.cil.oc;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public final class OpenComputers {
    public static final String ID = "opencomputers";
    public static final String NAME = "OpenComputers";

    private static String version = "dev";

    private OpenComputers() {
    }

    public static Logger log() {
        return LogManager.getLogger(NAME);
    }

    public static String version() {
        return version;
    }

    public static void setVersion(String value) {
        version = value;
    }
}
