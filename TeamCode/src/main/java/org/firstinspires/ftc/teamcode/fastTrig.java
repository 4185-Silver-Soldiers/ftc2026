package org.firstinspires.ftc.teamcode;

public class fastTrig {
    static final float halfPi = 1.5707963f;
    static final float pi = 3.1415926f;

    public static float fastSin(float x) {

        if (x > halfPi) {
            x = pi - x;
        } else if (x < -halfPi) {
            x = -pi - x;
        }

        // do a 9th degree odd polynomial aproximation using horners method
        float x2 = x * x;
        return x * (0.9999966f + x2 * (-0.16664824f + x2 * (0.00830629f + x2 * (-0.00018363f + x2 * 0.00000193f))));
    }

    public static float fastCos(float x) {

        // take abs value of x instead of conditionally adding or subtracting x from pi as in sin becasue cosine is an even function
        x = Math.abs(x);

        float sign = 1.0f;
        if (x > halfPi) {
            x = pi - x;
            sign = -1.0f;
        }

        // do an 8th degree even polynomial aproximation using horners method
        float x2 = x * x;
        float cos = 0.99999994f + x2 * (-0.49999905f + x2 * (0.04166358f + x2 * (-0.00138537f + x2 * 0.00002315f)));
        return sign * cos;
    }

    public static float fastArctan(float y, float x) {

        float absX = Math.abs(x);
        float absY = Math.abs(y);

        // Handle (0, 0) safely without dividing by zero
        float max = Math.max(absX, absY);
        if (max == 0.0f) {
            return 0.0f;
        }

        // ratio z is within [0, 1]
        float min = Math.min(absX, absY);
        float z = min / max;

        // do a 9th degree odd polynomial aproximation using horners method
        float z2 = z * z;
        float angle = z * (0.9999955f + z2 * (-0.3332234f + z2 * (0.1986675f + z2 * (-0.1304641f + z2 * 0.0567565f))));

        // Adjust quadrant if |y| > |x|
        if (absY > absX) {
            angle = halfPi - angle;
        }

        // Adjust quadrant for negative x
        if (x < 0.0f) {
            angle = pi - angle;
        }

        // fix sign of y
        return Math.copySign(angle, y);
    }
}
