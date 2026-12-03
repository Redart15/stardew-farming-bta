package luke.stardew.misc.ranges;

import java.util.Random;

public abstract class Range {
    public final int min;
    public final int max;

    public Range(int min, int max) {
        this.min = min;
        this.max = max;
    }

    public abstract int get(Random r);
}
