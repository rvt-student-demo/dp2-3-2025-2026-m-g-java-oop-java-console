public class IOU {
    private double sum;

    public IOU() {
        this.sum = 0;
    }

    public void setSum(String person, double amount) {
        this.sum = amount;
    }

    public double howMuchDoIOweTo(String person) {
        return this.sum;
    }
}