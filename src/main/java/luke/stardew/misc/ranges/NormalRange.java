package luke.stardew.misc.ranges;

import java.util.Random;

public class NormalRange extends Range{
    public static final NormalRange EMPTY = new NormalRange(0, 0);
    public static final NormalRange ONE = new NormalRange(1, 0);

    public NormalRange(int min, int max) {
        super(min, max);
    }

    public int get(Random r) {
        return r.nextInt(Math.max(1, this.max - this.min + 1)) + this.min;
    }
}
