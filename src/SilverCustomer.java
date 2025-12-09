public class SilverCustomer extends StandardCustomer {

    public SilverCustomer(int id, String name) {
        super(id, name);
    }

    @Override
    public double getPriceForProduct(double fullPrice) {
        if (fullPrice<500) {
            return fullPrice;
        } else {
            return (fullPrice*0.85);
        }
    }
}
