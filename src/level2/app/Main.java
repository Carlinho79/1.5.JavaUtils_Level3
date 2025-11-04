package level2.app;

import level2.utils.ConfigurableDirectorySaver;

import java.io.File;

public class Main {
    public static void main(String[] args) {
        String configFilePath = System.getProperty("user.dir")
                + File.separator + "resources" + File.separator + "config.properties";

        ConfigurableDirectorySaver.saveDirectoryTreeFromConfig(configFilePath);
    }
}
