package util;

import java.awt.Color;

public final class Theme {
    public static boolean dark = true;

    public static final Color BLUE = new Color(37, 99, 235);
    public static final Color BLUE_HOVER = new Color(59, 130, 246);

    public static Color background() {
        return dark ? new Color(10, 15, 25) : new Color(239, 246, 255);
    }

    public static Color background2() {
        return dark ? new Color(15, 23, 42) : new Color(219, 234, 254);
    }

    public static Color card() {
        return dark ? new Color(20, 28, 43, 235) : new Color(255, 255, 255, 235);
    }

    public static Color input() {
        return dark ? new Color(15, 23, 42) : new Color(248, 250, 252);
    }

    public static Color text() {
        return dark ? new Color(241, 245, 249) : new Color(15, 23, 42);
    }

    public static Color muted() {
        return dark ? new Color(148, 163, 184) : new Color(71, 85, 105);
    }

    public static Color line() {
        return dark ? new Color(100, 116, 139, 100) : new Color(100, 116, 139, 80);
    }

    private Theme() {
    }
}
