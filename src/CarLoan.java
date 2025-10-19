class CarLoan extends Loan {
    // i) Variable car_lien
    private String car_lien;

    // ii) No-arg constructor
    public CarLoan() {
        super();        // initializes amount to 0
        this.loan_id = 0;
        this.cust_name = "";
        this.loan_type = "Car Loan";
    }

    // iii) Method to assign value to lien
    public void setLien(String lien) {
        this.car_lien = lien;
    }

    // iv) Method to return the value of lien
    public String getLien() {
        return car_lien;
    }

    // Implement abstract method
    @Override
    public String getLoanType() {
        return loan_type;
    }
}
