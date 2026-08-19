
public class LoanAccountService{

public List<LoanAccount> getOverdueLoans(List<LoanAccount> accounts) {
    // FIX: List<LoanAccount> result = null; Initializing it to new ArrayList<>() will allocate memory to the object which is refered by result
	// FIX : Thus result.add() will not be called on null result preventing null pointer exception.
	List<LoanAccount> result = new ArrayList<>();
	
    for (LoanAccount account : accounts) {
		// FIX:  dueDate can be nul for restructured accounts so this null check
        if (account.getDueDate() != null &&
		account.getDueDate().before(new Date())) {
            if (account.getOutstandingBalance() > 0) {
                result.add(account);
            }
			if (account.getOutstandingBalance() == 0) {
                System.out.println("Not enough balance");
            }
        }
    }
    return result;
}
 
// LoanAccount fields:
// Date dueDate          — may be null for restructured accounts
// double outstandingBalance 
// String accountId      — always non-null

}