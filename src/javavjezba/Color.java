package javavjezba;

public class Color{
    private final int Red;
    private final int Green;
    private final int Blue;
    public Color(int Red, int Green, int Blue) {
        this.Red = Red;
        this.Green = Green;
        this.Blue = Blue;
    }

    public int getRGB(){
        return (Red << 16) | (Green << 8) | Blue;
    }
    public int getRed() {
        return Red;
    }
    public int getGreen() {
        return Green;
    }
    public int getBlue() {
        return Blue;
    }


    public static Color decode(String hex){
        hex = hex.replace("0x", "");
        if(hex.length() != 6){
            throw new IllegalArgumentException("Hexadecimal format error! It must be 6 characters long!");
        }
        int red = Integer.parseInt(hex.substring(0, 2), 16);
        int green = Integer.parseInt(hex.substring(2, 4), 16);
        int blue = Integer.parseInt(hex.substring(4, 6), 16);

        return new Color(red, green, blue);

    }

    public static void RGBtoHSB(int R, int G, int B, float[] arr){

        double r = R/255f;
        double g = G/255f;
        double b = B/255f;

        double max = Math.max(r, Math.max(g, b));
        double min = Math.min(r, Math.min(g, b));
        double delta = max - min;
        double h;
        if (delta == 0) {
            h = 0;
        } else if (max == r) {
            h = 60 * (((g - b) / delta) % 6);
        } else if (max == g) {
            h = 60 * (((b - r) / delta) + 2);
        } else {
            h = 60 * (((r - g) / delta) + 4);
        }
        if (h < 0) h += 360;

        double s = (max == 0) ? 0 : (delta / max);
        double v = max;
        arr[0] = (float) h/360;
        arr[1] = (float) s;
        arr[2] = (float) v;

    }

    public static void rgbToHsl(int r, int g, int b, float[] arr) {
        float rf = r / 255f;
        float gf = g / 255f;
        float bf = b / 255f;

        float max = Math.max(rf, Math.max(gf, bf));
        float min = Math.min(rf, Math.min(gf, bf));
        float delta = max - min;

        float h = 0f, s, l;
        l = (max + min) / 2f;

        if (delta == 0f) {
            h = 0f;
            s = 0f;
        } else {
            if (max == rf)
                h = ((gf - bf) / delta) % 6f;
            else if (max == gf)
                h = ((bf - rf) / delta) + 2f;
            else
                h = ((rf - gf) / delta) + 4f;

            h *= 60f;
            if (h < 0) h += 360f;
            h /= 360f; // normalize hue to [0,1]

            s = delta / (1f - Math.abs(2f * l - 1f));
        }

        arr[0] = (float) h;
        arr[1] = (float) s;
        arr[2] = (float) l;

    }



    public static float[] rgbToCMYK(int r, int g, int b) {
        float rf = r / 255f;
        float gf = g / 255f;
        float bf = b / 255f;

        float k = 1f - Math.max(rf, Math.max(gf, bf));

        float c, m, y;
        if (k >= 1f) {
            c = 0f;
            m = 0f;
            y = 0f;
        } else {
            c = (1f - rf - k) / (1f - k);
            m = (1f - gf - k) / (1f - k);
            y = (1f - bf - k) / (1f - k);
        }

        return new float[]{c, m, y, k};
    }
}
