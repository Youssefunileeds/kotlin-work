package comp2850.banking
// this  is to extends bankAccount and balance defaults to reach 0
class StudentAccount(holder: String, balance: Int = 0) : BankAccount(holder, balance) {
    // basically the overdraft starts at 0 
    var overdraft: Int = 0
        set(value) {
            //  the limit has to be between 0 and 100
            if (value < 0 || value > 100) {
                // to be rejecting anything outside that range
                throw IllegalArgumentException()
            }
            // to only save it if it passed the check
            field = value
        }
    // to override withdraw so the overdraft is taken into account
    override fun withdraw(amount: Int) {
        // you can't withdraw zero or negative money
        if (amount <= 0) {
            //to tell the user y it failoed
            throw IllegalArgumentException("Withdrawal amount must be greater than 0")
        }

        // this checks if the withdrawal would go past the overdraft limit
        if (balance - amount < -overdraft) {
            // if it does we block it
            throw IllegalArgumentException("Insufficient funds for withdrawal")
        }

        //  all the checks passed which means we can take the money out
        balance -= amount
    }

    // this checks if the account can still be withdrawn from
    override fun withdrawalsAllowed(): Boolean {
        // So, this is false once the overdraft is fully used
        return balance > -overdraft
    }

    //  this is used when the account gets printed
    override fun toString(): String {
        // to it shows the holder balance and overdraft
        return "Account for $holder, balance = $balance (overdraft = $overdraft)"
    }
}
