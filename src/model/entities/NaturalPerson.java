package model.entities;

public class NaturalPerson extends Person{

    private Double healthcareExpenses;

    public NaturalPerson(){
        super();
    }

    public NaturalPerson(String name, Double annualIncome, Double healthcareExpenses) {
        super(name, annualIncome);
        this.healthcareExpenses = healthcareExpenses;
    }

    public Double getHealthcareExpenses() {
        return healthcareExpenses;
    }

    public void setHealthcareExpenses(Double healthcareExpenses) {
        this.healthcareExpenses = healthcareExpenses;
    }

    @Override
    public Double tax() {
        double calc = 0;
        if (getAnnualIncome() < 20000.00){
            calc =  getAnnualIncome() * 15/100;
        }else {
            calc = (getAnnualIncome() * 25/100) - (healthcareExpenses * 50/100);
        }
        return calc;
    }
}
