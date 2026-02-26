package model.entities;

public class LegalPerson extends Person{

    private Integer numberEmployees;

    public LegalPerson(){
        super();
    }

    public LegalPerson(String name, Double annualIncome, Integer numberEmployees) {
        super(name, annualIncome);
        this.numberEmployees = numberEmployees;
    }

    public Integer getNumberEmployees() {
        return numberEmployees;
    }

    public void setNumberEmployees(Integer numberEmployees) {
        this.numberEmployees = numberEmployees;
    }

    @Override
    public Double tax() {
        double calc = 0;
        if (numberEmployees > 10){
            calc = getAnnualIncome() * 14/100;
        } else{
            calc = getAnnualIncome() * 16/100;
        }
        return calc;
    }
}
