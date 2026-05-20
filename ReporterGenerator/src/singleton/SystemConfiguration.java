package singleton;

public class SystemConfiguration {

    private static SystemConfiguration inst;

    private String outputDirectory;
    private String defaultFormat;
    private boolean showWatermark;

    private SystemConfiguration() {
    		outputDirectory = "reportes/";
    		defaultFormat = "pdf";
    		showWatermark = true;
    }

    public static SystemConfiguration getInstance() {

        if (inst == null) {
            inst = new SystemConfiguration();
        }

        return inst;
    }

    public String getOutputDirectory() {
        return outputDirectory;
    }

    public String getDefaultFormat() {
        return defaultFormat;
    }

    public boolean isShowWatermark() {
        return showWatermark;
    }
}
