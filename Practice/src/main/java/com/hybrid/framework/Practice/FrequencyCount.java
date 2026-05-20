package com.hybrid.framework.Practice;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;

public class FrequencyCount {
	public static void main(String[] args) {
		
		
		String str = "aaapppbbb";
		
		Map<Character,Integer> counFreq = new LinkedHashMap<>();
		
		for(int i=0;i<str.length();i++)
		{
			counFreq.put(str.charAt(i), counFreq.getOrDefault(str.charAt(i),0)+1);
			
		}
		
		System.out.print(counFreq);

		
		System.out.print(counFreq);
	}
}
