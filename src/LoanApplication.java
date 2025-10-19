    public class LoanApplication {
    public static void main(String[] args) {
        
        CarLoan loan1 = new CarLoan();
        CarLoan loan2 = new CarLoan();


        loan1.setLoanId(101);
        loan1.setCustName("Shafiq");
        loan1.setAmount(250000);
        loan2.setLoanId(102);
        loan2.setCustName("Anwar");
        loan2.setAmount(950000);


        loan1.setLien("Lien1: Car held until loan paid");
        loan2.setLien("Lien2: Car held until loan paid");

        
        System.out.println("----- Car Loan 1 -----");
        System.out.println("Loan ID: " + loan1.getLoanId());
        System.out.println("Customer Name: " + loan1.getCustName());
        System.out.println("Loan Amount: " + loan1.getAmount());
        System.out.println("Loan Type: " + loan1.getLoanType());
        System.out.println("Car Lien: " + loan1.getLien());

        System.out.println("\n----- Car Loan 2 -----");
        System.out.println("Loan ID: " + loan2.getLoanId());
        System.out.println("Customer Name: " + loan2.getCustName());
        System.out.println("Loan Amount: " + loan2.getAmount());
        System.out.println("Loan Type: " + loan2.getLoanType());
        System.out.println("Car Lien: " + loan2.getLien());
    }
}
