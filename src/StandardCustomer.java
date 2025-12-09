public class StandardCustomer implements ICustomer{

    //state
    protected int Id;
    protected String Name;

    public StandardCustomer(int id,String name) {
        this.Id = id;
        this.Name = name;
    }

    @Override
    public String getCustomerName() {
        return this.Name;
    }

    @Override
    public double getPriceForProduct(double fullPrice) {
        return fullPrice;
    }
}
