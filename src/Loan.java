abstract class Loan {
    // i) Data members
    protected int loan_id;
    protected String loan_type;
    protected double amount;
    protected String cust_name;

    // ii) Default no-arg constructor
    public Loan() {
        this.amount = 0; // initialize loan amount to 0
    }

    // iii) Set methods for loan_id and cust_name
    public void setLoanId(int loan_id) {
        this.loan_id = loan_id;
    }

    public void setCustName(String cust_name) {
        this.cust_name = cust_name;
    }

    // iv) Get methods for loan_id and cust_name
    public int getLoanId() {
        return loan_id;
    }

    public String getCustName() {
        return cust_name;
    }

    // v) Method to set the value of loan amount
    public void setAmount(double amount) {
        this.amount = amount;
    }

    // vi) Method to return the value of loan amount
    public double getAmount() {
        return amount;
    }

    // vii) Abstract method to indicate loan type
    public abstract String getLoanType();
}
