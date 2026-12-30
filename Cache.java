package cache;
import java.util.Arrays;

//The Cache class simulates a simple direct-mapped cache
public class Cache 
{
	private int[] cacheData;    // Array to store cached data
	private int[] cacheTags;    // Array to store tags for each cache block
	private int cacheSize;      // Number of cache blocks
	private int blockSize;      // Size of each block in the cache

	//Constructor to initialize the cache
	public Cache(int cacheSize, int blockSize) 
	{
		// Validate that cacheSize and blockSize are positive values
		if (cacheSize <= 0 || blockSize <= 0) 
		{
         throw new IllegalArgumentException("Cache size and block size must be greater than 0");
		}
		this.cacheSize = cacheSize;
		this.blockSize = blockSize;

		// Allocate space for cache data and tags
		cacheData = new int[cacheSize];
		cacheTags = new int[cacheSize];

		// Set all tags to -1 to indicate that the cache is empty
		Arrays.fill(cacheTags, -1);
	}
	
	// Method for calculating the number of Cache Lines
	public int getNumberOfCacheLines()
	{
		return cacheSize / blockSize; // code for calculating the number of Cache Lines
	}

	// Method to read data from the cache or fetch from memory if a cache miss occurs
	public int read(int address) 
	{
		// Check for invalid addresses
		if (address < 0) 
		{
			throw new IllegalArgumentException("Address cannot be negative");
		}

		int blockIndex = (address / blockSize) % cacheSize; // Calculate block index
		int tag = address / (cacheSize * blockSize);        // Calculate tag

		// Check if the tag matches (cache hit)
		if (cacheTags[blockIndex] == tag) 
		{
			System.out.println("Cache hit! Reading data...");
			return cacheData[blockIndex];
		} 
     
		// Cache miss: fetch data from memory
		else 
		{
			System.out.println("Cache miss! Fetching from main memory...");
			int data = fetchFromMemory(address); // Simulate memory fetch
			cacheData[blockIndex] = data;        // Update data in the cache
			cacheTags[blockIndex] = tag;         // Update tag for the block
			return data;
		}
	}

	// Simulates fetching data from main memory
	private int fetchFromMemory(int address) 
	{
     return address * 2; // Simulated memory fetch logic
	}
}
