// ===================== Bad Example =======================
class DiscountService {

    public double applyDiscount(String type, double amount) {

        if (type.equals("festival"))
            return amount * 0.9;
        else if (type.equals("premium"))
            return amount * 0.8;
        else
            return amount;
    }
}
// OCP violation
// Messy scaling

interface DiscountStartegy{
    double apply(double amount);
}

class NoDiscount implements DiscountStartegy{
    public double apply(double amount){
        return amount;
    }
}

class FestivalDiscount implements DiscountStartegy{
    public double apply(double amount){
        return amount * 0.5;
    }
}

class PremiumDiscount implements DiscountStartegy{
    public double apply(double amount){
        return amount * 0.8;
    }
}

class DiscountService{
    private DiscountStartegy strategy;

    public DiscountService(DiscountStartegy strategy){
        this.strategy = strategy;
    }

    public double applyDiscount(double amount){
        return strategy.apply(amount);
    }
}

// OCP satisfied
// Runtime behavior change
// Clean architecture

// usage
DiscountService service = new DiscountService(new FestivalDiscount())
double finalAmount = service.applyDiscount(1000)