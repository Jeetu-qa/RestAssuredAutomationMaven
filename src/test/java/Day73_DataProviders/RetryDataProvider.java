package Day73_DataProviders;

import framework.IO;
import org.testng.IDataProviderMethod;
import org.testng.IRetryDataProvider;

public class RetryDataProvider implements IRetryDataProvider {

    int initialCounter = 0;
    int maxCounter = 3;

    @Override
    public boolean retry(IDataProviderMethod dataProvide) {
        if (initialCounter <= maxCounter) {
            initialCounter++;
            IO.println("Retry count: " + initialCounter);
            return true;

        } else {
            return false;
        }

    }

}