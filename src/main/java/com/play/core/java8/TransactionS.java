package com.play.core.java8;

import javax.transaction.Transactional;

//@Service
public class TransactionS {
    /**
     * REQUIRES_NEW:
     * Always starts a new transaction. If there's an existing transaction, it will be suspended.
     * Use Case: When the method needs to run in a separate transaction independently from any existing transactions.
     * SUPPORTS:
     * If there's an existing transaction, the method will run within it. If not, it runs as non-transactional.
     * Use Case: Flexible methods that can participate in a transaction but can also function outside of one.
     * NOT_SUPPORTED:
     * Always runs non-transactionally. If an existing transaction is found, it will be suspended.
     * Use Case: When the method should not run within a transaction, like certain read-only operations.
     * MANDATORY:
     * Must run within an existing transaction. If no existing transaction is found, an exception is thrown.
     * Use Case: When the method must be part of a transaction, typically for critical operations that should not proceed without a transaction.
     * NEVER:
     * Must run outside of a transaction. If an existing transaction is found, an exception is thrown.
     * Use Case: When the method must not be executed in a transactional context.
     * NESTED:
     * Executes within a nested transaction if a current transaction exists, otherwise behaves like REQUIRED.
     * Use Case: When you want to have a series of operations that should be atomic but part of a larger transaction.
     */

    /**
     * needs.
     * READ_UNCOMMITTED:
     * Allows a transaction to read uncommitted changes of other transactions.
     * Use Case: Suitable for operations where accuracy is not critical and can tolerate dirty reads.
     * READ_COMMITTED:
     * A transaction can't read data that is being modified by other transactions but can read data from committed transactions.
     * Use Case: Balances performance with consistency, preventing dirty reads.
     * REPEATABLE_READ:
     * Ensures a transaction reads consistent data during its entire execution, preventing non-repeatable reads.
     * Use Case: When your operations require a consistent view of the data, but can tolerate phantom reads.
     * SERIALIZABLE:
     * The highest isolation level. Complete isolation from other transactions, ensuring no concurrent transaction can affect each other.
     * Use Case: When complete consistency is required, but at the cost of performance due to higher potential for lock contention.
     */
    @Transactional
            //(propagation = Propagation.REQUIRED,
            //isolation = Isolation.DEFAULT,
            //readOnly = false,
            //timeout = 30,
            //rollbackFor = Exception.class)
    public void process(){
        System.out.println("-");
    }
}
