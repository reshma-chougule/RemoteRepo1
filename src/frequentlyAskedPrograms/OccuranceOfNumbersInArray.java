package frequentlyAskedPrograms;

import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class OccuranceOfNumbersInArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int a[]= {200, 1000, 700, 100, 800, 200, 1000, 700, 100, 800};
		Integer b[]= {200, 1000, 700, 100, 800, 200, 1000, 700, 100, 800};
		
		for(int i=0;i<a.length;i++)
		{
			int occurance=0;
			for(int j=0;j<a.length;j++)
			{
				if(a[i]==a[j])
				{
					occurance++;
					
				}
			}
			System.out.print("element:"+a[i]+"\t"+occurance+"\n");
		}
		
		//other way
		/*List<int[]> list = Arrays.asList(a);
		
		for(int i:a)
		{
			int count = Collections.frequency(list, i);
			System.out.println(i+ " " + count);
		}*/
		
		
		//count
		Map<Integer,Integer> countMap=new HashMap<>();
		
		for(int i:a)
		{
			if(countMap.containsKey(i))
			{
				countMap.put(i, countMap.get(i)+1);
			}
			else
			{
				countMap.put(i, 1);
			}
		}
        
		for(Map.Entry<Integer, Integer> entry:countMap.entrySet())
		{
			System.out.println("element"+ entry.getKey() + "count" + entry.getValue());
		}
		
		
		
		Set<Integer> set=new LinkedHashSet<>(Arrays.asList(b));
		Integer[] c = set.toArray(new Integer[0]);
		System.out.println(Arrays.toString(c));
	}

	
}
