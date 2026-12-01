// COMP2850 Portfolio: Week 5
// BankAccount class

package comp2850.banking

class StudentAccount(holder: String): BankAccount(holder){
    
    var overdraft = 0
    set (value: Int){
        require(value in 0..100 ) {"Overdraft must be within 0 to 100"}
        field = value
    } 
    
    fun withdrawalsAllowed(): Boolean  {
        return if(balance > -1 * overdraft) true else false
    }
    
    override fun withdraw(amount: Int){
        require(amount > 0) {"Withdrawal amount must be greater than 0"}
        require((balance - amount) >= -1 * overdraft) {"Insufficient funds for withdrawal"}
        balance -= amount 
    }
    
    override fun toString(): String {
       return "Account for $holder, balance = $balance (overdraft = $overdraft)"
    }
}