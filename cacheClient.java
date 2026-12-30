package cache;

//The cacheClient class tests the functionality of the Cache class
public class cacheClient 
{

	public static void main(String[] args) 
	{
		try 
		{
            // Initialize cache with valid size and block size
            Cache cache = new Cache(16, 4);
            
            // Print the number of cache lines
            System.out.println("Number of cache lines: " + cache.getNumberOfCacheLines());
            
            // Test valid cases
            System.out.println(cache.read(5));  // Miss
            System.out.println(cache.read(5));  // Hit
            System.out.println(cache.read(0));  // Miss (boundary case, valid)
            System.out.println(cache.read(9));  // Miss

            // Test invalid cases
            System.out.println(cache.read(-1)); // Negative address, exception
        } 
		catch (IllegalArgumentException e) 
		{
            System.out.println("Error: " + e.getMessage()); // Handle the exception
        }

        // Handle invalid cache initialization
        try 
        {
            Cache invalidCache1 = new Cache(-4, 1); // Incorrect, throws exception
        } 
        catch (IllegalArgumentException e) 
        {
            System.out.println("Error: " + e.getMessage());
        }

        try 
        {
            Cache invalidCache2 = new Cache(4, 0); // Incorrect, throws exception
        } 
        catch (IllegalArgumentException e) 
        {
            System.out.println("Error: " + e.getMessage());
        }
    }

	}
