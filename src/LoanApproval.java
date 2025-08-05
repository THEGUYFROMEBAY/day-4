public class LoanApproval {
    //34. Loan Approval – simple credit decision.
    public static void main(String[] args) {
        int creditScore = 670;
        double salary = 1200000;
        if (creditScore >= 700 || (creditScore >= 650 && salary >= 1000000)) {
            System.out.println("Approved");
        } else if (creditScore < 650) {
            System.out.println("Rejected – low score");
        } else {
            System.out.println("Rejected – low salary");
        }
    }
}
