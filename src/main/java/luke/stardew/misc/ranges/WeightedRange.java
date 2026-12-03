package luke.stardew.misc.ranges;

import java.util.Random;

public class WeightedRange extends Range {
    private final double weights[];
    private double totalWeight = 0;

    public WeightedRange(int min, int max, double ... values) {
        super(min, max);
        this.weights = new double[max - min];
        this.setUp(values);
    }

    private void setUp(double[] values) {
        int len = Math.max(this.max - this.min + 1, 0);
        if(len != values.length){
            throw new IllegalArgumentException(String.format("Array has the incorrect value amount %d instead of %d", values.length, len));
        }
        double sum = 0;
        for(int i = 0; i < this.weights.length; i++){
            double value = values[i];
            this.weights[i] = value + sum;
            sum += value;
        }
        this.totalWeight = sum;
    }

    @Override
    public int get(Random r) {
        double value = r.nextDouble() * this.totalWeight;
        for(int i = 0; i < weights.length; i++){
            double weight = weights[i];
            if(weight >= value){
                return i +  this.min;
            }
        }
        return weights.length;
    }
}
