package cd;

/* loaded from: classes6.dex */
public class jo {
    public static jo d = null;
    public static final int e = 0;
    public static final int f = 1;
    public static final float g = 0.017453292f;
    public static final float h = 9.0E-4f;
    public static final float i = -0.10471976f;
    public static final float j = 0.0334196f;
    public static final float k = 3.49066E-4f;
    public static final float l = 5.236E-6f;
    public static final float m = 0.4092797f;
    public static final long n = 946728000000L;
    public long a;
    public long b;
    public int c;

    public static jo b() {
        if (d == null) {
            d = new jo();
        }
        return d;
    }

    public void a(long j2, double d2, double d3) {
        double d4 = (0.01720197f * ((j2 - n) / 8.64E7f)) + 6.24006f;
        double sin = (Math.sin(d4) * 0.03341960161924362d) + d4 + (Math.sin(2.0f * r4) * 3.4906598739326E-4d) + (Math.sin(r4 * 3.0f) * 5.236000106378924E-6d) + 1.796593063d + 3.141592653589793d;
        double round = Math.round((r3 - 9.0E-4f) - r7) + 9.0E-4f + ((-d3) / 360.0d) + (Math.sin(d4) * 0.0053d) + (Math.sin(2.0d * sin) * (-0.0069d));
        double asin = Math.asin(Math.sin(sin) * Math.sin(0.4092797040939331d));
        double d5 = 0.01745329238474369d * d2;
        double sin2 = (Math.sin(-0.10471975803375244d) - (Math.sin(d5) * Math.sin(asin))) / (Math.cos(d5) * Math.cos(asin));
        if (sin2 >= 1.0d) {
            this.c = 1;
            this.a = -1L;
            this.b = -1L;
        } else {
            if (sin2 <= -1.0d) {
                this.c = 0;
                this.a = -1L;
                this.b = -1L;
                return;
            }
            double acos = (float) (Math.acos(sin2) / 6.283185307179586d);
            this.a = Math.round((round + acos) * 8.64E7d) + n;
            long round2 = Math.round((round - acos) * 8.64E7d) + n;
            this.b = round2;
            if (round2 >= j2 || this.a <= j2) {
                this.c = 1;
            } else {
                this.c = 0;
            }
        }
    }
}
