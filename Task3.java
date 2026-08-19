public class BankStatementBatchProcessor {
 
 
    // FIX: Instead of normal integer type, declare the processedCount as AtomicInteger which is thread safe, where different threads operate on //the variable in synchronization 
	private final AtomicInteger processedCount = new AtomicInteger(0);
 
    public void process(List<StatementRecord> records) {
        ExecutorService executor = Executors.newFixedThreadPool(10);
 
        for (StatementRecord record : records) {
            executor.submit(() -> {
                processRecord(record);
				// FIX: increments the current value by one and return the (value +1)
				processedCount.incrementAndGet();
				
				// FIX: or we can use syncronized block, which will synchronize the actions of different threads over the value
				/*
				synchronized(this) {
				processedCount++; // where processedCount is simple integer and not AtomicInteger
			}
				*/
            });
        }
        executor.shutdown();
        executor.awaitTermination(5, TimeUnit.MINUTES);
    }
 
    public int getProcessedCount() {
        return processedCount;
    }
}