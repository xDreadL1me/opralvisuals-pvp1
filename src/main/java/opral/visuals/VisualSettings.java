package opral.visuals;

public final class VisualSettings {
    private VisualSettings() {}

    public static boolean customHud = true;
    public static boolean customCrosshair = true;

    public static int accentColor = 0xFF8B5CF6;
    public static int backgroundColor = 0xDD0D0D14;
    public static int textColor = 0xFFFFFFFF;

    public static float hudAlpha = 1.0f;
    public static float hudScale = 1.0f;

    public static int hudX = 8;
    public static int hudY = 8;

    public static int crosshairSize = 5;
    public static int crosshairGap = 3;
    public static int crosshairThickness = 2;

    public static void reset() {
        customHud = true;
        customCrosshair = true;
        accentColor = 0xFF8B5CF6;
        backgroundColor = 0xDD0D0D14;
        textColor = 0xFFFFFFFF;
        hudAlpha = 1.0f;
        hudScale = 1.0f;
        hudX = 8;
        hudY = 8;
        crosshairSize = 5;
        crosshairGap = 3;
        crosshairThickness = 2;
    }
}
