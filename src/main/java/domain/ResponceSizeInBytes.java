package domain;




public class ResponceSizeInBytes {
    private int average;
    private int max;
    private int p95;

    public ResponceSizeInBytes(int average, int max, int p95) {
        this.average = average;
        this.max = max;
        this.p95 = p95;
    }

    public int getAverage() {
        return average;
    }

    public void setAverage(int average) {
        this.average = average;
    }

    public int getMax() {
        return max;
    }

    public void setMax(int max) {
        this.max = max;
    }

    public int getP95() {
        return p95;
    }

    public void setP95(int p95) {
        this.p95 = p95;
    }

    @Override
    public String toString() {
        return "ResponceSizeInBytes{" +
            "average=" + average +
            ", max=" + max +
            ", p95=" + p95 +
            '}';
    }
}
